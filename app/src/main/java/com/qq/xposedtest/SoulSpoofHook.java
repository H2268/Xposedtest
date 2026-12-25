package com.qq.xposedtest;

import android.content.ContentResolver;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SoulSpoofHook implements IXposedHookLoadPackage {
    private static final boolean SPOOF_IDENTIFIERS = true;
    private static final String TAG = "SoulSpoof";
    private static final String TARGET_PKG = "cn.soulapp.android";
    private static final String[] ROOT_PATHS = {"/system/bin/su", "/system/xbin/su", "/sbin/su", "/su/bin/su", "/system/bin/.ext/.su", "/system/xbin/mu", "/system/xbin/daemonsu", "/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/app/Superuser.apk", "/system/bin/busybox", "/system/xbin/busybox", "/data/adb/ksu", "/data/adb/ksud", "/data/adb/modules", "/data/adb/magisk", "/data/adb/magisk.db", "/sbin/.magisk", "/system/bin/magisk", "/system/xbin/magisk", "/dev/.magisk.unblock", "/cache/.disable_magisk"};
    private static final Set<String> HIDDEN_PKGS = new HashSet(Arrays.asList("me.weishu.kernelsu", "com.rifsxd.ksunext", "me.bmax.apatch", "com.topjohnwu.magisk", "io.github.huskydg.magisk", "org.lsposed.manager", "de.robv.android.xposed.installer", "io.github.vvb2060.magisk", "io.github.vvb2060.summit", "com.tsng.hidemyapplist"));
    private static final String[] EXEC_BLACK = {"su", "which su", "busybox", "magisk", "ksud", "getprop", "mount", "/system/xbin/which", "/system/bin/which", " id", "pm list"};

    static final class ID {
        static final String ANDROID_ID = "3f2a9c7e1b6d4058";
        static final String BSSID = "d4:6e:0e:1a:2b:3c";
        static final String IMEI = "862148053976421";
        static final String IMSI = "460019876543210";
        static final String MEID = "A1000049AB12CD";
        static final String SERIAL = "SN0A1B2C3D4E5F60";
        static final String SIM_SERIAL = "89860219876543210987";
        static final String WIFI_MAC = "02:1a:2b:3c:4d:5e";

        ID() {
        }
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"cn.soulapp.android".equals(lpparam.packageName)) {
            return;
        }
        ClassLoader cl = lpparam.classLoader;
        log("命中 Soul 进程 " + lpparam.processName + "，开始注入");
        hideRootFiles(cl);
        hideRootExec(cl);
        hideRootProcessBuilder(cl);
        hideRootPackages(cl);
        sanitizeBuildTags();
        sanitizeSystemProperties(cl);
        spoofAndroidId(cl);
        spoofTelephony(cl);
        spoofSerial(cl);
        spoofWifi(cl);
    }

    private void hideRootFiles(ClassLoader cl) {
        String[] strArr = {"exists", "canRead", "canExecute"};
        for (int i = 0; i < 3; i++) {
            final String method = strArr[i];
            try {
                XposedHelpers.findAndHookMethod(File.class, method, new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        if (Boolean.FALSE.equals(param.getResult())) {
                            return;
                        }
                        String path = ((File) param.thisObject).getAbsolutePath();
                        if (SoulSpoofHook.this.isRootPath(path)) {
                            param.setResult(false);
                            SoulSpoofHook.this.log("File." + method + " 屏蔽: " + path);
                        }
                    }
                }});
            } catch (Throwable t) {
                log("hook File." + method + " 失败: " + t);
            }
        }
    }

    private void hideRootExec(ClassLoader cl) {
        try {
            XposedBridge.hookAllMethods(Runtime.class, "exec", new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    String cmd = SoulSpoofHook.this.firstArgToString(param.args);
                    if (SoulSpoofHook.this.isRootCmd(cmd)) {
                        SoulSpoofHook.this.log("Runtime.exec 屏蔽: " + cmd);
                        throw new IOException("no such file");
                    }
                }
            });
        } catch (Throwable t) {
            log("hook Runtime.exec 失败: " + t);
        }
    }

    private void hideRootProcessBuilder(ClassLoader cl) {
        try {
            XposedHelpers.findAndHookMethod(ProcessBuilder.class, "start", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    try {
                        List<String> command = (List) XposedHelpers.callMethod(param.thisObject, "command", new Object[0]);
                        String joined = command == null ? "" : String.join(" ", command);
                        if (SoulSpoofHook.this.isRootCmd(joined)) {
                            SoulSpoofHook.this.log("ProcessBuilder 屏蔽: " + joined);
                            throw new IOException("no such file");
                        }
                    } catch (IOException io2) {
                        throw io2;
                    } catch (Throwable th) {
                    }
                }
            }});
        } catch (Throwable t) {
            log("hook ProcessBuilder.start 失败: " + t);
        }
    }

    private void hideRootPackages(ClassLoader cl) {
        try {
            XposedHelpers.findAndHookMethod("android.app.ApplicationPackageManager", cl, "getPackageInfo", new Object[]{String.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.4
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    String p = (String) param.args[0];
                    if (SoulSpoofHook.HIDDEN_PKGS.contains(p)) {
                        SoulSpoofHook.this.log("getPackageInfo 隐藏: " + p);
                        throw new PackageManager.NameNotFoundException(p);
                    }
                }
            }});
        } catch (Throwable t) {
            log("hook getPackageInfo 失败: " + t);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", cl), "getInstalledPackages", new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.5
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object r = param.getResult();
                    if (r instanceof List) {
                        List<PackageInfo> list = (List) r;
                        List<PackageInfo> kept = new ArrayList<>();
                        for (PackageInfo pi : list) {
                            if (pi == null || !SoulSpoofHook.HIDDEN_PKGS.contains(pi.packageName)) {
                                kept.add(pi);
                            }
                        }
                        if (kept.size() != list.size()) {
                            param.setResult(kept);
                            SoulSpoofHook.this.log("getInstalledPackages 过滤 " + (list.size() - kept.size()) + " 项");
                        }
                    }
                }
            });
        } catch (Throwable t2) {
            log("hook getInstalledPackages 失败: " + t2);
        }
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("android.app.ApplicationPackageManager", cl), "getInstalledApplications", new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.6
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object r = param.getResult();
                    if (r instanceof List) {
                        List<ApplicationInfo> list = (List) r;
                        List<ApplicationInfo> kept = new ArrayList<>();
                        for (ApplicationInfo ai : list) {
                            if (ai == null || !SoulSpoofHook.HIDDEN_PKGS.contains(ai.packageName)) {
                                kept.add(ai);
                            }
                        }
                        if (kept.size() != list.size()) {
                            param.setResult(kept);
                            SoulSpoofHook.this.log("getInstalledApplications 过滤 " + (list.size() - kept.size()) + " 项");
                        }
                    }
                }
            });
        } catch (Throwable t3) {
            log("hook getInstalledApplications 失败: " + t3);
        }
    }

    private void sanitizeBuildTags() {
        try {
            if ("test-keys".equals(Build.TAGS)) {
                XposedHelpers.setStaticObjectField(Build.class, "TAGS", "release-keys");
                log("Build.TAGS test-keys -> release-keys");
            }
        } catch (Throwable t) {
            log("处理 Build.TAGS 失败: " + t);
        }
    }

    private void sanitizeSystemProperties(ClassLoader cl) {
        try {
            XposedBridge.hookAllMethods(XposedHelpers.findClass("android.os.SystemProperties", cl), "get", new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.7
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    if (param.args.length == 0 || !(param.args[0] instanceof String)) {
                        return;
                    }
                    String key = (String) param.args[0];
                    String fake = SoulSpoofHook.this.fakeProp(key);
                    if (fake != null) {
                        param.setResult(fake);
                    }
                }
            });
        } catch (Throwable t) {
            log("hook SystemProperties.get 失败: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    public String fakeProp(String key) {
        switch (key) {
            case "ro.build.tags":
                return "release-keys";
            case "ro.build.type":
                return "user";
            case "ro.debuggable":
                return "0";
            case "ro.secure":
                return "1";
            case "service.adb.root":
                return "0";
            case "ro.build.selinux":
                return "1";
            default:
                if (key.startsWith("init.svc.")) {
                    if (key.contains("magisk") || key.contains("ksu") || key.contains("su")) {
                        return "";
                    }
                    return null;
                }
                return null;
        }
    }

    private void spoofAndroidId(ClassLoader cl) {
        String[] strArr = {"android.provider.Settings$Secure", "android.provider.Settings$System", "android.provider.Settings$Global"};
        for (int i = 0; i < 3; i++) {
            String clazz = strArr[i];
            try {
                XposedHelpers.findAndHookMethod(clazz, cl, "getString", new Object[]{ContentResolver.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.SoulSpoofHook.8
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        if ("android_id".equals(param.args[1])) {
                            param.setResult("3f2a9c7e1b6d4058");
                        }
                    }
                }});
            } catch (Throwable t) {
                log("hook " + clazz + ".getString 失败: " + t);
            }
        }
        log("ANDROID_ID -> 3f2a9c7e1b6d4058");
    }

    private void spoofTelephony(ClassLoader cl) {
        replaceAll(cl, "android.telephony.TelephonyManager", "getDeviceId", "862148053976421");
        replaceAll(cl, "android.telephony.TelephonyManager", "getImei", "862148053976421");
        replaceAll(cl, "android.telephony.TelephonyManager", "getMeid", "A1000049AB12CD");
        replaceAll(cl, "android.telephony.TelephonyManager", "getSubscriberId", "460019876543210");
        replaceAll(cl, "android.telephony.TelephonyManager", "getSimSerialNumber", "89860219876543210987");
    }

    private void spoofSerial(ClassLoader cl) {
        try {
            XposedHelpers.findAndHookMethod(Build.class, "getSerial", new Object[]{XC_MethodReplacement.returnConstant("SN0A1B2C3D4E5F60")});
        } catch (Throwable t) {
            log("hook Build.getSerial 失败: " + t);
        }
    }

    private void spoofWifi(ClassLoader cl) {
        replaceAll(cl, "android.net.wifi.WifiInfo", "getMacAddress", "02:1a:2b:3c:4d:5e");
        replaceAll(cl, "android.net.wifi.WifiInfo", "getBSSID", "d4:6e:0e:1a:2b:3c");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRootPath(String path) {
        if (path == null) {
            return false;
        }
        for (String p : ROOT_PATHS) {
            if (path.equals(p) || path.startsWith(p)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRootCmd(String cmd) {
        if (cmd == null || cmd.isEmpty()) {
            return false;
        }
        String c = cmd.toLowerCase(Locale.US);
        for (String b : EXEC_BLACK) {
            if (c.equals(b.trim()) || c.contains(b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String firstArgToString(Object[] args) {
        if (args == null || args.length == 0) {
            return "";
        }
        Object a = args[0];
        if (a instanceof String) {
            return (String) a;
        }
        return a instanceof String[] ? String.join(" ", (String[]) a) : String.valueOf(a);
    }

    private void replaceAll(ClassLoader cl, String className, String method, String value) {
        try {
            Class<?> c = XposedHelpers.findClassIfExists(className, cl);
            if (c == null) {
                return;
            }
            XposedBridge.hookAllMethods(c, method, XC_MethodReplacement.returnConstant(value));
        } catch (Throwable t) {
            log("hook " + className + "." + method + " 失败: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String msg) {
        Log.i("SoulSpoof", msg);
        XposedBridge.log(String.format(Locale.US, "[%s] %s", "SoulSpoof", msg));
    }
}
