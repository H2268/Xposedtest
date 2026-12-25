package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.app.NotificationChannel;
import android.content.Intent;
import android.net.LinkProperties;
import android.net.RouteInfo;
import android.os.Bundle;
import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemAppsHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/qq/xposedtest/coloros/SystemAppsHook;", "", "<init>", "()V", "TAG", "", "installNotificationManager", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "installSecurityPermission", "installWirelessSettings", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemAppsHook {
    public static final SystemAppsHook INSTANCE = new SystemAppsHook();
    private static final String TAG = "ColorOsSysApps";

    private SystemAppsHook() {
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0088  */
    public final void installNotificationManager(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object obj;
        boolean z = false;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            SystemAppsHook systemAppsHook = this;
            XposedHelpers.findAndHookMethod(NotificationChannel.class, "isBlockable", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAppsHook$installNotificationManager$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "app_notif_unlock", false, 2, null)) {
                        param.setResult(true);
                    }
                }
            }});
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findClass("com.oplus.notificationmanager.property.uicontroller.x1", lpparam.classLoader));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            Class cls = (Class) objM3559constructorimpl2;
            if (cls != null) {
                Object[] declaredMethods = cls.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                Object[] objArr = declaredMethods;
                int length = objArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        Object obj2 = objArr[i];
                        Method method = (Method) obj2;
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE) && parameterTypes.length == 2 && Intrinsics.areEqual(parameterTypes[0], NotificationChannel.class)) {
                            z = true;
                            if (!Intrinsics.areEqual(parameterTypes[1], Boolean.TYPE)) {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            obj = obj2;
                            break;
                        }
                        i++;
                    } else {
                        obj = null;
                        break;
                    }
                }
                Method method2 = (Method) obj;
                if (method2 != null) {
                    XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAppsHook$installNotificationManager$1$2
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "app_notif_unlock", false, 2, null) && param.args[0] != null) {
                                param.setResult(true);
                            }
                        }
                    });
                }
            }
            systemAppsHook.log("已安装通知管理解除限制 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("通知管理解除限制 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final void installSecurityPermission(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.oplusos.securitypermission.permission.ui.AppStartConfirmDialogActivity", lpparam.classLoader), "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAppsHook$installSecurityPermission$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intent intent;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "app_perm_always_allow", false, 2, null)) {
                        Object obj = param.thisObject;
                        Activity act = obj instanceof Activity ? (Activity) obj : null;
                        if (act != null && (intent = act.getIntent()) != null && intent.getIntExtra("activity_start_confirm_version", 0) == 2) {
                            intent.putExtra("activity_start_confirm_version", 0);
                        }
                    }
                }
            }});
            log("已安装应用跳转始终允许 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("应用跳转始终允许 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final void installWirelessSettings(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookMethod(XposedHelpers.findClass("com.android.settings.wifi.details2.WifiDetailPreferenceController2", lpparam.classLoader), "refreshIpLayerInfo", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.SystemAppsHook$installWirelessSettings$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object objM3559constructorimpl2 = null;
                    Object next;
                    Object next2;
                    String gateway;
                    InetAddress gateway2;
                    RouteInfo routeInfo;
                    Object ipPref;
                    Object objM3559constructorimpl3 = null;
                    InetAddress gateway3;
                    RouteInfo routeInfo2;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "app_wifi_gateway", false, 2, null)) {
                        try {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            Object objectField = XposedHelpers.getObjectField(param.thisObject, "mLinkProperties");
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objectField instanceof LinkProperties ? (LinkProperties) objectField : null);
                        } catch (Throwable th) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                            objM3559constructorimpl2 = null;
                        }
                        LinkProperties lp = (LinkProperties) objM3559constructorimpl2;
                        if (lp == null) {
                            return;
                        }
                        Iterable routes = lp.getRoutes();
                        Intrinsics.checkNotNullExpressionValue(routes, "getRoutes(...)");
                        Iterator it = routes.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            } else {
                                next = it.next();
                                routeInfo2 = (RouteInfo) next;
                            }
                        } while (!(routeInfo2.isDefaultRoute() && routeInfo2.hasGateway() && (routeInfo2.getGateway() instanceof Inet4Address)));
                        RouteInfo routeInfo3 = (RouteInfo) next;
                        if (routeInfo3 == null || (gateway3 = routeInfo3.getGateway()) == null || (gateway = gateway3.getHostAddress()) == null) {
                            Iterable routes2 = lp.getRoutes();
                            Intrinsics.checkNotNullExpressionValue(routes2, "getRoutes(...)");
                            Iterator it2 = routes2.iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next2 = null;
                                    break;
                                } else {
                                    next2 = it2.next();
                                    routeInfo = (RouteInfo) next2;
                                }
                            } while (!(routeInfo.hasGateway() && (routeInfo.getGateway() instanceof Inet4Address)));
                            RouteInfo routeInfo4 = (RouteInfo) next2;
                            gateway = (routeInfo4 == null || (gateway2 = routeInfo4.getGateway()) == null) ? null : gateway2.getHostAddress();
                            if (gateway == null) {
                                return;
                            }
                        }
                        try {
                            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            ipPref = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.getObjectField(param.thisObject, "mIpAddressPref"));
                        } catch (Throwable th2) {
                            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            ipPref = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(ipPref)) {
                            ipPref = null;
                        }
                        if (ipPref == null) {
                            return;
                        }
                        try {
                            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            Object objCallMethod = XposedHelpers.callMethod(ipPref, "getSummary", new Object[0]);
                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod != null ? objCallMethod.toString() : null);
                        } catch (Throwable th3) {
                            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                            objM3559constructorimpl3 = null;
                        }
                        String curSummary = (String) objM3559constructorimpl3;
                        if (curSummary == null) {
                            curSummary = "";
                        }
                        if (!(curSummary.length() > 0) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) curSummary, (CharSequence) gateway, false, 2, (Object) null)) {
                            return;
                        }
                        try {
                            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(ipPref, "setSummary", new Object[]{curSummary + "\n网关：" + gateway}));
                        } catch (Throwable th4) {
                            Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                        }
                    }
                }
            }});
            log("已安装 Wi-Fi 详情显示网关 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("Wi-Fi 详情显示网关 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void log(String msg) {
        Log.i("ColorOsSysApps", msg);
        XposedBridge.log("[ColorOsSysApps] " + msg);
    }
}
