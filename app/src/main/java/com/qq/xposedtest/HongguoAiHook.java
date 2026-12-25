package com.qq.xposedtest;

import android.os.Environment;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class HongguoAiHook implements IXposedHookLoadPackage {
    private static final String CLS_BIZ_INFO = "com.dragon.read.plugin.common.api.clientai.IClientAIBizInfoProvider";
    private static final String CLS_PROXY = "com.dragon.read.plugin.common.safeproxy.ClientAIPluginProxy";
    private static final String CLS_RERANK_RESULT = "com.dragon.read.ad.onestop.shortseries.rerank.model.SeriesRerankResultModel";
    private static final String CLS_RERANK_STRATEGY = "com.dragon.read.ad.onestop.shortseries.rerank.model.SeriesResultStrategyModel";
    private static final String CLS_RESULT_WRAPPER = "com.dragon.read.plugin.common.api.clientai.BizResultWrapper";
    private static final String PKG = "com.phoenix.read";
    private static final String TAG = "HG-AI";
    private static final String LOG_PATH = Environment.getExternalStorageDirectory() + "/hg_ai_hook.log";
    private static final SimpleDateFormat FMT = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lp) {
        if ("com.phoenix.read".equals(lp.packageName)) {
            log("注入成功，进程=" + lp.processName);
            hookClientAi(lp.classLoader);
            hookRerankResult(lp.classLoader);
        }
    }

    private void hookClientAi(ClassLoader cl) {
        Class<?> proxy = safeFind("com.dragon.read.plugin.common.safeproxy.ClientAIPluginProxy", cl);
        if (proxy == null) {
            log("找不到 ClientAIPluginProxy，跳过 clientai 抓取");
            return;
        }
        String[] strArr = {"runTask", "runLLMTask"};
        for (int i = 0; i < 2; i++) {
            final String method = strArr[i];
            XposedBridge.hookAllMethods(proxy, method, new XC_MethodHook() { // from class: com.qq.xposedtest.HongguoAiHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam p) {
                    try {
                        Object info = HongguoAiHook.this.firstOfType(p.args, "com.dragon.read.plugin.common.api.clientai.IClientAIBizInfoProvider");
                        String biz = info == null ? "?" : HongguoAiHook.str(XposedHelpers.callMethod(info, "provideBizName", new Object[0]));
                        Object in = info == null ? null : XposedHelpers.callMethod(info, "provideBizData", new Object[0]);
                        HongguoAiHook.log(method + " ◀入参 biz=" + biz + " data=" + HongguoAiHook.str(in));
                        for (int i2 = 0; i2 < p.args.length; i2++) {
                            HongguoAiHook.this.wrapCallback(p.args[i2], biz, method);
                        }
                    } catch (Throwable t) {
                        HongguoAiHook.log(method + " 入参读取异常 " + t);
                    }
                }
            });
        }
        log("已挂 ClientAIPluginProxy.runTask / runLLMTask");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wrapCallback(Object cb, final String biz, final String from) {
        if (cb == null) {
            return;
        }
        try {
            XposedHelpers.findAndHookMethod(cb.getClass(), "onResult", new Object[]{"com.dragon.read.plugin.common.api.clientai.BizResultWrapper", new XC_MethodHook() { // from class: com.qq.xposedtest.HongguoAiHook.2
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam q) {
                    try {
                        Object w = q.args[0];
                        Object result = XposedHelpers.getObjectField(w, "result");
                        boolean ok = XposedHelpers.getBooleanField(w, "success");
                        HongguoAiHook.log(from + " ▶出参 biz=" + biz + " success=" + ok + " result=" + HongguoAiHook.str(result));
                    } catch (Throwable t) {
                        HongguoAiHook.log("onResult 读取异常 " + t);
                    }
                }
            }});
        } catch (Throwable th) {
        }
    }

    private void hookRerankResult(ClassLoader cl) {
        Class<?> strategy = safeFind("com.dragon.read.ad.onestop.shortseries.rerank.model.SeriesResultStrategyModel", cl);
        Class<?> result = safeFind("com.dragon.read.ad.onestop.shortseries.rerank.model.SeriesRerankResultModel", cl);
        if (strategy == null && result == null) {
            log("找不到 rerank 结果模型，跳过（可能本版本改名）");
            return;
        }
        XC_MethodHook dump = new XC_MethodHook() { // from class: com.qq.xposedtest.HongguoAiHook.3
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam p) {
                HongguoAiHook.log("rerank结果 " + p.thisObject.getClass().getSimpleName() + " => " + HongguoAiHook.this.dumpFields(p.thisObject));
            }
        };
        if (strategy != null) {
            hookToString(strategy, dump);
            log("已挂 SeriesResultStrategyModel");
        }
        if (result != null) {
            hookToString(result, dump);
            log("已挂 SeriesRerankResultModel");
        }
    }

    private void hookToString(Class<?> c, XC_MethodHook h) {
        try {
            XposedHelpers.findAndHookMethod(c, "toString", new Object[]{h});
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String dumpFields(Object o) {
        StringBuilder sb = new StringBuilder("{");
        try {
            for (Field f : o.getClass().getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers())) {
                    f.setAccessible(true);
                    sb.append(f.getName()).append('=').append(str(f.get(o))).append(", ");
                }
            }
        } catch (Throwable t) {
            sb.append("err ").append(t);
        }
        return sb.append('}').toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object firstOfType(Object[] args, String ifaceName) {
        for (Object a : args) {
            if (a != null) {
                for (Class<?> c = a.getClass(); c != null; c = c.getSuperclass()) {
                    for (Class<?> i : c.getInterfaces()) {
                        if (ifaceName.equals(i.getName())) {
                            return a;
                        }
                    }
                }
            }
        }
        return null;
    }

    private Class<?> safeFind(String name, ClassLoader cl) {
        try {
            return XposedHelpers.findClass(name, cl);
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String str(Object o) {
        if (o == null) {
            return "null";
        }
        try {
            return String.valueOf(o);
        } catch (Throwable t) {
            return "<" + t + ">";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized void log(String msg) {
        String line = "[HG-AI][" + FMT.format(new Date()) + "] " + msg;
        XposedBridge.log(line);
        try {
            FileWriter w = new FileWriter(new File(LOG_PATH), true);
            try {
                w.write(line);
                w.write(10);
                w.close();
            } catch (Throwable th) {
                try {
                    w.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
        }
    }
}
