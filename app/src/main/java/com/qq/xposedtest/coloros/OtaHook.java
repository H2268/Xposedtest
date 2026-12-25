package com.qq.xposedtest.coloros;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.job.JobParameters;
import android.content.ContentResolver;
import android.provider.Settings;
import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OtaHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/qq/xposedtest/coloros/OtaHook;", "", "<init>", "()V", "TAG", "", "DEV_KEY", "OTA_CERTS_PATH", "NOTIFY_INSTALL_SUCCESS_ID", "", "install", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookEnableLocalInstall", "hookRemoveLocalVerify", "hookDisableAutoDownload", "cl", "Ljava/lang/ClassLoader;", "hookRemoveSuccessNotify", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OtaHook {
    private static final String DEV_KEY = "development_settings_enabled";
    public static final OtaHook INSTANCE = new OtaHook();
    private static final int NOTIFY_INSTALL_SUCCESS_ID = 56214;
    private static final String OTA_CERTS_PATH = "/system/etc/security/otacerts.zip";
    private static final String TAG = "ColorOsOta";

    private OtaHook() {
    }

    public final void install(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        ClassLoader cl = lpparam.classLoader;
        hookEnableLocalInstall();
        hookRemoveLocalVerify();
        Intrinsics.checkNotNull(cl);
        hookDisableAutoDownload(cl);
        hookRemoveSuccessNotify();
    }

    private final void hookEnableLocalInstall() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(Settings.Global.class, "getStringForUser", new Object[]{ContentResolver.class, String.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.OtaHook$hookEnableLocalInstall$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual("development_settings_enabled", param.args[1]) && ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ota_local_install", false, 2, null)) {
                        param.setResult("1");
                    }
                }
            }});
            log("已安装 OTA 一键启用本地安装 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("OTA 一键启用本地安装 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookRemoveLocalVerify() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(File.class, "exists", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.OtaHook$hookRemoveLocalVerify$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    File file = obj instanceof File ? (File) obj : null;
                    if (file != null && Intrinsics.areEqual("/system/etc/security/otacerts.zip", file.getPath()) && ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ota_no_local_verify", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            }});
            log("已安装 OTA 去本地升级校验 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("OTA 去本地升级校验 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookDisableAutoDownload(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.oplus.ota.download.AutoDownloadJobService", cl), "onStartJob", new Object[]{JobParameters.class, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.OtaHook$hookDisableAutoDownload$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ota_no_auto_download", false, 2, null)) {
                        param.setResult(false);
                    }
                }
            }});
            log("已安装 OTA 禁止自动下载 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("OTA 禁止自动下载 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void hookRemoveSuccessNotify() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(NotificationManager.class, "notify", new Object[]{Integer.TYPE, Notification.class, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.OtaHook$hookRemoveSuccessNotify$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.args[0];
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    if (num != null && num.intValue() == 56214 && ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ota_no_success_notify", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod(NotificationManager.class, "notify", new Object[]{String.class, Integer.TYPE, Notification.class, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.OtaHook$hookRemoveSuccessNotify$1$2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.args[1];
                    Integer num = obj instanceof Integer ? (Integer) obj : null;
                    if (num != null && num.intValue() == 56214 && ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "ota_no_success_notify", false, 2, null)) {
                        param.setResult((Object) null);
                    }
                }
            }});
            log("已安装 OTA 去升级成功通知 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("OTA 去升级成功通知 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void log(String msg) {
        Log.i("ColorOsOta", msg);
        XposedBridge.log("[ColorOsOta] " + msg);
    }
}
