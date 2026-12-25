package com.qq.xposedtest;

import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XC_MethodReplacement;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class PerfectPianoAdHook implements IXposedHookLoadPackage {
    private static final String CLS_FEED = "com.gamestar.perfectpiano.growmore.manager.AdFeedManager";
    private static final String CLS_INTERSTITIAL = "com.gamestar.perfectpiano.growmore.manager.AdInterstitialManager";
    private static final String CLS_PREF = "c5.b";
    private static final String CLS_REWARD = "com.gamestar.perfectpiano.growmore.manager.AdRewardManager";
    private static final String TAG = "PPAdHook";
    private static final String TARGET = "com.gamestar.perfectpiano";

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.gamestar.perfectpiano".equals(lpparam.packageName)) {
            return;
        }
        ClassLoader cl = lpparam.classLoader;
        log("attach on " + lpparam.processName);
        hookAdFreeFlag(cl);
        hookFeedAds(cl);
        hookInterstitialAds(cl);
        hookRewardAds(cl);
    }

    private void hookAdFreeFlag(ClassLoader cl) {
        try {
            Class<?> pref = XposedHelpers.findClass("c5.b", cl);
            XposedBridge.hookAllMethods(pref, "Z", XC_MethodReplacement.returnConstant(true));
            log("hooked c5.b.Z -> true");
        } catch (Throwable t) {
            log("hook c5.b.Z 失败: " + t);
        }
    }

    private void hookFeedAds(ClassLoader cl) {
        try {
            Class<?> feed = XposedHelpers.findClass("com.gamestar.perfectpiano.growmore.manager.AdFeedManager", cl);
            XposedBridge.hookAllMethods(feed, "loadAd", XC_MethodReplacement.DO_NOTHING);
            log("hooked AdFeedManager.loadAd -> noop");
        } catch (Throwable t) {
            log("hook AdFeedManager 失败: " + t);
        }
    }

    private void hookInterstitialAds(ClassLoader cl) {
        try {
            Class<?> itl = XposedHelpers.findClass("com.gamestar.perfectpiano.growmore.manager.AdInterstitialManager", cl);
            XposedBridge.hookAllMethods(itl, "showInterstitialFullAd", XC_MethodReplacement.DO_NOTHING);
            XposedBridge.hookAllMethods(itl, "loadInterstitialFullAd", XC_MethodReplacement.DO_NOTHING);
            XposedBridge.hookAllMethods(itl, "isReady", XC_MethodReplacement.returnConstant(false));
            log("hooked AdInterstitialManager show/load -> noop, isReady -> false");
        } catch (Throwable t) {
            log("hook AdInterstitialManager 失败: " + t);
        }
    }

    private void hookRewardAds(ClassLoader cl) {
        try {
            Class<?> reward = XposedHelpers.findClass("com.gamestar.perfectpiano.growmore.manager.AdRewardManager", cl);
            XposedBridge.hookAllMethods(reward, "isReady", XC_MethodReplacement.returnConstant(true));
            XposedBridge.hookAllMethods(reward, "showRewardAd", new XC_MethodHook() { // from class: com.qq.xposedtest.PerfectPianoAdHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object callback = PerfectPianoAdHook.this.findArg(param.args, "OnVideoRewardSuccess");
                    PerfectPianoAdHook.this.grantReward(callback);
                    param.setResult((Object) null);
                }
            });
            XposedBridge.hookAllMethods(reward, "loadAd", new XC_MethodHook() { // from class: com.qq.xposedtest.PerfectPianoAdHook.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object listener = PerfectPianoAdHook.this.findArg(param.args, "OnLoadAdComplete");
                    if (listener != null) {
                        PerfectPianoAdHook.this.safeCall(listener, "OnLoadAdComplete", Boolean.TYPE, Boolean.TRUE);
                    }
                    param.setResult((Object) null);
                }
            });
            log("hooked AdRewardManager -> grant reward without ad");
        } catch (Throwable t) {
            log("hook AdRewardManager 失败: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void grantReward(Object callback) {
        if (callback == null) {
            log("showRewardAd 未找到 callback，跳过发奖");
            return;
        }
        safeCall(callback, "OnVideoRewardSuccess", null, null);
        safeCall(callback, "OnVideoRewardClose", null, null);
        log("已直接发放激励奖励");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object findArg(Object[] args, String methodName) {
        if (args == null) {
            return null;
        }
        for (Object a : args) {
            if (a != null) {
                for (Method m : a.getClass().getMethods()) {
                    if (m.getName().equals(methodName)) {
                        return a;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void safeCall(Object target, String method, Class<?> argType, Object arg) {
        try {
            if (argType == null) {
                XposedHelpers.callMethod(target, method, new Object[0]);
            } else {
                XposedHelpers.callMethod(target, method, new Class[]{argType}, new Object[]{arg});
            }
        } catch (Throwable t) {
            log("调用 " + method + " 失败: " + t);
        }
    }

    private void log(String msg) {
        Log.i("PPAdHook", msg);
        XposedBridge.log("[PPAdHook] " + msg);
    }
}
