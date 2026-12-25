package com.qq.xposedtest;

import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes4.dex */
public class DouyinFeedFilterHook implements IXposedHookLoadPackage {
    private static final String CLS_FEED_ITEM_LIST = "com.ss.android.ugc.aweme.feed.model.FeedItemList";
    private static final String CLS_RAW_AD_EXT = "com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions";
    private static final boolean DEBUG_DUMP_KEPT = false;
    private static final boolean FILTER_AD = true;
    private static final boolean FILTER_AD_ANCHOR = true;
    private static final boolean FILTER_LIVE = true;
    private static final boolean FILTER_RAW_AD = true;
    private static final String GUARD_FIELD = "dyFilterProcessedSig";
    private static final String TAG = "DyFeedFilter";
    private static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private static volatile Class<?> rawAdExtCls;
    private volatile Boolean hasGetRoomIdMethod;
    private volatile Boolean hasIsAdMethod;
    private final AtomicBoolean hooked = new AtomicBoolean(false);
    private static final Set<Integer> KEEP_TYPES = new HashSet(Arrays.asList(0, 4, 107, 68, 151, 2));
    private static final Set<Integer> AD_ANCHOR_TYPES = new HashSet(Arrays.asList(2, 3, 4, 6, 7, 10, 13, 14, 17, 22, 1000, 13010, 13012, 13017, 13023, 13025, 13031, 13032, 13040, 13041, 13051, 13057, 13062, 13093, 13095, 13100, 20002, 90000, 90001));

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.ss.android.ugc.aweme".equals(lpparam.packageName) || !this.hooked.compareAndSet(false, true)) {
            return;
        }
        log("已注入 " + lpparam.packageName + "  白名单 KEEP_TYPES=" + KEEP_TYPES + " (FILTER_AD=true, FILTER_LIVE=true, FILTER_RAW_AD=true, DEBUG_DUMP_KEPT=false)");
        try {
            rawAdExtCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions", lpparam.classLoader);
        } catch (Throwable t) {
            log("找不到 AwemeRawAdExtensions,rawAd 判据不可用: " + t);
        }
        hookFeedItemList(lpparam.classLoader);
    }

    private void hookFeedItemList(ClassLoader cl) {
        try {
            Class<?> feedItemList = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.FeedItemList", cl);
            XC_MethodHook filterHook = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinFeedFilterHook.1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object result = param.getResult();
                    if (!(result instanceof List)) {
                        return;
                    }
                    DouyinFeedFilterHook.this.filterList(param.method.getName(), (List) result);
                }
            };
            String[] strArr = {"getItems", "getItemsNotNull", "getItemsP"};
            for (int i = 0; i < 3; i++) {
                String method = strArr[i];
                try {
                    XposedHelpers.findAndHookMethod(feedItemList, method, new Object[]{filterHook});
                    log("已 hook FeedItemList." + method + "()");
                } catch (Throwable t) {
                    log("hook FeedItemList." + method + " 失败: " + t);
                }
            }
        } catch (Throwable t2) {
            log("找不到 FeedItemList 类,hook 中止: " + t2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterList(String from, List<?> list) {
        synchronized (list) {
            long sigNow = signature(list);
            try {
                Object mark = XposedHelpers.getAdditionalInstanceField(list, "dyFilterProcessedSig");
                if ((mark instanceof Long) && ((Long) mark).longValue() == sigNow) {
                    return;
                }
            } catch (Throwable th) {
            }
            try {
                XposedHelpers.removeAdditionalInstanceField(list, "dyFilterProcessedSig");
            } catch (Throwable th2) {
            }
            int removed = 0;
            Map<Integer, Integer> removedTypes = new LinkedHashMap<>();
            try {
                Iterator<?> it = list.iterator();
                while (it.hasNext()) {
                    Object aweme = it.next();
                    if (aweme != null && shouldRemove(aweme)) {
                        int type = callInt(aweme, "getAwemeType");
                        removedTypes.merge(Integer.valueOf(type), 1, new BiFunction() { // from class: com.qq.xposedtest.DouyinFeedFilterHook$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiFunction
                            public final Object apply(Object obj, Object obj2) {
                                return Integer.valueOf(Integer.sum(((Integer) obj).intValue(), ((Integer) obj2).intValue()));
                            }
                        });
                        it.remove();
                        removed++;
                    }
                }
                try {
                    XposedHelpers.setAdditionalInstanceField(list, "dyFilterProcessedSig", Long.valueOf(signature(list)));
                } catch (Throwable th3) {
                }
                if (removed > 0) {
                    log(from + "() 过滤 " + removed + " 条,被删 type 分布=" + removedTypes);
                }
            } catch (Throwable t) {
                log(from + "() 过滤中断(已删 " + removed + " 条,标记未写,下次重扫): " + t);
            }
        }
    }

    private static long signature(List<?> list) {
        int size = list.size();
        int tail = 0;
        if (size > 0) {
            try {
                tail = System.identityHashCode(list.get(size - 1));
            } catch (Throwable th) {
            }
        }
        return (((long) size) << 32) | (((long) tail) & 4294967295L);
    }

    private boolean shouldRemove(Object aweme) {
        if (callBool(aweme, "getAd")) {
            return true;
        }
        if ((checkOptionalMethod(aweme, "isAd", true) && callBool(aweme, "isAd")) || rawAd(aweme) != null) {
            return true;
        }
        Object hit = adAnchor(aweme);
        if (hit != null) {
            log("按锚点删除: type=" + callInt(aweme, "getAwemeType") + " anchorType=" + intField(hit, "type") + " " + anchorLabel(hit));
            return true;
        }
        if (callBool(aweme, "isLive")) {
            return true;
        }
        if (checkOptionalMethod(aweme, "getRoomId", false) && callLong(aweme, "getRoomId") != 0) {
            return true;
        }
        int type = callInt(aweme, "getAwemeType");
        return (type == -1 || KEEP_TYPES.contains(Integer.valueOf(type))) ? false : true;
    }

    private boolean checkOptionalMethod(Object obj, String name, boolean isAdFlag) {
        Boolean cached = isAdFlag ? this.hasIsAdMethod : this.hasGetRoomIdMethod;
        if (cached != null) {
            return cached.booleanValue();
        }
        boolean exists = XposedHelpers.findMethodExactIfExists(obj.getClass(), name, new Object[0]) != null;
        if (isAdFlag) {
            this.hasIsAdMethod = Boolean.valueOf(exists);
        } else {
            this.hasGetRoomIdMethod = Boolean.valueOf(exists);
        }
        return exists;
    }

    private Object adAnchor(Object aweme) {
        Object single = getField(aweme, "anchorInfo");
        if (single != null && AD_ANCHOR_TYPES.contains(Integer.valueOf(intField(single, "type")))) {
            return single;
        }
        String[] strArr = {"anchors", "anchorList"};
        for (int i = 0; i < 2; i++) {
            String f = strArr[i];
            Object listObj = getField(aweme, f);
            if (listObj instanceof List) {
                for (Object a : (List) listObj) {
                    if (a != null && AD_ANCHOR_TYPES.contains(Integer.valueOf(intField(a, "type")))) {
                        return a;
                    }
                }
            }
        }
        return null;
    }

    private String anchorLabel(Object anchor) {
        String[] strArr = {"title", "keyword", "description", "titleTag"};
        for (int i = 0; i < 4; i++) {
            String f = strArr[i];
            String v = str(getField(anchor, f));
            if (v != null) {
                return f + "=" + v;
            }
        }
        return simple(anchor);
    }

    private int intField(Object o, String name) {
        try {
            Object v = XposedHelpers.getObjectField(o, name);
            if (v instanceof Number) {
                return ((Number) v).intValue();
            }
            return -1;
        } catch (Throwable th) {
            try {
                return XposedHelpers.getIntField(o, name);
            } catch (Throwable th2) {
                return -1;
            }
        }
    }

    private Object rawAd(Object aweme) {
        Class<?> cls = rawAdExtCls;
        if (cls == null) {
            return null;
        }
        try {
            return XposedHelpers.callStaticMethod(cls, "getAwemeRawAd", new Object[]{aweme});
        } catch (Throwable th) {
            return null;
        }
    }

    private void dumpIfCommercial(String from, Object aweme) {
        Object a;
        try {
            Object anchors = getField(aweme, "anchors");
            Object anchorInfo = getField(aweme, "anchorInfo");
            Object anchor = getField(aweme, "anchor");
            Object promotions = getField(aweme, "promotions");
            Object starAtlas = getField(aweme, "starAtlasInfo");
            Object commerce = getField(aweme, "commerce");
            String adOrderId = str(getField(aweme, "adOrderId"));
            boolean z = true;
            boolean hasAnchor = (!notEmpty(anchors) && anchorInfo == null && anchor == null) ? false : true;
            if (!hasAnchor && promotions == null && starAtlas == null && commerce == null && adOrderId == null) {
                return;
            }
            StringBuilder sb = new StringBuilder("[保留但带商业化] ");
            try {
                sb.append(from).append("() type=").append(callInt(aweme, "getAwemeType"));
                sb.append(" aid=").append(str(callObj(aweme, "getAid")));
                sb.append(" getAd=").append(callBool(aweme, "getAd"));
                StringBuilder sbAppend = sb.append(" rawAd=");
                if (rawAd(aweme) == null) {
                    z = false;
                }
                sbAppend.append(z);
                if (adOrderId != null) {
                    sb.append(" adOrderId=").append(adOrderId);
                }
                if (hasAnchor) {
                    if (anchorInfo != null) {
                        a = anchorInfo;
                    } else {
                        a = anchor != null ? anchor : ((List) anchors).get(0);
                    }
                    sb.append(" anchorType=").append(intField(a, "type")).append(" ").append(anchorLabel(a));
                }
                if (promotions != null) {
                    sb.append(" promotions=").append(typeName(promotions));
                }
                if (starAtlas != null) {
                    sb.append(" starAtlas=1");
                }
                if (commerce != null) {
                    sb.append(" commerce=").append(typeName(commerce));
                }
                String desc = str(callObj(aweme, "getDesc"));
                if (desc != null) {
                    sb.append(" desc=").append(desc.length() > 24 ? desc.substring(0, 24) : desc);
                }
                log(sb.toString());
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
        }
    }

    private boolean notEmpty(Object o) {
        return (o instanceof List) && !((List) o).isEmpty();
    }

    private String typeName(Object o) {
        if (o == null) {
            return "null";
        }
        if (o instanceof List) {
            List<?> l = (List) o;
            return "List[" + l.size() + "]" + ((l.isEmpty() || l.get(0) == null) ? "" : "/" + simple(l.get(0)));
        }
        return simple(o);
    }

    private String simple(Object o) {
        String n = o.getClass().getName();
        int i = n.lastIndexOf(46);
        return i < 0 ? n : n.substring(i + 1);
    }

    private String str(Object o) {
        if (o == null) {
            return null;
        }
        String s = String.valueOf(o);
        if (s.isEmpty()) {
            return null;
        }
        return s;
    }

    private Object getField(Object o, String name) {
        try {
            return XposedHelpers.getObjectField(o, name);
        } catch (Throwable th) {
            return null;
        }
    }

    private Object callObj(Object o, String m) {
        try {
            return XposedHelpers.callMethod(o, m, new Object[0]);
        } catch (Throwable th) {
            return null;
        }
    }

    private boolean callBool(Object o, String m) {
        try {
            Object r = XposedHelpers.callMethod(o, m, new Object[0]);
            return (r instanceof Boolean) && ((Boolean) r).booleanValue();
        } catch (Throwable th) {
            return false;
        }
    }

    private long callLong(Object o, String m) {
        try {
            Object r = XposedHelpers.callMethod(o, m, new Object[0]);
            if (r instanceof Number) {
                return ((Number) r).longValue();
            }
            return 0L;
        } catch (Throwable th) {
            return 0L;
        }
    }

    private int callInt(Object o, String m) {
        try {
            Object r = XposedHelpers.callMethod(o, m, new Object[0]);
            if (r instanceof Number) {
                return ((Number) r).intValue();
            }
            return -1;
        } catch (Throwable th) {
            return -1;
        }
    }

    private void log(String msg) {
        Log.i("DyFeedFilter", msg);
        XposedBridge.log("[DyFeedFilter] " + msg);
    }
}
