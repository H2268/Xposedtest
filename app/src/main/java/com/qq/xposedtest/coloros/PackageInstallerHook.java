package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import java.lang.reflect.Method;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PackageInstallerHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0005H\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/qq/xposedtest/coloros/PackageInstallerHook;", "", "<init>", "()V", "TAG", "", "PRESCAN_KEY", "lastApkPath", "install", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookSkipScan", "cl", "Ljava/lang/ClassLoader;", "hookRemoveAds", "hookMoreApkInfo", "findStringField", "obj", "name", "findLongOrIntField", "", "log", "msg", "hookAutoDeleteApk", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PackageInstallerHook {
    public static final PackageInstallerHook INSTANCE = new PackageInstallerHook();
    /* private */ static final String PRESCAN_KEY = "oplus_customize_apk_prescan_switch";
    /* private */ static final String TAG = "ColorOsPkgInstaller";
    /* private */ static volatile String lastApkPath;

    /* private */ PackageInstallerHook() {
    }

    public final void install(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        Intrinsics.checkNotNull(cl);
        hookSkipScan(cl);
        hookRemoveAds(cl);
        hookMoreApkInfo(cl);
        hookAutoDeleteApk(cl);
    }

    /* private */ final void hookSkipScan(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        Object[] objArr = new Object[0];
        int length = 0;
        int i = 0;
        Object obj = null;
        try {
            try {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XposedHelpers.findAndHookMethod(Settings.Global.class, "getStringForUser", new Object[]{ContentResolver.class, String.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.PackageInstallerHook$hookSkipScan$1$1
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            if (Intrinsics.areEqual("oplus_customize_apk_prescan_switch", param.args[1]) && ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_skip_scan", false, 2, null)) {
                                param.setResult("0");
                            }
                        }
                    }});
                    log("已安装跳过 APK 预扫描开关 Hook");
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                PackageInstallerHook packageInstallerHook = this;
                Object[] declaredMethods = XposedHelpers.findClass("com.android.packageinstaller.oplus.OPlusPackageInstallerActivity", cl).getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                objArr = declaredMethods;
                length = objArr.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                        obj = null;
                        break;
                    }
                    obj = objArr[i];
                    Method method = (Method) obj;
                    boolean z = true;
                    if (method.getParameterTypes().length != 1 || !Intrinsics.areEqual(method.getParameterTypes()[0], Intent.class) || !Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                        z = false;
                    }
                    if (z) {
                        break;
                    } else {
                        i++;
                    }
                }
                Method method2 = (Method) obj;
                if (method2 == null) {
                    packageInstallerHook.log("未找到 OPlusPackageInstallerActivity 扫描检查方法");
                } else {
                    XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.PackageInstallerHook$hookSkipScan$5$1
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_skip_scan", false, 2, null)) {
                                param.setResult(false);
                            }
                        }
                    });
                    packageInstallerHook.log("已安装跳过原生 APK 风险扫描 Hook (" + method2.getName() + ")");
                }
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("android.app.SharedPreferencesImpl", cl), "getInt", new Object[]{String.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.PackageInstallerHook$hookSkipScan$3$1
                /* JADX WARN: Code duplicated, block: B:30:0x0067  */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj2 = param.args[0];
                    String key = obj2 instanceof String ? (String) obj2 : null;
                    if (key == null) {
                    }
                    switch (key.hashCode()) {
                        case -461270431:
                            if (!key.equals("appdetail_switch")) {
                            }
                            if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_skip_scan", false, 2, null)) {
                                param.setResult(0);
                            }
                            break;
                        case -362240008:
                            if (!key.equals("appdetail_install_redirection_switch")) {
                            }
                            if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_skip_scan", false, 2, null)) {
                                param.setResult(0);
                            }
                            break;
                        case -215185329:
                            if (!key.equals("suggest_switch")) {
                            }
                            if (!ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_skip_scan", false, 2, null) || ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_no_ads", false, 2, null)) {
                                param.setResult(0);
                            }
                            break;
                        case 663439589:
                            if (!key.equals("appdetail_finish_page_switch")) {
                            }
                            if (!ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_skip_scan", false, 2, null)) {
                            }
                            param.setResult(0);
                            break;
                    }
                }
            }});
            log("已安装跳过 com.oplus.appdetail 重定向 Hook");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("跳过 APK 预扫描开关 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            INSTANCE.log("跳过 com.oplus.appdetail 重定向 Hook 失败: " + thM3562exceptionOrNullimpl2);
        }
        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
        if (thM3562exceptionOrNullimpl3 != null) {
            INSTANCE.log("跳过原生 APK 风险扫描 Hook 失败: " + thM3562exceptionOrNullimpl3);
        }
    }

    /* private */ final void hookRemoveAds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.android.packageinstaller.oplus.InstallAppProgress", cl), "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.PackageInstallerHook$hookRemoveAds$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intent intent;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_no_ads", false, 2, null)) {
                        Object obj = param.thisObject;
                        Activity act = obj instanceof Activity ? (Activity) obj : null;
                        if (act != null && (intent = act.getIntent()) != null) {
                            intent.removeExtra("suggest");
                        }
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    View viewFindViewById;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "pkg_no_ads", false, 2, null)) {
                        Object obj = param.thisObject;
                        Activity act = obj instanceof Activity ? (Activity) obj : null;
                        if (act == null) {
                            return;
                        }
                        Resources res = act.getResources();
                        String pkg = act.getPackageName();
                        String[] adIds = {"suggest_A_scroll_layout", "install_done_suggest_A", "install_done_suggest_A_title", "install_done_suggest_B", "install_done_suggest_C"};
                        for (String name : adIds) {
                            int id = res.getIdentifier(name, "id", pkg);
                            if (id != 0 && (viewFindViewById = act.findViewById(id)) != null) {
                                viewFindViewById.setVisibility(8);
                            }
                        }
                    }
                }
            }});
            log("已安装去安装页广告 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("去安装页广告 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    /* private */ final void hookMoreApkInfo(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object obj;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            PackageInstallerHook packageInstallerHook = this;
            Class clsFindClass = XposedHelpers.findClass("com.android.packageinstaller.oplus.view.ApkInfoView", cl);
            Class clsFindClass2 = XposedHelpers.findClass("com.android.packageinstaller.oplus.common.ApkInfo", cl);
            Class clsFindClass3 = XposedHelpers.findClass("com.android.packageinstaller.oplus.common.SourceInfo", cl);
            Object[] declaredMethods = clsFindClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            Object[] objArr = declaredMethods;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    obj = objArr[i];
                    Class<?>[] parameterTypes = ((Method) obj).getParameterTypes();
                    if (parameterTypes.length == 4 && Intrinsics.areEqual(parameterTypes[0], clsFindClass2) && Intrinsics.areEqual(parameterTypes[1], clsFindClass3) && Intrinsics.areEqual(parameterTypes[2], Boolean.TYPE) && Intrinsics.areEqual(parameterTypes[3], Integer.TYPE)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Method method = (Method) obj;
            if (method == null) {
                packageInstallerHook.log("未找到 ApkInfoView 绑定方法");
                return;
            }
            XposedBridge.hookMethod(method, new PackageInstallerHook$hookMoreApkInfo$1$1(packageInstallerHook));
            packageInstallerHook.log("已安装详细 APK 包信息 Hook (" + method.getName() + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                INSTANCE.log("详细 APK 包信息 Hook 失败: " + thM3562exceptionOrNullimpl);
            }
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String findStringField(Object obj, String name) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            PackageInstallerHook packageInstallerHook = this;
            Object objectField = XposedHelpers.getObjectField(obj, name);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objectField instanceof String ? (String) objectField : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long findLongOrIntField(Object obj, String name) {
        Object objM3559constructorimpl = null;
        long jIntValue;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            PackageInstallerHook packageInstallerHook = this;
            Object objectField = XposedHelpers.getObjectField(obj, name);
            if (objectField instanceof Long) {
                jIntValue = ((Number) objectField).longValue();
            } else {
                jIntValue = objectField instanceof Integer ? ((Number) objectField).intValue() : -1L;
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Long.valueOf(jIntValue));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = -1L;
        }
        return ((Number) objM3559constructorimpl).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        Log.i("ColorOsPkgInstaller", msg);
        XposedBridge.log("[ColorOsPkgInstaller] " + msg);
    }

    /* private */ final void hookAutoDeleteApk(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final PackageInstallerHook packageInstallerHook = this;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.android.packageinstaller.oplus.InstallAppProgress", cl), "onDestroy", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.PackageInstallerHook$hookAutoDeleteApk$1$1
                /* JADX WARN: Code duplicated, block: B:48:0x00a3  */
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    boolean isExternalApk;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.INSTANCE.enabled("pkg_auto_delete_apk", false)) {
                        Object obj = param.thisObject;
                        Activity act = obj instanceof Activity ? (Activity) obj : null;
                        if (act == null) {
                            return;
                        }
                        Intent intent = act.getIntent();
                        Uri dataUri = intent != null ? intent.getData() : null;
                        String candidate = PackageInstallerHook.lastApkPath;
                        if (candidate == null) {
                            candidate = Intrinsics.areEqual(dataUri != null ? dataUri.getScheme() : null, "file") ? dataUri.getPath() : null;
                        }
                        PackageInstallerHook.lastApkPath = null;
                        String str = candidate;
                        if (str == null || str.length() == 0) {
                            return;
                        }
                        int launchId = act.getResources().getIdentifier("launch_button", "id", act.getPackageName());
                        View launchBtn = launchId != 0 ? act.findViewById(launchId) : null;
                        if (launchBtn == null || launchBtn.getVisibility() == 0) {
                            isExternalApk = false;
                            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(candidate, "/storage/emulated/0/", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(candidate, "/sdcard/", false, 2, (Object) null)) {
                                String lowerCase = candidate.toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                isExternalApk = com.qq.xposedtest.KtShim.Strings.endsWith$default(lowerCase, ".apk", false, 2, (Object) null);
                            }
                            if (isExternalApk) {
                                PackageInstallerHook packageInstallerHook2 = PackageInstallerHook.this;
                                try {
                                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    File file = new File(candidate);
                                    if (file.isFile() && file.exists() && file.delete()) {
                                        packageInstallerHook2.log("安装完成已自动删除安装包: " + file.getName());
                                        Toast.makeText(act.getApplicationContext(), "已自动删除安装包：" + file.getName(), 0).show();
                                    }
                                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                        }
                    }
                }
            }});
            packageInstallerHook.log("已安装自动删除安装包 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("自动删除安装包 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }
}
