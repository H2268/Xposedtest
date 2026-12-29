package com.qq.xposedtest;

import android.app.Application;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.SeekBar;
import android.widget.Toast;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: BiliEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Í\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010%\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0010*\u0001N\u0018\u0000 \u0084\u00012\u00020\u0001:\u0006\u0084\u0001\u0085\u0001\u0086\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020%H\u0002J\u0010\u0010@\u001a\u00020>2\u0006\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010F\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\u0010\u0010G\u001a\u00020>2\u0006\u0010H\u001a\u00020\u001dH\u0002J\u0010\u0010I\u001a\u00020>2\u0006\u0010J\u001a\u00020%H\u0002J\u0010\u0010K\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010L\u001a\u00020>H\u0002J\u0018\u0010P\u001a\u00020>2\u0006\u0010Q\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020#H\u0002J4\u0010S\u001a\u00020>2\u0006\u0010T\u001a\u00020'2\u0006\u0010U\u001a\u00020'2\b\u0010V\u001a\u0004\u0018\u00010\u001d2\b\u0010W\u001a\u0004\u0018\u00010\u001d2\u0006\u0010R\u001a\u00020#H\u0002J,\u0010X\u001a\u00020#2\b\u0010V\u001a\u0004\u0018\u00010\u001d2\b\u0010W\u001a\u0004\u0018\u00010\u001d2\u0006\u0010R\u001a\u00020#2\u0006\u0010Y\u001a\u00020'H\u0002J\u0012\u0010Z\u001a\u00020>2\b\u0010[\u001a\u0004\u0018\u00010\u001dH\u0002J'\u0010\\\u001a\u0004\u0018\u00010'2\u0006\u0010]\u001a\u00020%2\u0006\u0010^\u001a\u00020%2\u0006\u0010_\u001a\u00020%H\u0002¢\u0006\u0002\u0010`J\u0010\u0010a\u001a\u00020%2\u0006\u0010b\u001a\u00020'H\u0002J\u0010\u0010c\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\u0016\u0010d\u001a\u0004\u0018\u00010e2\n\u0010f\u001a\u0006\u0012\u0002\b\u000303H\u0002J0\u0010g\u001a\u00020>2\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020k2\u0006\u0010l\u001a\u00020k2\u0006\u0010m\u001a\u00020k2\u0006\u0010n\u001a\u00020kH\u0002J\u001e\u0010o\u001a\u00020'2\u0006\u0010p\u001a\u00020\u001a2\f\u0010q\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\u0012\u0010r\u001a\u0004\u0018\u00010i2\u0006\u0010s\u001a\u00020\u001dH\u0002J\u001a\u0010t\u001a\u0004\u0018\u00010i2\u0006\u0010u\u001a\u00020\u001d2\u0006\u0010v\u001a\u00020wH\u0002J\u0010\u0010x\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\b\u0010y\u001a\u00020>H\u0002J\u0010\u0010z\u001a\u00020%2\u0006\u0010{\u001a\u00020%H\u0002J\u0010\u0010|\u001a\u00020%2\u0006\u0010}\u001a\u00020%H\u0002J\u0010\u0010~\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\u0013\u0010\u007f\u001a\u00020#2\t\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001dH\u0002J\u0011\u0010\u0081\u0001\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\u0011\u0010\u0082\u0001\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002J\u0011\u0010\u0083\u0001\u001a\u00020>2\u0006\u0010D\u001a\u00020EH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR#\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010(\u001a\u0014\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)X\u0082\u0004¢\u0006\u0002\n\u0000RN\u0010,\u001aB\u0012\f\u0012\n \u000e*\u0004\u0018\u00010%0%\u0012\f\u0012\n \u000e*\u0004\u0018\u00010#0# \u000e* \u0012\f\u0012\n \u000e*\u0004\u0018\u00010%0%\u0012\f\u0012\n \u000e*\u0004\u0018\u00010#0#\u0018\u00010-0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010.\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020'0)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020#00X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u00101\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u000303\u0012\u0004\u0012\u00020\u001d02X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00105\u001a\b\u0012\u0004\u0012\u00020600X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\u000b\u001a\u0004\b9\u0010:R\u000e\u0010<\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u00020NX\u0082\u0004¢\u0006\u0004\n\u0002\u0010O¨\u0006\u0087\u0001"}, d2 = {"Lcom/qq/xposedtest/BiliEnhanceHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "hooked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "ioExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getIoExecutor", "()Ljava/util/concurrent/ExecutorService;", "ioExecutor$delegate", "http", "Lokhttp3/OkHttpClient;", "getHttp", "()Lokhttp3/OkHttpClient;", "http$delegate", "appRef", "Landroid/app/Application;", "currentVideo", "Lcom/qq/xposedtest/BiliEnhanceHook$VideoMeta;", "activeCoreService", "Ljava/lang/ref/WeakReference;", "", "activeNewPlayer", "activeLegacyPlayer", "lastSeekBarRef", "Landroid/widget/SeekBar;", "pollerRunning", "", "lastObservedBvid", "", "lastObservedPosMs", "", "segmentCache", "", "", "Lcom/qq/xposedtest/BiliEnhanceHook$SkipSegment;", "inFlightBvids", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "lastSkippedAtMap", "cleaningClip", "Ljava/lang/ThreadLocal;", "nativeCanvasAccessorCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "missingAccessorMarker", "drawRectF", "Landroid/graphics/RectF;", "sponsorBarPaint", "Landroid/graphics/Paint;", "getSponsorBarPaint", "()Landroid/graphics/Paint;", "sponsorBarPaint$delegate", "composeBufferColor", "logI", "", "msg", "handleLoadPackage", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "captureApplication", "cl", "Ljava/lang/ClassLoader;", "hookViewReplies", "onArcObserved", "arc", "fetchBsbSegmentsAsync", "bvid", "hookPlayers", "ensurePollerStarted", "pollRunnable", "com/qq/xposedtest/BiliEnhanceHook$pollRunnable$1", "Lcom/qq/xposedtest/BiliEnhanceHook$pollRunnable$1;", "checkAndSkipFallback", "player", "isNewIjk", "evaluateAndSkip", "posMs", "durMs", "coreService", "fallbackPlayer", "performSeek", "targetMs", "tryParseSponsorFromReply", "replyInfo", "parseTimeToMs", "p1", "p2", "p3", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "fmtMs", "ms", "hookSeekBarOverlay", "findDeclaredOnDraw", "Ljava/lang/reflect/Method;", "startCls", "drawSponsorSegmentsOnCanvas", "canvas", "Landroid/graphics/Canvas;", "trackLeft", "", "trackTop", "trackWidth", "trackHeight", "resolveCurrentDurationMs", "meta", "segments", "extractNativeCanvas", "drawScope", "resolveNativeCanvasFromWrapper", "wrapper", "depth", "", "hookShareClickResult", "hookClipboardClean", "cleanBiliText", "input", "cleanSingleBiliUrl", "url", "hookCommentContent", "isUnwantedCommentUrl", "urlObj", "hookCommentMainList", "hookDetailUpperAdBanner", "hookDisableStoryRouter", "Companion", "SkipSegment", "VideoMeta", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BiliEnhanceHook implements IXposedHookLoadPackage {
    /* private */ static final String BSB_API_BASE = "https://bsb.prts.cc/api/skipSegments";
    /* private */ static final long BUFFER_COLOR_FALLBACK = 7421932181611610112L;
    /* private */ static final String CLS_AD_PAUSED_PANEL = "com.bilibili.ad.adview.videodetail.pausedpage.AdPausedPagePanel";
    /* private */ static final String CLS_AD_UPPER_BANNER_FLIPPER = "com.bilibili.ad.adview.videodetail.upper.banner.v2.flipper.BannerFlipperView";
    /* private */ static final String CLS_AD_UPPER_ROOT = "com.bilibili.ad.adview.videodetail.upper.AdUpperRootFrameLayout";
    /* private */ static final String CLS_BLROUTER = "com.bilibili.lib.blrouter.BLRouter";
    /* private */ static final String CLS_COMPOSE_DRAW_SCOPE = "androidx.compose.ui.graphics.drawscope.DrawScope";
    /* private */ static final String CLS_LEGACY_IJK = "tv.danmaku.ijk.media.player.IjkMediaPlayer";
    /* private */ static final String CLS_NEW_IJK = "com.bilibili.ijk.player.IJKMediaPlayer";
    /* private */ static final String CLS_PLAYER_PROGRESS_OBSERVER = "tv.danmaku.biliplayerv2.service.PlayerProgressObserver";
    /* private */ static final String CLS_REPLY_CONTENT = "com.bapis.bilibili.main.community.reply.v1.Content";
    /* private */ static final String CLS_REPLY_MAIN_LIST = "com.bapis.bilibili.main.community.reply.v1.MainListReply";
    /* private */ static final String CLS_ROUTE_REQUEST = "com.bilibili.lib.blrouter.RouteRequest";
    /* private */ static final String CLS_SEEKBAR_WIDGET_KT = "com.bilibili.ship.theseus2.united.player.seek.ui.PlayerSeekBarWidgetKt";
    /* private */ static final String CLS_SEEK_WIDGET_V3 = "com.bilibili.playerbizcommonv2.widget.seek.v3.PlayerSeekWidget3";
    /* private */ static final String CLS_SHARE_CLICK_RESULT = "com.bilibili.lib.sharewrapper.online.api.ShareClickResult";
    /* private */ static final String CLS_VIEW_LEGACY_REPLY = "com.bapis.bilibili.app.view.v1.ViewReply";
    /* private */ static final String CLS_VIEW_UNITE_REPLY = "com.bapis.bilibili.app.viewunite.v1.ViewReply";
    /* private */ static final double DURATION_TOLERANCE_SEC = 8.0d;
    /* private */ static final boolean ENABLE_CLEAN_SHARE_LINK = true;
    /* private */ static final boolean ENABLE_COMMENT_CLEAN = true;
    /* private */ static final boolean ENABLE_DISABLE_STORY = true;
    /* private */ static final boolean ENABLE_SEEKBAR_MARKER = true;
    /* private */ static final boolean ENABLE_SPONSOR_SKIP = true;
    /* private */ static final long MIN_SEGMENT_MS = 2000;
    /* private */ static final long POLL_INTERVAL_MS = 500;
    /* private */ static final long SKIP_TAIL_GUARD_MS = 1200;
    /* private */ static final String TAG = "BiliEnhanceHook";
    /* private */ static final String TARGET_PKG = "tv.danmaku.bili";
    /* private */ volatile WeakReference<Object> activeCoreService;
    /* private */ volatile WeakReference<Object> activeLegacyPlayer;
    /* private */ volatile WeakReference<Object> activeNewPlayer;
    /* private */ volatile Application appRef;
    /* private */ final ThreadLocal<Boolean> cleaningClip;
    /* private */ volatile long composeBufferColor;
    /* private */ volatile VideoMeta currentVideo;
    /* private */ final ThreadLocal<RectF> drawRectF;
    /* private */ final ConcurrentHashMap.KeySetView<String, Boolean> inFlightBvids;
    /* private */ volatile WeakReference<SeekBar> lastSeekBarRef;
    /* private */ final Map<String, Long> lastSkippedAtMap;
    /* private */ final Object missingAccessorMarker;
    /* private */ final ConcurrentHashMap<Class<?>, Object> nativeCanvasAccessorCache;
    /* private */ final Runnable pollRunnable;
    /* private */ volatile boolean pollerRunning;
    /* private */ final Map<String, List<SkipSegment>> segmentCache;

    /* JADX INFO: renamed from: sponsorBarPaint$delegate, reason: from kotlin metadata */
    /* private */ final Lazy sponsorBarPaint;
    /* private */ static final Set<String> TRACKING_QUERY_KEYS = SetsKt.setOf(new String[]{"vd_source", "share_source", "share_medium", "share_plat", "share_session_id", "share_tag", "share_from", "share_copy_from", "share_times", "unique_k", "bbid", "ts", "buvid", "from_spmid", "spmid", "mid", "up_id", "plat_id", "broadcast_type", "is_room_feed", "spm_id_from", "from_source", "msource", "refer_from"});
    /* private */ static final Regex BILI_URL_REGEX = new Regex("https?://[^\\s\"'<>]*bilibili\\.com[^\\s\"'<>]*", RegexOption.IGNORE_CASE);
    /* private */ static final Regex B23_URL_REGEX = new Regex("https?://b23\\.tv/[A-Za-z0-9]+(?:\\?[^\\s\"'<>]*)?", RegexOption.IGNORE_CASE);
    /* private */ static final Regex COMMENT_RANGE_REGEX = new Regex("(\\d{1,2})[:：](\\d{2})(?:[:：](\\d{2}))?\\s*[-~～到至]\\s*(\\d{1,2})[:：](\\d{2})(?:[:：](\\d{2}))?");
    /* private */ static final List<String> SPONSOR_KEYWORDS = CollectionsKt.listOf(new String[]{"恰饭", "广告", "商单", "推广", "金主", "赞助", "带货"});
    /* private */ final AtomicBoolean hooked = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mainHandler$delegate, reason: from kotlin metadata */
    /* private */ final Lazy mainHandler = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BiliEnhanceHook.mainHandler_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: ioExecutor$delegate, reason: from kotlin metadata */
    /* private */ final Lazy ioExecutor = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BiliEnhanceHook.ioExecutor_delegate$lambda$3();
        }
    });

    /* JADX INFO: renamed from: http$delegate, reason: from kotlin metadata */
    /* private */ final Lazy http = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda10
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BiliEnhanceHook.http_delegate$lambda$4();
        }
    });
    /* private */ volatile String lastObservedBvid = "";
    /* private */ volatile long lastObservedPosMs = -1;

    /* JADX WARN: Type inference failed for: r0v23, types: [com.qq.xposedtest.BiliEnhanceHook$pollRunnable$1] */
    public BiliEnhanceHook() {
        Map<String, List<SkipSegment>> mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap<String, List<SkipSegment>>() {
        @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, List<BiliEnhanceHook.SkipSegment>> eldest) {
                return size() > 200;
            }
    });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.segmentCache = mapSynchronizedMap;
        this.inFlightBvids = ConcurrentHashMap.newKeySet();
        Map<String, Long> mapSynchronizedMap2 = Collections.synchronizedMap(new LinkedHashMap<String, Long>() {
        @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, Long> eldest) {
                return size() > 300;
            }
    });
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(...)");
        this.lastSkippedAtMap = mapSynchronizedMap2;
        this.cleaningClip = new ThreadLocal<>();
        this.nativeCanvasAccessorCache = new ConcurrentHashMap<>();
        this.missingAccessorMarker = new Object();
        this.drawRectF = new ThreadLocal<>();
        this.sponsorBarPaint = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BiliEnhanceHook.sponsorBarPaint_delegate$lambda$6();
            }
        });
        this.composeBufferColor = 7421932181611610112L;
        this.pollRunnable = new Runnable() { // from class: com.qq.xposedtest.BiliEnhanceHook$pollRunnable$1
            @Override // java.lang.Runnable
            public void run() {
                Object objM3559constructorimpl = null;
                Object objM3559constructorimpl2 = null;
                Object objM3559constructorimpl3 = null;
                WeakReference weakReference = BiliEnhanceHook.this.activeCoreService;
                Object obj = null;
                Object core = weakReference != null ? weakReference.get() : null;
                WeakReference weakReference2 = BiliEnhanceHook.this.activeNewPlayer;
                Object newP = weakReference2 != null ? weakReference2.get() : null;
                WeakReference weakReference3 = BiliEnhanceHook.this.activeLegacyPlayer;
                Object oldP = weakReference3 != null ? weakReference3.get() : null;
                if (core == null && newP == null && oldP == null) {
                    BiliEnhanceHook.this.pollerRunning = false;
                    return;
                }
                BiliEnhanceHook biliEnhanceHook = BiliEnhanceHook.this;
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    if (core != null) {
                        try {
                            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            Object objCallMethod = XposedHelpers.callMethod(core, "getState", new Object[0]);
                            Number number = objCallMethod instanceof Number ? (Number) objCallMethod : null;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number != null ? Integer.valueOf(number.intValue()) : null);
                        } catch (Throwable th) {
                            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        }
                        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                            objM3559constructorimpl = null;
                        }
                        Integer num = (Integer) objM3559constructorimpl;
                        if (num != null && num.intValue() == 4) {
                            try {
                                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                Object objCallMethod2 = XposedHelpers.callMethod(core, "getCurrentPosition", new Object[0]);
                                Number number2 = objCallMethod2 instanceof Number ? (Number) objCallMethod2 : null;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number2 != null ? Long.valueOf(number2.longValue()) : null);
                            } catch (Throwable th2) {
                                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                            }
                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                objM3559constructorimpl2 = null;
                            }
                            Long l = (Long) objM3559constructorimpl2;
                            try {
                                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                Object objCallMethod3 = XposedHelpers.callMethod(core, "getDuration", new Object[0]);
                                Number number3 = objCallMethod3 instanceof Number ? (Number) objCallMethod3 : null;
                                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number3 != null ? Long.valueOf(number3.longValue()) : null);
                            } catch (Throwable th3) {
                                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                            }
                            if (!com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                                obj = objM3559constructorimpl3;
                            }
                            Long l2 = (Long) obj;
                            if (l != null && l2 != null) {
                                biliEnhanceHook.evaluateAndSkip(l.longValue(), l2.longValue(), core, null, false);
                            }
                        }
                    } else {
                        if (newP != null) {
                            biliEnhanceHook.checkAndSkipFallback(newP, true);
                        }
                        if (oldP != null) {
                            biliEnhanceHook.checkAndSkipFallback(oldP, false);
                        }
                    }
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th4) {
                    Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                }
                BiliEnhanceHook.this.getMainHandler().postDelayed(this, 500L);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: BiliEnhanceHook.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/qq/xposedtest/BiliEnhanceHook$SkipSegment;", "", "id", "", "startMs", "", "endMs", "category", "cid", "videoDurationSec", "", "source", "<init>", "(Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getStartMs", "()J", "getEndMs", "getCategory", "getCid", "getVideoDurationSec", "()D", "getSource", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class SkipSegment {
        private final String category;
        private final String cid;
        private final long endMs;
        private final String id;
        private final String source;
        private final long startMs;
        private final double videoDurationSec;

        public static /* synthetic */ SkipSegment copy$default(SkipSegment skipSegment, String str, long j, long j2, String str2, String str3, double d, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = skipSegment.id;
            }
            if ((i & 2) != 0) {
                j = skipSegment.startMs;
            }
            if ((i & 4) != 0) {
                j2 = skipSegment.endMs;
            }
            if ((i & 8) != 0) {
                str2 = skipSegment.category;
            }
            if ((i & 16) != 0) {
                str3 = skipSegment.cid;
            }
            if ((i & 32) != 0) {
                d = skipSegment.videoDurationSec;
            }
            if ((i & 64) != 0) {
                str4 = skipSegment.source;
            }
            String str5 = str4;
            long j3 = j2;
            return skipSegment.copy(str, j, j3, str2, str3, d, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String component1() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long component2() {
            return this.startMs;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long component3() {
            return this.endMs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String component4() {
            return this.category;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String component5() {
            return this.cid;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final double component6() {
            return this.videoDurationSec;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String component7() {
            return this.source;
        }

        public final SkipSegment copy(String id, long startMs, long endMs, String category, String cid, double videoDurationSec, String source) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(cid, "cid");
            Intrinsics.checkNotNullParameter(source, "source");
            return new SkipSegment(id, startMs, endMs, category, cid, videoDurationSec, source);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkipSegment)) {
                return false;
            }
            SkipSegment skipSegment = (SkipSegment) other;
            return Intrinsics.areEqual(this.id, skipSegment.id) && this.startMs == skipSegment.startMs && this.endMs == skipSegment.endMs && Intrinsics.areEqual(this.category, skipSegment.category) && Intrinsics.areEqual(this.cid, skipSegment.cid) && Double.compare(this.videoDurationSec, skipSegment.videoDurationSec) == 0 && Intrinsics.areEqual(this.source, skipSegment.source);
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + Long.hashCode(this.startMs)) * 31) + Long.hashCode(this.endMs)) * 31) + this.category.hashCode()) * 31) + this.cid.hashCode()) * 31) + Double.hashCode(this.videoDurationSec)) * 31) + this.source.hashCode();
        }

        public String toString() {
            return "SkipSegment(id=" + this.id + ", startMs=" + this.startMs + ", endMs=" + this.endMs + ", category=" + this.category + ", cid=" + this.cid + ", videoDurationSec=" + this.videoDurationSec + ", source=" + this.source + ")";
        }

        public SkipSegment(String id, long startMs, long endMs, String category, String cid, double videoDurationSec, String source) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(cid, "cid");
            Intrinsics.checkNotNullParameter(source, "source");
            this.id = id;
            this.startMs = startMs;
            this.endMs = endMs;
            this.category = category;
            this.cid = cid;
            this.videoDurationSec = videoDurationSec;
            this.source = source;
        }

        public final String getId() {
            return this.id;
        }

        public final long getStartMs() {
            return this.startMs;
        }

        public final long getEndMs() {
            return this.endMs;
        }

        public final String getCategory() {
            return this.category;
        }

        public final String getCid() {
            return this.cid;
        }

        public final double getVideoDurationSec() {
            return this.videoDurationSec;
        }

        public final String getSource() {
            return this.source;
        }
    }

    /* JADX INFO: compiled from: BiliEnhanceHook.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/qq/xposedtest/BiliEnhanceHook$VideoMeta;", "", "bvid", "", "aid", "", "cid", "durationSec", "updatedAt", "<init>", "(Ljava/lang/String;JJJJ)V", "getBvid", "()Ljava/lang/String;", "getAid", "()J", "getCid", "getDurationSec", "getUpdatedAt", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* private */ static final /* data */ class VideoMeta {
        private final long aid;
        private final String bvid;
        private final long cid;
        private final long durationSec;
        private final long updatedAt;

        public static /* synthetic */ VideoMeta copy$default(VideoMeta videoMeta, String str, long j, long j2, long j3, long j4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = videoMeta.bvid;
            }
            if ((i & 2) != 0) {
                j = videoMeta.aid;
            }
            if ((i & 4) != 0) {
                j2 = videoMeta.cid;
            }
            if ((i & 8) != 0) {
                j3 = videoMeta.durationSec;
            }
            if ((i & 16) != 0) {
                j4 = videoMeta.updatedAt;
            }
            long j5 = j4;
            long j6 = j3;
            return videoMeta.copy(str, j, j2, j6, j5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String component1() {
            return this.bvid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long component2() {
            return this.aid;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long component3() {
            return this.cid;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long component4() {
            return this.durationSec;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long component5() {
            return this.updatedAt;
        }

        public final VideoMeta copy(String bvid, long aid, long cid, long durationSec, long updatedAt) {
            Intrinsics.checkNotNullParameter(bvid, "bvid");
            return new VideoMeta(bvid, aid, cid, durationSec, updatedAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoMeta)) {
                return false;
            }
            VideoMeta videoMeta = (VideoMeta) other;
            return Intrinsics.areEqual(this.bvid, videoMeta.bvid) && this.aid == videoMeta.aid && this.cid == videoMeta.cid && this.durationSec == videoMeta.durationSec && this.updatedAt == videoMeta.updatedAt;
        }

        public int hashCode() {
            return (((((((this.bvid.hashCode() * 31) + Long.hashCode(this.aid)) * 31) + Long.hashCode(this.cid)) * 31) + Long.hashCode(this.durationSec)) * 31) + Long.hashCode(this.updatedAt);
        }

        public String toString() {
            return "VideoMeta(bvid=" + this.bvid + ", aid=" + this.aid + ", cid=" + this.cid + ", durationSec=" + this.durationSec + ", updatedAt=" + this.updatedAt + ")";
        }

        public VideoMeta(String bvid, long aid, long cid, long durationSec, long updatedAt) {
            Intrinsics.checkNotNullParameter(bvid, "bvid");
            this.bvid = bvid;
            this.aid = aid;
            this.cid = cid;
            this.durationSec = durationSec;
            this.updatedAt = updatedAt;
        }

        public final String getBvid() {
            return this.bvid;
        }

        public final long getAid() {
            return this.aid;
        }

        public final long getCid() {
            return this.cid;
        }

        public final long getDurationSec() {
            return this.durationSec;
        }

        public final long getUpdatedAt() {
            return this.updatedAt;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler getMainHandler() {
        return (Handler) this.mainHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    /* private */ final ExecutorService getIoExecutor() {
        return (ExecutorService) this.ioExecutor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService ioExecutor_delegate$lambda$3() {
        return Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda6
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BiliEnhanceHook.ioExecutor_delegate$lambda$3$lambda$2(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread ioExecutor_delegate$lambda$3$lambda$2(Runnable r) {
        Thread thread = new Thread(r, "BiliBsbFetcher");
        thread.setDaemon(true);
        return thread;
    }

    /* private */ final OkHttpClient getHttp() {
        return (OkHttpClient) this.http.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient http_delegate$lambda$4() {
        return new OkHttpClient.Builder().connectTimeout(4L, TimeUnit.SECONDS).readTimeout(4L, TimeUnit.SECONDS).followRedirects(true).build();
    }

    /* private */ final Paint getSponsorBarPaint() {
        return (Paint) this.sponsorBarPaint.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Paint sponsorBarPaint_delegate$lambda$6() {
        Paint paint = new Paint(1);
        paint.setColor(-301930890);
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("BiliEnhanceHook", msg);
        XposedBridge.log("[BiliEnhanceHook] " + msg);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        if (Intrinsics.areEqual(lpparam.packageName, "tv.danmaku.bili") && Intrinsics.areEqual(lpparam.processName, "tv.danmaku.bili") && this.hooked.compareAndSet(false, true)) {
            ClassLoader cl = lpparam.classLoader;
            logI("Injected into " + lpparam.processName);
            Intrinsics.checkNotNull(cl);
            captureApplication(cl);
            hookViewReplies(cl);
            hookPlayers(cl);
            hookSeekBarOverlay(cl);
            hookShareClickResult(cl);
            hookClipboardClean();
            hookCommentContent(cl);
            hookCommentMainList(cl);
            hookDetailUpperAdBanner(cl);
            hookDetailPausedAdPanel(cl);
            hookDisableStoryRouter(cl);
        }
    }

    /* private */ final void captureApplication(ClassLoader cl) {
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$captureApplication$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    Application app = obj instanceof Application ? (Application) obj : null;
                    if (app != null && BiliEnhanceHook.this.appRef == null) {
                        BiliEnhanceHook.this.appRef = app;
                    }
                }
            }}));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* private */ final void hookViewReplies(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bapis.bilibili.app.viewunite.v1.ViewReply");
            XposedHelpers.findAndHookMethod(clsLoadClass, "getArc", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookViewReplies$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object arc = param.getResult();
                    if (arc == null) {
                        return;
                    }
                    BiliEnhanceHook.this.onArcObserved(arc);
                }
            }});
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, "hasCm", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookViewReplies$1$2$1
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        param.setResult(false);
                    }
                }}));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            biliEnhanceHook.logI("Hooked ViewUniteReply.getArc & hasCm");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookViewUniteReply failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook2 = this;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.bapis.bilibili.app.view.v1.ViewReply"), "getArc", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookViewReplies$3$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object arc = param.getResult();
                    if (arc == null) {
                        return;
                    }
                    BiliEnhanceHook.this.onArcObserved(arc);
                }
            }});
            biliEnhanceHook2.logI("Hooked LegacyViewReply.getArc");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("BiliEnhanceHook", "hookLegacyViewReply skipped: " + thM3562exceptionOrNullimpl2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onArcObserved(Object arc) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        Object objM3559constructorimpl4 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            Object objCallMethod = XposedHelpers.callMethod(arc, "getBvid", new Object[0]);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof String ? (String) objCallMethod : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        String bvid = (String) objM3559constructorimpl;
        String str = bvid;
        if ((str == null || StringsKt.isBlank(str)) || !com.qq.xposedtest.KtShim.Strings.startsWith$default(bvid, "BV", false, 2, (Object) null)) {
            return;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook2 = this;
            Object objCallMethod2 = XposedHelpers.callMethod(arc, "getAid", new Object[0]);
            Number number = objCallMethod2 instanceof Number ? (Number) objCallMethod2 : null;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number != null ? Long.valueOf(number.longValue()) : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = null;
        }
        Long l = (Long) objM3559constructorimpl2;
        long aid = l != null ? l.longValue() : 0L;
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook3 = this;
            Object objCallMethod3 = XposedHelpers.callMethod(arc, "getCid", new Object[0]);
            Number number2 = objCallMethod3 instanceof Number ? (Number) objCallMethod3 : null;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number2 != null ? Long.valueOf(number2.longValue()) : null);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
            objM3559constructorimpl3 = null;
        }
        Long l2 = (Long) objM3559constructorimpl3;
        long cid = l2 != null ? l2.longValue() : 0L;
        try {
            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook4 = this;
            Object objCallMethod4 = XposedHelpers.callMethod(arc, "getDuration", new Object[0]);
            Number number3 = objCallMethod4 instanceof Number ? (Number) objCallMethod4 : null;
            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number3 != null ? Long.valueOf(number3.longValue()) : null);
        } catch (Throwable th4) {
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
            objM3559constructorimpl4 = null;
        }
        Long l3 = (Long) objM3559constructorimpl4;
        long dur = l3 != null ? l3.longValue() : 0L;
        VideoMeta prev = this.currentVideo;
        long cid2 = cid;
        long cid3 = dur;
        long dur2 = aid;
        this.currentVideo = new VideoMeta(bvid, dur2, cid2, cid3, System.currentTimeMillis());
        if (Intrinsics.areEqual(prev != null ? prev.getBvid() : null, bvid)) {
            return;
        }
        logI("Observed video: bvid=" + bvid + " cid=" + cid2 + " dur=" + cid3 + "s");
        fetchBsbSegmentsAsync(bvid);
    }

    /* private */ final void fetchBsbSegmentsAsync(final String bvid) {
        if (!this.segmentCache.containsKey(bvid) && this.inFlightBvids.add(bvid)) {
            getIoExecutor().execute(new Runnable() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    BiliEnhanceHook.fetchBsbSegmentsAsync$lambda$19(bvid, BiliEnhanceHook.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchBsbSegmentsAsync$lambda$19(String $bvid, final BiliEnhanceHook this$0) {
        Response response;
        Throwable th;
        SeekBar seekBar;
        int i;
        String str;
        String str2;
        JSONArray jSONArray;
        Response response2;
        String str3 = "skip";
        String str4 = ": ";
        try {
            String cats = URLEncoder.encode("[\"sponsor\"]", "UTF-8");
            String url = "https://bsb.prts.cc/api/skipSegments?videoID=" + $bvid + "&categories=" + cats;
            Request req = new Request.Builder().url(url).header("User-Agent", "BiliEnhanceHook/1.0").build();
            Response responseExecute = this$0.getHttp().newCall(req).execute();
            try {
                Response response3 = responseExecute;
                try {
                    if (response3.code() == 404) {
                        this$0.segmentCache.put($bvid, CollectionsKt.emptyList());
                    } else if (response3.isSuccessful()) {
                        ResponseBody responseBodyBody = response3.body();
                        String strString = responseBodyBody != null ? responseBodyBody.string() : null;
                        if (strString == null) {
                            strString = "";
                        }
                        if (!StringsKt.isBlank(strString)) {
                            try {
                                try {
                                    if (com.qq.xposedtest.KtShim.Strings.startsWith$default(StringsKt.trimStart((CharSequence) strString).toString(), "[", false, 2, (Object) null)) {
                                        JSONArray jSONArray2 = new JSONArray(strString);
                                        ArrayList arrayList = new ArrayList(jSONArray2.length());
                                        int i2 = 0;
                                        int length = jSONArray2.length();
                                        while (i2 < length) {
                                            try {
                                                JSONObject jSONObjectOptJSONObject = jSONArray2.optJSONObject(i2);
                                                if (jSONObjectOptJSONObject == null) {
                                                    str = str3;
                                                    str2 = str4;
                                                    i = length;
                                                    jSONArray = jSONArray2;
                                                    response2 = response3;
                                                } else {
                                                    i = length;
                                                    if (Intrinsics.areEqual(jSONObjectOptJSONObject.optString("actionType", str3), str3)) {
                                                        str = str3;
                                                        String strOptString = jSONObjectOptJSONObject.optString("category", "");
                                                        if (Intrinsics.areEqual(strOptString, "sponsor")) {
                                                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("segment");
                                                            if (jSONArrayOptJSONArray == null) {
                                                                str2 = str4;
                                                                jSONArray = jSONArray2;
                                                                response2 = response3;
                                                            } else {
                                                                jSONArray = jSONArray2;
                                                                if (jSONArrayOptJSONArray.length() >= 2) {
                                                                    try {
                                                                        str2 = str4;
                                                                        long jOptDouble = (long) (jSONArrayOptJSONArray.optDouble(0, -1.0d) * 1000.0d);
                                                                        response2 = response3;
                                                                        try {
                                                                            long jOptDouble2 = (long) (jSONArrayOptJSONArray.optDouble(1, -1.0d) * 1000.0d);
                                                                            if (jOptDouble >= 0 && jOptDouble2 - jOptDouble >= 2000) {
                                                                                String strOptString2 = jSONObjectOptJSONObject.optString("UUID", jOptDouble + "-" + jOptDouble2);
                                                                                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                                                                String strOptString3 = jSONObjectOptJSONObject.optString("cid", "");
                                                                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                                                arrayList.add(new SkipSegment(strOptString2, jOptDouble, jOptDouble2, strOptString, strOptString3, jSONObjectOptJSONObject.optDouble("videoDuration", 0.0d), "BSB"));
                                                                            }
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            str4 = str2;
                                                                            response = responseExecute;
                                                                            try {
                                                                                throw th;
                                                                            } catch (Throwable th3) {
                                                                                CloseableKt.closeFinally(response, th);
                                                                                throw th3;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        response = responseExecute;
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    str2 = str4;
                                                                    response2 = response3;
                                                                }
                                                            }
                                                        } else {
                                                            str2 = str4;
                                                            jSONArray = jSONArray2;
                                                            response2 = response3;
                                                        }
                                                    } else {
                                                        str = str3;
                                                        str2 = str4;
                                                        jSONArray = jSONArray2;
                                                        response2 = response3;
                                                    }
                                                }
                                                i2++;
                                                str4 = str2;
                                                str3 = str;
                                                length = i;
                                                jSONArray2 = jSONArray;
                                                response3 = response2;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                response = responseExecute;
                                                throw th;
                                            }
                                        }
                                        String str5 = str4;
                                        try {
                                            this$0.segmentCache.put($bvid, arrayList);
                                            if (arrayList.isEmpty()) {
                                                str4 = str5;
                                            } else {
                                                str4 = str5;
                                                try {
                                                    this$0.logI("BSB loaded " + arrayList.size() + " sponsor segment(s) for " + $bvid + str4 + com.qq.xposedtest.KtShim.Collections.joinToString$default(arrayList, null, null, null, 0, null, new Function1() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda7
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final Object invoke(Object obj) {
                                                            return BiliEnhanceHook.fetchBsbSegmentsAsync$lambda$19$lambda$18$lambda$17(this$0, (BiliEnhanceHook.SkipSegment) obj);
                                                        }
                                                    }, 31, null));
                                                    WeakReference<SeekBar> weakReference = this$0.lastSeekBarRef;
                                                    if (weakReference != null && (seekBar = weakReference.get()) != null) {
                                                        seekBar.postInvalidate();
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    response = responseExecute;
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            str4 = str5;
                                        }
                                    }
                                } catch (Throwable ignored) {}
                            } catch (Throwable th9) {
                                th = th9;
                                response = responseExecute;
                            }
                        }
                        try {
                            this$0.segmentCache.put($bvid, CollectionsKt.emptyList());
                        } catch (Throwable th10) {
                            response = responseExecute;
                            th = th10;
                            throw th;
                        }
                    } else {
                        Log.w("BiliEnhanceHook", "BSB query failed bvid=" + $bvid + " code=" + response3.code());
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(responseExecute, null);
                } catch (Throwable th11) {
                    response = responseExecute;
                    th = th11;
                }
            } catch (Throwable th12) {
                response = responseExecute;
                th = th12;
            }
        } catch (Throwable t) {
            try {
                Log.w("BiliEnhanceHook", "BSB fetch error bvid=" + $bvid + str4 + t.getMessage());
            } finally {
                this$0.inFlightBvids.remove($bvid);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence fetchBsbSegmentsAsync$lambda$19$lambda$18$lambda$17(BiliEnhanceHook this$0, SkipSegment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this$0.fmtMs(it.getStartMs()) + "-" + this$0.fmtMs(it.getEndMs());
    }

    /* private */ final void hookPlayers(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        boolean z = false;
        Object obj;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bilibili.playerbizcommonv2.widget.seek.v3.PlayerSeekWidget3");
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, "getPlayerCoreService", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookPlayers$1$1$1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object svc = param.getResult();
                        if (svc == null) {
                            return;
                        }
                        BiliEnhanceHook.this.activeCoreService = new WeakReference(svc);
                    }
                }}));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            boolean z2 = false;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredClasses());
            while (it.hasNext()) {
                Class cls = (Class) it.next();
                Object[] interfaces = cls.getInterfaces();
                Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
                Object[] objArr = interfaces;
                int length = objArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = false;
                        break;
                    } else {
                        if (Intrinsics.areEqual(((Class) objArr[i]).getName(), "tv.danmaku.biliplayerv2.service.PlayerProgressObserver")) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
                if (z) {
                    Object[] declaredFields = cls.getDeclaredFields();
                    Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                    Object[] objArr2 = declaredFields;
                    int length2 = objArr2.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            obj = null;
                            break;
                        }
                        obj = objArr2[i2];
                        if (Intrinsics.areEqual(((Field) obj).getType(), clsLoadClass)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Field field2 = (Field) obj;
                    if (field2 != null) {
                        field2.setAccessible(true);
                    }
                    final Field field = field2;
                    XposedHelpers.findAndHookMethod(cls, "onPlayerProgressChange", new Object[]{Integer.TYPE, Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookPlayers$1$2
                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Object objM3559constructorimpl4 = null;
                            Object objM3559constructorimpl5 = null;
                            Object svc;
                            Intrinsics.checkNotNullParameter(param, "param");
                            Object[] objArr3 = param.args;
                            Object orNull = objArr3 != null ? ArraysKt.getOrNull(objArr3, 0) : null;
                            Number number = orNull instanceof Number ? (Number) orNull : null;
                            if (number == null) {
                                return;
                            }
                            long posMs = number.longValue();
                            Object[] objArr4 = param.args;
                            Object orNull2 = objArr4 != null ? ArraysKt.getOrNull(objArr4, 1) : null;
                            Number number2 = orNull2 instanceof Number ? (Number) orNull2 : null;
                            if (number2 == null) {
                                return;
                            }
                            long durMs = number2.longValue();
                            Field field3 = field;
                            if (field3 != null) {
                                try {
                                    Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(field3.get(param.thisObject));
                                } catch (Throwable th2) {
                                    Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                                }
                                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4)) {
                                    objM3559constructorimpl4 = null;
                                }
                            } else {
                                objM3559constructorimpl4 = null;
                            }
                            Object widget = objM3559constructorimpl4;
                            if (widget == null) {
                                WeakReference weakReference = biliEnhanceHook.activeCoreService;
                                svc = weakReference != null ? weakReference.get() : null;
                            } else {
                                try {
                                    Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(widget, "getPlayerCoreService", new Object[0]));
                                } catch (Throwable th3) {
                                    Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                                }
                                svc = com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl5) ? null : objM3559constructorimpl5;
                            }
                            if (svc != null) {
                                biliEnhanceHook.activeCoreService = new WeakReference(svc);
                            }
                            biliEnhanceHook.evaluateAndSkip(posMs, durMs, svc, null, false);
                        }
                    }});
                    z2 = true;
                    biliEnhanceHook.logI("Hooked PlayerProgressObserver: " + cls.getName() + ".onPlayerProgressChange");
                }
            }
            if (!z2) {
                Log.w("BiliEnhanceHook", "PlayerProgressObserver inner class not found on com.bilibili.playerbizcommonv2.widget.seek.v3.PlayerSeekWidget3");
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookCorePlayerObserver failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook2 = this;
            Class<?> clsLoadClass2 = cl.loadClass("com.bilibili.ijk.player.IJKMediaPlayer");
            XposedHelpers.findAndHookMethod(clsLoadClass2, "start", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookPlayers$3$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    BiliEnhanceHook.this.activeNewPlayer = new WeakReference(param.thisObject);
                    BiliEnhanceHook.this.ensurePollerStarted();
                }
            }});
            XposedHelpers.findAndHookMethod(clsLoadClass2, "release", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookPlayers$3$2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    WeakReference weakReference = BiliEnhanceHook.this.activeNewPlayer;
                    if ((weakReference != null ? weakReference.get() : null) == param.thisObject) {
                        BiliEnhanceHook.this.activeNewPlayer = null;
                    }
                }
            }});
            biliEnhanceHook2.logI("Hooked com.bilibili.ijk.player.IJKMediaPlayer start/release");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("BiliEnhanceHook", "hookNewIjk failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
        try {
            Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook3 = this;
            Class<?> clsLoadClass3 = cl.loadClass("tv.danmaku.ijk.media.player.IjkMediaPlayer");
            XposedHelpers.findAndHookMethod(clsLoadClass3, "start", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookPlayers$5$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    BiliEnhanceHook.this.activeLegacyPlayer = new WeakReference(param.thisObject);
                    BiliEnhanceHook.this.ensurePollerStarted();
                }
            }});
            XposedHelpers.findAndHookMethod(clsLoadClass3, "release", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookPlayers$5$2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    WeakReference weakReference = BiliEnhanceHook.this.activeLegacyPlayer;
                    if ((weakReference != null ? weakReference.get() : null) == param.thisObject) {
                        BiliEnhanceHook.this.activeLegacyPlayer = null;
                    }
                }
            }});
            biliEnhanceHook3.logI("Hooked tv.danmaku.ijk.media.player.IjkMediaPlayer start/release");
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
        if (thM3562exceptionOrNullimpl3 != null) {
            Log.w("BiliEnhanceHook", "hookLegacyIjk skipped: " + thM3562exceptionOrNullimpl3.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensurePollerStarted() {
        if (this.pollerRunning) {
            return;
        }
        this.pollerRunning = true;
        getMainHandler().postDelayed(this.pollRunnable, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkAndSkipFallback(Object player, boolean isNewIjk) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            Object objCallMethod = XposedHelpers.callMethod(player, "isPlaying", new Object[0]);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof Boolean ? (Boolean) objCallMethod : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        Boolean isPlaying = (Boolean) objM3559constructorimpl;
        if (Intrinsics.areEqual((Object) isPlaying, (Object) true)) {
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook2 = this;
                Object objCallMethod2 = XposedHelpers.callMethod(player, "getCurrentPosition", new Object[0]);
                Number number = objCallMethod2 instanceof Number ? (Number) objCallMethod2 : null;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number != null ? Long.valueOf(number.longValue()) : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                objM3559constructorimpl2 = null;
            }
            Long l = (Long) objM3559constructorimpl2;
            if (l == null) {
                return;
            }
            long posMs = l.longValue();
            try {
                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook3 = this;
                Object objCallMethod3 = XposedHelpers.callMethod(player, "getDuration", new Object[0]);
                Number number2 = objCallMethod3 instanceof Number ? (Number) objCallMethod3 : null;
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number2 != null ? Long.valueOf(number2.longValue()) : null);
            } catch (Throwable th3) {
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3)) {
                objM3559constructorimpl3 = null;
            }
            Long l2 = (Long) objM3559constructorimpl3;
            if (l2 == null) {
                return;
            }
            long durMs = l2.longValue();
            WeakReference<Object> weakReference = this.activeCoreService;
            evaluateAndSkip(posMs, durMs, weakReference != null ? weakReference.get() : null, player, isNewIjk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void evaluateAndSkip(long posMs, long durMs, Object coreService, Object fallbackPlayer, boolean isNewIjk) {
        VideoMeta meta;
        List<SkipSegment> list;
        long j = posMs;
        long j2 = 0;
        if (durMs <= 0 || j < 0 || (meta = this.currentVideo) == null || (list = this.segmentCache.get(meta.getBvid())) == null || list.isEmpty()) {
            return;
        }
        long prevPosMs = Intrinsics.areEqual(this.lastObservedBvid, meta.getBvid()) ? this.lastObservedPosMs : -1L;
        this.lastObservedBvid = meta.getBvid();
        this.lastObservedPosMs = j;
        double playerDurSec = durMs / 1000.0d;
        long now = SystemClock.elapsedRealtime();
        for (SkipSegment seg : list) {
            if (seg.getVideoDurationSec() <= 0.0d || Math.abs(playerDurSec - seg.getVideoDurationSec()) <= 8.0d) {
                if (meta.getDurationSec() <= j2 || Math.abs(playerDurSec - meta.getDurationSec()) <= 8.0d) {
                    if (StringsKt.isBlank(seg.getCid()) || Intrinsics.areEqual(seg.getCid(), "0") || meta.getCid() <= j2 || Intrinsics.areEqual(seg.getCid(), String.valueOf(meta.getCid()))) {
                        if (j <= seg.getEndMs() - 1200 && seg.getStartMs() <= j) {
                            long j3 = j2;
                            String key = meta.getBvid() + "#" + seg.getId();
                            Long prevSkipAt = this.lastSkippedAtMap.get(key);
                            if (prevSkipAt != null) {
                                if (now - prevSkipAt.longValue() < 4000) {
                                    j2 = j3;
                                } else {
                                    boolean naturalEntry = ((j3 > prevPosMs ? 1 : (j3 == prevPosMs ? 0 : -1)) <= 0 && (prevPosMs > seg.getStartMs() ? 1 : (prevPosMs == seg.getStartMs() ? 0 : -1)) < 0) && j <= seg.getStartMs() + 2500;
                                    if (!naturalEntry) {
                                        j2 = j3;
                                    }
                                }
                            }
                            long targetMs = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(seg.getEndMs(), durMs - 500), j + 500);
                            this.lastSkippedAtMap.put(key, Long.valueOf(now));
                            boolean invoked = performSeek(coreService, fallbackPlayer, isNewIjk, targetMs);
                            if (invoked) {
                                final String tip = "已跳过恰饭 (" + fmtMs(seg.getStartMs()) + " → " + fmtMs(targetMs) + ")";
                                logI("[" + seg.getSource() + "] " + tip + " bvid=" + meta.getBvid() + " pos=" + fmtMs(posMs) + " via=" + (coreService != null ? "IPlayerCoreService" : "IJK"));
                                final Application application = this.appRef;
                                if (application != null) {
                                    getMainHandler().post(new Runnable() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda2
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            BiliEnhanceHook.evaluateAndSkip$lambda$34$lambda$33(application, tip);
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        j = posMs;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void evaluateAndSkip$lambda$34$lambda$33(Application $app, String $tip) {
        Toast.makeText($app, $tip, 0).show();
    }

    /* private */ final boolean performSeek(Object coreService, Object fallbackPlayer, boolean isNewIjk, long targetMs) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object obj = false;
        if (coreService != null) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook = this;
                XposedHelpers.callMethod(coreService, "seekTo", new Object[]{Integer.valueOf((int) targetMs), obj});
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl) != null) {
                try {
                    Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XposedHelpers.callMethod(coreService, "seekTo", new Object[]{Integer.valueOf((int) targetMs)});
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
                } catch (Throwable th2) {
                    Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                }
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.w("BiliEnhanceHook", "IPlayerCoreService.seekTo failed: " + thM3562exceptionOrNullimpl.getMessage());
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = obj;
            }
            boolean ok = ((Boolean) objM3559constructorimpl).booleanValue();
            if (ok) {
                return true;
            }
        }
        if (fallbackPlayer == null) {
            return false;
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook2 = this;
            if (isNewIjk) {
                XposedHelpers.callMethod(fallbackPlayer, "seekTo", new Object[]{obj, Long.valueOf(targetMs), 5000L});
            } else {
                XposedHelpers.callMethod(fallbackPlayer, "seekTo", new Object[]{Long.valueOf(targetMs)});
            }
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("BiliEnhanceHook", "fallback seekTo failed (new=" + isNewIjk + "): " + thM3562exceptionOrNullimpl2.getMessage());
        }
        return ((Boolean) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? false : objM3559constructorimpl2)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryParseSponsorFromReply(Object replyInfo) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        String text;
        boolean z = false;
        MatchResult m;
        Long timeToMs;
        boolean z2 = false;
        boolean z3 = false;
        VideoMeta meta = this.currentVideo;
        if (meta == null || replyInfo == null) {
            return;
        }
        Iterable iterable = (List) this.segmentCache.get(meta.getBvid());
        if (iterable != null) {
            Iterable iterable2 = iterable;
            if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                z3 = false;
            } else {
                Iterator it = iterable2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((SkipSegment) it.next()).getSource(), "BSB")) {
                            z3 = true;
                            break;
                        }
                    } else {
                        z3 = false;
                        break;
                    }
                }
            }
            if (z3) {
                return;
            }
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(replyInfo, "getContent", new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        if (objM3559constructorimpl == null) {
            return;
        }
        Object contentObj = objM3559constructorimpl;
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook2 = this;
            Object objCallMethod = XposedHelpers.callMethod(contentObj, "getMessage", new Object[0]);
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof String ? (String) objCallMethod : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = null;
        }
        String text2 = (String) objM3559constructorimpl2;
        if (text2 == null) {
            return;
        }
        Iterable iterable3 = SPONSOR_KEYWORDS;
        if (!(iterable3 instanceof Collection) || !((Collection) iterable3).isEmpty()) {
            Iterator it2 = iterable3.iterator();
            while (true) {
                if (it2.hasNext()) {
                    text = text2;
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) text2, (CharSequence) it2.next(), false, 2, (Object) null)) {
                        z = false;
                        break;
                    }
                    text2 = text;
                } else {
                    text = text2;
                    z = true;
                    break;
                }
            }
        } else {
            text = text2;
            z = true;
        }
        if (!z && (m = com.qq.xposedtest.KtShim.Regexes.find$default(COMMENT_RANGE_REGEX, text, 0, 2, null)) != null && (timeToMs = parseTimeToMs(m.getGroupValues().get(1), m.getGroupValues().get(2), m.getGroupValues().get(3))) != null) {
            long startMs = timeToMs.longValue();
            Long timeToMs2 = parseTimeToMs(m.getGroupValues().get(4), m.getGroupValues().get(5), m.getGroupValues().get(6));
            if (timeToMs2 != null) {
                long endMs = timeToMs2.longValue();
                if (endMs - startMs >= 2000) {
                    if (meta.getDurationSec() <= 0 || endMs <= meta.getDurationSec() * 1000) {
                        SkipSegment seg = new SkipSegment("cmt-" + startMs + "-" + endMs, startMs, endMs, "sponsor", meta.getCid() > 0 ? String.valueOf(meta.getCid()) : "", meta.getDurationSec(), "Comment");
                        List cur = this.segmentCache.get(meta.getBvid());
                        if (cur == null) {
                            cur = CollectionsKt.emptyList();
                        }
                        List list = cur;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it3 = list.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z2 = true;
                                    break;
                                }
                                MatchResult m2 = m;
                                if (Intrinsics.areEqual(((SkipSegment) it3.next()).getId(), seg.getId())) {
                                    z2 = false;
                                    break;
                                }
                                m = m2;
                            }
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            this.segmentCache.put(meta.getBvid(), CollectionsKt.plus((Collection<? extends SkipSegment>) cur, seg));
                            logI("Parsed sponsor range from comment for " + meta.getBvid() + ": " + fmtMs(startMs) + "-" + fmtMs(endMs));
                        }
                    }
                }
            }
        }
    }

    /* private */ final Long parseTimeToMs(String p1, String p2, String p3) {
        Long longOrNull = StringsKt.toLongOrNull(p1);
        if (longOrNull == null) {
            return null;
        }
        long a = longOrNull.longValue();
        Long longOrNull2 = StringsKt.toLongOrNull(p2);
        if (longOrNull2 == null) {
            return null;
        }
        long b = longOrNull2.longValue();
        if (p3.length() == 0) {
            if (b >= 60) {
                return null;
            }
            return Long.valueOf(((60 * a) + b) * 1000);
        }
        Long longOrNull3 = StringsKt.toLongOrNull(p3);
        if (longOrNull3 == null) {
            return null;
        }
        long c = longOrNull3.longValue();
        if (b >= 60 || c >= 60) {
            return null;
        }
        return Long.valueOf(((3600 * a) + (60 * b) + c) * 1000);
    }

    /* private */ final String fmtMs(long ms) {
        long totalSec = RangesKt.coerceAtLeast(ms / 1000, 0L);
        long m = totalSec / 60;
        long s = totalSec % 60;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(m), Long.valueOf(s)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* private */ final void hookSeekBarOverlay(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objValueOf;
        char c;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bilibili.ship.theseus2.united.player.seek.ui.PlayerSeekBarWidgetKt");
            char c2 = 1;
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                Field declaredField = clsLoadClass.getDeclaredField("g");
                declaredField.setAccessible(true);
                long j = declaredField.getLong(null);
                if (j != 0) {
                    biliEnhanceHook.composeBufferColor = j;
                }
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers())) {
                    c = c2;
                } else {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    c = c2;
                    if (parameterTypes.length == 7 && Intrinsics.areEqual(parameterTypes[0], Float.TYPE) && Intrinsics.areEqual(parameterTypes[c].getName(), "androidx.compose.ui.graphics.drawscope.DrawScope") && Intrinsics.areEqual(parameterTypes[2], Float.TYPE) && Intrinsics.areEqual(parameterTypes[3], Float.TYPE) && Intrinsics.areEqual(parameterTypes[4], Float.TYPE) && Intrinsics.areEqual(parameterTypes[5], Float.TYPE) && Intrinsics.areEqual(parameterTypes[6], Long.TYPE)) {
                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookSeekBarOverlay$1$2
                            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                Object[] args = param.args;
                                if (args == null) {
                                    return;
                                }
                                Object obj = args[6];
                                Long l = obj instanceof Long ? (Long) obj : null;
                                if (l != null) {
                                    long color = l.longValue();
                                    if (color == BiliEnhanceHook.this.composeBufferColor) {
                                        return;
                                    }
                                    Object obj2 = args[0];
                                    Float f = obj2 instanceof Float ? (Float) obj2 : null;
                                    if (f == null) {
                                        return;
                                    }
                                    float trackW = f.floatValue();
                                    Object drawScope = args[1];
                                    if (drawScope == null) {
                                        return;
                                    }
                                    Object obj3 = args[2];
                                    Float f2 = obj3 instanceof Float ? (Float) obj3 : null;
                                    if (f2 == null) {
                                        return;
                                    }
                                    float trackLeft = f2.floatValue();
                                    Object obj4 = args[3];
                                    Float f3 = obj4 instanceof Float ? (Float) obj4 : null;
                                    if (f3 == null) {
                                        return;
                                    }
                                    float trackTop = f3.floatValue();
                                    Object obj5 = args[4];
                                    Float f4 = obj5 instanceof Float ? (Float) obj5 : null;
                                    if (f4 != null) {
                                        float trackH = f4.floatValue();
                                        Canvas canvas = BiliEnhanceHook.this.extractNativeCanvas(drawScope);
                                        if (canvas == null) {
                                            return;
                                        }
                                        BiliEnhanceHook.this.drawSponsorSegmentsOnCanvas(canvas, trackLeft, trackTop, trackW, trackH);
                                    }
                                }
                            }
                        });
                        i++;
                        biliEnhanceHook.logI("Hooked Compose SeekBar rect overlay: " + clsLoadClass.getSimpleName() + "." + method.getName());
                        c2 = c;
                    } else if (parameterTypes.length == 10 && Intrinsics.areEqual(parameterTypes[0], Float.TYPE) && Intrinsics.areEqual(parameterTypes[c], Float.TYPE) && Intrinsics.areEqual(parameterTypes[2], Float.TYPE) && Intrinsics.areEqual(parameterTypes[3].getName(), "androidx.compose.ui.graphics.drawscope.DrawScope") && Intrinsics.areEqual(parameterTypes[5], Float.TYPE) && Intrinsics.areEqual(parameterTypes[6], Float.TYPE) && Intrinsics.areEqual(parameterTypes[9], Long.TYPE)) {
                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookSeekBarOverlay$1$3
                            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                Object[] args = param.args;
                                if (args == null) {
                                    return;
                                }
                                Object obj = args[9];
                                Long l = obj instanceof Long ? (Long) obj : null;
                                if (l != null) {
                                    long color = l.longValue();
                                    if (color == BiliEnhanceHook.this.composeBufferColor) {
                                        return;
                                    }
                                    Object obj2 = args[1];
                                    Float f = obj2 instanceof Float ? (Float) obj2 : null;
                                    if (f == null) {
                                        return;
                                    }
                                    float trackLeft = f.floatValue();
                                    Object obj3 = args[2];
                                    Float f2 = obj3 instanceof Float ? (Float) obj3 : null;
                                    if (f2 == null) {
                                        return;
                                    }
                                    float trackW = f2.floatValue();
                                    Object drawScope = args[3];
                                    if (drawScope == null) {
                                        return;
                                    }
                                    Object obj4 = args[5];
                                    Float f3 = obj4 instanceof Float ? (Float) obj4 : null;
                                    if (f3 == null) {
                                        return;
                                    }
                                    float trackTop = f3.floatValue();
                                    Object obj5 = args[6];
                                    Float f4 = obj5 instanceof Float ? (Float) obj5 : null;
                                    if (f4 != null) {
                                        float trackH = f4.floatValue();
                                        Canvas canvas = BiliEnhanceHook.this.extractNativeCanvas(drawScope);
                                        if (canvas == null) {
                                            return;
                                        }
                                        BiliEnhanceHook.this.drawSponsorSegmentsOnCanvas(canvas, trackLeft, trackTop, trackW, trackH);
                                    }
                                }
                            }
                        });
                        i++;
                        biliEnhanceHook.logI("Hooked Compose SeekBar roundRect overlay: " + clsLoadClass.getSimpleName() + "." + method.getName());
                        c2 = c;
                    }
                }
                c2 = c;
            }
            if (i == 0) {
                Log.w("BiliEnhanceHook", "No Compose SeekBar draw methods matched on com.bilibili.ship.theseus2.united.player.seek.ui.PlayerSeekBarWidgetKt");
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookSeekBarOverlay Compose failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook2 = this;
            Class<?> clsLoadClass2 = cl.loadClass("com.bilibili.playerbizcommonv2.widget.seek.v3.PlayerSeekWidget3");
            Intrinsics.checkNotNull(clsLoadClass2);
            Method methodFindDeclaredOnDraw = biliEnhanceHook2.findDeclaredOnDraw(clsLoadClass2);
            if (methodFindDeclaredOnDraw != null) {
                XposedBridge.hookMethod(methodFindDeclaredOnDraw, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookSeekBarOverlay$3$1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        float rawTrackH;
                        float centerY;
                        float centerY2;
                        float trackLeft;
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object obj = param.thisObject;
                        SeekBar seekBar = obj instanceof SeekBar ? (SeekBar) obj : null;
                        if (seekBar == null) {
                            return;
                        }
                        Object[] objArr = param.args;
                        Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                        Canvas canvas = objFirstOrNull instanceof Canvas ? (Canvas) objFirstOrNull : null;
                        if (canvas == null) {
                            return;
                        }
                        Canvas canvas2 = canvas;
                        BiliEnhanceHook.this.lastSeekBarRef = new WeakReference(seekBar);
                        Drawable pd = seekBar.getProgressDrawable();
                        float density = seekBar.getResources().getDisplayMetrics().density;
                        if (pd != null && !pd.getBounds().isEmpty()) {
                            Rect b = pd.getBounds();
                            Intrinsics.checkNotNullExpressionValue(b, "getBounds(...)");
                            float trackLeft2 = seekBar.getPaddingLeft() + b.left;
                            float trackW = b.width();
                            float centerY3 = seekBar.getPaddingTop() + ((b.top + b.bottom) / 2.0f);
                            float fHeight = b.height();
                            rawTrackH = trackW;
                            centerY = centerY3;
                            centerY2 = trackLeft2;
                            trackLeft = fHeight;
                        } else {
                            float trackLeft3 = seekBar.getPaddingLeft();
                            float trackW2 = (seekBar.getWidth() - seekBar.getPaddingLeft()) - seekBar.getPaddingRight();
                            float centerY4 = seekBar.getHeight() / 2.0f;
                            float centerY5 = density * 3.0f;
                            rawTrackH = trackW2;
                            centerY = centerY4;
                            centerY2 = trackLeft3;
                            trackLeft = centerY5;
                        }
                        float trackH = RangesKt.coerceAtLeast(trackLeft, 3.0f * density);
                        float trackTop = centerY - (trackH / 2.0f);
                        BiliEnhanceHook.this.drawSponsorSegmentsOnCanvas(canvas2, centerY2, trackTop, rawTrackH, trackH);
                    }
                });
                biliEnhanceHook2.logI("Hooked PlayerSeekWidget3 SeekBar overlay: " + methodFindDeclaredOnDraw.getDeclaringClass().getName() + ".onDraw");
                objValueOf = Unit.INSTANCE;
            } else {
                objValueOf = Integer.valueOf(Log.w("BiliEnhanceHook", "hookSeekBarOverlay: onDraw not found in superclass chain of com.bilibili.playerbizcommonv2.widget.seek.v3.PlayerSeekWidget3"));
            }
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objValueOf);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("BiliEnhanceHook", "hookSeekBarOverlay PlayerSeekWidget3 failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
    }

    /* private */ final Method findDeclaredOnDraw(Class<?> startCls) {
        for (Class<?> superclass = startCls; superclass != null && !Intrinsics.areEqual(superclass, SeekBar.class) && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook = this;
                return superclass.getDeclaredMethod("onDraw", Canvas.class);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void drawSponsorSegmentsOnCanvas(Canvas canvas, float trackLeft, float trackTop, float trackWidth, float trackHeight) {
        VideoMeta meta;
        List<SkipSegment> list;
        BiliEnhanceHook biliEnhanceHook = this;
        if (trackWidth > 10.0f) {
            float endFrac = 0.0f;
            if (trackHeight <= 0.0f || (meta = biliEnhanceHook.currentVideo) == null || (list = biliEnhanceHook.segmentCache.get(meta.getBvid())) == null || list.isEmpty()) {
                return;
            }
            long totalDurMs = biliEnhanceHook.resolveCurrentDurationMs(meta, list);
            long j = 0;
            if (totalDurMs <= 0) {
                return;
            }
            RectF rect = biliEnhanceHook.drawRectF.get();
            if (rect == null) {
                rect = new RectF();
                biliEnhanceHook.drawRectF.set(rect);
            }
            float minSegWidth = RangesKt.coerceAtLeast(1.2f * trackHeight, 4.0f);
            float radius = trackHeight / 2.0f;
            float trackRight = trackLeft + trackWidth;
            for (SkipSegment seg : list) {
                if (StringsKt.isBlank(seg.getCid()) || meta.getCid() <= j || Intrinsics.areEqual(seg.getCid(), String.valueOf(meta.getCid()))) {
                    float startFrac = RangesKt.coerceIn(seg.getStartMs() / totalDurMs, endFrac, 1.0f);
                    VideoMeta meta2 = meta;
                    float endFrac2 = RangesKt.coerceIn(seg.getEndMs() / totalDurMs, 0.0f, 1.0f);
                    if (endFrac2 > startFrac) {
                        float left = trackLeft + (startFrac * trackWidth);
                        float right = RangesKt.coerceAtMost(RangesKt.coerceAtLeast(trackLeft + (endFrac2 * trackWidth), left + minSegWidth), trackRight);
                        if (right > left) {
                            rect.set(left, trackTop, right, trackTop + trackHeight);
                            canvas.drawRoundRect(rect, radius, radius, biliEnhanceHook.getSponsorBarPaint());
                            endFrac = 0.0f;
                            j = 0;
                            biliEnhanceHook = this;
                            meta = meta2;
                        } else {
                            endFrac = 0.0f;
                            j = 0;
                            biliEnhanceHook = this;
                            meta = meta2;
                        }
                    } else {
                        endFrac = 0.0f;
                        j = 0;
                        biliEnhanceHook = this;
                        meta = meta2;
                    }
                } else {
                    j = 0;
                }
            }
        }
    }

    /* private */ final long resolveCurrentDurationMs(VideoMeta meta, List<SkipSegment> segments) {
        Object obj;
        Object objM3559constructorimpl = null;
        Object next;
        WeakReference<Object> weakReference = this.activeNewPlayer;
        if (weakReference == null || (obj = weakReference.get()) == null) {
            WeakReference<Object> weakReference2 = this.activeLegacyPlayer;
            obj = weakReference2 != null ? weakReference2.get() : null;
        }
        Object player = obj;
        if (player != null) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook = this;
                Object objCallMethod = XposedHelpers.callMethod(player, "getDuration", new Object[0]);
                Number number = objCallMethod instanceof Number ? (Number) objCallMethod : null;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number != null ? Long.valueOf(number.longValue()) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            Long dur = (Long) objM3559constructorimpl;
            if (dur != null && dur.longValue() > 0) {
                return dur.longValue();
            }
        }
        Iterator it = segments.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((SkipSegment) next).getVideoDurationSec() > 0.0d));
        SkipSegment skipSegment = (SkipSegment) next;
        Double segDurSec = skipSegment != null ? Double.valueOf(skipSegment.getVideoDurationSec()) : null;
        if (segDurSec != null && segDurSec.doubleValue() > 0.0d) {
            return (long) (segDurSec.doubleValue() * 1000.0d);
        }
        if (meta.getDurationSec() > 0) {
            return meta.getDurationSec() * 1000;
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Canvas extractNativeCanvas(Object drawScope) {
        Object drawCtx;
        Object composeCanvas;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            drawCtx = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(drawScope, "getDrawContext", new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            drawCtx = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(drawCtx)) {
            drawCtx = null;
        }
        if (drawCtx == null) {
            return null;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook2 = this;
            composeCanvas = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(drawCtx, "getCanvas", new Object[0]));
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            composeCanvas = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(composeCanvas)) {
            composeCanvas = null;
        }
        if (composeCanvas == null) {
            return null;
        }
        return composeCanvas instanceof Canvas ? (Canvas) composeCanvas : resolveNativeCanvasFromWrapper(composeCanvas, 0);
    }

    /* private */ final Canvas resolveNativeCanvasFromWrapper(Object wrapper, int depth) {
        Class<?> cls;
        Object cached;
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object inner;
        Canvas canvasResolveNativeCanvasFromWrapper;
        Object objM3559constructorimpl3 = null;
        Object objM3559constructorimpl4 = null;
        if (depth > 2 || (cached = this.nativeCanvasAccessorCache.get((cls = wrapper.getClass()))) == this.missingAccessorMarker) {
            return null;
        }
        if (cached instanceof Field) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook = this;
                Object obj = ((Field) cached).get(wrapper);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(obj instanceof Canvas ? (Canvas) obj : null);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            return (Canvas) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
        }
        if (cached instanceof Method) {
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                BiliEnhanceHook biliEnhanceHook2 = this;
                Object objInvoke = ((Method) cached).invoke(wrapper, new Object[0]);
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objInvoke instanceof Canvas ? (Canvas) objInvoke : null);
            } catch (Throwable th2) {
                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
            }
            return (Canvas) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? null : objM3559constructorimpl2);
        }
        for (Class<?> superclass = cls; superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            Iterator it = ArrayIteratorKt.iterator(superclass.getDeclaredFields());
            while (it.hasNext()) {
                Field f = (Field) it.next();
                if (!Modifier.isStatic(f.getModifiers()) && Intrinsics.areEqual(f.getType(), Canvas.class)) {
                    f.setAccessible(true);
                    this.nativeCanvasAccessorCache.put(cls, f);
                    try {
                        Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        BiliEnhanceHook biliEnhanceHook3 = this;
                        Object obj2 = f.get(wrapper);
                        objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(obj2 instanceof Canvas ? (Canvas) obj2 : null);
                    } catch (Throwable th3) {
                        Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
                    }
                    return (Canvas) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl4) ? null : objM3559constructorimpl4);
                }
            }
        }
        Iterator it2 = ArrayIteratorKt.iterator(cls.getMethods());
        while (it2.hasNext()) {
            Method m = (Method) it2.next();
            if (!Modifier.isStatic(m.getModifiers()) && m.getParameterCount() == 0 && Intrinsics.areEqual(m.getReturnType(), Canvas.class)) {
                m.setAccessible(true);
                this.nativeCanvasAccessorCache.put(cls, m);
                try {
                    Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    BiliEnhanceHook biliEnhanceHook4 = this;
                    Object objInvoke2 = m.invoke(wrapper, new Object[0]);
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objInvoke2 instanceof Canvas ? (Canvas) objInvoke2 : null);
                } catch (Throwable th4) {
                    Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th4));
                }
                return (Canvas) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl3) ? null : objM3559constructorimpl3);
            }
        }
        for (Class<?> superclass2 = cls; superclass2 != null && !Intrinsics.areEqual(superclass2, Object.class); superclass2 = superclass2.getSuperclass()) {
            Iterator it3 = ArrayIteratorKt.iterator(superclass2.getDeclaredFields());
            while (it3.hasNext()) {
                Field f2 = (Field) it3.next();
                if (!Modifier.isStatic(f2.getModifiers()) && !f2.getType().isPrimitive() && !Intrinsics.areEqual(f2.getType(), String.class)) {
                    f2.setAccessible(true);
                    try {
                        Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        BiliEnhanceHook biliEnhanceHook5 = this;
                        inner = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(f2.get(wrapper));
                    } catch (Throwable th5) {
                        Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        inner = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
                    }
                    if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(inner)) {
                        inner = null;
                    }
                    if (inner != null && (canvasResolveNativeCanvasFromWrapper = resolveNativeCanvasFromWrapper(inner, depth + 1)) != null) {
                        return canvasResolveNativeCanvasFromWrapper;
                    }
                }
            }
        }
        this.nativeCanvasAccessorCache.put(cls, this.missingAccessorMarker);
        return null;
    }

    /* private */ final void hookShareClickResult(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bilibili.lib.sharewrapper.online.api.ShareClickResult");
            XposedHelpers.findAndHookMethod(clsLoadClass, "getLink", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookShareClickResult$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object result = param.getResult();
                    String raw = result instanceof String ? (String) result : null;
                    if (raw == null) {
                        return;
                    }
                    String cleaned = BiliEnhanceHook.this.cleanBiliText(raw);
                    if (!Intrinsics.areEqual(cleaned, raw)) {
                        param.setResult(cleaned);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod(clsLoadClass, "setLink", new Object[]{String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookShareClickResult$1$2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    String raw = objFirstOrNull instanceof String ? (String) objFirstOrNull : null;
                    if (raw == null) {
                        return;
                    }
                    String cleaned = BiliEnhanceHook.this.cleanBiliText(raw);
                    if (!Intrinsics.areEqual(cleaned, raw)) {
                        param.args[0] = cleaned;
                    }
                }
            }});
            XposedHelpers.findAndHookMethod(clsLoadClass, "getContent", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookShareClickResult$1$3
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object result = param.getResult();
                    String raw = result instanceof String ? (String) result : null;
                    if (raw == null) {
                        return;
                    }
                    String cleaned = BiliEnhanceHook.this.cleanBiliText(raw);
                    if (!Intrinsics.areEqual(cleaned, raw)) {
                        param.setResult(cleaned);
                    }
                }
            }});
            XposedHelpers.findAndHookMethod(clsLoadClass, "setContent", new Object[]{String.class, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookShareClickResult$1$4
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    String raw = objFirstOrNull instanceof String ? (String) objFirstOrNull : null;
                    if (raw == null) {
                        return;
                    }
                    String cleaned = BiliEnhanceHook.this.cleanBiliText(raw);
                    if (!Intrinsics.areEqual(cleaned, raw)) {
                        param.args[0] = cleaned;
                    }
                }
            }});
            biliEnhanceHook.logI("Hooked ShareClickResult link/content clean");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookShareClickResult failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookClipboardClean() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            XposedHelpers.findAndHookMethod(ClipboardManager.class, "setPrimaryClip", new Object[]{ClipData.class, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookClipboardClean$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    CharSequence text;
                    String text2;
                    String label;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual(BiliEnhanceHook.this.cleaningClip.get(), (Object) true)) {
                        return;
                    }
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    ClipData clip = objFirstOrNull instanceof ClipData ? (ClipData) objFirstOrNull : null;
                    if (clip != null && clip.getItemCount() > 0) {
                        ClipData.Item itemAt = clip.getItemAt(0);
                        if (itemAt == null || (text = itemAt.getText()) == null || (text2 = text.toString()) == null) {
                            return;
                        }
                        if (StringsKt.contains((CharSequence) text2, (CharSequence) "bilibili.com", true) || StringsKt.contains((CharSequence) text2, (CharSequence) "b23.tv", true)) {
                            String cleaned = BiliEnhanceHook.this.cleanBiliText(text2);
                            if (!Intrinsics.areEqual(cleaned, text2)) {
                                BiliEnhanceHook.this.cleaningClip.set(true);
                                try {
                                    ClipDescription description = clip.getDescription();
                                    CharSequence _lbl = description != null ? description.getLabel() : null;
                                    label = _lbl != null ? _lbl.toString() : "";
                                    param.args[0] = ClipData.newPlainText(label, cleaned);
                                    BiliEnhanceHook.this.logI("Cleaned tracking params in Bilibili clipboard link");
                                } finally {
                                    BiliEnhanceHook.this.cleaningClip.set(false);
                                }
                            }
                        }
                    }
                }
            }});
            biliEnhanceHook.logI("Hooked ClipboardManager.setPrimaryClip");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookClipboardClean failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cleanBiliText(String input) {
        VideoMeta meta;
        String out = input;
        if (StringsKt.contains((CharSequence) out, (CharSequence) "bilibili.com", true)) {
            out = BILI_URL_REGEX.replace(out, new Function1() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiliEnhanceHook.cleanBiliText$lambda$67(BiliEnhanceHook.this, (MatchResult) obj);
                }
            });
        }
        if (StringsKt.contains((CharSequence) out, (CharSequence) "b23.tv", true) && (meta = this.currentVideo) != null && System.currentTimeMillis() - meta.getUpdatedAt() <= 120000) {
            String cleanUrl = "https://www.bilibili.com/video/" + meta.getBvid();
            return B23_URL_REGEX.replace(out, cleanUrl);
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cleanBiliText$lambda$67(BiliEnhanceHook this$0, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return this$0.cleanSingleBiliUrl(m.getValue());
    }

    /* private */ final String cleanSingleBiliUrl(String url) {
        Object objM3559constructorimpl = null;
        Set<String> set;
        String lowerCase;
        boolean z = false;
        if (!com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) url, '?', false, 2, (Object) null)) {
            return url;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            Uri uri = Uri.parse(url);
            if (!uri.isHierarchical()) {
                return url;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.isEmpty()) {
                return url;
            }
            Intrinsics.checkNotNull(queryParameterNames);
            Set<String> set2 = queryParameterNames;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it = set2.iterator();
                do {
                    if (it.hasNext()) {
                        String str = (String) it.next();
                        set = TRACKING_QUERY_KEYS;
                        Intrinsics.checkNotNull(str);
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    } else {
                        z = true;
                        break;
                    }
                } while (!set.contains(lowerCase));
            } else {
                z = true;
            }
            if (z) {
                return url;
            }
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str2 : queryParameterNames) {
                Set<String> set3 = TRACKING_QUERY_KEYS;
                Intrinsics.checkNotNull(str2);
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!set3.contains(lowerCase2)) {
                    Iterator<String> it2 = uri.getQueryParameters(str2).iterator();
                    while (it2.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, it2.next());
                    }
                }
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(builderClearQuery.build().toString());
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = url;
        }
        return (String) objM3559constructorimpl;
    }

    /* private */ final void hookCommentContent(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bapis.bilibili.main.community.reply.v1.Content");
            XposedHelpers.findAndHookMethod(clsLoadClass, "getUrlsMap", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookCommentContent$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object result = param.getResult();
                    Map map = result instanceof Map ? (Map) result : null;
                    if (map == null || map.isEmpty()) {
                        return;
                    }
                    boolean hasDrop = false;
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        if (BiliEnhanceHook.this.isUnwantedCommentUrl(((Map.Entry) it.next()).getValue())) {
                            hasDrop = true;
                            break;
                        }
                    }
                    if (hasDrop) {
                        LinkedHashMap kept = new LinkedHashMap(map.size());
                        for (Object _eObj : map.entrySet()) { Map.Entry entry = (Map.Entry) _eObj;
                            Object k = entry.getKey();
                            Object v = entry.getValue();
                            if (!BiliEnhanceHook.this.isUnwantedCommentUrl(v)) {
                                kept.put(k, v);
                            }
                        }
                        param.setResult(kept);
                    }
                }
            }});
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, "hasCardInfo", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookCommentContent$1$2$1
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        param.setResult(false);
                    }
                }}));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            biliEnhanceHook.logI("Hooked Reply Content.getUrlsMap & hasCardInfo");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookCommentContent failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUnwantedCommentUrl(Object urlObj) {
        Object extra;
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        if (urlObj == null) {
            return false;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            extra = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.callMethod(urlObj, "getExtra", new Object[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            extra = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(extra)) {
            extra = null;
        }
        if (extra == null) {
            return false;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook2 = this;
            Object objCallMethod = XposedHelpers.callMethod(extra, "getIsWordSearch", new Object[0]);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(objCallMethod instanceof Boolean ? (Boolean) objCallMethod : null);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        boolean isWordSearch = Intrinsics.areEqual(objM3559constructorimpl, (Object) true);
        if (isWordSearch) {
            return true;
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook3 = this;
            Object objCallMethod2 = XposedHelpers.callMethod(extra, "getGoodsItemId", new Object[0]);
            Number number = objCallMethod2 instanceof Number ? (Number) objCallMethod2 : null;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(number != null ? Long.valueOf(number.longValue()) : null);
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Long l = (Long) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2) ? null : objM3559constructorimpl2);
        long goodsId = l != null ? l.longValue() : 0L;
        return goodsId != 0;
    }

    /* private */ final void hookCommentMainList(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        int i;
        Throwable th;
        int i2;
        Throwable th2;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bapis.bilibili.main.community.reply.v1.MainListReply");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookCommentMainList$1$returnFalse$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(false);
                }
            };
            XC_MethodHook xC_MethodHook2 = new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookCommentMainList$1$returnEmptyList$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult(CollectionsKt.emptyList());
                }
            };
            int i3 = 0;
            for (String str : CollectionsKt.listOf(new String[]{"hasCm", "hasOperation", "hasOperationV2", "hasActivity", "hasNotice"})) {
                try {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XposedHelpers.findAndHookMethod(clsLoadClass, str, new Object[]{xC_MethodHook});
                    i2 = i3 + 1;
                    try {
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(i3));
                        i3 = i2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
                        i3 = i2;
                    }
                } catch (Throwable th4) {
                    i2 = i3;
                    th2 = th4;
                }
            }
            for (String str2 : CollectionsKt.listOf(new String[]{"getSubjectTopCardsList", "getMixedCardsList"})) {
                try {
                    Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    XposedHelpers.findAndHookMethod(clsLoadClass, str2, new Object[]{xC_MethodHook2});
                    i = i3 + 1;
                    try {
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(i3));
                        i3 = i;
                    } catch (Throwable th5) {
                        th = th5;
                        Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                        com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                        i3 = i;
                    }
                } catch (Throwable th6) {
                    i = i3;
                    th = th6;
                }
            }
            try {
                Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, "getUpTop", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookCommentMainList$1$3$1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        BiliEnhanceHook.this.tryParseSponsorFromReply(param.getResult());
                    }
                }}));
            } catch (Throwable th7) {
                Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th7));
            }
            try {
                Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, "getTopRepliesList", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookCommentMainList$1$4$1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object result = param.getResult();
                        Iterable list = result instanceof List ? (List) result : null;
                        if (list == null) {
                            return;
                        }
                        BiliEnhanceHook biliEnhanceHook2 = BiliEnhanceHook.this;
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            biliEnhanceHook2.tryParseSponsorFromReply(it.next());
                        }
                    }
                }}));
            } catch (Throwable th8) {
                Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th8));
            }
            biliEnhanceHook.logI("Hooked MainListReply ad/card clean (" + i3 + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th9));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookCommentMainList failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookDetailUpperAdBanner(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            BiliEnhanceHook biliEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.bilibili.ad.adview.videodetail.upper.AdUpperRootFrameLayout");
            final Function1 function1 = new Function1() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiliEnhanceHook.hookDetailUpperAdBanner$lambda$86$lambda$83((View) obj);
                }
            };
            final Function1 function2 = new Function1() { // from class: com.qq.xposedtest.BiliEnhanceHook$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BiliEnhanceHook.hookDetailUpperAdBanner$lambda$86$lambda$84(function1, (View) obj);
                }
            };
            Set setHookAllConstructors = XposedBridge.hookAllConstructors(clsLoadClass, new BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1(function2));
            try {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(clsLoadClass, "dispatchDraw", new Object[]{Canvas.class, new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookDetailUpperAdBanner$1$1$1
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object obj = param.thisObject;
                        View v = obj instanceof View ? (View) obj : null;
                        if (v == null) {
                            return;
                        }
                        function2.invoke(v);
                        param.setResult((Object) null);
                    }
                }}));
            } catch (Throwable th) {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            biliEnhanceHook.logI("Hooked DetailUpperAdBanner (com.bilibili.ad.adview.videodetail.upper.AdUpperRootFrameLayout, ctors=" + setHookAllConstructors.size() + ")");
            try {
                Class<?> flipperCls = cl.loadClass(CLS_AD_UPPER_BANNER_FLIPPER);
                Set flipperCtors = XposedBridge.hookAllConstructors(flipperCls, new BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1(function2));
                biliEnhanceHook.logI("Hooked DetailUpperAdBannerFlipper (" + CLS_AD_UPPER_BANNER_FLIPPER + ", ctors=" + flipperCtors.size() + ")");
            } catch (Throwable ignoredFlipper) {
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookDetailUpperAdBanner skipped: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hookDetailUpperAdBanner$lambda$86$lambda$83(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getVisibility() != View.GONE) {
            v.setVisibility(View.GONE);
        }
        v.setMinimumHeight(0);
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (layoutParams != null) {
            boolean changed = false;
            if (layoutParams.height != 0) {
                layoutParams.height = 0;
                changed = true;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams mlp = (ViewGroup.MarginLayoutParams) layoutParams;
                if (mlp.topMargin != 0) {
                    mlp.topMargin = 0;
                    changed = true;
                }
                if (mlp.bottomMargin != 0) {
                    mlp.bottomMargin = 0;
                    changed = true;
                }
            }
            if (changed) {
                v.setLayoutParams(layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hookDetailUpperAdBanner$lambda$86$lambda$84(Function1 $collapseView, View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        $collapseView.invoke(v);
        View cur = v;
        for (int depth = 0; depth < 8; depth++) {
            ViewParent parent = cur.getParent();
            if (!(parent instanceof ViewGroup)) {
                break;
            }
            ViewGroup vg = (ViewGroup) parent;
            boolean isCollapsableRoot = Intrinsics.areEqual(vg.getClass().getSimpleName(), "CollapsableChildFrameLayout");
            boolean hasOtherVisible = false;
            int childCount = vg.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View child = vg.getChildAt(i);
                if (child == cur) {
                    continue;
                }
                String childClsName = child.getClass().getName();
                if (Intrinsics.areEqual(childClsName, CLS_AD_UPPER_ROOT) || Intrinsics.areEqual(childClsName, CLS_AD_UPPER_BANNER_FLIPPER)) {
                    $collapseView.invoke(child);
                    continue;
                }
                if (child.getVisibility() == View.VISIBLE) {
                    hasOtherVisible = true;
                    break;
                }
            }
            if (hasOtherVisible) {
                break;
            }
            $collapseView.invoke(vg);
            if (isCollapsableRoot) {
                break;
            }
            cur = vg;
        }
        return Unit.INSTANCE;
    }

    /* private */ final void hookDetailPausedAdPanel(ClassLoader cl) {
        try {
            Class<?> pausedCls = cl.loadClass(CLS_AD_PAUSED_PANEL);
            Set hooks = XposedBridge.hookAllMethods(pausedCls, "onShow", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    if (param.args != null && param.args.length > 0 && param.args[0] != null) {
                        param.args[0] = null;
                        BiliEnhanceHook.this.logI("Blocked AdPausedPagePanel.onShow");
                    }
                }
            });
            logI("Hooked DetailPausedAdPanel (" + CLS_AD_PAUSED_PANEL + ", onShow=" + hooks.size() + ")");
        } catch (Throwable th) {
            Log.w("BiliEnhanceHook", "hookDetailPausedAdPanel skipped: " + th.getMessage());
        }
    }

    /* private */ final void hookDisableStoryRouter(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final BiliEnhanceHook biliEnhanceHook = this;
            biliEnhanceHook.logI("Hooked RouteRequest constructors for Story redirect (" + XposedBridge.hookAllConstructors(cl.loadClass("com.bilibili.lib.blrouter.RouteRequest"), new XC_MethodHook() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookDisableStoryRouter$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    if (args == null) {
                        return;
                    }
                    int length = args.length;
                    for (int i = 0; i < length; i++) {
                        Object arg = args[i];
                        if (arg instanceof Uri) {
                            String s = ((Uri) arg).toString();
                            Intrinsics.checkNotNullExpressionValue(s, "toString(...)");
                            if (StringsKt.startsWith(s, "bilibili://story/", true)) {
                                Uri redirected = Uri.parse(StringsKt.replaceFirst(s, "bilibili://story/", "bilibili://video/", true));
                                args[i] = redirected;
                                BiliEnhanceHook.this.logI("Redirected Story route -> standard video: " + redirected);
                            }
                        } else if ((arg instanceof String) && StringsKt.startsWith((String) arg, "bilibili://story/", true)) {
                            String redirected2 = StringsKt.replaceFirst((String) arg, "bilibili://story/", "bilibili://video/", true);
                            args[i] = redirected2;
                            BiliEnhanceHook.this.logI("Redirected Story route(str) -> standard video: " + redirected2);
                        }
                    }
                }
            }).size() + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("BiliEnhanceHook", "hookDisableStoryRouter RouteRequest failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }
}
