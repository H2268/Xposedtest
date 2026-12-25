package com.qq.xposedtest;

import android.util.Log;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: DouyinAvatarProfileHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/qq/xposedtest/DouyinAvatarProfileHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "hooked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "logI", "", "msg", "", "handleLoadPackage", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "hookFeedAvatarPresenterIsLive", "cl", "Ljava/lang/ClassLoader;", "hookAvatarInterceptEvent", "clsName", "label", "hookAvatarPresenterGroup", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DouyinAvatarProfileHook implements IXposedHookLoadPackage {
    private static final String CLS_AVATAR_GROUP = "com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenterGroup";
    private static final String CLS_AWEME = "com.ss.android.ugc.aweme.feed.model.Aweme";
    private static final String CLS_COLOR_RING_AVATAR_EVENT = "com.ss.android.ugc.aweme.feed.colorring.FeedAvatarColorRingPresenter$avatarExtendEvent$1";
    private static final String CLS_FEED_AVATAR_PRESENTER = "com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenter";
    private static final String CLS_LIVE_AVATAR_EVENT = "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter$avatarExtendEvent$1";
    private static final String CLS_QCONTEXT = "com.ss.android.ugc.aweme.kiwi.presenter.QContext";
    private static final String CLS_QMODEL = "com.ss.android.ugc.aweme.kiwi.model.QModel";
    private static final String CLS_USER = "com.ss.android.ugc.aweme.profile.model.User";
    private static final String TAG = "DyAvatarProfile";
    private static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private final AtomicBoolean hooked = new AtomicBoolean(false);
    private static final Set<String> BLOCKED_AVATAR_BUSINESSES = SetsKt.setOf(new String[]{"Live", "ColorRing"});

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("DyAvatarProfile", msg);
        XposedBridge.log("[DyAvatarProfile] " + msg);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (Intrinsics.areEqual(lpparam.packageName, "com.ss.android.ugc.aweme") && Intrinsics.areEqual(lpparam.processName, "com.ss.android.ugc.aweme") && this.hooked.compareAndSet(false, true)) {
            ClassLoader cl = lpparam.classLoader;
            logI("Injected into " + lpparam.processName);
            Intrinsics.checkNotNull(cl);
            hookFeedAvatarPresenterIsLive(cl);
            hookAvatarInterceptEvent(cl, "com.ss.android.ugc.aweme.feed.extendbusiness.FeedLiveAvatarPresenter$avatarExtendEvent$1", "FeedLiveAvatarEvent");
            hookAvatarInterceptEvent(cl, "com.ss.android.ugc.aweme.feed.colorring.FeedAvatarColorRingPresenter$avatarExtendEvent$1", "FeedColorRingAvatarEvent");
            hookAvatarPresenterGroup(cl);
        }
    }

    private final void hookFeedAvatarPresenterIsLive(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            DouyinAvatarProfileHook douyinAvatarProfileHook = this;
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(cl.loadClass("com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenter").getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE) && method.getParameterCount() == 1 && Intrinsics.areEqual(method.getParameterTypes()[0].getName(), "com.ss.android.ugc.aweme.profile.model.User")) {
                    XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinAvatarProfileHook$hookFeedAvatarPresenterIsLive$1$1
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            param.setResult(false);
                        }
                    });
                    i++;
                    douyinAvatarProfileHook.logI("Hooked FeedAvatarPresenter." + method.getName() + "(User) -> false");
                }
            }
            if (i == 0) {
                Log.w("DyAvatarProfile", "No (User)->boolean method found on com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenter");
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("DyAvatarProfile", "hookFeedAvatarPresenterIsLive failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final void hookAvatarInterceptEvent(ClassLoader cl, String clsName, String label) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            DouyinAvatarProfileHook douyinAvatarProfileHook = this;
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(cl.loadClass(clsName).getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 3 && Intrinsics.areEqual(parameterTypes[0].getName(), "com.ss.android.ugc.aweme.kiwi.presenter.QContext") && Intrinsics.areEqual(parameterTypes[1].getName(), "com.ss.android.ugc.aweme.kiwi.model.QModel") && Intrinsics.areEqual(parameterTypes[2].getName(), "com.ss.android.ugc.aweme.feed.model.Aweme")) {
                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinAvatarProfileHook$hookAvatarInterceptEvent$1$1
                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                param.setResult(false);
                            }
                        });
                        i++;
                        douyinAvatarProfileHook.logI("Hooked " + label + "." + method.getName() + "(QContext,QModel,Aweme) -> false");
                    }
                }
            }
            if (i == 0) {
                Log.w("DyAvatarProfile", "No interceptTurnProfile method found on " + clsName);
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("DyAvatarProfile", "hookAvatarInterceptEvent(" + label + ") failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final void hookAvatarPresenterGroup(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final DouyinAvatarProfileHook douyinAvatarProfileHook = this;
            final Class<?> clsLoadClass = cl.loadClass("com.ss.android.ugc.aweme.feed.quick.presenter.FeedAvatarPresenterGroup");
            douyinAvatarProfileHook.logI("Hooked FeedAvatarPresenterGroup constructors (" + XposedBridge.hookAllConstructors(clsLoadClass, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinAvatarProfileHook$hookAvatarPresenterGroup$1$hooks$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object objM3559constructorimpl2 = null;
                    Object objM3559constructorimpl3 = null;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object group = param.thisObject;
                    if (group == null) {
                        return;
                    }
                    List removedNames = new ArrayList();
                    Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredFields());
                    while (it.hasNext()) {
                        Field f = (Field) it.next();
                        if (!Modifier.isStatic(f.getModifiers()) && List.class.isAssignableFrom(f.getType())) {
                            f.setAccessible(true);
                            try {
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                Object obj = f.get(group);
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(TypeIntrinsics.isMutableList(obj) ? (List) obj : null);
                            } catch (Throwable th) {
                                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                objM3559constructorimpl2 = null;
                            }
                            List list = (List) objM3559constructorimpl2;
                            if (list != null) {
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    Object elem = it2.next();
                                    if (elem != null && Intrinsics.areEqual(elem.getClass().getName(), "kotlin.Pair")) {
                                        try {
                                            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(elem.getClass().getMethod("getFirst", new Class[0]).invoke(elem, new Object[0]));
                                        } catch (Throwable th2) {
                                            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                                        }
                                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                                            objM3559constructorimpl3 = null;
                                        }
                                        String first = objM3559constructorimpl3 != null ? objM3559constructorimpl3.toString() : null;
                                        if (first != null && DouyinAvatarProfileHook.BLOCKED_AVATAR_BUSINESSES.contains(first)) {
                                            try {
                                                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                it2.remove();
                                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(removedNames.add(first)));
                                            } catch (Throwable th3) {
                                                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (removedNames.isEmpty()) {
                        return;
                    }
                    douyinAvatarProfileHook.logI("Removed " + removedNames.size() + " entries (" + removedNames + ") from FeedAvatarPresenterGroup");
                }
            }).size() + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("DyAvatarProfile", "hookAvatarPresenterGroup failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }
}
