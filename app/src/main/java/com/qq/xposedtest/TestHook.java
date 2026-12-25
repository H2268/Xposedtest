package com.qq.xposedtest;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.qq.xposedtest.wechat.WechatHook;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class TestHook implements IXposedHookLoadPackage {
    private static final String ES_CLASS_NAME = "com.estrongs.android.pop.app.account.model.AccountInfo";
    private static final String ES_METHOD = "getIsVip";
    private static final String ES_PACKAGE_NAME = "com.estrongs.android.pop";
    private static final String TAG = "hxd XPosed---：";
    private static final String WANG_VPN_CLASS_NAME = "com.google.android.gms.ads.AdView";
    private static final String WANG_VPN_METHOD_NAME = "loadAd";
    private static final String WANG_VPN_PACKAGE_NAME = "com.sticktoit";
    private static MyHttpServer httpServer;
    private TextView mAutoEnterOrderPageTv;
    private volatile Object mDaMaiFragment;
    private volatile Object mSkuData;
    private View mSubmitOrderView;
    private volatile Object mUltronPresenter;
    private static final AtomicInteger mRetryCreateOrderCount = new AtomicInteger(0);
    private static final AtomicInteger mRetrySubmitOrderCount = new AtomicInteger(0);
    private static final AtomicBoolean sHasSend = new AtomicBoolean(false);
    private static final AtomicBoolean sHasHook = new AtomicBoolean(false);
    private static final AtomicBoolean autoSubmitOrder = new AtomicBoolean(false);
    private static final AtomicBoolean autoEnterOrderPage = new AtomicBoolean(true);
    private static final AtomicBoolean enableSkuDataCache = new AtomicBoolean(false);
    private static final AtomicBoolean enableRetrySubmitOrder = new AtomicBoolean(false);
    private final Random random = new Random();
    private volatile boolean mAlreadySubmitOrder = false;
    private volatile boolean mNeedRetryCreateOrder = true;
    private final Object mTag = new Object();

    private void getAllChildViews(View view, List<View> allViews) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View child = viewGroup.getChildAt(i);
                allViews.add(child);
                getAllChildViews(child, allViews);
            }
            return;
        }
        allViews.add(view);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        try {
            handleLoadPackageInternal(lpparam);
        } catch (Throwable t) {
            Log.w("hxd XPosed---：", "handleLoadPackage error for " + lpparam.packageName + ": " + t);
        }
    }

    private void handleLoadPackageInternal(XC_LoadPackage.LoadPackageParam lpparam) {
        if (lpparam.packageName.equals("com.sohu.inputmethod.sogou")) {
            safeFindAndHookMethod("com.sohu.inputmethod.guide.f", lpparam.classLoader, "L", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    Object thisObject = param.thisObject;
                    int type = XposedHelpers.getIntField(thisObject, "A");
                    if (type >= 100 && type <= 104) {
                        param.setResult((Object) null);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            });
        }
        if (lpparam.packageName.equals("com.estrongs.android.pop")) {
            hookMethod(lpparam, "com.estrongs.android.pop", "com.estrongs.android.pop.app.account.model.AccountInfo", "getIsVip", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    Log.d("hxd XPosed---：", "hook到方法：" + param.method);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    Log.d("hxd XPosed---：", "hook返回值 原返回值：" + param.getResult());
                    param.setResult(true);
                }
            });
        }
        if (lpparam.packageName.equals("com.eg.android.AlipayGphone")) {
            safeFindAndHookMethod("okhttp3.OkHttpClient$Builder", lpparam.classLoader, "proxy", Proxy.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    if (param.args[0] == Proxy.NO_PROXY) {
                        System.out.println("hxd hook NO_PROXY");
                        param.setResult(param.thisObject);
                    }
                }
            });
            safeFindAndHookMethod("com.alipay.android.widgets.asset.my.v95.view.MyTabTitleBar$FixTitleBar$6", lpparam.classLoader, "onClick", View.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.4
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    param.setResult((Object) null);
                }
            });
            safeFindAndHookMethod("com.alipay.android.widgets.asset.my.v95.view.MyTabTitleBar$FixTitleBar", lpparam.classLoader, "onExpose", String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.5
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    View currentInstance = (View) param.thisObject;
                    View protectTittle = currentInstance.findViewById(1342505037);
                    if (protectTittle != null) {
                        protectTittle.setVisibility(8);
                    }
                    View arrow = currentInstance.findViewById(1342504967);
                    if (arrow != null) {
                        arrow.setVisibility(8);
                    }
                    View rightIcon = currentInstance.findViewById(789184903);
                    if (rightIcon != null) {
                        rightIcon.setVisibility(8);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            });
        }
        if (lpparam.packageName.equals("com.custom.zktimehelp")) {
            try {
                XposedHelpers.findAndHookMethod("com.custom.zktimehelp.ui.MainActivity", lpparam.classLoader, "T", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.6
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.beforeHookedMethod(param);
                        param.setResult((Object) null);
                    }

                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.afterHookedMethod(param);
                    }
                }});
            } catch (Exception e) {
                System.out.println("hxd111 :" + e);
            }
        }
        if (lpparam.packageName.equals("com.yiqixie.kem")) {
            Class clazz = XposedHelpers.findClass("android.view.View", lpparam.classLoader);
            XposedBridge.hookAllMethods(clazz, "performClick", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.7
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    Object listenerInfoObject = XposedHelpers.getObjectField(param.thisObject, "mListenerInfo");
                    Object mOnClickListenerObject = XposedHelpers.getObjectField(listenerInfoObject, "mOnClickListener");
                    String callbackType = mOnClickListenerObject.getClass().getName();
                    Log.d("hxd", callbackType);
                }
            });
            try {
                XposedHelpers.findAndHookMethod("pc0.i", lpparam.classLoader, "getRoomUIMessageLayoutId", new Object[]{XposedHelpers.findClass("com.yiqixie.kem.im.data.entity.message.Message", lpparam.classLoader), new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.8
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.beforeHookedMethod(param);
                        System.out.println("hxd:" + param.args[0]);
                    }

                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.afterHookedMethod(param);
                    }
                }});
            } catch (Throwable e2) {
                System.out.println("hxd:" + e2);
            }
        }
        if (lpparam.packageName.equals("com.jz.xydj")) {
            safeFindAndHookMethod("okhttp3.OkHttpClient$Builder", lpparam.classLoader, "proxy", Proxy.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.10
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    if (param.args[0] == Proxy.NO_PROXY) {
                        System.out.println("hxd hook NO_PROXY");
                        param.setResult(param.thisObject);
                    }
                }
            });
            safeFindAndHookMethod("n7.a0", lpparam.classLoader, "b", Integer.TYPE, Integer.TYPE, String.class, Integer.TYPE, Long.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.11
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    int i2 = ((Integer) param.args[0]).intValue();
                    int i10 = ((Integer) param.args[1]).intValue();
                    String str = (String) param.args[2];
                    int i11 = ((Integer) param.args[3]).intValue();
                    long j10 = ((Long) param.args[4]).longValue();
                    XposedBridge.log("hxd Original parameters: parent_id=" + i2 + ", id=" + i10 + ", son_video_url=" + str + ", num=" + i11 + ", j10=" + j10);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    Object result = param.getResult();
                    if (result != null) {
                        XposedBridge.log("hxd afterHookedMethod: Result=" + result.toString());
                    }
                }
            });
        }
        if (lpparam.packageName.equals("com.miui.securitycenter")) {
            safeFindAndHookMethod("com.miui.permcenter.install.c", lpparam.classLoader, "f", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.12
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    param.setResult(false);
                }
            });
        }
        if (lpparam.packageName.equals("com.catchingnow.icebox")) {
            safeFindAndHookMethod("com.catchingnow.icebox.provider.r1", lpparam.classLoader, "O", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.13
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hook到了：" + param.method.getName());
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    param.setResult(Boolean.TRUE);
                    System.out.println("hook：修改结果为true");
                }
            });
        }
        if (lpparam.packageName.equals("cn.soulapp.android")) {
            hookMethod(lpparam, "cn.soulapp.android", "cn.soulapp.android.lib.common.bean.ChatLimitModel", "isLimit", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.21
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    Log.d("hxd XPosed---：", "hook到方法：" + param.method);
                    param.setResult(false);
                }
            });
            hookMethod(lpparam, "cn.soulapp.android", "cn.soulapp.android.component.square.schoolbar.bean.SchoolBarInfo", "getState", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.22
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    Log.d("hxd XPosed---：", "hook到方法：" + param.method);
                    param.setResult(2);
                }
            });
            safeFindAndHookMethod("cn.soulapp.android.component.chat.fragment.ConversationFragment", lpparam.classLoader, "initViewsAndEvents", "android.view.View", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.23
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("soul hook");
                        XposedHelpers.setObjectField(param.thisObject, "conversationLimitHintView", (Object) null);
                        XposedHelpers.setObjectField(param.thisObject, "X", (Object) null);
                    } catch (Exception e3) {
                        System.out.println("soul1113");
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            });
        }
        if (lpparam.packageName.equals("com.tencent.mm")) {
            XposedHelpers.findAndHookMethod(Activity.class, "startActivity", new Object[]{Intent.class, Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.24
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    Intent intent = (Intent) param.args[0];
                    if (intent == null || intent.getComponent() == null) {
                        return;
                    }
                    String target = intent.getComponent().getClassName();
                    if (target.equals("com.tencent.mm.plugin.webview.ui.tools.WebViewUI") || target.equals("com.tencent.mm.plugin.webview.ui.tools.preload.TmplWebViewTooLMpUI") || target.equals("com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewTooLMpUI") || target.equals("com.tencent.mm.plugin.brandservice.ui.timeline.preload.ui.TmplWebViewMMUI")) {
                        intent.addFlags(524288);
                        intent.addFlags(134217728);
                    }
                }
            }});
            new WechatHook(lpparam).install();
        }
        if (lpparam.packageName.equals("cn.damai")) {
            try {
                XposedHelpers.findAndHookMethod("java.lang.ClassLoader", lpparam.classLoader, "loadClass", new Object[]{String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.25
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.afterHookedMethod(param);
                        String className = (String) param.args[0];
                        if (className.equals("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuActivity") && !TestHook.sHasHook.get()) {
                            TestHook.sHasHook.set(true);
                            System.out.println("hxd111加载大麦成功，开始hook！");
                            TestHook.this.hookDamaiMethodWithClassLoader((ClassLoader) param.thisObject);
                        }
                    }
                }});
            } catch (Throwable e3) {
                System.out.println("hxd111 hook ClassLoader error:" + e3);
            }
        }
    }

    private void safeFindAndHookMethod(String className, ClassLoader classLoader, String methodName, Object... parameterTypesAndCallback) {
        try {
            XposedHelpers.findAndHookMethod(className, classLoader, methodName, parameterTypesAndCallback);
        } catch (Throwable t) {
            Log.w("hxd XPosed---：", "Skip hook " + className + "#" + methodName + ": " + t.getClass().getSimpleName());
        }
    }

    private void hookMethod(XC_LoadPackage.LoadPackageParam lpparam, String packageName, String className, String method, Object... parameterTypesAndCallback) {
        try {
            Log.d("hxd XPosed---：", "hook到包名：" + packageName);
            Log.d("hxd XPosed---：", "准备hook方法：" + className + "." + method);
            XposedHelpers.findAndHookMethod(lpparam.classLoader.loadClass(className), method, parameterTypesAndCallback);
        } catch (Throwable e) {
            Log.e("hxd XPosed---：", "hook失败：" + e.getMessage());
        }
    }

    private static void printStackTrace() {
        Throwable ex = new Throwable();
        StackTraceElement[] stackElements = ex.getStackTrace();
        for (StackTraceElement element : stackElements) {
            Log.d("hxd111", "at " + element.getClassName() + "." + element.getMethodName() + "(" + element.getFileName() + ":" + element.getLineNumber() + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hookDamaiMethodWithClassLoader(ClassLoader classLoader) {
        try {
            XposedHelpers.findAndHookMethod("com.alibaba.surgeon.instrument.InstrumentAPI", classLoader, "support", new Object[]{classLoader.loadClass("com.alibaba.surgeon.bridge.ISurgeon"), String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.26
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    param.setResult(false);
                }
            }});
            XposedHelpers.findAndHookMethod("tb.xf4", classLoader, "h", new Object[]{String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.27
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    param.setResult(false);
                }
            }});
            XposedHelpers.findAndHookMethod("tb.xf4", classLoader, "b", new Object[]{MotionEvent.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.28
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    param.setResult(true);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.view.activity.DmOrderActivity", classLoader, "enableBlocker", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.29
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("hxd111 enableBlocker");
                        ((View) XposedHelpers.getObjectField(param.thisObject, "blocker")).setVisibility(8);
                        param.setResult((Object) null);
                    } catch (Throwable t) {
                        System.out.println("hxd111 enableBlocker error:" + t);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.trade.newtradeorder.ui.projectdetail.projectdetailnew.mvp.ProjectViewFragment", classLoader, "isLogin", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.30
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    param.setResult(true);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.trade.newtradeorder.ui.projectdetail.projectdetailnew.bottom.BottomViewPage$j", classLoader, "onCountDownTip", new Object[]{Long.TYPE, String.class, String.class, String.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.31
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.trade.newtradeorder.ui.projectdetail.projectdetailnew.bottom.BottomViewPage", classLoader, "timeCountDownFinished", new Object[]{Boolean.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.32
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    DateTimeFormatter withMillis = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
                    System.out.println("hxd111 BottomViewPage 倒计时结束：" + LocalTime.now().format(withMillis));
                    if (TestHook.this.mDaMaiFragment != null) {
                        System.out.println("hxd111 倒计时结束自动打开sku页面");
                        XposedHelpers.callMethod(TestHook.this.mDaMaiFragment, "openSkuActivity", new Object[0]);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.trade.newtradeorder.ui.projectdetail.projectdetailnew.mvp.ProjectViewFragment", classLoader, "openSkuActivity", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.33
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 入口页请求打开sku页面");
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.trade.newtradeorder.ui.projectdetail.projectdetailnew.mvp.ProjectViewFragment", classLoader, "updateWantSee", new Object[]{Boolean.TYPE, "cn.damai.trade.newtradeorder.ui.projectdetail.projectdetailnew.bean.WantFrom", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.34
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 更新wantsee");
                    TestHook.this.addView(param);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("tb.zy2", classLoader, "handleUri", new Object[]{Context.class, Uri.class, Bundle.class, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.35
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        if (!TestHook.enableSkuDataCache.get()) {
                            System.out.println("hxd111 未启用sku数据缓存");
                            return;
                        }
                        Bundle bundle = (Bundle) param.args[2];
                        if (TestHook.this.mSkuData != null) {
                            Object itemBasicInfo = XposedHelpers.getObjectField(TestHook.this.mSkuData, "itemBasicInfo");
                            if (itemBasicInfo != null) {
                                System.out.println("hxd111 sku数据不为空：" + XposedHelpers.getObjectField(itemBasicInfo, "itemTitle"));
                                if (String.valueOf(XposedHelpers.getObjectField(itemBasicInfo, "itemId")).equals(bundle.getString("itemId"))) {
                                    bundle.putSerializable("skubean", (Serializable) TestHook.this.mSkuData);
                                    System.out.println("hxd111 强制添加sku数据：" + XposedHelpers.getObjectField(itemBasicInfo, "itemTitle"));
                                } else {
                                    System.out.println("hxd111 强制添加sku数据失败： sku data itemId:" + XposedHelpers.getObjectField(itemBasicInfo, "itemId") + "  bundle itemId:" + bundle.getString("itemId"));
                                }
                            } else {
                                System.out.println("hxd111 强制添加sku数据失败：itemBasicInfo is null");
                            }
                        }
                        TestHook.this.mSkuData = null;
                        System.out.println("hxd111 handleUri: bundle:" + param.args[2]);
                    } catch (Throwable t) {
                        System.out.println("hxd111 handleUri error:" + t);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment", classLoader, "buyNow", new Object[]{String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.36
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 buyNow:" + param.args[0]);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment", classLoader, "onViewCreated", new Object[]{View.class, Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.37
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    try {
                        System.out.println("hxd111 sku页面创建完成");
                        Bundle bundle = (Bundle) XposedHelpers.callMethod(param.thisObject, "getArguments", new Object[0]);
                        if (bundle != null) {
                            System.out.println("hxd111 bundle:" + bundle.toString());
                        } else {
                            System.out.println("hxd111 bundle为空");
                        }
                        if (XposedHelpers.getObjectField(param.thisObject, "mSkuBean") != null) {
                            System.out.println("hxd111 sku缓存数据不为空");
                        } else {
                            System.out.println("hxd111 sku缓存数据为空");
                        }
                    } catch (Throwable e) {
                        System.out.println("hxd111 异常：" + e);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment$12", classLoader, "onChanged", new Object[]{classLoader.loadClass("cn.damai.commonbusiness.seatbiz.sku.qilin.bean.SkuBean"), new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.38
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    TestHook.this.mSkuData = param.args[0];
                    System.out.println("hxd111 skubean数据变化:" + param.args[0]);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment", classLoader, "initData", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.39
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 initData");
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment", classLoader, "loadCacheParam", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.40
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 loadCacheParam");
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment", classLoader, "updateAllview", new Object[]{String.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.41
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    try {
                        if (TestHook.autoEnterOrderPage.get()) {
                            System.out.println("hxd111 updateAllview end，buy Now");
                            Object skuBottomInfo = XposedHelpers.getObjectField(param.thisObject, "skuBottomInfo");
                            XposedHelpers.setBooleanField(skuBottomInfo, "isCanClickable", true);
                            XposedHelpers.callMethod(param.thisObject, "goBottomBtn", new Object[0]);
                        } else {
                            System.out.println("hxd111 updateAllview end，not buy Now");
                        }
                    } catch (Throwable e) {
                        System.out.println("hxd111" + e);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.commonbusiness.seatbiz.sku.qilin.ui.NcovSkuFragment", classLoader, "goBottomBtn", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.42
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        Object object = XposedHelpers.getObjectField(param.thisObject, "skuBottomInfo");
                        System.out.println("hxd111 goBottomBtn:" + XposedHelpers.getObjectField(object, "isCanClickable"));
                    } catch (Throwable e) {
                        System.out.println("hxd111" + e);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("tb.zy2", classLoader, "handleUri", new Object[]{Context.class, Uri.class, Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.43
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("hxd111 进入订单页handleUri: bundle:" + param.args[2]);
                    } catch (Throwable e) {
                        System.out.println("hxd111" + e);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.view.activity.DmOrderActivity", classLoader, "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.44
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 大麦订单页面 onCreate开始");
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    System.out.println("hxd111 大麦订单页面 onCreate结束");
                    TestHook.this.mUltronPresenter = XposedHelpers.getObjectField(param.thisObject, "mPresenter");
                }
            }});
            XposedHelpers.findAndHookMethod("com.taobao.android.dinamicx.widget.DXWidgetNode", classLoader, "onBindEvent", new Object[]{Context.class, View.class, Long.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.45
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    View view = (View) param.args[1];
                    if (view.toString().contains("DXNativeTextView") && (view instanceof TextView) && ((TextView) view).getText().toString().equals("立即提交")) {
                        TextView submitOrderView = (TextView) param.args[1];
                        System.out.println("hxd111 获取到提交订单view:" + submitOrderView.hashCode() + ", " + ((Object) submitOrderView.getText()) + ", mAlreadySubmitOrder:" + TestHook.this.mAlreadySubmitOrder + ", autoSubmitOrder:" + TestHook.autoSubmitOrder);
                        TestHook.this.mSubmitOrderView = submitOrderView;
                        if (TestHook.autoSubmitOrder.get() && !TestHook.this.mNeedRetryCreateOrder && !TestHook.this.mAlreadySubmitOrder) {
                            TestHook.this.mAlreadySubmitOrder = true;
                            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.qq.xposedtest.TestHook.45.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    System.out.println("hxd111 自动提交订单");
                                    TestHook.this.mSubmitOrderView.performClick();
                                }
                            }, 10L);
                        }
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.net.UltronPresenter", classLoader, "createOrder", new Object[]{classLoader.loadClass("tb.po5"), new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.46
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.net.UltronPresenter", classLoader, "buildPage", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.47
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    System.out.println("hxd111 开始构建订单");
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.net.UltronPresenter$6", classLoader, "onError", new Object[]{Integer.TYPE, "mtopsdk.mtop.domain.MtopResponse", "java.lang.Object", Boolean.TYPE, "java.util.Map", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.48
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("hxd111 构建订单失败---> param.args[0]:" + param.args[0] + ", param.args[1]" + XposedHelpers.callMethod(param.args[1], "getResponseLog", new Object[0]) + ", param.args[2]" + param.args[2] + ", param.args[3]" + param.args[3] + ", param.args[4]" + param.args[4]);
                    } catch (Throwable t) {
                        System.out.println("hxd111" + t);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.view.activity.DmOrderActivity$a", classLoader, "onError", new Object[]{String.class, String.class, Integer.TYPE, String.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.49
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    final long delayTime;
                    super.afterHookedMethod(param);
                    int retryCount = TestHook.mRetryCreateOrderCount.get();
                    if (retryCount >= 0 && retryCount <= 15) {
                        delayTime = TestHook.this.random.nextInt(151);
                    } else {
                        delayTime = (retryCount <= 15 || retryCount > 50) ? TestHook.this.random.nextInt(301) + 400 : TestHook.this.random.nextInt(301) + 300;
                    }
                    if (TestHook.this.mNeedRetryCreateOrder && TestHook.this.mUltronPresenter != null) {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.qq.xposedtest.TestHook.49.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TestHook.mRetryCreateOrderCount.getAndIncrement();
                                System.out.println("hxd111 构建订单失败，自动重试中...重试次数：" + TestHook.mRetryCreateOrderCount + ", 延时尝试时间：" + delayTime);
                                XposedHelpers.callMethod(TestHook.this.mUltronPresenter, "buildPage", new Object[0]);
                            }
                        }, delayTime);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.view.activity.DmOrderActivity$a", classLoader, "onSuccess", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.50
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                    TestHook.this.mNeedRetryCreateOrder = false;
                    System.out.println("hxd111 构建订单成功，准备自动提交订单---> mSubmitOrderView == null:" + (TestHook.this.mSubmitOrderView == null) + ", mAlreadySubmitOrder:" + TestHook.this.mAlreadySubmitOrder);
                    TestHook.autoEnterOrderPage.set(false);
                    if (TestHook.this.mAutoEnterOrderPageTv != null) {
                        TestHook.this.mAutoEnterOrderPageTv.setText("自动进入订单页：" + TestHook.autoEnterOrderPage.get());
                    }
                    if (TestHook.this.mSubmitOrderView != null && !TestHook.this.mAlreadySubmitOrder && TestHook.autoSubmitOrder.get()) {
                        TestHook.this.mAlreadySubmitOrder = true;
                        TestHook.this.mSubmitOrderView.performClick();
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.net.UltronPresenter$7", classLoader, "onError", new Object[]{Integer.TYPE, classLoader.loadClass("mtopsdk.mtop.domain.MtopResponse"), Object.class, Boolean.TYPE, Map.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.51
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("hxd111 提交订单失败---> param.args[0]: " + param.args[0] + ",param.args[1]" + XposedHelpers.callMethod(param.args[1], "getResponseLog", new Object[0]) + ", param.args[2]" + param.args[2] + ", param.args[3]" + param.args[3] + ", param.args[4]" + param.args[4]);
                    } catch (Throwable t) {
                        System.out.println("hxd111" + t);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    final long delayTime;
                    super.afterHookedMethod(param);
                    int retryCount = TestHook.mRetrySubmitOrderCount.get();
                    if (retryCount >= 0 && retryCount <= 15) {
                        delayTime = TestHook.this.random.nextInt(151);
                    } else if (retryCount > 15 && retryCount <= 50) {
                        delayTime = TestHook.this.random.nextInt(301) + 300;
                    } else {
                        delayTime = TestHook.this.random.nextInt(801) + 400;
                    }
                    if (TestHook.enableRetrySubmitOrder.get() && !TestHook.this.mNeedRetryCreateOrder && TestHook.this.mSubmitOrderView != null) {
                        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.qq.xposedtest.TestHook.51.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TestHook.mRetrySubmitOrderCount.getAndIncrement();
                                TestHook.this.mSubmitOrderView.performClick();
                                System.out.println("hxd111 提交订单失败，自动重试中...重试次数：" + TestHook.mRetrySubmitOrderCount + ", 延时尝试时间：" + delayTime);
                            }
                        }, delayTime);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.ultron.net.UltronPresenter$7", classLoader, "onSuccess", new Object[]{Integer.TYPE, "mtopsdk.mtop.domain.MtopResponse", "java.lang.Object", "com.taobao.android.ultron.datamodel.IDMContext", "java.util.Map", new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.52
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    TestHook.enableRetrySubmitOrder.set(false);
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            try {
                XposedHelpers.findAndHookMethod("cn.damai.ultron.view.activity.DmOrderActivity", classLoader, "showCustomLoadingDialog", new Object[]{String.class, Boolean.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.53
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.beforeHookedMethod(param);
                        System.out.println("hxd111 showCustomLoadingDialog---> str:" + param.args[0] + ", cancelable:" + param.args[1]);
                    }

                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.afterHookedMethod(param);
                    }
                }});
                XposedHelpers.findAndHookMethod("cn.damai.ultron.view.activity.DmOrderActivity", classLoader, "showProFragment", new Object[]{Bundle.class, classLoader.loadClass("cn.damai.ultron.view.activity.DmOrderActivity$FragmentType"), new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.54
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.beforeHookedMethod(param);
                        System.out.println("hxd111 ---> bundle:" + param.args[0] + ", type:" + param.args[1]);
                    }

                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                        super.afterHookedMethod(param);
                    }
                }});
            } catch (Throwable t) {
                System.out.println("hxd111:" + t);
            }
            XposedHelpers.findAndHookMethod("cn.damai.ultron.utils.DmUltronRequestErrorUtils", classLoader, "g", new Object[]{classLoader.loadClass("cn.damai.ultron.view.activity.DmOrderActivity"), classLoader.loadClass("cn.damai.ultron.utils.DmUltronRequestErrorUtils$ErrorType"), String.class, String.class, String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.55
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("hxd111 g---> activity:" + param.args[0] + ", errorType:" + param.args[1] + ", args[2]:" + param.args[2] + ", args[3]:" + param.args[3] + ", args[4]:" + param.args[4]);
                    } catch (Throwable t2) {
                        System.out.println("hxd111:" + t2);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("cn.damai.uikit.view.DMThemeDialog", classLoader, "show", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.56
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        String content = ((TextView) XposedHelpers.getObjectField(param.thisObject, "h")).getText().toString();
                        if (content.contains("失效")) {
                            System.out.println("hxd111 自动点击页面失效弹窗，返回sku页面：" + content);
                            ((View) XposedHelpers.getObjectField(param.thisObject, "k")).performClick();
                        } else {
                            param.setResult((Object) null);
                            System.out.println("hxd111 阻止大麦弹窗：" + content);
                        }
                    } catch (Throwable t2) {
                        System.out.println("hxd111:" + t2);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
            XposedHelpers.findAndHookMethod("com.alibaba.wireless.security.open.middletier.fc.ui.ContainerActivity", classLoader, "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.TestHook.57
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.beforeHookedMethod(param);
                    try {
                        System.out.println("hxd111 尝试自动关闭验证码页面");
                        XposedHelpers.callMethod(param.thisObject, "finish", new Object[0]);
                    } catch (Throwable t2) {
                        System.out.println("hxd111:" + t2);
                    }
                }

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) throws Throwable {
                    super.afterHookedMethod(param);
                }
            }});
        } catch (Throwable e) {
            System.out.println("hxd111 hook with ClassLoader error: " + e);
        }
    }

    private void printlnField(Object object) {
        Field[] fields = object.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                Object value = field.get(object);
                System.out.println("hxd111 printlnField:" + field.getName() + ": " + value);
            } catch (IllegalAccessException e) {
                System.out.println("无法访问字段: " + field.getName());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addView(XC_MethodHook.MethodHookParam param) {
        try {
            this.mDaMaiFragment = param.thisObject;
            Activity activity = (Activity) XposedHelpers.getObjectField(this.mDaMaiFragment, "mActivity");
            ViewGroup rootView = (ViewGroup) activity.findViewById(16908290);
            if (rootView.findViewWithTag(this.mTag) == null) {
                System.out.println("hxd111 入口页增加按钮");
                TextView textView = new TextView(activity);
                textView.setTag(this.mTag);
                textView.setText("倒计时结束自动打开sku");
                textView.setTextColor(-65536);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.TestHook.58
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        XposedHelpers.callMethod(TestHook.this.mDaMaiFragment, "openSkuActivity", new Object[0]);
                    }
                });
                FrameLayout.LayoutParams layoutParams1 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams1.gravity = 17;
                ((ViewGroup) activity.findViewById(16908290)).addView(textView, layoutParams1);
                textView.bringToFront();
                this.mAutoEnterOrderPageTv = new TextView(activity);
                this.mAutoEnterOrderPageTv.setText("自动进入订单页：" + autoEnterOrderPage.get());
                this.mAutoEnterOrderPageTv.setTextColor(-65536);
                this.mAutoEnterOrderPageTv.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.TestHook.59
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        TestHook.autoEnterOrderPage.set(!TestHook.autoEnterOrderPage.get());
                        TestHook.this.mAutoEnterOrderPageTv.setText("自动进入订单页：" + TestHook.autoEnterOrderPage.get());
                    }
                });
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams2.gravity = 17;
                layoutParams2.topMargin = 200;
                rootView.addView(this.mAutoEnterOrderPageTv, layoutParams2);
                this.mAutoEnterOrderPageTv.bringToFront();
                final TextView autoSubmitOrderTv = new TextView(activity);
                autoSubmitOrderTv.setText("自动提交订单：" + autoSubmitOrder.get());
                autoSubmitOrderTv.setTextColor(-65536);
                autoSubmitOrderTv.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.TestHook.60
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        TestHook.autoSubmitOrder.set(!TestHook.autoSubmitOrder.get());
                        autoSubmitOrderTv.setText("自动提交订单：" + TestHook.autoSubmitOrder.get());
                    }
                });
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams3.gravity = 17;
                layoutParams3.topMargin = 400;
                rootView.addView(autoSubmitOrderTv, layoutParams3);
                autoSubmitOrderTv.bringToFront();
                final TextView enableRetrySubmitOrderTv = new TextView(activity);
                enableRetrySubmitOrderTv.setText("自动重试提交订单：" + enableRetrySubmitOrder.get());
                enableRetrySubmitOrderTv.setTextColor(-65536);
                enableRetrySubmitOrderTv.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.TestHook.61
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        TestHook.enableRetrySubmitOrder.set(!TestHook.enableRetrySubmitOrder.get());
                        enableRetrySubmitOrderTv.setText("自动重试提交订单：" + TestHook.enableRetrySubmitOrder.get());
                    }
                });
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams4.gravity = 17;
                layoutParams4.topMargin = 600;
                rootView.addView(enableRetrySubmitOrderTv, layoutParams4);
                enableRetrySubmitOrderTv.bringToFront();
            }
        } catch (Throwable t) {
            System.out.println("hxd111 error: " + t);
        }
    }
}
