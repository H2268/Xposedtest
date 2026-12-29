package com.qq.xposedtest;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.util.Log;
import android.widget.Toast;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

/**
 * Dumps a full diagnostic JSON snapshot of a Douyin Aweme object (including User/Author,
 * CommonModelManager sidecar objects like AwemeRawAd / rawM2Data, anchors, e-commerce fields,
 * chapters, and auto-parsed nested JSON strings) to /sdcard/Download/Douyin/dumps/.
 */
public final class AwemeDataDumper {
    private static final String TAG = "DyAwemeDump";
    private static final String GSON_SERIALIZED_NAME = "com.google.gson.annotations.SerializedName";
    private static final String RELATIVE_DUMP_DIR = Environment.DIRECTORY_DOWNLOADS + "/Douyin/dumps";
    private static final int MAX_DEPTH = 6;
    private static final int MAX_COLLECTION_ITEMS = 50;
    private static final int MAX_NODE_BUDGET = 15000;

    private static final Set<Integer> FILTER_KEEP_TYPES = new HashSet<>(Arrays.asList(0, 2, 4, 68, 107, 151));
    private static final Set<Integer> FILTER_AD_ANCHOR_TYPES = new HashSet<>(Arrays.asList(
            2, 3, 4, 6, 7, 10, 13, 14, 17, 22, 1000,
            13010, 13012, 13017, 13023, 13025, 13031, 13032, 13040, 13041,
            13051, 13057, 13062, 13093, 13095, 13100, 20002, 90000, 90001
    ));

    private static final ExecutorService DUMP_EXECUTOR = Executors.newSingleThreadExecutor();
    private static final ConcurrentHashMap<Class<?>, List<FieldMeta>> FIELD_CACHE = new ConcurrentHashMap<>();

    private static final class FieldMeta {
        final Field field;
        final String name;
        final String serializedName;
        final String jsonKey;
        final boolean keepZero;

        FieldMeta(Field field, String name, String serializedName) {
            this.field = field;
            this.name = name;
            this.serializedName = serializedName;
            if (serializedName != null && !serializedName.isEmpty() && !serializedName.equals(name)) {
                this.jsonKey = name + "@" + serializedName;
            } else {
                this.jsonKey = name;
            }
            String lower = (name + "_" + (serializedName == null ? "" : serializedName)).toLowerCase(Locale.ROOT);
            this.keepZero = lower.contains("type") || lower.contains("mode")
                    || lower.contains("style") || lower.contains("source");
        }
    }

    private static final class DumpState {
        final IdentityHashMap<Object, Boolean> activeStack = new IdentityHashMap<>();
        int remainingBudget = MAX_NODE_BUDGET;
    }

    private AwemeDataDumper() {
    }

    public static void dumpAsync(final Context context, final Activity activity, final Object aweme) {
        if (aweme == null) {
            showToast(context, activity, "保存失败：未获取到当前视频数据");
            return;
        }
        final Context appCtx = context != null
                ? context.getApplicationContext()
                : (activity != null ? activity.getApplicationContext() : null);
        if (appCtx == null) {
            log("无法获取 ApplicationContext，放弃保存");
            return;
        }
        showToast(appCtx, activity, "正在保存当前视频数据…");
        DUMP_EXECUTOR.execute(() -> {
            try {
                String aid = safeStr(callNoArg(aweme, "getAid"));
                if (aid == null) {
                    aid = safeStr(getFieldVal(aweme, "aid"));
                }
                if (aid == null) {
                    aid = "unknown";
                }
                Object author = getFieldVal(aweme, "author");
                if (author == null) {
                    author = callNoArg(aweme, "getAuthor");
                }
                String nickname = author != null ? safeStr(getFieldVal(author, "nickname")) : null;
                String tsFile = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
                String safeNick = sanitizeForFilename(nickname, 20);
                String fileName = "aweme_" + tsFile + "_" + sanitizeForFilename(aid, 32)
                        + (safeNick.isEmpty() ? "" : "_" + safeNick) + ".json";

                JSONObject root = buildRootJson(appCtx, aweme, author, aid, fileName);
                byte[] payload = root.toString(2).getBytes(StandardCharsets.UTF_8);

                String savedLocation = writeDumpBytes(appCtx, fileName, payload);
                if (savedLocation != null) {
                    log("视频数据已保存 (" + payload.length + " bytes) -> " + savedLocation);
                    showToast(appCtx, activity, "已保存视频数据: " + fileName);
                } else {
                    log("视频数据写入失败: " + fileName);
                    showToast(appCtx, activity, "保存视频数据失败，请查看日志");
                }
            } catch (Throwable t) {
                log("保存视频数据异常: " + Log.getStackTraceString(t));
                showToast(appCtx, activity, "保存异常: " + t.getClass().getSimpleName());
            }
        });
    }

