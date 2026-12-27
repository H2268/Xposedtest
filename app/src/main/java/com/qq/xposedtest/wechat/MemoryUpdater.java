package com.qq.xposedtest.wechat;

import com.qq.xposedtest.AutoReplyPrefs;
import com.qq.xposedtest.RemotePrefs;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MemoryUpdater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0001H\u0002J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/qq/xposedtest/wechat/MemoryUpdater;", "", "insertMethod", "Ljava/lang/reflect/Method;", "<init>", "(Ljava/lang/reflect/Method;)V", "prefs", "Lcom/qq/xposedtest/RemotePrefs;", "install", "", "onInsert", "msg", "autoUpdate", "talker", "", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MemoryUpdater {
    public static final int DEEP_BATCH = 400;
    private final Method insertMethod;
    private final RemotePrefs prefs = RemotePrefs.INSTANCE.of("wechat_autoreply");

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.wechat.MemoryUpdater$$ExternalSyntheticLambda0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MemoryUpdater.scheduler$lambda$5(runnable);
        }
    });
    private static final HashMap<String, Integer> seen = new HashMap<>();
    private static final Object lock = new Object();
    private static final ConcurrentHashMap<String, AtomicBoolean> deepRunning = new ConcurrentHashMap<>();
    private static final ExecutorService deepExec = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.wechat.MemoryUpdater$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return MemoryUpdater.deepExec$lambda$6(runnable);
        }
    });

    public MemoryUpdater(Method insertMethod) {
        this.insertMethod = insertMethod;
    }

    public final void install() {
        Method im = this.insertMethod;
        if (im == null) {
            return;
        }
        XposedBridge.hookMethod(im, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.MemoryUpdater.install.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                MemoryUpdater memoryUpdater = MemoryUpdater.this;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Object[] args = param.args;
                    Intrinsics.checkNotNullExpressionValue(args, "args");
                    Object orNull = ArraysKt.getOrNull(args, 0);
                    if (orNull == null) {
                        return;
                    }
                    memoryUpdater.onInsert(orNull);
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        INSTANCE.log("记忆自动更新已安装");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInsert(Object msg) {
        int iIntValue;
        Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_talker");
        final String talker = fieldValue instanceof String ? (String) fieldValue : null;
        if (talker == null) {
            return;
        }
        Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_createTime");
        Long l = fieldValue2 instanceof Long ? (Long) fieldValue2 : null;
        if (l == null) {
            return;
        }
        long createTime = l.longValue();
        if ((talker.length() == 0) || Intrinsics.areEqual(talker, "filehelper") || System.currentTimeMillis() - createTime > 120000 || !WechatData.INSTANCE.hasMemory(talker)) {
            return;
        }
        synchronized (seen) {
            Integer num = seen.get(talker);
            iIntValue = (num != null ? num.intValue() : 0) + 1;
            seen.put(talker, Integer.valueOf(iIntValue));
        }
        if (iIntValue % 20 == 0) {
            scheduler.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.MemoryUpdater$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    MemoryUpdater.this.autoUpdate(talker);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void autoUpdate(String talker) {
        try {
            autoUpdateInner(talker);
        } catch (Throwable ignored) {}
    }

    private final void autoUpdateInner(String talker) throws Exception {
        WechatData.Memory mem;
        int n;
        Object objM3559constructorimpl = null;
        this.prefs.reload();
        if (this.prefs.getBoolean("memory_auto", true) && (mem = WechatData.INSTANCE.loadMemory(talker)) != null && (n = WechatData.INSTANCE.countSince(talker, mem.getLastMsgTime())) >= 200) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                MemoryUpdater memoryUpdater = this;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Companion.update$default(INSTANCE, talker, false, 2, null));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(objM3559constructorimpl)) {
                INSTANCE.log("自动更新记忆 " + talker + "（" + n + " 条新消息）");
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl == null) {
                return;
            }
            INSTANCE.log("自动更新记忆失败 " + talker + ": " + thM3562exceptionOrNullimpl);
        }
    }

    /* JADX INFO: compiled from: MemoryUpdater.kt */
    @Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0011J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\tJ\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\tJ(\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u001f2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010!\u001a\u00020 JR\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\u00112\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0%2\u0018\u0010&\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0(\u0012\u0004\u0012\u00020\u000e0'JB\u0010)\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0%H\u0002J*\u0010+\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\t2\u001a\u0010&\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\t0(\u0012\u0004\u0012\u00020\u000e0'R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0007\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u0006*\u0004\u0018\u00010\u001c0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/qq/xposedtest/wechat/MemoryUpdater$Companion;", "", "<init>", "()V", "scheduler", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "seen", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "lock", "log", "", "msg", "blocked", "", "p", "Lcom/qq/xposedtest/RemotePrefs;", "talker", "update", "rebuild", "DEEP_BATCH", "deepRunning", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "deepExec", "Ljava/util/concurrent/ExecutorService;", "stopDeep", "deepEstimate", "Lkotlin/Triple;", "", "from", "deepBuild", "resume", "progress", "Lkotlin/Function2;", "done", "Lkotlin/Function1;", "Lkotlin/Result;", "deepInner", "stop", "updateNow", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void log(String msg) {
            XposedBridge.log("[hxd_memory] " + msg);
            WechatData.INSTANCE.runLog("记忆", msg);
        }

        private final boolean blocked(RemotePrefs p, String talker) {
            String string = p.getString("never", "");
            Set<String> never = AutoReplyPrefs.parseNever(string != null ? string : "");
            if (!never.contains(talker)) {
                WechatData wechatData = WechatData.INSTANCE;
                Intrinsics.checkNotNull(never);
                if (!wechatData.resolveAll(never).contains(talker)) {
                    return false;
                }
            }
            return true;
        }

        public static /* synthetic */ String update$default(Companion companion, String str, boolean z, int i, Object obj) throws Exception {
            if ((i & 2) != 0) {
                z = false;
            }
            return companion.update(str, z);
        }

        public final String update(String talker, boolean rebuild) throws Exception {
            String text;
            Intrinsics.checkNotNullParameter(talker, "talker");
            synchronized (MemoryUpdater.lock) {
                if (MemoryUpdater.deepRunning.containsKey(talker)) {
                    return null;
                }
                RemotePrefs remotePrefsOf = RemotePrefs.INSTANCE.of("wechat_autoreply");
                remotePrefsOf.reload();
                if (MemoryUpdater.INSTANCE.blocked(remotePrefsOf, talker)) {
                    throw new IllegalStateException("对方在「永不」名单里，不更新记忆");
                }
                ClaudeReplier.Llm llm = new ClaudeReplier.Llm(AutoReplyPrefs.llm(remotePrefsOf, "memory"), AutoReplyPrefs.effort(remotePrefsOf, "memory"));
                String key = llm.key;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                if (StringsKt.isBlank(key)) {
                    throw new IllegalStateException("当前服务商还没填 API key");
                }
                WechatData.Memory memoryLoadMemory = rebuild ? null : WechatData.INSTANCE.loadMemory(talker);
                boolean z = true;
                if (memoryLoadMemory != null && memoryLoadMemory.getDeepPending()) {
                    throw new IllegalStateException("深度建档还没读完，先在「看记忆」里点「继续深度建档」");
                }
                long lastMsgTime = memoryLoadMemory != null ? memoryLoadMemory.getLastMsgTime() : 0L;
                if (memoryLoadMemory != null && WechatData.INSTANCE.countSince(talker, lastMsgTime) == 0) {
                    return null;
                }
                boolean zEndsWith$default = com.qq.xposedtest.KtShim.Strings.endsWith$default(talker, "@chatroom", false, 2, (Object) null);
                String strDisplayName = WechatData.INSTANCE.displayName(talker);
                Triple<String, Long, Integer> tripleHistory = WechatData.INSTANCE.history(talker, zEndsWith$default, memoryLoadMemory != null ? Long.valueOf(memoryLoadMemory.getLastMsgTime()) : null, zEndsWith$default ? 200 : 400, 200, 10);
                String strComponent1 = tripleHistory.component1();
                long jLongValue = tripleHistory.component2().longValue();
                if (memoryLoadMemory == null || (text = memoryLoadMemory.getText()) == null) {
                    text = "";
                }
                if (memoryLoadMemory == null || !memoryLoadMemory.getDeep()) {
                    z = false;
                }
                String strUpdateMemory = ClaudeReplier.updateMemory(llm, strDisplayName, zEndsWith$default, text, strComponent1, z);
                Intrinsics.checkNotNull(strUpdateMemory);
                if (StringsKt.isBlank(strUpdateMemory)) {
                    throw new IllegalStateException("模型没返回记忆");
                }
                WechatData.INSTANCE.saveMemory(talker, strDisplayName, strUpdateMemory, Math.max(jLongValue, lastMsgTime), rebuild ? false : null, rebuild ? false : null);
                return strUpdateMemory;
            }
        }

        public final boolean deepRunning(String talker) {
            Intrinsics.checkNotNullParameter(talker, "talker");
            return MemoryUpdater.deepRunning.containsKey(talker);
        }

        public final void stopDeep(String talker) {
            Intrinsics.checkNotNullParameter(talker, "talker");
            AtomicBoolean atomicBoolean = (AtomicBoolean) MemoryUpdater.deepRunning.get(talker);
            if (atomicBoolean != null) {
                atomicBoolean.set(true);
            }
        }

        public final Triple<Integer, Long, Integer> deepEstimate(String talker, long from) throws IOException {
            Intrinsics.checkNotNullParameter(talker, "talker");
            Pair<Integer, Long> pairSizeAfter = WechatData.INSTANCE.sizeAfter(talker, from);
            int n = pairSizeAfter.component1().intValue();
            long chars = pairSizeAfter.component2().longValue();
            return new Triple<>(Integer.valueOf(n), Long.valueOf(chars), Integer.valueOf(((n + 400) - 1) / 400));
        }

        public final void deepBuild(final String talker, final long from, final boolean resume, final Function2<? super Integer, ? super Integer, Unit> progress, final Function1<? super Result<String>, Unit> done) {
            Intrinsics.checkNotNullParameter(talker, "talker");
            Intrinsics.checkNotNullParameter(progress, "progress");
            Intrinsics.checkNotNullParameter(done, "done");
            final AtomicBoolean stop = new AtomicBoolean(false);
            if (MemoryUpdater.deepRunning.putIfAbsent(talker, stop) == null) {
                MemoryUpdater.deepExec.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.MemoryUpdater$Companion$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        MemoryUpdater.Companion.deepBuild$lambda$3(talker, done, from, resume, stop, progress);
                    }
                });
            } else {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                ((Function1) done).invoke(com.qq.xposedtest.KtShim.Result.m3558boximpl(com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(new IllegalStateException("已经在建档了")))));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void deepBuild$lambda$3(String $talker, Function1 $done, long $from, boolean $resume, AtomicBoolean $stop, Function2 $progress) {
            String $talker2;
            Throwable th;
            Object result = null;
            Companion companion = MemoryUpdater.INSTANCE;
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                $talker2 = $talker;
                try {
                    result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(companion.deepInner($talker2, $from, $resume, $stop, $progress));
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th3) {
                $talker2 = $talker;
                th = th3;
            }
            MemoryUpdater.deepRunning.remove($talker2);
            ((Function1) $done).invoke(com.qq.xposedtest.KtShim.Result.m3558boximpl(result));
        }

        private final String deepInner(String talker, long from, boolean resume, AtomicBoolean stop, Function2<? super Integer, ? super Integer, Unit> progress) throws Exception {
            boolean group;
            String strJoinToString$default;
            long cursor;
            String text;
            Iterable iterableLines;
            String name;
            String str;
            int batch;
            String strDeepMemoryBatch;
            String str2 = talker;
            RemotePrefs remotePrefsOf = RemotePrefs.INSTANCE.of("wechat_autoreply");
            remotePrefsOf.reload();
            if (blocked(remotePrefsOf, str2)) {
                throw new IllegalStateException("对方在「永不」名单里，不建档");
            }
            ClaudeReplier.Llm llm = new ClaudeReplier.Llm(AutoReplyPrefs.llm(remotePrefsOf, "memory"), AutoReplyPrefs.effort(remotePrefsOf, "memory"));
            String key = llm.key;
            Intrinsics.checkNotNullExpressionValue(key, "key");
            if (StringsKt.isBlank(key)) {
                throw new IllegalStateException("当前服务商还没填 API key");
            }
            boolean group2 = com.qq.xposedtest.KtShim.Strings.endsWith$default(str2, "@chatroom", false, 2, (Object) null);
            String name2 = WechatData.INSTANCE.displayName(str2);
            WechatData.Memory old = WechatData.INSTANCE.loadMemory(str2);
            Object memory = null;
            long cursor2 = 0;
            if (resume && old != null && old.getDeepPending()) {
                strJoinToString$default = old.getText();
                cursor = old.getLastMsgTime();
                group = group2;
            } else {
                if (old == null || (text = old.getText()) == null || (iterableLines = StringsKt.lines(text)) == null) {
                    group = group2;
                } else {
                    Collection arrayList = new ArrayList();
                    for (Object obj : iterableLines) {
                        Object memory2 = memory;
                        boolean group3 = group2;
                        long cursor3 = cursor2;
                        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) obj, (CharSequence) "【我记的】", false, 2, (Object) null)) {
                            arrayList.add(obj);
                        }
                        group2 = group3;
                        memory = memory2;
                        cursor2 = cursor3;
                    }
                    group = group2;
                    strJoinToString$default = com.qq.xposedtest.KtShim.Collections.joinToString$default((List) arrayList, "\n", null, null, 0, null, null, 62, null);
                    if (strJoinToString$default == null) {
                    }
                    cursor = from;
                }
                strJoinToString$default = "";
                cursor = from;
            }
            int total = deepEstimate(str2, cursor).getThird().intValue();
            log("深度建档 " + str2 + " 开始：" + (resume ? "继续" : "从头") + "，" + total + " 批，模型 " + llm.provider + "/" + llm.model);
            progress.invoke(0, Integer.valueOf(total));
            String str3 = strJoinToString$default;
            int batch2 = 0;
            while (true) {
                long cursor4 = cursor;
                if (stop.get()) {
                    log("深度建档 " + str2 + " 已停止（读完 " + batch2 + "/" + total + " 批）");
                    throw new IllegalStateException("已停止，读完 " + batch2 + " / " + total + " 批，可以继续");
                }
                boolean group4 = group;
                Triple<String, Long, Integer> tripleBatchAfter = WechatData.INSTANCE.batchAfter(str2, group4, cursor4, 400);
                group = group4;
                String history = tripleBatchAfter.component1();
                long lastTs = tripleBatchAfter.component2().longValue();
                int count = tripleBatchAfter.component3().intValue();
                if (count == 0) {
                    name = name2;
                    str = str3;
                    cursor = cursor4;
                    batch = batch2;
                    break;
                }
                ClaudeReplier.Llm llm2 = llm;
                int batch3 = batch2 + 1;
                name = name2;
                strDeepMemoryBatch = null;
                try {
                    String str4 = str3;
                    try {
                        strDeepMemoryBatch = ClaudeReplier.deepMemoryBatch(llm2, name, group, str4, history, batch3, Math.max(total, batch3));
                    } catch (Exception e) {
                        str3 = str4;
                        log("深度建档第 " + batch3 + " 批失败，5 秒后重试：" + e);
                        Thread.sleep(5000L);
                        strDeepMemoryBatch = ClaudeReplier.deepMemoryBatch(llm2, name, group, str3, history, batch3, Math.max(total, batch3));
                    }
                } catch (Throwable ignored) {}
                String text2 = strDeepMemoryBatch;
                Intrinsics.checkNotNull(text2);
                if (StringsKt.isBlank(text2)) {
                    throw new IllegalStateException("第 " + batch3 + " 批模型没返回记忆");
                }
                str = text2;
                cursor = lastTs;
                boolean finished = count < 400;
                synchronized (MemoryUpdater.lock) {
                    try {
                        try {
                            try {
                                WechatData.INSTANCE.saveMemory(talker, name, str, cursor, true, Boolean.valueOf(!finished));
                                Unit unit = Unit.INSTANCE;
                                progress.invoke(Integer.valueOf(batch3), Integer.valueOf(Math.max(total, batch3)));
                                if (finished) {
                                    batch = batch3;
                                    break;
                                }
                                str2 = talker;
                                name2 = name;
                                str3 = str;
                                batch2 = batch3;
                                llm = llm2;
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable ignored) {}
                    } catch (Throwable ignored) {}
                }
            }
            synchronized (MemoryUpdater.lock) {
                WechatData.INSTANCE.saveMemory(talker, name, str, cursor, true, false);
                Unit unit2 = Unit.INSTANCE;
                log("深度建档 " + talker + " 完成：" + batch + " 批，记忆 " + str.length() + " 字");
                return str;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void updateNow$lambda$9(Function1 $done, String $talker) {
            Object objM3559constructorimpl = null;
            Companion companion = MemoryUpdater.INSTANCE;
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(update$default(companion, $talker, false, 2, null));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            ((Function1) $done).invoke(com.qq.xposedtest.KtShim.Result.m3558boximpl(objM3559constructorimpl));
        }

        public final void updateNow(final String talker, final Function1<? super Result<String>, Unit> done) {
            Intrinsics.checkNotNullParameter(talker, "talker");
            Intrinsics.checkNotNullParameter(done, "done");
            MemoryUpdater.scheduler.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.MemoryUpdater$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MemoryUpdater.Companion.updateNow$lambda$9(done, talker);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread scheduler$lambda$5(Runnable it) {
        return new Thread(it, "wx-memory");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread deepExec$lambda$6(Runnable it) {
        return new Thread(it, "wx-memory-deep");
    }
}
