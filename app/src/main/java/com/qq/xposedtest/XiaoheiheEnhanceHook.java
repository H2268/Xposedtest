package com.qq.xposedtest;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.net.Uri;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: XiaoheiheEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u001a\u001a\u00020\nH\u0002J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/qq/xposedtest/XiaoheiheEnhanceHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "hooked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "cleaningClip", "Ljava/lang/ThreadLocal;", "", "logI", "", "msg", "", "handleLoadPackage", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookSplashAndInnerAds", "cl", "Ljava/lang/ClassLoader;", "hookCornerAndBubbleAds", "hookBannerAds", "hookFeedAdFilter", "isFeedAdItem", "item", "", "hookBlockUpdate", "hookClipboardClean", "cleanUrl", "url", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XiaoheiheEnhanceHook implements IXposedHookLoadPackage {
    /* private */ static final String CLS_ADS_BANNER_LIST = "com.max.xiaoheihe.bean.AdsBannerListObj";
    /* private */ static final String CLS_ADS_INFO = "com.max.xiaoheihe.bean.AdsInfoObj";
    /* private */ static final String CLS_ADS_INFOS = "com.max.xiaoheihe.bean.AdsInfosObj";
    /* private */ static final String CLS_ADS_LOADER = "com.max.xiaoheihe.module.ads.e";
    /* private */ static final String CLS_ADS_MANAGER_COMPANION = "com.max.common.common.ads.AdsManager$a";
    /* private */ static final String CLS_BBS_LINK_LIST_RESULT = "com.max.xiaoheihe.bean.bbs.BBSLinkListResultObj";
    /* private */ static final String CLS_CHECK_VERSION = "com.max.xiaoheihe.bean.account.CheckVersionObj";
    /* private */ static final String CLS_HASHTAG_LINK_LIST_RESULT = "com.max.xiaoheihe.bean.bbs.HashtagLinkListResultObj";
    /* private */ static final String CLS_NEWS_LINK_LIST_RESULT = "com.max.xiaoheihe.bean.news.LinkListResultObj";
    /* private */ static final String CLS_OVERALL_AD_INFO = "com.max.xiaoheihe.bean.ads.OverallAdInfo";
    /* private */ static final boolean ENABLE_BANNER_AD = true;
    /* private */ static final boolean ENABLE_BLOCK_UPDATE = true;
    /* private */ static final boolean ENABLE_CLEAN_SHARE_LINK = true;
    /* private */ static final boolean ENABLE_CORNER_AND_BUBBLE_AD = true;
    /* private */ static final boolean ENABLE_FEED_AD_FILTER = true;
    /* private */ static final boolean ENABLE_SPLASH_AND_INNER_AD = true;
    /* private */ static final String TAG = "XiaoheiheEnhanceHook";
    /* private */ static final String TARGET_PKG = "com.max.xiaoheihe";
    /* private */ static final Set<String> AD_CONTENT_TYPES = SetsKt.setOf(new String[]{"23", "26", "27", "28", "29"});
    /* private */ static final Set<String> TRACKING_QUERY_KEYS = SetsKt.setOf(new String[]{"share_id", "heybox_id", "share_source", "share_user", "share_from", "from", "src", "channel", "utm_source", "utm_medium", "utm_campaign"});
    /* private */ static final Regex HEYBOX_URL_REGEX = new Regex("https?://[^\\s\"'<>]*(?:xiaoheihe\\.cn|heybox\\.cn|max-c\\.com)[^\\s\"'<>]*", RegexOption.IGNORE_CASE);
    /* private */ final AtomicBoolean hooked = new AtomicBoolean(false);
    /* private */ final ThreadLocal<Boolean> cleaningClip = new ThreadLocal<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("XiaoheiheEnhanceHook", msg);
        XposedBridge.log("[XiaoheiheEnhanceHook] " + msg);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (Intrinsics.areEqual(lpparam.packageName, "com.max.xiaoheihe") && Intrinsics.areEqual(lpparam.processName, "com.max.xiaoheihe") && this.hooked.compareAndSet(false, true)) {
            ClassLoader cl = lpparam.classLoader;
            logI("Injected into " + lpparam.processName);
            Intrinsics.checkNotNull(cl);
            hookSplashAndInnerAds(cl);
            hookCornerAndBubbleAds(cl);
            hookBannerAds(cl);
            hookFeedAdFilter(cl);
            hookBlockUpdate(cl);
            hookClipboardClean();
        }
    }

    /* private */ final void hookSplashAndInnerAds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class<?> clsLoadClass = cl.loadClass("com.max.xiaoheihe.bean.AdsInfosObj");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookSplashAndInnerAds$1$returnEmpty$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(CollectionsKt.emptyList());
                }
            };
            XposedHelpers.findAndHookMethod(clsLoadClass, "getOpen_screen", new Object[]{xC_MethodHook});
            XposedHelpers.findAndHookMethod(clsLoadClass, "getInner_ads", new Object[]{xC_MethodHook});
            logI("Hooked AdsInfosObj (getOpen_screen & getInner_ads -> empty)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XiaoheiheEnhanceHook", "hookAdsInfosObj failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XiaoheiheEnhanceHook xiaoheiheEnhanceHook = this;
            Class<?> clsLoadClass2 = cl.loadClass("com.max.xiaoheihe.module.ads.e");
            Class<?> clsLoadClass3 = cl.loadClass("com.max.xiaoheihe.bean.AdsInfoObj");
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass2.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (Modifier.isStatic(method.getModifiers()) && Intrinsics.areEqual(method.getReturnType(), clsLoadClass3)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1 && (Intrinsics.areEqual(parameterTypes[0], Boolean.TYPE) || Intrinsics.areEqual(parameterTypes[0], String.class))) {
                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookSplashAndInnerAds$3$1
                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                param.setResult((Object) null);
                            }
                        });
                        i++;
                    }
                }
            }
            xiaoheiheEnhanceHook.logI("Hooked Splash/Fullscreen ad loader (com.max.xiaoheihe.module.ads.e, methods=" + i + ")");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("XiaoheiheEnhanceHook", "hookSplashAdLoader failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.max.common.common.ads.AdsManager$a"), "a", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookSplashAndInnerAds$5$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(false);
                }
            }});
            logI("Hooked AdsManager$a.a -> false");
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
        if (thM3562exceptionOrNullimpl3 != null) {
            Log.w("XiaoheiheEnhanceHook", "hookAdsManager skipped: " + thM3562exceptionOrNullimpl3.getMessage());
        }
    }

    /* private */ final void hookCornerAndBubbleAds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class<?> clsLoadClass = cl.loadClass("com.max.xiaoheihe.bean.ads.OverallAdInfo");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookCornerAndBubbleAds$1$returnNull$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            };
            XposedHelpers.findAndHookMethod(clsLoadClass, "getHome_corner_ad", new Object[]{xC_MethodHook});
            XposedHelpers.findAndHookMethod(clsLoadClass, "getBubble_ad", new Object[]{xC_MethodHook});
            logI("Hooked OverallAdInfo (home_corner_ad & bubble_ad -> null)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XiaoheiheEnhanceHook", "hookOverallAdInfo failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookBannerAds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.max.xiaoheihe.bean.AdsBannerListObj"), "getBanners", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookBannerAds$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(CollectionsKt.emptyList());
                }
            }});
            logI("Hooked AdsBannerListObj.getBanners -> empty");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XiaoheiheEnhanceHook", "hookAdsBannerList failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.max.xiaoheihe.bean.bbs.HashtagLinkListResultObj"), "getAds_banner", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookBannerAds$3$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(CollectionsKt.emptyList());
                }
            }});
            logI("Hooked HashtagLinkListResultObj.getAds_banner -> empty");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("XiaoheiheEnhanceHook", "hookHashtagAdsBanner skipped: " + thM3562exceptionOrNullimpl2.getMessage());
        }
    }

    /* private */ final void hookFeedAdFilter(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookFeedAdFilter$filterHook$1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Class<?> cls;
                Intrinsics.checkNotNullParameter(param, "param");
                Object result = param.getResult();
                String simpleName = null;
                List list = result instanceof List ? (List) result : null;
                if (list == null || list.isEmpty()) {
                    return;
                }
                boolean hasAd = false;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (XiaoheiheEnhanceHook.this.isFeedAdItem(it.next())) {
                        hasAd = true;
                        break;
                    }
                }
                if (hasAd) {
                    ArrayList filtered = new ArrayList(list.size());
                    int removed = 0;
                    for (Object item : list) {
                        if (XiaoheiheEnhanceHook.this.isFeedAdItem(item)) {
                            removed++;
                        } else {
                            filtered.add(item);
                        }
                    }
                    param.setResult(filtered);
                    if (removed > 0) {
                        XiaoheiheEnhanceHook xiaoheiheEnhanceHook = XiaoheiheEnhanceHook.this;
                        Object obj = param.thisObject;
                        if (obj != null && (cls = obj.getClass()) != null) {
                            simpleName = cls.getSimpleName();
                        }
                        xiaoheiheEnhanceHook.logI("Filtered " + removed + " feed ad(s) from " + simpleName);
                    }
                }
            }
        };
        for (String clsName : CollectionsKt.listOf(new String[]{"com.max.xiaoheihe.bean.bbs.BBSLinkListResultObj", "com.max.xiaoheihe.bean.news.LinkListResultObj", "com.max.xiaoheihe.bean.bbs.HashtagLinkListResultObj"})) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Class<?> clsLoadClass = cl.loadClass(clsName);
                XposedHelpers.findAndHookMethod(clsLoadClass, "getLinks", new Object[]{xC_MethodHook});
                logI("Hooked " + clsLoadClass.getSimpleName() + ".getLinks feed ad filter");
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.w("XiaoheiheEnhanceHook", "hookFeedAdFilter " + clsName + " failed: " + thM3562exceptionOrNullimpl.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFeedAdItem(Object item) {
        Object objM3559constructorimpl = null;
        if (item == null) {
            return false;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XiaoheiheEnhanceHook xiaoheiheEnhanceHook = this;
            Object objCallMethod = XposedHelpers.callMethod(item, "getContent_type", new Object[0]);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof String ? (String) objCallMethod : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        String contentType = (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
        return contentType != null && AD_CONTENT_TYPES.contains(contentType);
    }

    /* private */ final void hookBlockUpdate(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class<?> clsLoadClass = cl.loadClass("com.max.xiaoheihe.bean.account.CheckVersionObj");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookBlockUpdate$1$returnZero$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult("0");
                }
            };
            XposedHelpers.findAndHookMethod(clsLoadClass, "getNeed_update", new Object[]{xC_MethodHook});
            XposedHelpers.findAndHookMethod(clsLoadClass, "getForce_push", new Object[]{xC_MethodHook});
            XposedHelpers.findAndHookMethod(clsLoadClass, "getBeta_test", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookBlockUpdate$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            }});
            logI("Hooked CheckVersionObj (need_update/force_push=0, beta_test=null)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XiaoheiheEnhanceHook", "hookCheckVersion failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookClipboardClean() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XiaoheiheEnhanceHook xiaoheiheEnhanceHook = this;
            XposedHelpers.findAndHookMethod(ClipboardManager.class, "setPrimaryClip", new Object[]{ClipData.class, new XiaoheiheEnhanceHook$hookClipboardClean$1$1(xiaoheiheEnhanceHook)});
            xiaoheiheEnhanceHook.logI("Hooked ClipboardManager.setPrimaryClip");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XiaoheiheEnhanceHook", "hookClipboardClean failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cleanUrl(String url) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XiaoheiheEnhanceHook xiaoheiheEnhanceHook = this;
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
            XiaoheiheEnhanceHook xiaoheiheEnhanceHook2 = this;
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
