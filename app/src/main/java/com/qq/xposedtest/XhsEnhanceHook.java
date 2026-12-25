package com.qq.xposedtest;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindClass;
import org.luckypray.dexkit.query.FindMethod;
import org.luckypray.dexkit.query.matchers.ClassMatcher;
import org.luckypray.dexkit.query.matchers.FieldMatcher;
import org.luckypray.dexkit.query.matchers.FieldsMatcher;
import org.luckypray.dexkit.query.matchers.MethodMatcher;
import org.luckypray.dexkit.result.ClassData;
import org.luckypray.dexkit.result.ClassDataList;
import org.luckypray.dexkit.result.MethodData;
import org.luckypray.dexkit.result.MethodDataList;

/* JADX INFO: compiled from: XhsEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u000e\u0010+\u001a\u00020)2\u0006\u0010,\u001a\u00020-J\u0016\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u0002002\u0006\u0010,\u001a\u00020-J\u0010\u00101\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00102\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00103\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00104\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u00105\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\b\u00106\u001a\u00020)H\u0002J\u0010\u00107\u001a\u00020\u00052\u0006\u00108\u001a\u00020\u0005H\u0002J\u0010\u00109\u001a\u00020\u00052\u0006\u0010:\u001a\u00020\u0005H\u0002J\u0010\u0010;\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J*\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00182\n\u0010=\u001a\u0006\u0012\u0002\b\u00030\u00182\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0002J\u0010\u0010?\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010@\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0012\u0010A\u001a\u00020\u00072\b\u0010B\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010C\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010D\u001a\u00020)2\u0006\u0010,\u001a\u00020-H\u0002J\u0010\u0010E\u001a\u00020)2\u0006\u0010F\u001a\u00020GH\u0002J\u0018\u0010H\u001a\u00020)2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u0005H\u0002J\u0014\u0010L\u001a\u0004\u0018\u00010J2\b\u0010M\u001a\u0004\u0018\u00010NH\u0002J\u001e\u0010O\u001a\u0004\u0018\u00010%2\n\u0010P\u001a\u0006\u0012\u0002\b\u00030Q2\u0006\u0010R\u001a\u00020\u0005H\u0002J \u0010S\u001a\u00020)2\u0006\u0010T\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u00052\u0006\u0010U\u001a\u00020\u0007H\u0002J\"\u0010V\u001a\u00020)2\u0006\u0010T\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u00052\b\u0010U\u001a\u0004\u0018\u00010\u0001H\u0002J\u001a\u0010W\u001a\u0004\u0018\u00010\u00052\u0006\u0010T\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020%0$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00070'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"Lcom/qq/xposedtest/XhsEnhanceHook;", "", "<init>", "()V", "TAG", "", "ENABLE_NO_WATERMARK_SAVE", "", "ENABLE_CLEAN_SHARE_LINK", "ENABLE_COMMENT_AND_BLUEWORD_CLEAN", "ENABLE_BLOCK_SCREENSHOT_PROMPT", "ENABLE_FREE_TEXT_COPY", "CLS_MEDIA_SAVE_CONFIG_OLD", "CLS_MEDIA_SAVE_CONFIG_ARCH", "CLS_NOTE_FEED", "CLS_SAVE_IMAGE_PROXY", "CLS_SHARE_SPI_PROXY", "CLS_SCREENSHOT_SPI", "CLS_SCREENSHOT_OBSERVER", "CLS_HASHTAG", "CLS_COMMENT_TOP_SEARCH", "CLS_COMMENT_ADAPTER_1", "CLS_COMMENT_ADAPTER_2", "NOTE_CONTENT_VIEW_CLASSES", "", "BLOCKED_NOTE_HASHTAG_TYPES", "", "TRACKING_QUERY_KEYS", "XHS_URL_REGEX", "Lkotlin/text/Regex;", "COPY_TAG_KEY", "", "directInstalled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "dexKitInstalled", "fieldCache", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/reflect/Field;", "cleaningClip", "Ljava/lang/ThreadLocal;", "logI", "", "msg", "installDirectHooks", "cl", "Ljava/lang/ClassLoader;", "installDexKitHooks", "bridge", "Lorg/luckypray/dexkit/DexKitBridge;", "hookMediaSaveConfigOld", "hookMediaSaveConfigArch", "hookNoteFeedMediaSaveConfig", "hookSaveImageProxy", "hookShareSpiProxy", "hookClipboardClean", "cleanTrackingParamsInText", "input", "cleanSingleUrl", "url", "hookNoteFeedHashTags", "filterHashTags", "list", "blockedTypes", "hookCommentTopSearch", "hookCommentAdapters", "isUnwantedCommentListItem", "item", "hookBlockScreenshot", "hookFreeTextCopy", "attachLongClickCopyToTextViews", "view", "Landroid/view/View;", "showFreeCopyDialog", "act", "Landroid/app/Activity;", "text", "findActivity", "ctx", "Landroid/content/Context;", "findFieldCached", "clazz", "Ljava/lang/Class;", "name", "setBoolFieldSafe", "obj", "value", "setObjectFieldSafe", "getStringFieldSafe", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XhsEnhanceHook {
    /* private */ static final String CLS_COMMENT_ADAPTER_1 = "com.xingin.comment.consumer.list.CommentListAdapter";
    /* private */ static final String CLS_COMMENT_ADAPTER_2 = "com.xingin.commentpanel.panel.comment.list.CommentListAdapter";
    /* private */ static final String CLS_COMMENT_TOP_SEARCH = "com.xingin.entities.comment.CommentTopSearchEntity";
    /* private */ static final String CLS_HASHTAG = "com.xingin.entities.HashTagListBean$HashTag";
    /* private */ static final String CLS_MEDIA_SAVE_CONFIG_ARCH = "com.xingin.arch.model.note.config.MediaSaveConfig";
    /* private */ static final String CLS_MEDIA_SAVE_CONFIG_OLD = "com.xingin.entities.MediaSaveConfig";
    /* private */ static final String CLS_NOTE_FEED = "com.xingin.entities.notedetail.NoteFeed";
    /* private */ static final String CLS_SAVE_IMAGE_PROXY = "com.xingin.image.SaveImageProxyImpl";
    /* private */ static final String CLS_SCREENSHOT_OBSERVER = "com.xingin.sharesdk.share.screenshot.ActivityScreenshotObserver";
    /* private */ static final String CLS_SCREENSHOT_SPI = "com.xingin.sharesdk.spi.ScreenShotSpiProxyImpl";
    /* private */ static final String CLS_SHARE_SPI_PROXY = "com.xingin.sharesdk.spi.ShareSpiProxyImpl";
    /* private */ static final boolean ENABLE_BLOCK_SCREENSHOT_PROMPT = true;
    /* private */ static final boolean ENABLE_CLEAN_SHARE_LINK = true;
    /* private */ static final boolean ENABLE_COMMENT_AND_BLUEWORD_CLEAN = true;
    /* private */ static final boolean ENABLE_FREE_TEXT_COPY = true;
    /* private */ static final boolean ENABLE_NO_WATERMARK_SAVE = true;
    /* private */ static final String TAG = "XhsEnhanceHook";
    public static final XhsEnhanceHook INSTANCE = new XhsEnhanceHook();
    /* private */ static final List<String> NOTE_CONTENT_VIEW_CLASSES = CollectionsKt.listOf(new String[]{"com.xingin.matrix.comment.content.item.content.NoteContentComponentItemView", "com.xingin.comment.consumer.list.itembinder.header.notetext.CommentHeaderWithNoteTextView", "com.xingin.matrix.detail.item.video.content.VideoNoteContentView"});
    /* private */ static final Set<String> BLOCKED_NOTE_HASHTAG_TYPES = SetsKt.setOf(new String[]{"search", "search_word", "搜索高亮", "buyable_goods"});
    /* private */ static final Set<String> TRACKING_QUERY_KEYS = SetsKt.setOf(new String[]{"appuid", "shareredid", "share_id", "xhsshare", "apptime", "author_share", "share_from_user_hidden", "share_from_user", "share_from_user_id", "share_from_user_name", "share_from_user_type", "exsource", "share_channel"});
    /* private */ static final Regex XHS_URL_REGEX = new Regex("https?://[^\\s\"'<>]*xiaohongshu\\.com[^\\s\"'<>]*", RegexOption.IGNORE_CASE);
    /* private */ static final int COPY_TAG_KEY = 1594503681;
    /* private */ static final AtomicBoolean directInstalled = new AtomicBoolean(false);
    /* private */ static final AtomicBoolean dexKitInstalled = new AtomicBoolean(false);
    /* private */ static final ConcurrentHashMap<String, Field> fieldCache = new ConcurrentHashMap<>();
    /* private */ static final ThreadLocal<Boolean> cleaningClip = new ThreadLocal<>();

    /* private */ XhsEnhanceHook() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("XhsEnhanceHook", msg);
        XposedBridge.log("[XhsEnhanceHook] " + msg);
    }

    public final void installDirectHooks(ClassLoader cl) {
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (directInstalled.compareAndSet(false, true)) {
            logI("Installing direct hooks...");
            hookMediaSaveConfigOld(cl);
            hookMediaSaveConfigArch(cl);
            hookNoteFeedMediaSaveConfig(cl);
            hookSaveImageProxy(cl);
            hookShareSpiProxy(cl);
            hookClipboardClean();
            hookNoteFeedHashTags(cl);
            hookCommentTopSearch(cl);
            hookCommentAdapters(cl);
            hookBlockScreenshot(cl);
            hookFreeTextCopy(cl);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0375 A[Catch: all -> 0x0423, TryCatch #0 {all -> 0x0423, blocks: (B:90:0x0338, B:92:0x033e, B:93:0x0353, B:95:0x0359, B:97:0x0369, B:100:0x0375, B:102:0x0381, B:103:0x03bf, B:105:0x03cf, B:109:0x041a), top: B:175:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0442  */
    /* JADX WARN: Code duplicated, block: B:127:0x049a A[Catch: all -> 0x056f, TryCatch #9 {all -> 0x056f, blocks: (B:124:0x045d, B:125:0x0494, B:127:0x049a, B:129:0x04b7, B:134:0x04d8, B:136:0x04e0, B:147:0x0507, B:132:0x04cf), top: B:193:0x045d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x04b7 A[Catch: all -> 0x056f, TryCatch #9 {all -> 0x056f, blocks: (B:124:0x045d, B:125:0x0494, B:127:0x049a, B:129:0x04b7, B:134:0x04d8, B:136:0x04e0, B:147:0x0507, B:132:0x04cf), top: B:193:0x045d }] */
    /* JADX WARN: Code duplicated, block: B:132:0x04cf A[Catch: all -> 0x056f, LOOP:6: B:128:0x04b5->B:132:0x04cf, LOOP_END, TryCatch #9 {all -> 0x056f, blocks: (B:124:0x045d, B:125:0x0494, B:127:0x049a, B:129:0x04b7, B:134:0x04d8, B:136:0x04e0, B:147:0x0507, B:132:0x04cf), top: B:193:0x045d }] */
    /* JADX WARN: Code duplicated, block: B:136:0x04e0 A[Catch: all -> 0x056f, LOOP:7: B:136:0x04e0->B:141:0x04fb, LOOP_START, PHI: r1 r14 r15
  0x04e0: PHI (r1v33 int) = (r1v18 int), (r1v35 int) binds: [B:135:0x04de, B:141:0x04fb] A[DONT_GENERATE, DONT_INLINE]
  0x04e0: PHI (r14v8 int) = (r14v6 int), (r14v9 int) binds: [B:135:0x04de, B:141:0x04fb] A[DONT_GENERATE, DONT_INLINE]
  0x04e0: PHI (r15v9 int) = (r15v6 int), (r15v13 int) binds: [B:135:0x04de, B:141:0x04fb] A[DONT_GENERATE, DONT_INLINE], TryCatch #9 {all -> 0x056f, blocks: (B:124:0x045d, B:125:0x0494, B:127:0x049a, B:129:0x04b7, B:134:0x04d8, B:136:0x04e0, B:147:0x0507, B:132:0x04cf), top: B:193:0x045d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x04f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x04fb A[LOOP:7: B:136:0x04e0->B:141:0x04fb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:146:0x0505 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0582  */
    /* JADX WARN: Code duplicated, block: B:165:0x05db A[Catch: all -> 0x062a, LOOP:8: B:163:0x05d5->B:165:0x05db, LOOP_END, TryCatch #5 {all -> 0x062a, blocks: (B:162:0x059e, B:163:0x05d5, B:165:0x05db, B:166:0x0622), top: B:185:0x059e }] */
    /* JADX WARN: Code duplicated, block: B:172:0x063b  */
    /* JADX WARN: Code duplicated, block: B:217:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x040a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x036f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x0558 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x04d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x04cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x04f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x04fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0137  */
    /* JADX WARN: Code duplicated, block: B:47:0x0192 A[Catch: all -> 0x0247, TryCatch #3 {all -> 0x0247, blocks: (B:45:0x018c, B:47:0x0192, B:48:0x01a7, B:50:0x01ad, B:52:0x01bd, B:54:0x01c3, B:56:0x01d3, B:72:0x0240), top: B:181:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:50:0x01ad A[Catch: all -> 0x0247, TryCatch #3 {all -> 0x0247, blocks: (B:45:0x018c, B:47:0x0192, B:48:0x01a7, B:50:0x01ad, B:52:0x01bd, B:54:0x01c3, B:56:0x01d3, B:72:0x0240), top: B:181:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:52:0x01bd A[Catch: all -> 0x0247, TryCatch #3 {all -> 0x0247, blocks: (B:45:0x018c, B:47:0x0192, B:48:0x01a7, B:50:0x01ad, B:52:0x01bd, B:54:0x01c3, B:56:0x01d3, B:72:0x0240), top: B:181:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:54:0x01c3 A[Catch: all -> 0x0247, TryCatch #3 {all -> 0x0247, blocks: (B:45:0x018c, B:47:0x0192, B:48:0x01a7, B:50:0x01ad, B:52:0x01bd, B:54:0x01c3, B:56:0x01d3, B:72:0x0240), top: B:181:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0260  */
    /* JADX WARN: Code duplicated, block: B:92:0x033e A[Catch: all -> 0x0423, TryCatch #0 {all -> 0x0423, blocks: (B:90:0x0338, B:92:0x033e, B:93:0x0353, B:95:0x0359, B:97:0x0369, B:100:0x0375, B:102:0x0381, B:103:0x03bf, B:105:0x03cf, B:109:0x041a), top: B:175:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0359 A[Catch: all -> 0x0423, TryCatch #0 {all -> 0x0423, blocks: (B:90:0x0338, B:92:0x033e, B:93:0x0353, B:95:0x0359, B:97:0x0369, B:100:0x0375, B:102:0x0381, B:103:0x03bf, B:105:0x03cf, B:109:0x041a), top: B:175:0x0338 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0369 A[Catch: all -> 0x0423, TryCatch #0 {all -> 0x0423, blocks: (B:90:0x0338, B:92:0x033e, B:93:0x0353, B:95:0x0359, B:97:0x0369, B:100:0x0375, B:102:0x0381, B:103:0x03bf, B:105:0x03cf, B:109:0x041a), top: B:175:0x0338 }] */
    public final void installDexKitHooks(DexKitBridge bridge, ClassLoader cl) {
        int i;
        long start = 0L;
        Object objM3559constructorimpl = null;
        Throwable thM3562exceptionOrNullimpl;
        Object objM3559constructorimpl2 = null;
        Throwable thM3562exceptionOrNullimpl2;
        String str;
        Object objM3559constructorimpl3 = null;
        Throwable thM3562exceptionOrNullimpl3;
        String str2;
        Object objM3559constructorimpl4 = null;
        Throwable thM3562exceptionOrNullimpl4;
        Object objM3559constructorimpl5 = null;
        Throwable thM3562exceptionOrNullimpl5;
        XhsEnhanceHook xhsEnhanceHook = this;
        Iterator it;
        MethodDataList methodDataListFindMethod;
        Iterator it2;
        Class<?>[] parameterTypes;
        int length;
        int i2;
        int i3;
        int i4;
        int length2;
        int i5;
        int i6 = -1;
        int i7;
        int i8;
        XhsEnhanceHook xhsEnhanceHook2;
        int hookedCount;
        ClassDataList classDataListFindClass;
        Iterator it3;
        Class<?> classData;
        Iterator it4;
        Method method;
        ClassDataList classDataList = null;
        Iterator it5 = null;
        XhsEnhanceHook xhsEnhanceHook3;
        int hookedCount2;
        ClassDataList classDataListFindClass2;
        Iterator it6;
        ClassData classData2;
        Class<?> classData3;
        Iterator it7;
        Method method2;
        ClassDataList classDataList2;
        Iterator it8;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(cl, "cl");
        int i9 = 1;
        if (dexKitInstalled.compareAndSet(false, true)) {
            long start2 = System.currentTimeMillis();
            int hookedCount3 = 0;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XhsEnhanceHook xhsEnhanceHook4 = this;
                i = 0;
                try {
                    FindMethod findMethod = new FindMethod();
                    MethodMatcher methodMatcher = new MethodMatcher();
                    start = start2;
                    try {
                        methodMatcher.usingStrings("disableAiWaterMark is ");
                        String name = Bitmap.class.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        methodMatcher.returnType(name, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                        findMethod.matcher(methodMatcher);
                        MethodDataList methodDataListFindMethod2 = bridge.findMethod(findMethod);
                        Iterator it9 = methodDataListFindMethod2.iterator();
                        Intrinsics.checkNotNullExpressionValue(it9, "iterator(...)");
                        while (it9.hasNext()) {
                            Object next = it9.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            Method methodInstance = ((MethodData) next).getMethodInstance(cl);
                            Class<?>[] parameterTypes2 = methodInstance.getParameterTypes();
                            try {
                                if (parameterTypes2.length >= 2 && Intrinsics.areEqual(parameterTypes2[parameterTypes2.length - 1], Boolean.TYPE) && Intrinsics.areEqual(parameterTypes2[parameterTypes2.length - 2], Boolean.TYPE)) {
                                    final int _i6_cap_1 = i6; final XhsEnhanceHook _xhs_cap_1 = xhsEnhanceHook;
                                    XposedBridge.hookMethod(methodInstance, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$1$1
                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            Object[] args = param.args;
                                            if (args == null) {
                                                return;
                                            }
                                            args[args.length - 2] = true;
                                            args[args.length - 1] = true;
                                        }
                                    });
                                    hookedCount3++;
                                    xhsEnhanceHook4.logI("Hooked ImageWatermarkCompose: " + methodInstance.getDeclaringClass().getName() + "." + methodInstance.getName());
                                }
                            } catch (Throwable th) {
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                                if (thM3562exceptionOrNullimpl != null) {
                                    Log.w("XhsEnhanceHook", "ImageWatermarkCompose hook failed: " + thM3562exceptionOrNullimpl.getMessage());
                                }
                                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                xhsEnhanceHook3 = this;
                                FindClass findClass = new FindClass();
                                ClassMatcher classMatcher = new ClassMatcher();
                                hookedCount2 = hookedCount3;
                                try {
                                    String[] strArr = new String[i9];
                                    strArr[i] = "LivePhotoSaveMarkBean(datas=";
                                    classMatcher.usingStrings(strArr);
                                    findClass.matcher(classMatcher);
                                    classDataListFindClass2 = bridge.findClass(findClass);
                                    it6 = classDataListFindClass2.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                                    hookedCount3 = hookedCount2;
                                    while (it6.hasNext()) {
                                        try {
                                            Object next2 = it6.next();
                                            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                                            classData2 = (ClassData) next2;
                                            classData3 = classData2.getInstance(cl);
                                            it7 = ArrayIteratorKt.iterator(classData3.getDeclaredMethods());
                                            while (it7.hasNext()) {
                                                method2 = (Method) it7.next();
                                                if (Modifier.isStatic(method2.getModifiers())) {
                                                    classDataList2 = classDataListFindClass2;
                                                    it8 = it6;
                                                } else if (method2.getParameterCount() == 0) {
                                                    classDataList2 = classDataListFindClass2;
                                                    it8 = it6;
                                                    if (List.class.isAssignableFrom(method2.getReturnType())) {
                                                        final int _i6_cap_2 = i6; final XhsEnhanceHook _xhs_cap_2 = xhsEnhanceHook;
                                                        XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$3$1
                                                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                                Intrinsics.checkNotNullParameter(param, "param");
                                                                param.setResult(CollectionsKt.emptyList());
                                                            }
                                                        });
                                                        hookedCount3++;
                                                        try {
                                                            ClassData classData4 = classData2;
                                                            try {
                                                                xhsEnhanceHook3.logI("Hooked LivePhotoMarkList: " + classData3.getName() + "." + method2.getName());
                                                                classDataListFindClass2 = classDataList2;
                                                                classData2 = classData4;
                                                                it6 = it8;
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
                                                                if (thM3562exceptionOrNullimpl2 != null) {
                                                                    Log.w("XhsEnhanceHook", "LivePhotoMarkList hook failed: " + thM3562exceptionOrNullimpl2.getMessage());
                                                                }
                                                                Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                xhsEnhanceHook2 = this;
                                                                FindClass findClass2 = new FindClass();
                                                                ClassMatcher classMatcher2 = new ClassMatcher();
                                                                FieldsMatcher fieldsMatcher = new FieldsMatcher();
                                                                hookedCount = hookedCount3;
                                                                FieldMatcher fieldMatcher = new FieldMatcher();
                                                                fieldMatcher.name("disable", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                Class cls = Boolean.TYPE;
                                                                Intrinsics.checkNotNull(cls);
                                                                String name2 = cls.getName();
                                                                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                                                                fieldMatcher.type(name2, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                fieldsMatcher.add(fieldMatcher);
                                                                FieldMatcher fieldMatcher2 = new FieldMatcher();
                                                                str = ")";
                                                                try {
                                                                    fieldMatcher2.name("downloadUrl", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                    String name3 = String.class.getName();
                                                                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                                                                    fieldMatcher2.type(name3, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                    fieldsMatcher.add(fieldMatcher2);
                                                                    FieldMatcher fieldMatcher3 = new FieldMatcher();
                                                                    fieldMatcher3.name("status", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                    Class cls2 = Integer.TYPE;
                                                                    Intrinsics.checkNotNull(cls2);
                                                                    String name4 = cls2.getName();
                                                                    Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                                                                    fieldMatcher3.type(name4, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                    fieldsMatcher.add(fieldMatcher3);
                                                                    FieldMatcher fieldMatcher4 = new FieldMatcher();
                                                                    fieldMatcher4.name("noteId", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                    String name5 = String.class.getName();
                                                                    Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                                                                    fieldMatcher4.type(name5, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                                                    fieldsMatcher.add(fieldMatcher4);
                                                                    classMatcher2.fields(fieldsMatcher);
                                                                    findClass2.matcher(classMatcher2);
                                                                    classDataListFindClass = bridge.findClass(findClass2);
                                                                    it3 = classDataListFindClass.iterator();
                                                                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                                                                    hookedCount3 = hookedCount;
                                                                    while (it3.hasNext()) {
                                                                        try {
                                                                            Object next3 = it3.next();
                                                                            Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                                                                            classData = ((ClassData) next3).getInstance(cl);
                                                                            it4 = ArrayIteratorKt.iterator(classData.getDeclaredMethods());
                                                                            while (it4.hasNext()) {
                                                                                method = (Method) it4.next();
                                                                                if (!Modifier.isStatic(method.getModifiers())) {
                                                                                    classDataList = classDataListFindClass;
                                                                                    it5 = it3;
                                                                                } else if (method.getParameterCount() != 0) {
                                                                                    classDataList = classDataListFindClass;
                                                                                    it5 = it3;
                                                                                } else if (Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                                                                                    final int _i6_cap_3 = i6; final XhsEnhanceHook _xhs_cap_3 = xhsEnhanceHook;
                                                                                    XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$1
                                                                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                                                            Intrinsics.checkNotNullParameter(param, "param");
                                                                                            param.setResult(false);
                                                                                        }
                                                                                    });
                                                                                    hookedCount3++;
                                                                                    xhsEnhanceHook2.logI("Hooked VideoSaveResp.disable: " + classData.getName() + "." + method.getName());
                                                                                } else {
                                                                                    classDataList = classDataListFindClass;
                                                                                    it5 = it3;
                                                                                    if (Intrinsics.areEqual(method.getReturnType(), Integer.TYPE)) {
                                                                                        final int _i6_cap_4 = i6; final XhsEnhanceHook _xhs_cap_4 = xhsEnhanceHook;
                                                                                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$2
                                                                                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                                                                Intrinsics.checkNotNullParameter(param, "param");
                                                                                                param.setResult(2);
                                                                                            }
                                                                                        });
                                                                                        hookedCount3++;
                                                                                        xhsEnhanceHook2.logI("Hooked VideoSaveResp.status: " + classData.getName() + "." + method.getName());
                                                                                        classDataListFindClass = classDataList;
                                                                                        it3 = it5;
                                                                                    }
                                                                                }
                                                                                classDataListFindClass = classDataList;
                                                                                it3 = it5;
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                        }
                                                                    }
                                                                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    hookedCount3 = hookedCount;
                                                                    Result.Companion companion7 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                                                    thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                                                                    if (thM3562exceptionOrNullimpl3 != null) {
                                                                        Log.w("XhsEnhanceHook", "VideoSaveResp hook failed: " + thM3562exceptionOrNullimpl3.getMessage());
                                                                    }
                                                                    Result.Companion companion8 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                    final XhsEnhanceHook xhsEnhanceHook5 = this;
                                                                    FindMethod findMethod2 = new FindMethod();
                                                                    MethodMatcher methodMatcher2 = new MethodMatcher();
                                                                    String[] strArr2 = new String[2];
                                                                    strArr2[i] = "/xhs_";
                                                                    strArr2[1] = ".mp4";
                                                                    methodMatcher2.usingStrings(strArr2);
                                                                    findMethod2.matcher(methodMatcher2);
                                                                    methodDataListFindMethod = bridge.findMethod(findMethod2);
                                                                    it2 = methodDataListFindMethod.iterator();
                                                                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                                                    while (it2.hasNext()) {
                                                                        Object next4 = it2.next();
                                                                        Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                                                                        Method methodInstance2 = ((MethodData) next4).getMethodInstance(cl);
                                                                        parameterTypes = methodInstance2.getParameterTypes();
                                                                        Intrinsics.checkNotNull(parameterTypes);
                                                                        length = parameterTypes.length;
                                                                        i2 = i;
                                                                        while (true) {
                                                                            if (i2 >= length) {
                                                                                i3 = i;
                                                                                break;
                                                                            }
                                                                            i8 = i2;
                                                                            if (Intrinsics.areEqual(parameterTypes[i2].getName(), "com.xingin.entities.notedetail.NoteFeed")) {
                                                                                i3 = 1;
                                                                                break;
                                                                            } else {
                                                                                i2 = i8 + 1;
                                                                            }
                                                                        }
                                                                        i4 = -1;
                                                                        length2 = parameterTypes.length - 1;
                                                                        if (length2 >= 0) {
                                                                            while (true) {
                                                                                i7 = length2;
                                                                                length2 += i4;
                                                                                i5 = i3;
                                                                                if (Intrinsics.areEqual(parameterTypes[i7], Boolean.TYPE)) {
                                                                                    i6 = i7;
                                                                                    break;
                                                                                } else if (length2 >= 0) {
                                                                                    i3 = i5;
                                                                                    i4 = -1;
                                                                                }
                                                                            }
                                                                            if (i5 != 0) {
                                                                            }
                                                                        } else {
                                                                            i5 = i3;
                                                                        }
                                                                        i6 = -1;
                                                                        if (i5 != 0) {
                                                                        }
                                                                    }
                                                                    str2 = str;
                                                                    objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                                                    thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                                                                    if (thM3562exceptionOrNullimpl4 != null) {
                                                                        Log.w("XhsEnhanceHook", "VideoDownloadNoWatermark hook failed: " + thM3562exceptionOrNullimpl4.getMessage());
                                                                    }
                                                                    Result.Companion companion9 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                    xhsEnhanceHook = this;
                                                                    FindMethod findMethod3 = new FindMethod();
                                                                    MethodMatcher methodMatcher3 = new MethodMatcher();
                                                                    String[] strArr3 = new String[2];
                                                                    strArr3[i] = "&shareRedId=";
                                                                    strArr3[1] = "&appuid=";
                                                                    methodMatcher3.usingStrings(strArr3);
                                                                    findMethod3.matcher(methodMatcher3);
                                                                    it = bridge.findMethod(findMethod3).iterator();
                                                                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                                                    while (it.hasNext()) {
                                                                        Object next5 = it.next();
                                                                        Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
                                                                        Method methodInstance3 = ((MethodData) next5).getMethodInstance(cl);
                                                                        final int _i6_cap_5 = i6; final XhsEnhanceHook _xhs_cap_5 = xhsEnhanceHook;
                                                                        XposedBridge.hookMethod(methodInstance3, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$9$1
                                                                            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                                                Intrinsics.checkNotNullParameter(param, "param");
                                                                                Object result = param.getResult();
                                                                                String res = result instanceof String ? (String) result : null;
                                                                                if (res == null) {
                                                                                    return;
                                                                                }
                                                                                String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(res);
                                                                                if (!Intrinsics.areEqual(cleaned, res)) {
                                                                                    param.setResult(cleaned);
                                                                                }
                                                                            }
                                                                        });
                                                                        hookedCount3++;
                                                                        xhsEnhanceHook.logI("Hooked ShareUrlBuilder: " + methodInstance3.getDeclaringClass().getName() + "." + methodInstance3.getName());
                                                                    }
                                                                    objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                                                    thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                                                                    if (thM3562exceptionOrNullimpl5 != null) {
                                                                        Log.w("XhsEnhanceHook", "ShareUrlBuilder hook failed: " + thM3562exceptionOrNullimpl5.getMessage());
                                                                    }
                                                                    logI("DexKit enhance hooks done in " + (System.currentTimeMillis() - start) + "ms (hooked=" + hookedCount3 + str2);
                                                                }
                                                                thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                                                                if (thM3562exceptionOrNullimpl3 != null) {
                                                                    Log.w("XhsEnhanceHook", "VideoSaveResp hook failed: " + thM3562exceptionOrNullimpl3.getMessage());
                                                                }
                                                                Result.Companion companion10 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                final XhsEnhanceHook xhsEnhanceHook6 = this;
                                                                FindMethod findMethod4 = new FindMethod();
                                                                MethodMatcher methodMatcher4 = new MethodMatcher();
                                                                String[] strArr4 = new String[2];
                                                                strArr4[i] = "/xhs_";
                                                                strArr4[1] = ".mp4";
                                                                methodMatcher4.usingStrings(strArr4);
                                                                findMethod4.matcher(methodMatcher4);
                                                                methodDataListFindMethod = bridge.findMethod(findMethod4);
                                                                it2 = methodDataListFindMethod.iterator();
                                                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                                                while (it2.hasNext()) {
                                                                    Object next6 = it2.next();
                                                                    Intrinsics.checkNotNullExpressionValue(next6, "next(...)");
                                                                    Method methodInstance4 = ((MethodData) next6).getMethodInstance(cl);
                                                                    parameterTypes = methodInstance4.getParameterTypes();
                                                                    Intrinsics.checkNotNull(parameterTypes);
                                                                    length = parameterTypes.length;
                                                                    i2 = i;
                                                                    while (true) {
                                                                        if (i2 >= length) {
                                                                            i3 = i;
                                                                            break;
                                                                        }
                                                                        i8 = i2;
                                                                        if (Intrinsics.areEqual(parameterTypes[i2].getName(), "com.xingin.entities.notedetail.NoteFeed")) {
                                                                            i3 = 1;
                                                                            break;
                                                                        } else {
                                                                            i2 = i8 + 1;
                                                                        }
                                                                    }
                                                                    i4 = -1;
                                                                    length2 = parameterTypes.length - 1;
                                                                    if (length2 >= 0) {
                                                                        while (true) {
                                                                            i7 = length2;
                                                                            length2 += i4;
                                                                            i5 = i3;
                                                                            if (Intrinsics.areEqual(parameterTypes[i7], Boolean.TYPE)) {
                                                                                i6 = i7;
                                                                                break;
                                                                            } else if (length2 >= 0) {
                                                                                i3 = i5;
                                                                                i4 = -1;
                                                                            }
                                                                        }
                                                                        if (i5 != 0) {
                                                                        }
                                                                    } else {
                                                                        i5 = i3;
                                                                    }
                                                                    i6 = -1;
                                                                    if (i5 != 0) {
                                                                    }
                                                                }
                                                                str2 = str;
                                                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                                                thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                                                                if (thM3562exceptionOrNullimpl4 != null) {
                                                                    Log.w("XhsEnhanceHook", "VideoDownloadNoWatermark hook failed: " + thM3562exceptionOrNullimpl4.getMessage());
                                                                }
                                                                Result.Companion companion11 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                                                xhsEnhanceHook = this;
                                                                FindMethod findMethod5 = new FindMethod();
                                                                MethodMatcher methodMatcher5 = new MethodMatcher();
                                                                String[] strArr5 = new String[2];
                                                                strArr5[i] = "&shareRedId=";
                                                                strArr5[1] = "&appuid=";
                                                                methodMatcher5.usingStrings(strArr5);
                                                                findMethod5.matcher(methodMatcher5);
                                                                it = bridge.findMethod(findMethod5).iterator();
                                                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                                                while (it.hasNext()) {
                                                                    Object next7 = it.next();
                                                                    Intrinsics.checkNotNullExpressionValue(next7, "next(...)");
                                                                    Method methodInstance5 = ((MethodData) next7).getMethodInstance(cl);
                                                                    final int _i6_cap_6 = i6; final XhsEnhanceHook _xhs_cap_6 = xhsEnhanceHook;
                                                                    XposedBridge.hookMethod(methodInstance5, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$9$1
                                                                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                                            Intrinsics.checkNotNullParameter(param, "param");
                                                                            Object result = param.getResult();
                                                                            String res = result instanceof String ? (String) result : null;
                                                                            if (res == null) {
                                                                                return;
                                                                            }
                                                                            String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(res);
                                                                            if (!Intrinsics.areEqual(cleaned, res)) {
                                                                                param.setResult(cleaned);
                                                                            }
                                                                        }
                                                                    });
                                                                    hookedCount3++;
                                                                    xhsEnhanceHook.logI("Hooked ShareUrlBuilder: " + methodInstance5.getDeclaringClass().getName() + "." + methodInstance5.getName());
                                                                }
                                                                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                                                thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                                                                if (thM3562exceptionOrNullimpl5 != null) {
                                                                    Log.w("XhsEnhanceHook", "ShareUrlBuilder hook failed: " + thM3562exceptionOrNullimpl5.getMessage());
                                                                }
                                                                logI("DexKit enhance hooks done in " + (System.currentTimeMillis() - start) + "ms (hooked=" + hookedCount3 + str2);
                                                            }
                                                        } catch (Throwable ignored) {}
                                                    }
                                                } else {
                                                    classDataList2 = classDataListFindClass2;
                                                    it8 = it6;
                                                }
                                                classDataListFindClass2 = classDataList2;
                                                it6 = it8;
                                            }
                                        } catch (Throwable ignored) {}
                                    }
                                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th7) {
                                    th = th7;
                                    hookedCount3 = hookedCount2;
                                }
                                thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
                                if (thM3562exceptionOrNullimpl2 != null) {
                                    Log.w("XhsEnhanceHook", "LivePhotoMarkList hook failed: " + thM3562exceptionOrNullimpl2.getMessage());
                                }
                                Result.Companion companion12 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                xhsEnhanceHook2 = this;
                                FindClass findClass3 = new FindClass();
                                ClassMatcher classMatcher3 = new ClassMatcher();
                                FieldsMatcher fieldsMatcher2 = new FieldsMatcher();
                                hookedCount = hookedCount3;
                                try {
                                    FieldMatcher fieldMatcher5 = new FieldMatcher();
                                    fieldMatcher5.name("disable", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    Class cls3 = Boolean.TYPE;
                                    Intrinsics.checkNotNull(cls3);
                                    String name6 = cls3.getName();
                                    Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                                    fieldMatcher5.type(name6, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    fieldsMatcher2.add(fieldMatcher5);
                                    FieldMatcher fieldMatcher6 = new FieldMatcher();
                                    str = ")";
                                    fieldMatcher6.name("downloadUrl", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    String name7 = String.class.getName();
                                    Intrinsics.checkNotNullExpressionValue(name7, "getName(...)");
                                    fieldMatcher6.type(name7, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    fieldsMatcher2.add(fieldMatcher6);
                                    FieldMatcher fieldMatcher7 = new FieldMatcher();
                                    fieldMatcher7.name("status", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    Class cls4 = Integer.TYPE;
                                    Intrinsics.checkNotNull(cls4);
                                    String name8 = cls4.getName();
                                    Intrinsics.checkNotNullExpressionValue(name8, "getName(...)");
                                    fieldMatcher7.type(name8, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    fieldsMatcher2.add(fieldMatcher7);
                                    FieldMatcher fieldMatcher8 = new FieldMatcher();
                                    fieldMatcher8.name("noteId", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    String name9 = String.class.getName();
                                    Intrinsics.checkNotNullExpressionValue(name9, "getName(...)");
                                    fieldMatcher8.type(name9, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                                    fieldsMatcher2.add(fieldMatcher8);
                                    classMatcher3.fields(fieldsMatcher2);
                                    findClass3.matcher(classMatcher3);
                                    classDataListFindClass = bridge.findClass(findClass3);
                                    it3 = classDataListFindClass.iterator();
                                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                                    hookedCount3 = hookedCount;
                                    while (it3.hasNext()) {
                                        Object next8 = it3.next();
                                        Intrinsics.checkNotNullExpressionValue(next8, "next(...)");
                                        classData = ((ClassData) next8).getInstance(cl);
                                        it4 = ArrayIteratorKt.iterator(classData.getDeclaredMethods());
                                        while (it4.hasNext()) {
                                            method = (Method) it4.next();
                                            if (!Modifier.isStatic(method.getModifiers())) {
                                                classDataList = classDataListFindClass;
                                                it5 = it3;
                                            } else if (method.getParameterCount() != 0) {
                                                classDataList = classDataListFindClass;
                                                it5 = it3;
                                            } else if (Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                                                final int _i6_cap_7 = i6; final XhsEnhanceHook _xhs_cap_7 = xhsEnhanceHook;
                                                XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$1
                                                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                        Intrinsics.checkNotNullParameter(param, "param");
                                                        param.setResult(false);
                                                    }
                                                });
                                                hookedCount3++;
                                                xhsEnhanceHook2.logI("Hooked VideoSaveResp.disable: " + classData.getName() + "." + method.getName());
                                            } else {
                                                classDataList = classDataListFindClass;
                                                it5 = it3;
                                                if (Intrinsics.areEqual(method.getReturnType(), Integer.TYPE)) {
                                                    final int _i6_cap_8 = i6; final XhsEnhanceHook _xhs_cap_8 = xhsEnhanceHook;
                                                    XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$2
                                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                                            Intrinsics.checkNotNullParameter(param, "param");
                                                            param.setResult(2);
                                                        }
                                                    });
                                                    hookedCount3++;
                                                    xhsEnhanceHook2.logI("Hooked VideoSaveResp.status: " + classData.getName() + "." + method.getName());
                                                    classDataListFindClass = classDataList;
                                                    it3 = it5;
                                                }
                                            }
                                            classDataListFindClass = classDataList;
                                            it3 = it5;
                                        }
                                    }
                                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th8) {
                                    th = th8;
                                    str = ")";
                                }
                                thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                                if (thM3562exceptionOrNullimpl3 != null) {
                                    Log.w("XhsEnhanceHook", "VideoSaveResp hook failed: " + thM3562exceptionOrNullimpl3.getMessage());
                                }
                                Result.Companion companion13 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                final XhsEnhanceHook xhsEnhanceHook7 = this;
                                FindMethod findMethod6 = new FindMethod();
                                MethodMatcher methodMatcher6 = new MethodMatcher();
                                String[] strArr6 = new String[2];
                                strArr6[i] = "/xhs_";
                                strArr6[1] = ".mp4";
                                methodMatcher6.usingStrings(strArr6);
                                findMethod6.matcher(methodMatcher6);
                                methodDataListFindMethod = bridge.findMethod(findMethod6);
                                it2 = methodDataListFindMethod.iterator();
                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                while (it2.hasNext()) {
                                    Object next9 = it2.next();
                                    Intrinsics.checkNotNullExpressionValue(next9, "next(...)");
                                    Method methodInstance6 = ((MethodData) next9).getMethodInstance(cl);
                                    parameterTypes = methodInstance6.getParameterTypes();
                                    Intrinsics.checkNotNull(parameterTypes);
                                    length = parameterTypes.length;
                                    i2 = i;
                                    while (true) {
                                        if (i2 >= length) {
                                            i3 = i;
                                            break;
                                        }
                                        i8 = i2;
                                        if (Intrinsics.areEqual(parameterTypes[i2].getName(), "com.xingin.entities.notedetail.NoteFeed")) {
                                            i3 = 1;
                                            break;
                                        } else {
                                            i2 = i8 + 1;
                                        }
                                    }
                                    i4 = -1;
                                    length2 = parameterTypes.length - 1;
                                    if (length2 >= 0) {
                                        while (true) {
                                            i7 = length2;
                                            length2 += i4;
                                            i5 = i3;
                                            if (Intrinsics.areEqual(parameterTypes[i7], Boolean.TYPE)) {
                                                i6 = i7;
                                                break;
                                            } else if (length2 >= 0) {
                                                i3 = i5;
                                                i4 = -1;
                                            }
                                        }
                                        if (i5 != 0) {
                                        }
                                    } else {
                                        i5 = i3;
                                    }
                                    i6 = -1;
                                    if (i5 != 0) {
                                    }
                                }
                                str2 = str;
                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                                if (thM3562exceptionOrNullimpl4 != null) {
                                    Log.w("XhsEnhanceHook", "VideoDownloadNoWatermark hook failed: " + thM3562exceptionOrNullimpl4.getMessage());
                                }
                                Result.Companion companion14 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                xhsEnhanceHook = this;
                                FindMethod findMethod7 = new FindMethod();
                                MethodMatcher methodMatcher7 = new MethodMatcher();
                                String[] strArr7 = new String[2];
                                strArr7[i] = "&shareRedId=";
                                strArr7[1] = "&appuid=";
                                methodMatcher7.usingStrings(strArr7);
                                findMethod7.matcher(methodMatcher7);
                                it = bridge.findMethod(findMethod7).iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    Object next10 = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next10, "next(...)");
                                    Method methodInstance7 = ((MethodData) next10).getMethodInstance(cl);
                                    final int _i6_cap_9 = i6; final XhsEnhanceHook _xhs_cap_9 = xhsEnhanceHook;
                                    XposedBridge.hookMethod(methodInstance7, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$9$1
                                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            Object result = param.getResult();
                                            String res = result instanceof String ? (String) result : null;
                                            if (res == null) {
                                                return;
                                            }
                                            String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(res);
                                            if (!Intrinsics.areEqual(cleaned, res)) {
                                                param.setResult(cleaned);
                                            }
                                        }
                                    });
                                    hookedCount3++;
                                    xhsEnhanceHook.logI("Hooked ShareUrlBuilder: " + methodInstance7.getDeclaringClass().getName() + "." + methodInstance7.getName());
                                }
                                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                                if (thM3562exceptionOrNullimpl5 != null) {
                                    Log.w("XhsEnhanceHook", "ShareUrlBuilder hook failed: " + thM3562exceptionOrNullimpl5.getMessage());
                                }
                                logI("DexKit enhance hooks done in " + (System.currentTimeMillis() - start) + "ms (hooked=" + hookedCount3 + str2);
                            }
                        }
                        objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th9) {
                        Throwable th = th9;
                    }
                } catch (Throwable th10) {
                    Throwable th = th10;
                    i9 = 1;
                    start = start2;
                    Result.Companion companion15 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                    thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
                    if (thM3562exceptionOrNullimpl != null) {
                        Log.w("XhsEnhanceHook", "ImageWatermarkCompose hook failed: " + thM3562exceptionOrNullimpl.getMessage());
                    }
                    Result.Companion companion16 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    xhsEnhanceHook3 = this;
                    FindClass findClass4 = new FindClass();
                    ClassMatcher classMatcher4 = new ClassMatcher();
                    hookedCount2 = hookedCount3;
                    String[] strArr8 = new String[i9];
                    strArr8[i] = "LivePhotoSaveMarkBean(datas=";
                    classMatcher4.usingStrings(strArr8);
                    findClass4.matcher(classMatcher4);
                    classDataListFindClass2 = bridge.findClass(findClass4);
                    it6 = classDataListFindClass2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                    hookedCount3 = hookedCount2;
                    while (it6.hasNext()) {
                        Object next11 = it6.next();
                        Intrinsics.checkNotNullExpressionValue(next11, "next(...)");
                        classData2 = (ClassData) next11;
                        classData3 = classData2.getInstance(cl);
                        it7 = ArrayIteratorKt.iterator(classData3.getDeclaredMethods());
                        while (it7.hasNext()) {
                            method2 = (Method) it7.next();
                            if (Modifier.isStatic(method2.getModifiers())) {
                                classDataList2 = classDataListFindClass2;
                                it8 = it6;
                            } else if (method2.getParameterCount() == 0) {
                                classDataList2 = classDataListFindClass2;
                                it8 = it6;
                                if (List.class.isAssignableFrom(method2.getReturnType())) {
                                    final int _i6_cap_10 = i6; final XhsEnhanceHook _xhs_cap_10 = xhsEnhanceHook;
                                    XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$3$1
                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            param.setResult(CollectionsKt.emptyList());
                                        }
                                    });
                                    hookedCount3++;
                                    ClassData classData5 = classData2;
                                    xhsEnhanceHook3.logI("Hooked LivePhotoMarkList: " + classData3.getName() + "." + method2.getName());
                                    classDataListFindClass2 = classDataList2;
                                    classData2 = classData5;
                                    it6 = it8;
                                }
                            } else {
                                classDataList2 = classDataListFindClass2;
                                it8 = it6;
                            }
                            classDataListFindClass2 = classDataList2;
                            it6 = it8;
                        }
                    }
                    objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
                    if (thM3562exceptionOrNullimpl2 != null) {
                        Log.w("XhsEnhanceHook", "LivePhotoMarkList hook failed: " + thM3562exceptionOrNullimpl2.getMessage());
                    }
                    Result.Companion companion17 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    xhsEnhanceHook2 = this;
                    FindClass findClass5 = new FindClass();
                    ClassMatcher classMatcher5 = new ClassMatcher();
                    FieldsMatcher fieldsMatcher3 = new FieldsMatcher();
                    hookedCount = hookedCount3;
                    FieldMatcher fieldMatcher9 = new FieldMatcher();
                    fieldMatcher9.name("disable", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    Class cls5 = Boolean.TYPE;
                    Intrinsics.checkNotNull(cls5);
                    String name10 = cls5.getName();
                    Intrinsics.checkNotNullExpressionValue(name10, "getName(...)");
                    fieldMatcher9.type(name10, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    fieldsMatcher3.add(fieldMatcher9);
                    FieldMatcher fieldMatcher10 = new FieldMatcher();
                    str = ")";
                    fieldMatcher10.name("downloadUrl", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    String name11 = String.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name11, "getName(...)");
                    fieldMatcher10.type(name11, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    fieldsMatcher3.add(fieldMatcher10);
                    FieldMatcher fieldMatcher11 = new FieldMatcher();
                    fieldMatcher11.name("status", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    Class cls6 = Integer.TYPE;
                    Intrinsics.checkNotNull(cls6);
                    String name12 = cls6.getName();
                    Intrinsics.checkNotNullExpressionValue(name12, "getName(...)");
                    fieldMatcher11.type(name12, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    fieldsMatcher3.add(fieldMatcher11);
                    FieldMatcher fieldMatcher12 = new FieldMatcher();
                    fieldMatcher12.name("noteId", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    String name13 = String.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name13, "getName(...)");
                    fieldMatcher12.type(name13, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                    fieldsMatcher3.add(fieldMatcher12);
                    classMatcher5.fields(fieldsMatcher3);
                    findClass5.matcher(classMatcher5);
                    classDataListFindClass = bridge.findClass(findClass5);
                    it3 = classDataListFindClass.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    hookedCount3 = hookedCount;
                    while (it3.hasNext()) {
                        Object next12 = it3.next();
                        Intrinsics.checkNotNullExpressionValue(next12, "next(...)");
                        classData = ((ClassData) next12).getInstance(cl);
                        it4 = ArrayIteratorKt.iterator(classData.getDeclaredMethods());
                        while (it4.hasNext()) {
                            method = (Method) it4.next();
                            if (!Modifier.isStatic(method.getModifiers())) {
                                classDataList = classDataListFindClass;
                                it5 = it3;
                            } else if (method.getParameterCount() != 0) {
                                classDataList = classDataListFindClass;
                                it5 = it3;
                            } else if (Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                                final int _i6_cap_11 = i6; final XhsEnhanceHook _xhs_cap_11 = xhsEnhanceHook;
                                XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$1
                                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        param.setResult(false);
                                    }
                                });
                                hookedCount3++;
                                xhsEnhanceHook2.logI("Hooked VideoSaveResp.disable: " + classData.getName() + "." + method.getName());
                            } else {
                                classDataList = classDataListFindClass;
                                it5 = it3;
                                if (Intrinsics.areEqual(method.getReturnType(), Integer.TYPE)) {
                                    final int _i6_cap_12 = i6; final XhsEnhanceHook _xhs_cap_12 = xhsEnhanceHook;
                                    XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$2
                                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            param.setResult(2);
                                        }
                                    });
                                    hookedCount3++;
                                    xhsEnhanceHook2.logI("Hooked VideoSaveResp.status: " + classData.getName() + "." + method.getName());
                                    classDataListFindClass = classDataList;
                                    it3 = it5;
                                }
                            }
                            classDataListFindClass = classDataList;
                            it3 = it5;
                        }
                    }
                    objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
                    if (thM3562exceptionOrNullimpl3 != null) {
                        Log.w("XhsEnhanceHook", "VideoSaveResp hook failed: " + thM3562exceptionOrNullimpl3.getMessage());
                    }
                    Result.Companion companion18 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    final XhsEnhanceHook xhsEnhanceHook8 = this;
                    FindMethod findMethod8 = new FindMethod();
                    MethodMatcher methodMatcher8 = new MethodMatcher();
                    String[] strArr9 = new String[2];
                    strArr9[i] = "/xhs_";
                    strArr9[1] = ".mp4";
                    methodMatcher8.usingStrings(strArr9);
                    findMethod8.matcher(methodMatcher8);
                    methodDataListFindMethod = bridge.findMethod(findMethod8);
                    it2 = methodDataListFindMethod.iterator();
                    Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                    while (it2.hasNext()) {
                        Object next13 = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next13, "next(...)");
                        Method methodInstance8 = ((MethodData) next13).getMethodInstance(cl);
                        parameterTypes = methodInstance8.getParameterTypes();
                        Intrinsics.checkNotNull(parameterTypes);
                        length = parameterTypes.length;
                        i2 = i;
                        while (true) {
                            if (i2 >= length) {
                                i3 = i;
                                break;
                            }
                            i8 = i2;
                            if (Intrinsics.areEqual(parameterTypes[i2].getName(), "com.xingin.entities.notedetail.NoteFeed")) {
                                i3 = 1;
                                break;
                            } else {
                                i2 = i8 + 1;
                            }
                        }
                        i4 = -1;
                        length2 = parameterTypes.length - 1;
                        if (length2 >= 0) {
                            while (true) {
                                i7 = length2;
                                length2 += i4;
                                i5 = i3;
                                if (Intrinsics.areEqual(parameterTypes[i7], Boolean.TYPE)) {
                                    i6 = i7;
                                    break;
                                } else if (length2 >= 0) {
                                    i3 = i5;
                                    i4 = -1;
                                }
                            }
                            if (i5 != 0) {
                            }
                        } else {
                            i5 = i3;
                        }
                        i6 = -1;
                        if (i5 != 0) {
                        }
                    }
                    str2 = str;
                    objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                    if (thM3562exceptionOrNullimpl4 != null) {
                        Log.w("XhsEnhanceHook", "VideoDownloadNoWatermark hook failed: " + thM3562exceptionOrNullimpl4.getMessage());
                    }
                    Result.Companion companion19 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    xhsEnhanceHook = this;
                    FindMethod findMethod9 = new FindMethod();
                    MethodMatcher methodMatcher9 = new MethodMatcher();
                    String[] strArr10 = new String[2];
                    strArr10[i] = "&shareRedId=";
                    strArr10[1] = "&appuid=";
                    methodMatcher9.usingStrings(strArr10);
                    findMethod9.matcher(methodMatcher9);
                    it = bridge.findMethod(findMethod9).iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        Object next14 = it.next();
                        Intrinsics.checkNotNullExpressionValue(next14, "next(...)");
                        Method methodInstance9 = ((MethodData) next14).getMethodInstance(cl);
                        final int _i6_cap_13 = i6; final XhsEnhanceHook _xhs_cap_13 = xhsEnhanceHook;
                        XposedBridge.hookMethod(methodInstance9, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$9$1
                            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                Object result = param.getResult();
                                String res = result instanceof String ? (String) result : null;
                                if (res == null) {
                                    return;
                                }
                                String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(res);
                                if (!Intrinsics.areEqual(cleaned, res)) {
                                    param.setResult(cleaned);
                                }
                            }
                        });
                        hookedCount3++;
                        xhsEnhanceHook.logI("Hooked ShareUrlBuilder: " + methodInstance9.getDeclaringClass().getName() + "." + methodInstance9.getName());
                    }
                    objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                    thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                    if (thM3562exceptionOrNullimpl5 != null) {
                        Log.w("XhsEnhanceHook", "ShareUrlBuilder hook failed: " + thM3562exceptionOrNullimpl5.getMessage());
                    }
                    logI("DexKit enhance hooks done in " + (System.currentTimeMillis() - start) + "ms (hooked=" + hookedCount3 + str2);
                }
            } catch (Throwable th11) {
                Throwable th = th11;
                i = 0;
            }
            thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.w("XhsEnhanceHook", "ImageWatermarkCompose hook failed: " + thM3562exceptionOrNullimpl.getMessage());
            }
            try {
                Result.Companion companion110 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                xhsEnhanceHook3 = this;
                FindClass findClass6 = new FindClass();
                ClassMatcher classMatcher6 = new ClassMatcher();
                hookedCount2 = hookedCount3;
                String[] strArr11 = new String[i9];
                strArr11[i] = "LivePhotoSaveMarkBean(datas=";
                classMatcher6.usingStrings(strArr11);
                findClass6.matcher(classMatcher6);
                classDataListFindClass2 = bridge.findClass(findClass6);
                it6 = classDataListFindClass2.iterator();
                Intrinsics.checkNotNullExpressionValue(it6, "iterator(...)");
                hookedCount3 = hookedCount2;
                while (it6.hasNext()) {
                    Object next15 = it6.next();
                    Intrinsics.checkNotNullExpressionValue(next15, "next(...)");
                    classData2 = (ClassData) next15;
                    classData3 = classData2.getInstance(cl);
                    it7 = ArrayIteratorKt.iterator(classData3.getDeclaredMethods());
                    while (it7.hasNext()) {
                        method2 = (Method) it7.next();
                        if (Modifier.isStatic(method2.getModifiers())) {
                            classDataList2 = classDataListFindClass2;
                            it8 = it6;
                        } else if (method2.getParameterCount() == 0) {
                            classDataList2 = classDataListFindClass2;
                            it8 = it6;
                            if (List.class.isAssignableFrom(method2.getReturnType())) {
                                final int _i6_cap_14 = i6; final XhsEnhanceHook _xhs_cap_14 = xhsEnhanceHook;
                                XposedBridge.hookMethod(method2, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$3$1
                                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        param.setResult(CollectionsKt.emptyList());
                                    }
                                });
                                hookedCount3++;
                                ClassData classData6 = classData2;
                                xhsEnhanceHook3.logI("Hooked LivePhotoMarkList: " + classData3.getName() + "." + method2.getName());
                                classDataListFindClass2 = classDataList2;
                                classData2 = classData6;
                                it6 = it8;
                            }
                        } else {
                            classDataList2 = classDataListFindClass2;
                            it8 = it6;
                        }
                        classDataListFindClass2 = classDataList2;
                        it6 = it8;
                    }
                }
                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable ignored) {}
            thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
            if (thM3562exceptionOrNullimpl2 != null) {
                Log.w("XhsEnhanceHook", "LivePhotoMarkList hook failed: " + thM3562exceptionOrNullimpl2.getMessage());
            }
            try {
                Result.Companion companion111 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                xhsEnhanceHook2 = this;
                FindClass findClass7 = new FindClass();
                ClassMatcher classMatcher7 = new ClassMatcher();
                FieldsMatcher fieldsMatcher4 = new FieldsMatcher();
                hookedCount = hookedCount3;
                FieldMatcher fieldMatcher13 = new FieldMatcher();
                fieldMatcher13.name("disable", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                Class cls7 = Boolean.TYPE;
                Intrinsics.checkNotNull(cls7);
                String name14 = cls7.getName();
                Intrinsics.checkNotNullExpressionValue(name14, "getName(...)");
                fieldMatcher13.type(name14, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                fieldsMatcher4.add(fieldMatcher13);
                FieldMatcher fieldMatcher14 = new FieldMatcher();
                str = ")";
                fieldMatcher14.name("downloadUrl", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                String name15 = String.class.getName();
                Intrinsics.checkNotNullExpressionValue(name15, "getName(...)");
                fieldMatcher14.type(name15, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                fieldsMatcher4.add(fieldMatcher14);
                FieldMatcher fieldMatcher15 = new FieldMatcher();
                fieldMatcher15.name("status", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                Class cls8 = Integer.TYPE;
                Intrinsics.checkNotNull(cls8);
                String name16 = cls8.getName();
                Intrinsics.checkNotNullExpressionValue(name16, "getName(...)");
                fieldMatcher15.type(name16, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                fieldsMatcher4.add(fieldMatcher15);
                FieldMatcher fieldMatcher16 = new FieldMatcher();
                fieldMatcher16.name("noteId", org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                String name17 = String.class.getName();
                Intrinsics.checkNotNullExpressionValue(name17, "getName(...)");
                fieldMatcher16.type(name17, org.luckypray.dexkit.query.enums.StringMatchType.Equals, false);
                fieldsMatcher4.add(fieldMatcher16);
                classMatcher7.fields(fieldsMatcher4);
                findClass7.matcher(classMatcher7);
                classDataListFindClass = bridge.findClass(findClass7);
                it3 = classDataListFindClass.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                hookedCount3 = hookedCount;
                while (it3.hasNext()) {
                    Object next16 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next16, "next(...)");
                    classData = ((ClassData) next16).getInstance(cl);
                    it4 = ArrayIteratorKt.iterator(classData.getDeclaredMethods());
                    while (it4.hasNext()) {
                        method = (Method) it4.next();
                        if (!Modifier.isStatic(method.getModifiers())) {
                            classDataList = classDataListFindClass;
                            it5 = it3;
                        } else if (method.getParameterCount() != 0) {
                            classDataList = classDataListFindClass;
                            it5 = it3;
                        } else if (Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                            final int _i6_cap_15 = i6; final XhsEnhanceHook _xhs_cap_15 = xhsEnhanceHook;
                            XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$1
                                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    param.setResult(false);
                                }
                            });
                            hookedCount3++;
                            xhsEnhanceHook2.logI("Hooked VideoSaveResp.disable: " + classData.getName() + "." + method.getName());
                        } else {
                            classDataList = classDataListFindClass;
                            it5 = it3;
                            if (Intrinsics.areEqual(method.getReturnType(), Integer.TYPE)) {
                                final int _i6_cap_16 = i6; final XhsEnhanceHook _xhs_cap_16 = xhsEnhanceHook;
                                XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$5$2
                                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        param.setResult(2);
                                    }
                                });
                                hookedCount3++;
                                xhsEnhanceHook2.logI("Hooked VideoSaveResp.status: " + classData.getName() + "." + method.getName());
                                classDataListFindClass = classDataList;
                                it3 = it5;
                            }
                        }
                        classDataListFindClass = classDataList;
                        it3 = it5;
                    }
                }
                objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th13) {
                Throwable th = th13;
                str = ")";
            }
            thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
            if (thM3562exceptionOrNullimpl3 != null) {
                Log.w("XhsEnhanceHook", "VideoSaveResp hook failed: " + thM3562exceptionOrNullimpl3.getMessage());
            }
            try {
                Result.Companion companion112 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                final XhsEnhanceHook xhsEnhanceHook9 = this;
                FindMethod findMethod10 = new FindMethod();
                MethodMatcher methodMatcher10 = new MethodMatcher();
                String[] strArr12 = new String[2];
                strArr12[i] = "/xhs_";
                strArr12[1] = ".mp4";
                methodMatcher10.usingStrings(strArr12);
                findMethod10.matcher(methodMatcher10);
                methodDataListFindMethod = bridge.findMethod(findMethod10);
                it2 = methodDataListFindMethod.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next17 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next17, "next(...)");
                    Method methodInstance10 = ((MethodData) next17).getMethodInstance(cl);
                    parameterTypes = methodInstance10.getParameterTypes();
                    Intrinsics.checkNotNull(parameterTypes);
                    length = parameterTypes.length;
                    i2 = i;
                    while (true) {
                        if (i2 >= length) {
                            i3 = i;
                            break;
                        }
                        i8 = i2;
                        if (Intrinsics.areEqual(parameterTypes[i2].getName(), "com.xingin.entities.notedetail.NoteFeed")) {
                            i3 = 1;
                            break;
                        } else {
                            i2 = i8 + 1;
                        }
                    }
                    i4 = -1;
                    length2 = parameterTypes.length - 1;
                    if (length2 >= 0) {
                        while (true) {
                            i7 = length2;
                            length2 += i4;
                            i5 = i3;
                            if (Intrinsics.areEqual(parameterTypes[i7], Boolean.TYPE)) {
                                i6 = i7;
                                break;
                            } else if (length2 >= 0) {
                                i3 = i5;
                                i4 = -1;
                            }
                        }
                        if (i5 != 0 || i6 < 0) {
                        } else {
                            final int _i6_cap_17 = i6; final XhsEnhanceHook _xhs_cap_17 = xhsEnhanceHook;
                            XposedBridge.hookMethod(methodInstance10, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$7$1
                                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    Object[] args = param.args;
                                    if (args != null && _i6_cap_17 < args.length) {
                                        args[_i6_cap_17] = true;
                                        xhsEnhanceHook9.logI("Forced no-watermark original stream for video save");
                                    }
                                }
                            });
                            hookedCount3++;
                            str2 = str;
                            try {
                                xhsEnhanceHook9.logI("Hooked VideoDownloadNoWatermark: " + methodInstance10.getDeclaringClass().getName() + "." + methodInstance10.getName() + "(boolIdx=" + i6 + str2);
                                str = str2;
                            } catch (Throwable th14) {
                                Throwable th = th14;
                                Result.Companion companion20 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
                                if (thM3562exceptionOrNullimpl4 != null) {
                                    Log.w("XhsEnhanceHook", "VideoDownloadNoWatermark hook failed: " + thM3562exceptionOrNullimpl4.getMessage());
                                }
                                Result.Companion companion113 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                xhsEnhanceHook = this;
                                FindMethod findMethod11 = new FindMethod();
                                MethodMatcher methodMatcher11 = new MethodMatcher();
                                String[] strArr13 = new String[2];
                                strArr13[i] = "&shareRedId=";
                                strArr13[1] = "&appuid=";
                                methodMatcher11.usingStrings(strArr13);
                                findMethod11.matcher(methodMatcher11);
                                it = bridge.findMethod(findMethod11).iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    Object next18 = it.next();
                                    Intrinsics.checkNotNullExpressionValue(next18, "next(...)");
                                    Method methodInstance11 = ((MethodData) next18).getMethodInstance(cl);
                                    final int _i6_cap_18 = i6; final XhsEnhanceHook _xhs_cap_18 = xhsEnhanceHook;
                                    XposedBridge.hookMethod(methodInstance11, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$9$1
                                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                            Intrinsics.checkNotNullParameter(param, "param");
                                            Object result = param.getResult();
                                            String res = result instanceof String ? (String) result : null;
                                            if (res == null) {
                                                return;
                                            }
                                            String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(res);
                                            if (!Intrinsics.areEqual(cleaned, res)) {
                                                param.setResult(cleaned);
                                            }
                                        }
                                    });
                                    hookedCount3++;
                                    xhsEnhanceHook.logI("Hooked ShareUrlBuilder: " + methodInstance11.getDeclaringClass().getName() + "." + methodInstance11.getName());
                                }
                                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                                thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
                                if (thM3562exceptionOrNullimpl5 != null) {
                                    Log.w("XhsEnhanceHook", "ShareUrlBuilder hook failed: " + thM3562exceptionOrNullimpl5.getMessage());
                                }
                                logI("DexKit enhance hooks done in " + (System.currentTimeMillis() - start) + "ms (hooked=" + hookedCount3 + str2);
                            }
                        }
                    } else {
                        i5 = i3;
                    }
                    i6 = -1;
                    if (i5 != 0) {
                    }
                }
                str2 = str;
                objM3559constructorimpl4 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th15) {
                Throwable th = th15;
                str2 = str;
            }
            thM3562exceptionOrNullimpl4 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl4);
            if (thM3562exceptionOrNullimpl4 != null) {
                Log.w("XhsEnhanceHook", "VideoDownloadNoWatermark hook failed: " + thM3562exceptionOrNullimpl4.getMessage());
            }
            try {
                Result.Companion companion114 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                xhsEnhanceHook = this;
                FindMethod findMethod12 = new FindMethod();
                MethodMatcher methodMatcher12 = new MethodMatcher();
                String[] strArr14 = new String[2];
                strArr14[i] = "&shareRedId=";
                strArr14[1] = "&appuid=";
                methodMatcher12.usingStrings(strArr14);
                findMethod12.matcher(methodMatcher12);
                it = bridge.findMethod(findMethod12).iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next19 = it.next();
                    Intrinsics.checkNotNullExpressionValue(next19, "next(...)");
                    Method methodInstance12 = ((MethodData) next19).getMethodInstance(cl);
                    final int _i6_cap_19 = i6; final XhsEnhanceHook _xhs_cap_19 = xhsEnhanceHook;
                    XposedBridge.hookMethod(methodInstance12, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$installDexKitHooks$9$1
                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            Object result = param.getResult();
                            String res = result instanceof String ? (String) result : null;
                            if (res == null) {
                                return;
                            }
                            String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(res);
                            if (!Intrinsics.areEqual(cleaned, res)) {
                                param.setResult(cleaned);
                            }
                        }
                    });
                    hookedCount3++;
                    xhsEnhanceHook.logI("Hooked ShareUrlBuilder: " + methodInstance12.getDeclaringClass().getName() + "." + methodInstance12.getName());
                }
                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th16) {
                Result.Companion companion21 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl5 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th16));
            }
            thM3562exceptionOrNullimpl5 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl5);
            if (thM3562exceptionOrNullimpl5 != null) {
                Log.w("XhsEnhanceHook", "ShareUrlBuilder hook failed: " + thM3562exceptionOrNullimpl5.getMessage());
            }
            logI("DexKit enhance hooks done in " + (System.currentTimeMillis() - start) + "ms (hooked=" + hookedCount3 + str2);
        }
    }

    /* private */ final void hookMediaSaveConfigOld(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.entities.MediaSaveConfig");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookMediaSaveConfigOld$1$fixFields$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    if (obj == null) {
                        return;
                    }
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableSaveMedia", false);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableWaterMark", true);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableCoverWeibo", true);
                }
            };
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                    XposedBridge.hookMethod(method, xC_MethodHook);
                    i++;
                }
            }
            XposedBridge.hookAllConstructors(clsLoadClass, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookMediaSaveConfigOld$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    if (obj == null) {
                        return;
                    }
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableSaveMedia", false);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableWaterMark", true);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableCoverWeibo", true);
                }
            });
            xhsEnhanceHook.logI("Hooked MediaSaveConfig(old) getters=" + i);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookMediaSaveConfigOld failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookMediaSaveConfigArch(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.arch.model.note.config.MediaSaveConfig");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookMediaSaveConfigArch$1$fixFields$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    if (obj == null) {
                        return;
                    }
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableSave", false);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableWatermark", true);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableWeiboCover", true);
                }
            };
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && Intrinsics.areEqual(method.getReturnType(), Boolean.TYPE)) {
                    XposedBridge.hookMethod(method, xC_MethodHook);
                    i++;
                }
            }
            XposedBridge.hookAllConstructors(clsLoadClass, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookMediaSaveConfigArch$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    if (obj == null) {
                        return;
                    }
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableSave", false);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableWatermark", true);
                    XhsEnhanceHook.this.setBoolFieldSafe(obj, "disableWeiboCover", true);
                }
            });
            xhsEnhanceHook.logI("Hooked MediaSaveConfig(arch) getters=" + i);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookMediaSaveConfigArch failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookNoteFeedMediaSaveConfig(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.entities.notedetail.NoteFeed");
            Class<?> clsLoadClass2 = cl.loadClass("com.xingin.entities.MediaSaveConfig");
            final Constructor<?> constructor = clsLoadClass2.getConstructor(Boolean.TYPE, Boolean.TYPE, Boolean.TYPE);
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && Intrinsics.areEqual(method.getReturnType(), clsLoadClass2)) {
                    XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookNoteFeedMediaSaveConfig$1$1
                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Object objM3559constructorimpl2 = null;
                            Intrinsics.checkNotNullParameter(param, "param");
                            Object res = param.getResult();
                            if (res != null) {
                                XhsEnhanceHook.this.setBoolFieldSafe(res, "disableSaveMedia", false);
                                XhsEnhanceHook.this.setBoolFieldSafe(res, "disableWaterMark", true);
                                XhsEnhanceHook.this.setBoolFieldSafe(res, "disableCoverWeibo", true);
                                return;
                            }
                            Constructor<? extends Object> constructor2 = constructor;
                            try {
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(constructor2.newInstance(false, true, true));
                            } catch (Throwable th) {
                                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
                                objM3559constructorimpl2 = null;
                            }
                            param.setResult(objM3559constructorimpl2);
                        }
                    });
                    i++;
                }
            }
            xhsEnhanceHook.logI("Hooked NoteFeed.getMediaSaveConfig count=" + i);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookNoteFeedMediaSaveConfig failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookSaveImageProxy(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            logI("Hooked SaveImageProxyImpl.save (" + XposedBridge.hookAllMethods(cl.loadClass("com.xingin.image.SaveImageProxyImpl"), "save", new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookSaveImageProxy$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] args = param.args;
                    if (args == null) {
                        return;
                    }
                    int length = args.length;
                    for (int i = 0; i < length; i++) {
                        if (args[i] instanceof Boolean) {
                            args[i] = true;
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
            Log.w("XhsEnhanceHook", "hookSaveImageProxy failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookShareSpiProxy(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            xhsEnhanceHook.logI("Hooked ShareSpiProxyImpl.addShareParams (" + XposedBridge.hookAllMethods(cl.loadClass("com.xingin.sharesdk.spi.ShareSpiProxyImpl"), "addShareParams", new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookShareSpiProxy$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    String raw = objFirstOrNull instanceof String ? (String) objFirstOrNull : null;
                    if (raw == null) {
                        return;
                    }
                    param.setResult(XhsEnhanceHook.this.cleanSingleUrl(raw));
                }
            }).size() + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookShareSpiProxy failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookClipboardClean() {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            XposedHelpers.findAndHookMethod(ClipboardManager.class, "setPrimaryClip", new Object[]{ClipData.class, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookClipboardClean$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    CharSequence text;
                    String text2;
                    String label;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual(XhsEnhanceHook.cleaningClip.get(), (Object) true)) {
                        return;
                    }
                    Object[] objArr = param.args;
                    Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                    ClipData clip = objFirstOrNull instanceof ClipData ? (ClipData) objFirstOrNull : null;
                    if (clip != null && clip.getItemCount() > 0) {
                        ClipData.Item itemAt = clip.getItemAt(0);
                        if (itemAt == null || (text = itemAt.getText()) == null || (text2 = text.toString()) == null || !StringsKt.contains((CharSequence) text2, (CharSequence) "xiaohongshu.com", true)) {
                            return;
                        }
                        String cleaned = XhsEnhanceHook.this.cleanTrackingParamsInText(text2);
                        if (!Intrinsics.areEqual(cleaned, text2)) {
                            XhsEnhanceHook.cleaningClip.set(true);
                            try {
                                ClipDescription description = clip.getDescription();
                                CharSequence _lbl = description != null ? description.getLabel() : null; label = _lbl != null ? _lbl.toString() : "";
                                param.args[0] = ClipData.newPlainText(label, cleaned);
                                XhsEnhanceHook.this.logI("Cleaned tracking params in clipboard link");
                            } finally {
                                XhsEnhanceHook.cleaningClip.set(false);
                            }
                        }
                    }
                }
            }});
            xhsEnhanceHook.logI("Hooked ClipboardManager.setPrimaryClip");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookClipboardClean failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cleanTrackingParamsInText(String input) {
        return !StringsKt.contains((CharSequence) input, (CharSequence) "xiaohongshu.com", true) ? input : XHS_URL_REGEX.replace(input, new Function1() { // from class: com.qq.xposedtest.XhsEnhanceHook$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XhsEnhanceHook.cleanTrackingParamsInText$lambda$39((MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cleanTrackingParamsInText$lambda$39(MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return INSTANCE.cleanSingleUrl(m.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String cleanSingleUrl(String url) {
        Object objM3559constructorimpl = null;
        boolean z = false;
        if (!com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) url, '?', false, 2, (Object) null)) {
            return url;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Uri uri = Uri.parse(url);
            if (!uri.isHierarchical()) {
                return url;
            }
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.isEmpty()) {
                return url;
            }
            Intrinsics.checkNotNull(queryParameterNames);
            Set<String> set = queryParameterNames;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    Set<String> set2 = TRACKING_QUERY_KEYS;
                    Intrinsics.checkNotNull(str);
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (set2.contains(lowerCase)) {
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                return url;
            }
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            for (String str2 : queryParameterNames) {
                Set<String> set3 = TRACKING_QUERY_KEYS;
                Intrinsics.checkNotNull(str2);
                String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (!set3.contains(lowerCase2)) {
                    Iterator<String> it = uri.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, it.next());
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

    /* private */ final void hookNoteFeedHashTags(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.entities.notedetail.NoteFeed");
            Class<?> clsLoadClass2 = cl.loadClass("com.xingin.entities.HashTagListBean$HashTag");
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && List.class.isAssignableFrom(method.getReturnType())) {
                    Type genericReturnType = method.getGenericReturnType();
                    ParameterizedType parameterizedType = genericReturnType instanceof ParameterizedType ? (ParameterizedType) genericReturnType : null;
                    if (parameterizedType != null) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                        if (Intrinsics.areEqual(ArraysKt.firstOrNull(actualTypeArguments), clsLoadClass2)) {
                            XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookNoteFeedHashTags$1$1
                                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                    List filtered;
                                    Intrinsics.checkNotNullParameter(param, "param");
                                    Object result = param.getResult();
                                    List list = result instanceof List ? (List) result : null;
                                    if (list != null && !list.isEmpty() && (filtered = XhsEnhanceHook.this.filterHashTags(list, XhsEnhanceHook.BLOCKED_NOTE_HASHTAG_TYPES)) != list) {
                                        param.setResult(new ArrayList(filtered));
                                    }
                                }
                            });
                            i++;
                        }
                    }
                }
            }
            xhsEnhanceHook.logI("Hooked NoteFeed.hashTag getters=" + i);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookNoteFeedHashTags failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<Object> filterHashTags(List<?> list, Set<String> blockedTypes) {
        String t;
        String t2;
        int dropped = 0;
        for (Object item : list) {
            if (item != null) {
                String stringFieldSafe = getStringFieldSafe(item, "type");
                if (stringFieldSafe != null) {
                    t2 = stringFieldSafe.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(t2, "toLowerCase(...)");
                } else {
                    t2 = null;
                }
                if (t2 == null) {
                    t2 = "";
                }
                if (blockedTypes.contains(t2)) {
                    dropped = 0 + 1;
                    break;
                }
            }
        }
        if (dropped == 0) {
            return (List<Object>) list;
        }
        ArrayList kept = new ArrayList(list.size());
        for (Object item2 : list) {
            if (item2 != null) {
                String stringFieldSafe2 = getStringFieldSafe(item2, "type");
                if (stringFieldSafe2 != null) {
                    t = stringFieldSafe2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(t, "toLowerCase(...)");
                } else {
                    t = null;
                }
                if (t == null) {
                    t = "";
                }
                if (!blockedTypes.contains(t)) {
                    kept.add(item2);
                }
            }
        }
        return kept;
    }

    /* private */ final void hookCommentTopSearch(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.entities.comment.CommentTopSearchEntity");
            XposedBridge.hookAllConstructors(clsLoadClass, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookCommentTopSearch$1$1
                protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Object obj = param.thisObject;
                    if (obj == null) {
                        return;
                    }
                    XhsEnhanceHook.this.setObjectFieldSafe(obj, "name", null);
                    XhsEnhanceHook.this.setObjectFieldSafe(obj, "link", null);
                    XhsEnhanceHook.this.setObjectFieldSafe(obj, "matchString", null);
                    XhsEnhanceHook.this.setObjectFieldSafe(obj, "hint", null);
                }
            });
            int i = 0;
            Iterator it = ArrayIteratorKt.iterator(clsLoadClass.getDeclaredMethods());
            while (it.hasNext()) {
                Method method = (Method) it.next();
                if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 0 && Intrinsics.areEqual(method.getReturnType(), String.class) && !Intrinsics.areEqual(method.getName(), "toString")) {
                    XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookCommentTopSearch$1$2
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            param.setResult((Object) null);
                        }
                    });
                    i++;
                }
            }
            xhsEnhanceHook.logI("Hooked CommentTopSearchEntity getters=" + i);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookCommentTopSearch failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* private */ final void hookCommentAdapters(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        for (String clsName : CollectionsKt.listOf(new String[]{"com.xingin.comment.consumer.list.CommentListAdapter", "com.xingin.commentpanel.panel.comment.list.CommentListAdapter"})) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XhsEnhanceHook xhsEnhanceHook = this;
                int i = 0;
                Iterator it = ArrayIteratorKt.iterator(cl.loadClass(clsName).getDeclaredMethods());
                while (it.hasNext()) {
                    Method method = (Method) it.next();
                    if (!Modifier.isStatic(method.getModifiers()) && method.getParameterCount() == 1 && List.class.isAssignableFrom(method.getParameterTypes()[0])) {
                        XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookCommentAdapters$1$1
                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                Object[] objArr = param.args;
                                Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
                                List list = objFirstOrNull instanceof List ? (List) objFirstOrNull : null;
                                if (list == null || list.isEmpty()) {
                                    return;
                                }
                                boolean hasDrop = false;
                                Iterator it2 = list.iterator();
                                while (it2.hasNext()) {
                                    if (XhsEnhanceHook.this.isUnwantedCommentListItem(it2.next())) {
                                        hasDrop = true;
                                        break;
                                    }
                                }
                                if (hasDrop) {
                                    ArrayList kept = new ArrayList(list.size());
                                    for (Object item : list) {
                                        if (!XhsEnhanceHook.this.isUnwantedCommentListItem(item)) {
                                            kept.add(item);
                                        }
                                    }
                                    param.args[0] = kept;
                                }
                            }
                        });
                        i++;
                    }
                }
                xhsEnhanceHook.logI("Hooked " + clsName + " setItems methods=" + i);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.w("XhsEnhanceHook", "hookCommentAdapter " + clsName + " failed: " + thM3562exceptionOrNullimpl.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isUnwantedCommentListItem(Object item) {
        if (item == null) {
            return false;
        }
        String name = item.getClass().getName();
        Intrinsics.checkNotNull(name);
        return StringsKt.contains((CharSequence) name, (CharSequence) "AdsComment", true) || StringsKt.contains((CharSequence) name, (CharSequence) "BrandZoneCommentAd", true) || StringsKt.contains((CharSequence) name, (CharSequence) "CommentTopSearch", true) || StringsKt.contains((CharSequence) name, (CharSequence) "CommentSectionTopCard", true) || StringsKt.contains((CharSequence) name, (CharSequence) "CommentListLoginGuide", true) || StringsKt.contains((CharSequence) name, (CharSequence) "DianDianCommentCard", true) || StringsKt.contains((CharSequence) name, (CharSequence) "AdsCommentGuide", true);
    }

    /* private */ final void hookBlockScreenshot(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Class<?> clsLoadClass = cl.loadClass("com.xingin.sharesdk.spi.ScreenShotSpiProxyImpl");
            XC_MethodHook xC_MethodHook = new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookBlockScreenshot$1$noop$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            };
            int size = 0;
            Iterator it = CollectionsKt.listOf(new String[]{"register", "addCustomScreenshot", "addScreenshotRecordObserver", "saveScreenShot", "shareSearchScreenShot", "startShareScreenshot"}).iterator();
            while (it.hasNext()) {
                size += XposedBridge.hookAllMethods(clsLoadClass, (String) it.next(), xC_MethodHook).size();
            }
            xhsEnhanceHook.logI("Hooked ScreenShotSpiProxyImpl (" + size + ")");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "hookBlockScreenshot spi failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            logI("Hooked ActivityScreenshotObserver.onStart (" + XposedBridge.hookAllMethods(cl.loadClass("com.xingin.sharesdk.share.screenshot.ActivityScreenshotObserver"), "onStart", new XC_MethodHook() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookBlockScreenshot$3$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    param.setResult((Object) null);
                }
            }).size() + ")");
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("XhsEnhanceHook", "hookBlockScreenshot observer failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
    }

    /* private */ final void hookFreeTextCopy(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        for (String clsName : NOTE_CONTENT_VIEW_CLASSES) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                XhsEnhanceHook xhsEnhanceHook = this;
                XposedBridge.hookAllMethods(cl.loadClass(clsName), "onAttachedToWindow", new XhsEnhanceHook$hookFreeTextCopy$1$1(xhsEnhanceHook));
                xhsEnhanceHook.logI("Hooked free text copy on " + clsName);
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.w("XhsEnhanceHook", "hookFreeTextCopy " + clsName + " skipped: " + thM3562exceptionOrNullimpl.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void attachLongClickCopyToTextViews(View view) {
        if (view instanceof TextView) {
            if (view.getTag(COPY_TAG_KEY) == null) {
                view.setTag(COPY_TAG_KEY, true);
                ((TextView) view).setLongClickable(true);
                view.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.qq.xposedtest.XhsEnhanceHook$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        return XhsEnhanceHook.attachLongClickCopyToTextViews$lambda$54(view2);
                    }
                });
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            int childCount = ((ViewGroup) view).getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ((ViewGroup) view).getChildAt(i);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                attachLongClickCopyToTextViews(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachLongClickCopyToTextViews$lambda$54(View v) {
        Activity act;
        String string;
        String text = null;
        TextView tv = v instanceof TextView ? (TextView) v : null;
        if (tv == null) {
            return false;
        }
        CharSequence text2 = tv.getText();
        if (text2 != null && (string = text2.toString()) != null) {
            text = StringsKt.trim((CharSequence) string).toString();
        }
        if (text == null) {
            text = "";
        }
        if (text.length() < 6 || (act = INSTANCE.findActivity(tv.getContext())) == null || act.isFinishing() || act.isDestroyed()) {
            return false;
        }
        INSTANCE.showFreeCopyDialog(act, text);
        return true;
    }

    /* private */ final void showFreeCopyDialog(final Activity act, final String text) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            float f = act.getResources().getDisplayMetrics().density;
            int i = (int) (18 * f);
            TextView textView = new TextView(act);
            textView.setText(text);
            textView.setTextIsSelectable(true);
            textView.setTextSize(2, 15.0f);
            textView.setLineSpacing(4 * f, 1.15f);
            float f2 = 12;
            textView.setPadding(i, (int) (f2 * f), i, (int) (f2 * f));
            ScrollView scrollView = new ScrollView(act);
            scrollView.addView(textView);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(new AlertDialog.Builder(act).setTitle("自由选字 / 复制").setView(scrollView).setNegativeButton("关闭", (DialogInterface.OnClickListener) null).setPositiveButton("复制全文", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.XhsEnhanceHook$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    XhsEnhanceHook.showFreeCopyDialog$lambda$58$lambda$57(act, text, dialogInterface, i2);
                }
            }).show());
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("XhsEnhanceHook", "showFreeCopyDialog failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFreeCopyDialog$lambda$58$lambda$57(Activity $act, String $text, DialogInterface dialogInterface, int i) {
        Object systemService = $act.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText("xhs_note", $text));
        }
        Toast.makeText($act, "已复制全文", 0).show();
    }

    /* private */ final Activity findActivity(Context ctx) {
        Context c = ctx;
        int guard = 0;
        while (true) {
            Context baseContext = null;
            if (c == null) {
                break;
            }
            int guard2 = guard + 1;
            if (guard >= 8) {
                break;
            }
            if (c instanceof Activity) {
                return (Activity) c;
            }
            ContextWrapper contextWrapper = c instanceof ContextWrapper ? (ContextWrapper) c : null;
            if (contextWrapper != null) {
                baseContext = contextWrapper.getBaseContext();
            }
            c = baseContext;
            guard = guard2;
        }
        return null;
    }

    /* private */ final Field findFieldCached(Class<?> clazz, String name) {
        String key = clazz.getName() + "#" + name;
        Field field = fieldCache.get(key);
        if (field != null) {
            return field;
        }
        for (Class<?> superclass = clazz; superclass != null && !Intrinsics.areEqual(superclass, Object.class); superclass = superclass.getSuperclass()) {
            try {
                Field f = superclass.getDeclaredField(name);
                f.setAccessible(true);
                fieldCache.put(key, f);
                return f;
            } catch (NoSuchFieldException e) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBoolFieldSafe(Object obj, String name, boolean value) {
        Field f = findFieldCached(obj.getClass(), name);
        if (f == null) {
            return;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            f.setBoolean(obj, value);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setObjectFieldSafe(Object obj, String name, Object value) {
        Field f = findFieldCached(obj.getClass(), name);
        if (f == null) {
            return;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            f.set(obj, value);
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* private */ final String getStringFieldSafe(Object obj, String name) {
        Object objM3559constructorimpl = null;
        Field f = findFieldCached(obj.getClass(), name);
        if (f == null) {
            return null;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XhsEnhanceHook xhsEnhanceHook = this;
            Object obj2 = f.get(obj);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(obj2 instanceof String ? (String) obj2 : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }
}
