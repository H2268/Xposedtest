package com.qq.xposedtest.wechat;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.qq.xposedtest.AutoReplyPrefs;
import com.qq.xposedtest.RemotePrefs;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.io.IOException;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WechatAdvisor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0002tuB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010'\u001a\u00020\u0017H\u0002J\u0006\u0010(\u001a\u00020%J\u0010\u0010)\u001a\u00020%2\u0006\u0010*\u001a\u00020\u0017H\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010+\u001a\u0004\u0018\u00010\u00172\u0006\u0010,\u001a\u00020\u0001H\u0002J\u0012\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010,\u001a\u00020\u0001H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020%2\u0006\u0010,\u001a\u00020\u0001H\u0002J\u0010\u00109\u001a\u00020%2\u0006\u0010:\u001a\u00020.H\u0002J\u0012\u0010<\u001a\u00020\"2\b\u0010=\u001a\u0004\u0018\u00010\u0017H\u0002J\u0010\u0010>\u001a\u00020%2\u0006\u0010:\u001a\u00020.H\u0002J\u0010\u0010?\u001a\u00020%2\u0006\u0010:\u001a\u00020.H\u0002J\u001a\u0010@\u001a\u0004\u0018\u00010\u00172\u0006\u0010,\u001a\u00020\u00012\u0006\u0010:\u001a\u00020.H\u0002J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00170B2\u0006\u0010:\u001a\u00020.H\u0002J\u0010\u0010C\u001a\u00020%2\u0006\u0010,\u001a\u00020\u0001H\u0002J\u0010\u0010D\u001a\u00020E2\u0006\u0010:\u001a\u00020.H\u0002J\u0010\u0010F\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0017H\u0002J \u0010G\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0002J \u0010H\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0002J\u0018\u0010I\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0002J\u0018\u0010J\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0002J8\u0010K\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010L\u001a\u00020\u00172\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u0002002\u0006\u0010P\u001a\u000200H\u0002J \u0010Q\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010R\u001a\u00020\"H\u0002J(\u0010S\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010M\u001a\u00020N2\u0006\u0010R\u001a\u00020\"H\u0002J\u0010\u0010T\u001a\u00020%2\u0006\u0010:\u001a\u00020.H\u0002J\u0010\u0010U\u001a\u00020%2\u0006\u0010:\u001a\u00020.H\u0002J\u0010\u0010V\u001a\u00020%2\u0006\u0010:\u001a\u00020.H\u0002J\u001a\u0010W\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\b\u0010X\u001a\u0004\u0018\u00010\u0017H\u0002J(\u0010Y\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010[\u001a\u00020\u0017H\u0002J\u0018\u0010\\\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0002J\u0010\u0010]\u001a\u0002002\u0006\u0010'\u001a\u00020\u0017H\u0002J\u0010\u0010^\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0017H\u0002J \u0010_\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010[\u001a\u00020\u0017H\u0002J2\u0010`\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u00172\b\u0010c\u001a\u0004\u0018\u00010\u0017H\u0002J(\u0010d\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010e\u001a\u00020\u00172\u0006\u0010f\u001a\u00020\"H\u0002J\u0010\u0010g\u001a\u00020\u00172\u0006\u0010h\u001a\u00020iH\u0002J(\u0010j\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010k\u001a\u00020lH\u0002J\u0010\u0010m\u001a\u0002002\u0006\u0010'\u001a\u00020\u0017H\u0002J\u0010\u0010n\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0017H\u0002J \u0010o\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010[\u001a\u00020\u0017H\u0002J2\u0010p\u001a\u00020%2\u0006\u0010'\u001a\u00020\u00172\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010a\u001a\u00020\u00172\u0006\u0010b\u001a\u00020\u00172\b\u0010c\u001a\u0004\u0018\u00010\u0017H\u0002J\u0018\u0010q\u001a\u00020%2\u0006\u0010:\u001a\u00020.2\u0006\u0010'\u001a\u00020\u0017H\u0002J \u0010r\u001a\u00020%2\u0006\u0010,\u001a\u00020\u00012\u0006\u0010:\u001a\u00020.2\u0006\u0010[\u001a\u00020\u0017H\u0002J\u0010\u0010s\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00190\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001f0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\"0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010#\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00104\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020605X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\"05X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006v"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAdvisor;", "", "app", "Landroid/app/Application;", "cl", "Ljava/lang/ClassLoader;", "<init>", "(Landroid/app/Application;Ljava/lang/ClassLoader;)V", "prefs", "Lcom/qq/xposedtest/RemotePrefs;", "ui", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "ioSeq", "Ljava/util/concurrent/atomic/AtomicInteger;", "io", "Ljava/util/concurrent/ExecutorService;", "main", "Landroid/os/Handler;", "current", "Ljava/lang/ref/WeakReference;", "analysisStage", "Ljava/util/concurrent/ConcurrentHashMap;", "", "latestAdvice", "Lcom/qq/xposedtest/wechat/WechatAdvisor$AdviceCache;", "unreadAdvice", "discussHistory", "", "Lcom/qq/xposedtest/wechat/WechatData$DiscussEntry;", "discussContexts", "Lcom/qq/xposedtest/wechat/WechatAdvisor$DiscussContext;", "discussStage", "unreadDiscuss", "", "discussUiRefresh", "Lkotlin/Function0;", "", "discussTurnsFor", "talker", "install", "log", "msg", "talkerOf", "f", "activityOf", "Landroid/app/Activity;", "dp", "", "v", "", "onChatResume", "tickers", "Ljava/util/WeakHashMap;", "Ljava/lang/Runnable;", "advisorOn", "tick", "ensureTicker", "act", "focusWatched", "isServiceOrSystemTalker", "t", "watchFocus", "updateButton", "currentTalker", "topTexts", "", "onChatPause", "makeButton", "Landroid/widget/TextView;", "blocked", "onButton", "openAnalyzeDialog", "showMemory", "chooseGroupSummaryRange", "runGroupSummary", "rangeDesc", "from", "", "cap", "min", "confirmDeep", "resume", "startDeep", "showLogMenu", "showRunLog", "showUsage", "showReplyLog", "wxid", "editMemory", "name", "text", "updateMemoryNow", "advisorNotifId", "cancelAdvisorNotification", "notifyAdvisorProgress", "notifyAdvisorDone", "title", "summary", "detail", "runAnalysis", "goal", "rebuild", "friendly", "e", "", "showAdvice", "a", "Lcom/qq/xposedtest/wechat/ClaudeReplier$Advice;", "discussNotifId", "cancelDiscussNotification", "notifyDiscussProgress", "notifyDiscussDone", "openDiscussDialog", "fillInput", "stats", "AdviceCache", "DiscussContext", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatAdvisor {
    private volatile boolean advisorOn;
    private final ConcurrentHashMap<String, String> analysisStage;
    private final Application app;
    private final ClassLoader cl;
    private WeakReference<Object> current;
    private final ConcurrentHashMap<String, DiscussContext> discussContexts;
    private final ConcurrentHashMap<String, List<WechatData.DiscussEntry>> discussHistory;
    private final ConcurrentHashMap<String, String> discussStage;
    private final ConcurrentHashMap<String, Function0<Unit>> discussUiRefresh;
    private final WeakHashMap<Activity, Boolean> focusWatched;
    private final ExecutorService io;
    private final AtomicInteger ioSeq;
    private final ConcurrentHashMap<String, AdviceCache> latestAdvice;
    private final Handler main;
    private final RemotePrefs prefs;
    private int tick;
    private final WeakHashMap<Activity, Runnable> tickers;
    private final SharedPreferences ui;
    private final ConcurrentHashMap<String, AdviceCache> unreadAdvice;
    private final ConcurrentHashMap<String, Boolean> unreadDiscuss;

    public WechatAdvisor(Application app, ClassLoader cl) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cl, "cl");
        this.app = app;
        this.cl = cl;
        this.prefs = RemotePrefs.INSTANCE.of("wechat_autoreply");
        this.ui = this.app.getSharedPreferences("hxd_advisor_ui", 0);
        this.ioSeq = new AtomicInteger(1);
        this.io = Executors.newFixedThreadPool(3, new ThreadFactory() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda35
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return WechatAdvisor.io$lambda$1(WechatAdvisor.this, runnable);
            }
        });
        this.main = new Handler(Looper.getMainLooper());
        this.analysisStage = new ConcurrentHashMap<>();
        this.latestAdvice = new ConcurrentHashMap<>();
        this.unreadAdvice = new ConcurrentHashMap<>();
        this.discussHistory = new ConcurrentHashMap<>();
        this.discussContexts = new ConcurrentHashMap<>();
        this.discussStage = new ConcurrentHashMap<>();
        this.unreadDiscuss = new ConcurrentHashMap<>();
        this.discussUiRefresh = new ConcurrentHashMap<>();
        this.tickers = new WeakHashMap<>();
        this.advisorOn = true;
        this.focusWatched = new WeakHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread io$lambda$1(WechatAdvisor this$0, Runnable r) {
        Thread thread = new Thread(r, "wx-advisor-" + this$0.ioSeq.getAndIncrement());
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WechatAdvisor.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAdvisor$AdviceCache;", "", "advice", "Lcom/qq/xposedtest/wechat/ClaudeReplier$Advice;", "finishedAt", "", "<init>", "(Lcom/qq/xposedtest/wechat/ClaudeReplier$Advice;J)V", "getAdvice", "()Lcom/qq/xposedtest/wechat/ClaudeReplier$Advice;", "getFinishedAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class AdviceCache {
        private final ClaudeReplier.Advice advice;
        private final long finishedAt;

        public static /* synthetic */ AdviceCache copy$default(AdviceCache adviceCache, ClaudeReplier.Advice advice, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                advice = adviceCache.advice;
            }
            if ((i & 2) != 0) {
                j = adviceCache.finishedAt;
            }
            return adviceCache.copy(advice, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ClaudeReplier.Advice component1() {
            return this.advice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long component2() {
            return this.finishedAt;
        }

        public final AdviceCache copy(ClaudeReplier.Advice advice, long finishedAt) {
            Intrinsics.checkNotNullParameter(advice, "advice");
            return new AdviceCache(advice, finishedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdviceCache)) {
                return false;
            }
            AdviceCache adviceCache = (AdviceCache) other;
            return Intrinsics.areEqual(this.advice, adviceCache.advice) && this.finishedAt == adviceCache.finishedAt;
        }

        public int hashCode() {
            return (this.advice.hashCode() * 31) + Long.hashCode(this.finishedAt);
        }

        public String toString() {
            return "AdviceCache(advice=" + this.advice + ", finishedAt=" + this.finishedAt + ")";
        }

        public AdviceCache(ClaudeReplier.Advice advice, long finishedAt) {
            Intrinsics.checkNotNullParameter(advice, "advice");
            this.advice = advice;
            this.finishedAt = finishedAt;
        }

        public final ClaudeReplier.Advice getAdvice() {
            return this.advice;
        }

        public final long getFinishedAt() {
            return this.finishedAt;
        }
    }

    /* JADX INFO: compiled from: WechatAdvisor.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatAdvisor$DiscussContext;", "", "memory", "", "stats", "history", "msgCount", "", "loadedAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJ)V", "getMemory", "()Ljava/lang/String;", "getStats", "getHistory", "getMsgCount", "()I", "getLoadedAt", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class DiscussContext {
        private final String history;
        private final long loadedAt;
        private final String memory;
        private final int msgCount;
        private final String stats;

        public static /* synthetic */ DiscussContext copy$default(DiscussContext discussContext, String str, String str2, String str3, int i, long j, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = discussContext.memory;
            }
            if ((i2 & 2) != 0) {
                str2 = discussContext.stats;
            }
            if ((i2 & 4) != 0) {
                str3 = discussContext.history;
            }
            if ((i2 & 8) != 0) {
                i = discussContext.msgCount;
            }
            if ((i2 & 16) != 0) {
                j = discussContext.loadedAt;
            }
            long j2 = j;
            return discussContext.copy(str, str2, str3, i, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String component1() {
            return this.memory;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.stats;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String component3() {
            return this.history;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int component4() {
            return this.msgCount;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long component5() {
            return this.loadedAt;
        }

        public final DiscussContext copy(String memory, String stats, String history, int msgCount, long loadedAt) {
            Intrinsics.checkNotNullParameter(memory, "memory");
            Intrinsics.checkNotNullParameter(stats, "stats");
            Intrinsics.checkNotNullParameter(history, "history");
            return new DiscussContext(memory, stats, history, msgCount, loadedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscussContext)) {
                return false;
            }
            DiscussContext discussContext = (DiscussContext) other;
            return Intrinsics.areEqual(this.memory, discussContext.memory) && Intrinsics.areEqual(this.stats, discussContext.stats) && Intrinsics.areEqual(this.history, discussContext.history) && this.msgCount == discussContext.msgCount && this.loadedAt == discussContext.loadedAt;
        }

        public int hashCode() {
            return (((((((this.memory.hashCode() * 31) + this.stats.hashCode()) * 31) + this.history.hashCode()) * 31) + Integer.hashCode(this.msgCount)) * 31) + Long.hashCode(this.loadedAt);
        }

        public String toString() {
            return "DiscussContext(memory=" + this.memory + ", stats=" + this.stats + ", history=" + this.history + ", msgCount=" + this.msgCount + ", loadedAt=" + this.loadedAt + ")";
        }

        public DiscussContext(String memory, String stats, String history, int msgCount, long loadedAt) {
            Intrinsics.checkNotNullParameter(memory, "memory");
            Intrinsics.checkNotNullParameter(stats, "stats");
            Intrinsics.checkNotNullParameter(history, "history");
            this.memory = memory;
            this.stats = stats;
            this.history = history;
            this.msgCount = msgCount;
            this.loadedAt = loadedAt;
        }

        public final String getMemory() {
            return this.memory;
        }

        public final String getStats() {
            return this.stats;
        }

        public final String getHistory() {
            return this.history;
        }

        public final int getMsgCount() {
            return this.msgCount;
        }

        public final long getLoadedAt() {
            return this.loadedAt;
        }
    }

    private final List<WechatData.DiscussEntry> discussTurnsFor(final String talker) {
        ConcurrentHashMap<String, List<WechatData.DiscussEntry>> concurrentHashMap = this.discussHistory;
        final Function1 function1 = new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda38
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatAdvisor.discussTurnsFor$lambda$2(talker, (String) obj);
            }
        };
        List<WechatData.DiscussEntry> listComputeIfAbsent = concurrentHashMap.computeIfAbsent(talker, new Function() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda39
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return WechatAdvisor.discussTurnsFor$lambda$3(function1, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(listComputeIfAbsent, "computeIfAbsent(...)");
        return listComputeIfAbsent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List discussTurnsFor$lambda$3(Function1 $tmp0, Object p0) {
        return (List) $tmp0.invoke(p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List discussTurnsFor$lambda$2(String $talker, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Collections.synchronizedList(WechatData.INSTANCE.loadDiscuss($talker));
    }

    public final void install() {
        Class frag = XposedHelpers.findClass("com.tencent.mm.ui.chatting.BaseChattingUIFragment", this.cl);
        XposedBridge.hookAllMethods(frag, "onResume", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatAdvisor.install.1
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Object objM3559constructorimpl = null;
                Intrinsics.checkNotNullParameter(param, "param");
                WechatAdvisor wechatAdvisor = WechatAdvisor.this;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Object thisObject = param.thisObject;
                    Intrinsics.checkNotNullExpressionValue(thisObject, "thisObject");
                    wechatAdvisor.onChatResume(thisObject);
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                WechatAdvisor wechatAdvisor2 = WechatAdvisor.this;
                Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                if (thM3562exceptionOrNullimpl != null) {
                    wechatAdvisor2.log("onResume 异常: " + thM3562exceptionOrNullimpl);
                }
            }
        });
        XposedBridge.hookAllMethods(frag, "onPause", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatAdvisor.install.2
            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                WechatAdvisor wechatAdvisor = WechatAdvisor.this;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    Object thisObject = param.thisObject;
                    Intrinsics.checkNotNullExpressionValue(thisObject, "thisObject");
                    wechatAdvisor.onChatPause(thisObject);
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        log("AI 参谋已安装");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void log(String msg) {
        XposedBridge.log("[hxd_advisor] " + msg);
        WechatData.INSTANCE.runLog("AI参谋", msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RemotePrefs prefs() {
        RemotePrefs remotePrefs = this.prefs;
        remotePrefs.reload();
        return remotePrefs;
    }

    private final String talkerOf(Object f) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(f, "getArguments", new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Bundle bundle = objM3559constructorimpl instanceof Bundle ? (Bundle) objM3559constructorimpl : null;
        if (bundle != null) {
            return bundle.getString("Chat_User");
        }
        return null;
    }

    private final Activity activityOf(Object f) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            Object objCallMethod = XposedHelpers.callMethod(f, "getActivity", new Object[0]);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof Activity ? (Activity) objCallMethod : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (Activity) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }

    private final int dp(float v) {
        return (int) TypedValue.applyDimension(1, v, this.app.getResources().getDisplayMetrics());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChatResume(final Object f) {
        final Activity act;
        if (talkerOf(f) == null || (act = activityOf(f)) == null) {
            return;
        }
        this.current = new WeakReference<>(f);
        View decorView = act.getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup decor = (ViewGroup) decorView;
        TextView btn = decor.findViewWithTag("hxd_ai_advisor_button");
        if (btn == null) {
            TextView textViewMakeButton = makeButton(act);
            decor.addView(textViewMakeButton);
            btn = textViewMakeButton;
        }
        btn.bringToFront();
        this.advisorOn = prefs().getBoolean("advisor_enabled", true);
        updateButton(act);
        ensureTicker(act);
        btn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.onChatResume$lambda$8(WechatAdvisor.this, f, act, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onChatResume$lambda$8(WechatAdvisor this$0, Object $f, Activity $act, View it) {
        Object fr;
        WeakReference<Object> weakReference = this$0.current;
        if (weakReference == null || (fr = weakReference.get()) == null) {
            fr = $f;
        }
        String t = this$0.currentTalker(fr, $act);
        if (t != null) {
            this$0.onButton(fr, $act, t);
        } else {
            Toast.makeText($act, "没认出当前聊天对象，退出聊天页再进来试试", 1).show();
        }
    }

    private final void ensureTicker(final Activity act) {
        watchFocus(act);
        if (this.tickers.containsKey(act) || !act.hasWindowFocus()) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$ensureTicker$r$1
            @Override // java.lang.Runnable
            public void run() {
                if (act.isDestroyed() || !act.hasWindowFocus()) {
                    WechatAdvisor.this.tickers.remove(act);
                    return;
                }
                WechatAdvisor.this.tick++;
                if (WechatAdvisor.this.tick % 5 == 0) {
                    WechatAdvisor.this.advisorOn = WechatAdvisor.this.prefs().getBoolean("advisor_enabled", true);
                }
                WechatAdvisor wechatAdvisor = WechatAdvisor.this;
                Activity activity = act;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    wechatAdvisor.updateButton(activity);
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                WechatAdvisor.this.main.postDelayed(this, 400L);
            }
        };
        this.tickers.put(act, runnable);
        this.main.post(runnable);
    }

    private final boolean isServiceOrSystemTalker(String t) {
        String str = t;
        return (str == null || str.length() == 0) || com.qq.xposedtest.KtShim.Strings.startsWith$default(t, "gh_", false, 2, (Object) null) || Intrinsics.areEqual(t, "notifymessage") || Intrinsics.areEqual(t, "weixin") || Intrinsics.areEqual(t, "newsapp") || Intrinsics.areEqual(t, "fmessage") || Intrinsics.areEqual(t, "officialaccounts") || Intrinsics.areEqual(t, "appbrandcustomerservicemsg");
    }

    private final void watchFocus(final Activity act) {
        if (this.focusWatched.containsKey(act)) {
            return;
        }
        this.focusWatched.put(act, true);
        act.getWindow().getDecorView().getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda31
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                WechatAdvisor.watchFocus$lambda$9(act, WechatAdvisor.this, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void watchFocus$lambda$9(Activity $act, WechatAdvisor this$0, boolean hasFocus) {
        View viewFindViewWithTag;
        if ($act.isDestroyed()) {
            return;
        }
        if (hasFocus) {
            this$0.ensureTicker($act);
            return;
        }
        View decorView = $act.getWindow().getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null || (viewFindViewWithTag = viewGroup.findViewWithTag("hxd_ai_advisor_button")) == null) {
            return;
        }
        viewFindViewWithTag.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bf  */
    public final void updateButton(Activity act) {
        Object objM3559constructorimpl = null;
        boolean chatShown = false;
        int want;
        boolean analyzing;
        boolean discussing;
        boolean hasUnread;
        boolean hasUnreadDiscuss;
        Pair pair;
        View decorView = act.getWindow().getDecorView();
        Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
        View btn = ((ViewGroup) decorView).findViewWithTag("hxd_ai_advisor_button");
        if (btn == null) {
            return;
        }
        WeakReference<Object> weakReference = this.current;
        Object f = weakReference != null ? weakReference.get() : null;
        String talker = f != null ? talkerOf(f) : null;
        if (f != null) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                WechatAdvisor wechatAdvisor = WechatAdvisor.this;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(f, "getView", new Object[0]));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
        } else {
            objM3559constructorimpl = null;
        }
        View v = objM3559constructorimpl instanceof View ? (View) objM3559constructorimpl : null;
        DisplayMetrics dm = act.getResources().getDisplayMetrics();
        Rect r = new Rect();
        if (f != null && !isServiceOrSystemTalker(talker)) {
            if (activityOf(f) == act && act.hasWindowFocus() && v != null && v.isShown() && v.getGlobalVisibleRect(r) && r.width() > dm.widthPixels / 2 && r.left < dm.widthPixels / 3) {
                chatShown = true;
            }
            if (this.advisorOn || !chatShown) {
                want = 8;
            } else {
                want = 0;
            }
            if (btn.getVisibility() != want) {
                btn.setVisibility(want);
            }
            if (want != 0 && (btn instanceof TextView)) {
                if (talker == null || !this.analysisStage.containsKey(talker)) {
                    analyzing = false;
                } else {
                    analyzing = true;
                }
                if (talker == null || !this.discussStage.containsKey(talker)) {
                    discussing = false;
                } else {
                    discussing = true;
                }
                if (talker == null || !this.unreadAdvice.containsKey(talker)) {
                    hasUnread = false;
                } else {
                    hasUnread = true;
                }
                if (talker == null || !this.unreadDiscuss.containsKey(talker)) {
                    hasUnreadDiscuss = false;
                } else {
                    hasUnreadDiscuss = true;
                }
                boolean replyRunning = (talker == null || WechatData.INSTANCE.getReplyStage().get(talker) == null) ? false : true;
                if (analyzing) {
                    pair = TuplesKt.to("AI\n分析中", -299988763);
                } else if (discussing) {
                    pair = TuplesKt.to("AI\n讨论中", -299988763);
                } else if (hasUnread) {
                    pair = TuplesKt.to("AI\n有结果", -301946796);
                } else if (hasUnreadDiscuss) {
                    pair = TuplesKt.to("AI\n有回复", -301946796);
                } else {
                    pair = replyRunning ? TuplesKt.to("AI\n回复中", -285239296) : TuplesKt.to("AI\n参谋", -871906976);
                }
                String label = (String) pair.component1();
                int color = ((Number) pair.component2()).intValue();
                if (!Intrinsics.areEqual(((TextView) btn).getText().toString(), label)) {
                    ((TextView) btn).setText(label);
                    Drawable background = ((TextView) btn).getBackground();
                    GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                    if (gradientDrawable != null) {
                        gradientDrawable.setColor(color);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        chatShown = false;
        if (this.advisorOn) {
            want = 8;
        } else {
            want = 8;
        }
        if (btn.getVisibility() != want) {
            btn.setVisibility(want);
        }
        if (want != 0) {
        }
    }

    private final String currentTalker(Object f, Activity act) {
        String fromArgs = talkerOf(f);
        Iterable iterable = topTexts(act);
        if (fromArgs != null) {
            Iterable iterable2 = iterable;
            boolean z = false;
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                Iterator it = iterable2.iterator();
                while (it.hasNext()) {
                    if (currentTalker$matches((String) it.next(), WechatData.INSTANCE.displayName(fromArgs))) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                return fromArgs;
            }
        }
        List byTitle = SequencesKt.toList(SequencesKt.distinct(SequencesKt.mapNotNull(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence(iterable), new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda48
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatAdvisor.currentTalker$lambda$14((String) obj);
            }
        }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(WechatAdvisor.currentTalker$lambda$15((String) obj));
            }
        }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda50
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatAdvisor.currentTalker$lambda$16((String) obj);
            }
        })));
        log("识别聊天对象: args=" + fromArgs + " titles=" + iterable + " byTitle=" + byTitle);
        return (String) CollectionsKt.singleOrNull(byTitle);
    }

    private static final boolean currentTalker$matches(String title, String name) {
        if (!Intrinsics.areEqual(title, name)) {
            if (!Intrinsics.areEqual(StringsKt.trim((CharSequence) new Regex("\\(\\d+\\)$").replace(title, "")).toString(), name)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String currentTalker$lambda$14(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) new Regex("\\(\\d+\\)$").replace(it, "")).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean currentTalker$lambda$15(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.length() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String currentTalker$lambda$16(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return WechatData.INSTANCE.resolve(it);
    }

    private final List<String> topTexts(Activity act) {
        double limit = ((double) act.getResources().getDisplayMetrics().heightPixels) * 0.18d;
        ArrayList out = new ArrayList();
        int[] loc = new int[2];
        View decorView = act.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        topTexts$walk(loc, limit, out, decorView);
        return CollectionsKt.distinct(out);
    }

    private static final void topTexts$walk(int[] loc, double limit, ArrayList<String> arrayList, View v) {
        String t;
        String string;
        if (!v.isShown() || Intrinsics.areEqual(v.getTag(), "hxd_ai_advisor_button")) {
            return;
        }
        if ((v instanceof TextView) && !(v instanceof EditText)) {
            CharSequence text = ((TextView) v).getText();
            if (text == null || (string = text.toString()) == null || (t = StringsKt.trim((CharSequence) string).toString()) == null) {
                t = "";
            }
            v.getLocationOnScreen(loc);
            if ((t.length() > 0) && t.length() <= 40 && loc[1] < limit) {
                arrayList.add(t);
            }
        }
        if (v instanceof ViewGroup) {
            int childCount = ((ViewGroup) v).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) v).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                topTexts$walk(loc, limit, arrayList, childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onChatPause(Object f) {
        View viewFindViewWithTag;
        Window window;
        WeakReference<Object> weakReference = this.current;
        if ((weakReference != null ? weakReference.get() : null) != f) {
            return;
        }
        Activity activityActivityOf = activityOf(f);
        View decorView = (activityActivityOf == null || (window = activityActivityOf.getWindow()) == null) ? null : window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup == null || (viewFindViewWithTag = viewGroup.findViewWithTag("hxd_ai_advisor_button")) == null) {
            return;
        }
        viewFindViewWithTag.setVisibility(8);
    }

    private final TextView makeButton(final Activity act) {
        TextView textView = new TextView(act);
        textView.setTag("hxd_ai_advisor_button");
        textView.setText("AI\n参谋");
        textView.setTextSize(11.0f);
        textView.setGravity(17);
        textView.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(-871906976);
        textView.setBackground(gradientDrawable);
        textView.setElevation(dp(6.0f));
        final DisplayMetrics displayMetrics = act.getResources().getDisplayMetrics();
        final int iDp = dp(48.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iDp, iDp, 8388659);
        layoutParams.leftMargin = RangesKt.coerceIn(this.ui.getInt("x", (displayMetrics.widthPixels - iDp) - dp(12.0f)), 0, displayMetrics.widthPixels - iDp);
        layoutParams.topMargin = RangesKt.coerceIn(this.ui.getInt("y", (displayMetrics.heightPixels - iDp) - dp(200.0f)), dp(40.0f), displayMetrics.heightPixels - iDp);
        textView.setLayoutParams(layoutParams);
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda37
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return WechatAdvisor.makeButton$lambda$20$lambda$19(floatRef, floatRef2, intRef, intRef2, booleanRef, longRef, WechatAdvisor.this, displayMetrics, iDp, act, view, motionEvent);
            }
        });
        return textView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean makeButton$lambda$20$lambda$19(Ref.FloatRef $downX, Ref.FloatRef $downY, Ref.IntRef $startX, Ref.IntRef $startY, Ref.BooleanRef $moved, Ref.LongRef $downAt, WechatAdvisor this$0, DisplayMetrics $dm, int $size, Activity $act, View v, MotionEvent e) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams;
        switch (e.getActionMasked()) {
            case 0:
                $downX.element = e.getRawX();
                $downY.element = e.getRawY();
                $startX.element = lp.leftMargin;
                $startY.element = lp.topMargin;
                $moved.element = false;
                $downAt.element = e.getEventTime();
                return true;
            case 1:
                if ($moved.element) {
                    this$0.ui.edit().putInt("x", lp.leftMargin).putInt("y", lp.topMargin).apply();
                } else if (e.getEventTime() - $downAt.element > 600) {
                    this$0.showLogMenu($act);
                } else {
                    v.performClick();
                }
                return true;
            case 2:
                int dx = (int) (e.getRawX() - $downX.element);
                int dy = (int) (e.getRawY() - $downY.element);
                if (Math.abs(dx) > this$0.dp(6.0f) || Math.abs(dy) > this$0.dp(6.0f)) {
                    $moved.element = true;
                }
                if ($moved.element) {
                    lp.leftMargin = RangesKt.coerceIn($startX.element + dx, 0, $dm.widthPixels - $size);
                    lp.topMargin = RangesKt.coerceIn($startY.element + dy, this$0.dp(40.0f), $dm.heightPixels - $size);
                    v.setLayoutParams(lp);
                }
                return true;
            default:
                return true;
        }
    }

    private final boolean blocked(String talker) {
        String string = prefs().getString("never", "");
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

    private final void onButton(Object f, Activity act, String talker) {
        String key = AutoReplyPrefs.llm(prefs())[2];
        if (blocked(talker)) {
            Toast.makeText(act, "对方在「永不」名单里（不希望 AI 读你们的聊天），这个会话不分析", 1).show();
            return;
        }
        Intrinsics.checkNotNull(key);
        if (StringsKt.isBlank(key)) {
            Toast.makeText(act, "先在模块页面给当前服务商填 API key", 1).show();
            return;
        }
        if (!WechatData.INSTANCE.getReady()) {
            Toast.makeText(act, "还没连上消息库，稍后再试", 0).show();
            return;
        }
        AdviceCache adviceCacheRemove = this.unreadAdvice.remove(talker);
        if (adviceCacheRemove != null) {
            cancelAdvisorNotification(talker);
            updateButton(act);
            showAdvice(f, act, talker, adviceCacheRemove.getAdvice());
        } else {
            if (this.unreadDiscuss.remove(talker) != null) {
                cancelDiscussNotification(talker);
                updateButton(act);
                openDiscussDialog(act, talker);
                return;
            }
            openAnalyzeDialog(f, act, talker);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:58:0x0349  */
    /* JADX WARN: Type inference failed for: r0v33, types: [T, android.app.AlertDialog] */
    public final void openAnalyzeDialog(final Object f, final Activity act, final String talker) {
        String str = "";
        TextView textView;
        AdviceCache cached;
        String str2 = "";
        float f2;
        boolean z = false;
        String str3 = "";
        final WechatAdvisor wechatAdvisor = WechatAdvisor.this;
        final Activity activity = act;
        WechatData.Memory mem = WechatData.INSTANCE.loadMemory(talker);
        String runningStage = wechatAdvisor.analysisStage.get(talker);
        AdviceCache cached2 = wechatAdvisor.latestAdvice.get(talker);
        final EditText editText = new EditText(activity);
        editText.setHint("这次想达到什么？（可不填，如：约她周末吃饭 / 缓和气氛）");
        editText.setInputType(131073);
        editText.setEnabled(runningStage == null);
        final CheckBox checkBox = new CheckBox(activity);
        if (mem == null) {
            str = "第一次分析：先读最近 " + (com.qq.xposedtest.KtShim.Strings.endsWith$default(talker, "@chatroom", false, 2, (Object) null) ? 200 : 400) + " 条建立记忆";
        } else {
            str = "丢掉旧记忆，重新读最近 " + (com.qq.xposedtest.KtShim.Strings.endsWith$default(talker, "@chatroom", false, 2, (Object) null) ? 200 : 400) + " 条重建";
        }
        checkBox.setText(str);
        checkBox.setChecked(mem == null);
        checkBox.setEnabled(mem != null && runningStage == null);
        final Ref.ObjectRef dialog = new Ref.ObjectRef();
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(wechatAdvisor.dp(20.0f), wechatAdvisor.dp(8.0f), wechatAdvisor.dp(20.0f), 0);
        if (runningStage != null) {
            TextView textView2 = new TextView(activity);
            textView2.setText("⏳ 后台分析中：" + runningStage + "\n（可直接切走干别的，完成后通知提醒）");
            textView2.setTextSize(13.0f);
            textView2.setTextColor(-14776091);
            textView2.setPadding(0, 0, 0, wechatAdvisor.dp(8.0f));
            linearLayout.addView(textView2);
        }
        linearLayout.addView(editText);
        linearLayout.addView(checkBox);
        int size = wechatAdvisor.discussTurnsFor(talker).size();
        String str4 = wechatAdvisor.discussStage.get(talker);
        TextView textView3 = new TextView(activity);
        if (str4 != null) {
            textView = textView3;
            cached = cached2;
            str2 = "⏳ AI 讨论后台生成中：" + str4 + "（点此查看）›";
        } else {
            textView = textView3;
            cached = cached2;
            if (!wechatAdvisor.unreadDiscuss.containsKey(talker)) {
                str2 = size > 0 ? "💬 继续和 AI 讨论这段聊天（已有 " + size + " 条对话）›" : "💬 和 AI 讨论这段聊天（聊对方想法 / 复盘 / 多轮追问）›";
            }
        }
        textView3.setText(str2);
        textView3.setTextSize(14.0f);
        textView3.setTypeface(null, 1);
        textView3.setTextColor(str4 != null ? -14776091 : -16268960);
        textView3.setPadding(0, wechatAdvisor.dp(10.0f), 0, wechatAdvisor.dp(4.0f));
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.openAnalyzeDialog$lambda$35$lambda$26$lambda$25(dialog, wechatAdvisor, activity, talker, view);
            }
        });
        linearLayout.addView(textView);
        if (cached != null) {
            String str5 = new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date(cached.getFinishedAt()));
            TextView textView4 = new TextView(activity);
            textView4.setText("查看上次分析结果（" + str5 + "）›");
            textView4.setTextSize(14.0f);
            textView4.setTypeface(null, 1);
            textView4.setTextColor(-14776091);
            textView4.setPadding(0, wechatAdvisor.dp(10.0f), 0, wechatAdvisor.dp(4.0f));
            final AdviceCache cached3 = cached;
            f2 = 14.0f;
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda17
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WechatAdvisor.openAnalyzeDialog$lambda$35$lambda$28$lambda$27(dialog, wechatAdvisor, talker, f, act, cached3, view);
                }
            };
            textView4.setOnClickListener(onClickListener);
            linearLayout.addView(textView4);
        } else {
            f2 = 14.0f;
        }
        if (com.qq.xposedtest.KtShim.Strings.endsWith$default(talker, "@chatroom", false, 2, (Object) null)) {
            TextView textView5 = new TextView(activity);
            textView5.setText("一键总结群聊（今日 / 最近消息，免爬楼）›");
            textView5.setTextSize(f2);
            textView5.setTypeface(null, 1);
            textView5.setTextColor(-16268960);
            textView5.setPadding(0, wechatAdvisor.dp(10.0f), 0, wechatAdvisor.dp(4.0f));
            textView5.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda18
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WechatAdvisor.this.chooseGroupSummaryRange(activity, talker);
                }
            });
            linearLayout.addView(textView5);
        }
        TextView textView6 = new TextView(activity);
        textView6.setText("查看对 " + WechatData.INSTANCE.displayName(talker) + " 的自动回复记录（" + WechatData.INSTANCE.readReplyLog(talker, 200).size() + " 条）›");
        textView6.setTextSize(13.0f);
        textView6.setTextColor(-16268960);
        textView6.setPadding(0, wechatAdvisor.dp(10.0f), 0, wechatAdvisor.dp(4.0f));
        textView6.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.this.showReplyLog(activity, talker);
            }
        });
        linearLayout.addView(textView6);
        TextView textView7 = new TextView(activity);
        if (!MemoryUpdater.INSTANCE.deepRunning(talker)) {
            if (mem != null) {
                z = mem.getDeep();
            }
            str3 = z ? "已深度建档 · 重新深度建档 ›" : "深度建档（读全部聊天记录，适合重要的人）›";
        }
        textView7.setText(str3);
        textView7.setTextSize(13.0f);
        textView7.setTextColor(-16268960);
        textView7.setPadding(0, wechatAdvisor.dp(6.0f), 0, wechatAdvisor.dp(4.0f));
        textView7.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try { WechatAdvisor.this.confirmDeep(activity, talker, false); } catch (Exception _e) { throw new RuntimeException(_e); }
            }
        });
        linearLayout.addView(textView7);
        AlertDialog.Builder b = new AlertDialog.Builder(activity).setTitle("AI 参谋 · " + WechatData.INSTANCE.displayName(talker)).setView(linearLayout).setNegativeButton("取消", (DialogInterface.OnClickListener) null);
        if (runningStage == null) {
            b.setPositiveButton("分析", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda21
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WechatAdvisor.openAnalyzeDialog$lambda$36(WechatAdvisor.this, activity, talker, editText, checkBox, dialogInterface, i);
                }
            });
        }
        if (mem != null) {
            b.setNeutralButton("看记忆", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda23
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    try { WechatAdvisor.this.showMemory(activity, talker); } catch (Exception _e) { throw new RuntimeException(_e); }
                }
            });
        }
        dialog.element = b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void openAnalyzeDialog$lambda$35$lambda$26$lambda$25(Ref.ObjectRef $dialog, WechatAdvisor this$0, Activity $act, String $talker, View it) {
        AlertDialog alertDialog;
        if ($dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) $dialog.element;
        }
        alertDialog.dismiss();
        this$0.openDiscussDialog($act, $talker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void openAnalyzeDialog$lambda$35$lambda$28$lambda$27(Ref.ObjectRef $dialog, WechatAdvisor this$0, String $talker, Object $f, Activity $act, AdviceCache $cached, View it) {
        AlertDialog alertDialog;
        if ($dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) $dialog.element;
        }
        alertDialog.dismiss();
        this$0.unreadAdvice.remove($talker);
        this$0.cancelAdvisorNotification($talker);
        this$0.showAdvice($f, $act, $talker, $cached.getAdvice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openAnalyzeDialog$lambda$36(WechatAdvisor this$0, Activity $act, String $talker, EditText $goal, CheckBox $rebuild, DialogInterface dialogInterface, int i) {
        this$0.runAnalysis($act, $talker, StringsKt.trim((CharSequence) $goal.getText().toString()).toString(), $rebuild.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, android.app.AlertDialog] */
    public final void showMemory(final Activity act, final String talker) throws IOException {
        String str = "";
        Ref.ObjectRef dialog;
        final WechatData.Memory mem = WechatData.INSTANCE.loadMemory(talker);
        if (mem == null) {
            return;
        }
        final String name = WechatData.INSTANCE.displayName(talker);
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.CHINA);
        int pendingNew = WechatData.INSTANCE.countSince(talker, mem.getLastMsgTime());
        boolean zDeepRunning = MemoryUpdater.INSTANCE.deepRunning(talker);
        Ref.ObjectRef dialog2 = new Ref.ObjectRef();
        LinearLayout box = new LinearLayout(act);
        box.setOrientation(1);
        box.setPadding(dp(20.0f), dp(8.0f), dp(20.0f), 0);
        TextView textView = new TextView(act);
        String text = mem.getText();
        String str2 = mem.getDeep() ? "深度建档 · " : "";
        String str3 = fmt.format(new Date(mem.getUpdatedAt()));
        if (mem.getDeepPending()) {
            str = "深度建档读到 " + fmt.format(new Date(mem.getLastMsgTime())) + "，还有 " + pendingNew + " 条没读）";
        } else {
            str = "覆盖到 " + fmt.format(new Date(mem.getLastMsgTime())) + "；之后还有 " + pendingNew + " 条新消息未写入）";
        }
        textView.setText(text + "\n\n（" + str2 + "更新于 " + str3 + "，" + str);
        textView.setTextSize(14.0f);
        textView.setTextIsSelectable(true);
        box.addView(textView);
        if (zDeepRunning) {
            showMemory$link(box, act, this, dialog2, "停止深度建档（已读的部分会保留，之后可以继续）›", new Function0() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WechatAdvisor.showMemory$lambda$42(talker, act);
                }
            });
            dialog = dialog2;
        } else if (mem.getDeepPending()) {
            showMemory$link(box, act, this, dialog2, "继续深度建档 ›", new Function0() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    try { return WechatAdvisor.showMemory$lambda$43(WechatAdvisor.this, act, talker); } catch (Throwable _e) { throw new RuntimeException(_e); }
                }
            });
            dialog = dialog2;
        } else {
            showMemory$link(box, act, this, dialog2, mem.getDeep() ? "重新深度建档 ›" : "深度建档：读全部聊天记录，写更详细的记忆和关系时间线 ›", new Function0() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    try { return WechatAdvisor.showMemory$lambda$44(WechatAdvisor.this, act, talker); } catch (Throwable _e) { throw new RuntimeException(_e); }
                }
            });
            dialog = dialog2;
        }
        AlertDialog.Builder title = new AlertDialog.Builder(act).setTitle("关于 " + name + " 的记忆");
        ScrollView scrollView = new ScrollView(act);
        scrollView.addView(box);
        Unit unit = Unit.INSTANCE;
        dialog.element = title.setView(scrollView).setPositiveButton("编辑", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.showMemory$lambda$46(WechatAdvisor.this, act, talker, name, mem, dialogInterface, i);
            }
        }).setNeutralButton("立即更新", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.this.updateMemoryNow(act, talker);
            }
        }).setNegativeButton("删除", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.showMemory$lambda$49(act, name, talker, dialogInterface, i);
            }
        }).show();
    }

    private static final void showMemory$link(LinearLayout box, Activity $act, WechatAdvisor this$0, final Ref.ObjectRef<AlertDialog> objectRef, String label, final Function0<Unit> function0) {
        TextView textView = new TextView($act);
        textView.setText(label);
        textView.setTextSize(13.0f);
        textView.setTextColor(-16268960);
        textView.setPadding(0, this$0.dp(10.0f), 0, this$0.dp(2.0f));
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda45
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.showMemory$link$lambda$41$lambda$40(objectRef, function0, view);
            }
        });
        box.addView(textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showMemory$link$lambda$41$lambda$40(Ref.ObjectRef $dialog, Function0 $onClick, View it) {
        AlertDialog alertDialog;
        if ($dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) $dialog.element;
        }
        alertDialog.dismiss();
        $onClick.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMemory$lambda$42(String $talker, Activity $act) {
        MemoryUpdater.INSTANCE.stopDeep($talker);
        Toast.makeText($act, "读完当前这一批就停", 0).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMemory$lambda$43(WechatAdvisor this$0, Activity $act, String $talker) throws IOException {
        this$0.confirmDeep($act, $talker, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showMemory$lambda$44(WechatAdvisor this$0, Activity $act, String $talker) throws IOException {
        this$0.confirmDeep($act, $talker, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMemory$lambda$46(WechatAdvisor this$0, Activity $act, String $talker, String $name, WechatData.Memory $mem, DialogInterface dialogInterface, int i) {
        this$0.editMemory($act, $talker, $name, $mem.getText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMemory$lambda$49(final Activity $act, String $name, final String $talker, DialogInterface dialogInterface, int i) {
        new AlertDialog.Builder($act).setMessage("删除关于 " + $name + " 的记忆？下次分析会重新读取近期记录建立。").setPositiveButton("删除", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda52
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface2, int i2) {
                WechatAdvisor.showMemory$lambda$49$lambda$48($talker, $act, dialogInterface2, i2);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMemory$lambda$49$lambda$48(String $talker, Activity $act, DialogInterface dialogInterface, int i) {
        MemoryUpdater.INSTANCE.stopDeep($talker);
        WechatData.INSTANCE.deleteMemory($talker);
        Toast.makeText($act, "已删除", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void chooseGroupSummaryRange(final Activity act, final String talker) {
        String[] items = {"今日全部消息（最多 250 条）", "最近 100 条消息", "最近 300 条消息"};
        new AlertDialog.Builder(act).setTitle("群聊总结 · " + WechatData.INSTANCE.displayName(talker)).setItems(items, new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda34
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.chooseGroupSummaryRange$lambda$51(WechatAdvisor.this, act, talker, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void chooseGroupSummaryRange$lambda$51(WechatAdvisor this$0, Activity $act, String $talker, DialogInterface dialogInterface, int which) {
        switch (which) {
            case 0:
                Calendar cal = Calendar.getInstance();
                cal.set(11, 0);
                cal.set(12, 0);
                cal.set(13, 0);
                cal.set(14, 0);
                this$0.runGroupSummary($act, $talker, "今日消息", cal.getTimeInMillis(), 250, 0);
                break;
            case 1:
                this$0.runGroupSummary($act, $talker, "最近 100 条", 0L, 100, 100);
                break;
            case 2:
                this$0.runGroupSummary($act, $talker, "最近 300 条", 0L, 300, 300);
                break;
        }
    }

    private final void runGroupSummary(final Activity act, final String talker, final String rangeDesc, final long from, final int cap, final int min) {
        RemotePrefs p = prefs();
        final ClaudeReplier.Llm llm = new ClaudeReplier.Llm(AutoReplyPrefs.llm(p, "advisor"));
        String key = llm.key;
        Intrinsics.checkNotNullExpressionValue(key, "key");
        if (StringsKt.isBlank(key)) {
            Toast.makeText(act, "先在模块页面给当前服务商填 API key", 1).show();
        } else {
            final ProgressDialog pd = ProgressDialog.show(act, null, "正在读取群聊并生成摘要…", true, false);
            this.io.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda47
                @Override // java.lang.Runnable
                public final void run() {
                    WechatAdvisor.runGroupSummary$lambda$60(talker, WechatAdvisor.this, rangeDesc, from, cap, min, llm, act, pd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    public static final void runGroupSummary$lambda$60(String $talker, final WechatAdvisor this$0, String $rangeDesc, long $from, int $cap, int $min, ClaudeReplier.Llm $llm, final Activity $act, final ProgressDialog $pd) {
        Object objM3559constructorimpl = null;
        Serializable serializableM3562exceptionOrNullimpl;
        long t0 = System.currentTimeMillis();
        final String name = WechatData.INSTANCE.displayName($talker);
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Pair<String, Integer> pairRecent = WechatData.INSTANCE.recent($talker, true, $from, $cap, $min);
            String strComponent1 = pairRecent.component1();
            int iIntValue = pairRecent.component2().intValue();
            try {
                if (iIntValue == 0 || StringsKt.isBlank(strComponent1)) {
                    throw new IllegalStateException("该时间范围内没有群聊消息");
                }
                String strSummarizeGroup = ClaudeReplier.summarizeGroup($llm, name, $rangeDesc + "（共 " + iIntValue + " 条）", strComponent1);
                Intrinsics.checkNotNull(strSummarizeGroup);
                if (!StringsKt.isBlank(strSummarizeGroup)) {
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(TuplesKt.to(Integer.valueOf(iIntValue), strSummarizeGroup));
                    final Object result = objM3559constructorimpl;
                    long jCurrentTimeMillis = System.currentTimeMillis() - t0;
                    boolean zM3566isSuccessimpl = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
                    serializableM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
                    if (serializableM3562exceptionOrNullimpl == null) {
                        serializableM3562exceptionOrNullimpl = "";
                    }
                    this$0.log("群总结 " + $talker + " [" + $rangeDesc + "] 用时 " + jCurrentTimeMillis + "ms ok=" + zM3566isSuccessimpl + " " + serializableM3562exceptionOrNullimpl);
                    this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda51
                        @Override // java.lang.Runnable
                        public final void run() {
                            WechatAdvisor.runGroupSummary$lambda$60$lambda$59(this$0, $act, result, $pd, name);
                        }
                    });
                }
                throw new IllegalStateException("模型未返回总结内容");
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th) {
        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        final Object result2 = objM3559constructorimpl;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - t0;
        boolean zM3566isSuccessimpl2 = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result2);
        serializableM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result2);
        if (serializableM3562exceptionOrNullimpl == null) {
            serializableM3562exceptionOrNullimpl = "";
        }
        this$0.log("群总结 " + $talker + " [" + $rangeDesc + "] 用时 " + jCurrentTimeMillis2 + "ms ok=" + zM3566isSuccessimpl2 + " " + serializableM3562exceptionOrNullimpl);
        this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda51
            @Override // java.lang.Runnable
            public final void run() {
                WechatAdvisor.runGroupSummary$lambda$60$lambda$59(this$0, $act, result2, $pd, name);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runGroupSummary$lambda$60$lambda$59(WechatAdvisor this$0, final Activity $act, Object $result, ProgressDialog $pd, String $name) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            $pd.dismiss();
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if ($act.isFinishing()) {
            return;
        }
        if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl($result)) {
            Pair pair = (Pair) $result;
            int iIntValue = ((Number) pair.component1()).intValue();
            final String str = (String) pair.component2();
            TextView textView = new TextView($act);
            textView.setText(str);
            textView.setTextSize(14.0f);
            textView.setLineSpacing(0.0f, 1.2f);
            textView.setTextIsSelectable(true);
            textView.setPadding(this$0.dp(20.0f), this$0.dp(10.0f), this$0.dp(20.0f), this$0.dp(10.0f));
            AlertDialog.Builder title = new AlertDialog.Builder($act).setTitle("群聊摘要 · " + $name + "（" + iIntValue + " 条）");
            ScrollView scrollView = new ScrollView($act);
            scrollView.addView(textView);
            title.setView(scrollView).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).setNeutralButton("复制", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda55
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WechatAdvisor.runGroupSummary$lambda$60$lambda$59$lambda$57$lambda$56($act, str, dialogInterface, i);
                }
            }).show();
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl($result);
        if (thM3562exceptionOrNullimpl != null) {
            Toast.makeText($act, "总结失败：" + this$0.friendly(thM3562exceptionOrNullimpl), 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runGroupSummary$lambda$60$lambda$59$lambda$57$lambda$56(Activity $act, String $summary, DialogInterface dialogInterface, int i) {
        ((ClipboardManager) $act.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("group_summary", $summary));
        Toast.makeText($act, "已复制摘要", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void confirmDeep(final Activity act, final String talker, boolean resume) throws IOException {
        if (MemoryUpdater.INSTANCE.deepRunning(talker)) {
            Toast.makeText(act, "正在建档，进度看通知栏", 0).show();
            return;
        }
        if (blocked(talker)) {
            Toast.makeText(act, "对方在「永不」名单里，不建档", 0).show();
            return;
        }
        RemotePrefs p = prefs();
        String[] llm = AutoReplyPrefs.llm(p, "memory");
        String str = llm[2];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        if (StringsKt.isBlank(str)) {
            Toast.makeText(act, "当前服务商还没填 API key", 0).show();
            return;
        }
        String name = WechatData.INSTANCE.displayName(talker);
        WechatData.Memory mem = WechatData.INSTANCE.loadMemory(talker);
        if (resume && mem != null && mem.getDeepPending()) {
            Triple<Integer, Long, Integer> tripleDeepEstimate = MemoryUpdater.INSTANCE.deepEstimate(talker, mem.getLastMsgTime());
            int n = tripleDeepEstimate.component1().intValue();
            long chars = tripleDeepEstimate.component2().longValue();
            int batches = tripleDeepEstimate.component3().intValue();
            new AlertDialog.Builder(act).setTitle("继续深度建档 · " + name).setMessage("还剩 " + confirmDeep$describe(n, chars, batches) + "。\n用「整理记忆」的模型：" + llm[3] + "。在后台跑，进度看通知栏。").setPositiveButton("继续", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WechatAdvisor.this.startDeep(act, talker, 0L, true);
                }
            }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
            return;
        }
        final long yearAgo = System.currentTimeMillis() - 31536000000L;
        Triple<Integer, Long, Integer> tripleDeepEstimate2 = MemoryUpdater.INSTANCE.deepEstimate(talker, 0L);
        Triple<Integer, Long, Integer> tripleDeepEstimate3 = MemoryUpdater.INSTANCE.deepEstimate(talker, yearAgo);
        AlertDialog.Builder b = new AlertDialog.Builder(act).setTitle("深度建档 · " + name).setMessage("按时间顺序把聊天记录分批读完，每批 400 条，滚动更新记忆。记忆放宽到 1500 字，多一栏「关系时间线」。用「整理记忆」的模型：" + llm[3] + "。\n\n全部：" + confirmDeep$describe(tripleDeepEstimate2.getFirst().intValue(), tripleDeepEstimate2.getSecond().longValue(), tripleDeepEstimate2.getThird().intValue()) + "\n最近一年：" + confirmDeep$describe(tripleDeepEstimate3.getFirst().intValue(), tripleDeepEstimate3.getSecond().longValue(), tripleDeepEstimate3.getThird().intValue()) + "\n\n在后台跑，进度看通知栏，可以随时停止（读过的部分会保留）。" + (mem != null ? "会替换现有记忆（你写的【我记的】会保留）。" : "") + "\n时间和 token 是粗估，实际扣费以服务商账单为准。").setNegativeButton("取消", (DialogInterface.OnClickListener) null);
        if (tripleDeepEstimate2.getThird().intValue() > 0) {
            b.setPositiveButton("读全部", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WechatAdvisor.this.startDeep(act, talker, 0L, false);
                }
            });
        }
        if (tripleDeepEstimate3.getThird().intValue() > 0 && tripleDeepEstimate3.getFirst().intValue() < tripleDeepEstimate2.getFirst().intValue()) {
            b.setNeutralButton("只读最近一年", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda8
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    WechatAdvisor.this.startDeep(act, talker, yearAgo, false);
                }
            });
        }
        b.show();
    }

    private static final String confirmDeep$describe(int n, long chars, int batches) {
        long tokens = (long) (((((long) n) * 18) + chars + (((long) batches) * 1500)) * 0.7d);
        int minLo = Math.max(1, (batches * 15) / 60);
        int minHi = Math.max(1, (batches * 30) / 60);
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(chars / 10000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format("%.0f", Arrays.copyOf(new Object[]{Double.valueOf(tokens / 10000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return n + " 条（约 " + str + " 万字），分 " + batches + " 批，约 " + minLo + "~" + minHi + " 分钟，输入约 " + str2 + " 万 token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startDeep(Activity act, String talker, long from, boolean resume) {
        final String name = WechatData.INSTANCE.displayName(talker);
        final NotificationManager nm = (NotificationManager) this.app.getSystemService(NotificationManager.class);
        nm.createNotificationChannel(new NotificationChannel("hxd_memory_deep", "深度建档进度", 2));
        final int nid = (talker.hashCode() & 255) + 19712;
        startDeep$note(this, name, nm, nid, "准备中…", 0, 0, true);
        Toast.makeText(act, "已在后台开始深度建档，进度看通知栏", 0).show();
        MemoryUpdater.INSTANCE.deepBuild(talker, from, resume, new Function2() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda42
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WechatAdvisor.startDeep$lambda$66(WechatAdvisor.this, name, nm, nid, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        }, new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda43
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatAdvisor.startDeep$lambda$69(WechatAdvisor.this, name, nm, nid, (Result) obj);
            }
        });
    }

    private static final void startDeep$note(WechatAdvisor this$0, String name, NotificationManager nm, int nid, String text, int done, int total, boolean ongoing) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            boolean z = true;
            Notification.Builder onlyAlertOnce = new Notification.Builder(this$0.app, "hxd_memory_deep").setSmallIcon(17301582).setContentTitle("深度建档 · " + name).setContentText(text).setOngoing(ongoing).setOnlyAlertOnce(true);
            if (ongoing) {
                int iMax = Math.max(total, 1);
                if (total != 0) {
                    z = false;
                }
                onlyAlertOnce.setProgress(iMax, done, z);
            }
            Notification notificationBuild = onlyAlertOnce.build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            nm.notify(nid, notificationBuild);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startDeep$lambda$66(WechatAdvisor this$0, String $name, NotificationManager $nm, int $nid, int done, int total) {
        startDeep$note(this$0, $name, $nm, $nid, "已读 " + done + " / " + total + " 批", done, total, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startDeep$lambda$69(WechatAdvisor this$0, String $name, NotificationManager $nm, int $nid, Result r) {
        Object value = com.qq.xposedtest.KtShim.Result.getValue(r);
        if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(value)) {
            startDeep$note(this$0, $name, $nm, $nid, "完成，记忆 " + ((String) value).length() + " 字。在 AI 参谋里点「看记忆」查看", 0, 0, false);
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(value);
        if (thM3562exceptionOrNullimpl != null) {
            startDeep$note(this$0, $name, $nm, $nid, "没完成：" + this$0.friendly(thM3562exceptionOrNullimpl), 0, 0, false);
        }
        return Unit.INSTANCE;
    }

    private final void showLogMenu(final Activity act) {
        new AlertDialog.Builder(act).setTitle("AI 助手").setItems(new String[]{"全部自动回复记录", "运行日志（含报错）", "token 用量"}, new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda29
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.showLogMenu$lambda$70(WechatAdvisor.this, act, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLogMenu$lambda$70(WechatAdvisor this$0, Activity $act, DialogInterface dialogInterface, int which) {
        switch (which) {
            case 0:
                this$0.showReplyLog($act, null);
                break;
            case 1:
                this$0.showRunLog($act);
                break;
            case 2:
                this$0.showUsage($act);
                break;
        }
    }

    private final void showRunLog(final Activity act) {
        List<String> runLog = WechatData.INSTANCE.readRunLog(400);
        final TextView textView = new TextView(act);
        textView.setText(runLog.isEmpty() ? "还没有日志" : com.qq.xposedtest.KtShim.Collections.joinToString$default(runLog, "\n", null, null, 0, null, null, 62, null));
        textView.setTextSize(11.0f);
        textView.setTextIsSelectable(true);
        textView.setTypeface(Typeface.MONOSPACE);
        textView.setPadding(dp(16.0f), dp(8.0f), dp(16.0f), dp(8.0f));
        AlertDialog.Builder title = new AlertDialog.Builder(act).setTitle("运行日志（最近 400 行，新→旧）");
        ScrollView scrollView = new ScrollView(act);
        scrollView.addView(textView);
        title.setView(scrollView).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).setNeutralButton("复制", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda36
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.showRunLog$lambda$73(act, textView, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showRunLog$lambda$73(Activity $act, TextView $tv, DialogInterface dialogInterface, int i) {
        ((ClipboardManager) $act.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("log", $tv.getText()));
        Toast.makeText($act, "已复制", 0).show();
    }

    private final void showUsage(Activity act) {
        List<Pair<String, Map<String, long[]>>> usage = WechatData.INSTANCE.readUsage(7);
        StringBuilder sb = new StringBuilder();
        if (usage.isEmpty()) {
            sb.append("还没有用量记录（从这个版本开始统计）");
        }
        for (Pair<String, Map<String, long[]>> pair : usage) {
            String day = pair.component1();
            Map<String, long[]> mapComponent2 = pair.component2();
            sb.append(day).append('\n');
            List listListOf = CollectionsKt.listOf("合计");
            Iterable iterableKeySet = mapComponent2.keySet();
            Collection arrayList = new ArrayList();
            for (Object obj : iterableKeySet) {
                if (!Intrinsics.areEqual((String) obj, "合计")) {
                    arrayList.add(obj);
                }
            }
            List<String> order = CollectionsKt.plus((Collection) listListOf, (Iterable) CollectionsKt.sorted((List) arrayList));
            for (String kind : order) {
                long[] v = mapComponent2.get(kind);
                if (v != null) {
                    sb.append("  ").append(kind).append("：").append(v[0]).append(" 次，输入 ").append(showUsage$k(v[1])).append("，输出 ").append(showUsage$k(v[2]));
                    if (v[3] > 0) {
                        sb.append("（其中推理 ").append(showUsage$k(v[3])).append("）");
                    }
                    sb.append('\n');
                }
            }
            sb.append('\n');
        }
        sb.append("单位是 token，实际扣费以服务商控制台账单为准。输出（尤其推理）比输入贵很多。");
        AlertDialog.Builder title = new AlertDialog.Builder(act).setTitle("token 用量（最近 7 天）");
        ScrollView scrollView = new ScrollView(act);
        TextView textView = new TextView(act);
        textView.setText(sb);
        textView.setTextSize(13.0f);
        textView.setPadding(dp(20.0f), dp(8.0f), dp(20.0f), dp(8.0f));
        scrollView.addView(textView);
        title.setView(scrollView).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).show();
    }

    private static final String showUsage$k(long n) {
        if (n < 10000) {
            return String.valueOf(n);
        }
        String str = String.format("%.1f万", Arrays.copyOf(new Object[]{Double.valueOf(n / 10000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showReplyLog(Activity act, String wxid) {
        StringBuilder sbAppend;
        String str = "";
        Collection incoming;
        List<JSONObject> list;
        List sent;
        List<JSONObject> replyLog = WechatData.INSTANCE.readReplyLog(wxid, wxid == null ? 150 : 100);
        SimpleDateFormat fmt = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.CHINA);
        int i = 0;
        Map label = MapsKt.mapOf(TuplesKt.to("sent", "✅ 已回复"), TuplesKt.to("handoff", "🙋 交给你"), TuplesKt.to("skip", "⏭ 没回"), TuplesKt.to("aborted", "✋ 放弃"), TuplesKt.to("error", "❌ 出错"));
        LinearLayout box = new LinearLayout(act);
        box.setOrientation(1);
        box.setPadding(dp(20.0f), dp(8.0f), dp(20.0f), dp(8.0f));
        if (replyLog.isEmpty()) {
            TextView textView = new TextView(act);
            textView.setText("还没有自动回复记录");
            textView.setTextSize(14.0f);
            box.addView(textView);
        }
        for (JSONObject r : replyLog) {
            JSONArray jSONArrayOptJSONArray = r.optJSONArray("incoming");
            if (jSONArrayOptJSONArray != null) {
                Iterable iterableUntil = RangesKt.until(i, jSONArrayOptJSONArray.length());
                Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableUntil, 10));
                Iterator<Integer> it = iterableUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add(jSONArrayOptJSONArray.optString(((IntIterator) it).nextInt()));
                }
                incoming = (List) arrayList;
            } else {
                incoming = CollectionsKt.emptyList();
            }
            JSONArray jSONArrayOptJSONArray2 = r.optJSONArray("sent");
            if (jSONArrayOptJSONArray2 != null) {
                Iterable iterableUntil2 = RangesKt.until(i, jSONArrayOptJSONArray2.length());
                Collection arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableUntil2, 10));
                Iterator<Integer> it2 = iterableUntil2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(jSONArrayOptJSONArray2.optString(((IntIterator) it2).nextInt()));
                }
                list = replyLog;
                sent = (List) arrayList2;
            } else {
                list = replyLog;
                sent = CollectionsKt.emptyList();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(fmt.format(new Date(r.optLong("time")))).append("  ");
            if (wxid == null) {
                sb.append(r.optString("name")).append("  ");
            }
            String strOptString = (String) label.get(r.optString("status"));
            if (strOptString == null) {
                strOptString = r.optString("status");
            }
            sb.append(strOptString).append("\n");
            if (!incoming.isEmpty()) {
                sb.append("对方：").append(com.qq.xposedtest.KtShim.Collections.joinToString$default(incoming, " / ", null, null, 0, null, null, 62, null)).append("\n");
            }
            if (!sent.isEmpty()) {
                sb.append("AI：").append(com.qq.xposedtest.KtShim.Collections.joinToString$default(sent, " / ", null, null, 0, null, null, 62, null)).append("\n");
            }
            String strOptString2 = r.optString("reason");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            if (strOptString2.length() > 0) {
                sb.append("理由：").append(r.optString("reason")).append("\n");
            }
            sb.append(r.optString("model")).append(" · ").append(r.optLong("ms") / ((long) 1000)).append("s");
            TextView textView2 = new TextView(act);
            textView2.setText(sb.toString());
            textView2.setTextSize(13.0f);
            textView2.setPadding(dp(10.0f), dp(8.0f), dp(10.0f), dp(8.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(dp(6.0f));
            gradientDrawable.setStroke(dp(1.0f), 855638016);
            textView2.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = dp(8.0f);
            textView2.setLayoutParams(layoutParams);
            box.addView(textView2);
            replyLog = list;
            i = 0;
        }
        List<JSONObject> list2 = replyLog;
        AlertDialog.Builder builder = new AlertDialog.Builder(act);
        if (wxid == null) {
            sbAppend = new StringBuilder().append("全部自动回复记录（最近 ").append(list2.size());
            str = " 条）";
        } else {
            sbAppend = new StringBuilder().append("对 ").append(WechatData.INSTANCE.displayName(wxid));
            str = " 的自动回复记录";
        }
        AlertDialog.Builder title = builder.setTitle(sbAppend.append(str).toString());
        ScrollView scrollView = new ScrollView(act);
        scrollView.addView(box);
        title.setView(scrollView).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).show();
    }

    private final void editMemory(final Activity act, final String talker, final String name, String text) {
        final EditText editText = new EditText(act);
        editText.setText(text);
        editText.setInputType(131073);
        editText.setMinLines(6);
        editText.setGravity(48);
        TextView textView = new TextView(act);
        textView.setText("自己加的内容建议写成「【我记的】…」，自动更新时会优先保留");
        textView.setTextSize(11.0f);
        AlertDialog.Builder title = new AlertDialog.Builder(act).setTitle("编辑 " + name + " 的记忆");
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(20.0f), dp(8.0f), dp(20.0f), 0);
        linearLayout.addView(editText);
        linearLayout.addView(textView);
        title.setView(linearLayout).setPositiveButton("保存", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda46
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WechatAdvisor.editMemory$lambda$90(talker, name, editText, act, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void editMemory$lambda$90(String $talker, String $name, EditText $edit, Activity $act, DialogInterface dialogInterface, int i) {
        WechatData.INSTANCE.editMemory($talker, $name, StringsKt.trim((CharSequence) $edit.getText().toString()).toString());
        Toast.makeText($act, "记忆已保存", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateMemoryNow(final Activity act, final String talker) {
        final ProgressDialog pd = ProgressDialog.show(act, null, "正在用新消息更新记忆…", true, false);
        MemoryUpdater.INSTANCE.updateNow(talker, new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda32
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatAdvisor.updateMemoryNow$lambda$95(WechatAdvisor.this, act, pd, talker, (Result) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateMemoryNow$lambda$95(final WechatAdvisor this$0, final Activity $act, final ProgressDialog $pd, final String $talker, final Result r) {
        this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                try { WechatAdvisor.updateMemoryNow$lambda$95$lambda$94(this$0, $act, r, $pd, $talker); } catch (Throwable _e) { throw new RuntimeException(_e); }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateMemoryNow$lambda$95$lambda$94(WechatAdvisor this$0, Activity $act, Result $r, ProgressDialog $pd, String $talker) throws IOException {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            $pd.dismiss();
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if ($act.isFinishing()) {
            return;
        }
        Object value = com.qq.xposedtest.KtShim.Result.getValue($r);
        if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(value)) {
            if (((String) value) == null) {
                Toast.makeText($act, "没有新消息，记忆已是最新", 0).show();
            } else {
                this$0.showMemory($act, $talker);
            }
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(value);
        if (thM3562exceptionOrNullimpl != null) {
            Toast.makeText($act, "更新失败：" + this$0.friendly(thM3562exceptionOrNullimpl), 1).show();
        }
    }

    private final int advisorNotifId(String talker) {
        return (talker.hashCode() & 255) + 19968;
    }

    private final void cancelAdvisorNotification(String talker) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            ((NotificationManager) wechatAdvisor.app.getSystemService(NotificationManager.class)).cancel(wechatAdvisor.advisorNotifId(talker));
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void notifyAdvisorProgress(String talker, String name, String text) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            NotificationManager notificationManager = (NotificationManager) wechatAdvisor.app.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel("hxd_advisor_progress", "AI 参谋分析进度", 2));
            Notification notificationBuild = new Notification.Builder(wechatAdvisor.app, "hxd_advisor_progress").setSmallIcon(17301583).setContentTitle("AI 参谋分析中 · " + name).setContentText(text).setOngoing(true).setOnlyAlertOnce(true).setProgress(0, 0, true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManager.notify(wechatAdvisor.advisorNotifId(talker), notificationBuild);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void notifyAdvisorDone(String talker, String name, String title, String summary, String detail) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            NotificationManager notificationManager = (NotificationManager) wechatAdvisor.app.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel("hxd_advisor_done", "AI 参谋分析完成", 3));
            Intent launchIntentForPackage = wechatAdvisor.app.getPackageManager().getLaunchIntentForPackage(wechatAdvisor.app.getPackageName());
            PendingIntent activity = null;
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(805306368);
            } else {
                launchIntentForPackage = null;
            }
            if (launchIntentForPackage != null) {
                activity = PendingIntent.getActivity(wechatAdvisor.app, wechatAdvisor.advisorNotifId(talker), launchIntentForPackage, 201326592);
            }
            boolean z = true;
            Notification.Builder autoCancel = new Notification.Builder(wechatAdvisor.app, "hxd_advisor_done").setSmallIcon(17301569).setContentTitle(title).setContentText(summary).setAutoCancel(true);
            Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
            if (activity != null) {
                autoCancel.setContentIntent(activity);
            }
            String str = detail;
            if (str != null && !StringsKt.isBlank(str)) {
                z = false;
            }
            if (!z) {
                autoCancel.setStyle(new Notification.BigTextStyle().bigText(detail));
            }
            notificationManager.notify(wechatAdvisor.advisorNotifId(talker), autoCancel.build());
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void runAnalysis(Activity act, final String talker, final String goal, final boolean rebuild) {
        if (this.analysisStage.putIfAbsent(talker, "准备中…") != null) {
            Toast.makeText(act, "正在后台分析，完成后会通知提醒", 0).show();
            return;
        }
        this.unreadAdvice.remove(talker);
        RemotePrefs p = prefs();
        final ClaudeReplier.Llm llm = new ClaudeReplier.Llm(AutoReplyPrefs.llm(p, "advisor"));
        String string = p.getString("style_note", "");
        final String style = string == null ? "" : string;
        final String name = WechatData.INSTANCE.displayName(talker);
        Toast.makeText(act, "已在后台分析，可切走干别的，完成后通知提醒", 0).show();
        updateButton(act);
        notifyAdvisorProgress(talker, name, "正在读取聊天记录…");
        this.io.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                WechatAdvisor.runAnalysis$lambda$113(talker, WechatAdvisor.this, llm, rebuild, name, goal, style);
            }
        });
    }

    private static final void runAnalysis$stage(WechatAdvisor this$0, String $talker, String name, String msg) {
        this$0.analysisStage.put($talker, msg);
        this$0.notifyAdvisorProgress($talker, name, msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:75:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01f8  */
    public static final void runAnalysis$lambda$113(final String $talker, final WechatAdvisor this$0, ClaudeReplier.Llm $llm, boolean $rebuild, final String $name, String $goal, String $style) {
        String str = "";
        ClaudeReplier.Llm llm;
        Object result = null;
        Throwable thM3562exceptionOrNullimpl;
        String str2 = "";
        long j;
        WechatData.Memory memoryLoadMemory;
        Object objM3559constructorimpl = null;
        String text;
        long t0 = System.currentTimeMillis();
        int length = 0;
        boolean group = com.qq.xposedtest.KtShim.Strings.endsWith$default($talker, "@chatroom", false, 2, (Object) null);
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            long jCurrentTimeMillis = System.currentTimeMillis() - 172800000;
            WechatData.Memory memoryLoadMemory2 = $rebuild ? null : WechatData.INSTANCE.loadMemory($talker);
            try {
                if (memoryLoadMemory2 == null) {
                    runAnalysis$stage(this$0, $talker, $name, "第一次分析，先读近期聊天建立记忆…");
                    MemoryUpdater.INSTANCE.update($talker, true);
                    j = jCurrentTimeMillis;
                    memoryLoadMemory = WechatData.INSTANCE.loadMemory($talker);
                } else {
                    j = jCurrentTimeMillis;
                    int iCountBetween = WechatData.INSTANCE.countBetween($talker, memoryLoadMemory2.getLastMsgTime(), j);
                    if (iCountBetween < 50 || memoryLoadMemory2.getDeepPending() || MemoryUpdater.INSTANCE.deepRunning($talker)) {
                        memoryLoadMemory = memoryLoadMemory2;
                    } else {
                        runAnalysis$stage(this$0, $talker, $name, "记忆落后 " + iCountBetween + " 条，先更新记忆…");
                        try {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(MemoryUpdater.Companion.update$default(MemoryUpdater.INSTANCE, $talker, false, 2, null));
                        } catch (Throwable th) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                        if (thM3562exceptionOrNullimpl2 != null) {
                            this$0.log("分析前更新记忆失败（用旧记忆继续）: " + thM3562exceptionOrNullimpl2);
                        }
                        WechatData.Memory memoryLoadMemory3 = WechatData.INSTANCE.loadMemory($talker);
                        if (memoryLoadMemory3 == null) {
                            memoryLoadMemory3 = memoryLoadMemory2;
                        }
                        memoryLoadMemory = memoryLoadMemory3;
                    }
                }
                if (VoiceText.INSTANCE.enabled()) {
                    runAnalysis$stage(this$0, $talker, $name, "正在把最近的语音转成文字…");
                    int iTranscribeRecent = VoiceText.INSTANCE.transcribeRecent($talker, j, 15);
                    if (iTranscribeRecent > 0) {
                        this$0.log("分析前转写了 " + iTranscribeRecent + " 条语音");
                    }
                }
                if (ImageText.INSTANCE.enabled()) {
                    runAnalysis$stage(this$0, $talker, $name, "正在并发看最近的图片…");
                    int iDescribeRecent = ImageText.INSTANCE.describeRecent($talker, j, 8);
                    if (iDescribeRecent > 0) {
                        this$0.log("分析前描述了 " + iDescribeRecent + " 张图片");
                    }
                }
                runAnalysis$stage(this$0, $talker, $name, "正在分析最近两天的聊天…");
                try {
                    Pair<String, Integer> pairRecent = WechatData.INSTANCE.recent($talker, group, j, 200, 30);
                    String strComponent1 = pairRecent.component1();
                    int iIntValue = pairRecent.component2().intValue();
                    if (memoryLoadMemory != null) {
                        try {
                            String text2 = memoryLoadMemory.getText();
                            if (text2 != null) {
                                length = text2.length();
                            }
                        } catch (Throwable th2) {
                            Throwable th = th2;
                            str = "分析 ";
                            llm = $llm;
                            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            this$0.analysisStage.remove($talker);
                            String str3 = llm.provider;
                            String str4 = llm.model;
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - t0;
                            boolean zM3566isSuccessimpl = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
                            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
                            if (thM3562exceptionOrNullimpl != null) {
                                str2 = String.valueOf(thM3562exceptionOrNullimpl);
                            }
                            this$0.log(str + $talker + " [" + str3 + "/" + str4 + "] 用时 " + jCurrentTimeMillis2 + "ms ok=" + zM3566isSuccessimpl + " " + str2);
                            final Object _res_r = result;
                            this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda54
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WechatAdvisor.runAnalysis$lambda$113$lambda$112(this$0, $talker, _res_r, $name);
                                }
                            });
                        }
                    }
                    this$0.log("分析 " + $talker + " 记忆 " + length + " 字 + 最近 " + iIntValue + " 条");
                    str = "分析 ";
                    llm = $llm;
                    try {
                        result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ClaudeReplier.analyze(llm, $name, group, $goal, $style, group ? "" : this$0.stats($talker), (memoryLoadMemory == null || (text = memoryLoadMemory.getText()) == null) ? "" : text, strComponent1));
                    } catch (Throwable th3) {
                        Throwable th = th3;
                        Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    Throwable th = th4;
                    str = "分析 ";
                    llm = $llm;
                }
            } catch (Throwable th5) {
                Throwable th = th5;
                str = "分析 ";
                llm = $llm;
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                this$0.analysisStage.remove($talker);
                String str5 = llm.provider;
                String str6 = llm.model;
                long jCurrentTimeMillis3 = System.currentTimeMillis() - t0;
                boolean zM3566isSuccessimpl2 = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
                thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
                if (thM3562exceptionOrNullimpl != null) {
                    str2 = String.valueOf(thM3562exceptionOrNullimpl);
                }
                this$0.log(str + $talker + " [" + str5 + "/" + str6 + "] 用时 " + jCurrentTimeMillis3 + "ms ok=" + zM3566isSuccessimpl2 + " " + str2);
                final Object _res_r = result;
                this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda54
                    @Override // java.lang.Runnable
                    public final void run() {
                        WechatAdvisor.runAnalysis$lambda$113$lambda$112(this$0, $talker, _res_r, $name);
                    }
                });
            }
        } catch (Throwable th6) {
            Throwable th = th6;
            str = "分析 ";
            llm = $llm;
        }
        this$0.analysisStage.remove($talker);
        String str7 = llm.provider;
        String str8 = llm.model;
        long jCurrentTimeMillis4 = System.currentTimeMillis() - t0;
        boolean zM3566isSuccessimpl3 = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
        thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
        if (thM3562exceptionOrNullimpl != null) {
            str2 = String.valueOf(thM3562exceptionOrNullimpl);
        }
        this$0.log(str + $talker + " [" + str7 + "/" + str8 + "] 用时 " + jCurrentTimeMillis4 + "ms ok=" + zM3566isSuccessimpl3 + " " + str2);
        final Object _res_r = result;
        this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda54
            @Override // java.lang.Runnable
            public final void run() {
                WechatAdvisor.runAnalysis$lambda$113$lambda$112(this$0, $talker, _res_r, $name);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAnalysis$lambda$113$lambda$112(WechatAdvisor this$0, String $talker, Object $result, String $name) {
        String strReplace$default;
        String str = "";
        WeakReference<Object> weakReference = this$0.current;
        Object curFrag = weakReference != null ? weakReference.get() : null;
        Activity curAct = curFrag != null ? this$0.activityOf(curFrag) : null;
        boolean onSameChat = (curFrag == null || curAct == null || curAct.isFinishing() || curAct.isDestroyed() || !curAct.hasWindowFocus() || !Intrinsics.areEqual(this$0.currentTalker(curFrag, curAct), $talker)) ? false : true;
        if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl($result)) {
            ClaudeReplier.Advice advice = (ClaudeReplier.Advice) $result;
            Intrinsics.checkNotNull(advice);
            AdviceCache adviceCache = new AdviceCache(advice, System.currentTimeMillis());
            this$0.latestAdvice.put($talker, adviceCache);
            if (onSameChat) {
                this$0.cancelAdvisorNotification($talker);
                Intrinsics.checkNotNull(curAct);
                this$0.updateButton(curAct);
                Intrinsics.checkNotNull(curFrag);
                this$0.showAdvice(curFrag, curAct, $talker, advice);
            } else {
                this$0.unreadAdvice.put($talker, adviceCache);
                if (curAct != null) {
                    Activity activity = !curAct.isFinishing() && !curAct.isDestroyed() ? curAct : null;
                    if (activity != null) {
                        this$0.updateButton(activity);
                    }
                }
                List<ClaudeReplier.Candidate> candidates = advice.candidates;
                Intrinsics.checkNotNullExpressionValue(candidates, "candidates");
                ClaudeReplier.Candidate candidate = (ClaudeReplier.Candidate) CollectionsKt.getOrNull(candidates, advice.recommend);
                if (candidate == null || (str = candidate.text) == null || (strReplace$default = com.qq.xposedtest.KtShim.Strings.replace$default(str, '\n', ' ', false, 4, (Object) null)) == null) {
                    strReplace$default = "";
                }
                String str2 = strReplace$default;
                String str3 = str2.length() > 0 ? "推荐：" + str2 : "回到聊天页点「AI 有结果」查看";
                StringBuilder sb = new StringBuilder();
                String analysis = advice.analysis;
                Intrinsics.checkNotNullExpressionValue(analysis, "analysis");
                if (!StringsKt.isBlank(analysis)) {
                    String analysis2 = advice.analysis;
                    Intrinsics.checkNotNullExpressionValue(analysis2, "analysis");
                    sb.append(StringsKt.trim((CharSequence) analysis2).toString()).append("\n\n");
                }
                if (str2.length() > 0) {
                    sb.append("⭐ 推荐回复：").append(str2);
                }
                this$0.notifyAdvisorDone($talker, $name, "AI 参谋已完成 · " + $name, str3, sb.toString());
            }
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl($result);
        if (thM3562exceptionOrNullimpl != null) {
            String strFriendly = this$0.friendly(thM3562exceptionOrNullimpl);
            if (onSameChat) {
                this$0.cancelAdvisorNotification($talker);
                Intrinsics.checkNotNull(curAct);
                this$0.updateButton(curAct);
                Toast.makeText(curAct, "分析失败：" + strFriendly, 1).show();
                return;
            }
            if (curAct != null) {
                Activity activity2 = !curAct.isFinishing() && !curAct.isDestroyed() ? curAct : null;
                if (activity2 != null) {
                    this$0.updateButton(activity2);
                }
            }
            this$0.notifyAdvisorDone($talker, $name, "AI 参谋分析失败 · " + $name, strFriendly, null);
        }
    }

    private final String friendly(Throwable e) {
        String m = e.getMessage();
        if (m == null) {
            m = e.getClass().getSimpleName();
        }
        Intrinsics.checkNotNull(m);
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "credit balance", false, 2, (Object) null)) {
            return "Anthropic 账户余额不足，去 console.anthropic.com 的 Billing 充值";
        }
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "余额", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "Insufficient Balance", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "arrearage", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "402", false, 2, (Object) null)) {
            return "服务商账户余额不足或欠费，去对应控制台充值，或在模块里换个服务商/免费模型";
        }
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "model", false, 2, (Object) null) && (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "not exist", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "not found", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "不存在", false, 2, (Object) null))) {
            return "模型名不可用，在模块里点「刷新模型列表」重新选";
        }
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "authentication", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "401", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "API_KEY_INVALID", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "API key not valid", false, 2, (Object) null)) {
            return "API key 无效或已作废，去模块页面换一个";
        }
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "rate_limit", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "429", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "RESOURCE_EXHAUSTED", false, 2, (Object) null)) {
            return "请求太频繁或额度受限，稍后再试";
        }
        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "overloaded", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) m, (CharSequence) "529", false, 2, (Object) null)) {
            return "Claude 服务繁忙，稍后再试";
        }
        if ((e instanceof UnknownHostException) || (e instanceof SocketTimeoutException)) {
            return "网络不通或超时";
        }
        return StringsKt.take(m, 120);
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, android.app.AlertDialog] */
    private final void showAdvice(final Object f, final Activity act, final String talker, ClaudeReplier.Advice a) {
        final Ref.ObjectRef dialog = new Ref.ObjectRef();
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(dp(20.0f), dp(8.0f), dp(20.0f), dp(8.0f));
        TextView textView = new TextView(act);
        textView.setText(a.analysis);
        textView.setTextSize(13.0f);
        textView.setLineSpacing(0.0f, 1.15f);
        linearLayout.addView(textView);
        Iterable candidates = a.candidates;
        Intrinsics.checkNotNullExpressionValue(candidates, "candidates");
        Iterable iterable = candidates;
        int i = 0;
        for (Object obj : iterable) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final ClaudeReplier.Candidate candidate = (ClaudeReplier.Candidate) obj;
            TextView textView2 = new TextView(act);
            String str = i == a.recommend ? "⭐ 推荐 · " : "";
            textView2.setText(str + candidate.style + "\n" + candidate.text + "\n适用：" + candidate.when + "\n风险：" + candidate.risk);
            textView2.setTextSize(14.0f);
            textView2.setPadding(dp(12.0f), dp(10.0f), dp(12.0f), dp(10.0f));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(dp(8.0f));
            gradientDrawable.setStroke(dp(1.0f), 1426571616);
            textView2.setBackground(gradientDrawable);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = dp(10.0f);
            textView2.setLayoutParams(layoutParams);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WechatAdvisor.showAdvice$lambda$121$lambda$120$lambda$118(WechatAdvisor.this, f, act, candidate, dialog, view);
                }
            });
            textView2.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda11
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return WechatAdvisor.showAdvice$lambda$121$lambda$120$lambda$119(act, candidate, view);
                }
            });
            linearLayout.addView(textView2);
            i = i2;
        }
        TextView textView3 = new TextView(act);
        textView3.setText("点候选填进输入框（不会自动发送），长按复制");
        textView3.setTextSize(11.0f);
        textView3.setPadding(0, dp(10.0f), 0, 0);
        linearLayout.addView(textView3);
        TextView textView4 = new TextView(act);
        textView4.setText("💬 对局面有疑问？和 AI 继续讨论这段聊天 ›");
        textView4.setTextSize(14.0f);
        textView4.setTypeface(null, 1);
        textView4.setTextColor(-16268960);
        textView4.setPadding(0, dp(12.0f), 0, dp(4.0f));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.showAdvice$lambda$124$lambda$123(dialog, WechatAdvisor.this, act, talker, view);
            }
        });
        linearLayout.addView(textView4);
        AlertDialog.Builder title = new AlertDialog.Builder(act).setTitle("AI 参谋 · " + WechatData.INSTANCE.displayName(talker));
        ScrollView scrollView = new ScrollView(act);
        scrollView.addView(linearLayout);
        Unit unit = Unit.INSTANCE;
        dialog.element = title.setView(scrollView).setPositiveButton("重新分析", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                WechatAdvisor.this.openAnalyzeDialog(f, act, talker);
            }
        }).setNegativeButton("关闭", (DialogInterface.OnClickListener) null).setNeutralButton("看记忆", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda44
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                try { WechatAdvisor.this.showMemory(act, talker); } catch (Exception _e) { throw new RuntimeException(_e); }
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showAdvice$lambda$121$lambda$120$lambda$118(WechatAdvisor this$0, Object $f, Activity $act, ClaudeReplier.Candidate $c, Ref.ObjectRef $dialog, View it) {
        AlertDialog alertDialog;
        String text = $c.text;
        Intrinsics.checkNotNullExpressionValue(text, "text");
        this$0.fillInput($f, $act, text);
        if ($dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) $dialog.element;
        }
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showAdvice$lambda$121$lambda$120$lambda$119(Activity $act, ClaudeReplier.Candidate $c, View it) {
        ((ClipboardManager) $act.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("reply", $c.text));
        Toast.makeText($act, "已复制", 0).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void showAdvice$lambda$124$lambda$123(Ref.ObjectRef $dialog, WechatAdvisor this$0, Activity $act, String $talker, View it) {
        AlertDialog alertDialog;
        if ($dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) $dialog.element;
        }
        alertDialog.dismiss();
        this$0.openDiscussDialog($act, $talker);
    }

    private final int discussNotifId(String talker) {
        return (talker.hashCode() & 255) + 20224;
    }

    private final void cancelDiscussNotification(String talker) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            ((NotificationManager) wechatAdvisor.app.getSystemService(NotificationManager.class)).cancel(wechatAdvisor.discussNotifId(talker));
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void notifyDiscussProgress(String talker, String name, String text) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            NotificationManager notificationManager = (NotificationManager) wechatAdvisor.app.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel("hxd_advisor_progress", "AI 参谋分析进度", 2));
            Notification notificationBuild = new Notification.Builder(wechatAdvisor.app, "hxd_advisor_progress").setSmallIcon(17301583).setContentTitle("AI 讨论中 · " + name).setContentText(text).setOngoing(true).setOnlyAlertOnce(true).setProgress(0, 0, true).build();
            Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
            notificationManager.notify(wechatAdvisor.discussNotifId(talker), notificationBuild);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void notifyDiscussDone(String talker, String name, String title, String summary, String detail) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            NotificationManager notificationManager = (NotificationManager) wechatAdvisor.app.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(new NotificationChannel("hxd_advisor_done", "AI 参谋分析完成", 3));
            Intent launchIntentForPackage = wechatAdvisor.app.getPackageManager().getLaunchIntentForPackage(wechatAdvisor.app.getPackageName());
            PendingIntent activity = null;
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(805306368);
            } else {
                launchIntentForPackage = null;
            }
            if (launchIntentForPackage != null) {
                activity = PendingIntent.getActivity(wechatAdvisor.app, wechatAdvisor.discussNotifId(talker), launchIntentForPackage, 201326592);
            }
            boolean z = true;
            Notification.Builder autoCancel = new Notification.Builder(wechatAdvisor.app, "hxd_advisor_done").setSmallIcon(17301569).setContentTitle(title).setContentText(summary).setAutoCancel(true);
            Intrinsics.checkNotNullExpressionValue(autoCancel, "setAutoCancel(...)");
            if (activity != null) {
                autoCancel.setContentIntent(activity);
            }
            String str = detail;
            if (str != null && !StringsKt.isBlank(str)) {
                z = false;
            }
            if (!z) {
                autoCancel.setStyle(new Notification.BigTextStyle().bigText(detail));
            }
            notificationManager.notify(wechatAdvisor.discussNotifId(talker), autoCancel.build());
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda9] */
    /* JADX WARN: Type inference failed for: r2v20, types: [T, android.app.AlertDialog] */
    private final void openDiscussDialog(final Activity act, final String talker) {
        AlertDialog alertDialog;
        AlertDialog alertDialog2;
        AlertDialog alertDialog3;
        this.unreadDiscuss.remove(talker);
        cancelDiscussNotification(talker);
        updateButton(act);
        final String name = WechatData.INSTANCE.displayName(talker);
        final List<WechatData.DiscussEntry> listDiscussTurnsFor = discussTurnsFor(talker);
        final TextView textView = new TextView(act);
        textView.setTextSize(11.0f);
        textView.setTextColor(-7829368);
        TextView textView2 = new TextView(act);
        textView2.setText("刷新记录");
        textView2.setTextSize(12.0f);
        textView2.setTextColor(-14776091);
        textView2.setPadding(dp(10.0f), dp(2.0f), dp(4.0f), dp(2.0f));
        TextView textView3 = new TextView(act);
        textView3.setText("清空对话");
        textView3.setTextSize(12.0f);
        textView3.setTextColor(-1754827);
        textView3.setPadding(dp(10.0f), dp(2.0f), 0, dp(2.0f));
        LinearLayout linearLayout = new LinearLayout(act);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(0, 0, 0, dp(6.0f));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout.addView(textView2);
        linearLayout.addView(textView3);
        final LinearLayout linearLayout2 = new LinearLayout(act);
        linearLayout2.setOrientation(1);
        linearLayout2.setPadding(0, dp(4.0f), 0, dp(4.0f));
        final ScrollView scrollView = new ScrollView(act);
        scrollView.addView(linearLayout2);
        scrollView.setLayoutParams(new LinearLayout.LayoutParams(-1, dp(340.0f)));
        final EditText editText = new EditText(act);
        editText.setHint("想和 AI 聊什么？如：ta 这句什么意思 / 帮我复盘");
        editText.setTextSize(14.0f);
        editText.setInputType(131073);
        editText.setMaxLines(4);
        editText.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView textView4 = new TextView(act);
        textView4.setText("发送");
        textView4.setTextSize(14.0f);
        textView4.setTextColor(-1);
        textView4.setGravity(17);
        textView4.setPadding(dp(14.0f), dp(8.0f), dp(14.0f), dp(8.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dp(6.0f));
        gradientDrawable.setColor(-16268960);
        textView4.setBackground(gradientDrawable);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = dp(8.0f);
        textView4.setLayoutParams(layoutParams);
        LinearLayout linearLayout3 = new LinearLayout(act);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(80);
        linearLayout3.setPadding(0, dp(8.0f), 0, 0);
        linearLayout3.addView(editText);
        linearLayout3.addView(textView4);
        LinearLayout linearLayout4 = new LinearLayout(act);
        linearLayout4.setOrientation(1);
        linearLayout4.setPadding(dp(16.0f), dp(8.0f), dp(16.0f), dp(8.0f));
        linearLayout4.addView(linearLayout);
        linearLayout4.addView(scrollView);
        linearLayout4.addView(linearLayout3);
        final Ref.ObjectRef sendQuestion = new Ref.ObjectRef();
        final Ref.ObjectRef dialog = new Ref.ObjectRef();
        sendQuestion.element = new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                try { return WechatAdvisor.openDiscussDialog$lambda$184(act, WechatAdvisor.this, talker, listDiscussTurnsFor, editText, name, (String) obj); } catch (Throwable _e) { throw new RuntimeException(_e); }
            }
        };
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.openDiscussDialog$lambda$185(sendQuestion, editText, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.openDiscussDialog$lambda$186(WechatAdvisor.this, talker, act, textView, view);
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WechatAdvisor.openDiscussDialog$lambda$188(listDiscussTurnsFor, talker, WechatAdvisor.this, linearLayout2, textView4, act, scrollView, textView, sendQuestion, view);
            }
        });
        openDiscussDialog$renderMessages(linearLayout2, this, talker, textView4, listDiscussTurnsFor, act, scrollView, textView, sendQuestion);
        dialog.element = new AlertDialog.Builder(act).setTitle("和 AI 讨论 · " + name).setView(linearLayout4).setNegativeButton("收起到后台", (DialogInterface.OnClickListener) null).show();
        if (dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog = null;
        } else {
            alertDialog = (AlertDialog) dialog.element;
        }
        alertDialog.setCanceledOnTouchOutside(true);
        this.discussUiRefresh.put(talker, new Function0() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WechatAdvisor.openDiscussDialog$lambda$189(act, dialog, linearLayout2, WechatAdvisor.this, talker, textView4, listDiscussTurnsFor, scrollView, textView, sendQuestion);
            }
        });
        if (dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog2 = null;
        } else {
            alertDialog2 = (AlertDialog) dialog.element;
        }
        alertDialog2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda15
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                WechatAdvisor.openDiscussDialog$lambda$190(WechatAdvisor.this, talker, act, dialogInterface);
            }
        });
        if (dialog.element == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialog");
            alertDialog3 = null;
        } else {
            alertDialog3 = (AlertDialog) dialog.element;
        }
        Window window = alertDialog3.getWindow();
        if (window != null) {
            window.clearFlags(131080);
        }
    }

    private static final void openDiscussDialog$refreshStatus(WechatAdvisor this$0, String $talker, TextView statusTv) {
        CharSequence charSequence = "";
        DiscussContext ctx = this$0.discussContexts.get($talker);
        if (ctx != null) {
            String ts = new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date(ctx.getLoadedAt()));
            charSequence = "已读记忆 + 最近 " + ctx.getMsgCount() + " 条（" + ts + "）";
        }
        statusTv.setText(charSequence);
    }

    private static final void openDiscussDialog$renderMessages(LinearLayout msgContainer, WechatAdvisor this$0, String $talker, TextView sendBtn, List<WechatData.DiscussEntry> list, final Activity $act, final ScrollView scroll, TextView statusTv, final Ref.ObjectRef<Function1<String, Unit>> objectRef) {
        List snapshot;
        openDiscussDialog$refreshStatus(this$0, $talker, statusTv);
        msgContainer.removeAllViews();
        String stageText = this$0.discussStage.get($talker);
        int i = 0;
        boolean busy = stageText != null;
        sendBtn.setEnabled(!busy);
        sendBtn.setAlpha(busy ? 0.5f : 1.0f);
        synchronized (list) {
            snapshot = CollectionsKt.toList(list);
        }
        boolean z = true;
        if (snapshot.isEmpty() && !busy) {
            TextView textView = new TextView($act);
            textView.setText("可以直接提问，也可以点下面快捷问题：");
            textView.setTextSize(12.0f);
            textView.setTextColor(-7829368);
            textView.setPadding(0, this$0.dp(4.0f), 0, this$0.dp(8.0f));
            msgContainer.addView(textView);
            List<String> quickPrompts = CollectionsKt.listOf(new String[]{"对方最近这几句什么意思？怎么看 ta 现在的态度", "客观分析下对方现在对我的真实想法和关系走势", "复盘下最近这段聊天，我有没有哪里处理得不好"});
            for (final String q : quickPrompts) {
                TextView textView2 = new TextView($act);
                List quickPrompts2 = quickPrompts;
                textView2.setText("💡 " + q);
                textView2.setTextSize(13.0f);
                textView2.setTextColor(-15066598);
                textView2.setPadding(this$0.dp(10.0f), this$0.dp(8.0f), this$0.dp(10.0f), this$0.dp(8.0f));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(this$0.dp(8.0f));
                gradientDrawable.setColor(-855051);
                gradientDrawable.setStroke(this$0.dp(1.0f), 570425344);
                textView2.setBackground(gradientDrawable);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.bottomMargin = this$0.dp(8.0f);
                textView2.setLayoutParams(layoutParams);
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda24
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WechatAdvisor.openDiscussDialog$renderMessages$lambda$150$lambda$149(objectRef, q, view);
                    }
                });
                msgContainer.addView(textView2);
                quickPrompts = quickPrompts2;
            }
        } else {
            Iterator it = snapshot.iterator();
            while (it.hasNext()) {
                final WechatData.DiscussEntry t = (WechatData.DiscussEntry) it.next();
                LinearLayout row = new LinearLayout($act);
                row.setOrientation(i);
                row.setGravity(t.isUser() ? 8388613 : 8388611);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                Iterator it2 = it;
                layoutParams2.bottomMargin = this$0.dp(8.0f);
                row.setLayoutParams(layoutParams2);
                TextView textView3 = new TextView($act);
                textView3.setText(t.getText());
                textView3.setTextSize(14.0f);
                textView3.setLineSpacing(0.0f, 1.18f);
                textView3.setTextColor(-15066598);
                textView3.setTextIsSelectable(z);
                textView3.setPadding(this$0.dp(11.0f), this$0.dp(8.0f), this$0.dp(11.0f), this$0.dp(8.0f));
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(this$0.dp(10.0f));
                gradientDrawable2.setColor(t.isUser() ? -2492482 : -855051);
                textView3.setBackground(gradientDrawable2);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                if (t.isUser()) {
                    layoutParams3.leftMargin = this$0.dp(36.0f);
                } else {
                    layoutParams3.rightMargin = this$0.dp(24.0f);
                }
                textView3.setLayoutParams(layoutParams3);
                if (!t.isUser()) {
                    textView3.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda25
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            return WechatAdvisor.openDiscussDialog$renderMessages$lambda$156$lambda$155($act, t, view);
                        }
                    });
                }
                row.addView(textView3);
                msgContainer.addView(row);
                it = it2;
                i = 0;
                z = true;
            }
            if (busy) {
                TextView textView4 = new TextView($act);
                textView4.setText("⏳ " + stageText + "\n（可直接关掉窗口干别的，回复好了会通知你）");
                textView4.setTextSize(12.0f);
                textView4.setTextColor(-14776091);
                textView4.setPadding(this$0.dp(8.0f), this$0.dp(6.0f), this$0.dp(8.0f), this$0.dp(6.0f));
                msgContainer.addView(textView4);
            }
        }
        scroll.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                scroll.fullScroll(130);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$renderMessages$lambda$150$lambda$149(Ref.ObjectRef $sendQuestion, String $q, View it) {
        Function1 function1 = (Function1) $sendQuestion.element;
        if (function1 != null) {
            function1.invoke($q);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean openDiscussDialog$renderMessages$lambda$156$lambda$155(Activity $act, WechatData.DiscussEntry $t, View it) {
        ((ClipboardManager) $act.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("ai_discuss", $t.getText()));
        Toast.makeText($act, "已复制 AI 回复", 0).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit openDiscussDialog$lambda$184(Activity $act, final WechatAdvisor this$0, final String $talker, final List $turns, EditText $input, final String $name, String raw) throws Throwable {
        final String priorTranscript;
        Intrinsics.checkNotNullParameter(raw, "raw");
        final String q = StringsKt.trim((CharSequence) raw).toString();
        if (q.length() == 0) {
            Toast.makeText($act, "先输入想聊的问题", 0).show();
        } else if (this$0.discussStage.putIfAbsent($talker, "准备中…") != null) {
            Toast.makeText($act, "AI 正在回复上一条，稍等一下", 0).show();
        } else {
            RemotePrefs p = this$0.prefs();
            final ClaudeReplier.Llm llm = new ClaudeReplier.Llm(AutoReplyPrefs.llm(p, "advisor"));
            String key = llm.key;
            Intrinsics.checkNotNullExpressionValue(key, "key");
            if (StringsKt.isBlank(key)) {
                this$0.discussStage.remove($talker);
                Toast.makeText($act, "先在模块页面给当前服务商填 API key", 1).show();
            } else {
                this$0.unreadDiscuss.remove($talker);
                synchronized ($turns) {
                    priorTranscript = com.qq.xposedtest.KtShim.Collections.joinToString$default(CollectionsKt.takeLast($turns, 16), "\n", null, null, 0, null, new Function1() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WechatAdvisor.openDiscussDialog$lambda$184$lambda$160$lambda$159((WechatData.DiscussEntry) obj);
                        }
                    }, 30, null);
                }
                synchronized ($turns) {
                    try {
                        $turns.add(new WechatData.DiscussEntry(true, q, System.currentTimeMillis()));
                        while ($turns.size() > 60) {
                            try {
                                $turns.remove(0);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        WechatData.INSTANCE.saveDiscuss($talker, CollectionsKt.toList($turns));
                        $input.setText("");
                        openDiscussDialog$lambda$184$stage$163(this$0, $talker, $name, this$0.discussContexts.get($talker) == null ? "正在读取聊天记录…" : "AI 正在思考…");
                        this$0.updateButton($act);
                        this$0.io.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda41
                            @Override // java.lang.Runnable
                            public final void run() {
                                WechatAdvisor.openDiscussDialog$lambda$184$lambda$183($talker, this$0, llm, $name, priorTranscript, q, $turns);
                            }
                        });
                    } catch (Throwable ignored) {}
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence openDiscussDialog$lambda$184$lambda$160$lambda$159(WechatData.DiscussEntry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return (it.isUser() ? "我：" : "AI：") + it.getText();
    }

    private static final void openDiscussDialog$lambda$184$stage$163(final WechatAdvisor this$0, final String $talker, String name, String msg) {
        this$0.discussStage.put($talker, msg);
        this$0.notifyDiscussProgress($talker, name, msg);
        this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda53
            @Override // java.lang.Runnable
            public final void run() {
                WechatAdvisor.openDiscussDialog$lambda$184$stage$163$lambda$162(this$0, $talker);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$lambda$184$stage$163$lambda$162(WechatAdvisor this$0, String $talker) {
        Function0<Unit> function0 = this$0.discussUiRefresh.get($talker);
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:38:0x0107 A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:36:0x00f6, B:38:0x0107, B:39:0x010c, B:40:0x0113), top: B:54:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x010c A[Catch: all -> 0x0114, TryCatch #1 {all -> 0x0114, blocks: (B:36:0x00f6, B:38:0x0107, B:39:0x010c, B:40:0x0113), top: B:54:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    /* JADX WARN: Code duplicated, block: B:49:0x013f  */
    public static final void openDiscussDialog$lambda$184$lambda$183(final String $talker, final WechatAdvisor this$0, ClaudeReplier.Llm $llm, final String $name, String $priorTranscript, String $q, final List $turns) {
        ClaudeReplier.Llm llm;
        Object result;
        Throwable thM3562exceptionOrNullimpl;
        String str = "";
        String strDiscuss;
        long t0 = System.currentTimeMillis();
        boolean group = com.qq.xposedtest.KtShim.Strings.endsWith$default($talker, "@chatroom", false, 2, (Object) null);
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            DiscussContext discussContext = this$0.discussContexts.get($talker);
            if (discussContext == null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - 172800000;
                WechatData.Memory memoryLoadMemory = WechatData.INSTANCE.loadMemory($talker);
                String text = memoryLoadMemory != null ? memoryLoadMemory.getText() : null;
                if (text == null) {
                    text = "";
                }
                String str2 = text;
                if (VoiceText.INSTANCE.enabled()) {
                    openDiscussDialog$lambda$184$stage$163(this$0, $talker, $name, "正在转写最近语音…");
                    try {
                        Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(VoiceText.INSTANCE.transcribeRecent($talker, jCurrentTimeMillis, 15)));
                    } catch (Throwable th) {
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                }
                if (ImageText.INSTANCE.enabled()) {
                    openDiscussDialog$lambda$184$stage$163(this$0, $talker, $name, "正在识别最近图片…");
                    try {
                        Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(ImageText.INSTANCE.describeRecent($talker, jCurrentTimeMillis, 8)));
                    } catch (Throwable th2) {
                        Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                    }
                }
                try {
                    Pair<String, Integer> pairRecent = WechatData.INSTANCE.recent($talker, group, jCurrentTimeMillis, 200, 30);
                    DiscussContext discussContext2 = new DiscussContext(str2, group ? "" : this$0.stats($talker), pairRecent.component1(), pairRecent.component2().intValue(), System.currentTimeMillis());
                    this$0.discussContexts.put($talker, discussContext2);
                    discussContext = discussContext2;
                    openDiscussDialog$lambda$184$stage$163(this$0, $talker, $name, "AI 正在思考…");
                    llm = $llm;
                    try {
                        strDiscuss = ClaudeReplier.discuss(llm, $name, group, discussContext.getStats(), discussContext.getMemory(), discussContext.getHistory(), $priorTranscript, $q);
                        Intrinsics.checkNotNull(strDiscuss);
                        if (!StringsKt.isBlank(strDiscuss)) {
                            throw new IllegalStateException("模型未返回内容");
                        }
                        result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(strDiscuss);
                    } catch (Throwable th3) {
                        Throwable th = th3;
                        Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th4) {
                    Throwable th = th4;
                    llm = $llm;
                    Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    this$0.discussStage.remove($talker);
                    String str3 = llm.provider;
                    String str4 = llm.model;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - t0;
                    boolean zM3566isSuccessimpl = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
                    thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
                    if (thM3562exceptionOrNullimpl != null) {
                        str = String.valueOf(thM3562exceptionOrNullimpl);
                    }
                    this$0.log("讨论 " + $talker + " [" + str3 + "/" + str4 + "] 用时 " + jCurrentTimeMillis2 + "ms ok=" + zM3566isSuccessimpl + " " + str);
                    final Object result2 = result;
                    this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda28
                        @Override // java.lang.Runnable
                        public final void run() {
                            WechatAdvisor.openDiscussDialog$lambda$184$lambda$183$lambda$182(result2, this$0, $talker, $turns, $name);
                        }
                    });
                }
            } else {
                openDiscussDialog$lambda$184$stage$163(this$0, $talker, $name, "AI 正在思考…");
                llm = $llm;
                strDiscuss = ClaudeReplier.discuss(llm, $name, group, discussContext.getStats(), discussContext.getMemory(), discussContext.getHistory(), $priorTranscript, $q);
                Intrinsics.checkNotNull(strDiscuss);
                if (!StringsKt.isBlank(strDiscuss)) {
                    throw new IllegalStateException("模型未返回内容");
                }
                result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(strDiscuss);
            }
        } catch (Throwable th5) {
            Throwable th = th5;
            llm = $llm;
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            result = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            this$0.discussStage.remove($talker);
            String str5 = llm.provider;
            String str6 = llm.model;
            long jCurrentTimeMillis3 = System.currentTimeMillis() - t0;
            boolean zM3566isSuccessimpl2 = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
            if (thM3562exceptionOrNullimpl != null) {
                str = String.valueOf(thM3562exceptionOrNullimpl);
            }
            this$0.log("讨论 " + $talker + " [" + str5 + "/" + str6 + "] 用时 " + jCurrentTimeMillis3 + "ms ok=" + zM3566isSuccessimpl2 + " " + str);
            final Object result3 = result;
            this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    WechatAdvisor.openDiscussDialog$lambda$184$lambda$183$lambda$182(result3, this$0, $talker, $turns, $name);
                }
            });
        }
        this$0.discussStage.remove($talker);
        String str7 = llm.provider;
        String str8 = llm.model;
        long jCurrentTimeMillis4 = System.currentTimeMillis() - t0;
        boolean zM3566isSuccessimpl3 = com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl(result);
        thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(result);
        if (thM3562exceptionOrNullimpl != null) {
            str = String.valueOf(thM3562exceptionOrNullimpl);
        }
        this$0.log("讨论 " + $talker + " [" + str7 + "/" + str8 + "] 用时 " + jCurrentTimeMillis4 + "ms ok=" + zM3566isSuccessimpl3 + " " + str);
        final Object result4 = result;
        this$0.main.post(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAdvisor$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                WechatAdvisor.openDiscussDialog$lambda$184$lambda$183$lambda$182(result4, this$0, $talker, $turns, $name);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$lambda$184$lambda$183$lambda$182(Object $result, WechatAdvisor this$0, String $talker, List $turns, String $name) {
        Activity activity;
        Object obj;
        List<WechatData.DiscussEntry> list;
        List<WechatData.DiscussEntry> list2;
        boolean z = false;
        if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl($result)) {
            String str = (String) $result;
            synchronized ($turns) {
                Intrinsics.checkNotNull(str);
                $turns.add(new WechatData.DiscussEntry(false, str, System.currentTimeMillis()));
                while ($turns.size() > 60) {
                    $turns.remove(0);
                }
                list2 = CollectionsKt.toList($turns);
            }
            WechatData.INSTANCE.saveDiscuss($talker, list2);
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl($result);
        if (thM3562exceptionOrNullimpl != null) {
            synchronized ($turns) {
                $turns.add(new WechatData.DiscussEntry(false, "（回复失败：" + this$0.friendly(thM3562exceptionOrNullimpl) + "）", System.currentTimeMillis()));
                list = CollectionsKt.toList($turns);
            }
            WechatData.INSTANCE.saveDiscuss($talker, list);
        }
        WeakReference<Object> weakReference = this$0.current;
        Activity curAct = (weakReference == null || (obj = weakReference.get()) == null) ? null : this$0.activityOf(obj);
        Function0<Unit> function0 = this$0.discussUiRefresh.get($talker);
        if (function0 != null) {
            this$0.cancelDiscussNotification($talker);
            function0.invoke();
            if (curAct != null) {
                Activity activity2 = curAct;
                if (!activity2.isFinishing() && !activity2.isDestroyed()) {
                    z = true;
                }
                activity = z ? curAct : null;
                if (activity != null) {
                    this$0.updateButton(activity);
                    return;
                }
                return;
            }
            return;
        }
        if (com.qq.xposedtest.KtShim.Result.m3566isSuccessimpl($result)) {
            String str2 = (String) $result;
            this$0.unreadDiscuss.put($talker, true);
            if (curAct != null) {
                Activity activity3 = curAct;
                Activity activity4 = !activity3.isFinishing() && !activity3.isDestroyed() ? curAct : null;
                if (activity4 != null) {
                    this$0.updateButton(activity4);
                }
            }
            Intrinsics.checkNotNull(str2);
            this$0.notifyDiscussDone($talker, $name, "AI 讨论已回复 · " + $name, StringsKt.take(StringsKt.trim((CharSequence) com.qq.xposedtest.KtShim.Strings.replace$default(str2, '\n', ' ', false, 4, (Object) null)).toString(), 60), str2);
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl($result);
        if (thM3562exceptionOrNullimpl2 != null) {
            if (curAct != null) {
                Activity activity5 = curAct;
                if (!activity5.isFinishing() && !activity5.isDestroyed()) {
                    z = true;
                }
                activity = z ? curAct : null;
                if (activity != null) {
                    this$0.updateButton(activity);
                }
            }
            this$0.notifyDiscussDone($talker, $name, "AI 讨论回复失败 · " + $name, this$0.friendly(thM3562exceptionOrNullimpl2), null);
        }
        com.qq.xposedtest.KtShim.Result.m3558boximpl($result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$lambda$185(Ref.ObjectRef $sendQuestion, EditText $input, View it) {
        Function1 function1 = (Function1) $sendQuestion.element;
        if (function1 != null) {
            function1.invoke($input.getText().toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$lambda$186(WechatAdvisor this$0, String $talker, Activity $act, TextView $statusTv, View it) {
        this$0.discussContexts.remove($talker);
        openDiscussDialog$refreshStatus(this$0, $talker, $statusTv);
        Toast.makeText($act, "已清空记录缓存，下次发送将重新读取最新聊天", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$lambda$188(List $turns, String $talker, WechatAdvisor this$0, LinearLayout $msgContainer, TextView $sendBtn, Activity $act, ScrollView $scroll, TextView $statusTv, Ref.ObjectRef $sendQuestion, View it) {
        synchronized ($turns) {
            $turns.clear();
            Unit unit = Unit.INSTANCE;
        }
        WechatData.INSTANCE.clearDiscuss($talker);
        this$0.discussContexts.remove($talker);
        openDiscussDialog$renderMessages($msgContainer, this$0, $talker, $sendBtn, $turns, $act, $scroll, $statusTv, $sendQuestion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit openDiscussDialog$lambda$189(Activity $act, Ref.ObjectRef $dialog, LinearLayout $msgContainer, WechatAdvisor this$0, String $talker, TextView $sendBtn, List $turns, ScrollView $scroll, TextView $statusTv, Ref.ObjectRef $sendQuestion) {
        AlertDialog alertDialog;
        if (!$act.isFinishing() && !$act.isDestroyed()) {
            if ($dialog.element == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dialog");
                alertDialog = null;
            } else {
                alertDialog = (AlertDialog) $dialog.element;
            }
            if (alertDialog.isShowing()) {
                openDiscussDialog$renderMessages($msgContainer, this$0, $talker, $sendBtn, $turns, $act, $scroll, $statusTv, $sendQuestion);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void openDiscussDialog$lambda$190(WechatAdvisor this$0, String $talker, Activity $act, DialogInterface it) {
        this$0.discussUiRefresh.remove($talker);
        if ($act.isFinishing() || $act.isDestroyed()) {
            return;
        }
        this$0.updateButton($act);
    }

    private final void fillInput(Object f, Activity act, String text) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatAdvisor wechatAdvisor = WechatAdvisor.this;
            try {
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(f, "getView", new Object[0]));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable ignored) {}
        Object next = null;
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        View root = objM3559constructorimpl instanceof View ? (View) objM3559constructorimpl : null;
        if (root == null) {
            root = act.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(root, "getDecorView(...)");
        }
        ArrayList edits = new ArrayList();
        fillInput$walk$192(edits, root);
        Iterator it = edits.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i = 2;
                int[] iArr = new int[2];
                ((EditText) next).getLocationOnScreen(iArr);
                int i2 = iArr[1];
                while (true) {
                    Object next2 = it.next();
                    int[] iArr2 = new int[i];
                    ((EditText) next2).getLocationOnScreen(iArr2);
                    int i3 = iArr2[1];
                    if (i2 < i3) {
                        next = next2;
                        i2 = i3;
                    }
                    if (!it.hasNext()) {
                        break;
                    } else {
                        i = 2;
                    }
                }
            }
        }
        EditText edit = (EditText) next;
        if (edit == null) {
            ((ClipboardManager) act.getSystemService(ClipboardManager.class)).setPrimaryClip(ClipData.newPlainText("reply", text));
            Toast.makeText(act, "没找到输入框，已复制到剪贴板", 0).show();
        } else {
            edit.setText(text);
            edit.setSelection(edit.getText().length());
            edit.requestFocus();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void fillInput$walk$192(ArrayList<EditText> arrayList, View view) {
        if ((view instanceof EditText) && ((EditText) view).isShown()) {
            arrayList.add((EditText) view);
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) view).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                fillInput$walk$192(arrayList, childAt);
            }
        }
    }

    private final String stats(String talker) throws IOException {
        int mine;
        long since = System.currentTimeMillis() - 2592000000L;
        ArrayList rows = new ArrayList();
        Cursor cursorQuery = WechatData.INSTANCE.query("SELECT isSend, createTime, type, length(content) FROM message WHERE talker=? AND createTime>? AND type!=10000 ORDER BY createTime", talker, Long.valueOf(since));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    rows.add(new Triple(Boolean.valueOf(cursor2.getInt(0) != 0), Long.valueOf(cursor2.getLong(1)), Integer.valueOf(cursor2.getInt(2) == 1 ? cursor2.getInt(3) : -1)));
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
        if (rows.isEmpty()) {
            return "近 30 天没有消息";
        }
        int myStart = 0;
        int theirStart = 0;
        ArrayList myLat = new ArrayList();
        ArrayList theirLat = new ArrayList();
        Triple prev = null;
        Iterator it = rows.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Triple r = (Triple) next;
            Triple p = prev;
            if (p == null || ((Number) r.getSecond()).longValue() - ((Number) p.getSecond()).longValue() > 21600000) {
                if (((Boolean) r.getFirst()).booleanValue()) {
                    myStart++;
                } else {
                    theirStart++;
                }
            } else if (((Boolean) r.getFirst()).booleanValue() != ((Boolean) p.getFirst()).booleanValue()) {
                (((Boolean) r.getFirst()).booleanValue() ? myLat : theirLat).add(Long.valueOf(((Number) r.getSecond()).longValue() - ((Number) p.getSecond()).longValue()));
            }
            prev = r;
        }
        ArrayList arrayList = rows;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            mine = 0;
        } else {
            mine = 0;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((Boolean) ((Triple) it2.next()).getFirst()).booleanValue() && (mine = mine + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return "消息数 我 " + mine + " / 对方 " + (rows.size() - mine) + "；对话轮次 我先开口 " + myStart + " / 对方先开口 " + theirStart + "；回复时延中位数 我 " + stats$med(myLat) + " / 对方 " + stats$med(theirLat) + "；平均字数 我 " + stats$avg(rows, true) + " / 对方 " + stats$avg(rows, false);
    }

    private static final String stats$med(List<Long> list) {
        StringBuilder sbAppend;
        String str = "";
        if (list.isEmpty()) {
            return "-";
        }
        long jLongValue = ((Number) CollectionsKt.sorted(list).get(list.size() / 2)).longValue();
        if (jLongValue < 120000) {
            sbAppend = new StringBuilder().append(jLongValue / ((long) 1000));
            str = "秒";
        } else {
            sbAppend = new StringBuilder().append(jLongValue / ((long) 60000));
            str = "分钟";
        }
        return sbAppend.append(str).toString();
    }

    private static final String stats$avg(ArrayList<Triple<Boolean, Long, Integer>> arrayList, boolean me) {
        Collection arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Triple triple = (Triple) next;
            if (((Boolean) triple.getFirst()).booleanValue() == me && ((Number) triple.getThird()).intValue() >= 0) {
                arrayList2.add(next);
            }
        }
        Iterable iterable = (List) arrayList2;
        Collection arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        Iterator it2 = iterable.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf(((Number) ((Triple) it2.next()).getThird()).intValue()));
        }
        double dAverageOfInt = CollectionsKt.averageOfInt((List) arrayList3);
        if (Double.isNaN(dAverageOfInt)) {
            return "-";
        }
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dAverageOfInt)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
