package com.qq.xposedtest.wechat;

import android.app.Application;
import android.content.ContentValues;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindClass;
import org.luckypray.dexkit.query.FindMethod;
import org.luckypray.dexkit.query.matchers.ClassMatcher;
import org.luckypray.dexkit.query.matchers.MethodMatcher;
import org.luckypray.dexkit.result.ClassData;
import org.luckypray.dexkit.result.MethodData;

/* JADX INFO: compiled from: WechatHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u001a\u0010\u0019\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001a2\n\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cH\u0002J.\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c2\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0018H\u0002J\u0018\u0010$\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u0018H\u0002J\u001a\u0010&\u001a\u0004\u0018\u00010\r2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\fH\u0002J\u001c\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\u000f2\u0006\u0010*\u001a\u00020\fH\u0002J \u0010+\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u000fH\u0002J \u0010/\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\f2\u0006\u00100\u001a\u00020\u000fH\u0002J\u0010\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u000fH\u0002J\u001c\u00103\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u000f2\n\b\u0002\u00104\u001a\u0004\u0018\u000105H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatHook;", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "<init>", "(Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;)V", "storageInstance", "insertMethodRef", "Ljava/lang/reflect/Method;", "setRevokeContentRef", "snapshotBySvrId", "", "", "Lcom/qq/xposedtest/wechat/MsgSnapshot;", "lastRecvByTalker", "", "install", "", "resolveAppBrandSplashAd", "app", "Landroid/app/Application;", "cl", "Ljava/lang/ClassLoader;", "resolveAllHooks", "Lcom/qq/xposedtest/wechat/ResolvedWechatHooks;", "findSendMsgCtor", "Ljava/lang/reflect/Constructor;", "c", "Ljava/lang/Class;", "buildSenderHooks", "Lcom/qq/xposedtest/wechat/SenderHooks;", "sendCls", "queueCls", "queueGetter", "installAntiRevoke", "hooks", "installAntiMomentsRevoke", "installNoMomentsAd", "findRevokedOriginal", "talker", "xmlSrvMsgId", "queryMsgBySvrId", "svrId", "formatRevokedContent", "type", "", "rawContent", "insertRevokeNotice", "replaceMsg", "logI", "msg", "logE", "t", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatHook {
    private volatile Method insertMethodRef;
    private final Map<String, MsgSnapshot> lastRecvByTalker;
    private final XC_LoadPackage.LoadPackageParam lpparam;
    private volatile Method setRevokeContentRef;
    private final Map<Long, MsgSnapshot> snapshotBySvrId;
    private volatile Object storageInstance;

    public WechatHook(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        this.lpparam = lpparam;
        Map<Long, MsgSnapshot> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<Long, MsgSnapshot>() {
        @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Long, MsgSnapshot> eldest) {
                return size() > 300;
            }
    });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.snapshotBySvrId = mapSynchronizedMap;
        Map<String, MsgSnapshot> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap<String, MsgSnapshot>() {
        @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, MsgSnapshot> eldest) {
                return size() > 100;
            }
    });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(...)");
        this.lastRecvByTalker = mapSynchronizedMap2;
    }

    public final void install() {
        String proc = this.lpparam.processName;
        boolean isMain = Intrinsics.areEqual(proc, "com.tencent.mm");
        final boolean isTools = Intrinsics.areEqual(proc, "com.tencent.mm:tools") || Intrinsics.areEqual(proc, "com.tencent.mm:toolsmp");
        Intrinsics.checkNotNull(proc);
        final boolean isAppBrand = com.qq.xposedtest.KtShim.Strings.startsWith$default(proc, "com.tencent.mm:appbrand", false, 2, (Object) null);
        final boolean isPush = Intrinsics.areEqual(proc, "com.tencent.mm:push");
        final boolean isSandbox = Intrinsics.areEqual(proc, "com.tencent.mm:sandbox");
        if (isMain || isTools || isAppBrand || isPush || isSandbox) {
            logI("install(): 进程=" + proc + " 挂 Application.onCreate，等 tinker 换好 classLoader 再定位 hook");
            XposedHelpers.findAndHookMethod("android.app.Application", this.lpparam.classLoader, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.install.1
                private boolean done = false;

                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object objM3559constructorimpl = null;
                    Object objM3559constructorimpl2 = null;
                    Object objM3559constructorimpl3 = null;
                    Object objM3559constructorimpl4 = null;
                    Object objM3559constructorimpl5 = null;
                    Object objM3559constructorimpl6 = null;
                    Object objM3559constructorimpl7 = null;
                    Object objM3559constructorimpl8 = null;
                    Object objM3559constructorimpl9 = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (this.done) {
                        return;
                    }
                    boolean z = true;
                    this.done = true;
                    boolean z2 = isTools;
                    WechatHook wechatHook = WechatHook.this;
                    boolean z3 = isAppBrand;
                    boolean z4 = isPush;
                    boolean z5 = isSandbox;
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        Object obj = param.thisObject;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.app.Application");
                        Application application = (Application) obj;
                        ClassLoader classLoader = application.getClassLoader();
                        try {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classLoader.loadClass("com.tencent.mm.protocal.protobuf.TimeLineObject").getClassLoader());
                        } catch (Throwable th) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                            objM3559constructorimpl2 = null;
                        }
                        ClassLoader classLoader2 = (ClassLoader) objM3559constructorimpl2;
                        ClassLoader classLoader3 = classLoader2 == null ? classLoader : classLoader2;
                        if (z2) {
                            WechatEnhanceHook wechatEnhanceHook = WechatEnhanceHook.INSTANCE;
                            Intrinsics.checkNotNull(classLoader3);
                            wechatEnhanceHook.installWebViewHooks(classLoader3);
                            WechatPowerSaveHook.INSTANCE.installSensorGuard(application);
                            wechatHook.logI("tools 进程 WebView 与传感器省电安装完成");
                            return;
                        }
                        if (z3) {
                            Intrinsics.checkNotNull(classLoader3);
                            Method methodResolveAppBrandSplashAd = wechatHook.resolveAppBrandSplashAd(application, classLoader3);
                            WechatEnhanceHook.INSTANCE.installAppBrandHooks(methodResolveAppBrandSplashAd);
                            WechatPowerSaveHook.INSTANCE.installAppBrandPowerSave(application, classLoader3);
                            if (methodResolveAppBrandSplashAd == null) {
                                z = false;
                            }
                            wechatHook.logI("appbrand 进程去广告与省电安装完成 (splash=" + z + ")");
                            return;
                        }
                        if (z4) {
                            WechatPowerSaveHook wechatPowerSaveHook = WechatPowerSaveHook.INSTANCE;
                            Intrinsics.checkNotNull(classLoader3);
                            wechatPowerSaveHook.installPushPowerSave(classLoader3);
                            wechatHook.logI("push 进程省电精简安装完成");
                            return;
                        }
                        if (z5) {
                            WechatEnhanceHook wechatEnhanceHook2 = WechatEnhanceHook.INSTANCE;
                            Intrinsics.checkNotNull(classLoader3);
                            wechatEnhanceHook2.installSandboxHooks(classLoader3);
                            wechatHook.logI("sandbox 进程更新拦截安装完成");
                            return;
                        }
                        WechatData.INSTANCE.init(application);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        Intrinsics.checkNotNull(classLoader3);
                        ResolvedWechatHooks resolvedWechatHooksResolveAllHooks = wechatHook.resolveAllHooks(application, classLoader3);
                        wechatHook.logI("hooks 就绪，用时 " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms (runtimeCl==baseCl? " + (classLoader3 == wechatHook.lpparam.classLoader) + ")");
                        wechatHook.installAntiRevoke(classLoader3, resolvedWechatHooksResolveAllHooks);
                        try {
                            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            ImageText.INSTANCE.init(application);
                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                        }
                        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                        if (thM3562exceptionOrNullimpl != null) {
                            wechatHook.logE("看图初始化失败", thM3562exceptionOrNullimpl);
                        }
                        try {
                            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            VoiceText.INSTANCE.init(application, classLoader3);
                            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th3) {
                            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                        }
                        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                        if (thM3562exceptionOrNullimpl2 != null) {
                            wechatHook.logE("语音转文字初始化失败", thM3562exceptionOrNullimpl2);
                        }
                        try {
                            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            ContactIndexServer.INSTANCE.install(application);
                            objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th4) {
                            Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                        }
                        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                        if (thM3562exceptionOrNullimpl3 != null) {
                            wechatHook.logE("好友索引服务注册失败", thM3562exceptionOrNullimpl3);
                        }
                        try {
                            Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            new WechatAutoReply(application, classLoader3, resolvedWechatHooksResolveAllHooks.getInsertMethod(), resolvedWechatHooksResolveAllHooks.getSender()).install();
                            objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion11 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
                        }
                        Throwable thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl6);
                        if (thM3562exceptionOrNullimpl4 != null) {
                            wechatHook.logE("自动回复安装失败", thM3562exceptionOrNullimpl4);
                        }
                        try {
                            Result.Companion companion12 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            new MemoryUpdater(resolvedWechatHooksResolveAllHooks.getInsertMethod()).install();
                            objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th6) {
                            Result.Companion companion13 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th6));
                        }
                        Throwable thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl7);
                        if (thM3562exceptionOrNullimpl5 != null) {
                            wechatHook.logE("记忆更新安装失败", thM3562exceptionOrNullimpl5);
                        }
                        try {
                            Result.Companion companion14 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            new WechatAdvisor(application, classLoader3).install();
                            objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th7) {
                            Result.Companion companion15 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th7));
                        }
                        Throwable thM3562exceptionOrNullimpl6 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl8);
                        if (thM3562exceptionOrNullimpl6 != null) {
                            wechatHook.logE("AI 参谋安装失败", thM3562exceptionOrNullimpl6);
                        }
                        try {
                            Result.Companion companion16 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            try {
                                WechatEnhanceHook.INSTANCE.installMainHooks(application, classLoader3, resolvedWechatHooksResolveAllHooks.getInsertMethod(), resolvedWechatHooksResolveAllHooks.getSendPatMethod(), resolvedWechatHooksResolveAllHooks.getVoiceTransformMethod(), resolvedWechatHooksResolveAllHooks.getVoiceEnterMethod(), resolvedWechatHooksResolveAllHooks.getChatBindMethod(), resolvedWechatHooksResolveAllHooks.getSnsCopyStateMethod(), resolvedWechatHooksResolveAllHooks.getEmojiDecodeMethod(), resolvedWechatHooksResolveAllHooks.getSilkSetSpeedMethod(), resolvedWechatHooksResolveAllHooks.getSilkStartPlayMethod(), resolvedWechatHooksResolveAllHooks.getVoiceForwardPrepMethod(), resolvedWechatHooksResolveAllHooks.getUploadVoiceCls(), resolvedWechatHooksResolveAllHooks.getSendTypingMethod(), resolvedWechatHooksResolveAllHooks.getChatMenuCreateMethod(), resolvedWechatHooksResolveAllHooks.getChatMenuClickMethod(), resolvedWechatHooksResolveAllHooks.getBizAdOpenMethod(), resolvedWechatHooksResolveAllHooks.getBizAdRecOpenMethod(), resolvedWechatHooksResolveAllHooks.getBizAdOftenReadOpenMethod(), resolvedWechatHooksResolveAllHooks.getBizAdNotifyFrameSetMethod(), resolvedWechatHooksResolveAllHooks.getBizAdNotifyServerInfoMethod());
                                WechatEnhanceHook.INSTANCE.installWebViewHooks(classLoader3);
                                WechatEnhanceHook.INSTANCE.installAppBrandHooks(resolvedWechatHooksResolveAllHooks.getAppBrandSplashAdMethod());
                                WechatPowerSaveHook.INSTANCE.installMainPowerSave(application, classLoader3, resolvedWechatHooksResolveAllHooks.getAppBrandTryPreloadMethod(), resolvedWechatHooksResolveAllHooks.getAppBrandPreloadNextMethod(), resolvedWechatHooksResolveAllHooks.getWebViewPreloadMethod(), resolvedWechatHooksResolveAllHooks.getWebViewPreloadEnableMethod(), resolvedWechatHooksResolveAllHooks.getFinderTabPreloadEnableMethod(), resolvedWechatHooksResolveAllHooks.getMatrixTracerStartMethod(), resolvedWechatHooksResolveAllHooks.getMatrixPluginReportMethod(), resolvedWechatHooksResolveAllHooks.getMatrixTrafficStartMethod());
                                objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th8) {
                                Throwable th = th8;
                                Result.Companion companion17 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable ignored) {}
                        Throwable thM3562exceptionOrNullimpl7 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl9);
                        if (thM3562exceptionOrNullimpl7 != null) {
                            wechatHook.logE("体验增强安装失败", thM3562exceptionOrNullimpl7);
                        }
                        wechatHook.installAntiMomentsRevoke(classLoader3, resolvedWechatHooksResolveAllHooks);
                        wechatHook.installNoMomentsAd(resolvedWechatHooksResolveAllHooks);
                        wechatHook.logI("install 完成(runtime loader)");
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th10) {
                        Result.Companion companion18 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th10));
                    }
                    WechatHook wechatHook2 = WechatHook.this;
                    Throwable thM3562exceptionOrNullimpl8 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                    if (thM3562exceptionOrNullimpl8 != null) {
                        wechatHook2.logE("install 失败", thM3562exceptionOrNullimpl8);
                    }
                }
            }});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x009d  */
    public final Method resolveAppBrandSplashAd(Application app, ClassLoader cl) {
        Object obj = null;
        Object objM3559constructorimpl = null;
        Object obj2 = null;
        Throwable th = null;
        Method methodInstance = null;
        Method method = null;
        WechatDexCache cache = new WechatDexCache(app);
        if (cache.isValid() && (method = cache.getMethod("appBrandSplashAdMethod", cl)) != null) {
            return method;
        }
        try {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                WechatHook wechatHook = WechatHook.this;
                System.loadLibrary("dexkit");
                DexKitBridge dexKitBridgeCreate = DexKitBridge.Companion.create(cl, true);
                try {
                    FindMethod findMethod = new FindMethod();
                    MethodMatcher methodMatcher = new MethodMatcher();
                    methodMatcher.usingStrings("showSplashAd, appId:%s, show:%s, errCode:%s");
                    findMethod.matcher(methodMatcher);
                    MethodData methodDataFirstOrNull = dexKitBridgeCreate.findMethod(findMethod).firstOrNull();
                    if (methodDataFirstOrNull != null) {
                        try {
                            methodInstance = methodDataFirstOrNull.getMethodInstance(cl);
                            if (methodInstance != null) {
                                methodInstance.setAccessible(true);
                            } else {
                                methodInstance = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = null;
                            try {
                                throw th;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(dexKitBridgeCreate, th);
                                throw th3;
                            }
                        }
                    } else {
                        methodInstance = null;
                    }
                    obj = null;
                    CloseableKt.closeFinally(dexKitBridgeCreate, null);
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance);
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                        obj2 = obj;
                    } else {
                        obj2 = objM3559constructorimpl;
                    }
                    return (Method) obj2;
                } catch (Throwable th4) {
                    obj = null;
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    obj2 = obj;
                } else {
                    obj2 = objM3559constructorimpl;
                }
                return (Method) obj2;
            }
        } catch (Throwable th6) {
            th = th6;
            obj = null;
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:1001:0x09d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1017:0x0838 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1021:0x0913 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1022:0x09ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1023:0x09b2 A[EDGE_INSN: B:1023:0x09b2->B:254:0x09b2 BREAK  A[LOOP:4: B:240:0x094b->B:252:0x09a9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1024:0x09a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1025:0x0999 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1028:0x1441 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1030:0x14b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1036:0x156c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1037:0x15f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1038:0x15fa A[EDGE_INSN: B:1038:0x15fa->B:634:0x15fa BREAK  A[LOOP:9: B:614:0x1580->B:632:0x15ed], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1039:0x15dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1040:0x15e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1041:0x0b1b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1042:0x0b15 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1043:0x0b09 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1044:0x0b04 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0839 A[Catch: all -> 0x0858, LOOP:2: B:189:0x07e7->B:202:0x0839, LOOP_END, TryCatch #27 {all -> 0x0858, blocks: (B:179:0x07cc, B:182:0x07d4, B:186:0x07de, B:188:0x07e4, B:190:0x07e9, B:192:0x07f9, B:194:0x0809, B:206:0x084c, B:202:0x0839, B:178:0x07c2, B:175:0x07b2), top: B:841:0x07ad, inners: #69 }] */
    /* JADX WARN: Code duplicated, block: B:231:0x0909  */
    /* JADX WARN: Code duplicated, block: B:234:0x090f A[Catch: all -> 0x0916, TRY_LEAVE, TryCatch #103 {all -> 0x0916, blocks: (B:218:0x08cc, B:229:0x0903, B:232:0x090b, B:234:0x090f, B:228:0x08f9, B:242:0x0951, B:244:0x0972), top: B:993:0x08cc }] */
    /* JADX WARN: Code duplicated, block: B:242:0x0951 A[Catch: all -> 0x0916, TRY_ENTER, TryCatch #103 {all -> 0x0916, blocks: (B:218:0x08cc, B:229:0x0903, B:232:0x090b, B:234:0x090f, B:228:0x08f9, B:242:0x0951, B:244:0x0972), top: B:993:0x08cc }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0972 A[Catch: all -> 0x0916, TRY_LEAVE, TryCatch #103 {all -> 0x0916, blocks: (B:218:0x08cc, B:229:0x0903, B:232:0x090b, B:234:0x090f, B:228:0x08f9, B:242:0x0951, B:244:0x0972), top: B:993:0x08cc }] */
    /* JADX WARN: Code duplicated, block: B:247:0x099b A[LOOP:5: B:243:0x0970->B:247:0x099b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:252:0x09a9 A[LOOP:4: B:240:0x094b->B:252:0x09a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:281:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:289:0x0ac1 A[Catch: all -> 0x0b36, TryCatch #8 {all -> 0x0b36, blocks: (B:286:0x0a57, B:287:0x0abb, B:289:0x0ac1, B:291:0x0ad4, B:293:0x0af0, B:306:0x0b1f, B:308:0x0b25, B:296:0x0b06), top: B:803:0x0a57 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0ad4 A[Catch: all -> 0x0b36, TryCatch #8 {all -> 0x0b36, blocks: (B:286:0x0a57, B:287:0x0abb, B:289:0x0ac1, B:291:0x0ad4, B:293:0x0af0, B:306:0x0b1f, B:308:0x0b25, B:296:0x0b06), top: B:803:0x0a57 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x0af0 A[Catch: all -> 0x0b36, TryCatch #8 {all -> 0x0b36, blocks: (B:286:0x0a57, B:287:0x0abb, B:289:0x0ac1, B:291:0x0ad4, B:293:0x0af0, B:306:0x0b1f, B:308:0x0b25, B:296:0x0b06), top: B:803:0x0a57 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x0b06 A[Catch: all -> 0x0b36, LOOP:12: B:292:0x0aee->B:296:0x0b06, LOOP_END, TryCatch #8 {all -> 0x0b36, blocks: (B:286:0x0a57, B:287:0x0abb, B:289:0x0ac1, B:291:0x0ad4, B:293:0x0af0, B:306:0x0b1f, B:308:0x0b25, B:296:0x0b06), top: B:803:0x0a57 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0b0c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:304:0x0b16 A[LOOP:11: B:287:0x0abb->B:304:0x0b16, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x0b25 A[Catch: all -> 0x0b36, TRY_LEAVE, TryCatch #8 {all -> 0x0b36, blocks: (B:286:0x0a57, B:287:0x0abb, B:289:0x0ac1, B:291:0x0ad4, B:293:0x0af0, B:306:0x0b1f, B:308:0x0b25, B:296:0x0b06), top: B:803:0x0a57 }] */
    /* JADX WARN: Code duplicated, block: B:310:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:326:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:338:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:343:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:359:0x0d0e  */
    /* JADX WARN: Code duplicated, block: B:371:0x0d44  */
    /* JADX WARN: Code duplicated, block: B:376:0x0d84  */
    /* JADX WARN: Code duplicated, block: B:382:0x0de1  */
    /* JADX WARN: Code duplicated, block: B:394:0x0e10  */
    /* JADX WARN: Code duplicated, block: B:399:0x0e52  */
    /* JADX WARN: Code duplicated, block: B:405:0x0ea1  */
    /* JADX WARN: Code duplicated, block: B:417:0x0ed0  */
    /* JADX WARN: Code duplicated, block: B:422:0x0f14  */
    /* JADX WARN: Code duplicated, block: B:428:0x0f63  */
    /* JADX WARN: Code duplicated, block: B:440:0x0f92  */
    /* JADX WARN: Code duplicated, block: B:445:0x0fd8  */
    /* JADX WARN: Code duplicated, block: B:451:0x1034  */
    /* JADX WARN: Code duplicated, block: B:463:0x1063  */
    /* JADX WARN: Code duplicated, block: B:468:0x10ab  */
    /* JADX WARN: Code duplicated, block: B:477:0x117d  */
    /* JADX WARN: Code duplicated, block: B:489:0x11ac  */
    /* JADX WARN: Code duplicated, block: B:492:0x11b1  */
    /* JADX WARN: Code duplicated, block: B:496:0x11fb  */
    /* JADX WARN: Code duplicated, block: B:502:0x1254  */
    /* JADX WARN: Code duplicated, block: B:514:0x1283  */
    /* JADX WARN: Code duplicated, block: B:519:0x12cf  */
    /* JADX WARN: Code duplicated, block: B:525:0x1335  */
    /* JADX WARN: Code duplicated, block: B:537:0x1364  */
    /* JADX WARN: Code duplicated, block: B:542:0x13b2  */
    /* JADX WARN: Code duplicated, block: B:562:0x1437  */
    /* JADX WARN: Code duplicated, block: B:565:0x143d A[Catch: all -> 0x1444, TRY_LEAVE, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:573:0x14a4 A[Catch: all -> 0x1444, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:575:0x14b3  */
    /* JADX WARN: Code duplicated, block: B:576:0x14b5  */
    /* JADX WARN: Code duplicated, block: B:583:0x14c3 A[Catch: all -> 0x1444, TRY_ENTER, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:588:0x14d4  */
    /* JADX WARN: Code duplicated, block: B:594:0x1525 A[Catch: all -> 0x1444, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:607:0x1562  */
    /* JADX WARN: Code duplicated, block: B:610:0x1568 A[Catch: all -> 0x1444, TRY_LEAVE, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:616:0x1586 A[Catch: all -> 0x1444, TRY_ENTER, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:618:0x15a7 A[Catch: all -> 0x1444, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:620:0x15bf A[Catch: all -> 0x1444, TRY_LEAVE, TryCatch #11 {all -> 0x1444, blocks: (B:549:0x13fa, B:560:0x1431, B:563:0x1439, B:565:0x143d, B:559:0x1427, B:573:0x14a4, B:583:0x14c3, B:585:0x14c9, B:594:0x1525, B:605:0x155c, B:608:0x1564, B:610:0x1568, B:604:0x1552, B:616:0x1586, B:618:0x15a7, B:620:0x15bf), top: B:809:0x13fa }] */
    /* JADX WARN: Code duplicated, block: B:622:0x15d6  */
    /* JADX WARN: Code duplicated, block: B:623:0x15d8  */
    /* JADX WARN: Code duplicated, block: B:627:0x15df A[LOOP:10: B:617:0x15a5->B:627:0x15df, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:632:0x15ed A[LOOP:9: B:614:0x1580->B:632:0x15ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:637:0x1604 A[Catch: all -> 0x16aa, TRY_LEAVE, TryCatch #60 {all -> 0x16aa, blocks: (B:591:0x14d9, B:592:0x151f, B:613:0x1572, B:614:0x1580, B:635:0x15fc, B:637:0x1604), top: B:907:0x14d9 }] */
    /* JADX WARN: Code duplicated, block: B:641:0x1640 A[Catch: all -> 0x1655, TryCatch #26 {all -> 0x1655, blocks: (B:639:0x162a, B:641:0x1640, B:643:0x1647), top: B:839:0x162a }] */
    /* JADX WARN: Code duplicated, block: B:645:0x1650  */
    /* JADX WARN: Code duplicated, block: B:649:0x16a0  */
    /* JADX WARN: Code duplicated, block: B:652:0x16f5  */
    /* JADX WARN: Code duplicated, block: B:657:0x1808  */
    /* JADX WARN: Code duplicated, block: B:658:0x180d  */
    /* JADX WARN: Code duplicated, block: B:661:0x1812  */
    /* JADX WARN: Code duplicated, block: B:664:0x18ef  */
    /* JADX WARN: Code duplicated, block: B:665:0x18f4  */
    /* JADX WARN: Code duplicated, block: B:667:0x18f7  */
    /* JADX WARN: Code duplicated, block: B:670:0x1905  */
    /* JADX WARN: Code duplicated, block: B:671:0x190c  */
    /* JADX WARN: Code duplicated, block: B:673:0x1910  */
    /* JADX WARN: Code duplicated, block: B:674:0x1913  */
    /* JADX WARN: Code duplicated, block: B:809:0x13fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:847:0x0a4a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:907:0x14d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:917:0x1104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:993:0x08cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final ResolvedWechatHooks resolveAllHooks(Application app, final ClassLoader cl) throws IOException {
        String str = null;
        String str2 = null;
        String str3 = null;
        Throwable th = null;
        Method methodInstance = null;
        String str4 = null;
        Method method = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod2 = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod3 = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod4 = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod5 = null;
        FindMethod findMethod = null;
        MethodMatcher methodMatcher = null;
        Class<?> declaringClass = null;
        Method method2 = null;
        Method method3 = null;
        Method method4 = null;
        Method methodInstance2 = null;
        Method method5 = null;
        Class<?> declaringClass2 = null;
        Method method6 = null;
        Method method7 = null;
        Method method8 = null;
        Method method9 = null;
        Method methodInstance3 = null;
        Method method10 = null;
        Class cls = null;
        Method method11 = null;
        Method method12 = null;
        Iterable<ClassData> iterableFindClass = null;
        Collection arrayList = null;
        int i = 0;
        Iterator it = null;
        Object obj = null;
        Object uploadVoiceCls = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod6 = null;
        Method methodResolveAllHooks$lambda$123$findFirstMethod7 = null;
        Class<?> declaringClass3 = null;
        Constructor<?>[] declaredConstructors = null;
        Constructor<?> constructor = null;
        Class<?>[] parameterTypes = null;
        Class<?> cls2 = null;
        Class<?> cls3 = null;
        Method method13 = null;
        Method method14 = null;
        int i2 = 0;
        Iterator it2 = null;
        Object next = null;
        Method method15 = null;
        Method method16 = null;
        Method method17 = null;
        int i3 = 0;
        Iterator it3 = null;
        int i4 = 0;
        Object[] objArr = null;
        int length = 0;
        int i5 = 0;
        boolean z = false;
        int i6 = 0;
        MethodData methodDataFirstOrNull = null;
        Method method18 = null;
        MethodData methodDataFirstOrNull2 = null;
        Method method19 = null;
        MethodData methodDataFirstOrNull3 = null;
        Method method20 = null;
        MethodData methodDataFirstOrNull4 = null;
        Method method21 = null;
        MethodData methodDataFirstOrNull5 = null;
        Method method22 = null;
        MethodData methodDataFirstOrNull6 = null;
        Method method23 = null;
        MethodData methodDataFirstOrNull7 = null;
        MethodData methodDataFirstOrNull8 = null;
        Method method24 = null;
        Method method25 = null;
        Object objM3559constructorimpl = null;
        MethodData methodDataFirstOrNull9 = null;
        Method method26 = null;
        MethodData methodDataFirstOrNull10 = null;
        Method method27 = null;
        Iterable<ClassData> iterableFindClass2 = null;
        Collection arrayList2 = null;
        Iterator it4 = null;
        Object next2 = null;
        Class cls4 = null;
        Class superclass = null;
        Class cls5 = null;
        Class cls6 = null;
        Iterable<ClassData> iterableFindClass3 = null;
        Collection arrayList3 = null;
        Iterable iterable = null;
        int i7 = 0;
        Iterator it5 = null;
        Object next3 = null;
        Class<?> cls7 = null;
        Method method28 = null;
        Method methodInstance4 = null;
        MethodData methodDataFirstOrNull11 = null;
        Iterable iterable2 = null;
        int i8 = 0;
        Object[] objArr2 = null;
        int length2 = 0;
        int i9 = 0;
        Iterator it6 = null;
        boolean z2 = false;
        Method method29 = null;
        int i10 = 0;
        int i11 = 0;
        boolean z3 = false;
        Iterable iterable3 = null;
        Object objM3559constructorimpl2 = null;
        Class cls8 = null;
        Class cls9 = null;
        String name = null;
        Class cls10 = null;
        String name2 = null;
        Class cls11 = null;
        String name3 = null;
        String str5 = null;
        boolean z4 = false;
        Iterable iterable4 = null;
        Object objM3559constructorimpl3 = null;
        Class cls12 = null;
        Object objM3559constructorimpl4 = null;
        Object objM3559constructorimpl5 = null;
        Object objM3559constructorimpl6 = null;
        Object objM3559constructorimpl7 = null;
        Object objM3559constructorimpl8 = null;
        Object objM3559constructorimpl9 = null;
        Object objM3559constructorimpl10 = null;
        Object objM3559constructorimpl11 = null;
        Object next4 = null;
        int i12 = 0;
        Iterator it7 = null;
        Object[] objArr3 = null;
        int length3 = 0;
        int i13 = 0;
        boolean z5 = false;
        int i14 = 0;
        int i15 = 0;
        Iterable iterable5 = null;
        Object objM3559constructorimpl12 = null;
        Class cls13 = null;
        Method[] declaredMethods = null;
        Method method30 = null;
        Class cls14 = null;
        int i16 = 0;
        int i17 = 0;
        boolean z6 = false;
        Object objM3559constructorimpl13 = null;
        Iterable iterable6 = null;
        MethodData methodData = null;
        Object objM3559constructorimpl14 = null;
        int i18 = 0;
        ArrayList adQueryMethods = null;
        WechatDexCache cache = new WechatDexCache(app);
        String str6 = "snsDelete";
        if (cache.isValid()) {
            Method insertM = cache.getMethod("insertMethod", cl);
            Method revokeM = cache.getMethod("revokeHandler", cl);
            Class<?> cls15 = cache.getClass("sendMsgCls", cl);
            if (insertM != null && revokeM != null) {
                SenderHooks sender = buildSenderHooks(cls15, cache.getClass("queueCls", cl), cache.getMethod("queueGetter", cl));
                logI("DexKit 缓存命中 [" + cache.getFingerprint() + "]");
                return new ResolvedWechatHooks(insertM, revokeM, cache.getMethod("setRevokeContent", cl), cache.getMethod("snsFilterMethod", cl), cache.getMethod("snsExec", cl), cache.getMethod("snsDelete", cl), cache.getMethod("snsUpdate", cl), cache.getMethod("snsRawQuery", cl), cache.getMethod("insertAd", cl), cache.getMethods("adQueryMethods", cl), cache.getMethod("feedPageList", cl), cache.getMethod("sendPatMethod", cl), cache.getMethod("voiceTransformMethod", cl), cache.getMethod("voiceEnterMethod", cl), cache.getMethod("chatBindMethod", cl), cache.getMethod("snsCopyStateMethod", cl), cache.getMethod("emojiDecodeMethod", cl), cache.getMethod("silkSetSpeedMethod", cl), cache.getMethod("silkStartPlayMethod", cl), cache.getMethod("voiceForwardPrepMethod", cl), cache.getClass("uploadVoiceCls", cl), cache.getMethod("sendTypingMethod", cl), cache.getMethod("chatMenuCreateMethod", cl), cache.getMethod("chatMenuClickMethod", cl), cache.getMethod("appBrandSplashAdMethod", cl), cache.getMethod("bizAdOpenMethod", cl), cache.getMethod("bizAdRecOpenMethod", cl), cache.getMethod("bizAdOftenReadOpenMethod", cl), cache.getMethod("bizAdNotifyFrameSetMethod", cl), cache.getMethod("bizAdNotifyServerInfoMethod", cl), cache.getMethod("appBrandTryPreloadMethod", cl), cache.getMethod("appBrandPreloadNextMethod", cl), cache.getMethod("webViewPreloadMethod", cl), cache.getMethod("webViewPreloadEnableMethod", cl), cache.getMethod("finderTabPreloadEnableMethod", cl), cache.getMethod("matrixTracerStartMethod", cl), cache.getMethod("matrixPluginReportMethod", cl), cache.getMethod("matrixTrafficStartMethod", cl), sender);
            }
            str = "adQueryMethods";
            str2 = "insertAd";
            str3 = "feedPageList";
        } else {
            str = "adQueryMethods";
            str2 = "insertAd";
            str3 = "feedPageList";
        }
        String str7 = str3;
        String str8 = str;
        logI("DexKit 缓存未命中，开始单次全量扫描 [" + cache.getFingerprint() + "]");
        ArrayList adQueryMethods2 = new ArrayList();
        Object queueCls = null;
        System.loadLibrary("dexkit");
        DexKitBridge dexKitBridgeCreate = DexKitBridge.Companion.create(cl, true);
        try {
            DexKitBridge dexKitBridge = dexKitBridgeCreate;
            FindMethod findMethod2 = new FindMethod();
            try {
                findMethod2.searchPackages("com.tencent.mm.storage");
                MethodMatcher methodMatcher2 = new MethodMatcher();
                String str9 = str2;
                methodMatcher2.returnType(Long.TYPE);
                methodMatcher2.usingStrings("check table name from id:%d table:%s getTableNameByLocalId:%s");
                findMethod2.matcher(methodMatcher2);
                Unit unit = Unit.INSTANCE;
                MethodData methodDataFirstOrNull12 = dexKitBridge.findMethod(findMethod2).firstOrNull();
                if (methodDataFirstOrNull12 == null || (methodInstance = methodDataFirstOrNull12.getMethodInstance(cl)) == null) {
                    methodInstance = null;
                } else {
                    methodInstance.setAccessible(true);
                    Unit unit2 = Unit.INSTANCE;
                }
                Method method31 = methodInstance;
                try {
                    Method methodResolveAllHooks$lambda$123$findFirstMethod8 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "doRevokeMsg xmlSrvMsgId=%d talker=%s isGet=%s");
                    try {
                        Method methodResolveAllHooks$lambda$123$findFirstMethod9 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "[setRevokeContent] msgId=%d, revokeContent=%s");
                        try {
                            Iterator it8 = CollectionsKt.listOf(new String[]{"UPDATE SnsInfo SET sourceType = sourceType & -3", "updateFilterTimeLine", "sourceType = sourceType & -3", "SnsInfo SET sourceType"}).iterator();
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            while (true) {
                                                                if (!it8.hasNext()) {
                                                                    str4 = str6;
                                                                    method = null;
                                                                    break;
                                                                }
                                                                try {
                                                                    String str10 = (String) it8.next();
                                                                    str4 = str6;
                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod10 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, str10);
                                                                    if (methodResolveAllHooks$lambda$123$findFirstMethod10 != null) {
                                                                        logI("朋友圈: 命中锚点[" + str10 + "] → " + methodResolveAllHooks$lambda$123$findFirstMethod10.getDeclaringClass().getName() + "." + methodResolveAllHooks$lambda$123$findFirstMethod10.getName());
                                                                        method = methodResolveAllHooks$lambda$123$findFirstMethod10;
                                                                        break;
                                                                    }
                                                                    str6 = str4;
                                                                } catch (Throwable ignored) {}
                                                                throw th;
                                                            }
                                                            try {
                                                                methodMatcher.usingStrings("select *,rowid from AdSnsInfo  where createTime > ");
                                                                findMethod.matcher(methodMatcher);
                                                                Unit unit3 = Unit.INSTANCE;
                                                                Iterable<MethodData> iterableFindMethod = dexKitBridge.findMethod(findMethod);
                                                                int i19 = 0;
                                                                for (MethodData methodData2 : iterableFindMethod) {
                                                                    try {
                                                                        try {
                                                                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                            WechatHook wechatHook = WechatHook.this;
                                                                            iterable6 = iterableFindMethod;
                                                                            methodData = methodData2;
                                                                            try {
                                                                                objM3559constructorimpl14 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodData.getMethodInstance(cl));
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                objM3559constructorimpl14 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                            }
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            iterable6 = iterableFindMethod;
                                                                            methodData = methodData2;
                                                                        }
                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl14)) {
                                                                            objM3559constructorimpl14 = null;
                                                                        }
                                                                        Method method32 = (Method) objM3559constructorimpl14;
                                                                        if (method32 != null) {
                                                                            i18 = i19;
                                                                            if (!Cursor.class.isAssignableFrom(method32.getReturnType())) {
                                                                                method32 = null;
                                                                            }
                                                                            if (method32 != null) {
                                                                                method32.setAccessible(true);
                                                                                adQueryMethods = adQueryMethods2;
                                                                                try {
                                                                                    adQueryMethods.add(method32);
                                                                                    Unit unit4 = Unit.INSTANCE;
                                                                                    Unit unit5 = Unit.INSTANCE;
                                                                                } catch (Throwable ignored) {}
                                                                            } else {
                                                                                adQueryMethods = adQueryMethods2;
                                                                            }
                                                                        } else {
                                                                            i18 = i19;
                                                                            adQueryMethods = adQueryMethods2;
                                                                        }
                                                                        adQueryMethods2 = adQueryMethods;
                                                                        iterableFindMethod = iterable6;
                                                                        i19 = i18;
                                                                    } catch (Throwable ignored) {}
                                                                }
                                                                ArrayList adQueryMethods3 = adQueryMethods2;
                                                                try {
                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod11 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "getPageList", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
                                                                    try {
                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod12 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "scene %d, sendPatMsg to %s, pattedUser %s");
                                                                        try {
                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod13 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "go VoiceTransTextAct  msg is revoke");
                                                                            if (methodResolveAllHooks$lambda$123$findFirstMethod13 != null) {
                                                                                try {
                                                                                    declaringClass = methodResolveAllHooks$lambda$123$findFirstMethod13.getDeclaringClass();
                                                                                } catch (Throwable ignored) {}
                                                                            } else {
                                                                                declaringClass = null;
                                                                            }
                                                                            Class<?> cls16 = declaringClass;
                                                                            if (cls16 != null) {
                                                                                try {
                                                                                    FindMethod findMethod3 = new FindMethod();
                                                                                    method2 = methodResolveAllHooks$lambda$123$findFirstMethod13;
                                                                                    try {
                                                                                        MethodMatcher methodMatcher3 = new MethodMatcher();
                                                                                        method3 = methodResolveAllHooks$lambda$123$findFirstMethod12;
                                                                                        try {
                                                                                            String name4 = cls16.getName();
                                                                                            method4 = methodResolveAllHooks$lambda$123$findFirstMethod11;
                                                                                            try {
                                                                                                Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                                                                                com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher3, name4, null, false, 6, null);
                                                                                                methodMatcher3.paramCount(0);
                                                                                                com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher3, "void", null, false, 6, null);
                                                                                                MethodMatcher methodMatcher4 = new MethodMatcher();
                                                                                                com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher4, "com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceSessionAutoTrans", null, false, 6, null);
                                                                                                methodMatcher3.addInvoke(methodMatcher4);
                                                                                                findMethod3.matcher(methodMatcher3);
                                                                                                Unit unit6 = Unit.INSTANCE;
                                                                                                MethodData methodDataFirstOrNull13 = dexKitBridge.findMethod(findMethod3).firstOrNull();
                                                                                                if (methodDataFirstOrNull13 == null || (methodInstance2 = methodDataFirstOrNull13.getMethodInstance(cl)) == null) {
                                                                                                    methodInstance2 = null;
                                                                                                } else {
                                                                                                    methodInstance2.setAccessible(true);
                                                                                                    Unit unit7 = Unit.INSTANCE;
                                                                                                }
                                                                                                method5 = methodInstance2;
                                                                                            } catch (Throwable ignored) {}
                                                                                        } catch (Throwable ignored) {}
                                                                                    } catch (Throwable ignored) {}
                                                                                } catch (Throwable ignored) {}
                                                                            } else {
                                                                                method4 = methodResolveAllHooks$lambda$123$findFirstMethod11;
                                                                                method2 = methodResolveAllHooks$lambda$123$findFirstMethod13;
                                                                                method3 = methodResolveAllHooks$lambda$123$findFirstMethod12;
                                                                                method5 = null;
                                                                            }
                                                                            try {
                                                                                Method methodResolveAllHooks$lambda$123$findFirstMethod14 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.ChattingDataAdapterV3", "_onBindViewHolder[");
                                                                                try {
                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod15 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
                                                                                    try {
                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod16 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "decode emoji file failed. path is no exist :%s ");
                                                                                        try {
                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod17 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "setPlaySpeed() called with: speed = [");
                                                                                            if (methodResolveAllHooks$lambda$123$findFirstMethod17 != null) {
                                                                                                try {
                                                                                                    declaringClass2 = methodResolveAllHooks$lambda$123$findFirstMethod17.getDeclaringClass();
                                                                                                } catch (Throwable ignored) {}
                                                                                            } else {
                                                                                                declaringClass2 = null;
                                                                                            }
                                                                                            Class<?> cls17 = declaringClass2;
                                                                                            if (cls17 != null) {
                                                                                                try {
                                                                                                    FindMethod findMethod4 = new FindMethod();
                                                                                                    method6 = methodResolveAllHooks$lambda$123$findFirstMethod17;
                                                                                                    try {
                                                                                                        MethodMatcher methodMatcher5 = new MethodMatcher();
                                                                                                        method7 = methodResolveAllHooks$lambda$123$findFirstMethod14;
                                                                                                        try {
                                                                                                            String name5 = cls17.getName();
                                                                                                            method8 = method5;
                                                                                                            try {
                                                                                                                Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                                                                                                                com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher5, name5, null, false, 6, null);
                                                                                                                methodMatcher5.paramCount(4);
                                                                                                                com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher5, "boolean", null, false, 6, null);
                                                                                                                method9 = method;
                                                                                                                try {
                                                                                                                    methodMatcher5.usingStrings("startPlay error status:");
                                                                                                                    findMethod4.matcher(methodMatcher5);
                                                                                                                    Unit unit8 = Unit.INSTANCE;
                                                                                                                    MethodData methodDataFirstOrNull14 = dexKitBridge.findMethod(findMethod4).firstOrNull();
                                                                                                                    if (methodDataFirstOrNull14 == null || (methodInstance3 = methodDataFirstOrNull14.getMethodInstance(cl)) == null) {
                                                                                                                        methodInstance3 = null;
                                                                                                                    } else {
                                                                                                                        methodInstance3.setAccessible(true);
                                                                                                                        Unit unit9 = Unit.INSTANCE;
                                                                                                                    }
                                                                                                                    method10 = methodInstance3;
                                                                                                                } catch (Throwable ignored) {}
                                                                                                            } catch (Throwable ignored) {}
                                                                                                        } catch (Throwable ignored) {}
                                                                                                    } catch (Throwable ignored) {}
                                                                                                } catch (Throwable ignored) {}
                                                                                            } else {
                                                                                                method9 = method;
                                                                                                method8 = method5;
                                                                                                method7 = methodResolveAllHooks$lambda$123$findFirstMethod14;
                                                                                                method6 = methodResolveAllHooks$lambda$123$findFirstMethod17;
                                                                                                method10 = null;
                                                                                            }
                                                                                            try {
                                                                                                FindClass findClass = new FindClass();
                                                                                                ClassMatcher classMatcher = new ClassMatcher();
                                                                                                Method method33 = method10;
                                                                                                try {
                                                                                                    classMatcher.usingStrings("startRecord insert voicestg success");
                                                                                                    findClass.matcher(classMatcher);
                                                                                                    Unit unit10 = Unit.INSTANCE;
                                                                                                    ClassData classDataFirstOrNull = dexKitBridge.findClass(findClass).firstOrNull();
                                                                                                    try {
                                                                                                        if (classDataFirstOrNull != null) {
                                                                                                            try {
                                                                                                                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                WechatHook wechatHook2 = WechatHook.this;
                                                                                                                objM3559constructorimpl13 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classDataFirstOrNull.getInstance(cl));
                                                                                                            } catch (Throwable th18) {
                                                                                                                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                objM3559constructorimpl13 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th18));
                                                                                                            }
                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl13)) {
                                                                                                                objM3559constructorimpl13 = null;
                                                                                                            }
                                                                                                            cls = (Class) objM3559constructorimpl13;
                                                                                                        } else {
                                                                                                            cls = null;
                                                                                                        }
                                                                                                        Class cls18 = cls;
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (cls18 != null && (declaredMethods = cls18.getDeclaredMethods()) != null) {
                                                                                                                        int i20 = 0;
                                                                                                                        int length4 = declaredMethods.length;
                                                                                                                        int i21 = 0;
                                                                                                                        while (true) {
                                                                                                                            if (i21 >= length4) {
                                                                                                                                method30 = null;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            method30 = declaredMethods[i21];
                                                                                                                            if (Modifier.isStatic(method30.getModifiers())) {
                                                                                                                                cls14 = cls18;
                                                                                                                                i16 = i20;
                                                                                                                                if (Intrinsics.areEqual(method30.getReturnType(), String.class)) {
                                                                                                                                    i17 = length4;
                                                                                                                                    z6 = Arrays.equals(method30.getParameterTypes(), new Class[]{String.class, String.class, Integer.TYPE});
                                                                                                                                    if (z6) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    i21++;
                                                                                                                                    cls18 = cls14;
                                                                                                                                    i20 = i16;
                                                                                                                                    length4 = i17;
                                                                                                                                } else {
                                                                                                                                    i17 = length4;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                cls14 = cls18;
                                                                                                                                i16 = i20;
                                                                                                                                i17 = length4;
                                                                                                                            }
                                                                                                                            if (z6) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            i21++;
                                                                                                                            cls18 = cls14;
                                                                                                                            i20 = i16;
                                                                                                                            length4 = i17;
                                                                                                                        }
                                                                                                                        if (method30 != null) {
                                                                                                                            method30.setAccessible(true);
                                                                                                                            Unit unit11 = Unit.INSTANCE;
                                                                                                                            method11 = method30;
                                                                                                                        }
                                                                                                                        method12 = method11;
                                                                                                                        FindClass findClass2 = new FindClass();
                                                                                                                        ClassMatcher classMatcher2 = new ClassMatcher();
                                                                                                                        classMatcher2.usingEqStrings("MicroMsg.NetSceneUploadVoice");
                                                                                                                        findClass2.matcher(classMatcher2);
                                                                                                                        Unit unit12 = Unit.INSTANCE;
                                                                                                                        iterableFindClass = dexKitBridge.findClass(findClass2);
                                                                                                                        arrayList = new ArrayList();
                                                                                                                        for (ClassData classData : iterableFindClass) {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                    WechatHook wechatHook3 = WechatHook.this;
                                                                                                                                    iterable5 = iterableFindClass;
                                                                                                                                    try {
                                                                                                                                        objM3559constructorimpl12 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData.getInstance(cl));
                                                                                                                                    } catch (Throwable th19) {
                                                                                                                                        th = th19;
                                                                                                                                        Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                        objM3559constructorimpl12 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                    }
                                                                                                                                } catch (Throwable th20) {
                                                                                                                                    th = th20;
                                                                                                                                    iterable5 = iterableFindClass;
                                                                                                                                }
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl12)) {
                                                                                                                                    objM3559constructorimpl12 = null;
                                                                                                                                }
                                                                                                                                cls13 = (Class) objM3559constructorimpl12;
                                                                                                                                if (cls13 != null) {
                                                                                                                                    arrayList.add(cls13);
                                                                                                                                }
                                                                                                                                iterableFindClass = iterable5;
                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                        }
                                                                                                                        i = 0;
                                                                                                                        it = ((List) arrayList).iterator();
                                                                                                                        while (true) {
                                                                                                                            if (it.hasNext()) {
                                                                                                                                obj = null;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            next4 = it.next();
                                                                                                                            i12 = i;
                                                                                                                            Object[] declaredConstructors2 = ((Class) next4).getDeclaredConstructors();
                                                                                                                            it7 = it;
                                                                                                                            Intrinsics.checkNotNullExpressionValue(declaredConstructors2, "getDeclaredConstructors(...)");
                                                                                                                            objArr3 = declaredConstructors2;
                                                                                                                            length3 = objArr3.length;
                                                                                                                            i13 = 0;
                                                                                                                            while (true) {
                                                                                                                                if (i13 < length3) {
                                                                                                                                    obj = next4;
                                                                                                                                    z5 = false;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i14 = i13;
                                                                                                                                i15 = length3;
                                                                                                                                obj = next4;
                                                                                                                                if (Arrays.equals(((Constructor) objArr3[i13]).getParameterTypes(), new Class[]{String.class, Integer.TYPE})) {
                                                                                                                                    z5 = true;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i13 = i14 + 1;
                                                                                                                                length3 = i15;
                                                                                                                                next4 = obj;
                                                                                                                            }
                                                                                                                            if (z5) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            i = i12;
                                                                                                                            it = it7;
                                                                                                                        }
                                                                                                                        uploadVoiceCls = obj;
                                                                                                                        methodResolveAllHooks$lambda$123$findFirstMethod6 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "sendTyping lastChatStatus:%s , chatStatus:%s");
                                                                                                                        methodResolveAllHooks$lambda$123$findFirstMethod7 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "context item select failed, null dataTag");
                                                                                                                        if (methodResolveAllHooks$lambda$123$findFirstMethod7 != null) {
                                                                                                                            cls2 = null;
                                                                                                                            cls3 = cls2;
                                                                                                                            if (cls3 != null) {
                                                                                                                                FindMethod findMethod5 = new FindMethod();
                                                                                                                                method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                                method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                                findMethod5.searchPackages("com.tencent.mm.ui.chatting.viewitems");
                                                                                                                                MethodMatcher methodMatcher6 = new MethodMatcher();
                                                                                                                                com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher6, "void", null, false, 6, null);
                                                                                                                                methodMatcher6.paramTypes(null, "android.view.View", "android.view.ContextMenu$ContextMenuInfo");
                                                                                                                                findMethod5.matcher(methodMatcher6);
                                                                                                                                Unit unit13 = Unit.INSTANCE;
                                                                                                                                i2 = 0;
                                                                                                                                it2 = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(dexKitBridge.findMethod(findMethod5)), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda4
                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                        return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$44((MethodData) obj2));
                                                                                                                                    }
                                                                                                                                }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda7
                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                        return WechatHook.resolveAllHooks$lambda$123$lambda$46(WechatHook.this, cl, (MethodData) obj2);
                                                                                                                                    }
                                                                                                                                }).iterator();
                                                                                                                                while (true) {
                                                                                                                                    if (it2.hasNext()) {
                                                                                                                                        next = null;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    next = it2.next();
                                                                                                                                    method17 = (Method) next;
                                                                                                                                    if (Modifier.isAbstract(method17.getModifiers())) {
                                                                                                                                        i3 = i2;
                                                                                                                                        it3 = it2;
                                                                                                                                    } else {
                                                                                                                                        i3 = i2;
                                                                                                                                        Object[] declaredFields = method17.getDeclaringClass().getDeclaredFields();
                                                                                                                                        it3 = it2;
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                                                                                                                                        objArr = declaredFields;
                                                                                                                                        length = objArr.length;
                                                                                                                                        i5 = 0;
                                                                                                                                        while (true) {
                                                                                                                                            if (i5 < length) {
                                                                                                                                                z = false;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i6 = i5;
                                                                                                                                            if (Intrinsics.areEqual(((Field) objArr[i5]).getType(), cls3)) {
                                                                                                                                                z = true;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i5 = i6 + 1;
                                                                                                                                        }
                                                                                                                                        if (z) {
                                                                                                                                        }
                                                                                                                                        if (i4 != 0) {
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        it2 = it3;
                                                                                                                                        i2 = i3;
                                                                                                                                    }
                                                                                                                                    if (i4 != 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    it2 = it3;
                                                                                                                                    i2 = i3;
                                                                                                                                }
                                                                                                                                method15 = (Method) next;
                                                                                                                                if (method15 != null) {
                                                                                                                                    method15.setAccessible(true);
                                                                                                                                    Unit unit14 = Unit.INSTANCE;
                                                                                                                                } else {
                                                                                                                                    method15 = null;
                                                                                                                                }
                                                                                                                                method16 = method15;
                                                                                                                            } else {
                                                                                                                                method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                                method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                                method16 = null;
                                                                                                                            }
                                                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod18 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "showSplashAd, appId:%s, show:%s, errCode:%s");
                                                                                                                            FindMethod findMethod6 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher7 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher7, "boolean", null, false, 6, null);
                                                                                                                            methodMatcher7.paramCount(0);
                                                                                                                            Method method34 = method16;
                                                                                                                            methodMatcher7.usingStrings("MagicAdBrandServiceFeatureService", "openAdBrandServiceCard ");
                                                                                                                            findMethod6.matcher(methodMatcher7);
                                                                                                                            Unit unit15 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull = dexKitBridge.findMethod(findMethod6).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda8
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$52((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull != null) {
                                                                                                                                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook4 = WechatHook.this;
                                                                                                                                Method methodInstance5 = methodDataFirstOrNull.getMethodInstance(cl);
                                                                                                                                methodInstance5.setAccessible(true);
                                                                                                                                objM3559constructorimpl11 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance5);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl11)) {
                                                                                                                                    objM3559constructorimpl11 = null;
                                                                                                                                }
                                                                                                                                method18 = (Method) objM3559constructorimpl11;
                                                                                                                            } else {
                                                                                                                                method18 = null;
                                                                                                                            }
                                                                                                                            Method method35 = method18;
                                                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod19 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdRecBrandServiceCard,");
                                                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod20 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdBrandServiceOftenReadCard,");
                                                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod21 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:");
                                                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod22 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent feedsType:");
                                                                                                                            FindMethod findMethod7 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher8 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher8, "void", null, false, 6, null);
                                                                                                                            methodMatcher8.usingStrings("MicroMsg.AppBrandProcessesManager", "tryPreloadNextTaskProcess serviceType[%s] scene[%s] hit interval limit");
                                                                                                                            findMethod7.matcher(methodMatcher8);
                                                                                                                            Unit unit16 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull2 = dexKitBridge.findMethod(findMethod7).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda9
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$58((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull2 != null) {
                                                                                                                                Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook5 = this;
                                                                                                                                Method methodInstance6 = methodDataFirstOrNull2.getMethodInstance(cl);
                                                                                                                                methodInstance6.setAccessible(true);
                                                                                                                                objM3559constructorimpl10 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance6);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl10)) {
                                                                                                                                    objM3559constructorimpl10 = null;
                                                                                                                                }
                                                                                                                                method19 = (Method) objM3559constructorimpl10;
                                                                                                                            } else {
                                                                                                                                method19 = null;
                                                                                                                            }
                                                                                                                            Method method36 = method19;
                                                                                                                            FindMethod findMethod8 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher9 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher9, "com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimePreloadNextInvoke", null, false, 6, null);
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher9, "void", null, false, 6, null);
                                                                                                                            methodMatcher9.usingStrings("MicroMsg.AppBrandRuntimePreloadNextInvoke");
                                                                                                                            findMethod8.matcher(methodMatcher9);
                                                                                                                            Unit unit17 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull3 = dexKitBridge.findMethod(findMethod8).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda10
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$64((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull3 != null) {
                                                                                                                                Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook6 = this;
                                                                                                                                Method methodInstance7 = methodDataFirstOrNull3.getMethodInstance(cl);
                                                                                                                                methodInstance7.setAccessible(true);
                                                                                                                                objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance7);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl9)) {
                                                                                                                                    objM3559constructorimpl9 = null;
                                                                                                                                }
                                                                                                                                method20 = (Method) objM3559constructorimpl9;
                                                                                                                            } else {
                                                                                                                                method20 = null;
                                                                                                                            }
                                                                                                                            Method method37 = method20;
                                                                                                                            FindMethod findMethod9 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher10 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher10, "void", null, false, 6, null);
                                                                                                                            methodMatcher10.usingStrings("try preloadWebView sWebViewInstance");
                                                                                                                            findMethod9.matcher(methodMatcher10);
                                                                                                                            Unit unit18 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull4 = dexKitBridge.findMethod(findMethod9).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda11
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$70((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull4 != null) {
                                                                                                                                Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook7 = this;
                                                                                                                                Method methodInstance8 = methodDataFirstOrNull4.getMethodInstance(cl);
                                                                                                                                methodInstance8.setAccessible(true);
                                                                                                                                objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance8);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl8)) {
                                                                                                                                    objM3559constructorimpl8 = null;
                                                                                                                                }
                                                                                                                                method21 = (Method) objM3559constructorimpl8;
                                                                                                                            } else {
                                                                                                                                method21 = null;
                                                                                                                            }
                                                                                                                            Method method38 = method21;
                                                                                                                            FindMethod findMethod10 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher11 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11, "boolean", null, false, 6, null);
                                                                                                                            methodMatcher11.usingStrings("called preloadWebViewEnable:%s");
                                                                                                                            findMethod10.matcher(methodMatcher11);
                                                                                                                            Unit unit19 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull5 = dexKitBridge.findMethod(findMethod10).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda12
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$76((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull5 != null) {
                                                                                                                                Result.Companion companion11 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook8 = this;
                                                                                                                                Method methodInstance9 = methodDataFirstOrNull5.getMethodInstance(cl);
                                                                                                                                methodInstance9.setAccessible(true);
                                                                                                                                objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance9);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl7)) {
                                                                                                                                    objM3559constructorimpl7 = null;
                                                                                                                                }
                                                                                                                                method22 = (Method) objM3559constructorimpl7;
                                                                                                                            } else {
                                                                                                                                method22 = null;
                                                                                                                            }
                                                                                                                            Method method39 = method22;
                                                                                                                            FindMethod findMethod11 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher12 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher12, "com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore", null, false, 6, null);
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher12, "boolean", null, false, 6, null);
                                                                                                                            methodMatcher12.usingStrings("isEnablePreloadStreamRefresh false then return");
                                                                                                                            findMethod11.matcher(methodMatcher12);
                                                                                                                            Unit unit20 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull6 = dexKitBridge.findMethod(findMethod11).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda1
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$82((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull6 != null) {
                                                                                                                                Result.Companion companion12 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook9 = this;
                                                                                                                                Method methodInstance10 = methodDataFirstOrNull6.getMethodInstance(cl);
                                                                                                                                methodInstance10.setAccessible(true);
                                                                                                                                objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance10);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl6)) {
                                                                                                                                    objM3559constructorimpl6 = null;
                                                                                                                                }
                                                                                                                                method23 = (Method) objM3559constructorimpl6;
                                                                                                                            } else {
                                                                                                                                method23 = null;
                                                                                                                            }
                                                                                                                            Method method40 = method23;
                                                                                                                            FindMethod findMethod12 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher13 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher13, "void", null, false, 6, null);
                                                                                                                            methodMatcher13.paramCount(0);
                                                                                                                            methodMatcher13.usingStrings("Matrix.Tracer", "[onAlive] %s");
                                                                                                                            findMethod12.matcher(methodMatcher13);
                                                                                                                            Unit unit21 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull7 = dexKitBridge.findMethod(findMethod12).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda2
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$88((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull7 != null) {
                                                                                                                                FindMethod findMethod13 = new FindMethod();
                                                                                                                                MethodMatcher methodMatcher14 = new MethodMatcher();
                                                                                                                                com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher14, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                                com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher14, "void", null, false, 6, null);
                                                                                                                                methodMatcher14.paramCount(0);
                                                                                                                                MethodMatcher methodMatcher15 = new MethodMatcher();
                                                                                                                                com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher15, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                                com.qq.xposedtest.KtShim.DexKit.name$default(methodMatcher15, methodDataFirstOrNull7.getName(), null, false, 6, null);
                                                                                                                                methodMatcher14.addInvoke(methodMatcher15);
                                                                                                                                findMethod13.matcher(methodMatcher14);
                                                                                                                                Unit unit22 = Unit.INSTANCE;
                                                                                                                                methodDataFirstOrNull8 = dexKitBridge.findMethod(findMethod13).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda3
                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                        return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$92((MethodData) obj2));
                                                                                                                                    }
                                                                                                                                });
                                                                                                                                if (methodDataFirstOrNull8 != null) {
                                                                                                                                    Result.Companion companion13 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                    WechatHook wechatHook10 = this;
                                                                                                                                    Method methodInstance11 = methodDataFirstOrNull8.getMethodInstance(cl);
                                                                                                                                    methodInstance11.setAccessible(true);
                                                                                                                                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance11);
                                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                                                                                                                                        objM3559constructorimpl = null;
                                                                                                                                    }
                                                                                                                                    method24 = (Method) objM3559constructorimpl;
                                                                                                                                } else {
                                                                                                                                    method24 = null;
                                                                                                                                }
                                                                                                                                method25 = method24;
                                                                                                                            } else {
                                                                                                                                method25 = null;
                                                                                                                            }
                                                                                                                            FindMethod findMethod14 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher16 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher16, "void", null, false, 6, null);
                                                                                                                            methodMatcher16.paramCount(1);
                                                                                                                            Method method41 = method25;
                                                                                                                            methodMatcher16.usingStrings("Matrix.Plugin", "json error");
                                                                                                                            findMethod14.matcher(methodMatcher16);
                                                                                                                            Unit unit23 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull9 = dexKitBridge.findMethod(findMethod14).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda5
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$98((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull9 != null) {
                                                                                                                                Result.Companion companion14 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook11 = this;
                                                                                                                                Method methodInstance12 = methodDataFirstOrNull9.getMethodInstance(cl);
                                                                                                                                methodInstance12.setAccessible(true);
                                                                                                                                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance12);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl5)) {
                                                                                                                                    objM3559constructorimpl5 = null;
                                                                                                                                }
                                                                                                                                method26 = (Method) objM3559constructorimpl5;
                                                                                                                            } else {
                                                                                                                                method26 = null;
                                                                                                                            }
                                                                                                                            Method method42 = method26;
                                                                                                                            FindMethod findMethod15 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher17 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher17, "com.tencent.matrix.traffic.TrafficPlugin", null, false, 6, null);
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher17, "void", null, false, 6, null);
                                                                                                                            methodMatcher17.paramCount(0);
                                                                                                                            methodMatcher17.usingStrings("TrafficPlugin", "start");
                                                                                                                            findMethod15.matcher(methodMatcher17);
                                                                                                                            Unit unit24 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull10 = dexKitBridge.findMethod(findMethod15).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda6
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$104((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull10 != null) {
                                                                                                                                Result.Companion companion15 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook12 = this;
                                                                                                                                Method methodInstance13 = methodDataFirstOrNull10.getMethodInstance(cl);
                                                                                                                                methodInstance13.setAccessible(true);
                                                                                                                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance13);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
                                                                                                                                    objM3559constructorimpl4 = null;
                                                                                                                                }
                                                                                                                                method27 = (Method) objM3559constructorimpl4;
                                                                                                                            } else {
                                                                                                                                method27 = null;
                                                                                                                            }
                                                                                                                            Method method43 = method27;
                                                                                                                            FindClass findClass3 = new FindClass();
                                                                                                                            ClassMatcher classMatcher3 = new ClassMatcher();
                                                                                                                            classMatcher3.usingEqStrings("MicroMsg.NetSceneSendMsg");
                                                                                                                            findClass3.matcher(classMatcher3);
                                                                                                                            Unit unit25 = Unit.INSTANCE;
                                                                                                                            iterableFindClass2 = dexKitBridge.findClass(findClass3);
                                                                                                                            arrayList2 = new ArrayList();
                                                                                                                            for (ClassData classData2 : iterableFindClass2) {
                                                                                                                                Result.Companion companion16 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook13 = this;
                                                                                                                                iterable4 = iterableFindClass2;
                                                                                                                                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData2.getInstance(cl));
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                                                                                                                                    objM3559constructorimpl3 = null;
                                                                                                                                }
                                                                                                                                cls12 = (Class) objM3559constructorimpl3;
                                                                                                                                if (cls12 != null) {
                                                                                                                                    arrayList2.add(cls12);
                                                                                                                                }
                                                                                                                                iterableFindClass2 = iterable4;
                                                                                                                            }
                                                                                                                            it4 = ((List) arrayList2).iterator();
                                                                                                                            do {
                                                                                                                                if (it4.hasNext()) {
                                                                                                                                    next2 = null;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                next2 = it4.next();
                                                                                                                                if (findSendMsgCtor((Class) next2) != null) {
                                                                                                                                    z4 = true;
                                                                                                                                } else {
                                                                                                                                    z4 = false;
                                                                                                                                }
                                                                                                                            } while (!z4);
                                                                                                                            Object sendCls = next2;
                                                                                                                            cls4 = (Class) sendCls;
                                                                                                                            if (cls4 != null) {
                                                                                                                                superclass = null;
                                                                                                                            } else {
                                                                                                                                superclass = null;
                                                                                                                            }
                                                                                                                            cls5 = superclass;
                                                                                                                            if (cls5 != null) {
                                                                                                                                cls6 = Integer.TYPE;
                                                                                                                                FindClass findClass4 = new FindClass();
                                                                                                                                ClassMatcher classMatcher4 = new ClassMatcher();
                                                                                                                                classMatcher4.usingEqStrings("MicroMsg.NetSceneQueue");
                                                                                                                                findClass4.matcher(classMatcher4);
                                                                                                                                Unit unit26 = Unit.INSTANCE;
                                                                                                                                iterableFindClass3 = dexKitBridge.findClass(findClass4);
                                                                                                                                arrayList3 = new ArrayList();
                                                                                                                                for (ClassData classData3 : iterableFindClass3) {
                                                                                                                                    Result.Companion companion17 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                    WechatHook wechatHook14 = this;
                                                                                                                                    iterable3 = iterableFindClass3;
                                                                                                                                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData3.getInstance(cl));
                                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                                                                                                                        objM3559constructorimpl2 = null;
                                                                                                                                    }
                                                                                                                                    cls8 = (Class) objM3559constructorimpl2;
                                                                                                                                    if (cls8 != null) {
                                                                                                                                        arrayList3.add(cls8);
                                                                                                                                    }
                                                                                                                                    iterableFindClass3 = iterable3;
                                                                                                                                }
                                                                                                                                iterable = (List) arrayList3;
                                                                                                                                i7 = 0;
                                                                                                                                it5 = iterable.iterator();
                                                                                                                                while (true) {
                                                                                                                                    if (it5.hasNext()) {
                                                                                                                                        next3 = null;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    next3 = it5.next();
                                                                                                                                    iterable2 = iterable;
                                                                                                                                    Object[] declaredMethods2 = ((Class) next3).getDeclaredMethods();
                                                                                                                                    i8 = i7;
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(declaredMethods2, "getDeclaredMethods(...)");
                                                                                                                                    objArr2 = declaredMethods2;
                                                                                                                                    length2 = objArr2.length;
                                                                                                                                    i9 = 0;
                                                                                                                                    while (true) {
                                                                                                                                        if (i9 < length2) {
                                                                                                                                            it6 = it5;
                                                                                                                                            z2 = false;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        method29 = (Method) objArr2[i9];
                                                                                                                                        i10 = i9;
                                                                                                                                        i11 = length2;
                                                                                                                                        if (Intrinsics.areEqual(method29.getReturnType(), Boolean.TYPE)) {
                                                                                                                                            it6 = it5;
                                                                                                                                            if (Arrays.equals(method29.getParameterTypes(), new Class[]{cls5, cls6})) {
                                                                                                                                            }
                                                                                                                                            if (z3) {
                                                                                                                                                z2 = true;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            i9 = i10 + 1;
                                                                                                                                            length2 = i11;
                                                                                                                                            it5 = it6;
                                                                                                                                        } else {
                                                                                                                                            it6 = it5;
                                                                                                                                        }
                                                                                                                                        if (z3) {
                                                                                                                                            z2 = true;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i9 = i10 + 1;
                                                                                                                                        length2 = i11;
                                                                                                                                        it5 = it6;
                                                                                                                                    }
                                                                                                                                    if (z2) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    iterable = iterable2;
                                                                                                                                    i7 = i8;
                                                                                                                                    it5 = it6;
                                                                                                                                }
                                                                                                                                queueCls = next3;
                                                                                                                                cls7 = (Class) queueCls;
                                                                                                                                if (cls7 != null) {
                                                                                                                                    FindMethod findMethod16 = new FindMethod();
                                                                                                                                    MethodMatcher methodMatcher18 = new MethodMatcher();
                                                                                                                                    methodMatcher18.returnType(cls7);
                                                                                                                                    methodMatcher18.paramCount(0);
                                                                                                                                    method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.modifiers$default(methodMatcher18, 8, null, 2, null);
                                                                                                                                    findMethod16.matcher(methodMatcher18);
                                                                                                                                    Unit unit27 = Unit.INSTANCE;
                                                                                                                                    methodDataFirstOrNull11 = dexKitBridge.findMethod(findMethod16).firstOrNull();
                                                                                                                                    if (methodDataFirstOrNull11 != null) {
                                                                                                                                        methodInstance4 = null;
                                                                                                                                    } else {
                                                                                                                                        methodInstance4 = null;
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                    methodInstance4 = null;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                methodInstance4 = null;
                                                                                                                            }
                                                                                                                            Unit unit28 = Unit.INSTANCE;
                                                                                                                            CloseableKt.closeFinally(dexKitBridgeCreate, null);
                                                                                                                            SenderHooks sender2 = buildSenderHooks((Class) sendCls, (Class) queueCls, methodInstance4);
                                                                                                                            Method method44 = method9;
                                                                                                                            Method method45 = method4;
                                                                                                                            Method method46 = method3;
                                                                                                                            SharedPreferences.Editor editorPutString = cache.edit().putString("insertMethod", cache.encodeMethod(method31)).putString("revokeHandler", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod8)).putString("setRevokeContent", cache.encodeMethod(method28)).putString("snsFilterMethod", cache.encodeMethod(method44)).putString("snsExec", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod)).putString(str4, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod2)).putString("snsUpdate", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod3)).putString("snsRawQuery", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod4)).putString(str9, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod5)).putString(str8, cache.encodeMethods(adQueryMethods3)).putString(str7, cache.encodeMethod(method45)).putString("sendPatMethod", cache.encodeMethod(method46)).putString("voiceTransformMethod", cache.encodeMethod(method2)).putString("voiceEnterMethod", cache.encodeMethod(method8)).putString("chatBindMethod", cache.encodeMethod(method7)).putString("snsCopyStateMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod15)).putString("emojiDecodeMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod16)).putString("silkSetSpeedMethod", cache.encodeMethod(method6)).putString("silkStartPlayMethod", cache.encodeMethod(method33)).putString("voiceForwardPrepMethod", cache.encodeMethod(method12));
                                                                                                                            cls9 = (Class) uploadVoiceCls;
                                                                                                                            if (cls9 != null) {
                                                                                                                                name = cls9.getName();
                                                                                                                            } else {
                                                                                                                                name = null;
                                                                                                                            }
                                                                                                                            if (name == null) {
                                                                                                                                name = "";
                                                                                                                            }
                                                                                                                            SharedPreferences.Editor editorPutString2 = editorPutString.putString("uploadVoiceCls", name).putString("sendTypingMethod", cache.encodeMethod(method13)).putString("chatMenuCreateMethod", cache.encodeMethod(method34)).putString("chatMenuClickMethod", cache.encodeMethod(method14)).putString("appBrandSplashAdMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod18)).putString("bizAdOpenMethod", cache.encodeMethod(method35)).putString("bizAdRecOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod19)).putString("bizAdOftenReadOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod20)).putString("bizAdNotifyFrameSetMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod21)).putString("bizAdNotifyServerInfoMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod22)).putString("appBrandTryPreloadMethod", cache.encodeMethod(method36)).putString("appBrandPreloadNextMethod", cache.encodeMethod(method37)).putString("webViewPreloadMethod", cache.encodeMethod(method38)).putString("webViewPreloadEnableMethod", cache.encodeMethod(method39)).putString("finderTabPreloadEnableMethod", cache.encodeMethod(method40)).putString("matrixTracerStartMethod", cache.encodeMethod(method41)).putString("matrixPluginReportMethod", cache.encodeMethod(method42)).putString("matrixTrafficStartMethod", cache.encodeMethod(method43));
                                                                                                                            cls10 = (Class) sendCls;
                                                                                                                            if (cls10 != null) {
                                                                                                                                name2 = cls10.getName();
                                                                                                                            } else {
                                                                                                                                name2 = null;
                                                                                                                            }
                                                                                                                            if (name2 == null) {
                                                                                                                                name2 = "";
                                                                                                                            }
                                                                                                                            SharedPreferences.Editor editorPutString3 = editorPutString2.putString("sendMsgCls", name2);
                                                                                                                            cls11 = (Class) queueCls;
                                                                                                                            if (cls11 != null) {
                                                                                                                                name3 = cls11.getName();
                                                                                                                            } else {
                                                                                                                                name3 = null;
                                                                                                                            }
                                                                                                                            if (name3 == null) {
                                                                                                                                str5 = "";
                                                                                                                            } else {
                                                                                                                                str5 = name3;
                                                                                                                            }
                                                                                                                            editorPutString3.putString("queueCls", str5).putString("queueGetter", cache.encodeMethod(methodInstance4)).apply();
                                                                                                                            return new ResolvedWechatHooks(method31, methodResolveAllHooks$lambda$123$findFirstMethod8, method28, method44, methodResolveAllHooks$lambda$123$findFirstMethod, methodResolveAllHooks$lambda$123$findFirstMethod2, methodResolveAllHooks$lambda$123$findFirstMethod3, methodResolveAllHooks$lambda$123$findFirstMethod4, methodResolveAllHooks$lambda$123$findFirstMethod5, adQueryMethods3, method45, method46, method2, method8, method7, methodResolveAllHooks$lambda$123$findFirstMethod15, methodResolveAllHooks$lambda$123$findFirstMethod16, method6, method33, method12, (Class) uploadVoiceCls, method13, method34, method14, methodResolveAllHooks$lambda$123$findFirstMethod18, method35, methodResolveAllHooks$lambda$123$findFirstMethod19, methodResolveAllHooks$lambda$123$findFirstMethod20, methodResolveAllHooks$lambda$123$findFirstMethod21, methodResolveAllHooks$lambda$123$findFirstMethod22, method36, method37, method38, method39, method40, method41, method42, method43, sender2);
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            declaringClass3 = methodResolveAllHooks$lambda$123$findFirstMethod7.getDeclaringClass();
                                                                                                                            if (declaringClass3 != null || (declaredConstructors = declaringClass3.getDeclaredConstructors()) == null) {
                                                                                                                                cls2 = null;
                                                                                                                            } else {
                                                                                                                                int length5 = declaredConstructors.length;
                                                                                                                                int i22 = 0;
                                                                                                                                while (true) {
                                                                                                                                    if (i22 >= length5) {
                                                                                                                                        constructor = null;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    constructor = declaredConstructors[i22];
                                                                                                                                    int i23 = i22;
                                                                                                                                    int i24 = length5;
                                                                                                                                    if (constructor.getParameterCount() == 1) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    i22 = i23 + 1;
                                                                                                                                    length5 = i24;
                                                                                                                                }
                                                                                                                                if (constructor == null || (parameterTypes = constructor.getParameterTypes()) == null) {
                                                                                                                                    cls2 = null;
                                                                                                                                } else {
                                                                                                                                    cls2 = parameterTypes[0];
                                                                                                                                }
                                                                                                                            }
                                                                                                                            cls3 = cls2;
                                                                                                                            if (cls3 != null) {
                                                                                                                                try {
                                                                                                                                    FindMethod findMethod17 = new FindMethod();
                                                                                                                                    method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                                    method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                                    try {
                                                                                                                                        findMethod17.searchPackages("com.tencent.mm.ui.chatting.viewitems");
                                                                                                                                        MethodMatcher methodMatcher19 = new MethodMatcher();
                                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher19, "void", null, false, 6, null);
                                                                                                                                        methodMatcher19.paramTypes(null, "android.view.View", "android.view.ContextMenu$ContextMenuInfo");
                                                                                                                                        findMethod17.matcher(methodMatcher19);
                                                                                                                                        Unit unit110 = Unit.INSTANCE;
                                                                                                                                        i2 = 0;
                                                                                                                                        it2 = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(dexKitBridge.findMethod(findMethod17)), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda4
                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$44((MethodData) obj2));
                                                                                                                                            }
                                                                                                                                        }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda7
                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                return WechatHook.resolveAllHooks$lambda$123$lambda$46(WechatHook.this, cl, (MethodData) obj2);
                                                                                                                                            }
                                                                                                                                        }).iterator();
                                                                                                                                        while (true) {
                                                                                                                                            if (it2.hasNext()) {
                                                                                                                                                next = null;
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            next = it2.next();
                                                                                                                                            method17 = (Method) next;
                                                                                                                                            if (Modifier.isAbstract(method17.getModifiers())) {
                                                                                                                                                i3 = i2;
                                                                                                                                                Object[] declaredFields2 = method17.getDeclaringClass().getDeclaredFields();
                                                                                                                                                it3 = it2;
                                                                                                                                                Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
                                                                                                                                                objArr = declaredFields2;
                                                                                                                                                length = objArr.length;
                                                                                                                                                i5 = 0;
                                                                                                                                                while (true) {
                                                                                                                                                    if (i5 < length) {
                                                                                                                                                        z = false;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    i6 = i5;
                                                                                                                                                    if (Intrinsics.areEqual(((Field) objArr[i5]).getType(), cls3)) {
                                                                                                                                                        z = true;
                                                                                                                                                        break;
                                                                                                                                                    }
                                                                                                                                                    i5 = i6 + 1;
                                                                                                                                                }
                                                                                                                                                i4 = z ? 1 : 0;
                                                                                                                                                if (i4 != 0) {
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                it2 = it3;
                                                                                                                                                i2 = i3;
                                                                                                                                            } else {
                                                                                                                                                i3 = i2;
                                                                                                                                                it3 = it2;
                                                                                                                                            }
                                                                                                                                            if (i4 != 0) {
                                                                                                                                                break;
                                                                                                                                            }
                                                                                                                                            it2 = it3;
                                                                                                                                            i2 = i3;
                                                                                                                                        }
                                                                                                                                        method15 = (Method) next;
                                                                                                                                        if (method15 != null) {
                                                                                                                                            method15.setAccessible(true);
                                                                                                                                            Unit unit111 = Unit.INSTANCE;
                                                                                                                                        } else {
                                                                                                                                            method15 = null;
                                                                                                                                        }
                                                                                                                                        method16 = method15;
                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                            } else {
                                                                                                                                method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                                method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                                method16 = null;
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                Method methodResolveAllHooks$lambda$123$findFirstMethod110 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "showSplashAd, appId:%s, show:%s, errCode:%s");
                                                                                                                                try {
                                                                                                                                    FindMethod findMethod18 = new FindMethod();
                                                                                                                                    MethodMatcher methodMatcher20 = new MethodMatcher();
                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher20, "boolean", null, false, 6, null);
                                                                                                                                    try {
                                                                                                                                        methodMatcher20.paramCount(0);
                                                                                                                                        Method method310 = method16;
                                                                                                                                        try {
                                                                                                                                            methodMatcher20.usingStrings("MagicAdBrandServiceFeatureService", "openAdBrandServiceCard ");
                                                                                                                                            findMethod18.matcher(methodMatcher20);
                                                                                                                                            Unit unit112 = Unit.INSTANCE;
                                                                                                                                            methodDataFirstOrNull = dexKitBridge.findMethod(findMethod18).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda8
                                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$52((MethodData) obj2));
                                                                                                                                                }
                                                                                                                                            });
                                                                                                                                            if (methodDataFirstOrNull != null) {
                                                                                                                                                try {
                                                                                                                                                    Result.Companion companion18 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                    WechatHook wechatHook15 = this;
                                                                                                                                                    Method methodInstance14 = methodDataFirstOrNull.getMethodInstance(cl);
                                                                                                                                                    try {
                                                                                                                                                        methodInstance14.setAccessible(true);
                                                                                                                                                        objM3559constructorimpl11 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance14);
                                                                                                                                                    } catch (Throwable th24) {
                                                                                                                                                        th = th24;
                                                                                                                                                        try {
                                                                                                                                                            Result.Companion companion19 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                            objM3559constructorimpl11 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl11)) {
                                                                                                                                                    objM3559constructorimpl11 = null;
                                                                                                                                                }
                                                                                                                                                method18 = (Method) objM3559constructorimpl11;
                                                                                                                                            } else {
                                                                                                                                                method18 = null;
                                                                                                                                            }
                                                                                                                                            Method method311 = method18;
                                                                                                                                            try {
                                                                                                                                                Method methodResolveAllHooks$lambda$123$findFirstMethod111 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdRecBrandServiceCard,");
                                                                                                                                                try {
                                                                                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod23 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdBrandServiceOftenReadCard,");
                                                                                                                                                    try {
                                                                                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod24 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:");
                                                                                                                                                        try {
                                                                                                                                                            Method methodResolveAllHooks$lambda$123$findFirstMethod25 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent feedsType:");
                                                                                                                                                            try {
                                                                                                                                                                FindMethod findMethod19 = new FindMethod();
                                                                                                                                                                try {
                                                                                                                                                                    MethodMatcher methodMatcher21 = new MethodMatcher();
                                                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher21, "void", null, false, 6, null);
                                                                                                                                                                    try {
                                                                                                                                                                        methodMatcher21.usingStrings("MicroMsg.AppBrandProcessesManager", "tryPreloadNextTaskProcess serviceType[%s] scene[%s] hit interval limit");
                                                                                                                                                                        findMethod19.matcher(methodMatcher21);
                                                                                                                                                                        Unit unit113 = Unit.INSTANCE;
                                                                                                                                                                        methodDataFirstOrNull2 = dexKitBridge.findMethod(findMethod19).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda9
                                                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$58((MethodData) obj2));
                                                                                                                                                                            }
                                                                                                                                                                        });
                                                                                                                                                                        if (methodDataFirstOrNull2 != null) {
                                                                                                                                                                            try {
                                                                                                                                                                                Result.Companion companion20 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                WechatHook wechatHook16 = this;
                                                                                                                                                                                Method methodInstance15 = methodDataFirstOrNull2.getMethodInstance(cl);
                                                                                                                                                                                try {
                                                                                                                                                                                    methodInstance15.setAccessible(true);
                                                                                                                                                                                    objM3559constructorimpl10 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance15);
                                                                                                                                                                                } catch (Throwable th27) {
                                                                                                                                                                                    th = th27;
                                                                                                                                                                                    try {
                                                                                                                                                                                        Result.Companion companion21 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                        objM3559constructorimpl10 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                }
                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl10)) {
                                                                                                                                                                                objM3559constructorimpl10 = null;
                                                                                                                                                                            }
                                                                                                                                                                            method19 = (Method) objM3559constructorimpl10;
                                                                                                                                                                        } else {
                                                                                                                                                                            method19 = null;
                                                                                                                                                                        }
                                                                                                                                                                        Method method312 = method19;
                                                                                                                                                                        try {
                                                                                                                                                                            FindMethod findMethod20 = new FindMethod();
                                                                                                                                                                            MethodMatcher methodMatcher22 = new MethodMatcher();
                                                                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher22, "com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimePreloadNextInvoke", null, false, 6, null);
                                                                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher22, "void", null, false, 6, null);
                                                                                                                                                                            try {
                                                                                                                                                                                methodMatcher22.usingStrings("MicroMsg.AppBrandRuntimePreloadNextInvoke");
                                                                                                                                                                                findMethod20.matcher(methodMatcher22);
                                                                                                                                                                                Unit unit114 = Unit.INSTANCE;
                                                                                                                                                                                methodDataFirstOrNull3 = dexKitBridge.findMethod(findMethod20).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda10
                                                                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                                                                        return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$64((MethodData) obj2));
                                                                                                                                                                                    }
                                                                                                                                                                                });
                                                                                                                                                                                if (methodDataFirstOrNull3 != null) {
                                                                                                                                                                                    try {
                                                                                                                                                                                        Result.Companion companion22 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                        WechatHook wechatHook17 = this;
                                                                                                                                                                                        Method methodInstance16 = methodDataFirstOrNull3.getMethodInstance(cl);
                                                                                                                                                                                        try {
                                                                                                                                                                                            methodInstance16.setAccessible(true);
                                                                                                                                                                                            objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance16);
                                                                                                                                                                                        } catch (Throwable th30) {
                                                                                                                                                                                            th = th30;
                                                                                                                                                                                            try {
                                                                                                                                                                                                Result.Companion companion23 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                        }
                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl9)) {
                                                                                                                                                                                        objM3559constructorimpl9 = null;
                                                                                                                                                                                    }
                                                                                                                                                                                    method20 = (Method) objM3559constructorimpl9;
                                                                                                                                                                                } else {
                                                                                                                                                                                    method20 = null;
                                                                                                                                                                                }
                                                                                                                                                                                Method method313 = method20;
                                                                                                                                                                                try {
                                                                                                                                                                                    FindMethod findMethod21 = new FindMethod();
                                                                                                                                                                                    MethodMatcher methodMatcher110 = new MethodMatcher();
                                                                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher110, "void", null, false, 6, null);
                                                                                                                                                                                    try {
                                                                                                                                                                                        methodMatcher110.usingStrings("try preloadWebView sWebViewInstance");
                                                                                                                                                                                        findMethod21.matcher(methodMatcher110);
                                                                                                                                                                                        Unit unit115 = Unit.INSTANCE;
                                                                                                                                                                                        methodDataFirstOrNull4 = dexKitBridge.findMethod(findMethod21).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda11
                                                                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$70((MethodData) obj2));
                                                                                                                                                                                            }
                                                                                                                                                                                        });
                                                                                                                                                                                        if (methodDataFirstOrNull4 != null) {
                                                                                                                                                                                            try {
                                                                                                                                                                                                Result.Companion companion110 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                WechatHook wechatHook18 = this;
                                                                                                                                                                                                Method methodInstance17 = methodDataFirstOrNull4.getMethodInstance(cl);
                                                                                                                                                                                                try {
                                                                                                                                                                                                    methodInstance17.setAccessible(true);
                                                                                                                                                                                                    objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance17);
                                                                                                                                                                                                } catch (Throwable th33) {
                                                                                                                                                                                                    th = th33;
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        Result.Companion companion24 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                        objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                }
                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl8)) {
                                                                                                                                                                                                objM3559constructorimpl8 = null;
                                                                                                                                                                                            }
                                                                                                                                                                                            method21 = (Method) objM3559constructorimpl8;
                                                                                                                                                                                        } else {
                                                                                                                                                                                            method21 = null;
                                                                                                                                                                                        }
                                                                                                                                                                                        Method method314 = method21;
                                                                                                                                                                                        try {
                                                                                                                                                                                            FindMethod findMethod110 = new FindMethod();
                                                                                                                                                                                            MethodMatcher methodMatcher111 = new MethodMatcher();
                                                                                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher111, "boolean", null, false, 6, null);
                                                                                                                                                                                            try {
                                                                                                                                                                                                methodMatcher111.usingStrings("called preloadWebViewEnable:%s");
                                                                                                                                                                                                findMethod110.matcher(methodMatcher111);
                                                                                                                                                                                                Unit unit116 = Unit.INSTANCE;
                                                                                                                                                                                                methodDataFirstOrNull5 = dexKitBridge.findMethod(findMethod110).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda12
                                                                                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                                                                                        return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$76((MethodData) obj2));
                                                                                                                                                                                                    }
                                                                                                                                                                                                });
                                                                                                                                                                                                if (methodDataFirstOrNull5 != null) {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        Result.Companion companion111 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                        WechatHook wechatHook19 = this;
                                                                                                                                                                                                        Method methodInstance18 = methodDataFirstOrNull5.getMethodInstance(cl);
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            methodInstance18.setAccessible(true);
                                                                                                                                                                                                            objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance18);
                                                                                                                                                                                                        } catch (Throwable th36) {
                                                                                                                                                                                                            th = th36;
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                Result.Companion companion25 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl7)) {
                                                                                                                                                                                                        objM3559constructorimpl7 = null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    method22 = (Method) objM3559constructorimpl7;
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    method22 = null;
                                                                                                                                                                                                }
                                                                                                                                                                                                Method method315 = method22;
                                                                                                                                                                                                try {
                                                                                                                                                                                                    FindMethod findMethod111 = new FindMethod();
                                                                                                                                                                                                    MethodMatcher methodMatcher112 = new MethodMatcher();
                                                                                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher112, "com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore", null, false, 6, null);
                                                                                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher112, "boolean", null, false, 6, null);
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        methodMatcher112.usingStrings("isEnablePreloadStreamRefresh false then return");
                                                                                                                                                                                                        findMethod111.matcher(methodMatcher112);
                                                                                                                                                                                                        Unit unit29 = Unit.INSTANCE;
                                                                                                                                                                                                        methodDataFirstOrNull6 = dexKitBridge.findMethod(findMethod111).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda1
                                                                                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$82((MethodData) obj2));
                                                                                                                                                                                                            }
                                                                                                                                                                                                        });
                                                                                                                                                                                                        if (methodDataFirstOrNull6 != null) {
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                Result.Companion companion112 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                WechatHook wechatHook20 = this;
                                                                                                                                                                                                                Method methodInstance19 = methodDataFirstOrNull6.getMethodInstance(cl);
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    methodInstance19.setAccessible(true);
                                                                                                                                                                                                                    objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance19);
                                                                                                                                                                                                                } catch (Throwable th39) {
                                                                                                                                                                                                                    th = th39;
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        Result.Companion companion26 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                        objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl6)) {
                                                                                                                                                                                                                objM3559constructorimpl6 = null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            method23 = (Method) objM3559constructorimpl6;
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            method23 = null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Method method47 = method23;
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            FindMethod findMethod112 = new FindMethod();
                                                                                                                                                                                                            MethodMatcher methodMatcher113 = new MethodMatcher();
                                                                                                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher113, "void", null, false, 6, null);
                                                                                                                                                                                                            methodMatcher113.paramCount(0);
                                                                                                                                                                                                            try {
                                                                                                                                                                                                                methodMatcher113.usingStrings("Matrix.Tracer", "[onAlive] %s");
                                                                                                                                                                                                                findMethod112.matcher(methodMatcher113);
                                                                                                                                                                                                                Unit unit210 = Unit.INSTANCE;
                                                                                                                                                                                                                methodDataFirstOrNull7 = dexKitBridge.findMethod(findMethod112).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda2
                                                                                                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                                                                                                        return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$88((MethodData) obj2));
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                });
                                                                                                                                                                                                                if (methodDataFirstOrNull7 != null) {
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        FindMethod findMethod113 = new FindMethod();
                                                                                                                                                                                                                        MethodMatcher methodMatcher114 = new MethodMatcher();
                                                                                                                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher114, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher114, "void", null, false, 6, null);
                                                                                                                                                                                                                        methodMatcher114.paramCount(0);
                                                                                                                                                                                                                        MethodMatcher methodMatcher115 = new MethodMatcher();
                                                                                                                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher115, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                                                                                                                        com.qq.xposedtest.KtShim.DexKit.name$default(methodMatcher115, methodDataFirstOrNull7.getName(), null, false, 6, null);
                                                                                                                                                                                                                        methodMatcher114.addInvoke(methodMatcher115);
                                                                                                                                                                                                                        findMethod113.matcher(methodMatcher114);
                                                                                                                                                                                                                        Unit unit211 = Unit.INSTANCE;
                                                                                                                                                                                                                        methodDataFirstOrNull8 = dexKitBridge.findMethod(findMethod113).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda3
                                                                                                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$92((MethodData) obj2));
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        });
                                                                                                                                                                                                                        if (methodDataFirstOrNull8 != null) {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                Result.Companion companion113 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                WechatHook wechatHook110 = this;
                                                                                                                                                                                                                                Method methodInstance110 = methodDataFirstOrNull8.getMethodInstance(cl);
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    methodInstance110.setAccessible(true);
                                                                                                                                                                                                                                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance110);
                                                                                                                                                                                                                                } catch (Throwable th42) {
                                                                                                                                                                                                                                    th = th42;
                                                                                                                                                                                                                                    Result.Companion companion27 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                                                                                                                                                                                                                                objM3559constructorimpl = null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            method24 = (Method) objM3559constructorimpl;
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            method24 = null;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        method25 = method24;
                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    method25 = null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                try {
                                                                                                                                                                                                                    FindMethod findMethod114 = new FindMethod();
                                                                                                                                                                                                                    MethodMatcher methodMatcher116 = new MethodMatcher();
                                                                                                                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher116, "void", null, false, 6, null);
                                                                                                                                                                                                                    methodMatcher116.paramCount(1);
                                                                                                                                                                                                                    Method method48 = method25;
                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                        methodMatcher116.usingStrings("Matrix.Plugin", "json error");
                                                                                                                                                                                                                        findMethod114.matcher(methodMatcher116);
                                                                                                                                                                                                                        Unit unit212 = Unit.INSTANCE;
                                                                                                                                                                                                                        methodDataFirstOrNull9 = dexKitBridge.findMethod(findMethod114).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda5
                                                                                                                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$98((MethodData) obj2));
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        });
                                                                                                                                                                                                                        if (methodDataFirstOrNull9 != null) {
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                Result.Companion companion114 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                WechatHook wechatHook111 = this;
                                                                                                                                                                                                                                Method methodInstance111 = methodDataFirstOrNull9.getMethodInstance(cl);
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    methodInstance111.setAccessible(true);
                                                                                                                                                                                                                                    objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance111);
                                                                                                                                                                                                                                } catch (Throwable th45) {
                                                                                                                                                                                                                                    th = th45;
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        Result.Companion companion28 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                        objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl5)) {
                                                                                                                                                                                                                                objM3559constructorimpl5 = null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            method26 = (Method) objM3559constructorimpl5;
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            method26 = null;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        Method method49 = method26;
                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                            FindMethod findMethod115 = new FindMethod();
                                                                                                                                                                                                                            MethodMatcher methodMatcher117 = new MethodMatcher();
                                                                                                                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher117, "com.tencent.matrix.traffic.TrafficPlugin", null, false, 6, null);
                                                                                                                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher117, "void", null, false, 6, null);
                                                                                                                                                                                                                            methodMatcher117.paramCount(0);
                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                methodMatcher117.usingStrings("TrafficPlugin", "start");
                                                                                                                                                                                                                                findMethod115.matcher(methodMatcher117);
                                                                                                                                                                                                                                Unit unit213 = Unit.INSTANCE;
                                                                                                                                                                                                                                methodDataFirstOrNull10 = dexKitBridge.findMethod(findMethod115).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda6
                                                                                                                                                                                                                                    @Override // kotlin.jvm.functions.Function1
                                                                                                                                                                                                                                    public final Object invoke(Object obj2) {
                                                                                                                                                                                                                                        return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$104((MethodData) obj2));
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                });
                                                                                                                                                                                                                                if (methodDataFirstOrNull10 != null) {
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        Result.Companion companion115 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                        WechatHook wechatHook112 = this;
                                                                                                                                                                                                                                        Method methodInstance112 = methodDataFirstOrNull10.getMethodInstance(cl);
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            methodInstance112.setAccessible(true);
                                                                                                                                                                                                                                            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance112);
                                                                                                                                                                                                                                        } catch (Throwable th48) {
                                                                                                                                                                                                                                            th = th48;
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                Result.Companion companion29 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
                                                                                                                                                                                                                                        objM3559constructorimpl4 = null;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    method27 = (Method) objM3559constructorimpl4;
                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                    method27 = null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                Method method410 = method27;
                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                    FindClass findClass5 = new FindClass();
                                                                                                                                                                                                                                    ClassMatcher classMatcher5 = new ClassMatcher();
                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                        classMatcher5.usingEqStrings("MicroMsg.NetSceneSendMsg");
                                                                                                                                                                                                                                        findClass5.matcher(classMatcher5);
                                                                                                                                                                                                                                        Unit unit214 = Unit.INSTANCE;
                                                                                                                                                                                                                                        iterableFindClass2 = dexKitBridge.findClass(findClass5);
                                                                                                                                                                                                                                        arrayList2 = new ArrayList();
                                                                                                                                                                                                                                        for (ClassData classData2 : iterableFindClass2) {
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                try {
                                                                                                                                                                                                                                                    Result.Companion companion116 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                                    WechatHook wechatHook113 = this;
                                                                                                                                                                                                                                                    iterable4 = iterableFindClass2;
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData2.getInstance(cl));
                                                                                                                                                                                                                                                    } catch (Throwable th51) {
                                                                                                                                                                                                                                                        th = th51;
                                                                                                                                                                                                                                                        Result.Companion companion30 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                                        objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                } catch (Throwable th52) {
                                                                                                                                                                                                                                                    th = th52;
                                                                                                                                                                                                                                                    iterable4 = iterableFindClass2;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                                                                                                                                                                                                                                                    objM3559constructorimpl3 = null;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                cls12 = (Class) objM3559constructorimpl3;
                                                                                                                                                                                                                                                if (cls12 != null) {
                                                                                                                                                                                                                                                    arrayList2.add(cls12);
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                iterableFindClass2 = iterable4;
                                                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        it4 = ((List) arrayList2).iterator();
                                                                                                                                                                                                                                        do {
                                                                                                                                                                                                                                            if (it4.hasNext()) {
                                                                                                                                                                                                                                                next2 = null;
                                                                                                                                                                                                                                                break;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            next2 = it4.next();
                                                                                                                                                                                                                                            if (findSendMsgCtor((Class) next2) != null) {
                                                                                                                                                                                                                                                z4 = true;
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                z4 = false;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } while (!z4);
                                                                                                                                                                                                                                        Object sendCls2 = next2;
                                                                                                                                                                                                                                        cls4 = (Class) sendCls2;
                                                                                                                                                                                                                                        if (cls4 != null || (superclass = cls4.getSuperclass()) == null || Intrinsics.areEqual(superclass, Object.class)) {
                                                                                                                                                                                                                                            superclass = null;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        cls5 = superclass;
                                                                                                                                                                                                                                        if (cls5 != null) {
                                                                                                                                                                                                                                            try {
                                                                                                                                                                                                                                                cls6 = Integer.TYPE;
                                                                                                                                                                                                                                                FindClass findClass6 = new FindClass();
                                                                                                                                                                                                                                                ClassMatcher classMatcher6 = new ClassMatcher();
                                                                                                                                                                                                                                                classMatcher6.usingEqStrings("MicroMsg.NetSceneQueue");
                                                                                                                                                                                                                                                findClass6.matcher(classMatcher6);
                                                                                                                                                                                                                                                Unit unit215 = Unit.INSTANCE;
                                                                                                                                                                                                                                                iterableFindClass3 = dexKitBridge.findClass(findClass6);
                                                                                                                                                                                                                                                arrayList3 = new ArrayList();
                                                                                                                                                                                                                                                for (ClassData classData3 : iterableFindClass3) {
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        Result.Companion companion117 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                                        WechatHook wechatHook114 = this;
                                                                                                                                                                                                                                                        iterable3 = iterableFindClass3;
                                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData3.getInstance(cl));
                                                                                                                                                                                                                                                        } catch (Throwable th54) {
                                                                                                                                                                                                                                                            th = th54;
                                                                                                                                                                                                                                                            Result.Companion companion31 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                                                                                                                                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    } catch (Throwable th55) {
                                                                                                                                                                                                                                                        th = th55;
                                                                                                                                                                                                                                                        iterable3 = iterableFindClass3;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                                                                                                                                                                                                                                        objM3559constructorimpl2 = null;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    cls8 = (Class) objM3559constructorimpl2;
                                                                                                                                                                                                                                                    if (cls8 != null) {
                                                                                                                                                                                                                                                        arrayList3.add(cls8);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    iterableFindClass3 = iterable3;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                iterable = (List) arrayList3;
                                                                                                                                                                                                                                                i7 = 0;
                                                                                                                                                                                                                                                it5 = iterable.iterator();
                                                                                                                                                                                                                                                while (true) {
                                                                                                                                                                                                                                                    if (it5.hasNext()) {
                                                                                                                                                                                                                                                        next3 = null;
                                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    next3 = it5.next();
                                                                                                                                                                                                                                                    iterable2 = iterable;
                                                                                                                                                                                                                                                    Object[] declaredMethods3 = ((Class) next3).getDeclaredMethods();
                                                                                                                                                                                                                                                    i8 = i7;
                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(declaredMethods3, "getDeclaredMethods(...)");
                                                                                                                                                                                                                                                    objArr2 = declaredMethods3;
                                                                                                                                                                                                                                                    length2 = objArr2.length;
                                                                                                                                                                                                                                                    i9 = 0;
                                                                                                                                                                                                                                                    while (true) {
                                                                                                                                                                                                                                                        if (i9 < length2) {
                                                                                                                                                                                                                                                            it6 = it5;
                                                                                                                                                                                                                                                            z2 = false;
                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        method29 = (Method) objArr2[i9];
                                                                                                                                                                                                                                                        i10 = i9;
                                                                                                                                                                                                                                                        i11 = length2;
                                                                                                                                                                                                                                                        if (Intrinsics.areEqual(method29.getReturnType(), Boolean.TYPE)) {
                                                                                                                                                                                                                                                            it6 = it5;
                                                                                                                                                                                                                                                            z3 = Arrays.equals(method29.getParameterTypes(), new Class[]{cls5, cls6});
                                                                                                                                                                                                                                                            if (z3) {
                                                                                                                                                                                                                                                                z2 = true;
                                                                                                                                                                                                                                                                break;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            i9 = i10 + 1;
                                                                                                                                                                                                                                                            length2 = i11;
                                                                                                                                                                                                                                                            it5 = it6;
                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                            it6 = it5;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        if (z3) {
                                                                                                                                                                                                                                                            z2 = true;
                                                                                                                                                                                                                                                            break;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        i9 = i10 + 1;
                                                                                                                                                                                                                                                        length2 = i11;
                                                                                                                                                                                                                                                        it5 = it6;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    if (z2) {
                                                                                                                                                                                                                                                        break;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    iterable = iterable2;
                                                                                                                                                                                                                                                    i7 = i8;
                                                                                                                                                                                                                                                    it5 = it6;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                queueCls = next3;
                                                                                                                                                                                                                                                cls7 = (Class) queueCls;
                                                                                                                                                                                                                                                if (cls7 != null) {
                                                                                                                                                                                                                                                    FindMethod findMethod116 = new FindMethod();
                                                                                                                                                                                                                                                    MethodMatcher methodMatcher118 = new MethodMatcher();
                                                                                                                                                                                                                                                    methodMatcher118.returnType(cls7);
                                                                                                                                                                                                                                                    methodMatcher118.paramCount(0);
                                                                                                                                                                                                                                                    method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                                                                                                                                    try {
                                                                                                                                                                                                                                                        com.qq.xposedtest.KtShim.DexKit.modifiers$default(methodMatcher118, 8, null, 2, null);
                                                                                                                                                                                                                                                        findMethod116.matcher(methodMatcher118);
                                                                                                                                                                                                                                                        Unit unit216 = Unit.INSTANCE;
                                                                                                                                                                                                                                                        methodDataFirstOrNull11 = dexKitBridge.findMethod(findMethod116).firstOrNull();
                                                                                                                                                                                                                                                        if (methodDataFirstOrNull11 != null || (methodInstance4 = methodDataFirstOrNull11.getMethodInstance(cl)) == null) {
                                                                                                                                                                                                                                                            methodInstance4 = null;
                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                            methodInstance4.setAccessible(true);
                                                                                                                                                                                                                                                            Unit unit30 = Unit.INSTANCE;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                    method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                                                                                                                                    methodInstance4 = null;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                            method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                                                                                                                            methodInstance4 = null;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        try {
                                                                                                                                                                                                                                            Unit unit217 = Unit.INSTANCE;
                                                                                                                                                                                                                                            CloseableKt.closeFinally(dexKitBridgeCreate, null);
                                                                                                                                                                                                                                            SenderHooks sender3 = buildSenderHooks((Class) sendCls2, (Class) queueCls, methodInstance4);
                                                                                                                                                                                                                                            Method method411 = method9;
                                                                                                                                                                                                                                            Method method412 = method4;
                                                                                                                                                                                                                                            Method method413 = method3;
                                                                                                                                                                                                                                            SharedPreferences.Editor editorPutString4 = cache.edit().putString("insertMethod", cache.encodeMethod(method31)).putString("revokeHandler", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod8)).putString("setRevokeContent", cache.encodeMethod(method28)).putString("snsFilterMethod", cache.encodeMethod(method411)).putString("snsExec", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod)).putString(str4, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod2)).putString("snsUpdate", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod3)).putString("snsRawQuery", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod4)).putString(str9, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod5)).putString(str8, cache.encodeMethods(adQueryMethods3)).putString(str7, cache.encodeMethod(method412)).putString("sendPatMethod", cache.encodeMethod(method413)).putString("voiceTransformMethod", cache.encodeMethod(method2)).putString("voiceEnterMethod", cache.encodeMethod(method8)).putString("chatBindMethod", cache.encodeMethod(method7)).putString("snsCopyStateMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod15)).putString("emojiDecodeMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod16)).putString("silkSetSpeedMethod", cache.encodeMethod(method6)).putString("silkStartPlayMethod", cache.encodeMethod(method33)).putString("voiceForwardPrepMethod", cache.encodeMethod(method12));
                                                                                                                                                                                                                                            cls9 = (Class) uploadVoiceCls;
                                                                                                                                                                                                                                            if (cls9 != null) {
                                                                                                                                                                                                                                                name = cls9.getName();
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                name = null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (name == null) {
                                                                                                                                                                                                                                                name = "";
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            SharedPreferences.Editor editorPutString5 = editorPutString4.putString("uploadVoiceCls", name).putString("sendTypingMethod", cache.encodeMethod(method13)).putString("chatMenuCreateMethod", cache.encodeMethod(method310)).putString("chatMenuClickMethod", cache.encodeMethod(method14)).putString("appBrandSplashAdMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod110)).putString("bizAdOpenMethod", cache.encodeMethod(method311)).putString("bizAdRecOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod111)).putString("bizAdOftenReadOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod23)).putString("bizAdNotifyFrameSetMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod24)).putString("bizAdNotifyServerInfoMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod25)).putString("appBrandTryPreloadMethod", cache.encodeMethod(method312)).putString("appBrandPreloadNextMethod", cache.encodeMethod(method313)).putString("webViewPreloadMethod", cache.encodeMethod(method314)).putString("webViewPreloadEnableMethod", cache.encodeMethod(method315)).putString("finderTabPreloadEnableMethod", cache.encodeMethod(method47)).putString("matrixTracerStartMethod", cache.encodeMethod(method48)).putString("matrixPluginReportMethod", cache.encodeMethod(method49)).putString("matrixTrafficStartMethod", cache.encodeMethod(method410));
                                                                                                                                                                                                                                            cls10 = (Class) sendCls2;
                                                                                                                                                                                                                                            if (cls10 != null) {
                                                                                                                                                                                                                                                name2 = cls10.getName();
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                name2 = null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (name2 == null) {
                                                                                                                                                                                                                                                name2 = "";
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            SharedPreferences.Editor editorPutString6 = editorPutString5.putString("sendMsgCls", name2);
                                                                                                                                                                                                                                            cls11 = (Class) queueCls;
                                                                                                                                                                                                                                            if (cls11 != null) {
                                                                                                                                                                                                                                                name3 = cls11.getName();
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                name3 = null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            if (name3 == null) {
                                                                                                                                                                                                                                                str5 = "";
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                str5 = name3;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            editorPutString6.putString("queueCls", str5).putString("queueGetter", cache.encodeMethod(methodInstance4)).apply();
                                                                                                                                                                                                                                            return new ResolvedWechatHooks(method31, methodResolveAllHooks$lambda$123$findFirstMethod8, method28, method411, methodResolveAllHooks$lambda$123$findFirstMethod, methodResolveAllHooks$lambda$123$findFirstMethod2, methodResolveAllHooks$lambda$123$findFirstMethod3, methodResolveAllHooks$lambda$123$findFirstMethod4, methodResolveAllHooks$lambda$123$findFirstMethod5, adQueryMethods3, method412, method413, method2, method8, method7, methodResolveAllHooks$lambda$123$findFirstMethod15, methodResolveAllHooks$lambda$123$findFirstMethod16, method6, method33, method12, (Class) uploadVoiceCls, method13, method310, method14, methodResolveAllHooks$lambda$123$findFirstMethod110, method311, methodResolveAllHooks$lambda$123$findFirstMethod111, methodResolveAllHooks$lambda$123$findFirstMethod23, methodResolveAllHooks$lambda$123$findFirstMethod24, methodResolveAllHooks$lambda$123$findFirstMethod25, method312, method313, method314, method315, method47, method48, method49, method410, sender3);
                                                                                                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                                    } catch (Throwable ignored) {}
                                                                                                                                } catch (Throwable ignored) {}
                                                                                                                            } catch (Throwable ignored) {}
                                                                                                                        } catch (Throwable ignored) {}
                                                                                                                        throw th;
                                                                                                                    }
                                                                                                                    methodResolveAllHooks$lambda$123$findFirstMethod7 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "context item select failed, null dataTag");
                                                                                                                    if (methodResolveAllHooks$lambda$123$findFirstMethod7 != null) {
                                                                                                                        cls2 = null;
                                                                                                                        cls3 = cls2;
                                                                                                                        if (cls3 != null) {
                                                                                                                            FindMethod findMethod117 = new FindMethod();
                                                                                                                            method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                            method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                            findMethod117.searchPackages("com.tencent.mm.ui.chatting.viewitems");
                                                                                                                            MethodMatcher methodMatcher119 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher119, "void", null, false, 6, null);
                                                                                                                            methodMatcher119.paramTypes(null, "android.view.View", "android.view.ContextMenu$ContextMenuInfo");
                                                                                                                            findMethod117.matcher(methodMatcher119);
                                                                                                                            Unit unit117 = Unit.INSTANCE;
                                                                                                                            i2 = 0;
                                                                                                                            it2 = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(dexKitBridge.findMethod(findMethod117)), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda4
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$44((MethodData) obj2));
                                                                                                                                }
                                                                                                                            }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda7
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return WechatHook.resolveAllHooks$lambda$123$lambda$46(WechatHook.this, cl, (MethodData) obj2);
                                                                                                                                }
                                                                                                                            }).iterator();
                                                                                                                            while (true) {
                                                                                                                                if (it2.hasNext()) {
                                                                                                                                    next = null;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                next = it2.next();
                                                                                                                                method17 = (Method) next;
                                                                                                                                if (Modifier.isAbstract(method17.getModifiers())) {
                                                                                                                                    i3 = i2;
                                                                                                                                    Object[] declaredFields3 = method17.getDeclaringClass().getDeclaredFields();
                                                                                                                                    it3 = it2;
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(declaredFields3, "getDeclaredFields(...)");
                                                                                                                                    objArr = declaredFields3;
                                                                                                                                    length = objArr.length;
                                                                                                                                    i5 = 0;
                                                                                                                                    while (true) {
                                                                                                                                        if (i5 < length) {
                                                                                                                                            z = false;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i6 = i5;
                                                                                                                                        if (Intrinsics.areEqual(((Field) objArr[i5]).getType(), cls3)) {
                                                                                                                                            z = true;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i5 = i6 + 1;
                                                                                                                                    }
                                                                                                                                    if (z) {
                                                                                                                                    }
                                                                                                                                    if (i4 != 0) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    it2 = it3;
                                                                                                                                    i2 = i3;
                                                                                                                                } else {
                                                                                                                                    i3 = i2;
                                                                                                                                    it3 = it2;
                                                                                                                                }
                                                                                                                                if (i4 != 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                it2 = it3;
                                                                                                                                i2 = i3;
                                                                                                                            }
                                                                                                                            method15 = (Method) next;
                                                                                                                            if (method15 != null) {
                                                                                                                                method15.setAccessible(true);
                                                                                                                                Unit unit118 = Unit.INSTANCE;
                                                                                                                            } else {
                                                                                                                                method15 = null;
                                                                                                                            }
                                                                                                                            method16 = method15;
                                                                                                                        } else {
                                                                                                                            method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                            method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                            method16 = null;
                                                                                                                        }
                                                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod112 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "showSplashAd, appId:%s, show:%s, errCode:%s");
                                                                                                                        FindMethod findMethod118 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher23 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher23, "boolean", null, false, 6, null);
                                                                                                                        methodMatcher23.paramCount(0);
                                                                                                                        Method method316 = method16;
                                                                                                                        methodMatcher23.usingStrings("MagicAdBrandServiceFeatureService", "openAdBrandServiceCard ");
                                                                                                                        findMethod118.matcher(methodMatcher23);
                                                                                                                        Unit unit119 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull = dexKitBridge.findMethod(findMethod118).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda8
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$52((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull != null) {
                                                                                                                            Result.Companion companion118 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook115 = this;
                                                                                                                            Method methodInstance113 = methodDataFirstOrNull.getMethodInstance(cl);
                                                                                                                            methodInstance113.setAccessible(true);
                                                                                                                            objM3559constructorimpl11 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance113);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl11)) {
                                                                                                                                objM3559constructorimpl11 = null;
                                                                                                                            }
                                                                                                                            method18 = (Method) objM3559constructorimpl11;
                                                                                                                        } else {
                                                                                                                            method18 = null;
                                                                                                                        }
                                                                                                                        Method method317 = method18;
                                                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod113 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdRecBrandServiceCard,");
                                                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod26 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdBrandServiceOftenReadCard,");
                                                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod27 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:");
                                                                                                                        Method methodResolveAllHooks$lambda$123$findFirstMethod28 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent feedsType:");
                                                                                                                        FindMethod findMethod119 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher24 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher24, "void", null, false, 6, null);
                                                                                                                        methodMatcher24.usingStrings("MicroMsg.AppBrandProcessesManager", "tryPreloadNextTaskProcess serviceType[%s] scene[%s] hit interval limit");
                                                                                                                        findMethod119.matcher(methodMatcher24);
                                                                                                                        Unit unit1110 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull2 = dexKitBridge.findMethod(findMethod119).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda9
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$58((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull2 != null) {
                                                                                                                            Result.Companion companion210 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook116 = this;
                                                                                                                            Method methodInstance114 = methodDataFirstOrNull2.getMethodInstance(cl);
                                                                                                                            methodInstance114.setAccessible(true);
                                                                                                                            objM3559constructorimpl10 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance114);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl10)) {
                                                                                                                                objM3559constructorimpl10 = null;
                                                                                                                            }
                                                                                                                            method19 = (Method) objM3559constructorimpl10;
                                                                                                                        } else {
                                                                                                                            method19 = null;
                                                                                                                        }
                                                                                                                        Method method318 = method19;
                                                                                                                        FindMethod findMethod22 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher25 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher25, "com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimePreloadNextInvoke", null, false, 6, null);
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher25, "void", null, false, 6, null);
                                                                                                                        methodMatcher25.usingStrings("MicroMsg.AppBrandRuntimePreloadNextInvoke");
                                                                                                                        findMethod22.matcher(methodMatcher25);
                                                                                                                        Unit unit1111 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull3 = dexKitBridge.findMethod(findMethod22).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda10
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$64((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull3 != null) {
                                                                                                                            Result.Companion companion211 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook117 = this;
                                                                                                                            Method methodInstance115 = methodDataFirstOrNull3.getMethodInstance(cl);
                                                                                                                            methodInstance115.setAccessible(true);
                                                                                                                            objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance115);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl9)) {
                                                                                                                                objM3559constructorimpl9 = null;
                                                                                                                            }
                                                                                                                            method20 = (Method) objM3559constructorimpl9;
                                                                                                                        } else {
                                                                                                                            method20 = null;
                                                                                                                        }
                                                                                                                        Method method319 = method20;
                                                                                                                        FindMethod findMethod23 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher1110 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1110, "void", null, false, 6, null);
                                                                                                                        methodMatcher1110.usingStrings("try preloadWebView sWebViewInstance");
                                                                                                                        findMethod23.matcher(methodMatcher1110);
                                                                                                                        Unit unit1112 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull4 = dexKitBridge.findMethod(findMethod23).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda11
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$70((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull4 != null) {
                                                                                                                            Result.Companion companion119 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook118 = this;
                                                                                                                            Method methodInstance116 = methodDataFirstOrNull4.getMethodInstance(cl);
                                                                                                                            methodInstance116.setAccessible(true);
                                                                                                                            objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance116);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl8)) {
                                                                                                                                objM3559constructorimpl8 = null;
                                                                                                                            }
                                                                                                                            method21 = (Method) objM3559constructorimpl8;
                                                                                                                        } else {
                                                                                                                            method21 = null;
                                                                                                                        }
                                                                                                                        Method method3110 = method21;
                                                                                                                        FindMethod findMethod1110 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher1111 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1111, "boolean", null, false, 6, null);
                                                                                                                        methodMatcher1111.usingStrings("called preloadWebViewEnable:%s");
                                                                                                                        findMethod1110.matcher(methodMatcher1111);
                                                                                                                        Unit unit1113 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull5 = dexKitBridge.findMethod(findMethod1110).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda12
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$76((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull5 != null) {
                                                                                                                            Result.Companion companion1110 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook119 = this;
                                                                                                                            Method methodInstance117 = methodDataFirstOrNull5.getMethodInstance(cl);
                                                                                                                            methodInstance117.setAccessible(true);
                                                                                                                            objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance117);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl7)) {
                                                                                                                                objM3559constructorimpl7 = null;
                                                                                                                            }
                                                                                                                            method22 = (Method) objM3559constructorimpl7;
                                                                                                                        } else {
                                                                                                                            method22 = null;
                                                                                                                        }
                                                                                                                        Method method3111 = method22;
                                                                                                                        FindMethod findMethod1111 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher1112 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher1112, "com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore", null, false, 6, null);
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1112, "boolean", null, false, 6, null);
                                                                                                                        methodMatcher1112.usingStrings("isEnablePreloadStreamRefresh false then return");
                                                                                                                        findMethod1111.matcher(methodMatcher1112);
                                                                                                                        Unit unit218 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull6 = dexKitBridge.findMethod(findMethod1111).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda1
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$82((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull6 != null) {
                                                                                                                            Result.Companion companion1111 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook21 = this;
                                                                                                                            Method methodInstance118 = methodDataFirstOrNull6.getMethodInstance(cl);
                                                                                                                            methodInstance118.setAccessible(true);
                                                                                                                            objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance118);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl6)) {
                                                                                                                                objM3559constructorimpl6 = null;
                                                                                                                            }
                                                                                                                            method23 = (Method) objM3559constructorimpl6;
                                                                                                                        } else {
                                                                                                                            method23 = null;
                                                                                                                        }
                                                                                                                        Method method414 = method23;
                                                                                                                        FindMethod findMethod1112 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher1113 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1113, "void", null, false, 6, null);
                                                                                                                        methodMatcher1113.paramCount(0);
                                                                                                                        methodMatcher1113.usingStrings("Matrix.Tracer", "[onAlive] %s");
                                                                                                                        findMethod1112.matcher(methodMatcher1113);
                                                                                                                        Unit unit219 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull7 = dexKitBridge.findMethod(findMethod1112).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda2
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$88((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull7 != null) {
                                                                                                                            FindMethod findMethod1113 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher1114 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher1114, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1114, "void", null, false, 6, null);
                                                                                                                            methodMatcher1114.paramCount(0);
                                                                                                                            MethodMatcher methodMatcher1115 = new MethodMatcher();
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher1115, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.name$default(methodMatcher1115, methodDataFirstOrNull7.getName(), null, false, 6, null);
                                                                                                                            methodMatcher1114.addInvoke(methodMatcher1115);
                                                                                                                            findMethod1113.matcher(methodMatcher1114);
                                                                                                                            Unit unit2110 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull8 = dexKitBridge.findMethod(findMethod1113).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda3
                                                                                                                                @Override // kotlin.jvm.functions.Function1
                                                                                                                                public final Object invoke(Object obj2) {
                                                                                                                                    return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$92((MethodData) obj2));
                                                                                                                                }
                                                                                                                            });
                                                                                                                            if (methodDataFirstOrNull8 != null) {
                                                                                                                                Result.Companion companion1112 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook1110 = this;
                                                                                                                                Method methodInstance119 = methodDataFirstOrNull8.getMethodInstance(cl);
                                                                                                                                methodInstance119.setAccessible(true);
                                                                                                                                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance119);
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                                                                                                                                    objM3559constructorimpl = null;
                                                                                                                                }
                                                                                                                                method24 = (Method) objM3559constructorimpl;
                                                                                                                            } else {
                                                                                                                                method24 = null;
                                                                                                                            }
                                                                                                                            method25 = method24;
                                                                                                                        } else {
                                                                                                                            method25 = null;
                                                                                                                        }
                                                                                                                        FindMethod findMethod1114 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher1116 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1116, "void", null, false, 6, null);
                                                                                                                        methodMatcher1116.paramCount(1);
                                                                                                                        Method method415 = method25;
                                                                                                                        methodMatcher1116.usingStrings("Matrix.Plugin", "json error");
                                                                                                                        findMethod1114.matcher(methodMatcher1116);
                                                                                                                        Unit unit2111 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull9 = dexKitBridge.findMethod(findMethod1114).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda5
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$98((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull9 != null) {
                                                                                                                            Result.Companion companion1113 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook1111 = this;
                                                                                                                            Method methodInstance1110 = methodDataFirstOrNull9.getMethodInstance(cl);
                                                                                                                            methodInstance1110.setAccessible(true);
                                                                                                                            objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1110);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl5)) {
                                                                                                                                objM3559constructorimpl5 = null;
                                                                                                                            }
                                                                                                                            method26 = (Method) objM3559constructorimpl5;
                                                                                                                        } else {
                                                                                                                            method26 = null;
                                                                                                                        }
                                                                                                                        Method method416 = method26;
                                                                                                                        FindMethod findMethod1115 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher1117 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher1117, "com.tencent.matrix.traffic.TrafficPlugin", null, false, 6, null);
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1117, "void", null, false, 6, null);
                                                                                                                        methodMatcher1117.paramCount(0);
                                                                                                                        methodMatcher1117.usingStrings("TrafficPlugin", "start");
                                                                                                                        findMethod1115.matcher(methodMatcher1117);
                                                                                                                        Unit unit2112 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull10 = dexKitBridge.findMethod(findMethod1115).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda6
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$104((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull10 != null) {
                                                                                                                            Result.Companion companion1114 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook1112 = this;
                                                                                                                            Method methodInstance1111 = methodDataFirstOrNull10.getMethodInstance(cl);
                                                                                                                            methodInstance1111.setAccessible(true);
                                                                                                                            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1111);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
                                                                                                                                objM3559constructorimpl4 = null;
                                                                                                                            }
                                                                                                                            method27 = (Method) objM3559constructorimpl4;
                                                                                                                        } else {
                                                                                                                            method27 = null;
                                                                                                                        }
                                                                                                                        Method method417 = method27;
                                                                                                                        FindClass findClass7 = new FindClass();
                                                                                                                        ClassMatcher classMatcher7 = new ClassMatcher();
                                                                                                                        classMatcher7.usingEqStrings("MicroMsg.NetSceneSendMsg");
                                                                                                                        findClass7.matcher(classMatcher7);
                                                                                                                        Unit unit2113 = Unit.INSTANCE;
                                                                                                                        iterableFindClass2 = dexKitBridge.findClass(findClass7);
                                                                                                                        arrayList2 = new ArrayList();
                                                                                                                        for (ClassData classData2 : iterableFindClass2) {
                                                                                                                            Result.Companion companion1115 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook1113 = this;
                                                                                                                            iterable4 = iterableFindClass2;
                                                                                                                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData2.getInstance(cl));
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                                                                                                                                objM3559constructorimpl3 = null;
                                                                                                                            }
                                                                                                                            cls12 = (Class) objM3559constructorimpl3;
                                                                                                                            if (cls12 != null) {
                                                                                                                                arrayList2.add(cls12);
                                                                                                                            }
                                                                                                                            iterableFindClass2 = iterable4;
                                                                                                                        }
                                                                                                                        it4 = ((List) arrayList2).iterator();
                                                                                                                        do {
                                                                                                                            if (it4.hasNext()) {
                                                                                                                                next2 = null;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            next2 = it4.next();
                                                                                                                            if (findSendMsgCtor((Class) next2) != null) {
                                                                                                                                z4 = true;
                                                                                                                            } else {
                                                                                                                                z4 = false;
                                                                                                                            }
                                                                                                                        } while (!z4);
                                                                                                                        Object sendCls3 = next2;
                                                                                                                        cls4 = (Class) sendCls3;
                                                                                                                        if (cls4 != null) {
                                                                                                                            superclass = null;
                                                                                                                        } else {
                                                                                                                            superclass = null;
                                                                                                                        }
                                                                                                                        cls5 = superclass;
                                                                                                                        if (cls5 != null) {
                                                                                                                            cls6 = Integer.TYPE;
                                                                                                                            FindClass findClass8 = new FindClass();
                                                                                                                            ClassMatcher classMatcher8 = new ClassMatcher();
                                                                                                                            classMatcher8.usingEqStrings("MicroMsg.NetSceneQueue");
                                                                                                                            findClass8.matcher(classMatcher8);
                                                                                                                            Unit unit2114 = Unit.INSTANCE;
                                                                                                                            iterableFindClass3 = dexKitBridge.findClass(findClass8);
                                                                                                                            arrayList3 = new ArrayList();
                                                                                                                            for (ClassData classData3 : iterableFindClass3) {
                                                                                                                                Result.Companion companion1116 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                                WechatHook wechatHook1114 = this;
                                                                                                                                iterable3 = iterableFindClass3;
                                                                                                                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData3.getInstance(cl));
                                                                                                                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                                                                                                                    objM3559constructorimpl2 = null;
                                                                                                                                }
                                                                                                                                cls8 = (Class) objM3559constructorimpl2;
                                                                                                                                if (cls8 != null) {
                                                                                                                                    arrayList3.add(cls8);
                                                                                                                                }
                                                                                                                                iterableFindClass3 = iterable3;
                                                                                                                            }
                                                                                                                            iterable = (List) arrayList3;
                                                                                                                            i7 = 0;
                                                                                                                            it5 = iterable.iterator();
                                                                                                                            while (true) {
                                                                                                                                if (it5.hasNext()) {
                                                                                                                                    next3 = null;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                next3 = it5.next();
                                                                                                                                iterable2 = iterable;
                                                                                                                                Object[] declaredMethods4 = ((Class) next3).getDeclaredMethods();
                                                                                                                                i8 = i7;
                                                                                                                                Intrinsics.checkNotNullExpressionValue(declaredMethods4, "getDeclaredMethods(...)");
                                                                                                                                objArr2 = declaredMethods4;
                                                                                                                                length2 = objArr2.length;
                                                                                                                                i9 = 0;
                                                                                                                                while (true) {
                                                                                                                                    if (i9 < length2) {
                                                                                                                                        it6 = it5;
                                                                                                                                        z2 = false;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    method29 = (Method) objArr2[i9];
                                                                                                                                    i10 = i9;
                                                                                                                                    i11 = length2;
                                                                                                                                    if (Intrinsics.areEqual(method29.getReturnType(), Boolean.TYPE)) {
                                                                                                                                        it6 = it5;
                                                                                                                                        if (Arrays.equals(method29.getParameterTypes(), new Class[]{cls5, cls6})) {
                                                                                                                                        }
                                                                                                                                        if (z3) {
                                                                                                                                            z2 = true;
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        i9 = i10 + 1;
                                                                                                                                        length2 = i11;
                                                                                                                                        it5 = it6;
                                                                                                                                    } else {
                                                                                                                                        it6 = it5;
                                                                                                                                    }
                                                                                                                                    if (z3) {
                                                                                                                                        z2 = true;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    i9 = i10 + 1;
                                                                                                                                    length2 = i11;
                                                                                                                                    it5 = it6;
                                                                                                                                }
                                                                                                                                if (z2) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                iterable = iterable2;
                                                                                                                                i7 = i8;
                                                                                                                                it5 = it6;
                                                                                                                            }
                                                                                                                            queueCls = next3;
                                                                                                                            cls7 = (Class) queueCls;
                                                                                                                            if (cls7 != null) {
                                                                                                                                FindMethod findMethod1116 = new FindMethod();
                                                                                                                                MethodMatcher methodMatcher1118 = new MethodMatcher();
                                                                                                                                methodMatcher1118.returnType(cls7);
                                                                                                                                methodMatcher1118.paramCount(0);
                                                                                                                                method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                com.qq.xposedtest.KtShim.DexKit.modifiers$default(methodMatcher1118, 8, null, 2, null);
                                                                                                                                findMethod1116.matcher(methodMatcher1118);
                                                                                                                                Unit unit2115 = Unit.INSTANCE;
                                                                                                                                methodDataFirstOrNull11 = dexKitBridge.findMethod(findMethod1116).firstOrNull();
                                                                                                                                if (methodDataFirstOrNull11 != null) {
                                                                                                                                    methodInstance4 = null;
                                                                                                                                } else {
                                                                                                                                    methodInstance4 = null;
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                                methodInstance4 = null;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                            methodInstance4 = null;
                                                                                                                        }
                                                                                                                        Unit unit2116 = Unit.INSTANCE;
                                                                                                                        CloseableKt.closeFinally(dexKitBridgeCreate, null);
                                                                                                                        SenderHooks sender4 = buildSenderHooks((Class) sendCls3, (Class) queueCls, methodInstance4);
                                                                                                                        Method method418 = method9;
                                                                                                                        Method method419 = method4;
                                                                                                                        Method method4110 = method3;
                                                                                                                        SharedPreferences.Editor editorPutString7 = cache.edit().putString("insertMethod", cache.encodeMethod(method31)).putString("revokeHandler", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod8)).putString("setRevokeContent", cache.encodeMethod(method28)).putString("snsFilterMethod", cache.encodeMethod(method418)).putString("snsExec", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod)).putString(str4, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod2)).putString("snsUpdate", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod3)).putString("snsRawQuery", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod4)).putString(str9, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod5)).putString(str8, cache.encodeMethods(adQueryMethods3)).putString(str7, cache.encodeMethod(method419)).putString("sendPatMethod", cache.encodeMethod(method4110)).putString("voiceTransformMethod", cache.encodeMethod(method2)).putString("voiceEnterMethod", cache.encodeMethod(method8)).putString("chatBindMethod", cache.encodeMethod(method7)).putString("snsCopyStateMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod15)).putString("emojiDecodeMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod16)).putString("silkSetSpeedMethod", cache.encodeMethod(method6)).putString("silkStartPlayMethod", cache.encodeMethod(method33)).putString("voiceForwardPrepMethod", cache.encodeMethod(method12));
                                                                                                                        cls9 = (Class) uploadVoiceCls;
                                                                                                                        if (cls9 != null) {
                                                                                                                            name = cls9.getName();
                                                                                                                        } else {
                                                                                                                            name = null;
                                                                                                                        }
                                                                                                                        if (name == null) {
                                                                                                                            name = "";
                                                                                                                        }
                                                                                                                        SharedPreferences.Editor editorPutString8 = editorPutString7.putString("uploadVoiceCls", name).putString("sendTypingMethod", cache.encodeMethod(method13)).putString("chatMenuCreateMethod", cache.encodeMethod(method316)).putString("chatMenuClickMethod", cache.encodeMethod(method14)).putString("appBrandSplashAdMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod112)).putString("bizAdOpenMethod", cache.encodeMethod(method317)).putString("bizAdRecOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod113)).putString("bizAdOftenReadOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod26)).putString("bizAdNotifyFrameSetMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod27)).putString("bizAdNotifyServerInfoMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod28)).putString("appBrandTryPreloadMethod", cache.encodeMethod(method318)).putString("appBrandPreloadNextMethod", cache.encodeMethod(method319)).putString("webViewPreloadMethod", cache.encodeMethod(method3110)).putString("webViewPreloadEnableMethod", cache.encodeMethod(method3111)).putString("finderTabPreloadEnableMethod", cache.encodeMethod(method414)).putString("matrixTracerStartMethod", cache.encodeMethod(method415)).putString("matrixPluginReportMethod", cache.encodeMethod(method416)).putString("matrixTrafficStartMethod", cache.encodeMethod(method417));
                                                                                                                        cls10 = (Class) sendCls3;
                                                                                                                        if (cls10 != null) {
                                                                                                                            name2 = cls10.getName();
                                                                                                                        } else {
                                                                                                                            name2 = null;
                                                                                                                        }
                                                                                                                        if (name2 == null) {
                                                                                                                            name2 = "";
                                                                                                                        }
                                                                                                                        SharedPreferences.Editor editorPutString9 = editorPutString8.putString("sendMsgCls", name2);
                                                                                                                        cls11 = (Class) queueCls;
                                                                                                                        if (cls11 != null) {
                                                                                                                            name3 = cls11.getName();
                                                                                                                        } else {
                                                                                                                            name3 = null;
                                                                                                                        }
                                                                                                                        if (name3 == null) {
                                                                                                                            str5 = "";
                                                                                                                        } else {
                                                                                                                            str5 = name3;
                                                                                                                        }
                                                                                                                        editorPutString9.putString("queueCls", str5).putString("queueGetter", cache.encodeMethod(methodInstance4)).apply();
                                                                                                                        return new ResolvedWechatHooks(method31, methodResolveAllHooks$lambda$123$findFirstMethod8, method28, method418, methodResolveAllHooks$lambda$123$findFirstMethod, methodResolveAllHooks$lambda$123$findFirstMethod2, methodResolveAllHooks$lambda$123$findFirstMethod3, methodResolveAllHooks$lambda$123$findFirstMethod4, methodResolveAllHooks$lambda$123$findFirstMethod5, adQueryMethods3, method419, method4110, method2, method8, method7, methodResolveAllHooks$lambda$123$findFirstMethod15, methodResolveAllHooks$lambda$123$findFirstMethod16, method6, method33, method12, (Class) uploadVoiceCls, method13, method316, method14, methodResolveAllHooks$lambda$123$findFirstMethod112, method317, methodResolveAllHooks$lambda$123$findFirstMethod113, methodResolveAllHooks$lambda$123$findFirstMethod26, methodResolveAllHooks$lambda$123$findFirstMethod27, methodResolveAllHooks$lambda$123$findFirstMethod28, method318, method319, method3110, method3111, method414, method415, method416, method417, sender4);
                                                                                                                    }
                                                                                                                    declaringClass3 = methodResolveAllHooks$lambda$123$findFirstMethod7.getDeclaringClass();
                                                                                                                    if (declaringClass3 != null) {
                                                                                                                        cls2 = null;
                                                                                                                    } else {
                                                                                                                        cls2 = null;
                                                                                                                    }
                                                                                                                    cls3 = cls2;
                                                                                                                    if (cls3 != null) {
                                                                                                                        FindMethod findMethod1117 = new FindMethod();
                                                                                                                        method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                        method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                        findMethod1117.searchPackages("com.tencent.mm.ui.chatting.viewitems");
                                                                                                                        MethodMatcher methodMatcher1119 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher1119, "void", null, false, 6, null);
                                                                                                                        methodMatcher1119.paramTypes(null, "android.view.View", "android.view.ContextMenu$ContextMenuInfo");
                                                                                                                        findMethod1117.matcher(methodMatcher1119);
                                                                                                                        Unit unit1114 = Unit.INSTANCE;
                                                                                                                        i2 = 0;
                                                                                                                        it2 = SequencesKt.mapNotNull(SequencesKt.filter(CollectionsKt.asSequence(dexKitBridge.findMethod(findMethod1117)), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda4
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$44((MethodData) obj2));
                                                                                                                            }
                                                                                                                        }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda7
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return WechatHook.resolveAllHooks$lambda$123$lambda$46(WechatHook.this, cl, (MethodData) obj2);
                                                                                                                            }
                                                                                                                        }).iterator();
                                                                                                                        while (true) {
                                                                                                                            if (it2.hasNext()) {
                                                                                                                                next = null;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            next = it2.next();
                                                                                                                            method17 = (Method) next;
                                                                                                                            if (Modifier.isAbstract(method17.getModifiers())) {
                                                                                                                                i3 = i2;
                                                                                                                                Object[] declaredFields4 = method17.getDeclaringClass().getDeclaredFields();
                                                                                                                                it3 = it2;
                                                                                                                                Intrinsics.checkNotNullExpressionValue(declaredFields4, "getDeclaredFields(...)");
                                                                                                                                objArr = declaredFields4;
                                                                                                                                length = objArr.length;
                                                                                                                                i5 = 0;
                                                                                                                                while (true) {
                                                                                                                                    if (i5 < length) {
                                                                                                                                        z = false;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    i6 = i5;
                                                                                                                                    if (Intrinsics.areEqual(((Field) objArr[i5]).getType(), cls3)) {
                                                                                                                                        z = true;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    i5 = i6 + 1;
                                                                                                                                }
                                                                                                                                if (z) {
                                                                                                                                }
                                                                                                                                if (i4 != 0) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                it2 = it3;
                                                                                                                                i2 = i3;
                                                                                                                            } else {
                                                                                                                                i3 = i2;
                                                                                                                                it3 = it2;
                                                                                                                            }
                                                                                                                            if (i4 != 0) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            it2 = it3;
                                                                                                                            i2 = i3;
                                                                                                                        }
                                                                                                                        method15 = (Method) next;
                                                                                                                        if (method15 != null) {
                                                                                                                            method15.setAccessible(true);
                                                                                                                            Unit unit1115 = Unit.INSTANCE;
                                                                                                                        } else {
                                                                                                                            method15 = null;
                                                                                                                        }
                                                                                                                        method16 = method15;
                                                                                                                    } else {
                                                                                                                        method13 = methodResolveAllHooks$lambda$123$findFirstMethod6;
                                                                                                                        method14 = methodResolveAllHooks$lambda$123$findFirstMethod7;
                                                                                                                        method16 = null;
                                                                                                                    }
                                                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod114 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "showSplashAd, appId:%s, show:%s, errCode:%s");
                                                                                                                    FindMethod findMethod1118 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher26 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher26, "boolean", null, false, 6, null);
                                                                                                                    methodMatcher26.paramCount(0);
                                                                                                                    Method method3112 = method16;
                                                                                                                    methodMatcher26.usingStrings("MagicAdBrandServiceFeatureService", "openAdBrandServiceCard ");
                                                                                                                    findMethod1118.matcher(methodMatcher26);
                                                                                                                    Unit unit1116 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull = dexKitBridge.findMethod(findMethod1118).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda8
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$52((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull != null) {
                                                                                                                        Result.Companion companion1117 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook1115 = this;
                                                                                                                        Method methodInstance1112 = methodDataFirstOrNull.getMethodInstance(cl);
                                                                                                                        methodInstance1112.setAccessible(true);
                                                                                                                        objM3559constructorimpl11 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1112);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl11)) {
                                                                                                                            objM3559constructorimpl11 = null;
                                                                                                                        }
                                                                                                                        method18 = (Method) objM3559constructorimpl11;
                                                                                                                    } else {
                                                                                                                        method18 = null;
                                                                                                                    }
                                                                                                                    Method method3113 = method18;
                                                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod115 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdRecBrandServiceCard,");
                                                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod29 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdBrandServiceOftenReadCard,");
                                                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod210 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:");
                                                                                                                    Method methodResolveAllHooks$lambda$123$findFirstMethod211 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent feedsType:");
                                                                                                                    FindMethod findMethod1119 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher27 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher27, "void", null, false, 6, null);
                                                                                                                    methodMatcher27.usingStrings("MicroMsg.AppBrandProcessesManager", "tryPreloadNextTaskProcess serviceType[%s] scene[%s] hit interval limit");
                                                                                                                    findMethod1119.matcher(methodMatcher27);
                                                                                                                    Unit unit1117 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull2 = dexKitBridge.findMethod(findMethod1119).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda9
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$58((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull2 != null) {
                                                                                                                        Result.Companion companion212 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook1116 = this;
                                                                                                                        Method methodInstance1113 = methodDataFirstOrNull2.getMethodInstance(cl);
                                                                                                                        methodInstance1113.setAccessible(true);
                                                                                                                        objM3559constructorimpl10 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1113);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl10)) {
                                                                                                                            objM3559constructorimpl10 = null;
                                                                                                                        }
                                                                                                                        method19 = (Method) objM3559constructorimpl10;
                                                                                                                    } else {
                                                                                                                        method19 = null;
                                                                                                                    }
                                                                                                                    Method method3114 = method19;
                                                                                                                    FindMethod findMethod24 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher28 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher28, "com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimePreloadNextInvoke", null, false, 6, null);
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher28, "void", null, false, 6, null);
                                                                                                                    methodMatcher28.usingStrings("MicroMsg.AppBrandRuntimePreloadNextInvoke");
                                                                                                                    findMethod24.matcher(methodMatcher28);
                                                                                                                    Unit unit1118 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull3 = dexKitBridge.findMethod(findMethod24).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda10
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$64((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull3 != null) {
                                                                                                                        Result.Companion companion213 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook1117 = this;
                                                                                                                        Method methodInstance1114 = methodDataFirstOrNull3.getMethodInstance(cl);
                                                                                                                        methodInstance1114.setAccessible(true);
                                                                                                                        objM3559constructorimpl9 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1114);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl9)) {
                                                                                                                            objM3559constructorimpl9 = null;
                                                                                                                        }
                                                                                                                        method20 = (Method) objM3559constructorimpl9;
                                                                                                                    } else {
                                                                                                                        method20 = null;
                                                                                                                    }
                                                                                                                    Method method3115 = method20;
                                                                                                                    FindMethod findMethod25 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher11110 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11110, "void", null, false, 6, null);
                                                                                                                    methodMatcher11110.usingStrings("try preloadWebView sWebViewInstance");
                                                                                                                    findMethod25.matcher(methodMatcher11110);
                                                                                                                    Unit unit1119 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull4 = dexKitBridge.findMethod(findMethod25).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda11
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$70((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull4 != null) {
                                                                                                                        Result.Companion companion1118 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook1118 = this;
                                                                                                                        Method methodInstance1115 = methodDataFirstOrNull4.getMethodInstance(cl);
                                                                                                                        methodInstance1115.setAccessible(true);
                                                                                                                        objM3559constructorimpl8 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1115);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl8)) {
                                                                                                                            objM3559constructorimpl8 = null;
                                                                                                                        }
                                                                                                                        method21 = (Method) objM3559constructorimpl8;
                                                                                                                    } else {
                                                                                                                        method21 = null;
                                                                                                                    }
                                                                                                                    Method method3116 = method21;
                                                                                                                    FindMethod findMethod11110 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher11111 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11111, "boolean", null, false, 6, null);
                                                                                                                    methodMatcher11111.usingStrings("called preloadWebViewEnable:%s");
                                                                                                                    findMethod11110.matcher(methodMatcher11111);
                                                                                                                    Unit unit11110 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull5 = dexKitBridge.findMethod(findMethod11110).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda12
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$76((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull5 != null) {
                                                                                                                        Result.Companion companion1119 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook1119 = this;
                                                                                                                        Method methodInstance1116 = methodDataFirstOrNull5.getMethodInstance(cl);
                                                                                                                        methodInstance1116.setAccessible(true);
                                                                                                                        objM3559constructorimpl7 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1116);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl7)) {
                                                                                                                            objM3559constructorimpl7 = null;
                                                                                                                        }
                                                                                                                        method22 = (Method) objM3559constructorimpl7;
                                                                                                                    } else {
                                                                                                                        method22 = null;
                                                                                                                    }
                                                                                                                    Method method3117 = method22;
                                                                                                                    FindMethod findMethod11111 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher11112 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher11112, "com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore", null, false, 6, null);
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11112, "boolean", null, false, 6, null);
                                                                                                                    methodMatcher11112.usingStrings("isEnablePreloadStreamRefresh false then return");
                                                                                                                    findMethod11111.matcher(methodMatcher11112);
                                                                                                                    Unit unit2117 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull6 = dexKitBridge.findMethod(findMethod11111).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda1
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$82((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull6 != null) {
                                                                                                                        Result.Companion companion11110 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook22 = this;
                                                                                                                        Method methodInstance1117 = methodDataFirstOrNull6.getMethodInstance(cl);
                                                                                                                        methodInstance1117.setAccessible(true);
                                                                                                                        objM3559constructorimpl6 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1117);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl6)) {
                                                                                                                            objM3559constructorimpl6 = null;
                                                                                                                        }
                                                                                                                        method23 = (Method) objM3559constructorimpl6;
                                                                                                                    } else {
                                                                                                                        method23 = null;
                                                                                                                    }
                                                                                                                    Method method4111 = method23;
                                                                                                                    FindMethod findMethod11112 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher11113 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11113, "void", null, false, 6, null);
                                                                                                                    methodMatcher11113.paramCount(0);
                                                                                                                    methodMatcher11113.usingStrings("Matrix.Tracer", "[onAlive] %s");
                                                                                                                    findMethod11112.matcher(methodMatcher11113);
                                                                                                                    Unit unit2118 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull7 = dexKitBridge.findMethod(findMethod11112).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda2
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$88((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull7 != null) {
                                                                                                                        FindMethod findMethod11113 = new FindMethod();
                                                                                                                        MethodMatcher methodMatcher11114 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher11114, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11114, "void", null, false, 6, null);
                                                                                                                        methodMatcher11114.paramCount(0);
                                                                                                                        MethodMatcher methodMatcher11115 = new MethodMatcher();
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher11115, methodDataFirstOrNull7.getClassName(), null, false, 6, null);
                                                                                                                        com.qq.xposedtest.KtShim.DexKit.name$default(methodMatcher11115, methodDataFirstOrNull7.getName(), null, false, 6, null);
                                                                                                                        methodMatcher11114.addInvoke(methodMatcher11115);
                                                                                                                        findMethod11113.matcher(methodMatcher11114);
                                                                                                                        Unit unit2119 = Unit.INSTANCE;
                                                                                                                        methodDataFirstOrNull8 = dexKitBridge.findMethod(findMethod11113).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda3
                                                                                                                            @Override // kotlin.jvm.functions.Function1
                                                                                                                            public final Object invoke(Object obj2) {
                                                                                                                                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$92((MethodData) obj2));
                                                                                                                            }
                                                                                                                        });
                                                                                                                        if (methodDataFirstOrNull8 != null) {
                                                                                                                            Result.Companion companion11111 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook11110 = this;
                                                                                                                            Method methodInstance1118 = methodDataFirstOrNull8.getMethodInstance(cl);
                                                                                                                            methodInstance1118.setAccessible(true);
                                                                                                                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1118);
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                                                                                                                                objM3559constructorimpl = null;
                                                                                                                            }
                                                                                                                            method24 = (Method) objM3559constructorimpl;
                                                                                                                        } else {
                                                                                                                            method24 = null;
                                                                                                                        }
                                                                                                                        method25 = method24;
                                                                                                                    } else {
                                                                                                                        method25 = null;
                                                                                                                    }
                                                                                                                    FindMethod findMethod11114 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher11116 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11116, "void", null, false, 6, null);
                                                                                                                    methodMatcher11116.paramCount(1);
                                                                                                                    Method method4112 = method25;
                                                                                                                    methodMatcher11116.usingStrings("Matrix.Plugin", "json error");
                                                                                                                    findMethod11114.matcher(methodMatcher11116);
                                                                                                                    Unit unit21110 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull9 = dexKitBridge.findMethod(findMethod11114).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda5
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$98((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull9 != null) {
                                                                                                                        Result.Companion companion11112 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook11111 = this;
                                                                                                                        Method methodInstance1119 = methodDataFirstOrNull9.getMethodInstance(cl);
                                                                                                                        methodInstance1119.setAccessible(true);
                                                                                                                        objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance1119);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl5)) {
                                                                                                                            objM3559constructorimpl5 = null;
                                                                                                                        }
                                                                                                                        method26 = (Method) objM3559constructorimpl5;
                                                                                                                    } else {
                                                                                                                        method26 = null;
                                                                                                                    }
                                                                                                                    Method method4113 = method26;
                                                                                                                    FindMethod findMethod11115 = new FindMethod();
                                                                                                                    MethodMatcher methodMatcher11117 = new MethodMatcher();
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.declaredClass$default(methodMatcher11117, "com.tencent.matrix.traffic.TrafficPlugin", null, false, 6, null);
                                                                                                                    com.qq.xposedtest.KtShim.DexKit.returnType$default(methodMatcher11117, "void", null, false, 6, null);
                                                                                                                    methodMatcher11117.paramCount(0);
                                                                                                                    methodMatcher11117.usingStrings("TrafficPlugin", "start");
                                                                                                                    findMethod11115.matcher(methodMatcher11117);
                                                                                                                    Unit unit21111 = Unit.INSTANCE;
                                                                                                                    methodDataFirstOrNull10 = dexKitBridge.findMethod(findMethod11115).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda6
                                                                                                                        @Override // kotlin.jvm.functions.Function1
                                                                                                                        public final Object invoke(Object obj2) {
                                                                                                                            return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$lambda$104((MethodData) obj2));
                                                                                                                        }
                                                                                                                    });
                                                                                                                    if (methodDataFirstOrNull10 != null) {
                                                                                                                        Result.Companion companion11113 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook11112 = this;
                                                                                                                        Method methodInstance11110 = methodDataFirstOrNull10.getMethodInstance(cl);
                                                                                                                        methodInstance11110.setAccessible(true);
                                                                                                                        objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance11110);
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
                                                                                                                            objM3559constructorimpl4 = null;
                                                                                                                        }
                                                                                                                        method27 = (Method) objM3559constructorimpl4;
                                                                                                                    } else {
                                                                                                                        method27 = null;
                                                                                                                    }
                                                                                                                    Method method4114 = method27;
                                                                                                                    FindClass findClass9 = new FindClass();
                                                                                                                    ClassMatcher classMatcher9 = new ClassMatcher();
                                                                                                                    classMatcher9.usingEqStrings("MicroMsg.NetSceneSendMsg");
                                                                                                                    findClass9.matcher(classMatcher9);
                                                                                                                    Unit unit21112 = Unit.INSTANCE;
                                                                                                                    iterableFindClass2 = dexKitBridge.findClass(findClass9);
                                                                                                                    arrayList2 = new ArrayList();
                                                                                                                    for (ClassData classData2 : iterableFindClass2) {
                                                                                                                        Result.Companion companion11114 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                        WechatHook wechatHook11113 = this;
                                                                                                                        iterable4 = iterableFindClass2;
                                                                                                                        objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData2.getInstance(cl));
                                                                                                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                                                                                                                            objM3559constructorimpl3 = null;
                                                                                                                        }
                                                                                                                        cls12 = (Class) objM3559constructorimpl3;
                                                                                                                        if (cls12 != null) {
                                                                                                                            arrayList2.add(cls12);
                                                                                                                        }
                                                                                                                        iterableFindClass2 = iterable4;
                                                                                                                    }
                                                                                                                    it4 = ((List) arrayList2).iterator();
                                                                                                                    do {
                                                                                                                        if (it4.hasNext()) {
                                                                                                                            next2 = null;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        next2 = it4.next();
                                                                                                                        if (findSendMsgCtor((Class) next2) != null) {
                                                                                                                            z4 = true;
                                                                                                                        } else {
                                                                                                                            z4 = false;
                                                                                                                        }
                                                                                                                    } while (!z4);
                                                                                                                    Object sendCls4 = next2;
                                                                                                                    cls4 = (Class) sendCls4;
                                                                                                                    if (cls4 != null) {
                                                                                                                        superclass = null;
                                                                                                                    } else {
                                                                                                                        superclass = null;
                                                                                                                    }
                                                                                                                    cls5 = superclass;
                                                                                                                    if (cls5 != null) {
                                                                                                                        cls6 = Integer.TYPE;
                                                                                                                        FindClass findClass10 = new FindClass();
                                                                                                                        ClassMatcher classMatcher10 = new ClassMatcher();
                                                                                                                        classMatcher10.usingEqStrings("MicroMsg.NetSceneQueue");
                                                                                                                        findClass10.matcher(classMatcher10);
                                                                                                                        Unit unit21113 = Unit.INSTANCE;
                                                                                                                        iterableFindClass3 = dexKitBridge.findClass(findClass10);
                                                                                                                        arrayList3 = new ArrayList();
                                                                                                                        for (ClassData classData3 : iterableFindClass3) {
                                                                                                                            Result.Companion companion11115 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                            WechatHook wechatHook11114 = this;
                                                                                                                            iterable3 = iterableFindClass3;
                                                                                                                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData3.getInstance(cl));
                                                                                                                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                                                                                                                objM3559constructorimpl2 = null;
                                                                                                                            }
                                                                                                                            cls8 = (Class) objM3559constructorimpl2;
                                                                                                                            if (cls8 != null) {
                                                                                                                                arrayList3.add(cls8);
                                                                                                                            }
                                                                                                                            iterableFindClass3 = iterable3;
                                                                                                                        }
                                                                                                                        iterable = (List) arrayList3;
                                                                                                                        i7 = 0;
                                                                                                                        it5 = iterable.iterator();
                                                                                                                        while (true) {
                                                                                                                            if (it5.hasNext()) {
                                                                                                                                next3 = null;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            next3 = it5.next();
                                                                                                                            iterable2 = iterable;
                                                                                                                            Object[] declaredMethods5 = ((Class) next3).getDeclaredMethods();
                                                                                                                            i8 = i7;
                                                                                                                            Intrinsics.checkNotNullExpressionValue(declaredMethods5, "getDeclaredMethods(...)");
                                                                                                                            objArr2 = declaredMethods5;
                                                                                                                            length2 = objArr2.length;
                                                                                                                            i9 = 0;
                                                                                                                            while (true) {
                                                                                                                                if (i9 < length2) {
                                                                                                                                    it6 = it5;
                                                                                                                                    z2 = false;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                method29 = (Method) objArr2[i9];
                                                                                                                                i10 = i9;
                                                                                                                                i11 = length2;
                                                                                                                                if (Intrinsics.areEqual(method29.getReturnType(), Boolean.TYPE)) {
                                                                                                                                    it6 = it5;
                                                                                                                                    if (Arrays.equals(method29.getParameterTypes(), new Class[]{cls5, cls6})) {
                                                                                                                                    }
                                                                                                                                    if (z3) {
                                                                                                                                        z2 = true;
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    i9 = i10 + 1;
                                                                                                                                    length2 = i11;
                                                                                                                                    it5 = it6;
                                                                                                                                } else {
                                                                                                                                    it6 = it5;
                                                                                                                                }
                                                                                                                                if (z3) {
                                                                                                                                    z2 = true;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                i9 = i10 + 1;
                                                                                                                                length2 = i11;
                                                                                                                                it5 = it6;
                                                                                                                            }
                                                                                                                            if (z2) {
                                                                                                                                break;
                                                                                                                            }
                                                                                                                            iterable = iterable2;
                                                                                                                            i7 = i8;
                                                                                                                            it5 = it6;
                                                                                                                        }
                                                                                                                        queueCls = next3;
                                                                                                                        cls7 = (Class) queueCls;
                                                                                                                        if (cls7 != null) {
                                                                                                                            FindMethod findMethod11116 = new FindMethod();
                                                                                                                            MethodMatcher methodMatcher11118 = new MethodMatcher();
                                                                                                                            methodMatcher11118.returnType(cls7);
                                                                                                                            methodMatcher11118.paramCount(0);
                                                                                                                            method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                            com.qq.xposedtest.KtShim.DexKit.modifiers$default(methodMatcher11118, 8, null, 2, null);
                                                                                                                            findMethod11116.matcher(methodMatcher11118);
                                                                                                                            Unit unit21114 = Unit.INSTANCE;
                                                                                                                            methodDataFirstOrNull11 = dexKitBridge.findMethod(findMethod11116).firstOrNull();
                                                                                                                            if (methodDataFirstOrNull11 != null) {
                                                                                                                                methodInstance4 = null;
                                                                                                                            } else {
                                                                                                                                methodInstance4 = null;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                            methodInstance4 = null;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        method28 = methodResolveAllHooks$lambda$123$findFirstMethod9;
                                                                                                                        methodInstance4 = null;
                                                                                                                    }
                                                                                                                    Unit unit21115 = Unit.INSTANCE;
                                                                                                                    CloseableKt.closeFinally(dexKitBridgeCreate, null);
                                                                                                                    SenderHooks sender5 = buildSenderHooks((Class) sendCls4, (Class) queueCls, methodInstance4);
                                                                                                                    Method method4115 = method9;
                                                                                                                    Method method4116 = method4;
                                                                                                                    Method method4117 = method3;
                                                                                                                    SharedPreferences.Editor editorPutString10 = cache.edit().putString("insertMethod", cache.encodeMethod(method31)).putString("revokeHandler", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod8)).putString("setRevokeContent", cache.encodeMethod(method28)).putString("snsFilterMethod", cache.encodeMethod(method4115)).putString("snsExec", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod)).putString(str4, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod2)).putString("snsUpdate", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod3)).putString("snsRawQuery", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod4)).putString(str9, cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod5)).putString(str8, cache.encodeMethods(adQueryMethods3)).putString(str7, cache.encodeMethod(method4116)).putString("sendPatMethod", cache.encodeMethod(method4117)).putString("voiceTransformMethod", cache.encodeMethod(method2)).putString("voiceEnterMethod", cache.encodeMethod(method8)).putString("chatBindMethod", cache.encodeMethod(method7)).putString("snsCopyStateMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod15)).putString("emojiDecodeMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod16)).putString("silkSetSpeedMethod", cache.encodeMethod(method6)).putString("silkStartPlayMethod", cache.encodeMethod(method33)).putString("voiceForwardPrepMethod", cache.encodeMethod(method12));
                                                                                                                    cls9 = (Class) uploadVoiceCls;
                                                                                                                    if (cls9 != null) {
                                                                                                                        name = cls9.getName();
                                                                                                                    } else {
                                                                                                                        name = null;
                                                                                                                    }
                                                                                                                    if (name == null) {
                                                                                                                        name = "";
                                                                                                                    }
                                                                                                                    SharedPreferences.Editor editorPutString11 = editorPutString10.putString("uploadVoiceCls", name).putString("sendTypingMethod", cache.encodeMethod(method13)).putString("chatMenuCreateMethod", cache.encodeMethod(method3112)).putString("chatMenuClickMethod", cache.encodeMethod(method14)).putString("appBrandSplashAdMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod114)).putString("bizAdOpenMethod", cache.encodeMethod(method3113)).putString("bizAdRecOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod115)).putString("bizAdOftenReadOpenMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod29)).putString("bizAdNotifyFrameSetMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod210)).putString("bizAdNotifyServerInfoMethod", cache.encodeMethod(methodResolveAllHooks$lambda$123$findFirstMethod211)).putString("appBrandTryPreloadMethod", cache.encodeMethod(method3114)).putString("appBrandPreloadNextMethod", cache.encodeMethod(method3115)).putString("webViewPreloadMethod", cache.encodeMethod(method3116)).putString("webViewPreloadEnableMethod", cache.encodeMethod(method3117)).putString("finderTabPreloadEnableMethod", cache.encodeMethod(method4111)).putString("matrixTracerStartMethod", cache.encodeMethod(method4112)).putString("matrixPluginReportMethod", cache.encodeMethod(method4113)).putString("matrixTrafficStartMethod", cache.encodeMethod(method4114));
                                                                                                                    cls10 = (Class) sendCls4;
                                                                                                                    if (cls10 != null) {
                                                                                                                        name2 = cls10.getName();
                                                                                                                    } else {
                                                                                                                        name2 = null;
                                                                                                                    }
                                                                                                                    if (name2 == null) {
                                                                                                                        name2 = "";
                                                                                                                    }
                                                                                                                    SharedPreferences.Editor editorPutString12 = editorPutString11.putString("sendMsgCls", name2);
                                                                                                                    cls11 = (Class) queueCls;
                                                                                                                    if (cls11 != null) {
                                                                                                                        name3 = cls11.getName();
                                                                                                                    } else {
                                                                                                                        name3 = null;
                                                                                                                    }
                                                                                                                    if (name3 == null) {
                                                                                                                        str5 = "";
                                                                                                                    } else {
                                                                                                                        str5 = name3;
                                                                                                                    }
                                                                                                                    editorPutString12.putString("queueCls", str5).putString("queueGetter", cache.encodeMethod(methodInstance4)).apply();
                                                                                                                    return new ResolvedWechatHooks(method31, methodResolveAllHooks$lambda$123$findFirstMethod8, method28, method4115, methodResolveAllHooks$lambda$123$findFirstMethod, methodResolveAllHooks$lambda$123$findFirstMethod2, methodResolveAllHooks$lambda$123$findFirstMethod3, methodResolveAllHooks$lambda$123$findFirstMethod4, methodResolveAllHooks$lambda$123$findFirstMethod5, adQueryMethods3, method4116, method4117, method2, method8, method7, methodResolveAllHooks$lambda$123$findFirstMethod15, methodResolveAllHooks$lambda$123$findFirstMethod16, method6, method33, method12, (Class) uploadVoiceCls, method13, method3112, method14, methodResolveAllHooks$lambda$123$findFirstMethod114, method3113, methodResolveAllHooks$lambda$123$findFirstMethod115, methodResolveAllHooks$lambda$123$findFirstMethod29, methodResolveAllHooks$lambda$123$findFirstMethod210, methodResolveAllHooks$lambda$123$findFirstMethod211, method3114, method3115, method3116, method3117, method4111, method4112, method4113, method4114, sender5);
                                                                                                                } catch (Throwable ignored) {}
                                                                                                                ClassMatcher classMatcher2 = new ClassMatcher();
FindClass findClass2 = new FindClass();
classMatcher2.usingEqStrings("MicroMsg.NetSceneUploadVoice");
findClass2.matcher(classMatcher2);
Unit unit120 = Unit.INSTANCE;
iterableFindClass = dexKitBridge.findClass(findClass2);
arrayList = new ArrayList();
for (ClassData classData : iterableFindClass) {
                                                                                                                    Result.Companion companion32 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                                                                    WechatHook wechatHook23 = this;
                                                                                                                    iterable5 = iterableFindClass;
                                                                                                                    objM3559constructorimpl12 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(classData.getInstance(cl));
                                                                                                                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl12)) {
                                                                                                                        objM3559constructorimpl12 = null;
                                                                                                                    }
                                                                                                                    cls13 = (Class) objM3559constructorimpl12;
                                                                                                                    if (cls13 != null) {
                                                                                                                        arrayList.add(cls13);
                                                                                                                    }
                                                                                                                    iterableFindClass = iterable5;
                                                                                                                }
                                                                                                                i = 0;
                                                                                                                it = ((List) arrayList).iterator();
                                                                                                                while (true) {
                                                                                                                    if (it.hasNext()) {
                                                                                                                        obj = null;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    next4 = it.next();
                                                                                                                    i12 = i;
                                                                                                                    Object[] declaredConstructors3 = ((Class) next4).getDeclaredConstructors();
                                                                                                                    it7 = it;
                                                                                                                    Intrinsics.checkNotNullExpressionValue(declaredConstructors3, "getDeclaredConstructors(...)");
                                                                                                                    objArr3 = declaredConstructors3;
                                                                                                                    length3 = objArr3.length;
                                                                                                                    i13 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i13 < length3) {
                                                                                                                            obj = next4;
                                                                                                                            z5 = false;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        i14 = i13;
                                                                                                                        i15 = length3;
                                                                                                                        obj = next4;
                                                                                                                        if (Arrays.equals(((Constructor) objArr3[i13]).getParameterTypes(), new Class[]{String.class, Integer.TYPE})) {
                                                                                                                            z5 = true;
                                                                                                                            break;
                                                                                                                        }
                                                                                                                        i13 = i14 + 1;
                                                                                                                        length3 = i15;
                                                                                                                        next4 = obj;
                                                                                                                    }
                                                                                                                    if (z5) {
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    i = i12;
                                                                                                                    it = it7;
                                                                                                                }
                                                                                                                uploadVoiceCls = obj;
                                                                                                                methodResolveAllHooks$lambda$123$findFirstMethod6 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "sendTyping lastChatStatus:%s , chatStatus:%s");
                                                                                                            } catch (Throwable ignored) {}
                                                                                                            FindClass findClass11 = new FindClass();
                                                                                                            ClassMatcher classMatcher11 = new ClassMatcher();
                                                                                                        } catch (Throwable ignored) {}
                                                                                                        method11 = null;
                                                                                                        method12 = method11;
                                                                                                    } catch (Throwable ignored) {}
                                                                                                } catch (Throwable ignored) {}
                                                                                            } catch (Throwable ignored) {}
                                                                                        } catch (Throwable ignored) {}
                                                                                    } catch (Throwable ignored) {}
                                                                                } catch (Throwable ignored) {}
                                                                            } catch (Throwable ignored) {}
                                                                        } catch (Throwable ignored) {}
                                                                    } catch (Throwable ignored) {}
                                                                } catch (Throwable ignored) {}
                                                            } catch (Throwable ignored) {}
                                                            throw th;
                                                        } catch (Throwable th101) {
                                                            CloseableKt.closeFinally(dexKitBridgeCreate, th);
                                                            throw th101;
                                                        }
                                                    } catch (Throwable ignored) {}
                                                    findMethod = new FindMethod();
                                                } catch (Throwable ignored) {}
                                                methodResolveAllHooks$lambda$123$findFirstMethod5 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "insert ad, skXml %s, adXml %s, snsXml %s");
                                            } catch (Throwable ignored) {}
                                            methodResolveAllHooks$lambda$123$findFirstMethod4 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "rawQuery", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
                                        } catch (Throwable ignored) {}
                                        methodResolveAllHooks$lambda$123$findFirstMethod3 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "update", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
                                    } catch (Throwable ignored) {}
                                    methodResolveAllHooks$lambda$123$findFirstMethod2 = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "delete", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
                                } catch (Throwable ignored) {}
                                methodResolveAllHooks$lambda$123$findFirstMethod = resolveAllHooks$lambda$123$findFirstMethod(dexKitBridge, this, cl, "execSQL", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
                            } catch (Throwable ignored) {}
                        } catch (Throwable ignored) {}
                    } catch (Throwable ignored) {}
                } catch (Throwable ignored) {}
            } catch (Throwable ignored) {}
        } catch (Throwable ignored) {}
        return null;
    }

    private static final Method resolveAllHooks$lambda$123$findFirstMethod(DexKitBridge $bridge, WechatHook this$0, ClassLoader $cl, String... strings) {
        Object objM3559constructorimpl = null;
        FindMethod findMethod = new FindMethod();
        MethodMatcher methodMatcher = new MethodMatcher();
        methodMatcher.usingStrings((String[]) Arrays.copyOf(strings, strings.length));
        findMethod.matcher(methodMatcher);
        MethodData methodDataFirstOrNull = $bridge.findMethod(findMethod).firstOrNull(new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WechatHook.resolveAllHooks$lambda$123$findFirstMethod$lambda$8((MethodData) obj));
            }
        });
        if (methodDataFirstOrNull == null) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Method methodInstance = methodDataFirstOrNull.getMethodInstance($cl);
            methodInstance.setAccessible(true);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(methodInstance);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (Method) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$findFirstMethod$lambda$8(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$44(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method resolveAllHooks$lambda$123$lambda$46(WechatHook this$0, ClassLoader $cl, MethodData it) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(it.getMethodInstance($cl));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        return (Method) objM3559constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$52(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$58(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$64(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$70(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$76(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$82(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$88(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$92(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$98(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean resolveAllHooks$lambda$123$lambda$104(MethodData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.isConstructor();
    }

    private final Constructor<?> findSendMsgCtor(Class<?> c) {
        Class i = Integer.TYPE;
        Constructor<?> constructorFindSendMsgCtor$ctorOf = findSendMsgCtor$ctorOf(c, String.class, String.class, i, i, Object.class, String.class);
        if (constructorFindSendMsgCtor$ctorOf == null && (constructorFindSendMsgCtor$ctorOf = findSendMsgCtor$ctorOf(c, String.class, String.class, i, i, Object.class)) == null) {
            constructorFindSendMsgCtor$ctorOf = findSendMsgCtor$ctorOf(c, String.class, String.class, i);
        }
        if (constructorFindSendMsgCtor$ctorOf == null) {
            return null;
        }
        constructorFindSendMsgCtor$ctorOf.setAccessible(true);
        return constructorFindSendMsgCtor$ctorOf;
    }

    private static final Constructor<?> findSendMsgCtor$ctorOf(Class<?> cls, Class<?>... clsArr) {
        Object obj = null;
        Object[] declaredConstructors = cls.getDeclaredConstructors();
        Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
        Object[] objArr = declaredConstructors;
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            obj = objArr[i];
            if (Arrays.equals(((Constructor) obj).getParameterTypes(), clsArr)) {
                return (Constructor) obj;
            }
        }
        obj = null;
        return (Constructor) obj;
    }

    private final SenderHooks buildSenderHooks(Class<?> sendCls, Class<?> queueCls, Method queueGetter) {
        Method doScene = null;
        Object obj = null;
        Object obj2 = null;
        Class<?> superclass = null;
        Constructor<?> constructorFindSendMsgCtor = sendCls != null ? findSendMsgCtor(sendCls) : null;
        Class<?> cls = (sendCls == null || (superclass = sendCls.getSuperclass()) == null || Intrinsics.areEqual(superclass, Object.class)) ? null : superclass;
        Class intType = Integer.TYPE;
        if (queueCls == null || cls == null) {
            doScene = null;
        } else {
            Object[] declaredMethods = queueCls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            Object[] objArr = declaredMethods;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                Method method = (Method) obj;
                if (Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE) && Arrays.equals(method.getParameterTypes(), new Class[]{cls, intType})) {
                    break;
                }
                i++;
            }
            Method method2 = (Method) obj;
            if (method2 == null) {
                Object[] declaredMethods2 = queueCls.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods2, "getDeclaredMethods(...)");
                Object[] objArr2 = declaredMethods2;
                int length2 = objArr2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = objArr2[i2];
                    Method method3 = (Method) obj2;
                    if (Intrinsics.areEqual(method3.getReturnType(), Boolean.TYPE) && Arrays.equals(method3.getParameterTypes(), new Class[]{cls})) {
                        break;
                    }
                    i2++;
                }
                method2 = (Method) obj2;
            }
            if (method2 != null) {
                method2.setAccessible(true);
                doScene = method2;
            } else {
                doScene = null;
            }
        }
        return new SenderHooks(constructorFindSendMsgCtor, doScene, queueCls, cls, queueGetter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:85:0x01da  */
    public final void installAntiRevoke(ClassLoader cl, ResolvedWechatHooks hooks) {
        char c = 0;
        char c2 = 0;
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Method declaredMethod = null;
        Method updateMethod = null;
        Object obj = null;
        Class<?> declaringClass = null;
        Class<?> declaringClass2 = null;
        Class<?> declaringClass3 = null;
        Method insertMethod = hooks.getInsertMethod();
        Method revokeHandler = hooks.getRevokeHandler();
        Method setRevokeContent = hooks.getSetRevokeContent();
        logI("定位 insert=" + ((insertMethod == null || (declaringClass3 = insertMethod.getDeclaringClass()) == null) ? null : declaringClass3.getName()) + "." + (insertMethod != null ? insertMethod.getName() : null) + " doRevokeMsg=" + ((revokeHandler == null || (declaringClass2 = revokeHandler.getDeclaringClass()) == null) ? null : declaringClass2.getName()) + "." + (revokeHandler != null ? revokeHandler.getName() : null) + " setRevokeContent=" + ((setRevokeContent == null || (declaringClass = setRevokeContent.getDeclaringClass()) == null) ? null : declaringClass.getName()) + "." + (setRevokeContent != null ? setRevokeContent.getName() : null));
        this.insertMethodRef = insertMethod;
        this.setRevokeContentRef = setRevokeContent;
        if (insertMethod != null) {
            XposedBridge.hookMethod(insertMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook$installAntiRevoke$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatHook.this.storageInstance == null) {
                        WechatHook.this.storageInstance = param.thisObject;
                    }
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object msg = ArraysKt.getOrNull(args, 0);
                    if (msg == null) {
                    }
                    Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_isSend");
                    Integer num = fieldValue instanceof Integer ? (Integer) fieldValue : null;
                    int isSend = num != null ? num.intValue() : 0;
                    if (isSend != 0) {
                        return;
                    }
                    Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_talker");
                    String str = fieldValue2 instanceof String ? (String) fieldValue2 : null;
                    if (str == null) {
                        return;
                    }
                    String talker = str;
                    if (talker.length() == 0) {
                        return;
                    }
                    Object fieldValue3 = WechatReflect.INSTANCE.getFieldValue(msg, "field_type");
                    Integer num2 = fieldValue3 instanceof Integer ? (Integer) fieldValue3 : null;
                    int type = num2 != null ? num2.intValue() : 1;
                    switch (type) {
                        case 10000:
                        case 268445456:
                            break;
                        default:
                            Object fieldValue4 = WechatReflect.INSTANCE.getFieldValue(msg, "field_content");
                            String string = fieldValue4 != null ? fieldValue4.toString() : null;
                            if (string == null) {
                                string = "";
                            }
                            String content = string;
                            Object fieldValue5 = WechatReflect.INSTANCE.getFieldValue(msg, "field_createTime");
                            Long l = fieldValue5 instanceof Long ? (Long) fieldValue5 : null;
                            long createTime = l != null ? l.longValue() : System.currentTimeMillis();
                            Object fieldValue6 = WechatReflect.INSTANCE.getFieldValue(msg, "field_msgSvrId");
                            Long l2 = fieldValue6 instanceof Long ? (Long) fieldValue6 : null;
                            long svrId = l2 != null ? l2.longValue() : 0L;
                            MsgSnapshot snap = new MsgSnapshot(talker, type, content, createTime);
                            if (svrId > 0) {
                                WechatHook.this.snapshotBySvrId.put(Long.valueOf(svrId), snap);
                            }
                            WechatHook.this.lastRecvByTalker.put(talker, snap);
                            break;
                    }
                }
            });
        }
        char c3 = 2;
        if (revokeHandler != null) {
            XposedBridge.hookMethod(revokeHandler, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installAntiRevoke.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) throws IOException {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    String talker = orNull instanceof String ? (String) orNull : null;
                    if (talker == null) {
                        return;
                    }
                    Object[] args2 = param.args;
                    Intrinsics.checkNotNullExpressionValue(args2, "args");
                    Object orNull2 = ArraysKt.getOrNull(args2, 1);
                    Number number = orNull2 instanceof Number ? (Number) orNull2 : null;
                    long xmlSrvMsgId = number != null ? number.longValue() : 0L;
                    Object[] args3 = param.args;
                    Intrinsics.checkNotNullExpressionValue(args3, "args");
                    Object orNull3 = ArraysKt.getOrNull(args3, 3);
                    String replaceMsg = orNull3 instanceof String ? (String) orNull3 : null;
                    if (replaceMsg == null) {
                        return;
                    }
                    WechatHook.this.logI("doRevokeMsg talker=" + talker + " xmlSrvMsgId=" + xmlSrvMsgId + " replacemsg=" + replaceMsg);
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) replaceMsg, (CharSequence) "你撤回了一条消息", false, 2, (Object) null)) {
                        return;
                    }
                    WechatHook.this.logI("已阻止他人撤回(doRevokeMsg 上游拦截) svrId=" + xmlSrvMsgId);
                    param.setResult((Object) null);
                    WechatHook.this.insertRevokeNotice(talker, xmlSrvMsgId, replaceMsg);
                }
            });
        } else {
            logE$default(this, "未找到 doRevokeMsg", null, 2, null);
        }
        if (setRevokeContent != null) {
            XposedBridge.hookMethod(setRevokeContent, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installAntiRevoke.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Log.w("hxd111", "[诊断] setRevokeContent content=" + ArraysKt.getOrNull(args, 0) + " 调用栈↓", new Throwable());
                }
            });
        }
        char c4 = 0;
        if (insertMethod != null) {
            Class<?> declaringClass4 = insertMethod.getDeclaringClass();
            Class<?>[] parameterTypes = insertMethod.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            Class msgClass = (Class) ArraysKt.getOrNull(parameterTypes, 0);
            if (msgClass != null) {
                Object[] declaredMethods = declaringClass4.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                Object[] objArr = declaredMethods;
                int length = objArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        c = c3;
                        c2 = c4;
                        obj = null;
                        break;
                    }
                    obj = objArr[i];
                    Method method = (Method) obj;
                    c = c3;
                    c2 = c4;
                    if (((Intrinsics.areEqual(method.getReturnType(), Integer.TYPE) && method.getParameterTypes().length == 3 && Intrinsics.areEqual(method.getParameterTypes()[c2], Long.TYPE) && Intrinsics.areEqual(method.getParameterTypes()[1], msgClass) && Intrinsics.areEqual(method.getParameterTypes()[c], Boolean.TYPE)) ? (char) 1 : c2) != 0) {
                        break;
                    }
                    i++;
                    c3 = c;
                    c4 = c2;
                }
                updateMethod = (Method) obj;
                if (updateMethod != null) {
                    updateMethod.setAccessible(true);
                } else {
                    updateMethod = null;
                }
            } else {
                c = 2;
                c2 = 0;
                updateMethod = null;
            }
            if (updateMethod != null) {
                XposedBridge.hookMethod(updateMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installAntiRevoke.4
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Object fieldValue = null;
                        String content = null;
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object[] args = param.args;
                        Intrinsics.checkNotNullExpressionValue(args, "args");
                        Object msgInfo = ArraysKt.getOrNull(args, 1);
                        if (msgInfo == null || (fieldValue = WechatReflect.INSTANCE.getFieldValue(msgInfo, "field_content")) == null || (content = fieldValue.toString()) == null || !com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) content, (CharSequence) "撤回了一条消息", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) content, (CharSequence) "你撤回了一条消息", false, 2, (Object) null)) {
                            return;
                        }
                        WechatHook wechatHook = WechatHook.this;
                        Object[] args2 = param.args;
                        Intrinsics.checkNotNullExpressionValue(args2, "args");
                        wechatHook.logI("已阻止他人撤回(update, 公众号) msgId=" + ArraysKt.getOrNull(args2, 0));
                        param.setResult(1);
                    }
                });
            }
        } else {
            c = 2;
            c2 = 0;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatHook wechatHook = WechatHook.this;
            try {
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.tencent.wcdb.database.SQLiteDatabase"));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable ignored) {}
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Class sqliteClass = (Class) objM3559constructorimpl;
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatHook wechatHook2 = WechatHook.this;
            if (sqliteClass != null) {
                Class<?>[] clsArr = new Class[3];
                clsArr[c2] = String.class;
                clsArr[1] = String.class;
                clsArr[c] = String[].class;
                declaredMethod = sqliteClass.getDeclaredMethod("delete", clsArr);
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                } else {
                    declaredMethod = null;
                }
            } else {
                declaredMethod = null;
            }
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(declaredMethod);
        } catch (Throwable th3) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = null;
        }
        Method method2 = (Method) objM3559constructorimpl2;
        if (method2 != null) {
            XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook$installAntiRevoke$6$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String table = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj2 = param.args[0];
                    if (obj2 == null || (table = obj2.toString()) == null) {
                        return;
                    }
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) table, (CharSequence) "ImgInfo2", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) table, (CharSequence) "voiceinfo", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) table, (CharSequence) "videoinfo2", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) table, (CharSequence) "WxFileIndex2", false, 2, (Object) null)) {
                        param.setResult(1);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installAntiMomentsRevoke(ClassLoader cl, ResolvedWechatHooks hooks) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        Method method = null;
        Method fm = hooks.getSnsFilterMethod();
        if (fm == null) {
            logE$default(this, "朋友圈防删除：所有锚点都没命中(新补丁改了实现，需要新补丁反编译)", null, 2, null);
        } else {
            XposedBridge.hookMethod(fm, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installAntiMomentsRevoke.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    WechatHook.this.logI("已拦截朋友圈删除(updateFilterTimeLine)");
                    param.setResult((Object) null);
                }
            });
        }
        Method snsExec = hooks.getSnsExec();
        String name = snsExec != null ? snsExec.getName() : null;
        Method snsDelete = hooks.getSnsDelete();
        String name2 = snsDelete != null ? snsDelete.getName() : null;
        Method snsUpdate = hooks.getSnsUpdate();
        String name3 = snsUpdate != null ? snsUpdate.getName() : null;
        Method snsRawQuery = hooks.getSnsRawQuery();
        logI("朋友圈层: exec=" + name + " delete=" + name2 + " update=" + name3 + " rawQuery=" + (snsRawQuery != null ? snsRawQuery.getName() : null));
        Method snsExec2 = hooks.getSnsExec();
        if (snsExec2 != null) {
            XposedBridge.hookMethod(snsExec2, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook$installAntiMomentsRevoke$2$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String sql = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 1);
                    if (orNull != null && (sql = orNull.toString()) != null && com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) sql, (CharSequence) "sourceType = sourceType & -3", false, 2, (Object) null)) {
                        WechatHook.this.logI("已拦截朋友圈隐藏(execSQL)");
                        param.setResult(true);
                    }
                }
            });
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatHook wechatHook = WechatHook.this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("com.tencent.mm.protocal.protobuf.TimeLineObject"));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        final Class tloClass = (Class) objM3559constructorimpl;
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatHook wechatHook2 = WechatHook.this;
            if (tloClass == null) {
                method = null;
            } else {
                method = tloClass.getMethod("parseFrom", byte[].class);
            }
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = null;
        }
        final Method parseFromM = (Method) objM3559constructorimpl2;
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatHook wechatHook3 = WechatHook.this;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(tloClass != null ? tloClass.getMethod("toByteArray", new Class[0]) : null);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        final Method toByteArrayM = (Method) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3) ? null : objM3559constructorimpl3);
        logI("朋友圈标记: TimeLineObject=" + (tloClass != null) + " parseFrom=" + (parseFromM != null) + " toByteArray=" + (toByteArrayM != null));
        Method snsUpdate2 = hooks.getSnsUpdate();
        if (snsUpdate2 != null) {
            XposedBridge.hookMethod(snsUpdate2, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook$installAntiMomentsRevoke$3$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Integer asInteger = null;
                    Object objM3559constructorimpl4 = null;
                    String string = null;
                    Object obj = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    if (Intrinsics.areEqual(orNull != null ? orNull.toString() : null, "SnsInfo")) {
                        Object[] args2 = param.args;
                        Intrinsics.checkNotNullExpressionValue(args2, "args");
                        Object orNull2 = ArraysKt.getOrNull(args2, 1);
                        ContentValues cv = orNull2 instanceof ContentValues ? (ContentValues) orNull2 : null;
                        if (cv == null || (asInteger = cv.getAsInteger("sourceType")) == null || asInteger.intValue() != 0) {
                            return;
                        }
                        cv.put("sourceType", (Integer) 2);
                        if (tloClass != null && parseFromM != null && toByteArrayM != null) {
                            Method method2 = parseFromM;
                            Class<?> cls = tloClass;
                            Method method3 = toByteArrayM;
                            try {
                                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                Object obj2 = cv.get("content");
                                byte[] bArr = obj2 instanceof byte[] ? (byte[]) obj2 : null;
                                if (bArr != null) {
                                    Object objInvoke = method2.invoke(cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]), bArr);
                                    Field field = objInvoke != null ? WechatReflect.INSTANCE.getField(objInvoke.getClass(), "ContentDesc") : null;
                                    if (field == null || (obj = field.get(objInvoke)) == null || (string = obj.toString()) == null) {
                                        string = "";
                                    }
                                    if (!com.qq.xposedtest.KtShim.Strings.startsWith$default(string, "(已删除)", false, 2, (Object) null)) {
                                        if (field != null) {
                                            field.set(objInvoke, "(已删除)" + string);
                                        }
                                        Object objInvoke2 = method3.invoke(objInvoke, new Object[0]);
                                        Intrinsics.checkNotNull(objInvoke2, "null cannot be cast to non-null type kotlin.ByteArray");
                                        cv.put("content", (byte[]) objInvoke2);
                                    }
                                }
                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th4) {
                                Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                            }
                            WechatHook wechatHook4 = WechatHook.this;
                            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                            if (thM3562exceptionOrNullimpl != null) {
                                wechatHook4.logE("朋友圈加(已删除)标记失败", thM3562exceptionOrNullimpl);
                            }
                        }
                        WechatHook.this.logI("已拦截朋友圈删除(sourceType 0→2, 已加标记) snsId=" + cv.getAsLong("snsId"));
                    }
                }
            });
        }
        Method snsDelete2 = hooks.getSnsDelete();
        if (snsDelete2 != null) {
            XposedBridge.hookMethod(snsDelete2, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook$installAntiMomentsRevoke$4$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    String table = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    if (orNull == null || (table = orNull.toString()) == null || !Intrinsics.areEqual(table, "SnsInfo")) {
                        return;
                    }
                    Object[] args2 = param.args;
                    Intrinsics.checkNotNullExpressionValue(args2, "args");
                    Object orNull2 = ArraysKt.getOrNull(args2, 1);
                    Object[] args3 = param.args;
                    Intrinsics.checkNotNullExpressionValue(args3, "args");
                    Object orNull3 = ArraysKt.getOrNull(args3, 2);
                    Object[] objArr = orNull3 instanceof Object[] ? (Object[]) orNull3 : null;
                    Log.w("hxd111", "[SNS-delete] where=" + orNull2 + " args=" + (objArr != null ? com.qq.xposedtest.KtShim.Arrays.joinToString$default(objArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null) : null));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installNoMomentsAd(ResolvedWechatHooks hooks) {
        Method m = hooks.getInsertAd();
        if (m == null) {
            logE$default(this, "朋友圈广告：未命中 insertAd 锚点", null, 2, null);
        } else {
            logI("朋友圈广告: 命中 insertAd → " + m.getDeclaringClass().getName() + "." + m.getName());
            XposedBridge.hookMethod(m, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installNoMomentsAd.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    List list = orNull instanceof List ? (List) orNull : null;
                    int n = list != null ? list.size() : -1;
                    WechatHook.this.logI("已拦截朋友圈广告插入(AdOpStorageLogic.insertAd, adList=" + n + " 条)");
                    param.setResult((Object) null);
                }
            });
        }
        if (hooks.getAdQueryMethods().isEmpty()) {
            logE$default(this, "朋友圈广告：未命中 getAdInTime 锚点", null, 2, null);
        }
        for (final Method q : hooks.getAdQueryMethods()) {
            logI("朋友圈广告: 命中广告查询 → " + q.getDeclaringClass().getName() + "." + q.getName());
            XposedBridge.hookMethod(q, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installNoMomentsAd.2
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object objM3559constructorimpl = null;
                    Object objM3559constructorimpl2 = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object result = param.getResult();
                    Cursor orig = result instanceof Cursor ? (Cursor) result : null;
                    if (orig == null) {
                        return;
                    }
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(orig.getCount()));
                    } catch (Throwable th) {
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                        objM3559constructorimpl = -1;
                    }
                    int n = ((Number) objM3559constructorimpl).intValue();
                    if (n == 0) {
                        return;
                    }
                    try {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(orig.getColumnNames());
                    } catch (Throwable th2) {
                        Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                    }
                    String[] cols = (String[]) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? null : objM3559constructorimpl2);
                    if (cols == null) {
                        cols = new String[]{"rowid"};
                    }
                    try {
                        Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        orig.close();
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                    }
                    param.setResult(new MatrixCursor(cols));
                    WechatHook.this.logI("已清空朋友圈广告查询(" + q.getName() + ", 原 " + n + " 条 → 0)");
                }
            });
        }
        Method rq = hooks.getSnsRawQuery();
        if (rq == null) {
            logE$default(this, "朋友圈广告：未命中 SnsSqliteDB.rawQuery，主时间线 SQL 无法过滤", null, 2, null);
        } else {
            logI("朋友圈广告: 命中 rawQuery → " + rq.getDeclaringClass().getName() + "." + rq.getName());
            XposedBridge.hookMethod(rq, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatHook.installNoMomentsAd.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    String str = orNull instanceof String ? (String) orNull : null;
                    if (str == null) {
                        return;
                    }
                    String sql = str;
                    boolean changed = false;
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) sql, (CharSequence) "from AdSnsInfo where ", false, 2, (Object) null) && !com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) sql, (CharSequence) "where 1=0", false, 2, (Object) null)) {
                        sql = com.qq.xposedtest.KtShim.Strings.replace$default(sql, "from AdSnsInfo where ", "from AdSnsInfo where 1=0 and ", false, 4, (Object) null);
                        changed = true;
                    }
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) sql, (CharSequence) "(sourceType & 2 != 0 )", false, 2, (Object) null) && !com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) sql, (CharSequence) "sourceType & 32", false, 2, (Object) null)) {
                        sql = com.qq.xposedtest.KtShim.Strings.replace$default(sql, "(sourceType & 2 != 0 )", "(sourceType & 2 != 0 ) AND (sourceType & 32 = 0 )", false, 4, (Object) null);
                        changed = true;
                    }
                    if (changed) {
                        param.args[0] = sql;
                        WechatHook.this.logI("已过滤朋友圈广告行(废掉 AdSnsInfo UNION 段 + sourceType&32)");
                    }
                }
            });
        }
        Method pl = hooks.getFeedPageList();
        if (pl == null) {
            logE$default(this, "朋友圈广告：未命中 getPageList，improve feed 无法过滤", null, 2, null);
            return;
        }
        logI("朋友圈广告: 命中 feed 数据源 → " + pl.getDeclaringClass().getName() + "." + pl.getName());
        XposedBridge.hookMethod(pl, new AnonymousClass4());
    }

    /* JADX INFO: renamed from: com.qq.xposedtest.wechat.WechatHook$installNoMomentsAd$4, reason: invalid class name */
    /* JADX INFO: compiled from: WechatHook.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatHook$installNoMomentsAd$4", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class AnonymousClass4 extends XC_MethodHook {
        AnonymousClass4() {
        }

        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
            Object objM3559constructorimpl = null;
            Intrinsics.checkNotNullParameter(param, "param");
            Object result = param.getResult();
            List list = result instanceof List ? (List) result : null;
            if (list == null || list.isEmpty()) {
                return;
            }
            int before = list.size();
            if (TypeIntrinsics.isMutableList(list)) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(CollectionsKt.removeAll(TypeIntrinsics.asMutableList(list), new Function1() { // from class: com.qq.xposedtest.wechat.WechatHook$installNoMomentsAd$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(WechatHook.AnonymousClass4.afterHookedMethod$isAdItem(WechatHook.AnonymousClass4.this, obj));
                        }
                    })));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                boolean ok = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(objM3559constructorimpl);
                if (ok) {
                    int removed = before - list.size();
                    if (removed > 0) {
                        WechatHook.this.logI("已拦截朋友圈广告(getPageList 删 " + removed + " 条)");
                        return;
                    }
                    return;
                }
            }
            Collection arrayList = new ArrayList();
            for (Object obj : list) {
                if (!afterHookedMethod$isAdItem(this, obj)) {
                    arrayList.add(obj);
                }
            }
            List filtered = (List) arrayList;
            if (before - filtered.size() > 0) {
                param.setResult(new ArrayList(filtered));
                WechatHook.this.logI("已拦截朋友圈广告(getPageList 重建, 删 " + (before - filtered.size()) + " 条)");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean afterHookedMethod$isAdItem(AnonymousClass4 this$0, Object item) {
            Method isAdM = null;
            Object objM3559constructorimpl = null;
            if (item == null || (isAdM = WechatReflect.INSTANCE.getNoArgMethod(item.getClass(), "isAd")) == null) {
                return false;
            }
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(isAdM.invoke(item, new Object[0]));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            return Intrinsics.areEqual((Object) (objM3559constructorimpl instanceof Boolean ? (Boolean) objM3559constructorimpl : null), (Object) true);
        }
    }

    private final MsgSnapshot findRevokedOriginal(String talker, long xmlSrvMsgId) throws IOException {
        if (xmlSrvMsgId > 0) {
            MsgSnapshot msgSnapshotQueryMsgBySvrId = queryMsgBySvrId(talker, xmlSrvMsgId);
            if (msgSnapshotQueryMsgBySvrId != null) {
                return msgSnapshotQueryMsgBySvrId;
            }
            MsgSnapshot msgSnapshot = this.snapshotBySvrId.get(Long.valueOf(xmlSrvMsgId));
            if (msgSnapshot != null) {
                return msgSnapshot;
            }
            MsgSnapshot msgSnapshotQueryMsgBySvrId2 = queryMsgBySvrId(null, xmlSrvMsgId);
            if (msgSnapshotQueryMsgBySvrId2 != null) {
                return msgSnapshotQueryMsgBySvrId2;
            }
            return null;
        }
        return this.lastRecvByTalker.get(talker);
    }

    private final MsgSnapshot queryMsgBySvrId(String talker, long svrId) throws IOException {
        Cursor cursorQuery = null;
        MsgSnapshot msgSnapshot = null;
        if (talker != null) {
            cursorQuery = WechatData.INSTANCE.query("SELECT talker, type, content, createTime FROM message WHERE talker=? AND msgSvrId=? LIMIT 1", talker, Long.valueOf(svrId));
        } else {
            cursorQuery = WechatData.INSTANCE.query("SELECT talker, type, content, createTime FROM message WHERE msgSvrId=? LIMIT 1", Long.valueOf(svrId));
        }
        Cursor cursor = cursorQuery;
        if (cursor == null) {
            return null;
        }
        Cursor cursor2 = cursor;
        try {
            Cursor cursor3 = cursor2;
            if (cursor3.moveToFirst()) {
                String string = cursor3.getString(0);
                if (string == null) {
                    string = talker == null ? "" : talker;
                }
                int i = cursor3.getInt(1);
                String string2 = cursor3.getString(2);
                if (string2 == null) {
                    string2 = "";
                }
                msgSnapshot = new MsgSnapshot(string, i, string2, cursor3.getLong(3));
            } else {
                msgSnapshot = null;
            }
            CloseableKt.closeFinally(cursor2, null);
            return msgSnapshot;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor2, th);
                throw th2;
            }
        }
    }

    private final String formatRevokedContent(String talker, int type, String rawContent) {
        List<String> groupValues = null;
        String str = null;
        String string = null;
        String clean = com.qq.xposedtest.KtShim.Strings.endsWith$default(talker, "@chatroom", false, 2, (Object) null) ? WechatHookKt.GROUP_SENDER_PREFIX.replaceFirst(rawContent, "") : rawContent;
        switch (type) {
            case 1:
                String string2 = StringsKt.trim((CharSequence) com.qq.xposedtest.KtShim.Strings.replace$default(clean, '\n', ' ', false, 4, (Object) null)).toString();
                return string2.length() > 120 ? StringsKt.take(string2, 120) + "…" : string2;
            case 3:
                return "[图片]";
            case 34:
                return "[语音]";
            case 42:
                return "[名片]";
            case 43:
                return "[视频]";
            case 47:
                return "[表情]";
            case 48:
                return "[位置]";
            case 49:
                MatchResult matchResultFind$default = com.qq.xposedtest.KtShim.Regexes.find$default(WechatHookKt.XML_TITLE_REGEX, clean, 0, 2, null);
                if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null && (string = StringsKt.trim((CharSequence) str).toString()) != null) {
                    String str2 = string.length() > 0 ? string : null;
                    if (str2 != null) {
                        String str3 = "[引用/链接] " + StringsKt.take(str2, 60);
                        if (str3 != null) {
                            return str3;
                        }
                    }
                }
                return "[链接/文件]";
            case 50:
                return "[音视频通话]";
            default:
                return "[消息]";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:120:0x0303  */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    public final void insertRevokeNotice(String talker, long xmlSrvMsgId, String replaceMsg) throws IOException {
        Object objM3559constructorimpl = null;
        Throwable thM3562exceptionOrNullimpl = null;
        String str = null;
        String str2 = null;
        boolean z = false;
        Object objM3559constructorimpl2 = null;
        boolean z2 = false;
        Object objInvoke = null;
        Object obj = this.storageInstance;
        if (obj == null) {
            logE$default(this, "notice: 无 MsgInfoStorage 实例", null, 2, null);
            return;
        }
        Method method = this.insertMethodRef;
        if (method == null) {
            logE$default(this, "notice: 无插入方法", null, 2, null);
            return;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        Class<?> cls = (Class) ArraysKt.getOrNull(parameterTypes, 0);
        if (cls == null) {
            logE$default(this, "notice: 无 MsgInfo 类", null, 2, null);
            return;
        }
        MsgSnapshot orig = findRevokedOriginal(talker, xmlSrvMsgId);
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatHook wechatHook = WechatHook.this;
            String string = StringsKt.trim((CharSequence) com.qq.xposedtest.KtShim.Strings.replace$default(replaceMsg, "撤回了一条消息", "", false, 4, (Object) null)).toString();
            if (orig != null) {
                try {
                    str = string;
                    str2 = "已阻止" + str + "撤回消息：" + wechatHook.formatRevokedContent(talker, orig.getType(), orig.getContent());
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                    if (thM3562exceptionOrNullimpl != null) {
                        logE("插入撤回提示失败", thM3562exceptionOrNullimpl);
                    }
                }
            } else {
                str = string;
                str2 = "已阻止" + str + "撤回一条消息";
            }
            String str3 = str2;
            long createTime = (orig != null ? orig.getCreateTime() : System.currentTimeMillis()) + 1;
            try {
                try {
                    Object objNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("talker", talker);
                    contentValues.put("content", str3);
                    contentValues.put("type", (Integer) 268445456);
                    contentValues.put("createTime", Long.valueOf(createTime));
                    contentValues.put("isSend", (Integer) 0);
                    contentValues.put("status", (Integer) 3);
                    try {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        z = true;
                        try {
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cls.getMethod("convertFrom", ContentValues.class, Boolean.TYPE));
                        } catch (Throwable th2) {
                            Throwable th = th2;
                            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                    } catch (Throwable th3) {
                        Throwable th = th3;
                        z = true;
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                        objM3559constructorimpl2 = null;
                    }
                    Method method2 = (Method) objM3559constructorimpl2;
                    try {
                        if (method2 != null) {
                            method2.invoke(objNewInstance, contentValues, Boolean.valueOf(z));
                        } else {
                            Field field = WechatReflect.INSTANCE.getField(cls, "field_talker");
                            if (field != null) {
                                field.set(objNewInstance, talker);
                            }
                            Field field2 = WechatReflect.INSTANCE.getField(cls, "field_content");
                            if (field2 != null) {
                                field2.set(objNewInstance, str3);
                            }
                            Field field3 = WechatReflect.INSTANCE.getField(cls, "field_type");
                            if (field3 != null) {
                                field3.setInt(objNewInstance, 268445456);
                            }
                            Field field4 = WechatReflect.INSTANCE.getField(cls, "field_createTime");
                            if (field4 != null) {
                                field4.setLong(objNewInstance, createTime);
                            }
                            Field field5 = WechatReflect.INSTANCE.getField(cls, "field_isSend");
                            if (field5 != null) {
                                field5.setInt(objNewInstance, 0);
                            }
                            Field field6 = WechatReflect.INSTANCE.getField(cls, "field_status");
                            if (field6 != null) {
                                field6.setInt(objNewInstance, 3);
                            }
                        }
                        try {
                            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            Method method3 = wechatHook.setRevokeContentRef;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method3 != null ? method3.invoke(objNewInstance, str3) : null);
                        } catch (Throwable th4) {
                            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                        }
                        try {
                            switch (method.getParameterCount()) {
                                case 1:
                                    z2 = false;
                                    objInvoke = method.invoke(obj, objNewInstance);
                                    break;
                                case 2:
                                    z2 = false;
                                    objInvoke = method.invoke(obj, objNewInstance, Boolean.valueOf(z));
                                    break;
                                case 3:
                                    z2 = false;
                                    objInvoke = method.invoke(obj, objNewInstance, false, Boolean.valueOf(z));
                                    break;
                                default:
                                    throw new IllegalStateException(("未知插入方法参数个数: " + method.getParameterCount()).toString());
                            }
                            wechatHook.logI("已插入撤回提示(msgId=" + objInvoke + ", svrId=" + xmlSrvMsgId + ", 命中原消息=" + (orig != null ? z : z2) + "): " + str3);
                            try {
                                WechatData.INSTANCE.runLog("防撤回", "已阻止(msgId=" + objInvoke + ", svrId=" + xmlSrvMsgId + ", 匹配=" + (orig != null ? z : z2) + "): " + str3);
                                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th5) {
                                Throwable th = th5;
                                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable ignored) {}
                    } catch (Throwable ignored) {}
                } catch (Throwable th8) {
                    Throwable th = th8;
                    Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                    if (thM3562exceptionOrNullimpl != null) {
                        logE("插入撤回提示失败", thM3562exceptionOrNullimpl);
                    }
                }
            } catch (Throwable ignored) {}
        } catch (Throwable ignored) {}
        thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            logE("插入撤回提示失败", thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("hxd111", msg);
        XposedBridge.log("[hxd111] " + msg);
    }

    static /* synthetic */ void logE$default(WechatHook wechatHook, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        wechatHook.logE(str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logE(String msg, Throwable t) {
        String str = null;
        Log.e("hxd111", msg, t);
        if (t == null || (str = " : " + t) == null) {
            str = "";
        }
        XposedBridge.log("[hxd111] " + msg + str);
    }
}
