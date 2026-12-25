package com.qq.xposedtest;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.net.wifi.WifiManager;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class DouyinPowerSaveHook implements IXposedHookLoadPackage {
    private static final Set<Integer> BLOCKED_SENSOR_TYPES = new HashSet(Arrays.asList(1, 2, 4, 5, 9, 10, 11, 15, 17, 18, 19, 20));
    private static final boolean BLOCK_APM_TELEMETRY = true;
    private static final boolean BLOCK_BG_RESOURCE_UPDATE = true;
    private static final boolean BLOCK_LIVE_PRELOAD = true;
    private static final boolean BLOCK_PCDN_P2P = true;
    private static final boolean BLOCK_PITAYA_LLM_AND_PREDOWNLOAD = true;
    private static final boolean BLOCK_SENSORS_AND_WIFI_SCAN = true;
    private static final boolean BLOCK_SUPER_RESOLUTION = true;
    private static final String TAG = "DyPowerSave";
    private static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private final AtomicBoolean hooked = new AtomicBoolean(false);

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.ss.android.ugc.aweme".equals(lpparam.packageName) || !this.hooked.compareAndSet(false, true)) {
            return;
        }
        ClassLoader cl = lpparam.classLoader;
        StringBuilder summary = new StringBuilder();
        if (hookPcdnP2p(cl)) {
            summary.append(" PCDN/P2P");
        }
        if (hookPitaya(cl)) {
            summary.append(" Pitaya/LLM");
        }
        if (hookSuperResolution(cl)) {
            summary.append(" 超分SR");
        }
        if (hookSensorsAndWifiScan()) {
            summary.append(" 传感器/WiFi扫描");
        }
        if (hookLivePreload(cl)) {
            summary.append(" 直播预热");
        }
        if (hookBgResourceUpdate(cl)) {
            summary.append(" 后台资源更新");
        }
        if (hookApmTelemetry(cl)) {
            summary.append(" APM监控");
        }
        log("省电 Hook 已挂载 (" + lpparam.processName + "):" + ((Object) summary));
    }

    private boolean hookPcdnP2p(ClassLoader cl) {
        try {
            Class<?> mdl = XposedHelpers.findClass("com.ss.mediakit.medialoader.AVMDLDataLoader", cl);
            XposedBridge.hookAllMethods(mdl, "init", new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinPowerSaveHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    if (param.args != null && param.args.length >= 2 && (param.args[1] instanceof Boolean)) {
                        param.args[1] = Boolean.FALSE;
                    }
                }
            });
            XposedBridge.hookAllMethods(mdl, "startPcdn", XC_MethodReplacement.returnConstant(-1));
            XposedBridge.hookAllMethods(mdl, "startPcdnInternal", XC_MethodReplacement.DO_NOTHING);
            XposedBridge.hookAllMethods(mdl, "_startPcdn", XC_MethodReplacement.returnConstant(-1));
            XposedBridge.hookAllMethods(mdl, "_p2pPredown", XC_MethodReplacement.DO_NOTHING);
            return true;
        } catch (Throwable t) {
            log("hook PCDN/P2P 跳过: " + t);
            return false;
        }
    }

    private boolean hookPitaya(ClassLoader cl) {
        try {
            Class<?> delegateCore = XposedHelpers.findClass("com.bytedance.pitaya.api.mutilinstance.DelegateCore", cl);
            XposedBridge.hookAllMethods(delegateCore, "checkDeviceLLMAvailability", XC_MethodReplacement.returnConstant(Boolean.FALSE));
            XposedBridge.hookAllMethods(delegateCore, "checkRuntimePerformanceForLLM", XC_MethodReplacement.returnConstant(Boolean.FALSE));
            XposedBridge.hookAllMethods(delegateCore, "isLLMResourceReady", XC_MethodReplacement.returnConstant(Boolean.FALSE));
            XposedBridge.hookAllMethods(delegateCore, "preCreateLLMEngine", XC_MethodReplacement.returnConstant(Boolean.FALSE));
            XposedBridge.hookAllMethods(delegateCore, "preDownloadAllPackage", XC_MethodReplacement.DO_NOTHING);
            XposedBridge.hookAllMethods(delegateCore, "requestUpdateAll", XC_MethodReplacement.DO_NOTHING);
            return true;
        } catch (Throwable t) {
            log("hook Pitaya 跳过: " + t);
            return false;
        }
    }

    private boolean hookSuperResolution(ClassLoader cl) {
        boolean any = false;
        try {
            Class<?> smartSr = XposedHelpers.findClass("com.ss.android.ugc.aweme.ml.impl.super_resolution.SmartSuperResolutionServiceImpl", cl);
            XposedBridge.hookAllMethods(smartSr, "enable", XC_MethodReplacement.returnConstant(Boolean.FALSE));
            any = true;
        } catch (Throwable t) {
            log("hook SmartSuperResolution 跳过: " + t);
        }
        try {
            Class<?> bmfSr = XposedHelpers.findClass("com.bytedance.bmf_mods_lite.VideoSuperResolution", cl);
            XposedBridge.hookAllMethods(bmfSr, "Init", XC_MethodReplacement.returnConstant(-1));
            return true;
        } catch (Throwable t2) {
            log("hook BMF VideoSuperResolution 跳过: " + t2);
            return any;
        }
    }

    private boolean hookSensorsAndWifiScan() {
        boolean any = false;
        try {
            XposedBridge.hookAllMethods(SensorManager.class, "registerListener", new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinPowerSaveHook.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    if (param.args == null) {
                        return;
                    }
                    for (Object arg : param.args) {
                        if (arg instanceof Sensor) {
                            int type = ((Sensor) arg).getType();
                            if (DouyinPowerSaveHook.BLOCKED_SENSOR_TYPES.contains(Integer.valueOf(type))) {
                                param.setResult(Boolean.FALSE);
                                return;
                            }
                        }
                    }
                }
            });
            any = true;
        } catch (Throwable t) {
            log("hook SensorManager 跳过: " + t);
        }
        try {
            XposedHelpers.findAndHookMethod(WifiManager.class, "startScan", new Object[]{XC_MethodReplacement.returnConstant(Boolean.FALSE)});
            return true;
        } catch (Throwable t2) {
            log("hook WifiManager.startScan 跳过: " + t2);
            return any;
        }
    }

    private boolean hookLivePreload(ClassLoader cl) {
        try {
            XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.live.plugin.LiteLivePreloadTask", cl, "run", new Object[]{Context.class, XC_MethodReplacement.DO_NOTHING});
            return true;
        } catch (Throwable t) {
            log("hook LiteLivePreloadTask 跳过: " + t);
            return false;
        }
    }

    private boolean hookBgResourceUpdate(ClassLoader cl) {
        try {
            Class<?> svcCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.cache.AppResourceUpdateService", cl);
            XposedHelpers.findAndHookMethod(svcCls, "onBind", new Object[]{Intent.class, XC_MethodReplacement.returnConstant((Object) null)});
            XposedHelpers.findAndHookMethod(svcCls, "onStartCommand", new Object[]{Intent.class, Integer.TYPE, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinPowerSaveHook.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    try {
                        ((Service) param.thisObject).stopSelf();
                    } catch (Throwable th) {
                    }
                    param.setResult(2);
                }
            }});
            return true;
        } catch (Throwable t) {
            log("hook AppResourceUpdateService 跳过: " + t);
            return false;
        }
    }

    private boolean hookApmTelemetry(ClassLoader cl) {
        try {
            Class<?> apm = XposedHelpers.findClass("com.bytedance.apm.ApmAgent", cl);
            String[] voidMethods = {"monitorEvent", "monitorDuration", "monitorStatusRate", "monitorStatusAndEvent", "activeUploadAlog", "LJIIJ", "LIZJ", "LIZLLL"};
            int count = 0;
            for (String m : voidMethods) {
                count += XposedBridge.hookAllMethods(apm, m, XC_MethodReplacement.DO_NOTHING).size();
            }
            return count > 0;
        } catch (Throwable t) {
            log("hook ApmAgent 跳过: " + t);
            return false;
        }
    }

    private void log(String msg) {
        Log.i("DyPowerSave", msg);
        XposedBridge.log("[DyPowerSave] " + msg);
    }
}
