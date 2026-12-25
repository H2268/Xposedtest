package com.qq.xposedtest.wechat;

import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.IntentFilter;
import android.database.Cursor;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.qq.xposedtest.AutoReplyPrefs;
import com.qq.xposedtest.RemotePrefs;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WechatAutoReply.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 V2\u00020\u0001:\u0004VWXYB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u00106\u001a\u000207J\b\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u0002072\u0006\u0010;\u001a\u00020\u0001H\u0002J\u0018\u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u0019H\u0002J\u0018\u0010?\u001a\u00020\u00152\u0006\u0010@\u001a\u00020 2\u0006\u0010A\u001a\u00020\u0015H\u0002J\u0018\u0010B\u001a\u0002072\u0006\u0010C\u001a\u00020D2\u0006\u0010>\u001a\u00020\u0019H\u0002J \u0010E\u001a\u00020*2\u0006\u0010C\u001a\u00020D2\u0006\u0010>\u001a\u00020\u00192\u0006\u0010F\u001a\u00020GH\u0002J$\u0010H\u001a\u0002072\u0006\u0010=\u001a\u00020\u00152\b\u0010I\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010J\u001a\u00020\u0015H\u0002J\u0010\u0010K\u001a\u00020*2\u0006\u0010=\u001a\u00020\u0015H\u0002J\u0018\u0010L\u001a\u0002072\u0006\u0010C\u001a\u00020D2\u0006\u0010M\u001a\u00020\u0015H\u0002J\b\u0010N\u001a\u000207H\u0002J\u0012\u0010O\u001a\u0004\u0018\u00010\u00152\u0006\u0010=\u001a\u00020\u0015H\u0002J\b\u0010P\u001a\u000207H\u0002J\u0018\u0010Q\u001a\u00020*2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010R\u001a\u00020\u0015H\u0002J\b\u0010S\u001a\u000207H\u0002J\u0018\u0010T\u001a\u0002072\u0006\u0010U\u001a\u00020\u00152\u0006\u0010R\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0013\u001a&\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u0014j\u0012\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0016`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00190\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0019`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u001a\u001a*\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001b0\u0014j\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001b`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u001c\u001a*\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001d0\u0014j\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001d`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b0\u0014j\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001f\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 0\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 `\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010!\u001a*\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b0\u0014j\u0014\u0012\u0004\u0012\u00020\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u001b`\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 0\u0014j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 `\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00150&j\b\u0012\u0004\u0012\u00020\u0015`'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010+\u001a\b\u0012\u0002\b\u0003\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R(\u00101\u001a\u0004\u0018\u00010\u00012\b\u00100\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u0006Z"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAutoReply;", "", "app", "Landroid/app/Application;", "cl", "Ljava/lang/ClassLoader;", "insertMethod", "Ljava/lang/reflect/Method;", "senderHooks", "Lcom/qq/xposedtest/wechat/SenderHooks;", "<init>", "(Landroid/app/Application;Ljava/lang/ClassLoader;Ljava/lang/reflect/Method;Lcom/qq/xposedtest/wechat/SenderHooks;)V", "prefs", "Lcom/qq/xposedtest/RemotePrefs;", "worker", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "main", "Landroid/os/Handler;", "pendingTask", "Ljava/util/HashMap;", "", "Ljava/util/concurrent/ScheduledFuture;", "Lkotlin/collections/HashMap;", "seq", "", "sentTimes", "", "recent", "Lkotlin/collections/ArrayDeque;", "ownEcho", "batchMaxLen", "", "batchTexts", "budgetDay", "callsByContact", "callsTotal", "memoryBuiltToday", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "lock", "pausedByCommand", "", "sendMsgCtor", "Ljava/lang/reflect/Constructor;", "doScene", "queueInstance", "queueGetter", "v", "msgDb", "getMsgDb", "()Ljava/lang/Object;", "setMsgDb", "(Ljava/lang/Object;)V", "install", "", "cfg", "Lcom/qq/xposedtest/wechat/WechatAutoReply$Cfg;", "onInsert", "msg", "stale", "wxid", "mySeq", "render", "type", "content", "reply", "contact", "Lcom/qq/xposedtest/wechat/WechatAutoReply$Contact;", "replyInner", "rec", "Lcom/qq/xposedtest/wechat/WechatAutoReply$Rec;", "setStage", "stage", "name", "spend", "handoff", "reason", "hookDb", "queryHistory", "bindSender", "sendText", "text", "registerSelfTest", "notify", "title", "Companion", "Contact", "Cfg", "Rec", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatAutoReply {
    /* private */ static final DateTimeFormatter DAY_FMT;
    /* private */ static volatile Object sharedDb;
    /* private */ static volatile Method sharedDoScene;
    /* private */ static volatile Object sharedQueue;
    /* private */ static volatile Method sharedQueueGetter;
    /* private */ final Application app;
    /* private */ final HashMap<String, Integer> batchMaxLen;
    /* private */ final HashMap<String, List<String>> batchTexts;
    /* private */ String budgetDay;
    /* private */ final HashMap<String, Integer> callsByContact;
    /* private */ int callsTotal;
    /* private */ final ClassLoader cl;
    /* private */ Method doScene;
    /* private */ final Method insertMethod;
    /* private */ final Object lock;
    /* private */ final Handler main;
    /* private */ final HashSet<String> memoryBuiltToday;
    /* private */ final HashMap<String, List<String>> ownEcho;
    /* private */ volatile boolean pausedByCommand;
    /* private */ final HashMap<String, ScheduledFuture<?>> pendingTask;
    /* private */ final RemotePrefs prefs;
    /* private */ Method queueGetter;
    /* private */ volatile Object queueInstance;
    /* private */ final HashMap<String, ArrayDeque<String>> recent;
    /* private */ Constructor<?> sendMsgCtor;
    /* private */ final SenderHooks senderHooks;
    /* private */ final HashMap<String, List<Long>> sentTimes;
    /* private */ final HashMap<String, Long> seq;
    /* private */ final ScheduledExecutorService worker;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    /* private */ static final Handler mainHandler = new Handler(Looper.getMainLooper());

    public WechatAutoReply(Application app, ClassLoader cl, Method insertMethod, SenderHooks senderHooks) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(senderHooks, "senderHooks");
        this.app = app;
        this.cl = cl;
        this.insertMethod = insertMethod;
        this.senderHooks = senderHooks;
        this.prefs = RemotePrefs.INSTANCE.of("wechat_autoreply");
        this.worker = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return WechatAutoReply.worker$lambda$0(runnable);
            }
        });
        this.main = new Handler(Looper.getMainLooper());
        this.pendingTask = new HashMap<>();
        this.seq = new HashMap<>();
        this.sentTimes = new HashMap<>();
        this.recent = new HashMap<>();
        this.ownEcho = new HashMap<>();
        this.batchMaxLen = new HashMap<>();
        this.batchTexts = new HashMap<>();
        this.budgetDay = "";
        this.callsByContact = new HashMap<>();
        this.memoryBuiltToday = new HashSet<>();
        this.lock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread worker$lambda$0(Runnable it) {
        return new Thread(it, "wx-autoreply");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getMsgDb() {
        return sharedDb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMsgDb(Object v) {
        sharedDb = v;
    }

    /* JADX INFO: compiled from: WechatAutoReply.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAutoReply$Companion;", "", "<init>", "()V", "sharedDb", "getSharedDb", "()Ljava/lang/Object;", "setSharedDb", "(Ljava/lang/Object;)V", "sharedQueue", "sharedQueueGetter", "Ljava/lang/reflect/Method;", "sharedDoScene", "mainHandler", "Landroid/os/Handler;", "DAY_FMT", "Ljava/time/format/DateTimeFormatter;", "dispatchScene", "", "scene", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Object getSharedDb() {
            return WechatAutoReply.sharedDb;
        }

        public final void setSharedDb(Object obj) {
            WechatAutoReply.sharedDb = obj;
        }

        public final boolean dispatchScene(final Object scene) {
            Object objM3559constructorimpl = null;
            Object objM3559constructorimpl2 = null;
            Intrinsics.checkNotNullParameter(scene, "scene");
            final Method ds = WechatAutoReply.sharedDoScene;
            if (ds == null) {
                return false;
            }
            Object q = WechatAutoReply.sharedQueue;
            if (q == null) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Companion companion2 = this;
                    Method method = WechatAutoReply.sharedQueueGetter;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method != null ? method.invoke(null, new Object[0]) : null);
                } catch (Throwable th) {
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                q = com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? null : objM3559constructorimpl2;
                if (q == null) {
                    return false;
                }
            }
            final Object _q = q;
            final CompletableFuture fut = new CompletableFuture();
            WechatAutoReply.mainHandler.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$Companion$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WechatAutoReply.Companion.dispatchScene$lambda$3(ds, _q, scene, fut);
                }
            });
            try {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Companion companion5 = this;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl((Boolean) fut.get(8L, TimeUnit.SECONDS));
            } catch (Throwable th2) {
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = false;
            }
            return ((Boolean) objM3559constructorimpl).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void dispatchScene$lambda$3(Method $ds, Object $q, Object $scene, CompletableFuture $fut) {
            Object objM3559constructorimpl = null;
            Companion companion = WechatAutoReply.INSTANCE;
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Object objInvoke = $ds.getParameterCount() == 2 ? $ds.invoke($q, $scene, 0) : $ds.invoke($q, $scene);
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf($fut.complete(Boolean.valueOf(bool != null ? bool.booleanValue() : true))));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl) != null) {
                $fut.complete(false);
            }
        }
    }

    static {
        DateTimeFormatter BASIC_ISO_DATE = DateTimeFormatter.BASIC_ISO_DATE;
        Intrinsics.checkNotNullExpressionValue(BASIC_ISO_DATE, "BASIC_ISO_DATE");
        DAY_FMT = BASIC_ISO_DATE;
    }

    public final void install() {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Method im = this.insertMethod;
        if (im == null) {
            WechatAutoReplyKt.logE$default("没有消息插入方法，自动回复不安装", null, 2, null);
            return;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            bindSender();
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            WechatAutoReplyKt.logE("绑定发送接口失败", thM3562exceptionOrNullimpl);
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            hookDb();
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            WechatAutoReplyKt.logE("hook WCDB 失败（上下文退化为内存缓存）", thM3562exceptionOrNullimpl2);
        }
        XposedBridge.hookMethod(im, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatAutoReply.install.5
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object objM3559constructorimpl3 = null;
                Intrinsics.checkNotNullParameter(param, "param");
                Object[] args = param.args;
                Intrinsics.checkNotNullExpressionValue(args, "args");
                Object msg = ArraysKt.getOrNull(args, 0);
                if (msg == null) {
                    return;
                }
                WechatAutoReply wechatAutoReply = WechatAutoReply.this;
                try {
                    Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    wechatAutoReply.onInsert(msg);
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th3) {
                    Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                }
                Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                if (thM3562exceptionOrNullimpl3 != null) {
                    WechatAutoReplyKt.logE("onInsert 异常", thM3562exceptionOrNullimpl3);
                }
            }
        });
        registerSelfTest();
        boolean z = this.sendMsgCtor != null;
        Constructor<?> constructor = this.sendMsgCtor;
        int parameterCount = constructor != null ? constructor.getParameterCount() : 0;
        Method method = this.doScene;
        String name = method != null ? method.getName() : null;
        Method method2 = this.queueGetter;
        WechatAutoReplyKt.logI("自动回复已安装：sendCtor=" + z + "(params=" + parameterCount + ") doScene=" + name + " queueGetter=" + (method2 != null ? method2.getName() : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WechatAutoReply.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAutoReply$Contact;", "", "wxid", "", "name", "informed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWxid", "()Ljava/lang/String;", "getName", "getInformed", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class Contact {
        private final String informed;
        private final String name;
        private final String wxid;

        public static /* synthetic */ Contact copy$default(Contact contact, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contact.wxid;
            }
            if ((i & 2) != 0) {
                str2 = contact.name;
            }
            if ((i & 4) != 0) {
                str3 = contact.informed;
            }
            return contact.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String component1() {
            return this.wxid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String component3() {
            return this.informed;
        }

        public final Contact copy(String wxid, String name, String informed) {
            Intrinsics.checkNotNullParameter(wxid, "wxid");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(informed, "informed");
            return new Contact(wxid, name, informed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Contact)) {
                return false;
            }
            Contact contact = (Contact) other;
            return Intrinsics.areEqual(this.wxid, contact.wxid) && Intrinsics.areEqual(this.name, contact.name) && Intrinsics.areEqual(this.informed, contact.informed);
        }

        public int hashCode() {
            return (((this.wxid.hashCode() * 31) + this.name.hashCode()) * 31) + this.informed.hashCode();
        }

        public String toString() {
            return "Contact(wxid=" + this.wxid + ", name=" + this.name + ", informed=" + this.informed + ")";
        }

        public Contact(String wxid, String name, String informed) {
            Intrinsics.checkNotNullParameter(wxid, "wxid");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(informed, "informed");
            this.wxid = wxid;
            this.name = name;
            this.informed = informed;
        }

        public final String getInformed() {
            return this.informed;
        }

        public final String getName() {
            return this.name;
        }

        public final String getWxid() {
            return this.wxid;
        }
    }

    /* JADX INFO: compiled from: WechatAutoReply.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\u0011\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010 R\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001a¨\u0006%"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAutoReply$Cfg;", "", "enabled", "", "llm", "Lcom/qq/xposedtest/wechat/ClaudeReplier$Llm;", "effort", "", "contacts", "", "Lcom/qq/xposedtest/wechat/WechatAutoReply$Contact;", "never", "", "quietSeconds", "", "maxPerHour", "quietStart", "quietEnd", "styleNote", "<init>", "(ZLcom/qq/xposedtest/wechat/ClaudeReplier$Llm;Ljava/lang/String;Ljava/util/Map;Ljava/util/Set;IIIILjava/lang/String;)V", "getEnabled", "()Z", "getLlm", "()Lcom/qq/xposedtest/wechat/ClaudeReplier$Llm;", "getEffort", "()Ljava/lang/String;", "getContacts", "()Ljava/util/Map;", "getNever", "()Ljava/util/Set;", "getQuietSeconds", "()I", "getMaxPerHour", "getQuietStart", "getQuietEnd", "getStyleNote", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* private */ static final class Cfg {
        private final Map<String, Contact> contacts;
        private final String effort;
        private final boolean enabled;
        private final ClaudeReplier.Llm llm;
        private final int maxPerHour;
        private final Set<String> never;
        private final int quietEnd;
        private final int quietSeconds;
        private final int quietStart;
        private final String styleNote;

        public Cfg(boolean enabled, ClaudeReplier.Llm llm, String effort, Map<String, Contact> contacts, Set<String> never, int quietSeconds, int maxPerHour, int quietStart, int quietEnd, String styleNote) {
            Intrinsics.checkNotNullParameter(llm, "llm");
            Intrinsics.checkNotNullParameter(effort, "effort");
            Intrinsics.checkNotNullParameter(contacts, "contacts");
            Intrinsics.checkNotNullParameter(never, "never");
            Intrinsics.checkNotNullParameter(styleNote, "styleNote");
            this.enabled = enabled;
            this.llm = llm;
            this.effort = effort;
            this.contacts = contacts;
            this.never = never;
            this.quietSeconds = quietSeconds;
            this.maxPerHour = maxPerHour;
            this.quietStart = quietStart;
            this.quietEnd = quietEnd;
            this.styleNote = styleNote;
        }

        public final String getEffort() {
            return this.effort;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final ClaudeReplier.Llm getLlm() {
            return this.llm;
        }

        public final Map<String, Contact> getContacts() {
            return this.contacts;
        }

        public final Set<String> getNever() {
            return this.never;
        }

        public final int getMaxPerHour() {
            return this.maxPerHour;
        }

        public final int getQuietEnd() {
            return this.quietEnd;
        }

        public final int getQuietSeconds() {
            return this.quietSeconds;
        }

        public final int getQuietStart() {
            return this.quietStart;
        }

        public final String getStyleNote() {
            return this.styleNote;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x015e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0161 A[SYNTHETIC] */
    /* private */ final Cfg cfg() {
        int i;
        Iterable iterable;
        int i2;
        boolean z = false;
        this.prefs.reload();
        String string = this.prefs.getString("never", "");
        if (string == null) {
            string = "";
        }
        Set neverKeys = AutoReplyPrefs.parseNever(string);
        WechatData wechatData = WechatData.INSTANCE;
        Intrinsics.checkNotNull(neverKeys);
        Set never = SetsKt.plus((Set) wechatData.resolveAll(neverKeys), (Iterable) neverKeys);
        String string2 = this.prefs.getString("whitelist", "");
        if (string2 == null) {
            string2 = "";
        }
        Iterable whitelist = AutoReplyPrefs.parseWhitelist(string2);
        Intrinsics.checkNotNullExpressionValue(whitelist, "parseWhitelist(...)");
        Collection arrayList = new ArrayList();
        Iterator it = whitelist.iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = ((String[]) next)[2];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            if (!StringsKt.isBlank(str)) {
                arrayList.add(next);
            }
        }
        Iterable iterable2 = (List) arrayList;
        int i3 = 0;
        Collection arrayList2 = new ArrayList();
        Iterable<String[]> iterable3 = iterable2;
        for (String[] strArr : iterable3) {
            WechatData wechatData2 = WechatData.INSTANCE;
            String str2 = strArr[0];
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            Iterable<String> iterableResolveMany = wechatData2.resolveMany(str2);
            int i4 = i;
            Collection arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableResolveMany, 10));
            for (String str3 : iterableResolveMany) {
                Iterable iterable4 = iterable2;
                String str4 = strArr[1];
                Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                Iterable iterable5 = iterable3;
                String str5 = strArr[i4];
                Intrinsics.checkNotNullExpressionValue(str5, "get(...)");
                arrayList3.add(new Contact(str3, str4, str5));
                iterable2 = iterable4;
                iterable3 = iterable5;
            }
            CollectionsKt.addAll(arrayList2, (List) arrayList3);
            i = i4;
        }
        int i5 = i;
        Iterable iterable6 = (List) arrayList2;
        Collection arrayList4 = new ArrayList();
        for (Object obj : iterable6) {
            Contact contact = (Contact) obj;
            if (never.contains(contact.getWxid())) {
                iterable = iterable6;
                i2 = i5;
            } else {
                iterable = iterable6;
                i2 = i5;
                z = com.qq.xposedtest.KtShim.Strings.endsWith$default(contact.getWxid(), "@chatroom", false, i2, (Object) null) ? false : true;
                if (z) {
                    arrayList4.add(obj);
                }
                i5 = i2;
                iterable6 = iterable;
            }
            if (z) {
                arrayList4.add(obj);
            }
            i5 = i2;
            iterable6 = iterable;
        }
        Iterable iterable7 = (List) arrayList4;
        Map linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterable7, 10)), 16));
        for (Object obj2 : iterable7) {
            linkedHashMap.put(((Contact) obj2).getWxid(), obj2);
        }
        boolean z2 = this.prefs.getBoolean("enabled", false);
        ClaudeReplier.Llm llm = new ClaudeReplier.Llm(AutoReplyPrefs.llm(this.prefs));
        String string3 = this.prefs.getString("effort", "low");
        String str6 = string3 == null ? "low" : string3;
        int i6 = this.prefs.getInt("quiet_seconds", 8);
        int i7 = this.prefs.getInt("max_per_hour", 12);
        int i8 = this.prefs.getInt("quiet_start", 1);
        int i9 = this.prefs.getInt("quiet_end", 8);
        String string4 = this.prefs.getString("style_note", "");
        return new Cfg(z2, llm, str6, linkedHashMap, never, i6, i7, i8, i9, string4 == null ? "" : string4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInsert(Object msg) throws Throwable {
        String string;
        Object obj;
        List<String> arrayList;
        final Contact contact;
        Object obj2;
        Object fieldValue = WechatReflect.INSTANCE.getFieldValue(msg, "field_talker");
        String talker = fieldValue instanceof String ? (String) fieldValue : null;
        if (talker == null) {
            return;
        }
        if ((talker.length() == 0) || com.qq.xposedtest.KtShim.Strings.endsWith$default(talker, "@chatroom", false, 2, (Object) null)) {
            return;
        }
        Object fieldValue2 = WechatReflect.INSTANCE.getFieldValue(msg, "field_isSend");
        Integer num = fieldValue2 instanceof Integer ? (Integer) fieldValue2 : null;
        boolean isSend = (num != null ? num.intValue() : 0) != 0;
        Object fieldValue3 = WechatReflect.INSTANCE.getFieldValue(msg, "field_type");
        Integer num2 = fieldValue3 instanceof Integer ? (Integer) fieldValue3 : null;
        int type = num2 != null ? num2.intValue() : 1;
        Object fieldValue4 = WechatReflect.INSTANCE.getFieldValue(msg, "field_content");
        if (fieldValue4 == null || (string = fieldValue4.toString()) == null) {
            string = "";
        }
        String content = string;
        Object fieldValue5 = WechatReflect.INSTANCE.getFieldValue(msg, "field_createTime");
        Long l = fieldValue5 instanceof Long ? (Long) fieldValue5 : null;
        long createTime = l != null ? l.longValue() : System.currentTimeMillis();
        if (System.currentTimeMillis() - createTime > 120000) {
            return;
        }
        if (Intrinsics.areEqual(talker, "filehelper") && isSend && type == 1) {
            switch (StringsKt.trim((CharSequence) content).toString()) {
                case "恢复自动回复":
                    this.pausedByCommand = false;
                    notify("自动回复已恢复", "");
                    return;
                case "停止自动回复":
                    this.pausedByCommand = true;
                    notify("自动回复已暂停", "发「恢复自动回复」或在模块里重新打开开关恢复");
                    return;
                case "测试自动回复":
                    this.worker.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            WechatAutoReply.onInsert$lambda$11(WechatAutoReply.this);
                        }
                    });
                    return;
                default:
                    return;
            }
        }
        String text = render(type, content);
        synchronized (this.lock) {
            Map map = this.recent;
            Object obj3 = map.get(talker);
            if (obj3 == null) {
                ArrayDeque<String> arrayDeque = new ArrayDeque<>();
                map.put(talker, arrayDeque);
                obj = arrayDeque;
            } else {
                obj = obj3;
            }
            ArrayDeque<String> arrayDeque2 = (ArrayDeque) obj;
            arrayDeque2.addLast((isSend ? "我" : "对方") + ": " + text);
            while (arrayDeque2.size() > 40) {
                arrayDeque2.removeFirst();
            }
            if (isSend) {
                List<String> list = this.ownEcho.get(talker);
                if (list != null && list.remove(content)) {
                    return;
                }
            }
            HashMap<String, Long> map2 = this.seq;
            Long l2 = this.seq.get(talker);
            map2.put(talker, Long.valueOf((l2 != null ? l2.longValue() : 0L) + 1));
            ScheduledFuture<?> scheduledFutureRemove = this.pendingTask.remove(talker);
            if (scheduledFutureRemove != null) {
                scheduledFutureRemove.cancel(false);
            }
            if (isSend) {
                this.batchMaxLen.remove(talker);
                this.batchTexts.remove(talker);
                if (Intrinsics.areEqual(WechatData.INSTANCE.getReplyStage().get(talker), "等对方说完")) {
                    setStage$default(this, talker, null, null, 4, null);
                }
                return;
            }
            HashMap<String, Integer> map3 = this.batchMaxLen;
            Integer num3 = this.batchMaxLen.get(talker);
            map3.put(talker, Integer.valueOf(Math.max(num3 != null ? num3.intValue() : 0, type == 1 ? content.length() : 0)));
            Map map4 = this.batchTexts;
            List<String> list2 = (List<String>) map4.get(talker);
            if (list2 == null) {
                arrayList = new ArrayList();
                map4.put(talker, arrayList);
            } else {
                arrayList = list2;
            }
            List<String> list3 = arrayList;
            list3.add(StringsKt.take(text, 200));
            while (list3.size() > 8) {
                list3.remove(0);
            }
            List<String> list4 = arrayList;
            Cfg cfg = cfg();
            if (!cfg.getEnabled() || this.pausedByCommand || (contact = cfg.getContacts().get(talker)) == null) {
                return;
            }
            Object obj4 = this.lock;
            synchronized (obj4) {
                try {
                    Long l3 = this.seq.get(talker);
                    Intrinsics.checkNotNull(l3);
                    final long jLongValue = l3.longValue();
                    try {
                        try {
                            obj2 = obj4;
                            try {
                                this.pendingTask.put(talker, this.worker.schedule(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$$ExternalSyntheticLambda1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        try { WechatAutoReply.this.reply(contact, jLongValue); } catch (Exception e) { throw new RuntimeException(e); }
                                    }
                                }, cfg.getQuietSeconds(), TimeUnit.SECONDS));
                                Unit unit = Unit.INSTANCE;
                                if (WechatData.INSTANCE.getReplyStage().get(talker) == null) {
                                    setStage(talker, "等对方说完", contact.getName());
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        } catch (Throwable th2) {
                            Throwable th = th2;
                            obj2 = obj4;
                        }
                    } catch (Throwable th3) {
                        Throwable th = th3;
                        obj2 = obj4;
                    }
                } catch (Throwable th4) {
                    Throwable th = th4;
                    obj2 = obj4;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInsert$lambda$11(WechatAutoReply this$0) {
        boolean ok = this$0.sendText("filehelper", "[自动回复自测] 后台发送通道正常，消息库" + (this$0.getMsgDb() != null ? "已" : "未") + "连上");
        if (!ok) {
            this$0.notify("自动回复自测失败", "后台发送通道不可用，看 logcat 的 hxd_autoreply");
        }
    }

    /* private */ final boolean stale(String wxid, long mySeq) {
        boolean z = false;
        synchronized (this.lock) {
            Long l = this.seq.get(wxid);
            z = l == null || l.longValue() != mySeq;
        }
        return z;
    }

    /* private */ final String render(int type, String content) {
        switch (type) {
            case 1:
                return content;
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
                return "[链接/文件]";
            case 50:
                return "[通话]";
            default:
                return "[消息]";
        }
    }

    /* JADX INFO: compiled from: WechatAutoReply.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\n\"\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAutoReply$Rec;", "", "wxid", "", "name", "incoming", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getWxid", "()Ljava/lang/String;", "getName", "getIncoming", "()Ljava/util/List;", "status", "getStatus", "setStatus", "(Ljava/lang/String;)V", "reason", "getReason", "setReason", "model", "getModel", "setModel", "sent", "getSent", "t0", "", "getT0", "()J", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* private */ static final class Rec {
        private final List<String> incoming;
        private String model;
        private final String name;
        private String reason;
        private final List<String> sent;
        private String status;
        private final long t0;
        private final String wxid;

        public Rec(String wxid, String name, List<String> incoming) {
            Intrinsics.checkNotNullParameter(wxid, "wxid");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(incoming, "incoming");
            this.wxid = wxid;
            this.name = name;
            this.incoming = incoming;
            this.status = "skip";
            this.reason = "";
            this.model = "";
            this.sent = new ArrayList();
            this.t0 = System.currentTimeMillis();
        }

        public final List<String> getIncoming() {
            return this.incoming;
        }

        public final String getName() {
            return this.name;
        }

        public final String getWxid() {
            return this.wxid;
        }

        public final String getModel() {
            return this.model;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getStatus() {
            return this.status;
        }

        public final void setModel(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.model = str;
        }

        public final void setReason(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.reason = str;
        }

        public final void setStatus(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.status = str;
        }

        public final List<String> getSent() {
            return this.sent;
        }

        public final long getT0() {
            return this.t0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0124  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cf  */
    public final void reply(Contact contact, long mySeq) throws JSONException {
        List<String> arrayListRemove;
        boolean requeued = false;
        String wxid = contact.getWxid();
        String name = contact.getName();
        synchronized (this.lock) {
            arrayListRemove = this.batchTexts.remove(wxid);
            if (arrayListRemove == null) {
                arrayListRemove = new ArrayList();
            }
        }
        Rec rec = new Rec(wxid, name, arrayListRemove);
        try {
            try {
                boolean logIt = replyInner(contact, mySeq, rec);
                synchronized (this.lock) {
                    if (stale(wxid, mySeq)) {
                        ScheduledFuture<?> scheduledFuture = this.pendingTask.get(wxid);
                        requeued = scheduledFuture != null && !scheduledFuture.isDone();
                    }
                }
                setStage(wxid, requeued ? "等对方说完" : null, rec.getName());
                if (logIt) {
                    WechatData wechatData = WechatData.INSTANCE;
                    JSONObject jSONObjectPut = new JSONObject().put("time", System.currentTimeMillis()).put("wxid", wxid).put("name", rec.getName()).put("incoming", new JSONArray((Collection) rec.getIncoming())).put("status", rec.getStatus()).put("sent", new JSONArray((Collection) rec.getSent())).put("reason", rec.getReason()).put("model", rec.getModel()).put("ms", System.currentTimeMillis() - rec.getT0());
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    wechatData.appendReplyLog(jSONObjectPut);
                }
            } catch (Exception e) {
                rec.setStatus("error");
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                Intrinsics.checkNotNull(message);
                rec.setReason(StringsKt.take(message, 200));
                WechatAutoReplyKt.logE("自动回复异常", e);
                synchronized (this.lock) {
                    if (stale(wxid, mySeq)) {
                        ScheduledFuture<?> scheduledFuture2 = this.pendingTask.get(wxid);
                        requeued = scheduledFuture2 != null && !scheduledFuture2.isDone();
                    }
                    setStage(wxid, requeued ? "等对方说完" : null, rec.getName());
                    WechatData wechatData2 = WechatData.INSTANCE;
                    JSONObject jSONObjectPut2 = new JSONObject().put("time", System.currentTimeMillis()).put("wxid", wxid).put("name", rec.getName()).put("incoming", new JSONArray((Collection) rec.getIncoming())).put("status", rec.getStatus()).put("sent", new JSONArray((Collection) rec.getSent())).put("reason", rec.getReason()).put("model", rec.getModel()).put("ms", System.currentTimeMillis() - rec.getT0());
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                    wechatData2.appendReplyLog(jSONObjectPut2);
                }
            }
        } catch (Throwable th) {
            synchronized (this.lock) {
                if (stale(wxid, mySeq)) {
                    ScheduledFuture<?> scheduledFuture3 = this.pendingTask.get(wxid);
                    requeued = scheduledFuture3 != null && !scheduledFuture3.isDone();
                }
                setStage(wxid, requeued ? "等对方说完" : null, rec.getName());
                WechatData wechatData3 = WechatData.INSTANCE;
                JSONObject jSONObjectPut3 = new JSONObject().put("time", System.currentTimeMillis()).put("wxid", wxid).put("name", rec.getName()).put("incoming", new JSONArray((Collection) rec.getIncoming())).put("status", rec.getStatus()).put("sent", new JSONArray((Collection) rec.getSent())).put("reason", rec.getReason()).put("model", rec.getModel()).put("ms", System.currentTimeMillis() - rec.getT0());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                wechatData3.appendReplyLog(jSONObjectPut3);
                throw th;
            }
        }
    }

    /* JADX WARN: Failed to apply debug info
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v15 ??, new type: java.lang.Object
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyDebugInfo(TypeUpdate.java:77)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:137)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:133)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.searchAndApplyVarDebugInfo(DebugInfoApplyVisitor.java:75)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.lambda$applyDebugInfo$0(DebugInfoApplyVisitor.java:68)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.applyDebugInfo(DebugInfoApplyVisitor.java:68)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoApplyVisitor.visit(DebugInfoApplyVisitor.java:55)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v15 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    /* private */ final boolean replyInner(Contact contact, long mySeq, Rec rec) {
        String wxid = contact.getWxid();
        if (stale(wxid, mySeq)) {
            return false;
        }
        Cfg c = cfg();
        if (!c.getEnabled() || this.pausedByCommand || c.getContacts().get(wxid) == null) {
            return false;
        }
        rec.setModel(c.getLlm().provider + "/" + c.getLlm().model);
        String apiKey = c.getLlm().key;
        if (apiKey == null || StringsKt.isBlank(apiKey)) {
            notify("自动回复未生效", "模块里当前服务商还没填 API key");
            return replyInner$handoffRec(rec, this, contact, "没填 API key");
        }
        int hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY);
        boolean inQuiet;
        if (c.getQuietStart() < c.getQuietEnd()) {
            inQuiet = hour >= c.getQuietStart() && hour < c.getQuietEnd();
        } else {
            inQuiet = hour >= c.getQuietStart() || hour < c.getQuietEnd();
        }
        if (inQuiet) {
            rec.setReason("深夜时段不回");
            WechatAutoReplyKt.logI("深夜时段不回 " + contact.getName());
            return true;
        }
        long now = System.currentTimeMillis();
        List<Long> times = this.sentTimes.get(wxid);
        if (times == null) {
            times = new ArrayList<>();
            this.sentTimes.put(wxid, times);
        }
        final long nowFinal = now;
        times.removeIf(ts -> nowFinal - ts > 3600000L);
        if (times.size() >= c.getMaxPerHour()) {
            return replyInner$handoffRec(rec, this, contact, "超过每小时 " + c.getMaxPerHour() + " 条上限");
        }
        int maxLen;
        synchronized (this.lock) {
            Integer removed = this.batchMaxLen.remove(wxid);
            maxLen = removed != null ? removed.intValue() : 0;
        }
        if (maxLen > 500) {
            return replyInner$handoffRec(rec, this, contact, "对方发了很长的一段（" + maxLen + " 字），不自动回");
        }
        int voiceCount = 0;
        for (String s : rec.getIncoming()) {
            if ("[语音]".equals(s)) {
                voiceCount++;
            }
        }
        if (voiceCount > 0 && VoiceText.INSTANCE.enabled()) {
            setStage(wxid, "语音转文字", contact.getName());
            try {
                VoiceText.INSTANCE.transcribeRecent(wxid, now - 900000L, voiceCount);
            } catch (Throwable ignored) {}
            if (stale(wxid, mySeq)) {
                rec.setStatus("aborted");
                rec.setReason("转语音期间有新消息或我已回复");
                return true;
            }
            List<String> voiceTexts = new ArrayList<>();
            Cursor vc = WechatData.INSTANCE.query("SELECT msgId FROM message WHERE talker=? AND type=34 AND isSend=0 ORDER BY createTime DESC LIMIT ?", wxid, Integer.valueOf(voiceCount));
            if (vc != null) {
                try {
                    while (vc.moveToNext()) {
                        String known = VoiceText.INSTANCE.known(vc.getLong(0));
                        voiceTexts.add(0, known != null ? known : "");
                    }
                } catch (Throwable ignored) {
                } finally {
                    try { vc.close(); } catch (Throwable ignored) {}
                }
            }
            int vi = 0;
            List<String> incoming = rec.getIncoming();
            for (int i = 0; i < incoming.size(); i++) {
                if ("[语音]".equals(incoming.get(i)) && vi < voiceTexts.size()) {
                    String vt = voiceTexts.get(vi++);
                    if (!vt.isEmpty()) {
                        incoming.set(i, "[语音] " + StringsKt.take(vt, 200));
                    }
                }
            }
            int maxVoiceLen = 0;
            boolean anyVoiceEmpty = false;
            for (String vt : voiceTexts) {
                if (vt.length() > maxVoiceLen) {
                    maxVoiceLen = vt.length();
                }
                if (vt.isEmpty()) {
                    anyVoiceEmpty = true;
                }
            }
            if (maxVoiceLen > 500) {
                return replyInner$handoffRec(rec, this, contact, "对方发了很长的语音（转文字 " + maxVoiceLen + " 字），不自动回");
            }
            if (anyVoiceEmpty) {
                WechatAutoReplyKt.logI(contact.getName() + " 有语音没转出文字，按「[语音]」处理");
            }
        }
        int imgCount = 0;
        for (String s : rec.getIncoming()) {
            if ("[图片]".equals(s)) {
                imgCount++;
            }
        }
        int maxImg = Math.min(imgCount, 3);
        if (maxImg > 0 && ImageText.INSTANCE.enabled()) {
            setStage(wxid, "看图", contact.getName());
            List<Long> imgIds = new ArrayList<>();
            Cursor ic = WechatData.INSTANCE.query("SELECT msgId FROM message WHERE talker=? AND type=3 AND isSend=0 ORDER BY createTime DESC LIMIT ?", wxid, Integer.valueOf(maxImg));
            if (ic != null) {
                try {
                    while (ic.moveToNext()) {
                        imgIds.add(0, Long.valueOf(ic.getLong(0)));
                    }
                } finally {
                    try { ic.close(); } catch (Throwable ignored) {}
                }
            }
            List<String> imgDescs = new ArrayList<>(imgIds.size());
            for (Long id : imgIds) {
                String d = ImageText.INSTANCE.describe(id.longValue());
                imgDescs.add(d != null ? d : "");
            }
            if (stale(wxid, mySeq)) {
                rec.setStatus("aborted");
                rec.setReason("看图期间有新消息或我已回复");
                return true;
            }
            List<Integer> imgPositions = new ArrayList<>();
            List<String> incoming = rec.getIncoming();
            for (int i = 0; i < incoming.size(); i++) {
                if ("[图片]".equals(incoming.get(i))) {
                    imgPositions.add(Integer.valueOf(i));
                }
            }
            int startPos = Math.max(0, imgPositions.size() - imgDescs.size());
            for (int i = 0; i < imgDescs.size() && (startPos + i) < imgPositions.size(); i++) {
                String d = imgDescs.get(i);
                if (!d.isEmpty()) {
                    incoming.set(imgPositions.get(startPos + i).intValue(), "[图片：" + d + "]");
                }
            }
        }
        if (!WechatData.INSTANCE.hasMemory(wxid) && !this.memoryBuiltToday.contains(wxid)) {
            if (!spend(wxid)) {
                return replyInner$handoffRec(rec, this, contact, "今天的自动回复调用次数用完了");
            }
            this.memoryBuiltToday.add(wxid);
            setStage(wxid, "建立记忆", contact.getName());
            try {
                MemoryUpdater.Companion.update$default(MemoryUpdater.INSTANCE, wxid, false, 2, null);
                WechatAutoReplyKt.logI("首次为 " + contact.getName() + " 建立记忆");
            } catch (Throwable th) {
                WechatAutoReplyKt.logE("为 " + contact.getName() + " 建记忆失败", th);
            }
            if (stale(wxid, mySeq)) {
                rec.setStatus("aborted");
                rec.setReason("建记忆期间有新消息或我已回复");
                return true;
            }
        }
        if (!spend(wxid)) {
            return replyInner$handoffRec(rec, this, contact, "今天的自动回复调用次数用完了");
        }
        setStage(wxid, "生成回复", contact.getName());
        String history = queryHistory(wxid);
        if (history == null) {
            ArrayDeque<String> dq = this.recent.get(wxid);
            history = dq != null ? com.qq.xposedtest.KtShim.Collections.joinToString$default(dq, "\n", null, null, 0, null, null, 62, null) : "";
        }
        long t0 = System.currentTimeMillis();
        ClaudeReplier.Result gen;
        try {
            WechatData.Memory mem = WechatData.INSTANCE.loadMemory(wxid);
            String memText = (mem != null && mem.getText() != null) ? mem.getText() : "";
            gen = ClaudeReplier.generate(c.getLlm(), c.getEffort(), contact.getName(), c.getStyleNote(), memText, history);
        } catch (Exception ex) {
            WechatAutoReplyKt.logE("生成失败", ex);
            String msg = ex.getMessage() != null ? ex.getMessage() : ex.getClass().getSimpleName();
            return replyInner$handoffRec(rec, this, contact, StringsKt.take("生成失败：" + msg, 200));
        }
        WechatAutoReplyKt.logI("生成 " + contact.getName() + " action=" + gen.action + " msgs=" + gen.messages + " reason=" + gen.reason + " " + (System.currentTimeMillis() - t0) + "ms");
        rec.setReason(gen.reason != null ? gen.reason : "");
        if ("reply".equals(gen.action) && gen.messages != null) {
            for (String m : gen.messages) {
                if (m != null && m.length() > 80) {
                    return replyInner$handoffRec(rec, this, contact, "生成的回复过长，可能被诱导去答题或写东西，没有发送");
                }
            }
        }
        if ("handoff".equals(gen.action)) {
            return replyInner$handoffRec(rec, this, contact, gen.reason != null ? gen.reason : "");
        }
        if (!"reply".equals(gen.action)) {
            rec.setStatus("skip");
            return true;
        }
        setStage(wxid, "发送中", contact.getName());
        List<String> msgs = gen.messages != null ? gen.messages : CollectionsKt.emptyList();
        for (int idx = 0; idx < msgs.size(); idx++) {
            String m = msgs.get(idx);
            if (stale(wxid, mySeq)) {
                rec.setStatus(rec.getSent().isEmpty() ? "aborted" : "sent");
                rec.setReason(rec.getReason() + "（有新消息或我已回复，放弃剩余）");
                return true;
            }
            if (!cfg().getEnabled() || this.pausedByCommand) {
                rec.setStatus(rec.getSent().isEmpty() ? "aborted" : "sent");
                return true;
            }
            long delayMs;
            if (idx == 0) {
                delayMs = 500L + (long) (Math.random() * 1000.0);
            } else {
                delayMs = Math.min((long) m.length() * 120L, 5000L) + 1000L;
            }
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException ignored) {}
            if (stale(wxid, mySeq)) {
                rec.setStatus(rec.getSent().isEmpty() ? "aborted" : "sent");
                rec.setReason(rec.getReason() + "（有新消息或我已回复，放弃剩余）");
                return true;
            }
            synchronized (this.lock) {
                List<String> echo = this.ownEcho.get(wxid);
                if (echo == null) {
                    echo = new ArrayList<>();
                    this.ownEcho.put(wxid, echo);
                }
                echo.add(m);
            }
            if (!sendText(wxid, m)) {
                synchronized (this.lock) {
                    List<String> echo = this.ownEcho.get(wxid);
                    if (echo != null) {
                        echo.remove(m);
                    }
                }
                return replyInner$handoffRec(rec, this, contact, "发送失败，请手动回复");
            }
            times.add(Long.valueOf(System.currentTimeMillis()));
            rec.getSent().add(m);
            rec.setStatus("sent");
            WechatAutoReplyKt.logI("已发送 " + contact.getName() + ": " + m);
        }
        return true;
    }

    /* private */ static final boolean replyInner$handoffRec(Rec $rec, WechatAutoReply this$0, Contact $contact, String reason) {
        $rec.setStatus("handoff");
        $rec.setReason(reason);
        this$0.handoff($contact, reason);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean replyInner$lambda$24$lambda$23(long $now, long it) {
        return $now - it > 3600000;
    }

    static /* synthetic */ void setStage$default(WechatAutoReply wechatAutoReply, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = WechatData.INSTANCE.displayName(str);
        }
        wechatAutoReply.setStage(str, str2, str3);
    }

    /* private */ final void setStage(String wxid, String stage, String name) {
        NotificationManager nm = (NotificationManager) this.app.getSystemService(NotificationManager.class);
        int id = ("progress_" + wxid).hashCode();
        if (stage == null) {
            WechatData.INSTANCE.getReplyStage().remove(wxid);
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                WechatAutoReply wechatAutoReply = this;
                nm.cancel(id);
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        WechatData.INSTANCE.getReplyStage().put(wxid, stage);
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAutoReply wechatAutoReply2 = this;
            nm.createNotificationChannel(new NotificationChannel("hxd_autoreply_progress", "自动回复进行中", 2));
            Notification notificationBuild = new Notification.Builder(wechatAutoReply2.app, "hxd_autoreply_progress").setSmallIcon(wechatAutoReply2.app.getApplicationInfo().icon).setContentTitle("AI 正在回复 " + name).setContentText(stage + "…").setOngoing(true).setOnlyAlertOnce(true).setProgress(0, 0, true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            nm.notify(id, notificationBuild);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* private */ final boolean spend(String wxid) {
        synchronized (this.lock) {
            String str = LocalDate.now().format(DAY_FMT);
            if (!Intrinsics.areEqual(str, this.budgetDay)) {
                Intrinsics.checkNotNull(str);
                this.budgetDay = str;
                this.callsByContact.clear();
                this.callsTotal = 0;
                this.memoryBuiltToday.clear();
            }
            Integer num = this.callsByContact.get(wxid);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue < 40 && this.callsTotal < 200) {
                this.callsByContact.put(wxid, Integer.valueOf(iIntValue + 1));
                this.callsTotal++;
                return true;
            }
            return false;
        }
    }

    /* private */ final void handoff(Contact contact, String reason) {
        WechatAutoReplyKt.logI("交给本人 " + contact.getName() + ": " + reason);
        notify("需要你回复 " + contact.getName(), reason);
    }

    /* private */ final void hookDb() {
        Class dbCls = XposedHelpers.findClass("com.tencent.wcdb.database.SQLiteDatabase", this.cl);
        XposedBridge.hookAllMethods(dbCls, "rawQueryWithFactory", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatAutoReply.hookDb.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object objM3559constructorimpl = null;
                Intrinsics.checkNotNullParameter(param, "param");
                if (WechatAutoReply.this.getMsgDb() != null) {
                    return;
                }
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Object objCallMethod = XposedHelpers.callMethod(param.thisObject, "getPath", new Object[0]);
                    Intrinsics.checkNotNull(objCallMethod, "null cannot be cast to non-null type kotlin.String");
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl((String) objCallMethod);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = null;
                }
                String path = (String) objM3559constructorimpl;
                if (path != null && com.qq.xposedtest.KtShim.Strings.endsWith$default(path, "EnMicroMsg.db", false, 2, (Object) null)) {
                    WechatAutoReply.this.setMsgDb(param.thisObject);
                    WechatAutoReplyKt.logI("拿到消息库实例");
                }
            }
        });
    }

    /* private */ final String queryHistory(String wxid) {
        Object objM3559constructorimpl = null;
        String str;
        Object db = getMsgDb();
        if (db == null) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAutoReply wechatAutoReply = this;
            Object objCallMethod = XposedHelpers.callMethod(db, "rawQuery", new Object[]{"SELECT isSend, type, content, msgId FROM message WHERE talker=? ORDER BY createTime DESC LIMIT 40", new Object[]{wxid}});
            Intrinsics.checkNotNull(objCallMethod, "null cannot be cast to non-null type android.database.Cursor");
            Cursor cursor = (Cursor) objCallMethod;
            ArrayList arrayList = new ArrayList();
            Cursor cursor2 = cursor;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    WechatData wechatData = WechatData.INSTANCE;
                    int i = cursor3.getInt(1);
                    String string = cursor3.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    String strReplace$default = com.qq.xposedtest.KtShim.Strings.replace$default(wechatData.renderRow(i, string, cursor3.getLong(3)), '\n', ' ', false, 4, (Object) null);
                    String str2 = cursor3.getInt(0) != 0 ? "我" : "对方";
                    if (strReplace$default.length() > 300) {
                        str = StringsKt.take(strReplace$default, 300) + "…（过长已截断）";
                    } else {
                        str = strReplace$default;
                    }
                    arrayList.add(str2 + ": " + str);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(com.qq.xposedtest.KtShim.Collections.joinToString$default(CollectionsKt.reversed(arrayList), "\n", null, null, 0, null, null, 62, null));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor2, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            WechatAutoReplyKt.logE("查历史失败", thM3562exceptionOrNullimpl);
        }
        return (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0073  */
    /* private */ final void bindSender() {
        Class<?> baseCls;
        boolean z = false;
        this.sendMsgCtor = this.senderHooks.getSendMsgCtor();
        this.doScene = this.senderHooks.getDoScene();
        this.queueGetter = this.senderHooks.getQueueGetter();
        sharedDoScene = this.doScene;
        sharedQueueGetter = this.queueGetter;
        Class<?> queueCls = this.senderHooks.getQueueCls();
        if (queueCls == null || (baseCls = this.senderHooks.getBaseCls()) == null) {
            return;
        }
        Method[] declaredMethods = queueCls.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        Collection arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            Method method2 = method;
            if (Modifier.isStatic(method2.getModifiers())) {
                z = false;
            } else {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                if (Intrinsics.areEqual(ArraysKt.firstOrNull(parameterTypes), baseCls)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                arrayList.add(method);
            }
        }
        Iterator it = ((List) arrayList).iterator();
        while (it.hasNext()) {
            XposedBridge.hookMethod((Method) it.next(), new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$bindSender$2$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatAutoReply.this.queueInstance == null) {
                        WechatAutoReply.this.queueInstance = param.thisObject;
                        WechatAutoReply.Companion companion = WechatAutoReply.INSTANCE;
                        WechatAutoReply.sharedQueue = param.thisObject;
                        WechatAutoReplyKt.logI("捕获到 NetSceneQueue 实例");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sendText(final String wxid, final String text) {
        Object objM3559constructorimpl = null;
        final Constructor<?> constructor = this.sendMsgCtor;
        if (constructor == null) {
            WechatAutoReplyKt.logE$default("未定位到 NetSceneSendMsg 构造函数", null, 2, null);
            return false;
        }
        final Method ds = this.doScene;
        if (ds == null) {
            WechatAutoReplyKt.logE$default("未定位到 doScene", null, 2, null);
            return false;
        }
        Object objM3559constructorimpl2 = this.queueInstance;
        if (objM3559constructorimpl2 == null) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Method method = this.queueGetter;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(method != null ? method.invoke(null, new Object[0]) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            if (objM3559constructorimpl2 == null) {
                WechatAutoReplyKt.logE$default("还没拿到 NetSceneQueue 实例", null, 2, null);
                return false;
            }
        }
        final Object queue = objM3559constructorimpl2;
        final CompletableFuture result = new CompletableFuture();
        this.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                WechatAutoReply.sendText$lambda$56(WechatAutoReply.this, constructor, wxid, text, ds, queue, result);
            }
        });
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAutoReply wechatAutoReply = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl((Boolean) result.get(10L, TimeUnit.SECONDS));
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = false;
        }
        return ((Boolean) objM3559constructorimpl).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x007c A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:7:0x001b, B:31:0x00b3, B:32:0x00e8, B:19:0x0071, B:21:0x007c, B:23:0x0091, B:25:0x0095, B:27:0x009a, B:28:0x009e, B:22:0x0089), top: B:44:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0089 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:7:0x001b, B:31:0x00b3, B:32:0x00e8, B:19:0x0071, B:21:0x007c, B:23:0x0091, B:25:0x0095, B:27:0x009a, B:28:0x009e, B:22:0x0089), top: B:44:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0095 A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:7:0x001b, B:31:0x00b3, B:32:0x00e8, B:19:0x0071, B:21:0x007c, B:23:0x0091, B:25:0x0095, B:27:0x009a, B:28:0x009e, B:22:0x0089), top: B:44:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x009a A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:7:0x001b, B:31:0x00b3, B:32:0x00e8, B:19:0x0071, B:21:0x007c, B:23:0x0091, B:25:0x0095, B:27:0x009a, B:28:0x009e, B:22:0x0089), top: B:44:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0102  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    public static final void sendText$lambda$56(WechatAutoReply this$0, Constructor $ctor, String $wxid, String $text, Method $ds, Object $queue, CompletableFuture $result) {
        Object objM3559constructorimpl = null;
        Throwable thM3562exceptionOrNullimpl;
        Object[] objArr;
        Object objNewInstance;
        Object objInvoke;
        Boolean bool = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            try {
                try {
                    switch ($ctor.getParameterCount()) {
                        case 3:
                            objArr = new Object[]{$wxid, $text, 1};
                            objNewInstance = $ctor.newInstance(Arrays.copyOf(objArr, objArr.length));
                            if ($ds.getParameterCount() == 2) {
                                objInvoke = $ds.invoke($queue, objNewInstance, 0);
                            } else {
                                objInvoke = $ds.invoke($queue, objNewInstance);
                            }
                            bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf($result.complete(Boolean.valueOf(bool != null ? bool.booleanValue() : true))));
                            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                            if (thM3562exceptionOrNullimpl != null) {
                                WechatAutoReplyKt.logE("发送异常", thM3562exceptionOrNullimpl);
                                $result.complete(false);
                                return;
                            }
                            return;
                        case 4:
                            objArr = new Object[]{$wxid, $text, 1, 0};
                            objNewInstance = $ctor.newInstance(Arrays.copyOf(objArr, objArr.length));
                            if ($ds.getParameterCount() == 2) {
                                objInvoke = $ds.invoke($queue, objNewInstance, 0);
                            } else {
                                objInvoke = $ds.invoke($queue, objNewInstance);
                            }
                            bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf($result.complete(Boolean.valueOf(bool != null ? bool.booleanValue() : true))));
                            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                            if (thM3562exceptionOrNullimpl != null) {
                                WechatAutoReplyKt.logE("发送异常", thM3562exceptionOrNullimpl);
                                $result.complete(false);
                                return;
                            }
                            return;
                        case 5:
                            objArr = new Object[]{$wxid, $text, 1, 0, null};
                            objNewInstance = $ctor.newInstance(Arrays.copyOf(objArr, objArr.length));
                            if ($ds.getParameterCount() == 2) {
                                objInvoke = $ds.invoke($queue, objNewInstance, 0);
                            } else {
                                objInvoke = $ds.invoke($queue, objNewInstance);
                            }
                            bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf($result.complete(Boolean.valueOf(bool != null ? bool.booleanValue() : true))));
                            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                            if (thM3562exceptionOrNullimpl != null) {
                                WechatAutoReplyKt.logE("发送异常", thM3562exceptionOrNullimpl);
                                $result.complete(false);
                                return;
                            }
                            return;
                        case 6:
                            try {
                                objArr = new Object[]{$wxid, $text, 1, 0, null, null};
                                objNewInstance = $ctor.newInstance(Arrays.copyOf(objArr, objArr.length));
                                if ($ds.getParameterCount() == 2) {
                                    objInvoke = $ds.invoke($queue, objNewInstance, 0);
                                } else {
                                    objInvoke = $ds.invoke($queue, objNewInstance);
                                }
                                if (objInvoke instanceof Boolean) {
                                }
                                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf($result.complete(Boolean.valueOf(bool != null ? bool.booleanValue() : true))));
                            } catch (Throwable th) {
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                            if (thM3562exceptionOrNullimpl != null) {
                                WechatAutoReplyKt.logE("发送异常", thM3562exceptionOrNullimpl);
                                $result.complete(false);
                                return;
                            }
                            return;
                        default:
                            Class<?>[] parameterTypes = $ctor.getParameterTypes();
                            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                            throw new IllegalStateException(("未知构造参数 " + com.qq.xposedtest.KtShim.Arrays.joinToString$default(parameterTypes, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
                    }
                } catch (Throwable th2) {
                    Throwable th = th2;
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable ignored) {}
        } catch (Throwable ignored) {}
    }

    /* private */ final void registerSelfTest() {
        WechatAutoReply$registerSelfTest$receiver$1 receiver = new WechatAutoReply$registerSelfTest$receiver$1(this);
        IntentFilter filter = new IntentFilter("com.qq.xposedtest.AUTOREPLY_SELFTEST");
        if (Build.VERSION.SDK_INT >= 33) {
            this.app.registerReceiver(receiver, filter, "android.permission.DUMP", null, 2);
        } else {
            this.app.registerReceiver(receiver, filter, "android.permission.DUMP", null);
        }
    }

    /* private */ final void notify(String title, String text) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAutoReply wechatAutoReply = this;
            NotificationManager notificationManager = (NotificationManager) wechatAutoReply.app.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel("hxd_autoreply", "自动回复", 4));
            Notification notificationBuild = new Notification.Builder(wechatAutoReply.app, "hxd_autoreply").setSmallIcon(wechatAutoReply.app.getApplicationInfo().icon).setContentTitle(title).setContentText(text).setStyle(new Notification.BigTextStyle().bigText(text)).setAutoCancel(true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManager.notify((title + text).hashCode(), notificationBuild);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            WechatAutoReplyKt.logE("发通知失败", thM3562exceptionOrNullimpl);
        }
    }
}
