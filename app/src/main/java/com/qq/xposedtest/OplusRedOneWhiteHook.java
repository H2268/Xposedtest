package com.qq.xposedtest;

import android.app.AndroidAppHelper;
import android.app.Application;
import android.content.ContentResolver;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.Log;
import android.util.SparseIntArray;
import android.widget.RemoteViews;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/* JADX INFO: loaded from: classes4.dex */
public class OplusRedOneWhiteHook implements IXposedHookLoadPackage {
    private static final String KEY_RED_ONE = "oneplus_red_one_enable";
    private static final String PKG_ALARM_CLOCK = "com.coloros.alarmclock";
    private static final String PKG_LAUNCHER = "com.android.launcher";
    private static final String PKG_SYSTEMUI = "com.android.systemui";
    private static final String RED_MARK = "_red_widget";
    private static final String TAG = "RedOneWhite";
    private static final SparseIntArray sLayoutMap = new SparseIntArray();

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        String pkg = lpparam.packageName;
        if ("com.android.launcher".equals(pkg) || "com.android.systemui".equals(pkg)) {
            hookRedOneSwitch(lpparam);
        } else if ("com.coloros.alarmclock".equals(pkg)) {
            hookAlarmClockWidget(lpparam);
        }
    }

    private void hookRedOneSwitch(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            XposedHelpers.findAndHookMethod(Settings.System.class, "getStringForUser", new Object[]{ContentResolver.class, String.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.OplusRedOneWhiteHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    if ("oneplus_red_one_enable".equals(param.args[1])) {
                        param.setResult("0");
                    }
                }
            }});
            log("已 hook Settings.System.getStringForUser, process=" + lpparam.processName);
        } catch (Throwable t) {
            log("hook Settings.System.getStringForUser 失败: " + t);
        }
    }

    private void hookAlarmClockWidget(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            XposedHelpers.findAndHookConstructor(RemoteViews.class, new Object[]{String.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.OplusRedOneWhiteHook.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String pkg = (String) param.args[0];
                    int layoutId = ((Integer) param.args[1]).intValue();
                    int whiteId = OplusRedOneWhiteHook.mapToWhiteLayout(pkg, layoutId);
                    if (whiteId != 0) {
                        param.args[1] = Integer.valueOf(whiteId);
                    }
                }
            }});
            log("已 hook RemoteViews(String, int), process=" + lpparam.processName);
        } catch (Throwable t) {
            log("hook RemoteViews 失败: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int mapToWhiteLayout(String pkg, int layoutId) {
        int whiteId;
        String str;
        if (!"com.coloros.alarmclock".equals(pkg) || layoutId == 0) {
            return 0;
        }
        synchronized (sLayoutMap) {
            int idx = sLayoutMap.indexOfKey(layoutId);
            if (idx >= 0) {
                return sLayoutMap.valueAt(idx);
            }
            Application app = AndroidAppHelper.currentApplication();
            if (app == null) {
                return 0;
            }
            int whiteId2 = 0;
            try {
                Resources res = app.getResources();
                String name = res.getResourceEntryName(layoutId);
                if (name.contains("_red_widget")) {
                    String whiteName = name.replace("_red_widget", "_widget");
                    whiteId2 = res.getIdentifier(whiteName, "layout", pkg);
                    if (whiteId2 != 0) {
                        str = "替换布局 " + name + " -> " + whiteName;
                    } else {
                        str = "红布局 " + name + " 无对应白布局,保持原样";
                    }
                    log(str);
                }
                whiteId = whiteId2;
            } catch (Throwable t) {
                log("解析布局名失败 id=0x" + Integer.toHexString(layoutId) + ": " + t);
                whiteId = whiteId2;
            }
            synchronized (sLayoutMap) {
                sLayoutMap.put(layoutId, whiteId);
            }
            return whiteId;
        }
    }

    private static void log(String msg) {
        Log.i("RedOneWhite", msg);
        XposedBridge.log("[RedOneWhite] " + msg);
    }
}