    private static JSONObject buildRootJson(Context ctx, Object aweme, Object author, String aid, String fileName) throws Exception {
        JSONObject root = new JSONObject();

        // 1. Metadata
        JSONObject meta = new JSONObject();
        meta.put("dumpedAt", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date()));
        meta.put("epochMs", System.currentTimeMillis());
        meta.put("packageName", ctx.getPackageName());
        try {
            PackageInfo pi = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0);
            meta.put("versionName", pi.versionName);
            meta.put("versionCode", Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : pi.versionCode);
        } catch (Throwable ignored) {
        }
        meta.put("fileName", fileName);
        meta.put("expectedPath", "/sdcard/" + RELATIVE_DUMP_DIR + "/" + fileName);
        meta.put("awemeClass", aweme.getClass().getName());
        root.put("meta", meta);

        // 2. Resolve sidecar objects stored in CommonModelManager
        Object rawAd = callNoArg(aweme, "getAwemeRawAd");
        if (rawAd == null) {
            try {
                Class<?> extCls = XposedHelpers.findClass(
                        "com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions",
                        aweme.getClass().getClassLoader());
                rawAd = XposedHelpers.callStaticMethod(extCls, "getAwemeRawAd", aweme);
            } catch (Throwable ignored) {
            }
        }
        Object rawM2Data = callNoArg(aweme, "getRawM2Data");
        Object ecomPitaya = callNoArg(aweme, "getEcomPitayaJSONObject");

        // 3. Quick diagnostic summary
        root.put("quickSummary", buildQuickSummary(aweme, author, aid, rawAd, rawM2Data));

        // 4. Sidecar dump (CommonModelManager data not stored in normal Java fields)
        JSONObject sidecar = new JSONObject();
        DumpState sidecarState = new DumpState();
        sidecar.put("hasAwemeRawAd", rawAd != null);
        if (rawAd != null) {
            sidecar.put("awemeRawAdClass", rawAd.getClass().getName());
            sidecar.put("awemeRawAd", toJsonValue(rawAd, 0, sidecarState));
        }
        sidecar.put("hasRawM2Data", rawM2Data != null);
        if (rawM2Data != null) {
            sidecar.put("rawM2DataClass", rawM2Data.getClass().getName());
            sidecar.put("rawM2Data", toJsonValue(rawM2Data, 0, sidecarState));
        }
        if (ecomPitaya != null) {
            sidecar.put("ecomPitayaJSONObject", tryParseJsonOrString(String.valueOf(ecomPitaya)));
        }
        root.put("sidecar", sidecar);

        // 5. Full reflective dump of Aweme object graph
        DumpState mainState = new DumpState();
        root.put("aweme", toJsonValue(aweme, 0, mainState));
        meta.put("remainingNodeBudget", mainState.remainingBudget);
        return root;
    }

    private static JSONObject buildQuickSummary(Object aweme, Object author, String aid, Object rawAd, Object rawM2Data) {
        JSONObject sum = new JSONObject();
        try {
            int awemeType = asInt(callNoArgOrField(aweme, "getAwemeType", "awemeType"), -1);
            sum.put("aid", aid);
            sum.put("awemeType", awemeType);
            putIfNotNull(sum, "desc", callNoArgOrField(aweme, "getDesc", "desc"));
            putIfNotNull(sum, "createTime", getFieldVal(aweme, "createTime"));
            putIfNotNull(sum, "region", getFieldVal(aweme, "region"));
            putIfNotNull(sum, "respFrom", getFieldVal(aweme, "respFrom"));
            putIfNotNull(sum, "recommendReasonText", getFieldVal(aweme, "recommendReasonText"));

            // Ad signals
            JSONObject ad = new JSONObject();
            boolean getAd = asBool(callNoArg(aweme, "getAd"));
            boolean isAdField = asBool(getFieldVal(aweme, "isAd"));
            ad.put("getAd_method", getAd);
            ad.put("isAd_field", isAdField);
            ad.put("hasAwemeRawAd", rawAd != null);
            ad.put("hasRawM2Data", rawM2Data != null);
            ad.put("adAwemeSource", asInt(getFieldVal(aweme, "adAwemeSource"), 0));
            ad.put("adLinkType", asInt(getFieldVal(aweme, "adLinkType"), 0));
            ad.put("adId_method", callNoArg(aweme, "getAdId"));
            ad.put("isFromAdAuth", asBool(getFieldVal(aweme, "isFromAdAuth")));
            ad.put("shouldOpenAdReport", asBool(getFieldVal(aweme, "shouldOpenAdReport")));
            ad.put("withPromotionalMusic", asBool(getFieldVal(aweme, "withPromotionalMusic")));
            putIfNotNull(ad, "adOrderId", getFieldVal(aweme, "adOrderId"));
            putIfNotNull(ad, "adSchedule", getFieldVal(aweme, "adSchedule"));
            ad.put("starAtlasOrderId", asLong(getFieldVal(aweme, "starAtlasOrderId"), 0L));
            ad.put("hasStarAtlasInfo", getFieldVal(aweme, "starAtlasInfo") != null);
            ad.put("hasGdAd", getFieldVal(aweme, "gdAd") != null);
            ad.put("hasAsyncAdInfo", getFieldVal(aweme, "asyncAdInfo") != null);
            ad.put("hasInsertionAdConfig", getFieldVal(aweme, "insertionAdConfig") != null);
            sum.put("adSignals", ad);

            // E-commerce & commercial signals
            JSONObject ecom = new JSONObject();
            ecom.put("isEcomAweme_field", asInt(getFieldVal(aweme, "isEcomAweme"), 0));
            ecom.put("isEcomAweme_method", asBool(callNoArg(aweme, "isEcomAweme")));
            ecom.put("isEcomLive", asBool(getFieldVal(aweme, "isEcomLive")));
            ecom.put("hasEcomGoodsCard", asInt(getFieldVal(aweme, "hasEcomGoodsCard"), 0));
            ecom.put("hasEcomVideoInfo", getFieldVal(aweme, "ecomVideoInfo") != null);
            ecom.put("hasEcomFunshoppingComponent", getFieldVal(aweme, "ecomFunshoppingComponentStruct") != null);
            ecom.put("hasEcomNonCartComponent", getFieldVal(aweme, "ecomNonCartComponentStruct") != null);
            putIfNotNull(ecom, "eComVideoProduct", tryParseJsonOrString(safeStr(getFieldVal(aweme, "eComVideoProduct"))));
            putIfNotNull(ecom, "ecomVideoBusinessParams", tryParseJsonOrString(safeStr(getFieldVal(aweme, "ecomVideoBusinessParams"))));
            putIfNotNull(ecom, "ecomVideoSampleInfo", tryParseJsonOrString(safeStr(getFieldVal(aweme, "ecomVideoSampleInfo"))));
            putIfNotNull(ecom, "videoEcomProductInfo", tryParseJsonOrString(safeStr(getFieldVal(aweme, "videoEcomProductInfo"))));
            putIfNotNull(ecom, "videoEcomSearchCardInfo", tryParseJsonOrString(safeStr(getFieldVal(aweme, "videoEcomSearchCardInfo"))));
            ecom.put("promotionsCount", collectionSize(getFieldVal(aweme, "promotions")));
            putIfNotNull(ecom, "promotionData", tryParseJsonOrString(safeStr(getFieldVal(aweme, "promotionData"))));
            putIfNotNull(ecom, "simplePromotions", tryParseJsonOrString(safeStr(getFieldVal(aweme, "simplePromotions"))));
            putIfNotNull(ecom, "simpleShopSeeding", tryParseJsonOrString(safeStr(getFieldVal(aweme, "simpleShopSeeding"))));
            ecom.put("hasCommerceVideoAuthInfo", getFieldVal(aweme, "mCommerceVideoAuthInfo") != null);
            ecom.put("hasCommerceBelowLabel", getFieldVal(aweme, "commerceBelowLabel") != null);
            ecom.put("commerceTopLabelsCount", collectionSize(getFieldVal(aweme, "commerceTopLabels")));
            ecom.put("hasCommerceBtn", getFieldVal(aweme, "commerceBtn") != null);
            ecom.put("commerceConfigDataCount", collectionSize(getFieldVal(aweme, "commerceConfigDataList")));
            ecom.put("hasCommerceStickerInfo", getFieldVal(aweme, "commerceStickerInfo") != null);
            ecom.put("hasFeedShopCardStruct", getFieldVal(aweme, "feedShopCardStruct") != null);
            ecom.put("hasProductGenreInfo", getFieldVal(aweme, "productGenreInfo") != null);
            ecom.put("hasItemProductRelatedInfo", getFieldVal(aweme, "itemProductRelatedInfo") != null);
            ecom.put("hasMallLiveResourceInfo", getFieldVal(aweme, "mallLiveResourceInfo") != null);
            sum.put("ecomAndCommerceSignals", ecom);

            // Live signals on Aweme
            JSONObject live = new JSONObject();
            boolean awemeIsLive = asBool(callNoArg(aweme, "isLive"));
            live.put("isLive_method", awemeIsLive);
            live.put("isAvatarLive", asInt(getFieldVal(aweme, "isAvatarLive"), 0));
            putIfNotNull(live, "avatarRoomInfo", tryParseJsonOrString(safeStr(getFieldVal(aweme, "avatarRoomInfo"))));
            live.put("liveId", asLong(getFieldVal(aweme, "liveId"), 0L));
            putIfNotNull(live, "getLiveRoomId_method", callNoArg(aweme, "getLiveRoomId"));
            putIfNotNull(live, "liveType", getFieldVal(aweme, "liveType"));
            putIfNotNull(live, "liveReason", getFieldVal(aweme, "liveReaSon"));
            live.put("isLiveReplay", asBool(getFieldVal(aweme, "isLiveReplay")));
            live.put("isLivePhoto", asInt(getFieldVal(aweme, "isLivePhoto"), 0));
            live.put("hasRoom", getFieldVal(aweme, "room") != null);
            live.put("hasCellRoom", getFieldVal(aweme, "mRoomFeedCellStruct") != null);
            live.put("hasLiveRoom", getFieldVal(aweme, "liveRoom") != null);
            live.put("hasRelevantLive", getFieldVal(aweme, "relevantLive") != null);
            live.put("hasChanFeedLive", getFieldVal(aweme, "chanFeedLive") != null);
            sum.put("liveSignals", live);

            // Anchor signals
            JSONObject anchors = new JSONObject();
            anchors.put("originalAnchorType", asInt(getFieldVal(aweme, "originalAnchorType"), 0));
            putIfNotNull(anchors, "anchorStyleType_method", callNoArg(aweme, "getAnchorStyleType"));
            Object anchorInfo = getFieldVal(aweme, "anchorInfo");
            anchors.put("hasAnchorInfo", anchorInfo != null);
            if (anchorInfo != null) {
                anchors.put("anchorInfoType", asInt(getFieldVal(anchorInfo, "type"), -1));
                putIfNotNull(anchors, "anchorInfoTitle", getFieldVal(anchorInfo, "title"));
                putIfNotNull(anchors, "anchorInfoTitleTag", getFieldVal(anchorInfo, "titleTag"));
            }
            anchors.put("anchorsCount", collectionSize(getFieldVal(aweme, "anchors")));
            Object anchorList = getFieldVal(aweme, "anchorList");
            anchors.put("hasAnchorListStruct", anchorList != null);
            if (anchorList != null) {
                anchors.put("anchorListStructClass", anchorList.getClass().getName());
            }
            anchors.put("hasCommonAnchor", getFieldVal(aweme, "commonAnchor") != null);
            anchors.put("hasAnchor", getFieldVal(aweme, "anchor") != null);
            sum.put("anchorSignals", anchors);

            // Chapter signals (for DouyinSkipPromoHook diagnostics too!)
            JSONObject chapters = new JSONObject();
            chapters.put("chapterListCount", collectionSize(getFieldVal(aweme, "chapterList")));
            chapters.put("hasRecommendChapterInfo", getFieldVal(aweme, "recommendChapterInfo") != null);
            chapters.put("chapterBarColorCount", collectionSize(getFieldVal(aweme, "chapterBarColor")));
            chapters.put("hasChapterData", getFieldVal(aweme, "chapterData") != null);
            sum.put("chapterSignals", chapters);

            // Author signals
            if (author != null) {
                JSONObject auth = new JSONObject();
                putIfNotNull(auth, "uid", getFieldVal(author, "uid"));
                putIfNotNull(auth, "secUid", getFieldVal(author, "secUid"));
                putIfNotNull(auth, "nickname", getFieldVal(author, "nickname"));
                putIfNotNull(auth, "uniqueId", getFieldVal(author, "uniqueId"));
                putIfNotNull(auth, "shortId", getFieldVal(author, "shortId"));
                auth.put("followStatus", asInt(getFieldVal(author, "followStatus"), 0));
                auth.put("followerStatus", asInt(getFieldVal(author, "followerStatus"), 0));
                auth.put("isLive_method", asBool(callNoArg(author, "isLive")));
                auth.put("roomId", asLong(getFieldVal(author, "roomId"), 0L));
                putIfNotNull(auth, "roomIdStr", getFieldVal(author, "roomIdStr"));
                auth.put("liveStatus", asLong(getFieldVal(author, "liveStatus"), 0L));
                auth.put("liveCommerce", asBool(getFieldVal(author, "liveCommerce")));
                putIfNotNull(auth, "roomTypeTag", getFieldVal(author, "roomTypeTag"));
                putIfNotNull(auth, "innerLiveType", getFieldVal(author, "innerLiveType"));
                auth.put("isAdFake", asBool(getFieldVal(author, "isAdFake")));
                putIfNotNull(auth, "adOrderId", getFieldVal(author, "adOrderId"));
                auth.put("isEcomShopGuide", asBool(getFieldVal(author, "isEcomShopGuide")));
                putIfNotNull(auth, "ecomEntranceSchema", getFieldVal(author, "ecomEntranceSchema"));
                auth.put("withCommerceEntry", asBool(getFieldVal(author, "withCommerceEntry")));
                auth.put("withShopEntry", asBool(getFieldVal(author, "withShopEntry")));
                auth.put("withFusionShopEntry", asBool(getFieldVal(author, "withFusionShopEntry")));
                auth.put("withCommerceEnterpriseTabEntry", asBool(getFieldVal(author, "withCommerceEnterpriseTabEntry")));
                auth.put("withItemCommerceEntry", asBool(getFieldVal(author, "withItemCommerceEntry")));
                auth.put("withNewGoods", asBool(getFieldVal(author, "withNewGoods")));
                auth.put("commerceUserLevel", asInt(getFieldVal(author, "commerceUserLevel"), 0));
                auth.put("isUserEnterprise_method", asBool(callNoArg(author, "isUserEnterprise")));
                putIfNotNull(auth, "customVerify", getFieldVal(author, "customVerify"));
                putIfNotNull(auth, "enterpriseVerifyReason", getFieldVal(author, "enterpriseVerifyReason"));
                putIfNotNull(auth, "verifyInfo", getFieldVal(author, "verifyInfo"));
                auth.put("verificationBadgeType", asInt(getFieldVal(author, "verificationBadgeType"), 0));
                sum.put("authorSignals", auth);
            }

            // Simulate current DouyinFeedFilterHook verdict
            JSONObject filterEval = new JSONObject();
            boolean hitAnchor = false;
            if (anchorInfo != null && FILTER_AD_ANCHOR_TYPES.contains(asInt(getFieldVal(anchorInfo, "type"), -1))) {
                hitAnchor = true;
            }
            Object anchorsList = getFieldVal(aweme, "anchors");
            if (!hitAnchor && anchorsList instanceof List) {
                for (Object a : (List<?>) anchorsList) {
                    if (a != null && FILTER_AD_ANCHOR_TYPES.contains(asInt(getFieldVal(a, "type"), -1))) {
                        hitAnchor = true;
                        break;
                    }
                }
            }
            boolean inKeepTypes = awemeType == -1 || FILTER_KEEP_TYPES.contains(awemeType);
            boolean wouldRemove = getAd || (rawAd != null) || hitAnchor || awemeIsLive || !inKeepTypes;
            filterEval.put("getAd", getAd);
            filterEval.put("hasRawAd", rawAd != null);
            filterEval.put("hitAdAnchor", hitAnchor);
            filterEval.put("awemeIsLive", awemeIsLive);
            filterEval.put("inKeepTypes", inKeepTypes);
            filterEval.put("currentHookWouldRemove", wouldRemove);
            sum.put("currentFilterEvaluation", filterEval);
        } catch (Throwable t) {
            try {
                sum.put("_summaryError", String.valueOf(t));
            } catch (Throwable ignored) {
            }
        }
        return sum;
    }

    private static Object toJsonValue(Object obj, int depth, DumpState state) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if (obj instanceof Boolean || obj instanceof Integer || obj instanceof Long
                || obj instanceof Short || obj instanceof Byte) {
            return obj;
        }
        if (obj instanceof Number) {
            double d = ((Number) obj).doubleValue();
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                return String.valueOf(d);
            }
            return obj;
        }
        if (obj instanceof CharSequence || obj instanceof Character) {
            return String.valueOf(obj);
        }
        if (obj instanceof Enum<?>) {
            return ((Enum<?>) obj).name();
        }
        if (obj instanceof JSONObject || obj instanceof JSONArray) {
            return obj;
        }
        if (obj instanceof Uri || obj instanceof File) {
            return obj.toString();
        }

        Class<?> cls = obj.getClass();
        if (isSkippedFrameworkType(cls)) {
            return "<skipped:" + cls.getName() + ">";
        }
        if (state.remainingBudget <= 0) {
            return "<budget_exhausted:" + cls.getSimpleName() + ">";
        }
        if (state.activeStack.containsKey(obj)) {
            return "<cycle:" + cls.getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(obj)) + ">";
        }
        if (depth > MAX_DEPTH) {
            return "<max_depth:" + cls.getName() + ">";
        }

        state.remainingBudget--;
        state.activeStack.put(obj, Boolean.TRUE);
        try {
            if (obj instanceof Collection<?>) {
                Collection<?> col = (Collection<?>) obj;
                JSONArray arr = new JSONArray();
                int idx = 0;
                for (Object item : col) {
                    if (idx >= MAX_COLLECTION_ITEMS) {
                        arr.put("<truncated total=" + col.size() + ">");
                        break;
                    }
                    arr.put(toJsonValue(item, depth + 1, state));
                    idx++;
                }
                return arr;
            }
            if (cls.isArray()) {
                int len = Array.getLength(obj);
                if (cls.getComponentType() == Byte.TYPE) {
                    return "<byte[" + len + "]>";
                }
                JSONArray arr = new JSONArray();
                int limit = Math.min(len, MAX_COLLECTION_ITEMS);
                for (int i = 0; i < limit; i++) {
                    arr.put(toJsonValue(Array.get(obj, i), depth + 1, state));
                }
                if (len > MAX_COLLECTION_ITEMS) {
                    arr.put("<truncated total=" + len + ">");
                }
                return arr;
            }
            if (obj instanceof Map<?, ?>) {
                Map<?, ?> map = (Map<?, ?>) obj;
                JSONObject mapJson = new JSONObject();
                int idx = 0;
                for (Map.Entry<?, ?> entry : map.entrySet()) {
                    if (idx >= MAX_COLLECTION_ITEMS) {
                        mapJson.put("_truncatedTotal", map.size());
                        break;
                    }
                    String key = String.valueOf(entry.getKey());
                    Object val = entry.getValue();
                    if (val != null) {
                        mapJson.put(key, toJsonValue(val, depth + 1, state));
                    }
                    idx++;
                }
                return mapJson;
            }

            JSONObject out = new JSONObject();
            out.put("__class", cls.getName());
            for (FieldMeta fm : getFieldsForClass(cls)) {
                Object val;
                try {
                    val = fm.field.get(obj);
                } catch (Throwable ignored) {
                    continue;
                }
                if (shouldOmitFieldValue(val, fm.keepZero)) {
                    continue;
                }
                if (val instanceof CharSequence) {
                    String s = val.toString();
                    out.put(fm.jsonKey, s);
                    Object parsed = tryParseEmbeddedJson(s);
                    if (parsed != null) {
                        out.put(fm.jsonKey + "$json", parsed);
                    }
                } else {
                    out.put(fm.jsonKey, toJsonValue(val, depth + 1, state));
                }
            }
            return out;
        } catch (Throwable t) {
            return "<error:" + cls.getSimpleName() + ":" + t.getClass().getSimpleName() + ">";
        } finally {
            state.activeStack.remove(obj);
        }
    }

    private static boolean shouldOmitFieldValue(Object val, boolean keepZero) {
        if (val == null) {
            return true;
        }
        if (val instanceof Boolean) {
            return !((Boolean) val);
        }
        if (val instanceof Number) {
            if (keepZero) {
                return false;
            }
            double d = ((Number) val).doubleValue();
            return d == 0.0d;
        }
        if (val instanceof CharSequence) {
            return ((CharSequence) val).length() == 0;
        }
        if (val instanceof Collection<?>) {
            return ((Collection<?>) val).isEmpty();
        }
        if (val instanceof Map<?, ?>) {
            return ((Map<?, ?>) val).isEmpty();
        }
        if (val.getClass().isArray()) {
            return Array.getLength(val) == 0;
        }
        return false;
    }

    private static List<FieldMeta> getFieldsForClass(Class<?> cls) {
        List<FieldMeta> cached = FIELD_CACHE.get(cls);
        if (cached != null) {
            return cached;
        }
        List<FieldMeta> list = new ArrayList<>();
        Set<String> seenNames = new HashSet<>();
        for (Class<?> c = cls; c != null && c != Object.class; c = c.getSuperclass()) {
            if (isSkippedFrameworkType(c)) {
                break;
            }
            Field[] declared;
            try {
                declared = c.getDeclaredFields();
            } catch (Throwable ignored) {
                continue;
            }
            for (Field f : declared) {
                int mod = f.getModifiers();
                if (Modifier.isStatic(mod)) {
                    continue;
                }
                String fn = f.getName();
                if (fn.startsWith("shadow$")) {
                    continue;
                }
                try {
                    f.setAccessible(true);
                } catch (Throwable ignored) {
                    continue;
                }
                String uniqueName = seenNames.add(fn) ? fn : c.getSimpleName() + "." + fn;
                list.add(new FieldMeta(f, uniqueName, extractSerializedName(f)));
            }
        }
        FIELD_CACHE.putIfAbsent(cls, list);
        return list;
    }

    private static String extractSerializedName(Field f) {
        try {
            for (Annotation a : f.getDeclaredAnnotations()) {
                if (GSON_SERIALIZED_NAME.equals(a.annotationType().getName())) {
                    Object v = a.annotationType().getMethod("value").invoke(a);
                    return v instanceof String ? (String) v : null;
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static boolean isSkippedFrameworkType(Class<?> cls) {
        String n = cls.getName();
        return n.startsWith("java.lang.Thread")
                || n.startsWith("java.lang.Class")
                || n.startsWith("java.lang.reflect.")
                || n.startsWith("java.io.")
                || n.startsWith("java.nio.")
                || n.startsWith("java.util.concurrent.")
                || n.startsWith("android.view.")
                || n.startsWith("android.widget.")
                || n.startsWith("android.graphics.")
                || n.startsWith("android.content.Context")
                || n.startsWith("android.app.")
                || n.startsWith("android.os.Handler")
                || n.startsWith("android.os.Looper")
                || n.startsWith("android.os.Binder")
                || n.startsWith("android.os.Parcelable$Creator")
                || n.startsWith("androidx.")
                || n.startsWith("io.reactivex.")
                || n.startsWith("kotlinx.coroutines.")
                || n.startsWith("com.squareup.wire.ProtoAdapter");
    }

    private static Object tryParseEmbeddedJson(String s) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        int len = t.length();
        if (len < 2 || len > 65536) {
            return null;
        }
        char first = t.charAt(0);
        char last = t.charAt(len - 1);
        if (!((first == '{' && last == '}') || (first == '[' && last == ']'))) {
            return null;
        }
        try {
            Object parsed = new JSONTokener(t).nextValue();
            if (parsed instanceof JSONObject || parsed instanceof JSONArray) {
                return parsed;
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static Object tryParseJsonOrString(String s) {
        if (s == null || s.isEmpty()) {
            return null;
        }
        Object parsed = tryParseEmbeddedJson(s);
        return parsed != null ? parsed : s;
    }

    private static String writeDumpBytes(Context ctx, String fileName, byte[] data) {
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                ContentResolver resolver = ctx.getContentResolver();
                ContentValues values = new ContentValues();
                values.put(MediaStore.MediaColumns.DISPLAY_NAME, fileName);
                values.put(MediaStore.MediaColumns.MIME_TYPE, "application/json");
                values.put(MediaStore.MediaColumns.RELATIVE_PATH, RELATIVE_DUMP_DIR);
                values.put(MediaStore.MediaColumns.IS_PENDING, 1);
                Uri item = resolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
                if (item != null) {
                    try (OutputStream out = resolver.openOutputStream(item)) {
                        if (out != null) {
                            out.write(data);
                            out.flush();
                            values.clear();
                            values.put(MediaStore.MediaColumns.IS_PENDING, 0);
                            resolver.update(item, values, null, null);
                            return "/sdcard/" + RELATIVE_DUMP_DIR + "/" + fileName;
                        }
                    } catch (Throwable t) {
                        try {
                            resolver.delete(item, null, null);
                        } catch (Throwable ignored) {
                        }
                        throw t;
                    }
                }
            } catch (Throwable t) {
                log("MediaStore.Downloads 写入失败，尝试回退路径: " + t);
            }
        }

        try {
            File pubDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Douyin/dumps");
            if (pubDir.exists() || pubDir.mkdirs()) {
                File f = new File(pubDir, fileName);
                try (FileOutputStream fos = new FileOutputStream(f)) {
                    fos.write(data);
                    fos.flush();
                    return f.getAbsolutePath();
                }
            }
        } catch (Throwable ignored) {
        }

        try {
            File extDir = new File(ctx.getExternalFilesDir(null), "dumps");
            if (extDir.exists() || extDir.mkdirs()) {
                File f = new File(extDir, fileName);
                try (FileOutputStream fos = new FileOutputStream(f)) {
                    fos.write(data);
                    fos.flush();
                    return f.getAbsolutePath();
                }
            }
        } catch (Throwable t) {
            log("回退外部私有目录写入失败: " + t);
        }
        return null;
    }

    private static String sanitizeForFilename(String raw, int maxLen) {
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        String cleaned = raw.replaceAll("[\\\\/:*?\"<>|\\s\\p{Cntrl}]+", "_");
        while (cleaned.startsWith("_")) {
            cleaned = cleaned.substring(1);
        }
        while (cleaned.endsWith("_")) {
            cleaned = cleaned.substring(0, cleaned.length() - 1);
        }
        if (cleaned.length() > maxLen) {
            cleaned = cleaned.substring(0, maxLen);
        }
        return cleaned;
    }

    private static void putIfNotNull(JSONObject obj, String key, Object val) {
        if (val == null) {
            return;
        }
        if (val instanceof CharSequence && ((CharSequence) val).length() == 0) {
            return;
        }
        try {
            obj.put(key, val);
        } catch (Throwable ignored) {
        }
    }

    private static int collectionSize(Object col) {
        if (col instanceof Collection<?>) {
            return ((Collection<?>) col).size();
        }
        if (col != null && col.getClass().isArray()) {
            return Array.getLength(col);
        }
        return 0;
    }

    private static Object callNoArgOrField(Object obj, String methodName, String fieldName) {
        Object res = callNoArg(obj, methodName);
        return res != null ? res : getFieldVal(obj, fieldName);
    }

    private static Object callNoArg(Object obj, String methodName) {
        if (obj == null) {
            return null;
        }
        try {
            return XposedHelpers.callMethod(obj, methodName);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static Object getFieldVal(Object obj, String fieldName) {
        if (obj == null) {
            return null;
        }
        try {
            return XposedHelpers.getObjectField(obj, fieldName);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static String safeStr(Object o) {
        if (o == null) {
            return null;
        }
        String s = String.valueOf(o);
        return (s.isEmpty() || "null".equals(s)) ? null : s;
    }

    private static boolean asBool(Object o) {
        return (o instanceof Boolean) && (Boolean) o;
    }

    private static int asInt(Object o, int def) {
        return (o instanceof Number) ? ((Number) o).intValue() : def;
    }

    private static long asLong(Object o, long def) {
        return (o instanceof Number) ? ((Number) o).longValue() : def;
    }

    private static void showToast(final Context ctx, final Activity activity, final String msg) {
        Runnable task = () -> {
            Context target = activity != null ? activity : ctx;
            if (target != null) {
                try {
                    Toast.makeText(target, msg, Toast.LENGTH_SHORT).show();
                } catch (Throwable ignored) {
                }
            }
        };
        if (activity != null) {
            activity.runOnUiThread(task);
        } else {
            new Handler(Looper.getMainLooper()).post(task);
        }
    }

    private static void log(String msg) {
        Log.i(TAG, msg);
        XposedBridge.log("[" + TAG + "] " + msg);
    }
}
