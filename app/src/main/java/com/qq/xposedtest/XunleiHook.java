package com.qq.xposedtest;

import android.app.Application;
import android.app.Dialog;
import android.app.Instrumentation;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.qq.xposedtest.coloros.ColorOsPrefs;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: XunleiHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/qq/xposedtest/XunleiHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookAds", "cl", "Ljava/lang/ClassLoader;", "hookCastWhitelistProbe", "log", "msg", "", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XunleiHook implements IXposedHookLoadPackage {
    /* private */ static final String PKG = "com.xunlei.downloadprovider";
    /* private */ static final String TAG = "XunleiHook";
    /* private */ static final AtomicBoolean installed = new AtomicBoolean(false);

    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (Intrinsics.areEqual(lpparam.packageName, "com.xunlei.downloadprovider")) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                final XunleiHook xunleiHook = this;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(Instrumentation.class, "callApplicationOnCreate", new Object[]{Application.class, new XC_MethodHook() { // from class: com.qq.xposedtest.XunleiHook$handleLoadPackage$1$1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object obj = param.args[0];
                        Application app = obj instanceof Application ? (Application) obj : null;
                        if (app != null && XunleiHook.installed.compareAndSet(false, true)) {
                            ClassLoader cl = app.getClassLoader();
                            if (cl == null) {
                                cl = lpparam.classLoader;
                            }
                            xunleiHook.log("SecNeo 壳已就绪，开始挂载迅雷 Hook (cl=" + cl.getClass().getName() + ")");
                            XunleiHook xunleiHook2 = xunleiHook;
                            Intrinsics.checkNotNull(cl);
                            xunleiHook2.hookAds(cl);
                            xunleiHook.hookCastWhitelistProbe(cl);
                        }
                    }
                }}));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                log("挂接 callApplicationOnCreate 失败: " + thM3562exceptionOrNullimpl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hookAds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Map loaderTargets;
        int i;
        Object obj;
        int i2;
        Object objM3559constructorimpl2 = null;
        int i3;
        ClassLoader classLoader = cl;
        int i4 = 2;
        Object obj2 = null;
        if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "xunlei_no_ads", false, 2, null)) {
            int i5 = 1;
            String[] adViewClasses = {"com.xunlei.downloadprovider.ad.downloaddetail.banner.banner.AdBannerView", "com.xunlei.downloadprovider.ad.downloaddetail.banner.banner.AdInfiniteView", "com.xunlei.downloadprovider.ad.common.IMAView", "com.xunlei.downloadprovider.ad.common.Hermes2IMAView"};
            final List adViewResolved = new ArrayList();
            int length = adViewClasses.length;
            int viewHookCount = 0;
            int i6 = 0;
            while (i6 < length) {
                String name = adViewClasses[i6];
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XunleiHook xunleiHook = this;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findClass(name, classLoader));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                    objM3559constructorimpl2 = null;
                }
                Class cls = (Class) objM3559constructorimpl2;
                if (cls == null) {
                    i3 = i5;
                } else {
                    adViewResolved.add(cls);
                    viewHookCount++;
                    try {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        XunleiHook xunleiHook2 = this;
                        i3 = i5;
                        try {
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedBridge.hookAllConstructors(cls, new XC_MethodHook() { // from class: com.qq.xposedtest.XunleiHook$hookAds$1$1
                                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "xunlei_no_ads", false, 2, null)) {
                                        Object obj3 = param.thisObject;
                                        View view = obj3 instanceof View ? (View) obj3 : null;
                                        if (view != null) {
                                            view.setVisibility(8);
                                        }
                                    }
                                }
                            }));
                        } catch (Throwable th2) {
                            Throwable th = th2;
                            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th3) {
                        Throwable th = th3;
                        i3 = i5;
                    }
                }
                i6++;
                i5 = i3;
            }
            int i7 = i5;
            if (!adViewResolved.isEmpty()) {
                try {
                    Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XunleiHook xunleiHook3 = this;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(View.class, "setVisibility", new Object[]{Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.XunleiHook$hookAds$2$1
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            boolean z = false;
                            Intrinsics.checkNotNullParameter(param, "param");
                            Object obj3 = param.thisObject;
                            if (obj3 == null || !ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "xunlei_no_ads", false, 2, null)) {
                                return;
                            }
                            Iterable iterable = adViewResolved;
                            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                Iterator it = iterable.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((Class) it.next()).isInstance(obj3)) {
                                            z = true;
                                            break;
                                        }
                                    } else {
                                        z = false;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                            }
                            if (z) {
                                param.args[0] = 8;
                            }
                        }
                    }}));
                } catch (Throwable th4) {
                    Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                }
            }
            Pair[] pairArr = new Pair[6];
            String[] strArr = new String[4];
            strArr[0] = "load";
            strArr[i7] = "loadAd";
            strArr[2] = "request";
            strArr[3] = "start";
            pairArr[0] = TuplesKt.to("com.xunlei.downloadprovider.ad.downloadcenter.DownloadCenterADLoadController", CollectionsKt.listOf((Object[]) strArr));
            String[] strArr2 = new String[4];
            strArr2[0] = "load";
            strArr2[i7] = "loadAd";
            strArr2[2] = "show";
            strArr2[3] = "request";
            pairArr[i7] = TuplesKt.to("com.xunlei.downloadprovider.ad.downloaddetail.banner.DownloadDetailBannerAdController", CollectionsKt.listOf((Object[]) strArr2));
            String[] strArr3 = new String[4];
            strArr3[0] = "load";
            strArr3[i7] = "loadAd";
            strArr3[2] = "show";
            strArr3[3] = "request";
            pairArr[2] = TuplesKt.to("com.xunlei.downloadprovider.ad.downloaddetail.banner.XpanDownloadDetailBannerAdController", CollectionsKt.listOf((Object[]) strArr3));
            String[] strArr4 = new String[4];
            strArr4[0] = "load";
            strArr4[i7] = "loadAd";
            strArr4[2] = "show";
            strArr4[3] = "showAd";
            pairArr[3] = TuplesKt.to("com.xunlei.downloadprovider.ad.common.adget.hermes2.XLInterstitialADHolder", CollectionsKt.listOf((Object[]) strArr4));
            String[] strArr5 = new String[2];
            strArr5[0] = "load";
            strArr5[i7] = "show";
            pairArr[4] = TuplesKt.to("com.xunlei.downloadprovider.ad.common.adget.hermes2.InterstitialAdProxyModel", CollectionsKt.listOf((Object[]) strArr5));
            String[] strArr6 = new String[2];
            strArr6[0] = "load";
            strArr6[i7] = "show";
            pairArr[5] = TuplesKt.to("com.xunlei.downloadprovider.ad.common.adget.hermes2.InteractBannerProxyModel", CollectionsKt.listOf((Object[]) strArr6));
            Map loaderTargets2 = MapsKt.mapOf(pairArr);
            int loaderHookCount = 0;
            for (Object _entryObj : loaderTargets2.entrySet()) { Map.Entry entry = (Map.Entry) _entryObj;
                String clsName = (String) entry.getKey();
                Iterable methodPrefixes = (List) entry.getValue();
                try {
                    Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XunleiHook xunleiHook4 = this;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findClass(clsName, classLoader));
                } catch (Throwable th5) {
                    Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = obj2;
                }
                Class cls2 = (Class) objM3559constructorimpl;
                if (cls2 != null) {
                    Iterator it = ArrayIteratorKt.iterator(cls2.getDeclaredMethods());
                    while (it.hasNext()) {
                        Method m = (Method) it.next();
                        if (Intrinsics.areEqual(m.getReturnType(), Void.TYPE)) {
                            Iterable iterable = methodPrefixes;
                            int i8 = 0;
                            if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
                                loaderTargets = loaderTargets2;
                                obj = obj2;
                                i = 2;
                                i2 = 0;
                            } else {
                                Iterator it2 = iterable.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        loaderTargets = loaderTargets2;
                                        obj = obj2;
                                        i = 2;
                                        i2 = 0;
                                        break;
                                    }
                                    String str = (String) it2.next();
                                    Iterable iterable2 = iterable;
                                    String name2 = m.getName();
                                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                    String lowerCase = name2.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                    loaderTargets = loaderTargets2;
                                    String lowerCase2 = str.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                    int i9 = i8;
                                    Iterator it3 = it2;
                                    i = 2;
                                    obj = null;
                                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) lowerCase, (CharSequence) lowerCase2, false, 2, (Object) null)) {
                                        i2 = i7;
                                        break;
                                    }
                                    obj2 = null;
                                    i8 = i9;
                                    it2 = it3;
                                    iterable = iterable2;
                                    loaderTargets2 = loaderTargets;
                                }
                            }
                            if (i2 != 0) {
                                try {
                                    Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    XunleiHook xunleiHook5 = this;
                                    XposedBridge.hookMethod(m, new XC_MethodHook() { // from class: com.qq.xposedtest.XunleiHook$hookAds$4$1
                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "xunlei_no_ads", false, 2, null)) {
                                                param.setResult((Object) null);
                                            }
                                        }
                                    });
                                    int loaderHookCount2 = loaderHookCount + 1;
                                    try {
                                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(loaderHookCount));
                                        loaderHookCount = loaderHookCount2;
                                        obj2 = obj;
                                        loaderTargets2 = loaderTargets;
                                        i4 = i;
                                    } catch (Throwable th6) {
                                        Throwable th = th6;
                                        loaderHookCount = loaderHookCount2;
                                        Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                        obj2 = obj;
                                        loaderTargets2 = loaderTargets;
                                        i4 = i;
                                    }
                                } catch (Throwable ignored) {}
                            }
                        } else {
                            loaderTargets = loaderTargets2;
                            i = i4;
                            obj = obj2;
                        }
                        obj2 = obj;
                        loaderTargets2 = loaderTargets;
                        i4 = i;
                    }
                    classLoader = cl;
                }
            }
            log("迅雷去广告 Hook 已挂载：广告视图 " + viewHookCount + " 个，加载器方法 " + loaderHookCount + " 个");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hookCastWhitelistProbe(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        String[] strArr = {"com.xunlei.downloadprovider.download.player.controller.DLNALeLinkController", "com.xunlei.downloadprovider.download.player.controller.DLNAUtils"};
        for (int i = 0; i < 2; i++) {
            String clsName = strArr[i];
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XunleiHook xunleiHook = this;
                try {
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findClass(clsName, cl));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable ignored) {}
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            Class cls = (Class) objM3559constructorimpl;
            if (cls != null) {
                Method[] declaredMethods = cls.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                String methods = com.qq.xposedtest.KtShim.Arrays.joinToString$default(declaredMethods, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.qq.xposedtest.XunleiHook$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return XunleiHook.hookCastWhitelistProbe$lambda$10((Method) obj);
                    }
                }, 30, (Object) null);
                log("发现类 " + clsName + " 方法: " + StringsKt.take(methods, 800));
            }
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(TextView.class, "setText", new Object[]{CharSequence.class, TextView.BufferType.class, new XunleiHook$hookCastWhitelistProbe$1$1(this)}));
        } catch (Throwable th3) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedBridge.hookAllMethods(Toast.class, "makeText", new XunleiHook$hookCastWhitelistProbe$2$1(this)));
        } catch (Throwable th4) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
        }
        try {
            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(Dialog.class, "show", new Object[]{new XunleiHook$hookCastWhitelistProbe$3$1(this)}));
        } catch (Throwable th5) {
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hookCastWhitelistProbe$lambda$10(Method m) {
        String name = m.getName();
        Class<?>[] parameterTypes = m.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        return name + "(" + com.qq.xposedtest.KtShim.Arrays.joinToString$default(parameterTypes, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.qq.xposedtest.XunleiHook$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XunleiHook.hookCastWhitelistProbe$lambda$10$lambda$9((Class) obj);
            }
        }, 30, (Object) null) + "):" + m.getReturnType().getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hookCastWhitelistProbe$lambda$10$lambda$9(Class it) {
        String simpleName = it.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        Log.i("XunleiHook", msg);
        XposedBridge.log("[XunleiHook] " + msg);
    }
}
