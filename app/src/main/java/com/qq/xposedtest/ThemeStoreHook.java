package com.qq.xposedtest;

import android.content.pm.ApplicationInfo;
import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindMethod;
import org.luckypray.dexkit.query.matchers.ClassMatcher;
import org.luckypray.dexkit.query.matchers.MethodMatcher;
import org.luckypray.dexkit.query.matchers.MethodsMatcher;
import org.luckypray.dexkit.result.MethodData;
import org.luckypray.dexkit.result.MethodDataList;

/* JADX INFO: compiled from: ThemeStoreHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J*\u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J9\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0014\"\u00020\u0011H\u0002¢\u0006\u0002\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0002¨\u0006\u0019"}, d2 = {"Lcom/qq/xposedtest/ThemeStoreHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookStaticDtosAndReceivers", "cl", "Ljava/lang/ClassLoader;", "hookObfuscatedTrialDialogs", "safeHookReturn", "className", "", "methodName", "returnValue", "", "safeHookMethod", "parameterTypesAndCallback", "", "(Ljava/lang/ClassLoader;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V", "blockMethodHook", "Lde/robv/android/xposed/XC_MethodHook;", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ThemeStoreHook implements IXposedHookLoadPackage {
    private static final String TAG = "ThemeStoreHook";
    private static final String TARGET_PKG = "com.heytap.themestore";

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (Intrinsics.areEqual(lpparam.packageName, "com.heytap.themestore")) {
            ClassLoader cl = lpparam.classLoader;
            Intrinsics.checkNotNull(cl);
            hookStaticDtosAndReceivers(cl);
            if (Intrinsics.areEqual(lpparam.processName, "com.heytap.themestore")) {
                hookObfuscatedTrialDialogs(lpparam);
            }
        }
    }

    private final void hookStaticDtosAndReceivers(ClassLoader cl) {
        safeHookReturn(cl, "com.oppo.cdo.card.theme.dto.vip.VipUserDto", "getVipStatus", 1);
        safeHookReturn(cl, "com.oppo.cdo.card.theme.dto.vip.VipUserDto", "getVipDays", 999);
        safeHookReturn(cl, "com.oppo.cdo.card.theme.dto.page.WeatherPageResponseDto", "getVipStatus", 1);
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.PublishProductItemDto", "getIsVipAvailable", 1);
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.ResourceItemDto", "getIsVipAvailable", 1);
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.ResourceItemDto", "getIsVip", 1);
        safeHookReturn(cl, "com.oppo.cdo.card.theme.dto.SplashDto", "getStartTime", 1L);
        safeHookReturn(cl, "com.oppo.cdo.card.theme.dto.SplashDto", "getIsSkip", true);
        safeHookMethod(cl, "com.nearme.themespace.trial.ThemeTrialExpireReceiver", "onReceive", "android.content.Context", "android.content.Intent", blockMethodHook());
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.TrialPopupDto", "getEndTime", Long.MAX_VALUE);
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.TrialPopupDto", "getVipEndTime", Long.MAX_VALUE);
        Double dValueOf = Double.valueOf(0.0d);
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.TrialPopupDto", "getPrice", dValueOf);
        safeHookReturn(cl, "com.oppo.cdo.theme.domain.dto.response.TrialPopupDto", "getVipPrice", dValueOf);
    }

    private final void hookObfuscatedTrialDialogs(XC_LoadPackage.LoadPackageParam lpparam) {
        Throwable th;
        List listEmptyList;
        Object objM3559constructorimpl = null;
        ApplicationInfo applicationInfo = lpparam.appInfo;
        String apkPath = applicationInfo != null ? applicationInfo.sourceDir : null;
        String str = apkPath;
        if (str == null || str.length() == 0) {
            Log.e("ThemeStoreHook", "sourceDir is empty, skip DexKit scan");
            return;
        }
        try {
            System.loadLibrary("dexkit");
            ClassLoader cl = lpparam.classLoader;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                try {
                    DexKitBridge dexKitBridgeCreate = DexKitBridge.Companion.create(apkPath);
                    try {
                        DexKitBridge dexKitBridge = dexKitBridgeCreate;
                        int i = 0;
                        FindMethod findMethod = new FindMethod();
                        MethodMatcher methodMatcher = new MethodMatcher();
                        ClassMatcher classMatcher = new ClassMatcher();
                        classMatcher.usingStrings("ResourceAndTrialExpireDefaultDialog");
                        methodMatcher.declaredClass(classMatcher);
                        methodMatcher.usingStrings("old expire dialog show");
                        methodMatcher.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                        methodMatcher.paramCount(0);
                        findMethod.matcher(methodMatcher);
                        MethodDataList methodDataListFindMethod = dexKitBridge.findMethod(findMethod);
                        try {
                            if (methodDataListFindMethod.isEmpty()) {
                                listEmptyList = CollectionsKt.emptyList();
                            } else {
                                MethodData methodDataFirst = methodDataListFindMethod.first();
                                FindMethod findMethod2 = new FindMethod();
                                MethodMatcher methodMatcher2 = new MethodMatcher();
                                ClassMatcher classMatcher2 = new ClassMatcher();
                                try {
                                    classMatcher2.usingStrings("BaseTrialExpireDialog", "releaseFreeCheckTask true");
                                    methodMatcher2.declaredClass(classMatcher2);
                                    methodMatcher2.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    methodMatcher2.paramTypes("boolean");
                                    MethodsMatcher methodsMatcher = new MethodsMatcher();
                                    MethodMatcher methodMatcher3 = new MethodMatcher();
                                    methodMatcher3.declaredClass(methodDataFirst.getDeclaredClassName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    methodMatcher3.name(methodDataFirst.getName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    methodsMatcher.add(methodMatcher3);
                                    methodMatcher2.invokeMethods(methodsMatcher);
                                    findMethod2.matcher(methodMatcher2);
                                    listEmptyList = dexKitBridge.findMethod(findMethod2);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        throw th;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(dexKitBridgeCreate, th);
                                        throw th3;
                                    }
                                }
                            }
                            FindMethod findMethod3 = new FindMethod();
                            MethodMatcher methodMatcher4 = new MethodMatcher();
                            ClassMatcher classMatcher3 = new ClassMatcher();
                            List list = listEmptyList;
                            classMatcher3.usingStrings("ThemeTrialExpireManager");
                            methodMatcher4.declaredClass(classMatcher3);
                            methodMatcher4.usingStrings("showDialog resType ");
                            methodMatcher4.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                            findMethod3.matcher(methodMatcher4);
                            Iterable iterableFindMethod = dexKitBridge.findMethod(findMethod3);
                            FindMethod findMethod4 = new FindMethod();
                            MethodMatcher methodMatcher5 = new MethodMatcher();
                            ClassMatcher classMatcher4 = new ClassMatcher();
                            classMatcher4.usingStrings("TrialAlarmManager");
                            methodMatcher5.declaredClass(classMatcher4);
                            methodMatcher5.usingStrings("startTrial, localProductInfo = ");
                            methodMatcher5.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                            findMethod4.matcher(methodMatcher5);
                            MethodDataList methodDataListFindMethod2 = dexKitBridge.findMethod(findMethod4);
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            MethodDataList methodDataList = methodDataListFindMethod;
                            int i2 = 0;
                            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(methodDataList, 10));
                            for (MethodData methodData : methodDataList) {
                                arrayList.add(methodData.getDeclaredClassName() + "." + methodData.getName());
                            }
                            MethodDataList methodDataList2 = methodDataListFindMethod2;
                            List arrayList2 = (List) arrayList;
                            List list2 = list;
                            int i3 = 0;
                            Collection arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                            Iterable<MethodData> iterable = list2;
                            for (MethodData methodData2 : iterable) {
                                arrayList3.add(methodData2.getDeclaredClassName() + "." + methodData2.getName());
                            }
                            List arrayList4 = (List) arrayList3;
                            Iterable<MethodData> iterable2 = iterableFindMethod;
                            int i4 = 0;
                            Collection arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                            for (MethodData methodData3 : iterable2) {
                                arrayList5.add(methodData3.getDeclaredClassName() + "." + methodData3.getName());
                            }
                            List arrayList6 = (List) arrayList5;
                            MethodDataList methodDataList3 = methodDataList2;
                            int i5 = 0;
                            Collection arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(methodDataList3, 10));
                            for (MethodData methodData4 : methodDataList3) {
                                arrayList7.add(methodData4.getDeclaredClassName() + "." + methodData4.getName());
                            }
                            Log.i("ThemeStoreHook", "DexKit scan done in " + jCurrentTimeMillis2 + "ms: defaultDialogShow=" + arrayList2 + ", baseDialogShowOld=" + arrayList4 + ", expireManagerShow=" + arrayList6 + ", trialAlarmStart=" + ((List) arrayList7));
                            XC_MethodHook xC_MethodHookBlockMethodHook = blockMethodHook();
                            Set linkedHashSet = new LinkedHashSet();
                            for (Object _md5 : CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) CollectionsKt.plus((Collection) methodDataListFindMethod, (Iterable) list), iterableFindMethod), (Iterable) methodDataList2)) {
                                MethodData methodData5 = (MethodData) _md5;
                                long j = jCurrentTimeMillis2;
                                String str2 = methodData5.getDeclaredClassName() + "#" + methodData5.getName() + com.qq.xposedtest.KtShim.Collections.joinToString$default(methodData5.getParamTypeNames(), ",", "(", ")", 0, null, null, 56, null);
                                if (linkedHashSet.add(str2)) {
                                    try {
                                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                        ThemeStoreHook themeStoreHook = this;
                                        Intrinsics.checkNotNull(cl);
                                        Method methodInstance = methodData5.getMethodInstance(cl);
                                        XposedBridge.hookMethod(methodInstance, xC_MethodHookBlockMethodHook);
                                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(Log.i("ThemeStoreHook", "Hooked obfuscated trial method: " + methodInstance)));
                                    } catch (Throwable th4) {
                                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                                    }
                                    Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                                    if (thM3562exceptionOrNullimpl != null) {
                                        Log.e("ThemeStoreHook", "Failed to hook " + str2, thM3562exceptionOrNullimpl);
                                    }
                                }
                                jCurrentTimeMillis2 = j;
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(dexKitBridgeCreate, null);
                        } catch (Throwable ignored) {}
                    } catch (Throwable ignored) {}
                } catch (Throwable th7) {
                    Throwable t = th7;
                    Log.e("ThemeStoreHook", "DexKit scan failed for com.heytap.themestore", t);
                }
            } catch (Throwable th8) {
                Throwable t = th8;
                Log.e("ThemeStoreHook", "DexKit scan failed for com.heytap.themestore", t);
            }
        } catch (Throwable t) {
            Log.e("ThemeStoreHook", "Failed to load dexkit native lib", t);
        }
    }

    private final void safeHookReturn(ClassLoader cl, String className, String methodName, final Object returnValue) {
        safeHookMethod(cl, className, methodName, new XC_MethodHook() { // from class: com.qq.xposedtest.ThemeStoreHook.safeHookReturn.1
            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                param.setResult(returnValue);
            }
        });
    }

    private final void safeHookMethod(ClassLoader cl, String className, String methodName, Object... parameterTypesAndCallback) {
        try {
            XposedHelpers.findAndHookMethod(className, cl, methodName, Arrays.copyOf(parameterTypesAndCallback, parameterTypesAndCallback.length));
        } catch (Throwable t) {
            Log.w("ThemeStoreHook", "Skip hook " + className + "#" + methodName + ": " + t.getClass().getSimpleName() + ": " + t.getMessage());
        }
    }

    private final XC_MethodHook blockMethodHook() {
        return new XC_MethodHook() { // from class: com.qq.xposedtest.ThemeStoreHook.blockMethodHook.1
            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                param.setResult((Object) null);
            }
        };
    }
}
