package com.qq.xposedtest.wechat;

import android.app.Application;
import android.database.Cursor;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.io.File;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WechatData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0006\u0090\u0001\u0091\u0001\u0092\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0016\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000bJ\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\u0006\u0010(\u001a\u00020)J&\u0010,\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020 2\u0006\u00100\u001a\u00020 J,\u00101\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020403020'2\u0006\u0010(\u001a\u00020)J\b\u00109\u001a\u0004\u0018\u00010\u0001J)\u0010:\u001a\u0004\u0018\u00010;2\u0006\u0010<\u001a\u00020\u000b2\u0012\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010>\"\u00020\u0001¢\u0006\u0002\u0010?J\u000e\u0010@\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u000bJ\b\u0010D\u001a\u00020\u001cH\u0002J\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000b0'2\u0006\u0010F\u001a\u00020\u000bJ\u0010\u0010G\u001a\u0004\u0018\u00010\u000b2\u0006\u0010F\u001a\u00020\u000bJ\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000b0I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000b0KJ\b\u0010L\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010M\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020)2\u0006\u0010O\u001a\u00020\u000bJ-\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0'2\u0006\u0010<\u001a\u00020\u000b2\u0012\u0010=\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010>\"\u00020\u0001¢\u0006\u0002\u0010RJ\u001e\u0010S\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020)2\u0006\u0010O\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020 JO\u0010V\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020)0W2\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u0002062\b\u0010Z\u001a\u0004\u0018\u00010 2\u0006\u0010[\u001a\u00020)2\u0006\u0010\\\u001a\u00020)2\u0006\u0010]\u001a\u00020)¢\u0006\u0002\u0010^J:\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020)022\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u0002062\u0006\u0010`\u001a\u00020 2\u0006\u0010a\u001a\u00020)2\u0006\u0010b\u001a\u00020)JA\u0010c\u001a\u00020\u000b2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020Q0'2\u0006\u0010Y\u001a\u0002062\b\u0010e\u001a\u0004\u0018\u00010 2\b\u0010f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010g\u001a\u000206H\u0002¢\u0006\u0002\u0010hJ8\u0010i\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020)0W2\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u0002062\u0006\u0010j\u001a\u00020 2\u0006\u0010k\u001a\u00020)J\"\u0010l\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020 022\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010j\u001a\u00020 J\u001e\u0010m\u001a\u00020)2\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010`\u001a\u00020 2\u0006\u0010n\u001a\u00020 J\u0016\u0010o\u001a\u00020)2\u0006\u0010X\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020 J\u000e\u0010w\u001a\u00020\u001c2\u0006\u0010x\u001a\u00020yJ\u001e\u0010z\u001a\b\u0012\u0004\u0012\u00020y0'2\b\u0010{\u001a\u0004\u0018\u00010\u000b2\u0006\u0010k\u001a\u00020)J\u0010\u0010|\u001a\u00020\u00052\u0006\u0010{\u001a\u00020\u000bH\u0002J\u000e\u0010}\u001a\u0002062\u0006\u0010{\u001a\u00020\u000bJ\u0010\u0010~\u001a\u0004\u0018\u00010\u007f2\u0006\u0010{\u001a\u00020\u000bJJ\u0010\u0080\u0001\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0082\u0001\u001a\u00020\u000b2\u0007\u0010\u0083\u0001\u001a\u00020 2\u000b\b\u0002\u0010\u0084\u0001\u001a\u0004\u0018\u0001062\u000b\b\u0002\u0010\u0085\u0001\u001a\u0004\u0018\u000106¢\u0006\u0003\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u0002062\u0006\u0010{\u001a\u00020\u000bJ!\u0010\u0088\u0001\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020\u000b2\u0007\u0010\u0081\u0001\u001a\u00020\u000b2\u0007\u0010\u0082\u0001\u001a\u00020\u000bJ\u0011\u0010\u0089\u0001\u001a\u00020\u00052\u0006\u0010{\u001a\u00020\u000bH\u0002J\u0017\u0010\u008a\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u008b\u00012\u0006\u0010{\u001a\u00020\u000bJ\u001f\u0010\u008d\u0001\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020\u000b2\u000e\u0010\u008e\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010'J\u000f\u0010\u008f\u0001\u001a\u00020\u001c2\u0006\u0010{\u001a\u00020\u000bR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0015*\u0004\u0018\u00010\u001a0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\bR\u0014\u0010*\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\bR\u0011\u00105\u001a\u0002068F¢\u0006\u0006\u001a\u0004\b7\u00108R6\u0010B\u001a*\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0'0\nj\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0'`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0q¢\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0014\u0010t\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bu\u0010\bR\u000e\u0010v\u001a\u00020)X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0093\u0001"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatData;", "", "<init>", "()V", "value", "Ljava/io/File;", "dir", "getDir", "()Ljava/io/File;", "nameCache", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "runLogLock", "TITLE_REGEX", "Lkotlin/text/Regex;", "HTML_TAG_REGEX", "GROUP_PREFIX_REGEX", "SAFE_FILENAME_REGEX", "TS_FMT", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "DAY_FMT", "MSG_FMT_SHORT", "MSG_FMT_YEAR", "ZONE", "Ljava/time/ZoneId;", "init", "", "app", "Landroid/app/Application;", "RUN_LOG_MAX", "", "runLogFile", "getRunLogFile", "runLog", "tag", "msg", "readRunLog", "", "n", "", "usageFile", "getUsageFile", "addUsage", "kind", "inTok", "outTok", "reasoning", "readUsage", "Lkotlin/Pair;", "", "", "ready", "", "getReady", "()Z", "db", "query", "Landroid/database/Cursor;", "sql", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "displayName", "user", "manyCache", "cacheAt", "expireCaches", "resolveMany", "key", "resolve", "resolveAll", "", "keys", "", "contactIndexJson", "render", "type", "content", "rows", "Lcom/qq/xposedtest/wechat/WechatData$Row;", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/List;", "renderRow", "msgId", "COLS", "history", "Lkotlin/Triple;", "talker", "group", "since", "firstRead", "newCap", "overlap", "(Ljava/lang/String;ZLjava/lang/Long;III)Lkotlin/Triple;", "recent", "from", "cap", "min", "format", "list", "markSince", "marker", "withYear", "(Ljava/util/List;ZLjava/lang/Long;Ljava/lang/String;Z)Ljava/lang/String;", "batchAfter", "after", "limit", "sizeAfter", "countBetween", "to", "countSince", "replyStage", "Ljava/util/concurrent/ConcurrentHashMap;", "getReplyStage", "()Ljava/util/concurrent/ConcurrentHashMap;", "logFile", "getLogFile", "LOG_MAX_LINES", "appendReplyLog", "j", "Lorg/json/JSONObject;", "readReplyLog", "wxid", "file", "hasMemory", "loadMemory", "Lcom/qq/xposedtest/wechat/WechatData$Memory;", "saveMemory", "name", "text", "lastMsgTime", "deep", "deepPending", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Boolean;Ljava/lang/Boolean;)V", "deleteMemory", "editMemory", "discussFile", "loadDiscuss", "", "Lcom/qq/xposedtest/wechat/WechatData$DiscussEntry;", "saveDiscuss", "entries", "clearDiscuss", "Row", "Memory", "DiscussEntry", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatData {
    private static final String COLS = "SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=?";
    private static final int LOG_MAX_LINES = 3000;
    private static final long RUN_LOG_MAX = 2097152;
    private static volatile long cacheAt;
    private static File dir;
    public static final WechatData INSTANCE = new WechatData();
    private static final HashMap<String, String> nameCache = new HashMap<>();
    private static final Object runLogLock = new Object();
    private static final Regex TITLE_REGEX = new Regex("<title>(.*?)</title>", RegexOption.DOT_MATCHES_ALL);
    private static final Regex HTML_TAG_REGEX = new Regex("<[^>]+>");
    private static final Regex GROUP_PREFIX_REGEX = new Regex("^([A-Za-z0-9_\\-@.]+):\n");
    private static final Regex SAFE_FILENAME_REGEX = new Regex("[^A-Za-z0-9_@.\\-]");
    private static final DateTimeFormatter TS_FMT = DateTimeFormatter.ofPattern("MM-dd HH:mm:ss");
    private static final DateTimeFormatter DAY_FMT = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter MSG_FMT_SHORT = DateTimeFormatter.ofPattern("MM-dd HH:mm");
    private static final DateTimeFormatter MSG_FMT_YEAR = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    private static final ZoneId ZONE = ZoneId.systemDefault();
    private static final HashMap<String, List<String>> manyCache = new HashMap<>();
    private static final ConcurrentHashMap<String, String> replyStage = new ConcurrentHashMap<>();

    private WechatData() {
    }

    public final File getDir() {
        File file = dir;
        if (file != null) {
            return file;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dir");
        return null;
    }

    public final void init(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        File file = new File(app.getFilesDir(), "hxd_advisor");
        file.mkdirs();
        dir = file;
        ClaudeReplier.usageSink = new ClaudeReplier.UsageSink() { // from class: com.qq.xposedtest.wechat.WechatData$$ExternalSyntheticLambda0
            @Override // com.qq.xposedtest.wechat.ClaudeReplier.UsageSink
            public final void record(String str, String str2, long j, long j2, long j3, String str3) {
                WechatData.init$lambda$1(str, str2, j, j2, j3, str3);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(String kind, String model, long inTok, long outTok, long reasoning, String result) {
        WechatData wechatData = INSTANCE;
        Intrinsics.checkNotNull(kind);
        wechatData.addUsage(kind, inTok, outTok, reasoning);
        INSTANCE.runLog("用量", kind + " " + model + " 输入 " + inTok + " 输出 " + outTok + "（推理 " + reasoning + "） " + result);
    }

    private final File getRunLogFile() {
        return new File(getDir(), "run.log");
    }

    public final void runLog(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (dir == null) {
            return;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            synchronized (runLogLock) {
                File runLogFile = wechatData.getRunLogFile();
                com.qq.xposedtest.KtShim.Files.appendText$default(runLogFile, LocalDateTime.now().format(TS_FMT) + " [" + tag + "] " + msg + "\n", null, 2, null);
                if (runLogFile.length() > 2097152) {
                    String text$default = com.qq.xposedtest.KtShim.Files.readText$default(runLogFile, null, 1, null);
                    String strSubstring = text$default.substring(text$default.length() / 2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = strSubstring.substring(com.qq.xposedtest.KtShim.Strings.indexOf$default((CharSequence) strSubstring, '\n', 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    com.qq.xposedtest.KtShim.Files.writeText$default(runLogFile, strSubstring2, null, 2, null);
                }
                Unit unit = Unit.INSTANCE;
            }
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final List<String> readRunLog(int n) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            File runLogFile = getRunLogFile();
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(!runLogFile.exists() ? CollectionsKt.emptyList() : CollectionsKt.asReversed(CollectionsKt.takeLast(com.qq.xposedtest.KtShim.Files.readLines$default(runLogFile, null, 1, null), n)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            return new ArrayList();
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = listEmptyList;
        }
        return (List) objM3559constructorimpl;
    }

    private final File getUsageFile() {
        return new File(getDir(), "usage.json");
    }

    public final synchronized void addUsage(String kind, long inTok, long outTok, long reasoning) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            JSONObject jSONObject = wechatData.getUsageFile().exists() ? new JSONObject(com.qq.xposedtest.KtShim.Files.readText$default(wechatData.getUsageFile(), null, 1, null)) : new JSONObject();
            String str = LocalDate.now().format(DAY_FMT);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
                jSONObject.put(str, jSONObjectOptJSONObject);
            }
            for (String str2 : CollectionsKt.listOf(new String[]{"合计", kind})) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2);
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                    jSONObjectOptJSONObject.put(str2, jSONObjectOptJSONObject2);
                }
                jSONObjectOptJSONObject2.put("calls", jSONObjectOptJSONObject2.optLong("calls") + 1).put("in", jSONObjectOptJSONObject2.optLong("in") + inTok).put("out", jSONObjectOptJSONObject2.optLong("out") + outTok).put("reasoning", jSONObjectOptJSONObject2.optLong("reasoning") + reasoning);
            }
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Iterator it = CollectionsKt.dropLast(CollectionsKt.sorted(SequencesKt.toList(SequencesKt.asSequence(itKeys))), 30).iterator();
            while (it.hasNext()) {
                jSONObject.remove((String) it.next());
            }
            File usageFile = wechatData.getUsageFile();
            String string = jSONObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            com.qq.xposedtest.KtShim.Files.writeText$default(usageFile, string, null, 2, null);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final synchronized List<Pair<String, Map<String, long[]>>> readUsage(int n) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            int i = 0;
            if (!wechatData.getUsageFile().exists()) {
                return CollectionsKt.emptyList();
            }
            char c = 1;
            JSONObject jSONObject = new JSONObject(com.qq.xposedtest.KtShim.Files.readText$default(wechatData.getUsageFile(), null, 1, null));
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            try {
                Iterable<String> iterableTake = CollectionsKt.take(CollectionsKt.sortedDescending(SequencesKt.toList(SequencesKt.asSequence(itKeys))), n);
                Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableTake, 10));
                for (String str : iterableTake) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    char c2 = c;
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    Sequence sequenceAsSequence = SequencesKt.asSequence(itKeys2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj : SequencesKt.toList(sequenceAsSequence)) {
                        int i2 = i;
                        JSONObject jSONObject3 = jSONObject2.getJSONObject((String) obj);
                        long jOptLong = jSONObject3.optLong("calls");
                        long jOptLong2 = jSONObject3.optLong("in");
                        long jOptLong3 = jSONObject3.optLong("out");
                        long jOptLong4 = jSONObject3.optLong("reasoning");
                        long[] jArr = new long[4];
                        jArr[0] = jOptLong;
                        jArr[c2] = jOptLong2;
                        jArr[2] = jOptLong3;
                        jArr[3] = jOptLong4;
                        linkedHashMap.put(obj, jArr);
                        i = i2;
                    }
                    arrayList.add(TuplesKt.to(str, linkedHashMap));
                    c = c2;
                }
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl((List) arrayList);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            List listEmptyList = CollectionsKt.emptyList();
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = listEmptyList;
            }
            return (List) objM3559constructorimpl;
        } catch (Throwable ignored) {}
        return CollectionsKt.emptyList();
    }

    public final boolean getReady() {
        return WechatAutoReply.INSTANCE.getSharedDb() != null;
    }

    public final Object db() {
        return WechatAutoReply.INSTANCE.getSharedDb();
    }

    public final Cursor query(String sql, Object... args) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(args, "args");
        Object db = WechatAutoReply.INSTANCE.getSharedDb();
        if (db == null) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            Object objCallMethod = XposedHelpers.callMethod(db, "rawQuery", new Object[]{sql, Arrays.copyOf(args, args.length)});
            Intrinsics.checkNotNull(objCallMethod, "null cannot be cast to non-null type android.database.Cursor");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl((Cursor) objCallMethod);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));

        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            XposedBridge.log("[hxd_data] 查询失败: " + thM3562exceptionOrNullimpl);
        }
        return (Cursor) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [T] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final String displayName(String user) {
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        synchronized (nameCache) {
            str = nameCache.get(user);
        }
        if (str != null) {
            return str;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = user;
        Cursor cursorQuery = query("SELECT conRemark, nickname FROM rcontact WHERE username=?", user);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    String string = cursor2.getString(0);
                    String str2 = string;
                    String string2 = (str2 == null || str2.length() == 0) ? null : string;
                    if (string2 == null && (string2 = cursor2.getString(1)) == null) {
                        string2 = user;
                    }
                    objectRef.element = string2;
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
        if (getReady()) {
            synchronized (nameCache) {
                nameCache.put(user, (String) objectRef.element);
                Unit unit2 = Unit.INSTANCE;
            }
        }
        return (String) objectRef.element;
    }

    private final void expireCaches() {
        if (System.currentTimeMillis() - cacheAt < 3600000) {
            return;
        }
        synchronized (manyCache) {
            manyCache.clear();
            Unit unit = Unit.INSTANCE;
        }
        synchronized (nameCache) {
            nameCache.clear();
            Unit unit2 = Unit.INSTANCE;
        }
        cacheAt = System.currentTimeMillis();
    }

    public final List<String> resolveMany(String key) {
        List<String> list;
        Cursor cursorQuery;
        Intrinsics.checkNotNullParameter(key, "key");
        expireCaches();
        synchronized (manyCache) {
            list = manyCache.get(key);
        }
        if (list != null) {
            return list;
        }
        if (!getReady()) {
            return CollectionsKt.emptyList();
        }
        LinkedHashSet hits = new LinkedHashSet();
        Cursor cursorQuery2 = query("SELECT username FROM rcontact WHERE username=?", key);
        if (cursorQuery2 != null) {
            Cursor cursor = cursorQuery2;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    hits.add(cursor2.getString(0));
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
        if (hits.isEmpty() && (cursorQuery = query("SELECT username FROM rcontact WHERE conRemark=? OR nickname=? OR alias=?", key, key, key)) != null) {
            Cursor cursor3 = cursorQuery;
            try {
                Cursor cursor4 = cursor3;
                while (cursor4.moveToNext()) {
                    hits.add(cursor4.getString(0));
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor3, null);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(cursor3, th3);
                    throw th4;
                }
            }
        }
        List<String> list2 = CollectionsKt.toList(hits);
        synchronized (manyCache) {
            manyCache.put(key, list2);
            Unit unit3 = Unit.INSTANCE;
        }
        return list2;
    }

    public final String resolve(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) CollectionsKt.singleOrNull((List) resolveMany(key));
    }

    public final Set<String> resolveAll(Collection<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Collection arrayList = new ArrayList();
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, INSTANCE.resolveMany((String) it.next()));
        }
        return CollectionsKt.toSet((List) arrayList);
    }

    public final String contactIndexJson() throws IOException {
        if (!getReady()) {
            return null;
        }
        JSONArray arr = new JSONArray();
        Cursor cursorQuery = query("SELECT username, conRemark, nickname, alias FROM rcontact WHERE (type & 1) != 0 AND verifyFlag = 0 AND username NOT LIKE 'gh_%' AND username NOT LIKE '%@chatroom' AND username NOT LIKE '%@openim' AND username NOT IN ('filehelper','weixin','fmessage','medianote','floatbottle','qmessage','qqmail','tmessage','newsapp')", new Object[0]);
        if (cursorQuery == null) {
            return null;
        }
        Cursor cursor = cursorQuery;
        try {
            Cursor cursor2 = cursor;
            while (cursor2.moveToNext()) {
                JSONArray jSONArrayPut = new JSONArray().put(cursor2.getString(0));
                String string = cursor2.getString(1);
                String str = "";
                if (string == null) {
                    string = "";
                }
                JSONArray jSONArrayPut2 = jSONArrayPut.put(string);
                String string2 = cursor2.getString(2);
                if (string2 == null) {
                    string2 = "";
                }
                JSONArray jSONArrayPut3 = jSONArrayPut2.put(string2);
                String string3 = cursor2.getString(3);
                if (string3 != null) {
                    str = string3;
                }
                arr.put(jSONArrayPut3.put(str));
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
            return arr.toString();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(cursor, th);
                throw th2;
            }
        }
    }

    public final String render(int type, String content) {
        List<String> groupValues;
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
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
                MatchResult matchResultFind$default = com.qq.xposedtest.KtShim.Regexes.find$default(TITLE_REGEX, content, 0, 2, null);
                if (matchResultFind$default != null && (groupValues = matchResultFind$default.getGroupValues()) != null && (str = groupValues.get(1)) != null) {
                    String str2 = "[链接/引用] " + StringsKt.take(str, 60);
                    if (str2 != null) {
                        return str2;
                    }
                }
                return "[链接/文件]";
            case 50:
                return "[通话]";
            case 10000:
            case 10002:
                return "[系统] " + StringsKt.take(HTML_TAG_REGEX.replace(content, ""), 60);
            default:
                return "[消息]";
        }
    }

    /* JADX INFO: compiled from: WechatData.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatData$Row;", "", "isSend", "", "type", "", "content", "", "ts", "", "msgId", "<init>", "(ZILjava/lang/String;JJ)V", "()Z", "getType", "()I", "getContent", "()Ljava/lang/String;", "getTs", "()J", "getMsgId", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Row {
        private final String content;
        private final boolean isSend;
        private final long msgId;
        private final long ts;
        private final int type;

        public Row(boolean isSend, int type, String content, long ts, long msgId) {
            Intrinsics.checkNotNullParameter(content, "content");
            this.isSend = isSend;
            this.type = type;
            this.content = content;
            this.ts = ts;
            this.msgId = msgId;
        }

        public final String getContent() {
            return this.content;
        }

        public final long getMsgId() {
            return this.msgId;
        }

        public final long getTs() {
            return this.ts;
        }

        public final int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: isSend, reason: from getter */
        public final boolean getIsSend() {
            return this.isSend;
        }
    }

    public final List<Row> rows(String sql, Object... args) throws IOException {
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(args, "args");
        ArrayList out = new ArrayList();
        Cursor cursorQuery = query(sql, Arrays.copyOf(args, args.length));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                while (cursor2.moveToNext()) {
                    boolean z = cursor2.getInt(0) != 0;
                    int i = cursor2.getInt(1);
                    String string = cursor2.getString(2);
                    if (string == null) {
                        string = "";
                    }
                    out.add(new Row(z, i, string, cursor2.getLong(3), cursor2.getLong(4)));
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
        return out;
    }

    public final String renderRow(int type, String content, long msgId) throws IOException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(content, "content");
        switch (type) {
            case 3:
                String strKnown = ImageText.INSTANCE.known(msgId);
                return (strKnown == null || (string = new StringBuilder().append("[图片：").append(strKnown).append("]").toString()) == null) ? "[图片]" : string;
            case 34:
                String strKnown2 = VoiceText.INSTANCE.known(msgId);
                return (strKnown2 == null || (string2 = new StringBuilder().append("[语音] ").append(strKnown2).toString()) == null) ? "[语音]" : string2;
            default:
                return render(type, content);
        }
    }

    public final Triple<String, Long, Integer> history(String talker, boolean group, Long since, int firstRead, int newCap, int overlap) throws IOException {
        Iterable iterableRows;
        Long l;
        Intrinsics.checkNotNullParameter(talker, "talker");
        if (since == null || since.longValue() <= 0) {
            iterableRows = rows("SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=? ORDER BY createTime DESC LIMIT " + firstRead, talker);
        } else {
            iterableRows = CollectionsKt.plus((Collection) rows("SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=? AND createTime>? ORDER BY createTime DESC LIMIT " + newCap, talker, since), (Iterable) rows("SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=? AND createTime<=? ORDER BY createTime DESC LIMIT " + overlap, talker, since));
        }
        List list = CollectionsKt.sortedWith(iterableRows, new Comparator() { // from class: com.qq.xposedtest.wechat.WechatData$history$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((WechatData.Row) t).getTs()), Long.valueOf(((WechatData.Row) t2).getTs()));
            }
        });
        String str = format$default(this, list, group, since, "—— 以下是记忆之后的新消息 ——", false, 16, null);
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Long lValueOf = Long.valueOf(((Row) it.next()).getTs());
            while (it.hasNext()) {
                Long lValueOf2 = Long.valueOf(((Row) it.next()).getTs());
                if (lValueOf.compareTo(lValueOf2) < 0) {
                    lValueOf = lValueOf2;
                }
            }
            l = lValueOf;
        } else {
            l = null;
        }
        Long l2 = l;
        return new Triple<>(str, Long.valueOf(l2 != null ? l2.longValue() : 0L), Integer.valueOf(list.size()));
    }

    public final Pair<String, Integer> recent(String talker, boolean group, long from, int cap, int min) throws IOException {
        Intrinsics.checkNotNullParameter(talker, "talker");
        List<Row> listRows = rows("SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=? AND createTime>? ORDER BY createTime DESC LIMIT " + cap, talker, Long.valueOf(from));
        if (listRows.size() < min) {
            listRows = rows("SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=? ORDER BY createTime DESC LIMIT " + min, talker);
        }
        List listSortedWith = CollectionsKt.sortedWith(listRows, new Comparator() { // from class: com.qq.xposedtest.wechat.WechatData$recent$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((WechatData.Row) t).getTs()), Long.valueOf(((WechatData.Row) t2).getTs()));
            }
        });
        return TuplesKt.to(format$default(this, listSortedWith, group, null, null, false, 16, null), Integer.valueOf(listSortedWith.size()));
    }

    static /* synthetic */ String format$default(WechatData wechatData, List list, boolean z, Long l, String str, boolean z2, int i, Object obj) {
        if ((i & 16) != 0) {
            z2 = false;
        }
        return wechatData.format(list, z, l, str, z2);
    }

    private final String format(List<Row> list, final boolean group, Long markSince, final String marker, boolean withYear) {
        Object next;
        final DateTimeFormatter fmt = withYear ? MSG_FMT_YEAR : MSG_FMT_SHORT;
        Long firstNew = null;
        if (markSince != null && markSince.longValue() > 0) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((Row) next).getTs() > markSince.longValue()));
            Row row = (Row) next;
            if (row != null) {
                firstNew = Long.valueOf(row.getTs());
            }
        }
        final Long _firstNew = firstNew;
        return com.qq.xposedtest.KtShim.Collections.joinToString$default(list, "\n", null, null, 0, null, new Function1() { // from class: com.qq.xposedtest.wechat.WechatData$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WechatData.format$lambda$37(group, _firstNew, marker, fmt, (WechatData.Row) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x004f A[PHI: r1
  0x004f: PHI (r1v3 java.lang.String) = (r1v2 java.lang.String), (r1v4 java.lang.String) binds: [B:7:0x0026, B:9:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    public static final CharSequence format$lambda$37(boolean $group, Long $firstNew, String $marker, DateTimeFormatter $fmt, Row r) {
        String who;
        Intrinsics.checkNotNullParameter(r, "r");
        String content = r.getContent();
        if (r.getIsSend()) {
            who = "我";
        } else if ($group) {
            MatchResult matchResultFind$default = com.qq.xposedtest.KtShim.Regexes.find$default(GROUP_PREFIX_REGEX, content, 0, 2, null);
            if (matchResultFind$default != null) {
                String strSubstring = content.substring(matchResultFind$default.getRange().getLast() + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                content = strSubstring;
                who = INSTANCE.displayName(matchResultFind$default.getGroupValues().get(1));
                if (who == null) {
                    who = "某群成员";
                }
            } else {
                who = "某群成员";
            }
        } else {
            who = "对方";
        }
        String mark = ($firstNew == null || r.getTs() != $firstNew.longValue() || $marker == null) ? "" : $marker + "\n";
        String tsStr = Instant.ofEpochMilli(r.getTs()).atZone(ZONE).format($fmt);
        String _rendered;
        try {
            _rendered = INSTANCE.renderRow(r.getType(), content, r.getMsgId());
        } catch (IOException _e) {
            _rendered = content;
        }
        return mark + tsStr + " " + who + ": " + StringsKt.take(com.qq.xposedtest.KtShim.Strings.replace$default(_rendered, '\n', ' ', false, 4, (Object) null), 300);
    }

    public final Triple<String, Long, Integer> batchAfter(String talker, boolean group, long after, int limit) throws IOException {
        Intrinsics.checkNotNullParameter(talker, "talker");
        List<Row> listRows = rows("SELECT isSend, type, content, createTime, msgId FROM message WHERE talker=? AND createTime>? AND type!=10000 ORDER BY createTime ASC LIMIT " + limit, talker, Long.valueOf(after));
        String str = format(listRows, group, null, null, true);
        Row row = (Row) CollectionsKt.lastOrNull((List) listRows);
        return new Triple<>(str, Long.valueOf(row != null ? row.getTs() : after), Integer.valueOf(listRows.size()));
    }

    public final Pair<Integer, Long> sizeAfter(String talker, long after) throws IOException {
        Intrinsics.checkNotNullParameter(talker, "talker");
        Cursor cursorQuery = query("SELECT count(*), sum(CASE WHEN type=1 THEN length(content) ELSE 12 END) FROM message WHERE talker=? AND createTime>? AND type!=10000", talker, Long.valueOf(after));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    Pair<Integer, Long> pair = TuplesKt.to(Integer.valueOf(cursor2.getInt(0)), Long.valueOf(cursor2.getLong(1)));
                    CloseableKt.closeFinally(cursor, null);
                    return pair;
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
        return TuplesKt.to(0, 0L);
    }

    public final int countBetween(String talker, long from, long to) throws IOException {
        Intrinsics.checkNotNullParameter(talker, "talker");
        Cursor cursorQuery = query("SELECT count(*) FROM message WHERE talker=? AND createTime>? AND createTime<=? AND type!=10000", talker, Long.valueOf(from), Long.valueOf(to));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    int i = cursor2.getInt(0);
                    CloseableKt.closeFinally(cursor, null);
                    return i;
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
        return 0;
    }

    public final int countSince(String talker, long since) throws IOException {
        Intrinsics.checkNotNullParameter(talker, "talker");
        Cursor cursorQuery = query("SELECT count(*) FROM message WHERE talker=? AND createTime>? AND type!=10000", talker, Long.valueOf(since));
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    int i = cursor2.getInt(0);
                    CloseableKt.closeFinally(cursor, null);
                    return i;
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
        return 0;
    }

    public final ConcurrentHashMap<String, String> getReplyStage() {
        return replyStage;
    }

    private final File getLogFile() {
        return new File(getDir(), "replies.jsonl");
    }

    public final void appendReplyLog(JSONObject j) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(j, "j");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            synchronized (wechatData) {
                File logFile = wechatData.getLogFile();
                com.qq.xposedtest.KtShim.Files.appendText$default(logFile, j + "\n", null, 2, null);
                if (logFile.length() > 3000000) {
                    com.qq.xposedtest.KtShim.Files.writeText$default(logFile, com.qq.xposedtest.KtShim.Collections.joinToString$default(CollectionsKt.takeLast(com.qq.xposedtest.KtShim.Files.readLines$default(logFile, null, 1, null), 3000), "\n", null, "\n", 0, null, null, 58, null), null, 2, null);
                }
                Unit unit = Unit.INSTANCE;
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));

        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            XposedBridge.log("[hxd_data] 写回复记录失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final List<JSONObject> readReplyLog(final String wxid, int limit) {
        Object objM3559constructorimpl = null;
        List lines$default;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatData wechatData = this;
            File logFile = wechatData.getLogFile();
            if (!logFile.exists()) {
                return CollectionsKt.emptyList();
            }
            synchronized (wechatData) {
                lines$default = com.qq.xposedtest.KtShim.Files.readLines$default(logFile, null, 1, null);
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(SequencesKt.toList(SequencesKt.take(SequencesKt.filter(SequencesKt.mapNotNull(CollectionsKt.asSequence(CollectionsKt.asReversed(lines$default)), new Function1() { // from class: com.qq.xposedtest.wechat.WechatData$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WechatData.readReplyLog$lambda$48$lambda$46(WechatData.this, (String) obj);
                }
            }), new Function1() { // from class: com.qq.xposedtest.wechat.WechatData$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(WechatData.readReplyLog$lambda$48$lambda$47(wxid, (JSONObject) obj));
                }
            }), limit)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            return new ArrayList();
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = listEmptyList;
        }
        return (List) objM3559constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject readReplyLog$lambda$48$lambda$46(WechatData $this_runCatching, String it) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(new JSONObject(it));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));

        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = null;
        }
        return (JSONObject) objM3559constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean readReplyLog$lambda$48$lambda$47(String $wxid, JSONObject it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return $wxid == null || Intrinsics.areEqual(it.optString("wxid"), $wxid);
    }

    /* JADX INFO: compiled from: WechatData.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatData$Memory;", "", "text", "", "lastMsgTime", "", "updatedAt", "deep", "", "deepPending", "<init>", "(Ljava/lang/String;JJZZ)V", "getText", "()Ljava/lang/String;", "getLastMsgTime", "()J", "getUpdatedAt", "getDeep", "()Z", "getDeepPending", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Memory {
        private final boolean deep;
        private final boolean deepPending;
        private final long lastMsgTime;
        private final String text;
        private final long updatedAt;

        public Memory(String text, long lastMsgTime, long updatedAt, boolean deep, boolean deepPending) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.lastMsgTime = lastMsgTime;
            this.updatedAt = updatedAt;
            this.deep = deep;
            this.deepPending = deepPending;
        }

        public final boolean getDeep() {
            return this.deep;
        }

        public final boolean getDeepPending() {
            return this.deepPending;
        }

        public final long getLastMsgTime() {
            return this.lastMsgTime;
        }

        public final String getText() {
            return this.text;
        }

        public final long getUpdatedAt() {
            return this.updatedAt;
        }
    }

    private final File file(String wxid) {
        return new File(getDir(), SAFE_FILENAME_REGEX.replace(wxid, "_") + ".json");
    }

    public final boolean hasMemory(String wxid) {
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        return file(wxid).exists();
    }

    public final Memory loadMemory(String wxid) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            File file = file(wxid);
            if (!file.exists()) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(com.qq.xposedtest.KtShim.Files.readText$default(file, null, 1, null));
            String strOptString = jSONObject.optString("memory");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(new Memory(strOptString, jSONObject.optLong("lastMsgTime"), jSONObject.optLong("updatedAt"), jSONObject.optBoolean("deep"), jSONObject.optBoolean("deepPending")));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));

        }
        return (Memory) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }

    public static /* synthetic */ void saveMemory$default(WechatData wechatData, String str, String str2, String str3, long j, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 16) != 0) {
            bool = null;
        }
        if ((i & 32) != 0) {
            bool2 = null;
        }
        wechatData.saveMemory(str, str2, str3, j, bool, bool2);
    }

    public final void saveMemory(String wxid, String name, String text, long lastMsgTime, Boolean deep, Boolean deepPending) {
        Object objM3559constructorimpl = null;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            Memory memoryLoadMemory = wechatData.loadMemory(wxid);
            try {
                JSONObject jSONObjectPut = new JSONObject().put("wxid", wxid).put("name", name).put("memory", text).put("lastMsgTime", lastMsgTime).put("updatedAt", System.currentTimeMillis());
                boolean zBooleanValue2 = false;
                if (deep != null) {
                    zBooleanValue = deep.booleanValue();
                } else {
                    Boolean boolValueOf = memoryLoadMemory != null ? Boolean.valueOf(memoryLoadMemory.getDeep()) : null;
                    zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : false;
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("deep", zBooleanValue);
                if (deepPending != null) {
                    zBooleanValue2 = deepPending.booleanValue();
                } else {
                    Boolean boolValueOf2 = memoryLoadMemory != null ? Boolean.valueOf(memoryLoadMemory.getDeepPending()) : null;
                    if (boolValueOf2 != null) {
                        zBooleanValue2 = boolValueOf2.booleanValue();
                    }
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("deepPending", zBooleanValue2);
                File file = wechatData.file(wxid);
                String string = jSONObjectPut3.toString(2);
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                com.qq.xposedtest.KtShim.Files.writeText$default(file, string, null, 2, null);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable ignored) {}
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            XposedBridge.log("[hxd_data] 写记忆失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final boolean deleteMemory(String wxid) {
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        return file(wxid).delete();
    }

    public final void editMemory(String wxid, String name, String text) {
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(text, "text");
        Memory memoryLoadMemory = loadMemory(wxid);
        saveMemory$default(this, wxid, name, text, memoryLoadMemory != null ? memoryLoadMemory.getLastMsgTime() : System.currentTimeMillis(), null, null, 48, null);
    }

    /* JADX INFO: compiled from: WechatData.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatData$DiscussEntry;", "", "isUser", "", "text", "", "at", "", "<init>", "(ZLjava/lang/String;J)V", "()Z", "getText", "()Ljava/lang/String;", "getAt", "()J", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DiscussEntry {
        private final long at;
        private final boolean isUser;
        private final String text;

        public static /* synthetic */ DiscussEntry copy$default(DiscussEntry discussEntry, boolean z, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                z = discussEntry.isUser;
            }
            if ((i & 2) != 0) {
                str = discussEntry.text;
            }
            if ((i & 4) != 0) {
                j = discussEntry.at;
            }
            return discussEntry.copy(z, str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean component1() {
            return this.isUser;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.text;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long component3() {
            return this.at;
        }

        public final DiscussEntry copy(boolean isUser, String text, long at) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new DiscussEntry(isUser, text, at);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscussEntry)) {
                return false;
            }
            DiscussEntry discussEntry = (DiscussEntry) other;
            return this.isUser == discussEntry.isUser && Intrinsics.areEqual(this.text, discussEntry.text) && this.at == discussEntry.at;
        }

        public int hashCode() {
            return (((Boolean.hashCode(this.isUser) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.at);
        }

        public String toString() {
            return "DiscussEntry(isUser=" + this.isUser + ", text=" + this.text + ", at=" + this.at + ")";
        }

        public DiscussEntry(boolean isUser, String text, long at) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.isUser = isUser;
            this.text = text;
            this.at = at;
        }

        public final long getAt() {
            return this.at;
        }

        public final String getText() {
            return this.text;
        }

        public final boolean isUser() {
            return this.isUser;
        }
    }

    private final File discussFile(String wxid) {
        return new File(getDir(), "discuss_" + SAFE_FILENAME_REGEX.replace(wxid, "_") + ".json");
    }

    public final List<DiscussEntry> loadDiscuss(String wxid) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            File fileDiscussFile = discussFile(wxid);
            if (!fileDiscussFile.exists()) {
                return new ArrayList();
            }
            JSONArray jSONArray = new JSONArray(com.qq.xposedtest.KtShim.Files.readText$default(fileDiscussFile, null, 1, null));
            ArrayList arrayList = new ArrayList(jSONArray.length());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("text", "");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        arrayList.add(new DiscussEntry(jSONObjectOptJSONObject.optBoolean("u", false), strOptString, jSONObjectOptJSONObject.optLong("at", 0L)));
                    }
                }
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(arrayList);
            if (com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl) != null) {
                objM3559constructorimpl = new ArrayList();
            }
            return (List) objM3559constructorimpl;
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            return new ArrayList();
        }
    }

    public final void saveDiscuss(String wxid, List<DiscussEntry> entries) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        Intrinsics.checkNotNullParameter(entries, "entries");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatData wechatData = this;
            JSONArray jSONArray = new JSONArray();
            for (DiscussEntry discussEntry : CollectionsKt.takeLast(entries, 60)) {
                jSONArray.put(new JSONObject().put("u", discussEntry.isUser()).put("text", discussEntry.getText()).put("at", discussEntry.getAt()));
            }
            File fileDiscussFile = wechatData.discussFile(wxid);
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            com.qq.xposedtest.KtShim.Files.writeText$default(fileDiscussFile, string, null, 2, null);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));

        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            XposedBridge.log("[hxd_data] 写讨论记录失败: " + thM3562exceptionOrNullimpl);
        }
    }

    public final void clearDiscuss(String wxid) {
        Intrinsics.checkNotNullParameter(wxid, "wxid");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(discussFile(wxid).delete()));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }
}
