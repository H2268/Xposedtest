package com.qq.xposedtest;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.net.Uri;
import android.util.Log;
import android.view.Window;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MaimaiEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u000b\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J,\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\f\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000bH\u0002J \u0010\u001f\u001a\u00020\u000f2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030!2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u001cH\u0002J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010&\u001a\u00020\u000fH\u0002J\u0010\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011H\u0002J\u0010\u0010)\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/qq/xposedtest/MaimaiEnhanceHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "hooked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cleaningClip", "Ljava/lang/ThreadLocal;", "", "listFieldsCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "", "Ljava/lang/reflect/Field;", "logI", "", "msg", "", "handleLoadPackage", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookSplashAndFabAd", "cl", "Ljava/lang/ClassLoader;", "hookAdData", "hookGsonFeedAndAdFilter", "sanitizeDeserializedObject", "obj", "", "feedV5Cls", "adShowRespCls", "filterFeedListIfNeeded", "list", "", "isMaimaiAdFeed", "feed", "hookScreenshotAndSecureUnlock", "hookBlockUpdateDialog", "hookClipboardClean", "cleanMaimaiText", "text", "cleanUrl", "url", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MaimaiEnhanceHook implements IXposedHookLoadPackage {
    private static final String CLS_AD_CACHE_DATA = "com.taou.maimai.pojo.AdResp$CacheData";
    private static final String CLS_AD_DATA = "com.taou.maimai.feed.explore.pojo.AdData";
    private static final String CLS_AD_RESP = "com.taou.maimai.pojo.AdResp";
    private static final String CLS_AD_SHOW_RESP = "com.taou.maimai.pojo.AdShow$Resp";
    private static final String CLS_FEED_V5 = "com.taou.maimai.feed.explore.pojo.FeedV5";
    private static final String CLS_GSON = "com.google.gson.Gson";
    private static final String CLS_JSON_READER = "com.google.gson.stream.JsonReader";
    private static final String CLS_SCREENSHOT_OBSERVER = "com.taou.maimai.listener.ScreenshotDetectionLifecycleObserver";
    private static final String CLS_SPLASH_AD_RESP = "com.taou.maimai.pojo.SplashAd$Resp";
    private static final String CLS_TYPE_TOKEN = "com.google.gson.reflect.TypeToken";
    private static final String CLS_UPDATE_APK = "com.taou.maimai.tools.UpdateApk";
    private static final boolean ENABLE_BLOCK_UPDATE = true;
    private static final boolean ENABLE_CLEAN_SHARE_LINK = true;
    private static final boolean ENABLE_FEED_AD_FILTER = true;
    private static final boolean ENABLE_SCREENSHOT_UNLOCK = true;
    private static final boolean ENABLE_SPLASH_AND_FAB_AD = true;
    private static final String TAG = "MaimaiEnhanceHook";
    private static final String TARGET_PKG = "com.taou.maimai";
    private static final Set<String> TRACKING_QUERY_KEYS = SetsKt.setOf(new String[]{"u", "uid", "share_uid", "fr", "from", "channel", "track_id", "share_id", "share_channel", "s", "src", "utm_source", "utm_medium", "utm_campaign"});
    private static final Regex MAIMAI_URL_REGEX = new Regex("https?://[^\\s\"'<>]*maimai\\.cn[^\\s\"'<>]*", RegexOption.IGNORE_CASE);
    private final AtomicBoolean hooked = new AtomicBoolean(false);
    private final ThreadLocal<Boolean> cleaningClip = new ThreadLocal<>();
    private final ConcurrentHashMap<Class<?>, List<Field>> listFieldsCache = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("MaimaiEnhanceHook", msg);
        XposedBridge.log("[MaimaiEnhanceHook] " + msg);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (Intrinsics.areEqual(lpparam.packageName, "com.taou.maimai") && Intrinsics.areEqual(lpparam.processName, "com.taou.maimai") && this.hooked.compareAndSet(false, true)) {
            ClassLoader cl = lpparam.classLoader;
            logI("Injected into " + lpparam.processName);
            Intrinsics.checkNotNull(cl);
            hookSplashAndFabAd(cl);
            hookAdData(cl);
            hookGsonFeedAndAdFilter(cl);
            hookScreenshotAndSecureUnlock(cl);
            hookBlockUpdateDialog(cl);
            hookClipboardClean();
        }
    }

    private final void hookSplashAndFabAd(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.taou.maimai.pojo.SplashAd$Resp");
            XposedHelpers.findAndHookMethod(clsLoadClass, "getAdList", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookSplashAndFabAd$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(CollectionsKt.emptyList());
                }
            }});
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookSplashAndFabAd$1$returnNull$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            };
            for (String str : CollectionsKt.listOf(new String[]{"getSplashAd", "getFabAd"})) {
                try {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, str, new Object[]{xC_MethodHook}));
                } catch (Throwable th) {
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            }
            maimaiEnhanceHook.logI("Hooked SplashAd$Resp (adList/splashAd/fabAd)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("MaimaiEnhanceHook", "hookSplashAdResp failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook2 = this;
            Class<?> clsLoadClass2 = cl.loadClass("com.taou.maimai.pojo.AdResp$CacheData");
            XposedHelpers.findAndHookMethod(clsLoadClass2, "getCacheAd", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookSplashAndFabAd$3$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            }});
            XC_MethodHook xC_MethodHook2 = new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookSplashAndFabAd$3$returnEmpty$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(CollectionsKt.emptyList());
                }
            };
            try {
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass2, "getCacheImgList", new Object[]{xC_MethodHook2}));
            } catch (Throwable th3) {
                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
            }
            try {
                Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass2, "getCacheVideoList", new Object[]{xC_MethodHook2}));
            } catch (Throwable th4) {
                Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
            }
            maimaiEnhanceHook2.logI("Hooked AdResp$CacheData (cacheAd=null, cacheLists=empty)");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th5) {
            Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("MaimaiEnhanceHook", "hookAdCacheData failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
        try {
            Result.Companion companion11 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.taou.maimai.pojo.AdResp"), "getExpireTime", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookSplashAndFabAd$5$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(0L);
                }
            }});
            logI("Hooked AdResp.getExpireTime -> 0");
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th6) {
            Result.Companion companion12 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
        if (thM3562exceptionOrNullimpl3 != null) {
            Log.w("MaimaiEnhanceHook", "hookAdResp failed: " + thM3562exceptionOrNullimpl3.getMessage());
        }
    }

    private final void hookAdData(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.taou.maimai.feed.explore.pojo.AdData"), "isEmpty", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookAdData$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(true);
                }
            }});
            logI("Hooked AdData.isEmpty -> true");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("MaimaiEnhanceHook", "hookAdData failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final void hookGsonFeedAndAdFilter(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        Object objM3559constructorimpl4 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final MaimaiEnhanceHook maimaiEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.google.gson.Gson");
            Class<?> clsLoadClass2 = cl.loadClass("com.google.gson.stream.JsonReader");
            Class<?> clsLoadClass3 = cl.loadClass("com.google.gson.reflect.TypeToken");
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.taou.maimai.feed.explore.pojo.FeedV5"));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Object obj = null;
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            final Class cls = (Class) objM3559constructorimpl2;
            try {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.taou.maimai.pojo.AdShow$Resp"));
            } catch (Throwable th2) {
                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            if (!com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                obj = objM3559constructorimpl3;
            }
            final Class cls2 = (Class) obj;
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookGsonFeedAndAdFilter$1$hookCallback$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object res = param.getResult();
                    if (res == null) {
                        return;
                    }
                    MaimaiEnhanceHook.this.sanitizeDeserializedObject(res, cls, cls2);
                }
            };
            try {
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XposedHelpers.findAndHookMethod(clsLoadClass, "fromJson", new Object[]{clsLoadClass2, clsLoadClass3, xC_MethodHook});
                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
            } catch (Throwable th3) {
                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
                objM3559constructorimpl4 = false;
            }
            boolean zBooleanValue = ((Boolean) objM3559constructorimpl4).booleanValue();
            if (!zBooleanValue) {
                XposedHelpers.findAndHookMethod(clsLoadClass, "fromJson", new Object[]{clsLoadClass2, Type.class, xC_MethodHook});
            }
            maimaiEnhanceHook.logI("Hooked Gson.fromJson leaf (typeToken=" + zBooleanValue + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("MaimaiEnhanceHook", "hookGsonFeedAndAdFilter failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sanitizeDeserializedObject(Object obj, Class<?> feedV5Cls, Class<?> adShowRespCls) {
        Object objM3559constructorimpl = null;
        if (adShowRespCls != null && adShowRespCls.isInstance(obj)) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                MaimaiEnhanceHook maimaiEnhanceHook = this;
                Object objectField = XposedHelpers.getObjectField(obj, "adList");
                List list = TypeIntrinsics.isMutableList(objectField) ? (List) objectField : null;
                List list2 = list;
                if (!(list2 == null || list2.isEmpty())) {
                    int size = list.size();
                    list.clear();
                    maimaiEnhanceHook.logI("Cleared " + size + " ad(s) from AdShow$Resp");
                }
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (feedV5Cls == null) {
            return;
        }
        if (TypeIntrinsics.isMutableList(obj)) {
            filterFeedListIfNeeded((List) obj, feedV5Cls);
            return;
        }
        Class<?> cls = obj.getClass();
        String name = cls.getName();
        Intrinsics.checkNotNull(name);
        if (com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "java.", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "android.", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "kotlin.", false, 2, (Object) null)) {
            return;
        }
        ConcurrentHashMap<Class<?>, List<Field>> concurrentHashMap = this.listFieldsCache;
        final Function1 function1 = new Function1() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return MaimaiEnhanceHook.sanitizeDeserializedObject$lambda$17((Class) obj2);
            }
        };
        List<Field> listComputeIfAbsent = concurrentHashMap.computeIfAbsent(cls, new Function() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return MaimaiEnhanceHook.sanitizeDeserializedObject$lambda$18(function1, obj2);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listComputeIfAbsent, "computeIfAbsent(...)");
        for (Field f : listComputeIfAbsent) {
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                MaimaiEnhanceHook maimaiEnhanceHook2 = this;
                Object obj2 = f.get(obj);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(TypeIntrinsics.isMutableList(obj2) ? (List) obj2 : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            List<?> list3 = (List) objM3559constructorimpl;
            if (list3 != null) {
                filterFeedListIfNeeded(list3, feedV5Cls);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List sanitizeDeserializedObject$lambda$18(Function1 $tmp0, Object p0) {
        return (List) $tmp0.invoke(p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List sanitizeDeserializedObject$lambda$17(Class c) {
        Intrinsics.checkNotNullParameter(c, "c");
        ArrayList found = new ArrayList();
        for (Class cur = c; cur != null && !Intrinsics.areEqual(cur, Object.class); cur = cur.getSuperclass()) {
            Iterator it = ArrayIteratorKt.iterator(cur.getDeclaredFields());
            while (it.hasNext()) {
                Field f = (Field) it.next();
                if (!Modifier.isStatic(f.getModifiers()) && List.class.isAssignableFrom(f.getType())) {
                    f.setAccessible(true);
                    found.add(f);
                }
            }
        }
        return found;
    }

    private final void filterFeedListIfNeeded(List<?> list, Class<?> feedV5Cls) {
        Object firstNonNull;
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                firstNonNull = null;
                break;
            }
            firstNonNull = it.next();
        } while (!(firstNonNull != null));
        if (firstNonNull != null && feedV5Cls.isInstance(firstNonNull)) {
            int removed = 0;
            Iterator<?> it2 = list.iterator();
            while (it2.hasNext()) {
                Object item = it2.next();
                if (item != null && isMaimaiAdFeed(item)) {
                    it2.remove();
                    removed++;
                }
            }
            if (removed > 0) {
                logI("Filtered " + removed + " FeedV5 ad card(s)");
            }
        }
    }

    private final boolean isMaimaiAdFeed(Object feed) {
        Object objM3559constructorimpl = null;
        Object cardUniversal;
        Object ad;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook = this;
            Object objCallMethod = XposedHelpers.callMethod(feed, "isAD", new Object[0]);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof Boolean ? (Boolean) objCallMethod : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        boolean isAd = Intrinsics.areEqual(objM3559constructorimpl, (Object) true);
        if (isAd) {
            return true;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook2 = this;
            cardUniversal = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.getObjectField(feed, "cardUniversal"));
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            cardUniversal = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(cardUniversal)) {
            cardUniversal = null;
        }
        if (cardUniversal == null) {
            return false;
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook3 = this;
            ad = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.getObjectField(cardUniversal, "ad"));
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            ad = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(ad)) {
            ad = null;
        }
        if (ad != null) {
            return true;
        }
        try {
            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook4 = this;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.getObjectField(cardUniversal, "adCard"));
        } catch (Throwable th4) {
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
        }
        Object adCard = com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? null : objM3559constructorimpl2;
        return adCard != null;
    }

    private final void hookScreenshotAndSecureUnlock(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            logI("Hooked ScreenshotDetectionLifecycleObserver.onStart (" + XposedBridge.hookAllMethods(cl.loadClass("com.taou.maimai.listener.ScreenshotDetectionLifecycleObserver"), "onStart", new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookScreenshotAndSecureUnlock$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            }).size() + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("MaimaiEnhanceHook", "hookScreenshotObserver failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(Window.class, "setFlags", new Object[]{Integer.TYPE, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookScreenshotAndSecureUnlock$3$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.args[0];
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    if (num == null) {
                        return;
                    }
                    int flags = num.intValue();
                    Object obj2 = param.args[1];
                    Integer num2 = obj2 instanceof Integer ? (Integer) obj2 : null;
                    if (num2 == null) {
                        return;
                    }
                    int mask = num2.intValue();
                    if ((flags & 8192) != 0) {
                        param.args[0] = Integer.valueOf(flags & (-8193));
                        param.args[1] = Integer.valueOf(mask & (-8193));
                    }
                }
            }});
            XposedHelpers.findAndHookMethod(Window.class, "addFlags", new Object[]{Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookScreenshotAndSecureUnlock$3$2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.args[0];
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    if (num == null) {
                        return;
                    }
                    int flags = num.intValue();
                    if ((flags & 8192) != 0) {
                        param.args[0] = Integer.valueOf(flags & (-8193));
                    }
                }
            }});
            logI("Hooked Window FLAG_SECURE strip");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("MaimaiEnhanceHook", "hookWindowFlagSecure failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
    }

    private final void hookBlockUpdateDialog(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final MaimaiEnhanceHook maimaiEnhanceHook = this;
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(cl.loadClass("com.taou.maimai.tools.UpdateApk").getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers())) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1 && Intrinsics.areEqual(parameterTypes[0], Boolean.TYPE) && Intrinsics.areEqual(method.getReturnType(), Void.TYPE)) {
                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookBlockUpdateDialog$1$1
                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                MaimaiEnhanceHook maimaiEnhanceHook2 = MaimaiEnhanceHook.this;
                                Object[] objArr = param.args;
                                maimaiEnhanceHook2.logI("Blocked Maimai update dialog (force=" + (objArr != null ? ArraysKt.firstOrNull(objArr) : null) + ")");
                                param.setResult((Object) null);
                            }
                        });
                        i++;
                    }
                }
            }
            maimaiEnhanceHook.logI("Hooked UpdateApk dialog block (" + i + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("MaimaiEnhanceHook", "hookBlockUpdateDialog failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final void hookClipboardClean() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final MaimaiEnhanceHook maimaiEnhanceHook = this;
            XposedHelpers.findAndHookMethod(ClipboardManager.class, "setPrimaryClip", new Object[]{ClipData.class, new XC_MethodHook() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$hookClipboardClean$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    CharSequence text;
                    String raw;
                    String label;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual(MaimaiEnhanceHook.this.cleaningClip.get(), (Object) true)) {
                        return;
                    }
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    ClipData clip = objFirstOrNull instanceof ClipData ? (ClipData) objFirstOrNull : null;
                    if (clip != null && clip.getItemCount() > 0) {
                        ClipData.Item itemAt = clip.getItemAt(0);
                        if (itemAt == null || (text = itemAt.getText()) == null || (raw = text.toString()) == null || !StringsKt.contains((CharSequence) raw, (CharSequence) "maimai.cn", true)) {
                            return;
                        }
                        String cleaned = MaimaiEnhanceHook.this.cleanMaimaiText(raw);
                        if (Intrinsics.areEqual(cleaned, raw)) {
                            return;
                        }
                        MaimaiEnhanceHook.this.cleaningClip.set(true);
                        try {
                            Object[] objArr2 = param.args;
                            ClipDescription description = clip.getDescription();
                            CharSequence _lbl = description != null ? description.getLabel() : null; label = _lbl != null ? _lbl.toString() : "";
                            objArr2[0] = ClipData.newPlainText(label, cleaned);
                            MaimaiEnhanceHook.this.logI("Cleaned Maimai share link in clipboard");
                        } finally {
                            MaimaiEnhanceHook.this.cleaningClip.set(false);
                        }
                    }
                }
            }});
            maimaiEnhanceHook.logI("Hooked ClipboardManager.setPrimaryClip");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("MaimaiEnhanceHook", "hookClipboardClean failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cleanMaimaiText(String text) {
        return MAIMAI_URL_REGEX.replace(text, new Function1() { // from class: com.qq.xposedtest.MaimaiEnhanceHook$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MaimaiEnhanceHook.cleanMaimaiText$lambda$33(MaimaiEnhanceHook.this, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cleanMaimaiText$lambda$33(MaimaiEnhanceHook this$0, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return this$0.cleanUrl(m.getValue());
    }

    private final String cleanUrl(String url) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Uri.parse(url));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Uri uri = (Uri) objM3559constructorimpl;
        if (uri == null) {
            return url;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            MaimaiEnhanceHook maimaiEnhanceHook2 = this;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(uri.getQueryParameterNames());
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Set<String> names = (Set) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? null : objM3559constructorimpl2);
        if (names == null || names.isEmpty()) {
            return url;
        }
        boolean changed = false;
        Uri.Builder builder = uri.buildUpon().clearQuery();
        for (String name : names) {
            Set<String> set = TRACKING_QUERY_KEYS;
            Intrinsics.checkNotNull(name);
            String lowerCase = name.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (set.contains(lowerCase)) {
                changed = true;
            } else {
                for (String v : uri.getQueryParameters(name)) {
                    builder.appendQueryParameter(name, v);
                }
            }
        }
        if (!changed) {
            return url;
        }
        String string = builder.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
