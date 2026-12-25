package com.qq.xposedtest.wechat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatReflect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u0006J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0006J\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\r\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatReflect;", "", "<init>", "()V", "fieldCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "methodCache", "MISSING", "getField", "Ljava/lang/reflect/Field;", "cls", "Ljava/lang/Class;", "name", "getFieldValue", "obj", "getNoArgMethod", "Ljava/lang/reflect/Method;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatReflect {
    public static final WechatReflect INSTANCE = new WechatReflect();
    private static final ConcurrentHashMap<String, Object> fieldCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Object> methodCache = new ConcurrentHashMap<>();
    private static final Object MISSING = new Object();

    private WechatReflect() {
    }

    public final Field getField(Class<?> cls, String name) {
        Object obj;
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(name, "name");
        String key = cls.getName() + "#" + name;
        Object cached = fieldCache.get(key);
        if (cached != null) {
            if (cached instanceof Field) {
                return (Field) cached;
            }
            return null;
        }
        for (Class<?> superclass = cls; superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            Object[] declaredFields = superclass.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            Object[] objArr = declaredFields;
            int length = objArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    obj = objArr[i];
                    if (Intrinsics.areEqual(((Field) obj).getName(), name)) {
                        break;
                    }
                    i++;
                } else {
                    obj = null;
                    break;
                }
            }
            Field f = (Field) obj;
            if (f != null) {
                f.setAccessible(true);
                fieldCache.put(key, f);
                return f;
            }
        }
        fieldCache.put(key, MISSING);
        return null;
    }

    public final Object getFieldValue(Object obj, String name) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(name, "name");
        Field field = getField(obj.getClass(), name);
        if (field != null) {
            try { return field.get(obj); } catch (IllegalAccessException _e) { return null; }
        }
        return null;
    }

    public final Method getNoArgMethod(Class<?> cls, String name) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(cls, "cls");
        Intrinsics.checkNotNullParameter(name, "name");
        String key = cls.getName() + "#" + name + "()";
        Object cached = methodCache.get(key);
        if (cached != null) {
            if (cached instanceof Method) {
                return (Method) cached;
            }
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatReflect wechatReflect = this;
            Method method = cls.getMethod(name, new Class[0]);
            method.setAccessible(true);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Method m = (Method) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
        methodCache.put(key, m == null ? MISSING : m);
        return m;
    }
}
