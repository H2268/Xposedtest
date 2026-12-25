package com.qq.xposedtest.coloros;

import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/qq/xposedtest/coloros/SettingsHook;", "", "<init>", "()V", "TAG", "", "install", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookAllowDisableSystemApps", "cl", "Ljava/lang/ClassLoader;", "hookAppDetailMoreInfo", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsHook {
    public static final SettingsHook INSTANCE = new SettingsHook();
    /* private */ static final String TAG = "ColorOsSettings";

    /* private */ SettingsHook() {
    }

    public final void install(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        Intrinsics.checkNotNull(cl);
        hookAllowDisableSystemApps(cl);
        hookAppDetailMoreInfo(cl);
    }

    /* private */ final void hookAllowDisableSystemApps(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class clsFindClass = XposedHelpers.findClass("com.oplus.settings.adaptor.AppButtonsPreferenceControllerAdaptor", cl);
            XposedBridge.hookAllMethods(clsFindClass, "handleDisableable", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SettingsHook$hookAllowDisableSystemApps$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "settings_disable_sys_app", false, 2, null)) {
                        param.setResult(true);
                    }
                }
            });
            XposedBridge.hookAllMethods(clsFindClass, "isOplusSpecifiedPackage", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SettingsHook$hookAllowDisableSystemApps$1$2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "settings_disable_sys_app", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            });
            XposedBridge.hookAllMethods(clsFindClass, "isForbidForceStop", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SettingsHook$hookAllowDisableSystemApps$1$3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "settings_disable_sys_app", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            });
            log("已安装允许停用系统应用 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("允许停用系统应用 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    /* private */ final void hookAppDetailMoreInfo(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedBridge.hookAllMethods(XposedHelpers.findClass("com.android.settings.applications.appinfo.AppHeaderViewPreferenceController", cl), "setAppLabelAndIcon", new SettingsHook$hookAppDetailMoreInfo$1$1());
            log("已安装应用详情增强 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("应用详情增强 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    /* private */ final void log(String msg) {
        Log.i("ColorOsSettings", msg);
        XposedBridge.log("[ColorOsSettings] " + msg);
    }
}
