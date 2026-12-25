package com.qq.xposedtest;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class VpmAdHook implements IXposedHookLoadPackage {
    private static final boolean BLOCK_ADS = true;
    private static final String TAG = "VpmAd";
    private static final String TARGET_PKG = "com.tadaoyamaoka.vocalpitchmonitor";

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.tadaoyamaoka.vocalpitchmonitor".equals(lpparam.packageName)) {
            return;
        }
        log("已注入 " + lpparam.packageName + " (BLOCK_ADS=true)");
        ClassLoader cl = lpparam.classLoader;
        hookMyAdView(cl);
        hookAdView(cl);
        hookAdRequestBuilder(cl);
    }

    private void hookMyAdView(ClassLoader cl) {
        try {
            XposedHelpers.findAndHookMethod("com.tadaoyamaoka.vocalpitchmonitor.MyAdView", cl, "show", new Object[]{Activity.class, new XC_MethodHook() { // from class: com.qq.xposedtest.VpmAdHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    VpmAdHook.this.log("MyAdView.show() 广告入口被调用, activity=" + param.args[0]);
                    VpmAdHook.this.log("已拦截: 跳过 MobileAds 初始化与 loadAd");
                    param.setResult((Object) null);
                }
            }});
        } catch (Throwable t) {
            log("hook MyAdView.show 失败: " + t);
        }
    }

    private void hookAdView(ClassLoader cl) {
        try {
            Class<?> adViewCls = XposedHelpers.findClass("com.google.android.gms.ads.AdView", cl);
            for (Method m : adViewCls.getDeclaredMethods()) {
                if ("loadAd".equals(m.getName()) && m.getParameterTypes().length == 1) {
                    XposedBridge.hookMethod(m, new XC_MethodHook() { // from class: com.qq.xposedtest.VpmAdHook.2
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            VpmAdHook.this.log("AdView.loadAd() 发起广告请求, request=" + param.args[0]);
                            VpmAdHook.this.hideAdView((View) param.thisObject);
                            VpmAdHook.this.log("已拦截: setResult(null), 取消 loadAd");
                            param.setResult((Object) null);
                        }
                    });
                    log("已 hook AdView.loadAd(" + m.getParameterTypes()[0].getName() + ")");
                }
            }
        } catch (Throwable t) {
            log("hook AdView.loadAd 失败: " + t);
        }
    }

    private void hookAdRequestBuilder(ClassLoader cl) {
        try {
            Class<?> builderCls = XposedHelpers.findClass("com.google.android.gms.ads.AdRequest$Builder", cl);
            for (Method m : builderCls.getDeclaredMethods()) {
                if ("build".equals(m.getName()) && m.getParameterTypes().length == 0) {
                    XposedBridge.hookMethod(m, new XC_MethodHook() { // from class: com.qq.xposedtest.VpmAdHook.3
                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                            VpmAdHook.this.log("AdRequest.Builder.build() 生成请求对象 = " + param.getResult());
                        }
                    });
                    log("已 hook AdRequest.Builder.build()");
                }
            }
        } catch (Throwable t) {
            log("hook AdRequest.Builder.build 失败: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideAdView(final View adView) {
        if (adView == null) {
            return;
        }
        adView.post(new Runnable() { // from class: com.qq.xposedtest.VpmAdHook.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    adView.setVisibility(8);
                } catch (Throwable t) {
                    VpmAdHook.this.log("隐藏 AdView 失败: " + t);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String msg) {
        Log.i("VpmAd", msg);
        XposedBridge.log("[VpmAd] " + msg);
    }
}
