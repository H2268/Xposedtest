package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemAdCleanHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/qq/xposedtest/coloros/SystemAdCleanHook;", "", "<init>", "()V", "TAG", "", "hideViewClass", "", "cl", "Ljava/lang/ClassLoader;", "className", "prefKey", "installWeather", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "installCalendar", "installMarket", "installQuickSearch", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemAdCleanHook {
    public static final SystemAdCleanHook INSTANCE = new SystemAdCleanHook();
    private static final String TAG = "ColorOsAdClean";

    private SystemAdCleanHook() {
    }

    private final void hideViewClass(ClassLoader cl, String className, final String prefKey) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            SystemAdCleanHook systemAdCleanHook = this;
            final Class clsFindClass = XposedHelpers.findClass(className, cl);
            XposedHelpers.findAndHookMethod(View.class, "setVisibility", new Object[]{Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAdCleanHook$hideViewClass$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (clsFindClass.isInstance(param.thisObject) && ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, prefKey, false, 2, null)) {
                        param.args[0] = 8;
                    }
                }
            }});
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedBridge.hookAllConstructors(clsFindClass, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAdCleanHook$hideViewClass$1$2
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, prefKey, false, 2, null)) {
                        Object obj = param.thisObject;
                        View v = obj instanceof View ? (View) obj : null;
                        if (v == null) {
                            return;
                        }
                        v.setVisibility(8);
                    }
                }
            }));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("隐藏 View 失败 (" + className + "): " + thM3562exceptionOrNullimpl);
        }
    }

    public final void installWeather(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class clsFindClass = XposedHelpers.findClass("com.oplus.weather.ad.AdIntegrationHelper", cl);
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAdCleanHook$installWeather$1$returnFalse$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ad_weather_clean", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            };
            XposedBridge.hookAllMethods(clsFindClass, "isColorOsSplashAdMode", xC_MethodHook);
            XposedBridge.hookAllMethods(clsFindClass, "isRealmeAdLegacyMode", xC_MethodHook);
            XposedBridge.hookAllMethods(clsFindClass, "useSplashAdUnifiedMode", xC_MethodHook);
            log("已安装天气去广告 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("天气去广告 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(Activity.class, "startActivityForResult", new Object[]{Intent.class, Integer.TYPE, Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAdCleanHook$installWeather$3$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String scheme;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ad_weather_no_browser", false, 2, null)) {
                        Object obj = param.args[0];
                        Intent intent = obj instanceof Intent ? (Intent) obj : null;
                        if (intent == null) {
                            return;
                        }
                        String pkg = intent.getPackage();
                        String scheme2 = "";
                        if (pkg == null) {
                            ComponentName component = intent.getComponent();
                            pkg = component != null ? component.getPackageName() : null;
                            if (pkg == null) {
                                pkg = "";
                            }
                        }
                        Uri data = intent.getData();
                        if (data != null && (scheme = data.getScheme()) != null) {
                            String lowerCase = scheme.toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            if (lowerCase != null) {
                                scheme2 = lowerCase;
                            }
                        }
                        if (!Intrinsics.areEqual(pkg, "com.heytap.browser")) {
                            if (!Intrinsics.areEqual("android.intent.action.VIEW", intent.getAction())) {
                                return;
                            }
                            if (!Intrinsics.areEqual(scheme2, "http") && !Intrinsics.areEqual(scheme2, "https")) {
                                return;
                            }
                        }
                        param.setResult((Object) null);
                    }
                }
            }});
            log("已安装天气禁止跳浏览器 Hook");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            INSTANCE.log("天气禁止跳浏览器 Hook 失败: " + thM3562exceptionOrNullimpl2);
        }
    }

    public final void installCalendar(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            SystemAdCleanHook systemAdCleanHook = this;
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.android.calendar.ui.widget.InfoFlowWebView", cl), "loadUrl", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAdCleanHook$installCalendar$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ad_calendar_clean", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            });
            Intrinsics.checkNotNull(cl);
            systemAdCleanHook.hideViewClass(cl, "com.android.calendar.ui.widget.InfoFlowWebView", "ad_calendar_clean");
            systemAdCleanHook.hideViewClass(cl, "com.android.calendar.ui.main.calendar.month.banner.RecommendServiceCardBanner", "ad_calendar_clean");
            systemAdCleanHook.log("已安装日历去信息流 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("日历去信息流 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final void installMarket(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            SystemAdCleanHook systemAdCleanHook = this;
            String[] strArr = {"com.heytap.cdo.splash.domain.dto.v4.SplashWrapDtoV4", "com.heytap.cdo.common.domain.dto.config.SplashWrapDto"};
            for (int i = 0; i < 2; i++) {
                String str = strArr[i];
                try {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findClass(str, cl));
                } catch (Throwable th) {
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                    objM3559constructorimpl2 = null;
                }
                Class cls = (Class) objM3559constructorimpl2;
                if (cls != null) {
                    Iterator it = ArrayIteratorKt.iterator(cls.getDeclaredMethods());
                    while (it.hasNext()) {
                        Method method = (Method) it.next();
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                        if ((parameterTypes.length == 0) && List.class.isAssignableFrom(method.getReturnType())) {
                            XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAdCleanHook$installMarket$1$1
                                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ad_market_clean", false, 2, null)) {
                                        param.setResult(CollectionsKt.emptyList());
                                    }
                                }
                            });
                        }
                    }
                }
            }
            Intrinsics.checkNotNull(cl);
            systemAdCleanHook.hideViewClass(cl, "com.nearme.cards.widget.card.impl.FeatureRecommendCard", "ad_market_clean");
            systemAdCleanHook.hideViewClass(cl, "com.nearme.cards.widget.card.impl.FourAppsRecommendCard", "ad_market_clean");
            systemAdCleanHook.log("已安装软件商店去广告 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("软件商店去广告 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final void installQuickSearch(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        String[] strArr = {"com.heytap.quicksearchbox.ui.widget.HotAppRecommendView", "com.heytap.quicksearchbox.ui.widget.HotAppRecommendHorizontalView", "com.heytap.quicksearchbox.ui.widget.HotAppRecommendVerticalView", "com.heytap.quicksearchbox.ui.widget.advicesub.AliveAppRecommendView"};
        for (int i = 0; i < 4; i++) {
            String name = strArr[i];
            Intrinsics.checkNotNull(cl);
            hideViewClass(cl, name, "ad_search_clean");
        }
        log("已安装全局搜索去推荐卡片 Hook");
    }

    private final void log(String msg) {
        Log.i("ColorOsAdClean", msg);
        XposedBridge.log("[ColorOsAdClean] " + msg);
    }
}
