package com.qq.xposedtest;

import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindClass;
import org.luckypray.dexkit.query.matchers.ClassMatcher;
import org.luckypray.dexkit.query.matchers.InterfacesMatcher;
import org.luckypray.dexkit.result.ClassData;

/* JADX INFO: compiled from: TwitterTranslateHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002J\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0002J3\u0010\u0018\u001a\u0004\u0018\u00010\u00012\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/qq/xposedtest/TwitterTranslateHook;", "", "<init>", "()V", "TAG", "", "FS_INTERFACE", "FS_SKIP_OFF_COMPOSITION", "delegateMap", "", "install", "", "bridge", "Lorg/luckypray/dexkit/DexKitBridge;", "cl", "Ljava/lang/ClassLoader;", "findComposePresentMethod", "Ljava/lang/reflect/Method;", "clazz", "Ljava/lang/Class;", "stateClass", "createCoroutineScope", "manualCtor", "Ljava/lang/reflect/Constructor;", "buildManualPresenter", "autoArgs", "", "coroutineScope", "(Ljava/lang/reflect/Constructor;[Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "hookFeatureSwitches", "implClassNames", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TwitterTranslateHook {
    private static final String FS_INTERFACE = "com.x.featureswitches.FeatureSwitchesRepository";
    private static final String FS_SKIP_OFF_COMPOSITION = "home_timeline_post_state_off_composition_enabled";
    public static final TwitterTranslateHook INSTANCE = new TwitterTranslateHook();
    private static final String TAG = "TwitterTranslateHook";
    private static final Map<Object, Object> delegateMap;

    private TwitterTranslateHook() {
    }

    static {
        Map<Object, Object> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        delegateMap = mapSynchronizedMap;
    }

    public final void install(DexKitBridge bridge, ClassLoader cl) {
        Class<?> cls;
        Object obj;
        Integer numValueOf;
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(cl, "cl");
        Set stateClassNames = new LinkedHashSet();
        Set<String> presenterClassNames = new LinkedHashSet();
        Set fsImplClassNames = new LinkedHashSet();
        try {
            FindClass findClass = new FindClass();
            ClassMatcher classMatcher = new ClassMatcher();
            boolean z = true;
            classMatcher.usingStrings("GrokTranslatePostState(shouldShowTranslation=");
            findClass.matcher(classMatcher);
            Iterator<ClassData> it = bridge.findClass(findClass).iterator();
            while (it.hasNext()) {
                try {
                    stateClassNames.add(((ClassData) it.next()).getName());
                } catch (Throwable th) {
                    Throwable t = th;
                    Log.e("TwitterTranslateHook", "DexKit scan failed", t);
                    return;
                }
            }
            FindClass findClass2 = new FindClass();
            ClassMatcher classMatcher2 = new ClassMatcher();
            classMatcher2.usingStrings("grok_translations_post_auto_translation_is_enabled", "grok_translations_poll_translation_is_enabled");
            findClass2.matcher(classMatcher2);
            Iterator<ClassData> it2 = bridge.findClass(findClass2).iterator();
            while (it2.hasNext()) {
                presenterClassNames.add(((ClassData) it2.next()).getName());
            }
            FindClass findClass3 = new FindClass();
            ClassMatcher classMatcher3 = new ClassMatcher();
            InterfacesMatcher interfacesMatcher = new InterfacesMatcher();
            com.qq.xposedtest.KtShim.DexKit.add$default(interfacesMatcher, "com.x.featureswitches.FeatureSwitchesRepository", null, false, 6, null);
            classMatcher3.interfaces(interfacesMatcher);
            findClass3.matcher(classMatcher3);
            Iterator<ClassData> it3 = bridge.findClass(findClass3).iterator();
            while (it3.hasNext()) {
                fsImplClassNames.add(((ClassData) it3.next()).getName());
            }
            Log.i("TwitterTranslateHook", "DexKit scan: state=" + stateClassNames + ", presenters=" + presenterClassNames + ", fsImpl=" + fsImplClassNames);
            String str = (String) CollectionsKt.firstOrNull(stateClassNames);
            if (str != null) {
                TwitterTranslateHook twitterTranslateHook = INSTANCE;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass(str));
                } catch (Throwable th2) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                    objM3559constructorimpl2 = null;
                }
                cls = (Class) objM3559constructorimpl2;
            } else {
                cls = null;
            }
            Class<?> cls2 = cls;
            if (cls2 == null) {
                Log.e("TwitterTranslateHook", "GrokTranslatePostState class not found");
                return;
            }
            Collection arrayList = new ArrayList();
            for (String str2 : presenterClassNames) {
                TwitterTranslateHook twitterTranslateHook2 = INSTANCE;
                try {
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass(str2));
                } catch (Throwable th3) {
                    Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = null;
                }
                Class cls3 = (Class) objM3559constructorimpl;
                if (cls3 != null) {
                    arrayList.add(cls3);
                }
            }
            List<Class<?>> presenterClasses = (List) arrayList;
            Class<?> cls4 = null;
            Class<?> cls5 = null;
            for (Class<?> cls6 : presenterClasses) {
                Constructor<?>[] declaredConstructors = cls6.getDeclaredConstructors();
                Intrinsics.checkNotNull(declaredConstructors);
                if (declaredConstructors.length == 0 ? z : false) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(declaredConstructors[0].getParameterTypes().length);
                    int lastIndex = ArraysKt.getLastIndex(declaredConstructors);
                    if (1 <= lastIndex) {
                        int i = 1;
                        while (true) {
                            Integer numValueOf2 = Integer.valueOf(declaredConstructors[i].getParameterTypes().length);
                            if (numValueOf.compareTo(numValueOf2) < 0) {
                                numValueOf = numValueOf2;
                            }
                            if (i == lastIndex) {
                                break;
                            }
                            i++;
                        }
                    } else {
                    }
                }
                Integer num = numValueOf;
                int maxParams = num != null ? num.intValue() : 0;
                if (maxParams >= 10) {
                    cls5 = cls6;
                    z = true;
                } else if (maxParams == 9) {
                    cls4 = cls6;
                    z = true;
                } else {
                    z = true;
                }
            }
            if (cls4 == null || cls5 == null) {
                Log.e("TwitterTranslateHook", "Failed to distinguish presenters: auto=" + (cls4 != null ? cls4.getName() : null) + ", manual=" + (cls5 != null ? cls5.getName() : null));
                return;
            }
            Method autoPresentMethod = findComposePresentMethod(cls4, cls2);
            final Method manualPresentMethod = findComposePresentMethod(cls5, cls2);
            if (autoPresentMethod == null || manualPresentMethod == null) {
                Log.e("TwitterTranslateHook", "Failed to find present methods: auto=" + autoPresentMethod + ", manual=" + manualPresentMethod);
                return;
            }
            Object[] declaredConstructors2 = cls5.getDeclaredConstructors();
            Intrinsics.checkNotNullExpressionValue(declaredConstructors2, "getDeclaredConstructors(...)");
            Object[] objArr = declaredConstructors2;
            if (objArr.length == 0) {
                obj = null;
            } else {
                obj = objArr[0];
                int lastIndex2 = ArraysKt.getLastIndex(objArr);
                if (lastIndex2 != 0) {
                    int length = ((Constructor) obj).getParameterTypes().length;
                    int i2 = 1;
                    if (1 <= lastIndex2) {
                        while (true) {
                            Object obj2 = objArr[i2];
                            Set stateClassNames2 = stateClassNames;
                            int length2 = ((Constructor) obj2).getParameterTypes().length;
                            if (length < length2) {
                                obj = obj2;
                                length = length2;
                            }
                            if (i2 == lastIndex2) {
                                break;
                            }
                            i2++;
                            stateClassNames = stateClassNames2;
                        }
                    }
                }
            }
            final Constructor<?> constructor = (Constructor) obj;
            if (constructor == null) {
                Log.e("TwitterTranslateHook", "Manual presenter constructor not found");
                return;
            }
            constructor.setAccessible(true);
            manualPresentMethod.setAccessible(true);
            final Object coroutineScope = createCoroutineScope(cl, constructor);
            if (coroutineScope == null) {
                Log.e("TwitterTranslateHook", "Failed to create CoroutineScope for manual presenter");
                return;
            }
            hookFeatureSwitches(cl, fsImplClassNames);
            XposedBridge.hookAllConstructors(cls4, new XC_MethodHook() { // from class: com.qq.xposedtest.TwitterTranslateHook.install.7
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object[] args;
                    Object manualInstance;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object autoInstance = param.thisObject;
                    if (autoInstance != null && (args = param.args) != null && (manualInstance = TwitterTranslateHook.INSTANCE.buildManualPresenter(constructor, args, coroutineScope)) != null) {
                        TwitterTranslateHook.delegateMap.put(autoInstance, manualInstance);
                    }
                }
            });
            XposedBridge.hookMethod(autoPresentMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.TwitterTranslateHook.install.8
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object manualInstance;
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object autoInstance = param.thisObject;
                    if (autoInstance == null || (manualInstance = TwitterTranslateHook.delegateMap.get(autoInstance)) == null) {
                        return;
                    }
                    try {
                        Object result = manualPresentMethod.invoke(manualInstance, param.args[0]);
                        param.setResult(result);
                    } catch (Throwable t) {
                        Log.e("TwitterTranslateHook", "Delegate present failed, fallback to original", t);
                    }
                }
            });
            Log.i("TwitterTranslateHook", "Installed successfully: " + cls4.getName() + "." + autoPresentMethod.getName() + " -> " + cls5.getName() + "." + manualPresentMethod.getName());
        } catch (Throwable ignored) {}
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    private final Method findComposePresentMethod(Class<?> clazz, Class<?> stateClass) {
        Object obj;
        boolean z = false;
        Object[] declaredMethods = clazz.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        Object[] objArr = declaredMethods;
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            obj = objArr[i];
            Method method = (Method) obj;
            if (Intrinsics.areEqual(method.getReturnType(), stateClass)) {
                z = method.getParameterTypes().length == 1;
            }
            if (z) {
                return (Method) obj;
            }
        }
        obj = null;
        return (Method) obj;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    private final Object createCoroutineScope(ClassLoader cl, Constructor<?> manualCtor) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Constructor constructor;
        Object obj;
        Object objM3559constructorimpl3 = null;
        Object obj2;
        Object obj3;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            TwitterTranslateHook twitterTranslateHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass("kotlin.coroutines.CoroutineContext"));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Constructor singleCtxCtor = null;
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Class coroutineContextClass = (Class) objM3559constructorimpl;
        if (coroutineContextClass == null) {
            return null;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            TwitterTranslateHook twitterTranslateHook2 = this;
            Class<?> clsLoadClass = cl.loadClass("kotlin.coroutines.EmptyCoroutineContext");
            Object[] declaredFields = clsLoadClass.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            Object[] objArr = declaredFields;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i];
                Field field = (Field) obj2;
                if (Modifier.isStatic(field.getModifiers()) && Intrinsics.areEqual(field.getType(), clsLoadClass)) {
                    break;
                }
                i++;
            }
            Field field2 = (Field) obj2;
            if (field2 != null) {
                field2.setAccessible(true);
                if (field2 != null) {
                    obj3 = field2.get(null);
                } else {
                    obj3 = null;
                }
            } else {
                obj3 = null;
            }
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(obj3);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl != null) {
            Log.e("TwitterTranslateHook", "Failed to get EmptyCoroutineContext", thM3562exceptionOrNullimpl);
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = null;
        }
        if (objM3559constructorimpl2 == null) {
            return null;
        }
        Object emptyContext = objM3559constructorimpl2;
        Iterator it = ArrayIteratorKt.iterator(manualCtor.getParameterTypes());
        while (it.hasNext()) {
            Class pType = (Class) it.next();
            Object[] declaredConstructors = pType.getDeclaredConstructors();
            Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
            Object[] objArr2 = declaredConstructors;
            int length2 = objArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    constructor = singleCtxCtor;
                    obj = constructor;
                    break;
                }
                obj = objArr2[i2];
                Constructor<?> constructor2 = (Constructor) obj;
                constructor = singleCtxCtor;
                if (constructor2.getParameterTypes().length == 1 && Intrinsics.areEqual(constructor2.getParameterTypes()[0], coroutineContextClass)) {
                    break;
                }
                i2++;
                singleCtxCtor = constructor;
            }
            Constructor<?> constructor3 = (Constructor) obj;
            if (constructor3 != null) {
                try {
                    Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    TwitterTranslateHook twitterTranslateHook3 = this;
                    constructor3.setAccessible(true);
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(constructor3.newInstance(emptyContext));
                } catch (Throwable th3) {
                    Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                }
                Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                if (thM3562exceptionOrNullimpl2 != null) {
                    Log.e("TwitterTranslateHook", "Failed to instantiate scope " + pType.getName(), thM3562exceptionOrNullimpl2);
                }
                return com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3) ? constructor : objM3559constructorimpl3;
            }
            singleCtxCtor = constructor;
        }
        return singleCtxCtor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object buildManualPresenter(Constructor<?> manualCtor, Object[] autoArgs, Object coroutineScope) {
        Object objM3559constructorimpl = null;
        Object candidate;
        Class<?>[] parameterTypes = manualCtor.getParameterTypes();
        Object[] mapped = new Object[parameterTypes.length];
        boolean[] used = new boolean[autoArgs.length];
        int length = parameterTypes.length;
        for (int i = 0; i < length; i++) {
            Class<?> cls = parameterTypes[i];
            if (cls.isInstance(coroutineScope)) {
                mapped[i] = coroutineScope;
            } else {
                int foundIdx = -1;
                int length2 = autoArgs.length;
                for (int j = 0; j < length2; j++) {
                    if (!used[j] && (candidate = autoArgs[j]) != null && cls.isInstance(candidate)) {
                        foundIdx = j;
                        break;
                    }
                }
                if (foundIdx == -1) {
                    Log.w("TwitterTranslateHook", "Cannot map manual presenter param[" + i + "] of type " + cls.getName() + ", skip");
                    return null;
                }
                used[foundIdx] = true;
                mapped[i] = autoArgs[foundIdx];
            }
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            TwitterTranslateHook twitterTranslateHook = this;
            try {
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(manualCtor.newInstance(Arrays.copyOf(mapped, mapped.length)));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable ignored) {}
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.e("TwitterTranslateHook", "Failed to construct manual presenter", thM3562exceptionOrNullimpl);
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            return null;
        }
        return objM3559constructorimpl;
    }

    private final void hookFeatureSwitches(ClassLoader cl, Set<String> implClassNames) {
        Object objM3559constructorimpl = null;
        for (String name : implClassNames) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                TwitterTranslateHook twitterTranslateHook = this;
                try {
                    Method[] declaredMethods = cl.loadClass(name).getDeclaredMethods();
                    Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                    Method[] methodArr = declaredMethods;
                    Collection arrayList = new ArrayList();
                    int length = methodArr.length;
                    int i = 0;
                    while (i < length) {
                        Method method = methodArr[i];
                        Method method2 = method;
                        TwitterTranslateHook twitterTranslateHook2 = twitterTranslateHook;
                        if ((Intrinsics.areEqual(method2.getName(), "peekBoolean") || Intrinsics.areEqual(method2.getName(), "getBoolean")) && method2.getParameterTypes().length == 2 && Intrinsics.areEqual(method2.getParameterTypes()[0], String.class) && Intrinsics.areEqual(method2.getParameterTypes()[1], Boolean.TYPE)) {
                            arrayList.add(method);
                        }
                        i++;
                        twitterTranslateHook = twitterTranslateHook2;
                    }
                    List list = (List) arrayList;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        XposedBridge.hookMethod((Method) it.next(), new XC_MethodHook() { // from class: com.qq.xposedtest.TwitterTranslateHook$hookFeatureSwitches$1$1
                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                if (Intrinsics.areEqual("home_timeline_post_state_off_composition_enabled", param.args[0])) {
                                    param.setResult(false);
                                }
                            }
                        });
                    }
                    if (!list.isEmpty()) {
                        List list2 = list;
                        Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((Method) it2.next()).getName());
                        }
                        Log.i("TwitterTranslateHook", "Hooked FeatureSwitches in " + name + " (" + ((List) arrayList2) + ")");
                    }
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable ignored) {}
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.e("TwitterTranslateHook", "Failed to hook FeatureSwitches " + name, thM3562exceptionOrNullimpl);
            }
        }
    }
}
