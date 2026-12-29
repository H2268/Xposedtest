package com.qq.xposedtest.wechat;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WechatReflect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u001c\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014J\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016J\u0014\u0010\u001b\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018J\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001e\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010 \u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010!\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006#"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatDexCache;", "", "app", "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "sp", "Landroid/content/SharedPreferences;", "fingerprint", "", "getFingerprint", "()Ljava/lang/String;", "isValid", "", "edit", "Landroid/content/SharedPreferences$Editor;", "getClass", "Ljava/lang/Class;", "key", "cl", "Ljava/lang/ClassLoader;", "getMethod", "Ljava/lang/reflect/Method;", "getMethods", "", "encodeMethod", "m", "encodeMethods", "methods", "decodeMethod", "raw", "resolveType", "name", "computeFingerprint", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatDexCache {
    private static final String CACHE_SCHEMA_VERSION = "v12";
    private static final String KEY_FINGERPRINT = "_fingerprint";
    private static final String PREF_NAME = "hxd_wechat_dexkit_cache";
    private final String fingerprint;
    private final SharedPreferences sp;

    public WechatDexCache(Application app) {
        this(app, app.getClassLoader());
    }

    public WechatDexCache(Application app, ClassLoader cl) {
        Intrinsics.checkNotNullParameter(app, "app");
        SharedPreferences sharedPreferences = app.getSharedPreferences("hxd_wechat_dexkit_cache", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.sp = sharedPreferences;
        this.fingerprint = computeFingerprint(app, cl);
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final boolean isValid() {
        return Intrinsics.areEqual(this.sp.getString("_fingerprint", null), this.fingerprint);
    }

    public final SharedPreferences.Editor edit() {
        SharedPreferences.Editor editorPutString = this.sp.edit().clear().putString("_fingerprint", this.fingerprint);
        Intrinsics.checkNotNullExpressionValue(editorPutString, "putString(...)");
        return editorPutString;
    }

    public final Class<?> getClass(String key, ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cl, "cl");
        String name = this.sp.getString(key, null);
        if (name != null) {
            if (!(name.length() > 0)) {
                name = null;
            }
            if (name != null) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    WechatDexCache wechatDexCache = this;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass(name));
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                return (Class) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
            }
        }
        return null;
    }

    public final Method getMethod(String key, ClassLoader cl) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cl, "cl");
        String raw = this.sp.getString(key, null);
        if (raw != null) {
            if (!(raw.length() > 0)) {
                raw = null;
            }
            if (raw != null) {
                return decodeMethod(raw, cl);
            }
        }
        return null;
    }

    public final List<Method> getMethods(String key, ClassLoader cl) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cl, "cl");
        String string = this.sp.getString(key, null);
        if (string != null) {
            String raw = string.length() > 0 ? string : null;
            if (raw != null) {
                Iterable iterableSplit$default = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) raw, new char[]{'|'}, false, 0, 6, (Object) null);
                Collection arrayList = new ArrayList();
                Iterator it = iterableSplit$default.iterator();
                while (it.hasNext()) {
                    Method methodDecodeMethod = decodeMethod((String) it.next(), cl);
                    if (methodDecodeMethod != null) {
                        arrayList.add(methodDecodeMethod);
                    }
                }
                return (List) arrayList;
            }
        }
        return CollectionsKt.emptyList();
    }

    public final String encodeMethod(Method m) {
        if (m == null) {
            return "";
        }
        Class<?>[] parameterTypes = m.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        String params = com.qq.xposedtest.KtShim.Arrays.joinToString$default(parameterTypes, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.qq.xposedtest.wechat.WechatDexCache$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatDexCache.encodeMethod$lambda$5((Class) obj);
            }
        }, 30, (Object) null);
        return m.getDeclaringClass().getName() + "#" + m.getName() + "#" + params;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence encodeMethod$lambda$5(Class it) {
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence encodeMethods$lambda$6(WechatDexCache this$0, Method it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.encodeMethod(it);
    }

    public final String encodeMethods(List<Method> methods) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        return com.qq.xposedtest.KtShim.Collections.joinToString$default(methods, "|", null, null, 0, null, new Function1() { // from class: com.qq.xposedtest.wechat.WechatDexCache$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatDexCache.encodeMethods$lambda$6(WechatDexCache.this, (Method) obj);
            }
        }, 30, null);
    }

    private final Method decodeMethod(String raw, ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Method method;
        Class[] clsArr;
        Object objM3559constructorimpl2 = null;
        List parts = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) raw, new char[]{'#'}, false, 3, 2, (Object) null);
        Method method2 = null;
        if (parts.size() < 2) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatDexCache wechatDexCache = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(cl.loadClass((String) parts.get(0)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Class cls = (Class) objM3559constructorimpl;
        if (cls == null) {
            return null;
        }
        String name = (String) parts.get(1);
        String str = (String) CollectionsKt.getOrNull(parts, 2);
        if (str == null) {
            str = "";
        }
        String paramsRaw = str;
        if (paramsRaw.length() == 0) {
            clsArr = new Class[0];
            method = null;
        } else {
            Iterable iterableSplit$default = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) paramsRaw, new char[]{','}, false, 0, 6, (Object) null);
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableSplit$default, 10));
            Iterator it = iterableSplit$default.iterator();
            while (it.hasNext()) {
                Method method3 = method2;
                Class<?> clsResolveType = resolveType((String) it.next(), cl);
                if (clsResolveType == null) {
                    return method3;
                }
                arrayList.add(clsResolveType);
                method2 = method3;
            }
            method = method2;
            Collection list = (List) arrayList;
            clsArr = (Class[]) list.toArray(new Class[0]);
        }
        Class[] paramTypes = clsArr;
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatDexCache wechatDexCache2 = this;
            Method declaredMethod = cls.getDeclaredMethod(name, (Class[]) Arrays.copyOf(paramTypes, paramTypes.length));
            declaredMethod.setAccessible(true);
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(declaredMethod);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = method;
        }
        return (Method) objM3559constructorimpl2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Class<?> resolveType(String name, ClassLoader cl) {
        Object objM3559constructorimpl = null;
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return Double.TYPE;
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return Integer.TYPE;
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return Byte.TYPE;
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return Character.TYPE;
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return Long.TYPE;
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return Void.TYPE;
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return Boolean.TYPE;
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return Float.TYPE;
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return Short.TYPE;
                }
                break;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatDexCache wechatDexCache = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Class.forName(name, false, cl));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        return (Class) objM3559constructorimpl;
    }

    private final String computeFingerprint(Application app, ClassLoader cl) {
        Object objM3559constructorimpl = null;
        long verCode;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        List listSortedWith;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatDexCache wechatDexCache = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(app.getPackageManager().getPackageInfo(app.getPackageName(), 0));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        String strJoinToString$default = null;
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        PackageInfo pi = (PackageInfo) objM3559constructorimpl;
        if (pi == null) {
            verCode = 0;
        } else {
            verCode = Build.VERSION.SDK_INT >= 28 ? pi.getLongVersionCode() : pi.versionCode;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatDexCache wechatDexCache2 = this;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Long.valueOf(new File(app.getApplicationInfo().sourceDir).lastModified()));
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = 0L;
        }
        long apkMod = ((Number) objM3559constructorimpl2).longValue();
        String clInfo = cl != null ? (cl.getClass().getName() + ":" + cl.toString()) : "";
        boolean tinkerActive = clInfo.toLowerCase(java.util.Locale.ROOT).contains("tinker");
        if (!tinkerActive) {
            return "v12|" + verCode + "|" + apkMod + "|tinker_disabled";
        }
        File tinkerDir = new File(app.getDataDir(), "tinker");
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatDexCache wechatDexCache3 = this;
            Object[] objArrListFiles = tinkerDir.listFiles(new FileFilter() { // from class: com.qq.xposedtest.wechat.WechatDexCache$$ExternalSyntheticLambda2
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return WechatDexCache.computeFingerprint$lambda$17$lambda$14(file);
                }
            });
            if (objArrListFiles != null && (listSortedWith = ArraysKt.sortedWith(objArrListFiles, new Comparator() { // from class: com.qq.xposedtest.wechat.WechatDexCache$computeFingerprint$lambda$17$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(Object t, Object t2) {
                    return ComparisonsKt.compareValues(((File) t).getName(), ((File) t2).getName());
                }
            })) != null) {
                strJoinToString$default = com.qq.xposedtest.KtShim.Collections.joinToString$default(listSortedWith, ",", null, null, 0, null, new Function1() { // from class: com.qq.xposedtest.wechat.WechatDexCache$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WechatDexCache.computeFingerprint$lambda$17$lambda$16((File) obj);
                    }
                }, 30, null);
            }
            if (strJoinToString$default == null) {
                strJoinToString$default = "";
            }
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(strJoinToString$default);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        String patches = (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3) ? "" : objM3559constructorimpl3);
        return "v12|" + verCode + "|" + apkMod + "|" + patches;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean computeFingerprint$lambda$17$lambda$14(File f) {
        if (!f.isDirectory()) {
            return false;
        }
        String name = f.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "patch-", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence computeFingerprint$lambda$17$lambda$16(File it) {
        return it.getName() + ":" + it.lastModified();
    }
}
