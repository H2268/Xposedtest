package com.qq.xposedtest.wechat;

import android.app.Application;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.qq.xposedtest.RemotePrefs;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: VoiceText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bJ\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u0012J*\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u0012J\u001e\u0010#\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020\bJ\b\u0010,\u001a\u00020\u0016H\u0002J\u0018\u0010-\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010.\u001a\u00020\u0005H\u0002J*\u0010/\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0012H\u0002J,\u00100\u001a\u00020\u00162\n\u00101\u001a\u0006\u0012\u0002\b\u0003022\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000207H\u0002J\u0010\u00108\u001a\u00020\u00162\u0006\u00109\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010'\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u000e\u0010+\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/qq/xposedtest/wechat/VoiceText;", "", "<init>", "()V", "TAG", "", "EVENT", "OP_START", "", "OP_CANCEL", "cl", "Ljava/lang/ClassLoader;", "prefs", "Lcom/qq/xposedtest/RemotePrefs;", "main", "Landroid/os/Handler;", "cache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "failed", "lock", "init", "", "app", "Landroid/app/Application;", "classLoader", "registerSelfTest", "enabled", "", "known", "msgId", "transcribe", "talker", "fileName", "timeoutMs", "transcribeRecent", "from", "max", "DISK_MAX", "diskFile", "Ljava/io/File;", "getDiskFile", "()Ljava/io/File;", "diskLoaded", "loadDisk", "saveDisk", "text", "viaWechat", "cancel", "evCls", "Ljava/lang/Class;", "reqF", "Ljava/lang/reflect/Field;", "fOp", "publish", "Ljava/lang/reflect/Method;", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceText {
    /* private */ static final int DISK_MAX = 5000;
    /* private */ static final String EVENT = "com.tencent.mm.autogen.events.ExtTranslateVoiceEvent";
    /* private */ static final int OP_CANCEL = 3;
    /* private */ static final int OP_START = 0;
    /* private */ static final String TAG = "hxd_voice";
    /* private */ static ClassLoader cl;
    /* private */ static volatile boolean diskLoaded;
    public static final VoiceText INSTANCE = new VoiceText();
    /* private */ static final RemotePrefs prefs = RemotePrefs.INSTANCE.of("wechat_autoreply");
    /* private */ static final Handler main = new Handler(Looper.getMainLooper());
    /* private */ static final ConcurrentHashMap<Long, String> cache = new ConcurrentHashMap<>();
    /* private */ static final ConcurrentHashMap<Long, Long> failed = new ConcurrentHashMap<>();
    /* private */ static final Object lock = new Object();

    /* private */ VoiceText() {
    }

    public final void init(Application app, ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        cl = classLoader;
        registerSelfTest(app);
    }

    /* private */ final void registerSelfTest(Application app) {
        VoiceText$registerSelfTest$receiver$1 receiver = new VoiceText$registerSelfTest$receiver$1();
        IntentFilter filter = new IntentFilter("com.qq.xposedtest.VOICE_SELFTEST");
        if (Build.VERSION.SDK_INT >= 33) {
            app.registerReceiver(receiver, filter, "android.permission.DUMP", null, 2);
        } else {
            app.registerReceiver(receiver, filter, "android.permission.DUMP", null);
        }
    }

    public final boolean enabled() {
        prefs.reload();
        return prefs.getBoolean("voice_text", true);
    }

    public final String known(long msgId) throws IOException {
        String string;
        if (msgId <= 0) {
            return null;
        }
        loadDisk();
        String str = cache.get(Long.valueOf(msgId));
        if (str != null) {
            return str;
        }
        Cursor cursorQuery = WechatData.INSTANCE.query("SELECT content FROM VoiceTransText WHERE msgId=?", Long.valueOf(msgId));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    String string2 = cursor2.getString(0);
                    if (string2 != null && (string = StringsKt.trim((CharSequence) string2).toString()) != null) {
                        if (!(string.length() > 0)) {
                            string = null;
                        }
                        if (string != null) {
                            cache.put(Long.valueOf(msgId), string);
                            CloseableKt.closeFinally(cursor, null);
                            return string;
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String transcribe$default(VoiceText voiceText, long j, String str, String str2, long j2, int i, Object obj) throws IOException {
        if ((i & 8) != 0) {
            j2 = 20000;
        }
        return voiceText.transcribe(j, str, str2, j2);
    }

    public final String transcribe(long msgId, String talker, String fileName, long timeoutMs) throws IOException {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(talker, "talker");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        String strKnown = known(msgId);
        if (strKnown != null) {
            return strKnown;
        }
        boolean z = true;
        if ((fileName.length() == 0) || !enabled()) {
            return null;
        }
        Long l = failed.get(Long.valueOf(msgId));
        if (l != null) {
            if (System.currentTimeMillis() - l.longValue() < 600000) {
                return null;
            }
        }
        synchronized (lock) {
            String strKnown2 = INSTANCE.known(msgId);
            if (strKnown2 != null) {
                return strKnown2;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            VoiceText voiceText = INSTANCE;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(voiceText.viaWechat(msgId, talker, fileName, timeoutMs));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                INSTANCE.log("转写调用失败 msgId=" + msgId + ": " + thM3562exceptionOrNullimpl);
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            String str = (String) objM3559constructorimpl;
            String str2 = str;
            if (str2 != null && !StringsKt.isBlank(str2)) {
                z = false;
            }
            if (z) {
                failed.put(Long.valueOf(msgId), Long.valueOf(System.currentTimeMillis()));
                INSTANCE.log("转写没有结果 msgId=" + msgId + "（" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms）");
                return null;
            }
            cache.put(Long.valueOf(msgId), str);
            INSTANCE.saveDisk(msgId, str);
            INSTANCE.log("转写成功 msgId=" + msgId + " " + str.length() + " 字（" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms）");
            return str;
        }
    }

    public final int transcribeRecent(String talker, long from, int max) throws IOException {
        Intrinsics.checkNotNullParameter(talker, "talker");
        if (!enabled()) {
            return 0;
        }
        ArrayList todo = new ArrayList();
        Cursor cursorQuery = WechatData.INSTANCE.query("SELECT msgId, imgPath FROM message WHERE talker=? AND type=34 AND createTime>? ORDER BY createTime DESC LIMIT ?", talker, Long.valueOf(from), Integer.valueOf(max));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    Long lValueOf = Long.valueOf(cursor2.getLong(0));
                    String string = cursor2.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    todo.add(TuplesKt.to(lValueOf, string));
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        int n = 0;
        Iterator it = todo.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair pair = (Pair) next;
            long id = ((Number) pair.component1()).longValue();
            String file = (String) pair.component2();
            if (known(id) == null && transcribe$default(this, id, talker, file, 0L, 8, null) != null) {
                n++;
            }
        }
        return n;
    }

    /* private */ final File getDiskFile() {
        return new File(WechatData.INSTANCE.getDir(), "voice_text.tsv");
    }

    /* private */ final void loadDisk() {
        if (diskLoaded) {
            return;
        }
        synchronized (cache) {
            if (diskLoaded) {
                return;
            }
            VoiceText voiceText = INSTANCE;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                File diskFile = voiceText.getDiskFile();
                Unit unit = null;
                if (!diskFile.exists()) {
                    diskFile = null;
                }
                if (diskFile != null) {
                    com.qq.xposedtest.KtShim.Files.forEachLine$default(diskFile, null, new Function1() { // from class: com.qq.xposedtest.wechat.VoiceText$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VoiceText.loadDisk$lambda$15$lambda$14$lambda$13((String) obj);
                        }
                    }, 1, null);
                    unit = Unit.INSTANCE;
                }
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            diskLoaded = true;
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadDisk$lambda$15$lambda$14$lambda$13(String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        int tab = com.qq.xposedtest.KtShim.Strings.indexOf$default((CharSequence) line, '\t', 0, false, 6, (Object) null);
        if (tab > 0) {
            String strSubstring = line.substring(0, tab);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Long longOrNull = StringsKt.toLongOrNull(strSubstring);
            if (longOrNull != null) {
                Long lValueOf = Long.valueOf(longOrNull.longValue());
                ConcurrentHashMap<Long, String> concurrentHashMap = cache;
                String strSubstring2 = line.substring(tab + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                concurrentHashMap.put(lValueOf, strSubstring2);
            }
        }
        return Unit.INSTANCE;
    }

    /* private */ final void saveDisk(long msgId, String text) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            VoiceText voiceText = this;
            synchronized (cache) {
                try {
                    try {
                        File diskFile = voiceText.getDiskFile();
                        try {
                            com.qq.xposedtest.KtShim.Files.appendText$default(diskFile, msgId + "\t" + com.qq.xposedtest.KtShim.Strings.replace$default(com.qq.xposedtest.KtShim.Strings.replace$default(text, '\n', ' ', false, 4, (Object) null), '\t', ' ', false, 4, (Object) null) + "\n", null, 2, null);
                            if (diskFile.length() > 1000000) {
                                com.qq.xposedtest.KtShim.Files.writeText$default(diskFile, com.qq.xposedtest.KtShim.Collections.joinToString$default(CollectionsKt.takeLast(com.qq.xposedtest.KtShim.Files.readLines$default(diskFile, null, 1, null), 5000), "\n", null, "\n", 0, null, null, 58, null), null, 2, null);
                            }
                            Unit unit = Unit.INSTANCE;
                            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Throwable th = th2;
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable ignored) {}
            }
        } catch (Throwable ignored) {}
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:128:0x016f A[EDGE_INSN: B:128:0x016f->B:79:0x016f BREAK  A[LOOP:3: B:54:0x00f3->B:77:0x0164], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0164 A[LOOP:3: B:54:0x00f3->B:77:0x0164, LOOP_END] */
    public final String viaWechat(long msgId, String talker, String fileName, long timeoutMs) throws Exception {
        Object next;
        Method[] declaredMethods;
        Method publish;
        String str;
        Object next2;
        Object next3;
        ClassLoader loader;
        Iterable iterable;
        boolean z = false;
        boolean z2 = false;
        ClassLoader loader2 = cl;
        if (loader2 == null) {
            throw new IllegalStateException("未初始化");
        }
        boolean z3 = false;
        Class<?> cls = Class.forName("com.tencent.mm.autogen.events.ExtTranslateVoiceEvent", false, loader2);
        Iterator it = SequencesKt.generateSequence(cls, (Function1<? super Class<?>, ? extends Class<?>>) new Function1() { // from class: com.qq.xposedtest.wechat.VoiceText$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VoiceText.viaWechat$lambda$18((Class) obj);
            }
        }).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Class) next).getName(), "com.tencent.mm.sdk.event.IEvent"));
        Class cls2 = (Class) next;
        if (cls2 != null && (declaredMethods = cls2.getDeclaredMethods()) != null) {
            int length = declaredMethods.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    publish = null;
                    break;
                }
                publish = declaredMethods[i];
                if (publish.getParameterCount() == 0 && Intrinsics.areEqual(publish.getReturnType(), Boolean.TYPE)) {
                    break;
                }
                i++;
            }
            if (publish != null) {
                publish.setAccessible(true);
                final Method _publish = publish;
                Intrinsics.checkNotNull(cls);
                List evFields = viaWechat$fields(cls);
                Iterator it2 = evFields.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        str = null;
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    Class<?> type = ((Field) next2).getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    Iterable iterableViaWechat$fields = viaWechat$fields(type);
                    str = null;
                    if (!(iterableViaWechat$fields instanceof Collection) || !((Collection) iterableViaWechat$fields).isEmpty()) {
                        Iterator it3 = iterableViaWechat$fields.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z3 = false;
                                break;
                            }
                            if (Intrinsics.areEqual(((Field) it3.next()).getType(), Runnable.class)) {
                                z3 = true;
                                break;
                            }
                        }
                    }
                    if (z3) {
                        break;
                    }
                    z3 = false;
                }
                Field reqF = (Field) next2;
                if (reqF == null) {
                    throw new IllegalStateException("找不到请求字段");
                }
                List list = evFields;
                Iterator it4 = list.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        next3 = str;
                        break;
                    }
                    next3 = it4.next();
                    Field field = (Field) next3;
                    if (Intrinsics.areEqual(field, reqF)) {
                        loader = loader2;
                        iterable = list;
                    } else {
                        Class<?> type2 = field.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                        Iterable iterableViaWechat$fields2 = viaWechat$fields(type2);
                        if ((iterableViaWechat$fields2 instanceof Collection) && ((Collection) iterableViaWechat$fields2).isEmpty()) {
                            loader = loader2;
                            iterable = list;
                            z2 = false;
                        } else {
                            Iterator it5 = iterableViaWechat$fields2.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    loader = loader2;
                                    iterable = list;
                                    z2 = false;
                                    break;
                                }
                                loader = loader2;
                                iterable = list;
                                if (Intrinsics.areEqual(((Field) it5.next()).getType(), Boolean.TYPE)) {
                                    z2 = true;
                                    break;
                                }
                                loader2 = loader;
                                list = (List) iterable;
                            }
                        }
                        z = z2;
                        if (z) {
                            break;
                        }
                        loader2 = loader;
                        list = (List) iterable;
                    }
                    if (z) {
                        break;
                    }
                    loader2 = loader;
                    list = (List) iterable;
                }
                final Field resF = (Field) next3;
                if (resF == null) {
                    throw new IllegalStateException("找不到结果字段");
                }
                Class<?> type3 = reqF.getType();
                Class<?> type4 = resF.getType();
                Class<String> cls3 = String.class;
                Class cls4 = Integer.TYPE;
                Intrinsics.checkNotNull(cls4);
                Intrinsics.checkNotNull(type3);
                Field fPath = viaWechat$named(type3, "a", cls3);
                Field fId = viaWechat$named(type3, "b", cls3);
                Field fOp = viaWechat$named(type3, "c", cls4);
                Field fScene = viaWechat$named(type3, "f", cls4);
                Field fTalker = viaWechat$named(type3, "g", cls3);
                Iterator it6 = viaWechat$fields(type3).iterator();
                while (true) {
                    Class<?> cls5 = type3;
                    if (!it6.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    Object next4 = it6.next();
                    Class<?> cls6 = type4;
                    List evFields2 = evFields;
                    if (Intrinsics.areEqual(((Field) next4).getType(), Runnable.class)) {
                        Field fCb = (Field) next4;
                        Intrinsics.checkNotNull(cls6);
                        Iterable iterableViaWechat$fields3 = viaWechat$fields(cls6);
                        for (Object obj : iterableViaWechat$fields3) {
                            Iterable iterable2 = iterableViaWechat$fields3;
                            if (Intrinsics.areEqual(((Field) obj).getType(), cls3)) {
                                final Field fText = (Field) obj;
                                Iterable iterableViaWechat$fields4 = viaWechat$fields(cls6);
                                for (Object obj2 : iterableViaWechat$fields4) {
                                    Iterable iterable3 = iterableViaWechat$fields4;
                                    Class<?> type5 = ((Field) obj2).getType();
                                    Class<String> cls7 = cls3;
                                    Class str2 = Boolean.TYPE;
                                    if (Intrinsics.areEqual(type5, str2)) {
                                        final Field fDone = (Field) obj2;
                                        final Object ev = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                                        Object req = reqF.get(ev);
                                        Intrinsics.checkNotNull(req);
                                        final CountDownLatch latch = new CountDownLatch(1);
                                        final Ref.ObjectRef result = new Ref.ObjectRef();
                                        fId.set(req, String.valueOf(msgId));
                                        fPath.set(req, fileName);
                                        fTalker.set(req, talker);
                                        fOp.setInt(req, 0);
                                        fScene.setInt(req, 0);
                                        fCb.set(req, new Runnable() { // from class: com.qq.xposedtest.wechat.VoiceText$$ExternalSyntheticLambda3
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                VoiceText.viaWechat$lambda$33(resF, ev, fDone, result, fText, latch);
                                            }
                                        });
                                        main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.VoiceText$$ExternalSyntheticLambda4
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                VoiceText.viaWechat$lambda$36(_publish, ev, latch);
                                            }
                                        });
                                        if (latch.await(timeoutMs, TimeUnit.MILLISECONDS)) {
                                            return (String) result.element;
                                        }
                                        log("转写超时 msgId=" + msgId + "，取消");
                                        cancel(cls, reqF, fOp, publish);
                                        return str;
                                    }
                                    iterableViaWechat$fields4 = iterable3;
                                    cls3 = cls7;
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                            iterableViaWechat$fields3 = iterable2;
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    type3 = cls5;
                    type4 = cls6;
                    evFields = evFields2;
                }
            }
        }
        throw new IllegalStateException("找不到 IEvent 的发布方法");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class viaWechat$lambda$18(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getSuperclass();
    }

    /* private */ static final List<Field> viaWechat$fields(Class<?> cls) {
        Field[] declaredFields = cls.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        Collection arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        Iterable iterable = (List) arrayList;
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ((Field) it.next()).setAccessible(true);
        }
        return (List) iterable;
    }

    /* private */ static final Field viaWechat$named(Class<?> cls, String name, Class<?> cls2) {
        Object next;
        Field field;
        Iterator it = viaWechat$fields(cls).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            field = (Field) next;
        } while (!(Intrinsics.areEqual(field.getName(), name) && Intrinsics.areEqual(field.getType(), cls2)));
        Field field2 = (Field) next;
        if (field2 != null) {
            return field2;
        }
        throw new IllegalStateException("字段 " + name + " 对不上（微信版本变了？）");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    public static final void viaWechat$lambda$33(Field $resF, Object $ev, Field $fDone, Ref.ObjectRef $result, Field $fText, CountDownLatch $latch) {
        VoiceText voiceText = INSTANCE;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Object obj = $resF.get($ev);
            if (obj == null) {
                return;
            }
            if ($fDone.getBoolean(obj)) {
                Object obj2 = $fText.get(obj);
                String str = obj2 instanceof String ? (String) obj2 : null;
                $result.element = str != null ? StringsKt.trim((CharSequence) str).toString() : 0;
                $latch.countDown();
            }
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void viaWechat$lambda$36(Method $publish, Object $ev, CountDownLatch $latch) {
        Object objM3559constructorimpl = null;
        VoiceText voiceText = INSTANCE;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl($publish.invoke($ev, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("发布转写事件失败: " + thM3562exceptionOrNullimpl);
            $latch.countDown();
        }
    }

    /* private */ final void cancel(final Class<?> evCls, final Field reqF, final Field fOp, final Method publish) {
        main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.VoiceText$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VoiceText.cancel$lambda$38(evCls, fOp, reqF, publish);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancel$lambda$38(Class $evCls, Field $fOp, Field $reqF, Method $publish) {
        VoiceText voiceText = INSTANCE;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Object objNewInstance = $evCls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            $fOp.setInt($reqF.get(objNewInstance), 3);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl($publish.invoke(objNewInstance, new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        XposedBridge.log("[hxd_voice] " + msg);
        WechatData.INSTANCE.runLog("语音", msg);
    }
}
