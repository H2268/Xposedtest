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

    private final boolean shouldBlockTinker(android.content.Context ctx, boolean queryRemote) {
        SharedPreferences localSp = null;
        boolean cached = true;
        try {
            localSp = ctx.getSharedPreferences("hxd_enhance_local", 0);
            cached = localSp.getBoolean("enhance_block_tinker", true);
        } catch (Throwable ignored) {
        }
        if (!queryRemote) {
            return cached;
        }
        try {
            android.os.Bundle res = ctx.getContentResolver().call(
                    com.qq.xposedtest.PrefsProvider.INSTANCE.getCONTENT_URI(),
                    "getAll",
                    "wechat_autoreply",
                    (android.os.Bundle) null);
            if (res != null) {
                android.os.Bundle data = res.getBundle("data");
                boolean live = (data != null && data.containsKey("enhance_block_tinker"))
                        ? data.getBoolean("enhance_block_tinker", true)
                        : true;
                if (localSp != null && (!localSp.contains("enhance_block_tinker") || cached != live)) {
                    localSp.edit().putBoolean("enhance_block_tinker", live).commit();
                }
                return live;
            }
        } catch (Throwable ignored) {
        }
        return cached;
    }

    private final void installTinkerBlocker(ClassLoader baseCl, final String proc) {
        try {
            Class<?> tinkerAppCls = XposedHelpers.findClassIfExists("com.tencent.tinker.loader.app.TinkerApplication", baseCl);
            if (tinkerAppCls != null) {
                XposedHelpers.findAndHookMethod(tinkerAppCls, "onBaseContextAttached",
                        android.content.Context.class, Long.TYPE, Long.TYPE, new XC_MethodHook() {
                            @Override
                            protected void beforeHookedMethod(MethodHookParam param) {
                                android.content.Context ctx = (param.args != null && param.args.length > 0 && param.args[0] instanceof android.content.Context)
                                        ? (android.content.Context) param.args[0]
                                        : (param.thisObject instanceof android.content.Context ? (android.content.Context) param.thisObject : null);
                                if (ctx == null) {
                                    return;
                                }
                                boolean queryRemote = "com.tencent.mm".equals(proc) || "com.tencent.mm:patch".equals(proc);
                                if (shouldBlockTinker(ctx, queryRemote)) {
                                    int oldFlags = XposedHelpers.getIntField(param.thisObject, "tinkerFlags");
                                    if (oldFlags != 0) {
                                        XposedHelpers.setIntField(param.thisObject, "tinkerFlags", 0);
                                        logI("已禁用微信 Tinker 热更补丁加载 (proc=" + proc + ", flags " + oldFlags + " -> 0)");
                                    }
                                }
                            }
                        });
            }
        } catch (Throwable t) {
            logE("安装 TinkerApplication 热更拦截失败 (proc=" + proc + ")", t);
        }
        try {
            Class<?> patchSvcCls = XposedHelpers.findClassIfExists("com.tencent.tinker.lib.service.TinkerPatchService", baseCl);
            if (patchSvcCls != null) {
                XposedHelpers.findAndHookMethod(patchSvcCls, "onHandleIntent", android.content.Intent.class, new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) {
                        android.content.Context ctx = param.thisObject instanceof android.content.Context
                                ? (android.content.Context) param.thisObject
                                : null;
                        if (ctx == null || shouldBlockTinker(ctx, true)) {
                            logI("已拦截微信 Tinker 热更补丁合成服务 (proc=" + proc + ", TinkerPatchService)");
                            param.setResult(null);
                        }
                    }
                });
            }
        } catch (Throwable t) {
            logE("安装 TinkerPatchService 热更拦截失败 (proc=" + proc + ")", t);
        }
    }

    public final void install() {
        String proc = this.lpparam.processName;
        boolean isMain = Intrinsics.areEqual(proc, "com.tencent.mm");
        final boolean isTools = Intrinsics.areEqual(proc, "com.tencent.mm:tools") || Intrinsics.areEqual(proc, "com.tencent.mm:toolsmp");
        Intrinsics.checkNotNull(proc);
        installTinkerBlocker(this.lpparam.classLoader, proc);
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
        WechatDexCache cache = new WechatDexCache(app, cl);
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

    public final ResolvedWechatHooks resolveAllHooks(Application app, final ClassLoader cl) throws IOException {
        WechatDexCache cache = new WechatDexCache(app, cl);
        if (cache.isValid()) {
            Method insertM = cache.getMethod("insertMethod", cl);
            Method revokeM = cache.getMethod("revokeHandler", cl);
            Class<?> sendCls = cache.getClass("sendMsgCls", cl);
            if (insertM != null && revokeM != null) {
                SenderHooks sender = buildSenderHooks(sendCls, cache.getClass("queueCls", cl), cache.getMethod("queueGetter", cl));
                logI("DexKit 缓存命中 [" + cache.getFingerprint() + "]");
                return new ResolvedWechatHooks(
                        insertM,
                        revokeM,
                        cache.getMethod("setRevokeContent", cl),
                        cache.getMethod("snsFilterMethod", cl),
                        cache.getMethod("snsExec", cl),
                        cache.getMethod("snsDelete", cl),
                        cache.getMethod("snsUpdate", cl),
                        cache.getMethod("snsRawQuery", cl),
                        cache.getMethod("insertAd", cl),
                        cache.getMethods("adQueryMethods", cl),
                        cache.getMethod("feedPageList", cl),
                        cache.getMethod("sendPatMethod", cl),
                        cache.getMethod("voiceTransformMethod", cl),
                        cache.getMethod("voiceEnterMethod", cl),
                        cache.getMethod("chatBindMethod", cl),
                        cache.getMethod("snsCopyStateMethod", cl),
                        cache.getMethod("emojiDecodeMethod", cl),
                        cache.getMethod("silkSetSpeedMethod", cl),
                        cache.getMethod("silkStartPlayMethod", cl),
                        cache.getMethod("voiceForwardPrepMethod", cl),
                        cache.getClass("uploadVoiceCls", cl),
                        cache.getMethod("sendTypingMethod", cl),
                        cache.getMethod("chatMenuCreateMethod", cl),
                        cache.getMethod("chatMenuClickMethod", cl),
                        cache.getMethod("appBrandSplashAdMethod", cl),
                        cache.getMethod("bizAdOpenMethod", cl),
                        cache.getMethod("bizAdRecOpenMethod", cl),
                        cache.getMethod("bizAdOftenReadOpenMethod", cl),
                        cache.getMethod("bizAdNotifyFrameSetMethod", cl),
                        cache.getMethod("bizAdNotifyServerInfoMethod", cl),
                        cache.getMethod("appBrandTryPreloadMethod", cl),
                        cache.getMethod("appBrandPreloadNextMethod", cl),
                        cache.getMethod("webViewPreloadMethod", cl),
                        cache.getMethod("webViewPreloadEnableMethod", cl),
                        cache.getMethod("finderTabPreloadEnableMethod", cl),
                        cache.getMethod("matrixTracerStartMethod", cl),
                        cache.getMethod("matrixPluginReportMethod", cl),
                        cache.getMethod("matrixTrafficStartMethod", cl),
                        sender);
            }
        }

        logI("DexKit 缓存未命中，开始单次全量扫描 [" + cache.getFingerprint() + "]");

        Method insertMethod = null;
        Method revokeHandler = null;
        Method setRevokeContent = null;
        Method snsFilterMethod = null;
        Method snsExec = null;
        Method snsDelete = null;
        Method snsUpdate = null;
        Method snsRawQuery = null;
        Method insertAd = null;
        List<Method> adQueryMethods = new ArrayList<>();
        Method feedPageList = null;
        Method sendPatMethod = null;
        Method voiceTransformMethod = null;
        Method voiceEnterMethod = null;
        Method chatBindMethod = null;
        Method snsCopyStateMethod = null;
        Method emojiDecodeMethod = null;
        Method silkSetSpeedMethod = null;
        Method silkStartPlayMethod = null;
        Method voiceForwardPrepMethod = null;
        Class<?> uploadVoiceCls = null;
        Method sendTypingMethod = null;
        Method chatMenuCreateMethod = null;
        Method chatMenuClickMethod = null;
        Method appBrandSplashAdMethod = null;
        Method bizAdOpenMethod = null;
        Method bizAdRecOpenMethod = null;
        Method bizAdOftenReadOpenMethod = null;
        Method bizAdNotifyFrameSetMethod = null;
        Method bizAdNotifyServerInfoMethod = null;
        Method appBrandTryPreloadMethod = null;
        Method appBrandPreloadNextMethod = null;
        Method webViewPreloadMethod = null;
        Method webViewPreloadEnableMethod = null;
        Method finderTabPreloadEnableMethod = null;
        Method matrixTracerStartMethod = null;
        Method matrixPluginReportMethod = null;
        Method matrixTrafficStartMethod = null;
        Class<?> sendCls = null;
        Class<?> queueCls = null;
        Method queueGetter = null;

        System.loadLibrary("dexkit");
        DexKitBridge bridge = DexKitBridge.Companion.create(cl, true);
        try {
            // 1. insertMethod
            try {
                FindMethod fm = new FindMethod();
                fm.searchPackages("com.tencent.mm.storage");
                MethodMatcher mm = new MethodMatcher();
                mm.returnType(Long.TYPE);
                mm.usingStrings("check table name from id:%d table:%s getTableNameByLocalId:%s");
                fm.matcher(mm);
                insertMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable t) {
                logE("扫描 insertMethod 失败", t);
            }

            // 2. revokeHandler
            try {
                revokeHandler = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "doRevokeMsg xmlSrvMsgId=%d talker=%s isGet=%s");
            } catch (Throwable t) {
                logE("扫描 revokeHandler 失败", t);
            }

            // 3. setRevokeContent
            try {
                setRevokeContent = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "[setRevokeContent] msgId=%d, revokeContent=%s");
            } catch (Throwable t) {
                logE("扫描 setRevokeContent 失败", t);
            }

            // 4. snsFilterMethod
            try {
                String[] anchors = new String[]{
                        "UPDATE SnsInfo SET sourceType = sourceType & -3",
                        "updateFilterTimeLine",
                        "sourceType = sourceType & -3",
                        "SnsInfo SET sourceType"
                };
                for (String anchor : anchors) {
                    Method m = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, anchor);
                    if (m != null) {
                        logI("朋友圈: 命中锚点[" + anchor + "] → " + m.getDeclaringClass().getName() + "." + m.getName());
                        snsFilterMethod = m;
                        break;
                    }
                }
            } catch (Throwable t) {
                logE("扫描 snsFilterMethod 失败", t);
            }

            // 5-9. SnsSqliteDB & insertAd
            try {
                snsExec = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "execSQL", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
            } catch (Throwable ignored) {}
            try {
                snsDelete = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "delete", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
            } catch (Throwable ignored) {}
            try {
                snsUpdate = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "update", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
            } catch (Throwable ignored) {}
            try {
                snsRawQuery = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "rawQuery", "com.tencent.mm.plugin.sns.storage.SnsSqliteDB");
            } catch (Throwable ignored) {}
            try {
                insertAd = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "insert ad, skXml %s, adXml %s, snsXml %s");
            } catch (Throwable ignored) {}

            // 10. adQueryMethods
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.usingStrings("select *,rowid from AdSnsInfo  where createTime > ");
                fm.matcher(mm);
                for (MethodData md : bridge.findMethod(fm)) {
                    if (md.isConstructor()) continue;
                    try {
                        Method m = md.getMethodInstance(cl);
                        if (m != null && Cursor.class.isAssignableFrom(m.getReturnType())) {
                            m.setAccessible(true);
                            adQueryMethods.add(m);
                        }
                    } catch (Throwable ignored) {}
                }
            } catch (Throwable t) {
                logE("扫描 adQueryMethods 失败", t);
            }

            // 11-13. feedPageList, sendPatMethod, voiceTransformMethod
            try {
                feedPageList = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "getPageList", "com.tencent.mm.plugin.sns.ui.improve.repository.SnsImproveStorage");
            } catch (Throwable ignored) {}
            try {
                sendPatMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "scene %d, sendPatMsg to %s, pattedUser %s");
            } catch (Throwable ignored) {}
            try {
                voiceTransformMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "go VoiceTransTextAct  msg is revoke");
            } catch (Throwable ignored) {}

            // 14. voiceEnterMethod
            if (voiceTransformMethod != null) {
                try {
                    FindMethod fm = new FindMethod();
                    MethodMatcher mm = new MethodMatcher();
                    mm.declaredClass(voiceTransformMethod.getDeclaringClass().getName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm.paramCount(0);
                    mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    MethodMatcher invokeMatcher = new MethodMatcher();
                    invokeMatcher.declaredClass("com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceSessionAutoTrans", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm.addInvoke(invokeMatcher);
                    fm.matcher(mm);
                    voiceEnterMethod = firstNonCtorMethod(bridge, fm, cl);
                } catch (Throwable ignored) {}
            }

            // 15-18. chatBindMethod, snsCopyStateMethod, emojiDecodeMethod, silkSetSpeedMethod
            try {
                chatBindMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "MicroMsg.ChattingDataAdapterV3", "_onBindViewHolder[");
            } catch (Throwable ignored) {}
            try {
                snsCopyStateMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "com.tencent.mm.plugin.sns.statesave.SnsCopyStateSave");
            } catch (Throwable ignored) {}
            try {
                emojiDecodeMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "decode emoji file failed. path is no exist :%s ");
            } catch (Throwable ignored) {}
            try {
                silkSetSpeedMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "setPlaySpeed() called with: speed = [");
            } catch (Throwable ignored) {}

            // 19. silkStartPlayMethod
            if (silkSetSpeedMethod != null) {
                try {
                    FindMethod fm = new FindMethod();
                    MethodMatcher mm = new MethodMatcher();
                    mm.declaredClass(silkSetSpeedMethod.getDeclaringClass().getName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm.paramCount(4);
                    mm.returnType("boolean", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm.usingStrings("startPlay error status:");
                    fm.matcher(mm);
                    silkStartPlayMethod = firstNonCtorMethod(bridge, fm, cl);
                } catch (Throwable ignored) {}
            }

            // 20. voiceForwardPrepMethod
            try {
                FindClass fc = new FindClass();
                ClassMatcher cm = new ClassMatcher();
                cm.usingStrings("startRecord insert voicestg success");
                fc.matcher(cm);
                ClassData cd = bridge.findClass(fc).firstOrNull();
                if (cd != null) {
                    Class<?> cls = cd.getInstance(cl);
                    for (Method m : cls.getDeclaredMethods()) {
                        if (Modifier.isStatic(m.getModifiers())
                                && String.class.equals(m.getReturnType())
                                && Arrays.equals(m.getParameterTypes(), new Class<?>[]{String.class, String.class, Integer.TYPE})) {
                            m.setAccessible(true);
                            voiceForwardPrepMethod = m;
                            break;
                        }
                    }
                }
            } catch (Throwable ignored) {}

            // 21. uploadVoiceCls
            try {
                FindClass fc = new FindClass();
                ClassMatcher cm = new ClassMatcher();
                cm.usingEqStrings("MicroMsg.NetSceneUploadVoice");
                fc.matcher(cm);
                for (ClassData cd : bridge.findClass(fc)) {
                    try {
                        Class<?> cls = cd.getInstance(cl);
                        for (Constructor<?> ctor : cls.getDeclaredConstructors()) {
                            if (Arrays.equals(ctor.getParameterTypes(), new Class<?>[]{String.class, Integer.TYPE})) {
                                uploadVoiceCls = cls;
                                break;
                            }
                        }
                        if (uploadVoiceCls != null) break;
                    } catch (Throwable ignored) {}
                }
            } catch (Throwable ignored) {}

            // 22. sendTypingMethod
            try {
                sendTypingMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "sendTyping lastChatStatus:%s , chatStatus:%s");
            } catch (Throwable ignored) {}

            // 23-24. chatMenuClickMethod & chatMenuCreateMethod
            try {
                chatMenuClickMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "context item select failed, null dataTag");
                if (chatMenuClickMethod != null) {
                    Class<?> hostCls = null;
                    for (Constructor<?> ctor : chatMenuClickMethod.getDeclaringClass().getDeclaredConstructors()) {
                        if (ctor.getParameterCount() == 1) {
                            hostCls = ctor.getParameterTypes()[0];
                            break;
                        }
                    }
                    if (hostCls != null) {
                        FindMethod fm = new FindMethod();
                        fm.searchPackages("com.tencent.mm.ui.chatting.viewitems");
                        MethodMatcher mm = new MethodMatcher();
                        mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                        mm.paramTypes(null, "android.view.View", "android.view.ContextMenu$ContextMenuInfo");
                        fm.matcher(mm);
                        for (MethodData md : bridge.findMethod(fm)) {
                            if (md.isConstructor()) continue;
                            try {
                                Method m = md.getMethodInstance(cl);
                                if (m == null || Modifier.isAbstract(m.getModifiers())) continue;
                                boolean hasHostField = false;
                                for (Field f : m.getDeclaringClass().getDeclaredFields()) {
                                    if (hostCls.equals(f.getType())) {
                                        hasHostField = true;
                                        break;
                                    }
                                }
                                if (hasHostField) {
                                    m.setAccessible(true);
                                    chatMenuCreateMethod = m;
                                    break;
                                }
                            } catch (Throwable ignored) {}
                        }
                    }
                }
            } catch (Throwable ignored) {}

            // 25. appBrandSplashAdMethod
            try {
                appBrandSplashAdMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "showSplashAd, appId:%s, show:%s, errCode:%s");
            } catch (Throwable ignored) {}

            // 26-30. BizAd methods
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.returnType("boolean", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.paramCount(0);
                mm.usingStrings("MagicAdBrandServiceFeatureService", "openAdBrandServiceCard ");
                fm.matcher(mm);
                bizAdOpenMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}
            try {
                bizAdRecOpenMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdRecBrandServiceCard,");
            } catch (Throwable ignored) {}
            try {
                bizAdOftenReadOpenMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "MicroMsg.BizFlutterDynamicCardHelper", "openAdBrandServiceOftenReadCard,");
            } catch (Throwable ignored) {}
            try {
                bizAdNotifyFrameSetMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyFrameSetInfo frameSetName:");
            } catch (Throwable ignored) {}
            try {
                bizAdNotifyServerInfoMethod = resolveAllHooks$lambda$123$findFirstMethod(bridge, this, cl, "MagicAdBrandServiceFeatureService", "notifyAdServerInfoEvent feedsType:");
            } catch (Throwable ignored) {}

            // 31-35. PowerSave preload methods
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.usingStrings("MicroMsg.AppBrandProcessesManager", "tryPreloadNextTaskProcess serviceType[%s] scene[%s] hit interval limit");
                fm.matcher(mm);
                appBrandTryPreloadMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.declaredClass("com.tencent.mm.plugin.appbrand.task.ipc.AppBrandRuntimePreloadNextInvoke", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.usingStrings("MicroMsg.AppBrandRuntimePreloadNextInvoke");
                fm.matcher(mm);
                appBrandPreloadNextMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.usingStrings("try preloadWebView sWebViewInstance");
                fm.matcher(mm);
                webViewPreloadMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.returnType("boolean", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.usingStrings("called preloadWebViewEnable:%s");
                fm.matcher(mm);
                webViewPreloadEnableMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.declaredClass("com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.returnType("boolean", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.usingStrings("isEnablePreloadStreamRefresh false then return");
                fm.matcher(mm);
                finderTabPreloadEnableMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}

            // 36-38. Matrix hooks
            try {
                FindMethod fm1 = new FindMethod();
                MethodMatcher mm1 = new MethodMatcher();
                mm1.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm1.paramCount(0);
                mm1.usingStrings("Matrix.Tracer", "[onAlive] %s");
                fm1.matcher(mm1);
                MethodData onAliveData = null;
                for (MethodData md : bridge.findMethod(fm1)) {
                    if (!md.isConstructor()) {
                        onAliveData = md;
                        break;
                    }
                }
                if (onAliveData != null) {
                    FindMethod fm2 = new FindMethod();
                    MethodMatcher mm2 = new MethodMatcher();
                    mm2.declaredClass(onAliveData.getClassName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm2.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm2.paramCount(0);
                    MethodMatcher invokeM = new MethodMatcher();
                    invokeM.declaredClass(onAliveData.getClassName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    invokeM.name(onAliveData.getName(), org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    mm2.addInvoke(invokeM);
                    fm2.matcher(mm2);
                    matrixTracerStartMethod = firstNonCtorMethod(bridge, fm2, cl);
                }
            } catch (Throwable ignored) {}
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.paramCount(1);
                mm.usingStrings("Matrix.Plugin", "json error");
                fm.matcher(mm);
                matrixPluginReportMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}
            try {
                FindMethod fm = new FindMethod();
                MethodMatcher mm = new MethodMatcher();
                mm.declaredClass("com.tencent.matrix.traffic.TrafficPlugin", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.returnType("void", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                mm.paramCount(0);
                mm.usingStrings("TrafficPlugin", "start");
                fm.matcher(mm);
                matrixTrafficStartMethod = firstNonCtorMethod(bridge, fm, cl);
            } catch (Throwable ignored) {}

            // 39. SenderHooks (sendCls, queueCls, queueGetter)
            try {
                FindClass fc = new FindClass();
                ClassMatcher cm = new ClassMatcher();
                cm.usingEqStrings("MicroMsg.NetSceneSendMsg");
                fc.matcher(cm);
                for (ClassData cd : bridge.findClass(fc)) {
                    try {
                        Class<?> cls = cd.getInstance(cl);
                        if (findSendMsgCtor(cls) != null) {
                            sendCls = cls;
                            break;
                        }
                    } catch (Throwable ignored) {}
                }
                Class<?> baseCls = (sendCls != null && sendCls.getSuperclass() != null && !Object.class.equals(sendCls.getSuperclass()))
                        ? sendCls.getSuperclass()
                        : null;
                if (baseCls != null) {
                    FindClass fcQueue = new FindClass();
                    ClassMatcher cmQueue = new ClassMatcher();
                    cmQueue.usingEqStrings("MicroMsg.NetSceneQueue");
                    fcQueue.matcher(cmQueue);
                    for (ClassData cd : bridge.findClass(fcQueue)) {
                        try {
                            Class<?> cls = cd.getInstance(cl);
                            for (Method m : cls.getDeclaredMethods()) {
                                if (Boolean.TYPE.equals(m.getReturnType())
                                        && (Arrays.equals(m.getParameterTypes(), new Class<?>[]{baseCls, Integer.TYPE})
                                        || Arrays.equals(m.getParameterTypes(), new Class<?>[]{baseCls}))) {
                                    queueCls = cls;
                                    break;
                                }
                            }
                            if (queueCls != null) break;
                        } catch (Throwable ignored) {}
                    }
                    if (queueCls != null) {
                        FindMethod fmGetter = new FindMethod();
                        MethodMatcher mmGetter = new MethodMatcher();
                        mmGetter.returnType(queueCls);
                        mmGetter.paramCount(0);
                        mmGetter.modifiers(Modifier.STATIC, org.luckypray.dexkit.query.enums.MatchType.Contains);
                        fmGetter.matcher(mmGetter);
                        queueGetter = firstNonCtorMethod(bridge, fmGetter, cl);
                    }
                }
            } catch (Throwable t) {
                logE("扫描 SenderHooks 失败", t);
            }
        } finally {
            try {
                bridge.close();
            } catch (Throwable ignored) {}
        }

        SenderHooks sender = buildSenderHooks(sendCls, queueCls, queueGetter);
        cache.edit()
                .putString("insertMethod", cache.encodeMethod(insertMethod))
                .putString("revokeHandler", cache.encodeMethod(revokeHandler))
                .putString("setRevokeContent", cache.encodeMethod(setRevokeContent))
                .putString("snsFilterMethod", cache.encodeMethod(snsFilterMethod))
                .putString("snsExec", cache.encodeMethod(snsExec))
                .putString("snsDelete", cache.encodeMethod(snsDelete))
                .putString("snsUpdate", cache.encodeMethod(snsUpdate))
                .putString("snsRawQuery", cache.encodeMethod(snsRawQuery))
                .putString("insertAd", cache.encodeMethod(insertAd))
                .putString("adQueryMethods", cache.encodeMethods(adQueryMethods))
                .putString("feedPageList", cache.encodeMethod(feedPageList))
                .putString("sendPatMethod", cache.encodeMethod(sendPatMethod))
                .putString("voiceTransformMethod", cache.encodeMethod(voiceTransformMethod))
                .putString("voiceEnterMethod", cache.encodeMethod(voiceEnterMethod))
                .putString("chatBindMethod", cache.encodeMethod(chatBindMethod))
                .putString("snsCopyStateMethod", cache.encodeMethod(snsCopyStateMethod))
                .putString("emojiDecodeMethod", cache.encodeMethod(emojiDecodeMethod))
                .putString("silkSetSpeedMethod", cache.encodeMethod(silkSetSpeedMethod))
                .putString("silkStartPlayMethod", cache.encodeMethod(silkStartPlayMethod))
                .putString("voiceForwardPrepMethod", cache.encodeMethod(voiceForwardPrepMethod))
                .putString("uploadVoiceCls", uploadVoiceCls != null ? uploadVoiceCls.getName() : "")
                .putString("sendTypingMethod", cache.encodeMethod(sendTypingMethod))
                .putString("chatMenuCreateMethod", cache.encodeMethod(chatMenuCreateMethod))
                .putString("chatMenuClickMethod", cache.encodeMethod(chatMenuClickMethod))
                .putString("appBrandSplashAdMethod", cache.encodeMethod(appBrandSplashAdMethod))
                .putString("bizAdOpenMethod", cache.encodeMethod(bizAdOpenMethod))
                .putString("bizAdRecOpenMethod", cache.encodeMethod(bizAdRecOpenMethod))
                .putString("bizAdOftenReadOpenMethod", cache.encodeMethod(bizAdOftenReadOpenMethod))
                .putString("bizAdNotifyFrameSetMethod", cache.encodeMethod(bizAdNotifyFrameSetMethod))
                .putString("bizAdNotifyServerInfoMethod", cache.encodeMethod(bizAdNotifyServerInfoMethod))
                .putString("appBrandTryPreloadMethod", cache.encodeMethod(appBrandTryPreloadMethod))
                .putString("appBrandPreloadNextMethod", cache.encodeMethod(appBrandPreloadNextMethod))
                .putString("webViewPreloadMethod", cache.encodeMethod(webViewPreloadMethod))
                .putString("webViewPreloadEnableMethod", cache.encodeMethod(webViewPreloadEnableMethod))
                .putString("finderTabPreloadEnableMethod", cache.encodeMethod(finderTabPreloadEnableMethod))
                .putString("matrixTracerStartMethod", cache.encodeMethod(matrixTracerStartMethod))
                .putString("matrixPluginReportMethod", cache.encodeMethod(matrixPluginReportMethod))
                .putString("matrixTrafficStartMethod", cache.encodeMethod(matrixTrafficStartMethod))
                .putString("sendMsgCls", sendCls != null ? sendCls.getName() : "")
                .putString("queueCls", queueCls != null ? queueCls.getName() : "")
                .putString("queueGetter", cache.encodeMethod(queueGetter))
                .apply();

        return new ResolvedWechatHooks(
                insertMethod,
                revokeHandler,
                setRevokeContent,
                snsFilterMethod,
                snsExec,
                snsDelete,
                snsUpdate,
                snsRawQuery,
                insertAd,
                adQueryMethods,
                feedPageList,
                sendPatMethod,
                voiceTransformMethod,
                voiceEnterMethod,
                chatBindMethod,
                snsCopyStateMethod,
                emojiDecodeMethod,
                silkSetSpeedMethod,
                silkStartPlayMethod,
                voiceForwardPrepMethod,
                uploadVoiceCls,
                sendTypingMethod,
                chatMenuCreateMethod,
                chatMenuClickMethod,
                appBrandSplashAdMethod,
                bizAdOpenMethod,
                bizAdRecOpenMethod,
                bizAdOftenReadOpenMethod,
                bizAdNotifyFrameSetMethod,
                bizAdNotifyServerInfoMethod,
                appBrandTryPreloadMethod,
                appBrandPreloadNextMethod,
                webViewPreloadMethod,
                webViewPreloadEnableMethod,
                finderTabPreloadEnableMethod,
                matrixTracerStartMethod,
                matrixPluginReportMethod,
                matrixTrafficStartMethod,
                sender);
    }

    private static Method firstNonCtorMethod(DexKitBridge bridge, FindMethod fm, ClassLoader cl) {
        for (MethodData md : bridge.findMethod(fm)) {
            if (md.isConstructor()) continue;
            try {
                Method m = md.getMethodInstance(cl);
                if (m != null) {
                    m.setAccessible(true);
                    return m;
                }
            } catch (Throwable ignored) {}
        }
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
