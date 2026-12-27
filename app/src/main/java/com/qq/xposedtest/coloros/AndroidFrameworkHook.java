package com.qq.xposedtest.coloros;

import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidFrameworkHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0017\u001a\u00020\fH\u0002J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/qq/xposedtest/coloros/AndroidFrameworkHook;", "", "<init>", "()V", "TAG", "", "HIJACKED_BROWSER_PKGS", "", "PROTECTED_NOTIF_PREFIXES", "", "[Ljava/lang/String;", "install", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookDisableFlagSecure", "cl", "Ljava/lang/ClassLoader;", "hookRemove72hPassword", "hookRemoveAdbInstallConfirm", "hookNoClipboardToast", "hookAllowDowngrade", "hookRedirectBrowser", "hookClearOngoingNotif", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidFrameworkHook {
    private static final String TAG = "ColorOsFramework";
    public static final AndroidFrameworkHook INSTANCE = new AndroidFrameworkHook();
    private static final Set<String> HIJACKED_BROWSER_PKGS = SetsKt.setOf(new String[]{"com.heytap.browser", "com.coloros.browser"});
    private static final String[] PROTECTED_NOTIF_PREFIXES = {"android", "com.android.", "com.oplus.", "com.coloros.", "com.oneplus.", "com.heytap."};

    private AndroidFrameworkHook() {
    }

    public final void install(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        Intrinsics.checkNotNull(cl);
        hookAllowSelfPrefsAccess(cl);
        hookDisableFlagSecure(cl);
        hookRemove72hPassword(cl);
        hookRemoveAdbInstallConfirm(cl);
        hookNoClipboardToast(cl);
        hookAllowDowngrade(cl);
        hookRedirectBrowser(cl);
        hookClearOngoingNotif();
    }

    private final void hookAllowSelfPrefsAccess(ClassLoader cl) {
        try {
            int visCount = 0;
            Class<?> appsFilterCls = XposedHelpers.findClassIfExists("com.android.server.pm.AppsFilterBase", cl);
            if (appsFilterCls == null) {
                appsFilterCls = XposedHelpers.findClassIfExists("com.android.server.pm.AppsFilter", cl);
            }
            if (appsFilterCls != null) {
                XC_MethodHook allowVisibility = new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        if (param.args == null) return;
                        for (int i = param.args.length - 1; i >= 0; i--) {
                            Object arg = param.args[i];
                            if (arg == null) continue;
                            try {
                                Object pkg = XposedHelpers.callMethod(arg, "getPackageName");
                                if ("com.qq.xposedtest".equals(pkg)) {
                                    param.setResult(false);
                                    return;
                                }
                            } catch (Throwable ignored) {}
                        }
                    }
                };
                visCount += XposedBridge.hookAllMethods(appsFilterCls, "shouldFilterApplicationInternal", allowVisibility).size();
                visCount += XposedBridge.hookAllMethods(appsFilterCls, "shouldFilterApplication", allowVisibility).size();
            }
            int startupCount = 0;
            Class<?> strategyCls = XposedHelpers.findClassIfExists("com.android.server.am.OplusAppStartupManager$OplusStartupStrategy", cl);
            if (strategyCls != null) {
                startupCount += XposedBridge.hookAllMethods(strategyCls, "inGlobalWhiteList", new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        if (param.args != null && param.args.length > 0 && "com.qq.xposedtest".equals(param.args[0])) {
                            param.setResult(true);
                        }
                    }
                }).size();
                startupCount += XposedBridge.hookAllMethods(strategyCls, "isDefaultAllowStart", new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        if (param.args != null && param.args.length > 0 && param.args[0] instanceof android.content.pm.ApplicationInfo) {
                            if ("com.qq.xposedtest".equals(((android.content.pm.ApplicationInfo) param.args[0]).packageName)) {
                                param.setResult(true);
                            }
                        }
                    }
                }).size();
            }
            log("已安装模块配置跨进程放行 Hook (AppsFilter=" + visCount + ", Startup=" + startupCount + ")");
        } catch (Throwable t) {
            log("模块配置跨进程放行 Hook 失败: " + t);
        }
    }

    private final void hookDisableFlagSecure(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.android.server.wm.WindowState", cl), "isSecureLocked", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookDisableFlagSecure$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "fw_disable_flag_secure", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            }});
            log("已安装解除禁止截屏 Hook (WindowState.isSecureLocked)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("解除禁止截屏 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookRemove72hPassword(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            AndroidFrameworkHook androidFrameworkHook = this;
            Class clsFindClass = XposedHelpers.findClass("com.android.server.locksettings.LockSettingsStrongAuth", cl);
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookRemove72hPassword$1$skip$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "fw_no_72h_pwd", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            };
            int size = 0;
            String[] strArr = {"rescheduleStrongAuthTimeoutAlarm", "handleScheduleStrongAuthTimeout", "handleScheduleNonStrongBiometricTimeout", "handleScheduleNonStrongBiometricIdleTimeout"};
            for (int i = 0; i < 4; i++) {
                size += XposedBridge.hookAllMethods(clsFindClass, strArr[i], xC_MethodHook).size();
            }
            androidFrameworkHook.log("已安装去除 72 小时密码验证 Hook（共 " + size + " 处）");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("去除 72 小时密码验证 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookRemoveAdbInstallConfirm(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Class clsFindClass = XposedHelpers.findClass("com.android.server.pm.OplusPackageInstallInterceptManager", cl);
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookRemoveAdbInstallConfirm$1$returnFalse$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "fw_no_adb_confirm", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            };
            log("已安装去除 ADB 安装确认 Hook（共 " + (0 + XposedBridge.hookAllMethods(clsFindClass, "handleForAdbSessionInstaller", xC_MethodHook).size() + XposedBridge.hookAllMethods(clsFindClass, "allowSendBroadcastForAdbInstall", xC_MethodHook).size()) + " 处）");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("去除 ADB 安装确认 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookNoClipboardToast(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            log("已安装去除剪贴板粘贴提示 Hook（共 " + XposedBridge.hookAllMethods(XposedHelpers.findClass("com.android.server.clipboard.ClipboardService", cl), "showAccessNotificationLocked", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookNoClipboardToast$1$count$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "fw_no_clipboard_toast", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            }).size() + " 处）");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("去除剪贴板粘贴提示 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookAllowDowngrade(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            log("已安装允许降级安装 Hook（共 " + XposedBridge.hookAllMethods(XposedHelpers.findClass("com.android.server.pm.PackageManagerServiceUtils", cl), "checkDowngrade", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookAllowDowngrade$1$count$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "fw_allow_downgrade", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            }).size() + " 处）");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("允许降级安装 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookRedirectBrowser(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final AndroidFrameworkHook androidFrameworkHook = this;
            androidFrameworkHook.log("已安装拦截强制跳转自带浏览器 Hook（共 " + XposedBridge.hookAllMethods(XposedHelpers.findClass("com.android.server.wm.ActivityStarter$Request", cl), "resolveActivity", new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookRedirectBrowser$1$count$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object req;
                    Uri data;
                    String scheme;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "fw_redirect_browser", false, 2, null) && (req = param.thisObject) != null) {
                        Object objectField = XposedHelpers.getObjectField(req, "intent");
                        Intent intent = objectField instanceof Intent ? (Intent) objectField : null;
                        if (intent == null || !Intrinsics.areEqual("android.intent.action.VIEW", intent.getAction()) || (data = intent.getData()) == null || (scheme = data.getScheme()) == null) {
                            return;
                        }
                        String scheme2 = scheme.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(scheme2, "toLowerCase(...)");
                        if (scheme2 == null) {
                            return;
                        }
                        if (Intrinsics.areEqual(scheme2, "http") || Intrinsics.areEqual(scheme2, "https")) {
                            String targetPkg = intent.getPackage();
                            if (targetPkg == null) {
                                ComponentName component = intent.getComponent();
                                targetPkg = component != null ? component.getPackageName() : null;
                                if (targetPkg == null) {
                                    return;
                                }
                            }
                            if (AndroidFrameworkHook.HIJACKED_BROWSER_PKGS.contains(targetPkg)) {
                                Object objectField2 = XposedHelpers.getObjectField(req, "callingPackage");
                                String callingPkg = objectField2 instanceof String ? (String) objectField2 : null;
                                if (CollectionsKt.contains(AndroidFrameworkHook.HIJACKED_BROWSER_PKGS, callingPkg) || Intrinsics.areEqual(callingPkg, "com.android.launcher")) {
                                    return;
                                }
                                intent.setPackage(null);
                                intent.setComponent(null);
                                try {
                                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    XposedHelpers.setBooleanField(req, "componentSpecified", false);
                                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th) {
                                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                }
                                AndroidFrameworkHook.this.log("已拦截 " + callingPkg + " 强拉 " + targetPkg + " 打开网页，已放行交由默认浏览器");
                            }
                        }
                    }
                }
            }).size() + " 处）");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("拦截强制跳转自带浏览器 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookClearOngoingNotif() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(StatusBarNotification.class, "isClearable", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.AndroidFrameworkHook$hookClearOngoingNotif$1$1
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
                        for (String str : AndroidFrameworkHook.PROTECTED_NOTIF_PREFIXES) {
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
            log("已安装允许清除第三方常驻通知 Hook (framework)");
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        Log.i("ColorOsFramework", msg);
        XposedBridge.log("[ColorOsFramework] " + msg);
    }
}
