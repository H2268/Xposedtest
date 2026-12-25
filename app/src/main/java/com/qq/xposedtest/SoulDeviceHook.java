package com.qq.xposedtest;

import android.content.ContentResolver;
import android.os.Build;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class SoulDeviceHook implements IXposedHookLoadPackage {
    private static final String TAG = "SoulDevice";
    private static final String TARGET_PKG = "cn.soulapp.android";

    static final class FAKE {
        static final String ANDROID_ID = "a1b2c3d4e5f60718";
        static final String BOARD = "fuxi";
        static final String BRAND = "Xiaomi";
        static final String BSSID = "8c:ab:8e:11:22:33";
        static final String DEVICE = "fuxi";
        static final String FINGERPRINT = "Xiaomi/fuxi/fuxi:13/TKQ1.220905.001/V14.0.7.0.TMCCNXM:user/release-keys";
        static final String HARDWARE = "qcom";
        static final String IMEI = "861234509876543";
        static final String IMSI = "460011234567890";
        static final String MANUFACTURER = "Xiaomi";
        static final String MEID = "A0000012345678";
        static final String MODEL = "2211133C";
        static final String OAID = "aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee";
        static final String PRODUCT = "fuxi";
        static final String SERIAL = "XMFUXI0A1B2C3D4E";
        static final String SIM_SERIAL = "89860112345678901234";
        static final String SSID = "\"MyHome_5G\"";
        static final String WIFI_MAC = "02:00:00:44:55:66";

        FAKE() {
        }
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"cn.soulapp.android".equals(lpparam.packageName)) {
            return;
        }
        ClassLoader cl = lpparam.classLoader;
        log("命中 Soul 进程，开始注入设备参数");
        hookBuildFields();
        hookSettingsAndroidId(cl);
        hookTelephony(cl);
        hookBuildSerial(cl);
        hookWifiInfo(cl);
        hookNetworkInterfaceMac(cl);
        hookOaid(cl);
    }

    private void hookBuildFields() {
        setBuild("BRAND", "Xiaomi");
        setBuild("MANUFACTURER", "Xiaomi");
        setBuild("MODEL", "2211133C");
        setBuild("DEVICE", "fuxi");
        setBuild("PRODUCT", "fuxi");
        setBuild("BOARD", "fuxi");
        setBuild("HARDWARE", "qcom");
        setBuild("FINGERPRINT", "Xiaomi/fuxi/fuxi:13/TKQ1.220905.001/V14.0.7.0.TMCCNXM:user/release-keys");
        setBuild("SERIAL", "XMFUXI0A1B2C3D4E");
    }

    private void setBuild(String field, String value) {
        try {
            Field f = Build.class.getField(field);
            f.setAccessible(true);
            try {
                Field modifiers = Field.class.getDeclaredField("modifiers");
                modifiers.setAccessible(true);
                modifiers.setInt(f, f.getModifiers() & (-17));
            } catch (Throwable th) {
            }
            XposedHelpers.setStaticObjectField(Build.class, field, value);
            log("Build." + field + " -> " + value);
        } catch (Throwable t) {
            log("设置 Build." + field + " 失败: " + t);
        }
    }

    private void hookSettingsAndroidId(ClassLoader cl) {
        String[] classes = {"android.provider.Settings$Secure", "android.provider.Settings$System", "android.provider.Settings$Global"};
        for (final String clazz : classes) {
            try {
                XposedHelpers.findAndHookMethod(clazz, cl, "getString", new Object[]{ContentResolver.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.SoulDeviceHook.1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        String key = (String) param.args[1];
                        if ("android_id".equals(key)) {
                            param.setResult("a1b2c3d4e5f60718");
                            SoulDeviceHook.this.log(clazz + ".getString(android_id) -> a1b2c3d4e5f60718");
                        }
                    }
                }});
            } catch (Throwable t) {
                log("hook " + clazz + ".getString 失败: " + t);
            }
        }
    }

    private void hookTelephony(ClassLoader cl) {
        replaceAll(cl, "android.telephony.TelephonyManager", "getDeviceId", "861234509876543");
        replaceAll(cl, "android.telephony.TelephonyManager", "getImei", "861234509876543");
        replaceAll(cl, "android.telephony.TelephonyManager", "getMeid", "A0000012345678");
        replaceAll(cl, "android.telephony.TelephonyManager", "getSubscriberId", "460011234567890");
        replaceAll(cl, "android.telephony.TelephonyManager", "getSimSerialNumber", "89860112345678901234");
        replaceAll(cl, "android.telephony.TelephonyManager", "getLine1Number", "");
    }

    private void hookBuildSerial(ClassLoader cl) {
        try {
            XposedHelpers.findAndHookMethod(Build.class, "getSerial", new Object[]{XC_MethodReplacement.returnConstant("XMFUXI0A1B2C3D4E")});
            log("Build.getSerial() -> XMFUXI0A1B2C3D4E");
        } catch (Throwable t) {
            log("hook Build.getSerial 失败: " + t);
        }
    }

    private void hookWifiInfo(ClassLoader cl) {
        replaceAll(cl, "android.net.wifi.WifiInfo", "getMacAddress", "02:00:00:44:55:66");
        replaceAll(cl, "android.net.wifi.WifiInfo", "getBSSID", "8c:ab:8e:11:22:33");
        replaceAll(cl, "android.net.wifi.WifiInfo", "getSSID", "\"MyHome_5G\"");
    }

    private void hookNetworkInterfaceMac(ClassLoader cl) {
        try {
            final byte[] mac = macToBytes("02:00:00:44:55:66");
            XposedHelpers.findAndHookMethod("java.net.NetworkInterface", cl, "getHardwareAddress", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.SoulDeviceHook.2
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object result = param.getResult();
                    if ((result instanceof byte[]) && ((byte[]) result).length == 6) {
                        param.setResult(mac.clone());
                    }
                }
            }});
            log("NetworkInterface.getHardwareAddress -> 02:00:00:44:55:66");
        } catch (Throwable t) {
            log("hook NetworkInterface.getHardwareAddress 失败: " + t);
        }
    }

    private void hookOaid(ClassLoader cl) {
        String[] supplierClasses = {"com.bun.miitmdid.interfaces.IdSupplier", "com.bun.miitmdid.core.IIdentifierListener", "com.bun.supplier.IdSupplier"};
        for (String clazz : supplierClasses) {
            try {
                Class<?> c = XposedHelpers.findClassIfExists(clazz, cl);
                if (c != null) {
                    XposedBridge.hookAllMethods(c, "getOAID", XC_MethodReplacement.returnConstant("aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee"));
                    log(clazz + ".getOAID -> aaaaaaaa-bbbb-cccc-dddd-eeeeeeeeeeee");
                }
            } catch (Throwable t) {
                log("hook " + clazz + ".getOAID 失败: " + t);
            }
        }
    }

    private void replaceAll(ClassLoader cl, String className, String method, String value) {
        try {
            Class<?> c = XposedHelpers.findClassIfExists(className, cl);
            if (c == null) {
                log("找不到类 " + className + "，跳过 " + method);
            } else {
                int n = XposedBridge.hookAllMethods(c, method, XC_MethodReplacement.returnConstant(value)).size();
                log(className + "." + method + " x" + n + " -> " + value);
            }
        } catch (Throwable t) {
            log("hook " + className + "." + method + " 失败: " + t);
        }
    }

    private static byte[] macToBytes(String mac) {
        try {
            String[] parts = mac.split(":");
            byte[] b = new byte[6];
            for (int i = 0; i < 6 && i < parts.length; i++) {
                b[i] = (byte) Integer.parseInt(parts[i], 16);
            }
            return b;
        } catch (Throwable th) {
            return new byte[]{2, 0, 0, 0, 0, 0};
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String msg) {
        Log.i("SoulDevice", msg);
        XposedBridge.log(String.format(Locale.US, "[%s] %s", "SoulDevice", msg));
    }
}
