package com.qq.xposedtest;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class DouyinBlockUpdateHook implements IXposedHookLoadPackage {
    private static final String CLS_BOTTOM_UPDATE_PANEL = "com.ss.android.ugc.aweme.update.dialog.ui.BottomUpdateDialogPanel";
    private static final String CLS_UPDATE_HANDLER = "com.ss.android.ugc.aweme.update.dialog.ui.CommonUpdateDialogHandler";
    private static final String CLS_UPDATE_NOTIFY_DIALOG = "com.ss.android.ugc.aweme.update.dialog.ui.UpdateNotifyDialog";
    private static final String TAG = "DyBlockUpdate";
    private static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private final AtomicBoolean hooked = new AtomicBoolean(false);

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!"com.ss.android.ugc.aweme".equals(lpparam.packageName) || !this.hooked.compareAndSet(false, true)) {
            return;
        }
        ClassLoader cl = lpparam.classLoader;
        try {
            XposedHelpers.findAndHookMethod("android.app.Dialog", cl, "show", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinBlockUpdateHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String cn = param.thisObject.getClass().getName();
                    if (DouyinBlockUpdateHook.this.isUpdateDialog(cn)) {
                        DouyinBlockUpdateHook.this.log("拦截更新 Dialog: " + cn);
                        param.setResult((Object) null);
                    }
                }
            }});
            log("已 hook Dialog.show");
        } catch (Throwable t) {
            log("hook Dialog.show 失败: " + t);
        }
        try {
            XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.update.dialog.ui.BottomUpdateDialogPanel", cl, "onViewCreated", new Object[]{View.class, Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinBlockUpdateHook.2
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    DouyinBlockUpdateHook.this.log("拦截底部更新面板 BottomUpdateDialogPanel");
                    DouyinBlockUpdateHook.this.dismissFragment(param.thisObject);
                }
            }});
            log("已 hook BottomUpdateDialogPanel.onViewCreated");
        } catch (Throwable t2) {
            log("hook BottomUpdateDialogPanel 失败: " + t2);
        }
        try {
            Class<?> handlerCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.update.dialog.ui.CommonUpdateDialogHandler", cl);
            XC_MethodHook onShowLog = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinBlockUpdateHook.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    DouyinBlockUpdateHook.this.log("[诊断] CommonUpdateDialogHandler." + param.method.getName() + "() onShow 触发(popview 路径)");
                }
            };
            int hooked = XposedBridge.hookAllMethods(handlerCls, "LIZJ", onShowLog).size();
            if (hooked == 0) {
                hooked = XposedBridge.hookAllMethods(handlerCls, "a", onShowLog).size();
            }
            if (hooked > 0) {
                log("已 hook CommonUpdateDialogHandler onShow (" + hooked + ")");
            }
        } catch (Throwable t3) {
            log("[诊断] hook handler onShow 跳过: " + t3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isUpdateDialog(String className) {
        if (className == null) {
            return false;
        }
        if (className.equals("com.ss.android.ugc.aweme.update.dialog.ui.UpdateNotifyDialog")) {
            return true;
        }
        return className.contains(".update.") && className.contains("Update");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissFragment(Object fragment) {
        String[] strArr = {"dismissAllowingStateLoss", "dismiss"};
        for (int i = 0; i < 2; i++) {
            String m = strArr[i];
            try {
                XposedHelpers.callMethod(fragment, m, new Object[0]);
                return;
            } catch (Throwable th) {
            }
        }
        log("dismiss 更新面板失败");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String msg) {
        Log.i("DyBlockUpdate", msg);
        XposedBridge.log("[DyBlockUpdate] " + msg);
    }
}
