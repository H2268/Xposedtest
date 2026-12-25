package com.qq.xposedtest.coloros;

import android.content.Context;
import android.service.notification.StatusBarNotification;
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
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemUiHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\b\u0010\u0013\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/qq/xposedtest/coloros/SystemUiHook;", "", "<init>", "()V", "TAG", "", "install", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookClockSeconds", "cl", "Ljava/lang/ClassLoader;", "hookHideDevMode", "hookNoHighVolumeWarning", "hookNoUsbDialog", "hookChargeWattage", "log", "msg", "hookClearOngoingNotif", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemUiHook {
    public static final SystemUiHook INSTANCE = new SystemUiHook();
    private static final String TAG = "ColorOsSystemUI";

    private SystemUiHook() {
    }

    public final void install(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        Intrinsics.checkNotNull(cl);
        hookClockSeconds(cl);
        hookHideDevMode(cl);
        hookNoHighVolumeWarning(cl);
        hookNoUsbDialog(cl);
        hookChargeWattage(cl);
        hookClearOngoingNotif();
    }

    private final void hookClockSeconds(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class clsFindClass = XposedHelpers.findClass("com.android.systemui.statusbar.policy.Clock", cl);
            XposedHelpers.findAndHookMethod(clsFindClass, "applyShowSecondsFromController", new Object[]{Boolean.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookClockSeconds$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_clock_seconds", false, 2, null)) {
                        param.args[0] = true;
                    }
                }
            }});
            XposedHelpers.findAndHookMethod(clsFindClass, "onAttachedToWindow", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookClockSeconds$1$2
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object objM3559constructorimpl2 = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_clock_seconds", false, 2, null)) {
                        try {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(XposedHelpers.getBooleanField(param.thisObject, "mShowSeconds")));
                        } catch (Throwable th) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                            objM3559constructorimpl2 = false;
                        }
                        boolean show = ((Boolean) objM3559constructorimpl2).booleanValue();
                        if (!show) {
                            try {
                                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(param.thisObject, "applyShowSecondsFromController", new Object[]{true}));
                            } catch (Throwable th2) {
                                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                }
            }});
            log("已安装时钟显示秒 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("时钟显示秒 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookHideDevMode(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class clsFindClass = XposedHelpers.findClass("com.oplusos.systemui.common.observer.DevelopmentSettingsObserver", cl);
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookHideDevMode$1$clearFlag$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_hide_dev_mode", false, 2, null)) {
                        XposedHelpers.setBooleanField(param.thisObject, "isDevelopmentSettingsEnabled", false);
                    }
                }
            };
            XposedHelpers.findAndHookMethod(clsFindClass, "onChange", new Object[]{Boolean.TYPE, xC_MethodHook});
            XposedHelpers.findAndHookMethod(clsFindClass, "onRegister", new Object[]{Context.class, xC_MethodHook});
            log("已安装隐藏开发者模式提示 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("隐藏开发者模式提示 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookNoHighVolumeWarning(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.oplus.systemui.volume.repository.SafetyWarningRepository", cl), "showSafetyWarningH", new Object[]{Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookNoHighVolumeWarning$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_no_high_vol", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            }});
            log("已安装去除高音量警告 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("去除高音量警告 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookNoUsbDialog(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.oplus.systemui.usb.UsbService", cl), "showUsbDialog", new Object[]{Boolean.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookNoUsbDialog$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_no_usb_dialog", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            }});
            log("已安装去除 USB 连接弹窗 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("去除 USB 连接弹窗 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookChargeWattage(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.oplus.charge.model.OplusChargeInfo", cl), "getChargeWattage", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookChargeWattage$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String cur;
                    Object objM3559constructorimpl2 = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_charge_wattage", false, 2, null)) {
                        Object result = param.getResult();
                        String str = result instanceof String ? (String) result : null;
                        if (str == null || (cur = StringsKt.trim((CharSequence) str).toString()) == null) {
                            cur = "";
                        }
                        Integer intOrNull = StringsKt.toIntOrNull(cur);
                        int curVal = intOrNull != null ? intOrNull.intValue() : 0;
                        if (curVal > 0) {
                            return;
                        }
                        try {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            Object objCallMethod = XposedHelpers.callMethod(param.thisObject, "getChargeWattageOrigin", new Object[0]);
                            Integer num = objCallMethod instanceof Integer ? (Integer) objCallMethod : null;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(num != null ? num.intValue() : 0));
                        } catch (Throwable th) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                            objM3559constructorimpl2 = 0;
                        }
                        int origin = ((Number) objM3559constructorimpl2).intValue();
                        if (origin > 0) {
                            param.setResult(String.valueOf(origin));
                        }
                    }
                }
            }});
            log("已安装锁屏充电功率 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("锁屏充电功率 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void log(String msg) {
        Log.i("ColorOsSystemUI", msg);
        XposedBridge.log("[ColorOsSystemUI] " + msg);
    }

    private final void hookClearOngoingNotif() {
        Object objM3559constructorimpl = null;
        final String[] protectedPrefixes = {"android", "com.android.", "com.oplus.", "com.coloros.", "com.oneplus.", "com.heytap."};
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(StatusBarNotification.class, "isClearable", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemUiHook$hookClearOngoingNotif$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String pkg;
                    Intrinsics.checkNotNullParameter(param, "param");
                    boolean z = false;
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "sysui_clear_ongoing_notif", false, 2, null)) {
                        Object obj = param.thisObject;
                        StatusBarNotification sbn = obj instanceof StatusBarNotification ? (StatusBarNotification) obj : null;
                        if (sbn == null || (pkg = sbn.getPackageName()) == null) {
                            return;
                        }
                        for (String str : protectedPrefixes) {
                            if (Intrinsics.areEqual(pkg, str) || com.qq.xposedtest.KtShim.Strings.startsWith$default(pkg, str, false, 2, (Object) null)) {
                                z = true;
                                break;
                            }
                        }
                        if (z) {
                            return;
                        }
                        param.setResult(true);
                    }
                }
            }});
            log("已安装允许清除第三方常驻通知 Hook (SystemUI)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("允许清除第三方常驻通知 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }
}
