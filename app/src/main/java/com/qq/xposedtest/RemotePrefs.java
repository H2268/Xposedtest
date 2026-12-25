package com.qq.xposedtest;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.util.Xml;
import de.robv.android.xposed.XSharedPreferences;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: RemotePrefs.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 52\u00020\u0001:\u00015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u001a\u0010\u001c\u001a\u00020\u00162\u0010\u0010\u001d\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u001eH\u0002J\u0012\u0010\u001f\u001a\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030 H\u0016J\u001e\u0010!\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0003H\u0016J*\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010%2\b\u0010\"\u001a\u0004\u0018\u00010\u00032\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010%H\u0016J\u001a\u0010'\u001a\u00020(2\b\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020(H\u0016J\u001a\u0010)\u001a\u00020*2\b\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020*H\u0016J\u001a\u0010+\u001a\u00020,2\b\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020,H\u0016J\u001a\u0010-\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\u0018H\u0016J\u0013\u0010.\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010/\u001a\u000200H\u0016J\u0012\u00101\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u000103H\u0016J\u0012\u00104\u001a\u00020\u00162\b\u00102\u001a\u0004\u0018\u000103H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u00066"}, d2 = {"Lcom/qq/xposedtest/RemotePrefs;", "Landroid/content/SharedPreferences;", "fileName", "", "<init>", "(Ljava/lang/String;)V", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "lastSuccessMs", "Ljava/util/concurrent/atomic/AtomicLong;", "lastAttemptMs", "lastErrorLogMs", "syncing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "xsp", "Lde/robv/android/xposed/XSharedPreferences;", "getXsp", "()Lde/robv/android/xposed/XSharedPreferences;", "xsp$delegate", "Lkotlin/Lazy;", "reload", "", "isMainThread", "", "ensureFresh", "scheduleAsyncSync", "syncNow", "applySnapshot", "snapshot", "", "getAll", "", "getString", "key", "defValue", "getStringSet", "", "defValues", "getInt", "", "getLong", "", "getFloat", "", "getBoolean", "contains", "edit", "Landroid/content/SharedPreferences$Editor;", "registerOnSharedPreferenceChangeListener", "listener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "unregisterOnSharedPreferenceChangeListener", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemotePrefs implements SharedPreferences {
    private static final long FAIL_BACKOFF_MS = 5000;
    private static final long LOG_THROTTLE_MS = 60000;
    private static final long RELOAD_MIN_INTERVAL_MS = 500;
    private static final long SYNC_TTL_MS = 3000;
    private static final String TAG = "RemotePrefs";
    private final ConcurrentHashMap<String, Object> cache;
    private final String fileName;
    private final AtomicLong lastAttemptMs;
    private final AtomicLong lastErrorLogMs;
    private final AtomicLong lastSuccessMs;
    private final AtomicBoolean syncing;

    /* JADX INFO: renamed from: xsp$delegate, reason: from kotlin metadata */
    private final Lazy xsp;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, RemotePrefs> instances = new ConcurrentHashMap<>();
    private static final ExecutorService executor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.RemotePrefs$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return RemotePrefs.executor$lambda$12(runnable);
        }
    });
    private static final Lazy<String> processName$delegate = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.RemotePrefs$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RemotePrefs.processName_delegate$lambda$14();
        }
    });
    private static final Lazy<Boolean> isSystemServer$delegate = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.RemotePrefs$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(RemotePrefs.isSystemServer_delegate$lambda$15());
        }
    });

    public /* synthetic */ RemotePrefs(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    private RemotePrefs(String fileName) {
        this.fileName = fileName;
        this.cache = new ConcurrentHashMap<>();
        this.lastSuccessMs = new AtomicLong(0L);
        this.lastAttemptMs = new AtomicLong(0L);
        this.lastErrorLogMs = new AtomicLong(0L);
        this.syncing = new AtomicBoolean(false);
        this.xsp = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.RemotePrefs$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RemotePrefs.xsp_delegate$lambda$2(RemotePrefs.this);
            }
        });
    }

    /* JADX INFO: compiled from: RemotePrefs.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0005H\u0007J\u001c\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010!2\u0006\u0010\"\u001a\u00020#H\u0002J\n\u0010$\u001a\u0004\u0018\u00010\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0016\u0010\u0018¨\u0006%"}, d2 = {"Lcom/qq/xposedtest/RemotePrefs$Companion;", "", "<init>", "()V", "TAG", "", "SYNC_TTL_MS", "", "RELOAD_MIN_INTERVAL_MS", "FAIL_BACKOFF_MS", "LOG_THROTTLE_MS", "instances", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/qq/xposedtest/RemotePrefs;", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "processName", "getProcessName", "()Ljava/lang/String;", "processName$delegate", "Lkotlin/Lazy;", "isSystemServer", "", "()Z", "isSystemServer$delegate", "of", "fileName", "openModulePrefs", "Landroid/content/SharedPreferences;", "ctx", "Landroid/content/Context;", "readPrefsXml", "", "file", "Ljava/io/File;", "obtainContext", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String getProcessName() {
            return (String) RemotePrefs.processName$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isSystemServer() {
            return ((Boolean) RemotePrefs.isSystemServer$delegate.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RemotePrefs of$lambda$0(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new RemotePrefs(it, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final RemotePrefs of$lambda$1(Function1 $tmp0, Object p0) {
            return (RemotePrefs) $tmp0.invoke(p0);
        }

        @JvmStatic
        public final RemotePrefs of(String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            ConcurrentHashMap concurrentHashMap = RemotePrefs.instances;
            final Function1 function1 = new Function1() { // from class: com.qq.xposedtest.RemotePrefs$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RemotePrefs.Companion.of$lambda$0((String) obj);
                }
            };
            Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(fileName, new Function() { // from class: com.qq.xposedtest.RemotePrefs$Companion$$ExternalSyntheticLambda1
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return RemotePrefs.Companion.of$lambda$1(function1, obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "computeIfAbsent(...)");
            return (RemotePrefs) objComputeIfAbsent;
        }

        @JvmStatic
        public final SharedPreferences openModulePrefs(Context ctx, String fileName) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                SharedPreferences worldSp = ctx.getSharedPreferences(fileName, 1);
                if (worldSp.getAll().isEmpty()) {
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        Companion companion2 = this;
                        File file = new File(new File(ctx.getApplicationInfo().dataDir, "shared_prefs"), fileName + ".xml");
                        if (file.isFile() && file.canRead()) {
                            Map<String, Object> prefsXml = companion2.readPrefsXml(file);
                            if (!prefsXml.isEmpty()) {
                                SharedPreferences.Editor editorEdit = worldSp.edit();
                                for (Map.Entry<String, Object> entry : prefsXml.entrySet()) {
                                    String key = entry.getKey();
                                    Object value = entry.getValue();
                                    if (value instanceof Boolean) {
                                        editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                                    } else if (value instanceof Integer) {
                                        editorEdit.putInt(key, ((Number) value).intValue());
                                    } else if (value instanceof Long) {
                                        editorEdit.putLong(key, ((Number) value).longValue());
                                    } else if (value instanceof Float) {
                                        editorEdit.putFloat(key, ((Number) value).floatValue());
                                    } else if (value instanceof String) {
                                        editorEdit.putString(key, (String) value);
                                    } else if (value instanceof Set) {
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        for (Object obj : (Set) value) {
                                            if (obj instanceof String) {
                                                linkedHashSet.add(obj);
                                            }
                                        }
                                        editorEdit.putStringSet(key, linkedHashSet);
                                    }
                                }
                                editorEdit.apply();
                            }
                        }
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                }
                Intrinsics.checkNotNull(worldSp);
                return worldSp;
            } catch (SecurityException e) {
                SharedPreferences sharedPreferences = ctx.getSharedPreferences(fileName, 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                return sharedPreferences;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private final Map<String, Object> readPrefsXml(File file) throws IOException {
            String attributeValue;
            Integer intOrNull;
            String attributeValue2;
            Long longOrNull;
            String attributeValue3;
            Boolean booleanStrictOrNull;
            String attributeValue4;
            Float floatOrNull;
            LinkedHashMap result = new LinkedHashMap();
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(fileInputStream, "UTF-8");
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(null, "name");
                        String str = attributeValue5;
                        if (!(str == null || str.length() == 0) && name != null) {
                            switch (name.hashCode()) {
                                case -891985903:
                                    if (name.equals("string")) {
                                        result.put(attributeValue5, xmlPullParserNewPullParser.nextText());
                                    }
                                    break;
                                case 104431:
                                    if (name.equals("int") && (attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "value")) != null && (intOrNull = StringsKt.toIntOrNull(attributeValue)) != null) {
                                        result.put(attributeValue5, Integer.valueOf(intOrNull.intValue()));
                                    }
                                    break;
                                case 113762:
                                    if (name.equals("set")) {
                                        LinkedHashSet linkedHashSet = new LinkedHashSet();
                                        int next = xmlPullParserNewPullParser.next();
                                        while ((next != 3 || !Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "set")) && next != 1) {
                                            if (next == 2 && Intrinsics.areEqual(xmlPullParserNewPullParser.getName(), "string")) {
                                                linkedHashSet.add(xmlPullParserNewPullParser.nextText());
                                            }
                                            next = xmlPullParserNewPullParser.next();
                                        }
                                        result.put(attributeValue5, linkedHashSet);
                                    }
                                    break;
                                case 3327612:
                                    if (name.equals("long") && (attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(null, "value")) != null && (longOrNull = StringsKt.toLongOrNull(attributeValue2)) != null) {
                                        result.put(attributeValue5, Long.valueOf(longOrNull.longValue()));
                                    }
                                    break;
                                case 64711720:
                                    if (name.equals("boolean") && (attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(null, "value")) != null && (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(attributeValue3)) != null) {
                                        result.put(attributeValue5, Boolean.valueOf(booleanStrictOrNull.booleanValue()));
                                    }
                                    break;
                                case 97526364:
                                    if (name.equals("float") && (attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(null, "value")) != null && (floatOrNull = StringsKt.toFloatOrNull(attributeValue4)) != null) {
                                        result.put(attributeValue5, Float.valueOf(floatOrNull.floatValue()));
                                    }
                                    break;
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(fileInputStream, null);
                return result;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(fileInputStream, th);
                    if (th2 instanceof RuntimeException) throw (RuntimeException) th2;
                    if (th2 instanceof Error) throw (Error) th2;
                    throw new RuntimeException(th2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Context obtainContext() {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Companion companion2 = this;
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
                Context context = objInvoke instanceof Context ? (Context) objInvoke : null;
                if (context != null) {
                    return context;
                }
                Object objInvoke2 = cls.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);
                if (objInvoke2 == null) {
                    return null;
                }
                Object objInvoke3 = cls.getMethod("getSystemContext", new Class[0]).invoke(objInvoke2, new Object[0]);
                Context context2 = objInvoke3 instanceof Context ? (Context) objInvoke3 : null;
                if (context2 != null) {
                    return context2;
                }
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread executor$lambda$12(Runnable r) {
        Thread thread = new Thread(r, "xposed-remote-prefs");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processName_delegate$lambda$14() {
        Object objM3559constructorimpl = null;
        Companion companion = INSTANCE;
        try {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Object objInvoke = Class.forName("android.app.ActivityThread").getMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            if (str == null) {
                str = "";
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? "" : objM3559constructorimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isSystemServer_delegate$lambda$15() {
        if (Process.myUid() != 1000) {
            return false;
        }
        if (!Intrinsics.areEqual(INSTANCE.getProcessName(), "android") && !Intrinsics.areEqual(INSTANCE.getProcessName(), "system_server")) {
            if (!(INSTANCE.getProcessName().length() == 0)) {
                return false;
            }
        }
        return true;
    }

    @JvmStatic
    public static final RemotePrefs of(String fileName) {
        return INSTANCE.of(fileName);
    }

    @JvmStatic
    public static final SharedPreferences openModulePrefs(Context ctx, String fileName) {
        return INSTANCE.openModulePrefs(ctx, fileName);
    }

    private final XSharedPreferences getXsp() {
        return (XSharedPreferences) this.xsp.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final XSharedPreferences xsp_delegate$lambda$2(RemotePrefs this$0) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XSharedPreferences xSharedPreferences = new XSharedPreferences("com.qq.xposedtest", this$0.fileName);
            xSharedPreferences.makeWorldReadable();
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(xSharedPreferences);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        return (XSharedPreferences) objM3559constructorimpl;
    }

    public final void reload() {
        long now = System.currentTimeMillis();
        if (INSTANCE.isSystemServer() || isMainThread()) {
            scheduleAsyncSync();
        } else if (now - this.lastSuccessMs.get() >= 500) {
            syncNow();
        }
    }

    private final boolean isMainThread() {
        return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
    }

    private final void ensureFresh() {
        long now = System.currentTimeMillis();
        long lastOk = this.lastSuccessMs.get();
        long lastTry = this.lastAttemptMs.get();
        if (lastOk != 0) {
            if (now - lastOk >= 3000 && now - lastTry >= 3000) {
                scheduleAsyncSync();
                return;
            }
            return;
        }
        if (now - lastTry >= 5000 || lastTry == 0) {
            if (!INSTANCE.isSystemServer() && !isMainThread()) {
                syncNow();
            } else {
                scheduleAsyncSync();
            }
        }
    }

    private final void scheduleAsyncSync() {
        if (this.syncing.compareAndSet(false, true)) {
            try {
                executor.execute(new Runnable() { // from class: com.qq.xposedtest.RemotePrefs$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        RemotePrefs.scheduleAsyncSync$lambda$3(RemotePrefs.this);
                    }
                });
            } catch (Throwable th) {
                this.syncing.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleAsyncSync$lambda$3(RemotePrefs this$0) {
        try {
            this$0.syncNow();
        } finally {
            this$0.syncing.set(false);
        }
    }

    private final void syncNow() {
        Bundle res;
        Bundle data;
        HashSet hashSet;
        long now = System.currentTimeMillis();
        this.lastAttemptMs.set(now);
        Context ctx = INSTANCE.obtainContext();
        if (ctx != null) {
            try {
                if (Intrinsics.areEqual(ctx.getPackageName(), "com.qq.xposedtest")) {
                    Map<String, ?> all = INSTANCE.openModulePrefs(ctx, this.fileName).getAll();
                    Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
                    applySnapshot(all);
                    this.lastSuccessMs.set(System.currentTimeMillis());
                    return;
                }
            } catch (Throwable t) {
                long prev = this.lastErrorLogMs.get();
                if (now - prev >= 60000 && this.lastErrorLogMs.compareAndSet(prev, now)) {
                    try {
                        Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        XposedBridge.log("[RemotePrefs] 读取 " + this.fileName + " 失败 (proc=" + INSTANCE.getProcessName() + "): " + t);
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        return;
                    } catch (Throwable th) {
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        return;
                    }
                }
                return;
            }
        }
        XSharedPreferences sp = getXsp();
        if (sp != null) {
            sp.reload();
            Map<String, ?> all2 = sp.getAll();
            if (all2 != null && !all2.isEmpty()) {
                applySnapshot(all2);
                this.lastSuccessMs.set(System.currentTimeMillis());
                return;
            }
        }
        if (ctx != null && (res = ctx.getContentResolver().call(PrefsProvider.INSTANCE.getCONTENT_URI(), "getAll", this.fileName, (Bundle) null)) != null && (data = res.getBundle("data")) != null) {
            ArrayList<String> stringArrayList = res.getStringArrayList("string_set_keys");
            java.util.Set setKeys = (stringArrayList == null || (hashSet = CollectionsKt.toHashSet(stringArrayList)) == null) ? SetsKt.emptySet() : hashSet;
            HashMap map = new HashMap();
            for (String key : data.keySet()) {
                Object value = data.get(key);
                if (value != null) {
                    if (setKeys.contains(key) && (value instanceof ArrayList)) {
                        LinkedHashSet set = new LinkedHashSet(((ArrayList) value).size());
                        Iterator it = ((ArrayList) value).iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object item = it.next();
                            if (item instanceof String) {
                                set.add(item);
                            }
                        }
                        map.put(key, set);
                    } else {
                        map.put(key, value);
                    }
                }
            }
            applySnapshot(map);
            this.lastSuccessMs.set(System.currentTimeMillis());
        }
    }

    private final void applySnapshot(Map<String, ?> snapshot) {
        HashSet newKeys = new HashSet(snapshot.size());
        for (Map.Entry<String, ?> entry : snapshot.entrySet()) {
            String k = entry.getKey();
            Object v = entry.getValue();
            if (v != null) {
                this.cache.put(k, v);
                newKeys.add(k);
            }
        }
        for (String str : this.cache.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            String existing = str;
            if (!newKeys.contains(existing)) {
                this.cache.remove(existing);
            }
        }
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        ensureFresh();
        return new HashMap(this.cache);
    }

    @Override // android.content.SharedPreferences
    public String getString(String key, String defValue) {
        ensureFresh();
        Object obj = key != null ? this.cache.get(key) : null;
        String str = obj instanceof String ? (String) obj : null;
        return str == null ? defValue : str;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String key, Set<String> defValues) {
        ensureFresh();
        Object obj = key != null ? this.cache.get(key) : null;
        Set set = obj instanceof Set ? (Set) obj : null;
        return set != null ? new LinkedHashSet(set) : defValues;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String key, int defValue) {
        ensureFresh();
        Object obj = key != null ? this.cache.get(key) : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        return num != null ? num.intValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String key, long defValue) {
        ensureFresh();
        Object obj = key != null ? this.cache.get(key) : null;
        Long l = obj instanceof Long ? (Long) obj : null;
        return l != null ? l.longValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String key, float defValue) {
        ensureFresh();
        Object obj = key != null ? this.cache.get(key) : null;
        Float f = obj instanceof Float ? (Float) obj : null;
        return f != null ? f.floatValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String key, boolean defValue) {
        ensureFresh();
        Object obj = key != null ? this.cache.get(key) : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        return bool != null ? bool.booleanValue() : defValue;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String key) {
        ensureFresh();
        return key != null && this.cache.containsKey(key);
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        throw new UnsupportedOperationException("RemotePrefs is read-only");
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener listener) {
    }
}
