package com.qq.xposedtest;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public class DouyinDownloadHook implements IXposedHookLoadPackage {
    private static final String CHANNEL_ID = "dy_download";
    private static final String CLS_AWEME = "com.ss.android.ugc.aweme.feed.model.Aweme";
    private static final String CLS_COMMENT = "com.ss.android.ugc.aweme.comment.model.Comment";
    private static final String CLS_COMMENT_IMAGE = "com.ss.android.ugc.aweme.comment.model.CommentImageStruct";
    private static final String CLS_COMMENT_IMG_DETAIL_ACT = "com.ss.android.ugc.aweme.comment.ui.ImageDetailActivity";
    private static final String CLS_DOWNLOAD_FUNCTION = "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.DownloadFunction";
    private static final String CLS_SAVE_COMMENT_IMG_ACTION = "com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.SaveImageActionItem";
    private static final String CLS_SHARE_DIALOG = "com.ss.android.ugc.aweme.sharer.ui.SkeletonShareDialog";
    private static final String CLS_SHARE_FUNC_ADAPTER = "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.ShareFunctionAdapter";
    private static final String CLS_STORY_FUNCTION = "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.ShareToStoryFunction";
    private static final String CLS_VIDEO_SHARE_VIEW = "com.ss.android.ugc.aweme.feed.ui.VideoShareView";
    private static final String GSON_SERIALIZED_NAME = "com.google.gson.annotations.SerializedName";
    private static final int DUMP_ICON_RES = 17301582;
    private static final int ICON_RES = 17301633;
    private static final String MARK_AWEME = "dyMineAweme";
    private static final String MARK_DUMP = "dyMineDumpData";
    private static final String MARK_MINE = "dyMineDownload";
    private static final String SAVE_SUBDIR = "Douyin";
    private static final String TAG = "DyDownload";
    private static final String TARGET_PKG = "com.ss.android.ugc.aweme";
    private Class<?> awemeCls;
    private Class<?> commentCls;
    private Class<?> commentImgCls;
    private Class<?> dialogFragmentCls;
    private Class<?> downloadFuncCls;
    private volatile OkHttpClient http;
    private Class<?> shareFuncBaseCls;
    private Class<?> storyFuncCls;
    private volatile Field wrapperFuncField;
    private static final Pattern WATER_TPL = Pattern.compile("~tplv-([A-Za-z0-9-]+?)-water:(\\d+):(\\d+):[^:/]+:(q\\d+\\.[A-Za-z0-9]+)");
    private static final Map<String, String> MIME_BY_EXT = new HashMap<String, String>() { // from class: com.qq.xposedtest.DouyinDownloadHook.12
        {
            put("jpg", "image/jpeg");
            put("png", "image/png");
            put("gif", "image/gif");
            put("webp", "image/webp");
            put("heic", "image/heic");
            put("avif", "image/avif");
            put("vvic", "image/heif");
        }
    };
    private final AtomicBoolean hooked = new AtomicBoolean(false);
    private final AtomicInteger notifyId = new AtomicInteger(20000);
    private volatile boolean channelReady = false;
    private volatile String lastInjectedAid;
    private volatile long lastInjectedAt;

    private enum MediaKind {
        VIDEO,
        AUDIO,
        IMAGE
    }

    private interface Prog {
        void on(long j, long j2);
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if ("com.ss.android.ugc.aweme".equals(lpparam.packageName)) {
            if (!this.hooked.compareAndSet(false, true)) {
                return;
            }
            ClassLoader cl = lpparam.classLoader;
            try {
                this.awemeCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.feed.model.Aweme", cl);
                try {
                    this.downloadFuncCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.DownloadFunction", cl);
                    this.shareFuncBaseCls = this.downloadFuncCls.getSuperclass();
                    this.storyFuncCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.ShareToStoryFunction", cl);
                    XC_MethodHook injectHook = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.1
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            try {
                                DouyinDownloadHook.this.injectItem(param);
                            } catch (Throwable t) {
                                DouyinDownloadHook.this.log("injectItem 异常: " + t);
                            }
                        }
                    };
                    boolean hookedAdapter = false;
                    String[] strArr = {"setData", "LLLIIL"};
                    for (int i = 0; i < 2; i++) {
                        String adapterMethod = strArr[i];
                        try {
                            XposedHelpers.findAndHookMethod("com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.ShareFunctionAdapter", cl, adapterMethod, new Object[]{List.class, injectHook});
                            log("已 hook ShareFunctionAdapter." + adapterMethod + "(注入入口)");
                            hookedAdapter = true;
                            break;
                        } catch (Throwable th) {
                        }
                    }
                    if (!hookedAdapter) {
                        log("hook 列表注入失败: ShareFunctionAdapter 未找到 setData/LLLIIL(List)");
                    }
                    XC_MethodHook textHook = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.2
                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                            if (DouyinDownloadHook.this.isMineDump(param.thisObject)) {
                                param.setResult("保存数据");
                            } else if (DouyinDownloadHook.this.isMineDownload(param.thisObject)) {
                                param.setResult("下载到本地");
                            }
                        }
                    };
                    String[] strArr2 = {"LJII", "LJIIJ"};
                    for (int i2 = 0; i2 < 2; i2++) {
                        String textM = strArr2[i2];
                        hookOnClassOrSuper(this.downloadFuncCls, this.shareFuncBaseCls, textM, textHook);
                    }
                    XC_MethodHook iconHook = new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.3
                        protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                            if (DouyinDownloadHook.this.isMineDump(param.thisObject)) {
                                param.setResult(Integer.valueOf((int) DouyinDownloadHook.DUMP_ICON_RES));
                            } else if (DouyinDownloadHook.this.isMineDownload(param.thisObject)) {
                                param.setResult(17301633);
                            }
                        }
                    };
                    String[] strArr3 = {"LJI", "LJIIL"};
                    for (int i3 = 0; i3 < 2; i3++) {
                        String iconM = strArr3[i3];
                        hookOnClassOrSuper(this.downloadFuncCls, this.shareFuncBaseCls, iconM, iconHook);
                    }
                    try {
                        XposedHelpers.findAndHookMethod(this.downloadFuncCls, "LIZJ", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.4
                            protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                                if (DouyinDownloadHook.this.isMine(param.thisObject)) {
                                    param.setResult(Boolean.TRUE);
                                }
                            }
                        }});
                    } catch (Throwable th2) {
                    }
                    try {
                        XposedHelpers.findAndHookMethod(this.downloadFuncCls, "LJIILIIL", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.5
                            protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                                if (DouyinDownloadHook.this.isMineDump(param.thisObject)) {
                                    try {
                                        DouyinDownloadHook.this.onDumpItemClick(param.thisObject);
                                    } catch (Throwable t) {
                                        DouyinDownloadHook.this.log("onDumpItemClick 异常: " + t);
                                    }
                                    param.setResult(Boolean.TRUE);
                                    return;
                                }
                                if (!DouyinDownloadHook.this.isMineDownload(param.thisObject)) {
                                    return;
                                }
                                try {
                                    DouyinDownloadHook.this.onMyItemClick(param.thisObject);
                                } catch (Throwable t) {
                                    DouyinDownloadHook.this.log("onMyItemClick 异常: " + t);
                                }
                                param.setResult(Boolean.TRUE);
                            }
                        }});
                        log("已 hook DownloadFunction.LJIILIIL(点击拦截+保存数据)");
                    } catch (Throwable t) {
                        log("hook 点击拦截失败: " + t);
                    }
                    hookCommentImageDownload(cl);
                } catch (Throwable t2) {
                    log("找不到 DownloadFunction/ShareToStoryFunction: " + t2);
                }
            } catch (Throwable t3) {
                log("找不到 Aweme 类: " + t3);
            }
        }
    }

    private void hookCommentImageDownload(ClassLoader cl) {
        try {
            this.commentCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.Comment", cl);
            this.commentImgCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.model.CommentImageStruct", cl);
            try {
                this.dialogFragmentCls = XposedHelpers.findClass("androidx.fragment.app.DialogFragment", cl);
            } catch (Throwable th) {
            }
            try {
                XposedHelpers.findAndHookMethod(this.commentImgCls, "LIZLLL", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.6
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            Object clean = DouyinDownloadHook.this.buildCleanCommentUrlModel(param.thisObject, param.getResult());
                            if (clean != null) {
                                param.setResult(clean);
                            }
                        } catch (Throwable th2) {
                        }
                    }
                }});
                log("已 hook CommentImageStruct.LIZLLL(评论图无水印/解锁保存)");
            } catch (Throwable t) {
                log("hook CommentImageStruct.LIZLLL 失败: " + t);
            }
            try {
                Class<?> saveActionCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.manager.longclickaction.actions.SaveImageActionItem", cl);
                XposedHelpers.findAndHookMethod(saveActionCls, "LJJIII", new Object[]{Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.7
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            if (DouyinDownloadHook.this.handleCommentSaveAction(param.thisObject)) {
                                param.setResult((Object) null);
                            }
                        } catch (Throwable t2) {
                            DouyinDownloadHook.this.log("拦截评论保存异常,回退原生: " + t2);
                        }
                    }
                }});
                log("已 hook SaveImageActionItem.LJJIII(评论图无水印接管)");
            } catch (Throwable t2) {
                log("hook SaveImageActionItem.LJJIII 失败: " + t2);
            }
            try {
                Class<?> detailActCls = XposedHelpers.findClass("com.ss.android.ugc.aweme.comment.ui.ImageDetailActivity", cl);
                XposedHelpers.findAndHookMethod(detailActCls, "onCreate", new Object[]{Bundle.class, new XC_MethodHook() { // from class: com.qq.xposedtest.DouyinDownloadHook.8
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        try {
                            DouyinDownloadHook.this.attachImageDetailSaveButton((Activity) param.thisObject);
                        } catch (Throwable t3) {
                            DouyinDownloadHook.this.log("ImageDetailActivity 挂载保存按钮异常: " + t3);
                        }
                    }
                }});
                log("已 hook ImageDetailActivity.onCreate(大图页保存按钮)");
            } catch (Throwable t3) {
                log("hook ImageDetailActivity 失败: " + t3);
            }
        } catch (Throwable t4) {
            log("找不到 Comment/CommentImageStruct,跳过评论图 hook: " + t4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleCommentSaveAction(Object saveActionItem) {
        Object comment;
        Object dlg;
        Object holder = null;
        try {
            holder = XposedHelpers.getObjectField(saveActionItem, "n");
        } catch (Throwable th) {
        }
        if (holder == null) {
            try {
                holder = XposedHelpers.getObjectField(saveActionItem, "k");
            } catch (Throwable th2) {
            }
        }
        if (holder == null || (comment = findFieldOfType(holder, this.commentCls)) == null) {
            return false;
        }
        Object imgListObj = getBySerializedName(comment, "image_list");
        if (!(imgListObj instanceof List) || ((List) imgListObj).isEmpty()) {
            return false;
        }
        List<?> imgList = (List) imgListObj;
        int idx = 0;
        try {
            idx = XposedHelpers.getIntField(holder, "LJIILL");
        } catch (Throwable th3) {
        }
        if (idx < 0 || idx >= imgList.size()) {
            idx = 0;
        }
        Object imgStruct = imgList.get(idx);
        if (imgStruct == null) {
            return false;
        }
        if (getBySerializedName(imgStruct, "live_video") != null) {
            log("评论实况图,放行原生保存(封面已去水印)");
            return false;
        }
        List<String> urls = commentImageCandidates(imgStruct, true);
        if (urls.isEmpty()) {
            return false;
        }
        Activity activity = findActivity((Context) findFieldOfType(holder, Context.class));
        if (activity == null) {
            activity = findActivity(currentActivityCtx());
        }
        if (activity == null) {
            return false;
        }
        if (this.dialogFragmentCls != null && (dlg = findFieldOfType(holder, this.dialogFragmentCls)) != null) {
            try {
                XposedHelpers.callMethod(dlg, "dismissAllowingStateLoss", new Object[0]);
            } catch (Throwable th4) {
            }
        }
        String cid = extractCommentId(comment);
        downloadCommentImage(activity, urls, cid, idx);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void attachImageDetailSaveButton(final Activity activity) {
        if (activity == null) {
            return;
        }
        Object imgObj = null;
        try {
            Intent intent = activity.getIntent();
            if (intent != null) {
                imgObj = intent.getSerializableExtra("key_image");
            }
        } catch (Throwable th) {
        }
        if (imgObj == null && this.commentImgCls != null) {
            imgObj = findFieldOfType(activity, this.commentImgCls);
        }
        if (imgObj == null) {
            return;
        }
        final Object finalImg = imgObj;
        String cid = null;
        try {
            Intent intent2 = activity.getIntent();
            if (intent2 != null) {
                cid = intent2.getStringExtra("key_comment_id");
            }
        } catch (Throwable th2) {
        }
        final String finalCid = (cid == null || cid.isEmpty()) ? String.valueOf(System.currentTimeMillis()) : cid;
        View content = activity.findViewById(16908290);
        if (!(content instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) content;
        if (viewGroup.findViewWithTag("dy_cmt_save_btn") != null) {
            return;
        }
        float density = activity.getResources().getDisplayMetrics().density;
        TextView btn = new TextView(activity);
        btn.setTag("dy_cmt_save_btn");
        btn.setText("无水印保存");
        btn.setTextColor(-1);
        btn.setTextSize(2, 13.0f);
        btn.setTypeface(null, 1);
        btn.setPadding(Math.round(density * 14.0f), Math.round(density * 8.0f), Math.round(14.0f * density), Math.round(8.0f * density));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.parseColor("#B3161823"));
        bg.setStroke(Math.max(1, Math.round(1.0f * density)), Color.parseColor("#66FFFFFF"));
        bg.setCornerRadius(Math.round(18.0f * density));
        btn.setBackground(bg);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(-2, -2, 8388693);
        lp.rightMargin = Math.round(20.0f * density);
        lp.bottomMargin = Math.round(52.0f * density);
        btn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DouyinDownloadHook.this.lambda$attachImageDetailSaveButton$0(finalImg, activity, finalCid, view);
            }
        });
        viewGroup.addView(btn, lp);
        btn.bringToFront();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$attachImageDetailSaveButton$0(Object finalImg, Activity activity, String finalCid, View v) {
        List<String> urls = commentImageCandidates(finalImg, true);
        if (urls.isEmpty()) {
            toast(activity, "没找到评论图片地址");
        } else {
            downloadCommentImage(activity, urls, finalCid, 0);
        }
    }

    private void downloadCommentImage(Activity activity, List<String> urls, String cid, int idx) {
        String name = "cmt_" + cid + (idx > 0 ? "_" + idx : "") + ".jpg";
        toast(activity, "开始无水印保存评论图片");
        download(activity, urls, name, "image/jpeg", MediaKind.IMAGE);
    }

    private String extractCommentId(Object comment) {
        Object cid = getBySerializedName(comment, "cid");
        String s = cid == null ? null : String.valueOf(cid);
        if (s == null || s.isEmpty() || "null".equals(s)) {
            return String.valueOf(System.currentTimeMillis());
        }
        return s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object buildCleanCommentUrlModel(Object commentImg, Object originalDownloadUrl) {
        if (commentImg == null) {
            return originalDownloadUrl;
        }
        try {
            Object cached = XposedHelpers.getAdditionalInstanceField(commentImg, "dyCleanCmtUrl");
            if (cached != null) {
                return cached;
            }
        } catch (Throwable th) {
        }
        Object template = getBySerializedName(commentImg, "origin_url");
        if (template == null) {
            template = originalDownloadUrl;
        }
        if (template == null) {
            template = getBySerializedName(commentImg, "medium_url");
        }
        if (template == null) {
            return null;
        }
        List<String> cleanUrls = commentImageCandidates(commentImg, false);
        Object result = template;
        if (!cleanUrls.isEmpty()) {
            try {
                Object cloned = XposedHelpers.newInstance(template.getClass(), new Object[0]);
                Field urlListField = findFieldBySerializedName(template.getClass(), "url_list");
                if (urlListField != null) {
                    urlListField.set(cloned, new ArrayList(cleanUrls));
                    Field uriField = findFieldBySerializedName(template.getClass(), "uri");
                    if (uriField != null) {
                        uriField.set(cloned, uriField.get(template));
                    }
                    result = cloned;
                }
            } catch (Throwable th2) {
            }
        }
        try {
            XposedHelpers.setAdditionalInstanceField(commentImg, "dyCleanCmtUrl", result);
        } catch (Throwable th3) {
        }
        return result;
    }

    private List<String> commentImageCandidates(Object commentImg, boolean verbose) {
        List<String> raw = new ArrayList<>();
        String[] strArr = {"origin_url", "download_url", "medium_url", "crop_url", "thumb_url"};
        for (int i = 0; i < 5; i++) {
            String field = strArr[i];
            Object urlModel = getBySerializedName(commentImg, field);
            if (urlModel != null) {
                collectUrls(urlModel, "url_list", raw);
            }
        }
        return rankCleanImageUrls(raw, verbose ? "评论图片" : null);
    }

    private void hookOnClassOrSuper(Class<?> sub, Class<?> sup, String method, XC_MethodHook cb) {
        try {
            if (XposedHelpers.findMethodExactIfExists(sub, method, new Object[0]) != null) {
                XposedHelpers.findAndHookMethod(sub, method, new Object[]{cb});
            } else if (sup != null && sup != Object.class && XposedHelpers.findMethodExactIfExists(sup, method, new Object[0]) != null) {
                XposedHelpers.findAndHookMethod(sup, method, new Object[]{cb});
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void injectItem(XC_MethodHook.MethodHookParam methodHookParam) {
        List list;
        Object obj;
        Object fieldQuietly;
        Object obj3 = methodHookParam.args[0];
        if ((obj3 instanceof List) && !((List) obj3).isEmpty() && (obj = (list = (List) obj3).get(0)) != null) {
            Field fieldResolveWrapperFuncField = resolveWrapperFuncField(obj.getClass());
            if (fieldResolveWrapperFuncField == null) {
                log("未在包装类 " + obj.getClass().getName() + " 中找到 IShareFunction 字段");
                return;
            }
            boolean hasStoryFunc = false;
            boolean hasFallbackActionFunc = false;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object fn = readFieldQuietly(it.next(), fieldResolveWrapperFuncField);
                if (fn != null) {
                    if (this.storyFuncCls.isInstance(fn)) {
                        hasStoryFunc = true;
                        break;
                    }
                    String cn = fn.getClass().getSimpleName();
                    if (this.downloadFuncCls.isInstance(fn)
                            || cn.contains("Report")
                            || cn.contains("Dislike")
                            || cn.contains("CopyLink")) {
                        hasFallbackActionFunc = true;
                    }
                }
            }
            if ((fieldQuietly = readFieldQuietly(obj, fieldResolveWrapperFuncField)) == null) {
                return;
            }
            Object objectField = XposedHelpers.getObjectField(fieldQuietly, "a");
            Object objExtractAweme = extractAweme(objectField);
            if (objExtractAweme == null) {
                objExtractAweme = deepFindAweme(objectField, 3);
            }
            String aid = objExtractAweme != null ? baseName(objExtractAweme) : null;
            long now = System.currentTimeMillis();
            if (!hasStoryFunc) {
                if (!hasFallbackActionFunc) {
                    return;
                }
                if (aid != null && aid.equals(this.lastInjectedAid) && now - this.lastInjectedAt < 1500) {
                    return;
                }
            }
            if (aid != null) {
                this.lastInjectedAid = aid;
                this.lastInjectedAt = now;
            }

            Object downloadFunc = XposedHelpers.newInstance(this.downloadFuncCls, new Object[0]);
            XposedHelpers.setObjectField(downloadFunc, "a", objectField);
            XposedHelpers.setAdditionalInstanceField(downloadFunc, MARK_MINE, Boolean.TRUE);
            if (objExtractAweme != null) {
                XposedHelpers.setAdditionalInstanceField(downloadFunc, MARK_AWEME, objExtractAweme);
            }
            Object downloadWrapper = buildWrapper(obj, downloadFunc);
            if (downloadWrapper == null) {
                log("构造包装类 " + obj.getClass().getName() + " 失败");
                return;
            }

            Object dumpFunc = XposedHelpers.newInstance(this.downloadFuncCls, new Object[0]);
            XposedHelpers.setObjectField(dumpFunc, "a", objectField);
            XposedHelpers.setAdditionalInstanceField(dumpFunc, MARK_DUMP, Boolean.TRUE);
            if (objExtractAweme != null) {
                XposedHelpers.setAdditionalInstanceField(dumpFunc, MARK_AWEME, objExtractAweme);
            }
            Object dumpWrapper = buildWrapper(obj, dumpFunc);

            ArrayList arrayList = new ArrayList(list.size() + 2);
            arrayList.add(downloadWrapper);
            if (dumpWrapper != null) {
                arrayList.add(dumpWrapper);
            }
            for (Object obj4 : list) {
                if (!isMine(readFieldQuietly(obj4, fieldResolveWrapperFuncField))) {
                    arrayList.add(obj4);
                }
            }
            methodHookParam.args[0] = arrayList;
        }
    }

    private Field resolveWrapperFuncField(Class<?> wrapperCls) {
        Class<?> ft;
        Field cached = this.wrapperFuncField;
        if (cached != null && cached.getDeclaringClass() == wrapperCls) {
            return cached;
        }
        for (Class<?> c = wrapperCls; c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                if (!Modifier.isStatic(f.getModifiers()) && (ft = f.getType()) != Object.class && (ft.isAssignableFrom(this.downloadFuncCls) || (this.shareFuncBaseCls != null && ft == this.shareFuncBaseCls))) {
                    f.setAccessible(true);
                    this.wrapperFuncField = f;
                    return f;
                }
            }
        }
        return null;
    }

    private Object buildWrapper(Object template, Object myFunc) {
        boolean hasFuncParam;
        Class<?> cls = template.getClass();
        for (Constructor<?> ctor : cls.getDeclaredConstructors()) {
            Class<?>[] pts = ctor.getParameterTypes();
            if (pts.length != 0) {
                int length = pts.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        hasFuncParam = false;
                        break;
                    }
                    Class<?> pt = pts[i];
                    if (pt == Object.class || !pt.isAssignableFrom(this.downloadFuncCls)) {
                        i++;
                    } else {
                        hasFuncParam = true;
                        break;
                    }
                }
                if (hasFuncParam) {
                    Object[] args = new Object[pts.length];
                    boolean ok = true;
                    for (int i2 = 0; i2 < pts.length; i2++) {
                        Class<?> pt2 = pts[i2];
                        if (pt2 != Object.class && pt2.isAssignableFrom(this.downloadFuncCls)) {
                            args[i2] = myFunc;
                        } else {
                            Object val = null;
                            if (pt2.isEnum()) {
                                try {
                                    val = XposedHelpers.getStaticObjectField(pt2, "FILLED");
                                } catch (Throwable th) {
                                }
                            }
                            if (val == null) {
                                val = findFieldOfType(template, pt2);
                            }
                            if (val == null && pt2.isPrimitive()) {
                                ok = false;
                                break;
                            }
                            args[i2] = val;
                        }
                    }
                    if (ok) {
                        try {
                            ctor.setAccessible(true);
                            return ctor.newInstance(args);
                        } catch (Throwable t) {
                            log("反射构造包装类异常: " + t);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    private Object readFieldQuietly(Object obj, Field f) {
        if (obj == null || f == null) {
            return null;
        }
        try {
            return f.get(obj);
        } catch (Throwable th) {
            return null;
        }
    }

    private Object extractAweme(Object aHolder) {
        if (aHolder == null) {
            return null;
        }
        try {
            Object aweme = XposedHelpers.callMethod(aHolder, "LIZ", new Object[0]);
            if (this.awemeCls.isInstance(aweme)) {
                return aweme;
            }
        } catch (Throwable th) {
        }
        return findFieldOfType(aHolder, this.awemeCls);
    }

    private Context extractContext(Object aHolder) {
        if (aHolder == null) {
            return null;
        }
        try {
            Object ctx = XposedHelpers.callMethod(aHolder, "LIZIZ", new Object[0]);
            if (ctx instanceof Context) {
                return (Context) ctx;
            }
        } catch (Throwable th) {
        }
        Object f = findFieldOfType(aHolder, Context.class);
        if (f instanceof Context) {
            return (Context) f;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMineDownload(Object func) {
        try {
            return func != null && Boolean.TRUE.equals(XposedHelpers.getAdditionalInstanceField(func, MARK_MINE));
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMineDump(Object func) {
        try {
            return func != null && Boolean.TRUE.equals(XposedHelpers.getAdditionalInstanceField(func, MARK_DUMP));
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isMine(Object func) {
        return isMineDownload(func) || isMineDump(func);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDumpItemClick(Object myFunc) {
        Object aHolder = null;
        try {
            aHolder = XposedHelpers.getObjectField(myFunc, "a");
        } catch (Throwable th) {
        }
        Object aweme = null;
        try {
            aweme = XposedHelpers.getAdditionalInstanceField(myFunc, MARK_AWEME);
        } catch (Throwable th2) {
        }
        if (aweme == null) {
            aweme = extractAweme(aHolder);
        }
        if (aweme == null) {
            aweme = deepFindAweme(aHolder, 4);
        }
        if (aweme == null) {
            log("点击保存数据但未取到 Aweme");
            return;
        }
        Context ctx = extractContext(aHolder);
        Activity activity = findActivity(ctx);
        if (activity == null) {
            Context appCtx = currentActivityCtx();
            if (ctx == null) {
                ctx = appCtx;
            }
            activity = findActivity(appCtx);
        }
        AwemeDataDumper.dumpAsync(ctx, activity, aweme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMyItemClick(Object myFunc) {
        Object aHolder = null;
        try {
            aHolder = XposedHelpers.getObjectField(myFunc, "a");
        } catch (Throwable th) {
        }
        Object aweme = XposedHelpers.getAdditionalInstanceField(myFunc, "dyMineAweme");
        if (aweme == null) {
            aweme = extractAweme(aHolder);
        }
        if (aweme == null) {
            log("点击但未取到 Aweme");
            return;
        }
        Context ctx = extractContext(aHolder);
        Activity activity = findActivity(ctx);
        if (activity == null) {
            activity = findActivity(currentActivityCtx());
        }
        if (activity == null) {
            log("未取到 Activity");
        } else {
            showDownloadDialog(activity, aweme);
        }
    }

    private Object findFieldOfType(Object obj, Class<?> type) {
        if (obj == null) {
            return null;
        }
        for (Class<?> c = obj.getClass(); c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                if (type.isAssignableFrom(f.getType())) {
                    try {
                        f.setAccessible(true);
                        Object v = f.get(obj);
                        if (type.isInstance(v)) {
                            return v;
                        }
                    } catch (Throwable th) {
                    }
                }
            }
        }
        return null;
    }

    private Context currentActivityCtx() {
        try {
            Object app = XposedHelpers.callStaticMethod(XposedHelpers.findClass("android.app.ActivityThread", this.awemeCls.getClassLoader()), "currentApplication", new Object[0]);
            return (Context) app;
        } catch (Throwable th) {
            return null;
        }
    }

    private void showDownloadDialog(Activity activity, Object aweme) {
        String[] items;
        List<?> images = getImagesList(aweme);
        boolean isImagePost = (images == null || images.isEmpty()) ? false : true;
        int imageCount = isImagePost ? images.size() : 0;
        if (imageCount > 1) {
            items = new String[]{"选择图片下载 (共 " + imageCount + " 张)", "下载全部图片 (" + imageCount + " 张)", "下载音频"};
        } else if (imageCount == 1) {
            items = new String[]{"下载图片", "下载音频"};
        } else {
            items = new String[]{"下载视频", "下载音频"};
        }
        activity.runOnUiThread(new AnonymousClass9(activity, isImagePost, items, imageCount, aweme, images));
    }

    /* JADX INFO: renamed from: com.qq.xposedtest.DouyinDownloadHook$9, reason: invalid class name */
    class AnonymousClass9 implements Runnable {
        final /* synthetic */ Activity val$activity;
        final /* synthetic */ Object val$aweme;
        final /* synthetic */ int val$imageCount;
        final /* synthetic */ List val$images;
        final /* synthetic */ boolean val$isImagePost;
        final /* synthetic */ String[] val$items;

        AnonymousClass9(Activity activity, boolean z, String[] strArr, int i, Object obj, List list) {
            this.val$activity = activity;
            this.val$isImagePost = z;
            this.val$items = strArr;
            this.val$imageCount = i;
            this.val$aweme = obj;
            this.val$images = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            final AnonymousClass9 anonymousClass9;
            try {
                AlertDialog.Builder title = new AlertDialog.Builder(this.val$activity).setTitle(this.val$isImagePost ? "图文下载" : "视频下载");
                String[] strArr = this.val$items;
                final int i = this.val$imageCount;
                final Activity activity = this.val$activity;
                final Object obj = this.val$aweme;
                final List list = this.val$images;
                anonymousClass9 = this;
                try {
                    title.setItems(strArr, new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.DouyinDownloadHook$9$$ExternalSyntheticLambda0
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            AnonymousClass9.this.lambda$run$0(i, activity, obj, list, dialogInterface, i2);
                        }
                    }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
                } catch (Throwable th) {
                    Throwable t = th;
                    DouyinDownloadHook.this.log("弹窗失败: " + t);
                }
            } catch (Throwable th2) {
                DouyinDownloadHook.this.log("弹窗失败: " + th2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0(int imageCount, Activity activity, Object aweme, List images, DialogInterface dialog, int which) {
            if (imageCount > 1) {
                if (which == 0) {
                    DouyinDownloadHook.this.showImagePickerDialog(activity, aweme, images);
                    return;
                } else if (which == 1) {
                    DouyinDownloadHook.this.downloadImages(activity, aweme, images, null);
                    return;
                } else {
                    DouyinDownloadHook.this.downloadAudio(activity, aweme);
                    return;
                }
            }
            if (imageCount == 1) {
                if (which == 0) {
                    DouyinDownloadHook.this.downloadImages(activity, aweme, images, null);
                    return;
                } else {
                    DouyinDownloadHook.this.downloadAudio(activity, aweme);
                    return;
                }
            }
            if (which == 0) {
                DouyinDownloadHook.this.downloadVideo(activity, aweme);
            } else {
                DouyinDownloadHook.this.downloadAudio(activity, aweme);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [android.app.AlertDialog$Builder] */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v20, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r3v18, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v19, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r42v0 */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r51v0 */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.View, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r9v8, types: [android.view.View, android.widget.LinearLayout] */
    public void showImagePickerDialog(final Activity activity, final Object obj, final List<?> list) {
        int i;
        int size = list.size();
        final boolean[] zArr = new boolean[size];
        final float f = activity.getResources().getDisplayMetrics().density;
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        int iRound = Math.round(f * 12.0f);
        int iRound2 = Math.round(f * 6.0f);
        int iMax = Math.max(Math.round(80.0f * f), Math.min(Math.round(118.0f * f), (int) ((((displayMetrics.widthPixels * 0.8f) - (iRound * 2)) - (iRound2 * 4)) / 3.0f)));
        int iRound3 = Math.round(iMax * 1.15f);
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(iRound, Math.round(f * 8.0f), iRound, Math.round(4.0f * f));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        float f2 = 12.0f;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = Math.round(10.0f * f);
        linearLayout.addView(linearLayout2, layoutParams);
        final TextView textView = new TextView(activity);
        textView.setText("已选 0 / " + size + " 张");
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(null, 1);
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView textView2 = new TextView(activity);
        textView2.setText("全选");
        textView2.setTextSize(2, 13.0f);
        textView2.setTypeface(null, 1);
        textView2.setTextColor(Color.parseColor("#FE2C55"));
        textView2.setPadding(Math.round(f * 12.0f), Math.round(f * 5.0f), Math.round(f * 12.0f), Math.round(f * 5.0f));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#24FE2C55"));
        gradientDrawable.setCornerRadius(Math.round(f * 14.0f));
        textView2.setBackground(gradientDrawable);
        linearLayout2.addView(textView2);
        ScrollView scrollView = new ScrollView(activity);
        int iRound4 = Math.round(displayMetrics.heightPixels * 0.52f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        if (size > 9) {
            layoutParams2.height = iRound4;
        }
        linearLayout.addView(scrollView, layoutParams2);
        LinearLayout linearLayout3 = new LinearLayout(activity);
        linearLayout3.setOrientation(1);
        scrollView.addView(linearLayout3, new FrameLayout.LayoutParams(-1, -2));
        final View[] viewArr = new View[size];
        final TextView[] textViewArr = new TextView[size];
        ImageView[] imageViewArr = new ImageView[size];
        final Button[] buttonArr = new Button[1];
        final int iRound5 = Math.round(8.0f * f);
        final int iMax2 = Math.max(2, Math.round(2.5f * f));
        final int i2 = size;
        int i3 = iRound3;
        int i4 = iRound2;
        boolean z = true;
        final Runnable runnable = new Runnable() { // from class: com.qq.xposedtest.DouyinDownloadHook.10
            @Override // java.lang.Runnable
            public void run() {
                int count = 0;
                for (int i5 = 0; i5 < i2; i5++) {
                    if (zArr[i5]) {
                        count++;
                    }
                    DouyinDownloadHook.this.updateTileState(viewArr[i5], textViewArr[i5], zArr[i5], iRound5, iMax2, f);
                }
                textView.setText("已选 " + count + " / " + i2 + " 张");
                textView2.setText(count == i2 ? "清空" : "全选");
                Button pos = buttonArr[0];
                if (pos != null) {
                    pos.setText("下载已选 (" + count + ")");
                    pos.setAlpha(count > 0 ? 1.0f : 0.45f);
                }
            }
        };
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DouyinDownloadHook.lambda$showImagePickerDialog$1(zArr, i2, runnable, view);
            }
        });
        int i5 = 3;
        int i6 = ((i2 + 3) - 1) / 3;
        int i7 = 0;
        LinearLayout r1 = linearLayout3;
        while (i7 < i6) {
            int i8 = i6;
            LinearLayout linearLayout4 = new LinearLayout(activity);
            int i9 = i7;
            linearLayout4.setOrientation(0);
            TextView[] textViewArr2 = textViewArr;
            int i10 = iMax2;
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            if (i9 > 0) {
                layoutParams3.topMargin = i4;
            }
            r1.addView(linearLayout4, layoutParams3);
            int i11 = 0;
            LinearLayout r2 = r1;
            while (i11 < i5) {
                final int i12 = (i9 * i5) + i11;
                LinearLayout r42 = r2;
                int i13 = i5;
                LinearLayout.LayoutParams layoutParams4 = layoutParams3;
                LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(0, i3, 1.0f);
                if (i11 > 0) {
                    layoutParams5.leftMargin = i4;
                }
                if (i12 < i2) {
                    FrameLayout frameLayout = new FrameLayout(activity);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setColor(Color.parseColor("#252736"));
                    gradientDrawable2.setCornerRadius(iRound5);
                    frameLayout.setBackground(gradientDrawable2);
                    boolean z2 = z;
                    frameLayout.setClipToOutline(z2);
                    frameLayout.setClickable(z2);
                    linearLayout4.addView(frameLayout, layoutParams5);
                    ImageView imageView = new ImageView(activity);
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    frameLayout.addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                    imageViewArr[i12] = imageView;
                    View view = new View(activity);
                    frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
                    viewArr[i12] = view;
                    TextView textView3 = new TextView(activity);
                    textView3.setText(String.valueOf(i12 + 1));
                    textView3.setTextColor(-1);
                    textView3.setTextSize(2, 11.0f);
                    textView3.setTypeface(null, 1);
                    textView3.setPadding(Math.round(f * 6.0f), Math.round(f * 2.0f), Math.round(f * 6.0f), Math.round(f * 2.0f));
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setColor(Color.parseColor("#99000000"));
                    gradientDrawable3.setCornerRadius(Math.round(f * 6.0f));
                    textView3.setBackground(gradientDrawable3);
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, -2, 8388659);
                    layoutParams6.leftMargin = Math.round(f * 5.0f);
                    layoutParams6.topMargin = Math.round(f * 5.0f);
                    frameLayout.addView(textView3, layoutParams6);
                    int iRound6 = Math.round(22.0f * f);
                    TextView textView4 = new TextView(activity);
                    textView4.setGravity(17);
                    textView4.setTextColor(-1);
                    textView4.setTextSize(2, f2);
                    textView4.setTypeface(null, 1);
                    FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(iRound6, iRound6, 8388661);
                    layoutParams7.rightMargin = Math.round(f * 5.0f);
                    layoutParams7.topMargin = Math.round(f * 5.0f);
                    frameLayout.addView(textView4, layoutParams7);
                    textViewArr2[i12] = textView4;
                    frameLayout.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DouyinDownloadHook.lambda$showImagePickerDialog$2(zArr, i12, runnable, view2);
                        }
                    });
                } else {
                    linearLayout4.addView(new View(activity), layoutParams5);
                }
                i11++;
                layoutParams3 = layoutParams4;
                r2 = r42;
                i5 = i13;
                f2 = 12.0f;
                z = true;
            }
            i7 = i9 + 1;
            i6 = i8;
            f2 = 12.0f;
            z = true;
            r1 = r2;
        }
        final int i14 = i2;
        final ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(4);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(activity).setTitle("选择要下载的图片").setView(linearLayout).setPositiveButton("下载已选 (0)", (DialogInterface.OnClickListener) null).setNegativeButton("取消", (DialogInterface.OnClickListener) null).create();
        alertDialogCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DouyinDownloadHook.lambda$showImagePickerDialog$3(atomicBoolean, listSynchronizedList, executorServiceNewFixedThreadPool, dialogInterface);
            }
        });
        alertDialogCreate.show();
        Button button = alertDialogCreate.getButton(-1);
        buttonArr[0] = button;
        runnable.run();
        if (button != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DouyinDownloadHook.this.lambda$showImagePickerDialog$4(i14, zArr, activity, alertDialogCreate, obj, list, view2);
                }
            };
            i = i14;
            button.setOnClickListener(onClickListener);
        } else {
            i = i14;
        }
        final int iMax3 = Math.max(200, Math.min(360, iMax * 2));
        int i15 = 0;
        while (i15 < i) {
            final Object obj2 = list.get(i15);
            final ImageView imageView2 = imageViewArr[i15];
            final AtomicBoolean atomicBoolean2 = atomicBoolean;
            executorServiceNewFixedThreadPool.execute(new Runnable() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    DouyinDownloadHook.this.lambda$showImagePickerDialog$6(atomicBoolean2, obj2, iMax3, listSynchronizedList, activity, imageView2);
                }
            });
            i15++;
        }
    }

    static /* synthetic */ void lambda$showImagePickerDialog$1(boolean[] selected, int total, Runnable refreshAll, View v) {
        int count = 0;
        for (boolean b : selected) {
            if (b) {
                count++;
            }
        }
        boolean next = count < total;
        for (int i = 0; i < total; i++) {
            selected[i] = next;
        }
        refreshAll.run();
    }

    static /* synthetic */ void lambda$showImagePickerDialog$2(boolean[] selected, int idx, Runnable refreshAll, View v) {
        selected[idx] = !selected[idx];
        refreshAll.run();
    }

    static /* synthetic */ void lambda$showImagePickerDialog$3(AtomicBoolean cancelled, List activeCalls, ExecutorService thumbPool, DialogInterface d) {
        cancelled.set(true);
        synchronized (activeCalls) {
            Iterator it = activeCalls.iterator();
            while (it.hasNext()) {
                Call call = (Call) it.next();
                call.cancel();
            }
            activeCalls.clear();
        }
        thumbPool.shutdownNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showImagePickerDialog$4(int total, boolean[] selected, Activity activity, AlertDialog dialog, Object aweme, List images, View v) {
        List<Integer> picked = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            if (selected[i]) {
                picked.add(Integer.valueOf(i));
            }
        }
        if (picked.isEmpty()) {
            toast(activity, "请先勾选要下载的图片");
        } else {
            dialog.dismiss();
            downloadImages(activity, aweme, images, picked);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showImagePickerDialog$6(final AtomicBoolean cancelled, Object img, int targetPx, List activeCalls, Activity activity, final ImageView targetIv) {
        final Bitmap bmp;
        if (!cancelled.get() && (bmp = fetchThumbnail(img, targetPx, cancelled, activeCalls)) != null && !cancelled.get()) {
            activity.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.DouyinDownloadHook$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    DouyinDownloadHook.lambda$showImagePickerDialog$5(cancelled, targetIv, bmp);
                }
            });
        }
    }

    static /* synthetic */ void lambda$showImagePickerDialog$5(AtomicBoolean cancelled, ImageView targetIv, Bitmap bmp) {
        if (!cancelled.get()) {
            targetIv.setImageBitmap(bmp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTileState(View overlay, TextView checkTv, boolean isSelected, int cornerRadius, int strokeWidth, float density) {
        if (overlay == null || checkTv == null) {
            return;
        }
        GradientDrawable ovBg = new GradientDrawable();
        ovBg.setCornerRadius(cornerRadius);
        if (isSelected) {
            ovBg.setColor(Color.parseColor("#28FE2C55"));
            ovBg.setStroke(strokeWidth, Color.parseColor("#FE2C55"));
        } else {
            ovBg.setColor(0);
        }
        overlay.setBackground(ovBg);
        GradientDrawable ckBg = new GradientDrawable();
        ckBg.setShape(1);
        int ckStroke = Math.max(1, Math.round(1.5f * density));
        if (isSelected) {
            ckBg.setColor(Color.parseColor("#FE2C55"));
            ckBg.setStroke(ckStroke, -1);
            checkTv.setText("✓");
        } else {
            ckBg.setColor(Color.parseColor("#66000000"));
            ckBg.setStroke(ckStroke, Color.parseColor("#CCFFFFFF"));
            checkTv.setText("");
        }
        checkTv.setBackground(ckBg);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x012a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0125 A[Catch: all -> 0x016c, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x016c, blocks: (B:77:0x0145, B:69:0x0125, B:63:0x010b, B:49:0x00ec, B:54:0x00f7, B:89:0x016b, B:88:0x0168, B:85:0x0163), top: B:108:0x0145, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0177 A[PHI: r5 r16
  0x0177: PHI (r5v4 'call' okhttp3.Call) = (r5v3 'call' okhttp3.Call), (r5v5 'call' okhttp3.Call) binds: [B:94:0x0175, B:56:0x00fc] A[DONT_GENERATE, DONT_INLINE]
  0x0177: PHI (r16v3 'urls' java.util.List<java.lang.String>) = (r16v1 'urls' java.util.List<java.lang.String>), (r16v15 'urls' java.util.List<java.lang.String>) binds: [B:94:0x0175, B:56:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    private Bitmap fetchThumbnail(Object img, int targetPx, AtomicBoolean cancelled, List<Call> activeCalls) {
        Throwable th;
        DouyinDownloadHook douyinDownloadHook = this;
        List<String> urls = thumbCandidates(img);
        for (String url : urls) {
            if (cancelled.get()) {
                return null;
            }
            Call call = null;
            try {
                Request req = new Request.Builder().url(url).header("User-Agent", "okhttp").build();
                call = douyinDownloadHook.client().newCall(req);
                activeCalls.add(call);
                Response resp = call.execute();
                try {
                    if (!resp.isSuccessful() || resp.body() == null) {
                        if (resp != null) {
                            try {
                                resp.close();
                            } catch (Throwable th2) {
                                if (call != null) {
                                    activeCalls.remove(call);
                                }
                                douyinDownloadHook = this;
                            }
                        }
                        if (call != null) {
                            activeCalls.remove(call);
                            douyinDownloadHook = this;
                        } else {
                            douyinDownloadHook = this;
                        }
                    } else {
                        try {
                            byte[] data = douyinDownloadHook.readBytesCapped(resp.body().byteStream(), 8388608, cancelled);
                            if (data == null || data.length < 16) {
                                if (resp != null) {
                                    resp.close();
                                }
                                if (call != null) {
                                    activeCalls.remove(call);
                                    douyinDownloadHook = this;
                                } else {
                                    douyinDownloadHook = this;
                                }
                            } else if (cancelled.get()) {
                                if (resp != null) {
                                    resp.close();
                                }
                                if (call != null) {
                                    activeCalls.remove(call);
                                    douyinDownloadHook = this;
                                } else {
                                    douyinDownloadHook = this;
                                }
                            } else {
                                String ext = douyinDownloadHook.sniffImageExt(new ByteArrayInputStream(data));
                                if ("vvic".equals(ext)) {
                                    if (resp != null) {
                                        try {
                                            resp.close();
                                        } catch (Throwable th3) {
                                            if (call != null) {
                                                activeCalls.remove(call);
                                            }
                                            douyinDownloadHook = this;
                                        }
                                    }
                                    if (call != null) {
                                        activeCalls.remove(call);
                                    }
                                } else {
                                    BitmapFactory.Options bounds = new BitmapFactory.Options();
                                    bounds.inJustDecodeBounds = true;
                                    BitmapFactory.decodeByteArray(data, 0, data.length, bounds);
                                    if (bounds.outWidth <= 0 || bounds.outHeight <= 0) {
                                        if (resp != null) {
                                            resp.close();
                                        }
                                        if (call != null) {
                                            activeCalls.remove(call);
                                            douyinDownloadHook = this;
                                        } else {
                                            douyinDownloadHook = this;
                                        }
                                    } else {
                                        int sample = 1;
                                        int minDim = Math.min(bounds.outWidth, bounds.outHeight);
                                        while (minDim / (sample * 2) >= targetPx) {
                                            sample *= 2;
                                        }
                                        try {
                                            BitmapFactory.Options opts = new BitmapFactory.Options();
                                            opts.inSampleSize = sample;
                                            opts.inPreferredConfig = Bitmap.Config.RGB_565;
                                            try {
                                                Bitmap bmp = BitmapFactory.decodeByteArray(data, 0, data.length, opts);
                                                if (bmp != null) {
                                                    if (resp != null) {
                                                        resp.close();
                                                    }
                                                    if (call != null) {
                                                        activeCalls.remove(call);
                                                    }
                                                    return bmp;
                                                }
                                                if (resp != null) {
                                                    resp.close();
                                                }
                                                if (call != null) {
                                                    activeCalls.remove(call);
                                                }
                                                douyinDownloadHook = this;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                if (resp != null) {
                                                    throw th;
                                                }
                                                try {
                                                    resp.close();

                                                } catch (Throwable th5) {

                                                    th.addSuppressed(th5);

                                                }

                                                throw th;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            if (resp != null) {
                                                throw th;
                                            }
                                            resp.close();
                                            throw th;
                                        }
                                    }
                                }
                            }
                        } catch (Throwable ignored) {}
                    }
                } catch (Throwable ignored) {}
            } catch (Throwable th9) {
            }
        }
        return null;
    }

    private byte[] readBytesCapped(InputStream in, int maxBytes, AtomicBoolean cancelled) throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream(32768);
        byte[] buf = new byte[8192];
        int total = 0;
        while (true) {
            int n = in.read(buf);
            if (n != -1) {
                if (cancelled.get() || (total = total + n) > maxBytes) {
                    return null;
                }
                bos.write(buf, 0, n);
            } else {
                return bos.toByteArray();
            }
        }
    }

    private List<String> thumbCandidates(Object img) {
        List<String> raw = new ArrayList<>();
        collectUrls(img, "url_list", raw);
        collectUrls(img, "download_url_list", raw);
        collectUrls(img, "watermark_free_download_url_list", raw);
        List<String> out = new ArrayList<>();
        for (String u : raw) {
            if (!u.contains("_vvic~")) {
                addIfNew(out, u);
            }
        }
        for (String u2 : raw) {
            if (u2.contains("_vvic~")) {
                addIfNew(out, forceJpeg(u2));
            }
        }
        Iterator<String> it = raw.iterator();
        while (it.hasNext()) {
            addIfNew(out, stripTplv(it.next()));
        }
        return out;
    }

    private List<?> getImagesList(Object aweme) {
        Object imagesObj = getBySerializedName(aweme, "images");
        if (imagesObj instanceof List) {
            return (List) imagesObj;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadVideo(Activity act, Object aweme) {
        Object video = getBySerializedName(aweme, "video");
        Object playAddr = getBySerializedName(video, "play_addr");
        String url = firstUrl(getBySerializedName(playAddr, "url_list"));
        if (url == null) {
            toast(act, "没找到视频地址");
        } else {
            download(act, url, baseName(aweme) + ".mp4", "video/mp4", MediaKind.VIDEO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadAudio(Activity act, Object aweme) {
        Object music = getBySerializedName(aweme, "music");
        Object playUrl = getBySerializedName(music, "play_url");
        String url = firstUrl(getBySerializedName(playUrl, "url_list"));
        if (url == null) {
            toast(act, "没找到音频地址");
        } else {
            download(act, url, baseName(aweme) + ".mp3", "audio/mpeg", MediaKind.AUDIO);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void downloadImages(Activity act, Object aweme, List<?> images, List<Integer> indices) {
        int ok;
        if (images == null || images.isEmpty()) {
            toast(act, "没找到图片");
            return;
        }
        String base = baseName(aweme);
        if (indices == null) {
            ok = 0;
            for (int idx = 0; idx < ok; idx++) {
                List<String> urls = imageCandidates(images.get(idx));
                if (!urls.isEmpty()) {
                    download(act, urls, base + "_" + idx + ".jpg", "image/jpeg", MediaKind.IMAGE);
                    ok++;
                }
            }
        } else {
            Iterator<Integer> it = indices.iterator();
            int ok2 = 0;
            while (it.hasNext()) {
                int idx2 = it.next().intValue();
                if (idx2 >= 0 && idx2 < images.size()) {
                    List<String> urls2 = imageCandidates(images.get(idx2));
                    if (!urls2.isEmpty()) {
                        download(act, urls2, base + "_" + idx2 + ".jpg", "image/jpeg", MediaKind.IMAGE);
                        ok2++;
                    }
                }
            }
            ok = ok2;
        }
        toast(act, ok > 0 ? "开始下载 " + ok + " 张图片" : "没找到图片地址");
    }

    private List<String> imageCandidates(Object img) {
        List<String> raw = new ArrayList<>();
        collectUrls(img, "watermark_free_download_url_list", raw);
        collectUrls(img, "download_url_list", raw);
        collectUrls(img, "url_list", raw);
        return rankCleanImageUrls(raw, "图片");
    }

    private List<String> rankCleanImageUrls(List<String> raw, String label) {
        List<String> out = new ArrayList<>();
        for (String u : raw) {
            if (!hasWater(u) && !u.contains("_vvic~")) {
                addIfNew(out, u);
            }
        }
        Iterator<String> it = raw.iterator();
        while (it.hasNext()) {
            addIfNew(out, stripTplv(it.next()));
        }
        for (String u2 : raw) {
            if (hasWater(u2)) {
                addIfNew(out, dropWater(u2));
            }
        }
        for (String u3 : raw) {
            if (u3.contains("_vvic~")) {
                addIfNew(out, forceJpeg(u3));
            }
        }
        Iterator<String> it2 = raw.iterator();
        while (it2.hasNext()) {
            addIfNew(out, it2.next());
        }
        if (label != null && !out.isEmpty()) {
            log(label + "候选 " + out.size() + " 个,前 3:");
            for (int i = 0; i < out.size() && i < 3; i++) {
                log("  [" + i + "] " + out.get(i));
            }
        }
        return out;
    }

    private boolean hasWater(String url) {
        return url.contains("-water") || url.contains("water:");
    }

    private String stripTplv(String url) {
        int q = url.indexOf(63);
        String path = q < 0 ? url : url.substring(0, q);
        String query = q < 0 ? "" : url.substring(q);
        int t = path.indexOf("~tplv-");
        if (t >= 0) {
            return path.substring(0, t).replace("_vvic", "") + query;
        }
        return null;
    }

    private String dropWater(String url) {
        int q = url.indexOf(63);
        String path = q < 0 ? url : url.substring(0, q);
        String query = q < 0 ? "" : url.substring(q);
        Matcher m = WATER_TPL.matcher(path);
        if (!m.find()) {
            return null;
        }
        return m.replaceFirst("~tplv-$1:$2:$3:$4") + query;
    }

    private void collectUrls(Object img, String field, List<String> into) {
        Object listObj = getBySerializedName(img, field);
        if (!(listObj instanceof List)) {
            return;
        }
        for (Object o : (List) listObj) {
            if ((o instanceof String) && !((String) o).isEmpty()) {
                into.add((String) o);
            }
        }
    }

    private void addIfNew(List<String> list, String u) {
        if (u != null && !u.isEmpty() && !list.contains(u)) {
            list.add(u);
        }
    }

    private String forceJpeg(String url) {
        int q = url.indexOf(63);
        String path = q < 0 ? url : url.substring(0, q);
        String query = q < 0 ? "" : url.substring(q);
        String path2 = path.replace("_vvic~", "~");
        int dot = path2.lastIndexOf(46);
        int slash = path2.lastIndexOf(47);
        return (dot > slash ? path2.substring(0, dot) + ".jpeg" : path2 + ".jpeg") + query;
    }

    private void download(Activity act, String url, String displayName, String mime, MediaKind kind) {
        download(act, Collections.singletonList(url), displayName, mime, kind);
    }

    private void download(Activity act, final List<String> urls, final String displayName, final String mime, final MediaKind kind) {
        final Context appCtx = act.getApplicationContext();
        final int nid = this.notifyId.incrementAndGet();
        ensureChannel(appCtx);
        notifyProgress(appCtx, nid, displayName, 0, true);
        new Thread(new Runnable() { // from class: com.qq.xposedtest.DouyinDownloadHook.11
            @Override // java.lang.Runnable
            public void run() {
                int i = 0;
                String lastErr = "无可用地址";
                while (i < urls.size()) {
                    String url = (String) urls.get(i);
                    boolean isLast = i == urls.size() - 1;
                    try {
                        Request req = new Request.Builder().url(url).header("User-Agent", "okhttp").build();
                        Response resp = DouyinDownloadHook.this.client().newCall(req).execute();
                        try {
                            if (!resp.isSuccessful() || resp.body() == null) {
                                lastErr = "HTTP " + resp.code();
                                DouyinDownloadHook.this.log("候选 " + i + " 失败(" + lastErr + "): " + url);
                                if (resp != null) {
                                    resp.close();
                                }
                            } else {
                                long total = resp.body().contentLength();
                                InputStream in = new BufferedInputStream(resp.body().byteStream(), 65536);
                                String realName = displayName;
                                String realMime = mime;
                                if (kind == MediaKind.IMAGE) {
                                    String ext = DouyinDownloadHook.this.sniffImageExt(in);
                                    if ("vvic".equals(ext) && !isLast) {
                                        DouyinDownloadHook.this.log("候选 " + i + " 是 vvic,换下一个: " + url);
                                        lastErr = "vvic 无法解码";
                                        if (resp != null) {
                                            resp.close();
                                        }
                                    } else if (ext != null) {
                                        realName = DouyinDownloadHook.this.replaceExt(displayName, ext);
                                        realMime = (String) DouyinDownloadHook.MIME_BY_EXT.get(ext);
                                        if (!"jpg".equals(ext)) {
                                            DouyinDownloadHook.this.log("图片实际格式 " + ext + " -> " + realName);
                                        }
                                    }
                                }
                                final String realName2 = realName;
                                String realMime2 = realMime;
                                Uri saved = DouyinDownloadHook.this.saveToMediaStore(appCtx, in, realName2, realMime2, kind, total, new Prog() { // from class: com.qq.xposedtest.DouyinDownloadHook.11.1
                                    @Override // com.qq.xposedtest.DouyinDownloadHook.Prog
                                    public void on(long read, long tot) {
                                        int pct = tot > 0 ? (int) ((100 * read) / tot) : 0;
                                        DouyinDownloadHook.this.notifyProgress(appCtx, nid, realName2, pct, tot <= 0);
                                    }
                                });
                                if (saved != null) {
                                    DouyinDownloadHook.this.notifyDone(appCtx, nid, realName2, saved, realMime2);
                                } else {
                                    DouyinDownloadHook.this.notifyFailed(appCtx, nid, realName2, "保存失败");
                                }
                                if (resp != null) {
                                    resp.close();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            if (resp != null) {
                                try {
                                    try {
                                        resp.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                } catch (Throwable ignored) {}
                            }
                            throw th;
                        }
                    } catch (Throwable ignored) {}
                    i++;
                }
                DouyinDownloadHook.this.notifyFailed(appCtx, nid, displayName, lastErr);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String sniffImageExt(InputStream in) {
        int r;
        try {
            if (!in.markSupported()) {
                return null;
            }
            in.mark(64);
            byte[] h = new byte[32];
            int n = 0;
            while (n < h.length && (r = in.read(h, n, h.length - n)) >= 0) {
                n += r;
            }
            in.reset();
            if (n < 12) {
                return null;
            }
            if ((h[0] & 255) == 255 && (h[1] & 255) == 216 && (h[2] & 255) == 255) {
                return "jpg";
            }
            if ((h[0] & 255) == 137 && h[1] == 80 && h[2] == 78 && h[3] == 71) {
                return "png";
            }
            if (h[0] == 71 && h[1] == 73 && h[2] == 70) {
                return "gif";
            }
            if (h[0] == 82 && h[1] == 73 && h[2] == 70 && h[3] == 70 && h[8] == 87 && h[9] == 69 && h[10] == 66 && h[11] == 80) {
                return "webp";
            }
            if (h[4] == 102 && h[5] == 116 && h[6] == 121 && h[7] == 112) {
                String brand = new String(h, 8, 4, "ISO-8859-1").toLowerCase();
                if (!brand.startsWith("avif") && !brand.startsWith("avis")) {
                    if (brand.startsWith("vvic")) {
                        return "vvic";
                    }
                    return "heic";
                }
                return "avif";
            }
        } catch (Throwable t) {
            log("格式嗅探失败: " + t);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String replaceExt(String name, String ext) {
        int i = name.lastIndexOf(46);
        return (i <= 0 ? name : name.substring(0, i)) + "." + ext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Uri saveToMediaStore(Context ctx, InputStream in, String displayName, String mime, MediaKind kind, long total, Prog prog) {
        Uri collection;
        String relDir;
        Uri item;
        DouyinDownloadHook douyinDownloadHook;
        ContentResolver resolver = ctx.getContentResolver();
        if (Build.VERSION.SDK_INT >= 29) {
            switch (kind) {
                case VIDEO:
                    Uri collection2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    String relDir2 = Environment.DIRECTORY_DCIM + "/Douyin";
                    collection = collection2;
                    relDir = relDir2;
                    break;
                case AUDIO:
                    Uri collection3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                    String relDir3 = Environment.DIRECTORY_MUSIC + "/Douyin";
                    collection = collection3;
                    relDir = relDir3;
                    break;
                default:
                    Uri collection4 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    collection = collection4;
                    relDir = Environment.DIRECTORY_DCIM + "/Douyin";
                    break;
            }
            ContentValues values = new ContentValues();
            values.put("_display_name", displayName);
            values.put("mime_type", mime);
            values.put("relative_path", relDir);
            values.put("is_pending", (Integer) 1);
            Uri item2 = resolver.insert(collection, values);
            if (item2 == null) {
                return null;
            }
            try {
                OutputStream out = resolver.openOutputStream(item2);
                if (out != null) {
                    item = item2;
                    douyinDownloadHook = this;
                    try {
                        try {
                            douyinDownloadHook.copy(in, out, total, prog);
                            if (out != null) {
                                out.close();
                            }
                            values.clear();
                            values.put("is_pending", (Integer) 0);
                            resolver.update(item, values, null, null);
                            return item;
                        } catch (Throwable th) {
                            if (out == null) {
                                throw th;
                            }
                            try {
                                out.close();

                            } catch (Throwable th2) {

                                th.addSuppressed(th2);

                            }

                            throw th;
                        }
                    } catch (Throwable ignored) {}
                } else {
                    if (out != null) {
                        try {
                            out.close();
                        } catch (Throwable th4) {
                            Throwable t = th4;
                            item = item2;
                            douyinDownloadHook = this;
                        }
                    }
                    return null;
                }
            } catch (Throwable th5) {
                Throwable t = th5;
                item = item2;
                douyinDownloadHook = this;
            }
            douyinDownloadHook.log("写入失败");
            resolver.delete(item, null, null);
            return null;
        }
        try {
            try {
                String pub = kind == MediaKind.AUDIO ? Environment.DIRECTORY_MUSIC : Environment.DIRECTORY_DCIM;
                File dir = new File(Environment.getExternalStoragePublicDirectory(pub), "Douyin");
                if (!dir.exists() && !dir.mkdirs()) {
                    return null;
                }
                File f = new File(dir, displayName);
                OutputStream out2 = new FileOutputStream(f);
                try {
                    try {
                        copy(in, out2, total, prog);
                        out2.close();
                        MediaScannerConnection.scanFile(ctx, new String[]{f.getAbsolutePath()}, new String[]{mime}, null);
                        return Uri.fromFile(f);
                    } catch (Throwable ignored) {}
                } catch (Throwable th7) {
                    try {
                        out2.close();

                    } catch (Throwable th8) {

                        th7.addSuppressed(th8);

                    }

                    throw th7;
                }
            } catch (Throwable ignored) {}
        } catch (Throwable ignored) {}
        log("低版本写入失败");
        return null;
    }

    private void copy(InputStream in, OutputStream out, long total, Prog prog) throws Exception {
        byte[] buf = new byte[8192];
        long read = 0;
        int lastPct = -1;
        long lastAt = 0;
        while (true) {
            int n = in.read(buf);
            if (n == -1) {
                break;
            }
            out.write(buf, 0, n);
            read += (long) n;
            if (prog != null && total > 0) {
                int pct = (int) ((100 * read) / total);
                long now = System.currentTimeMillis();
                if (pct != lastPct && now - lastAt > 300) {
                    lastPct = pct;
                    lastAt = now;
                    prog.on(read, total);
                }
            }
        }
        out.flush();
        if (prog != null) {
            prog.on(read, total > 0 ? total : read);
        }
    }

    private void ensureChannel(Context ctx) {
        if (this.channelReady) {
            return;
        }
        try {
            NotificationManager nm = (NotificationManager) ctx.getSystemService("notification");
            NotificationChannel ch = new NotificationChannel("dy_download", "抖音下载", 2);
            ch.setShowBadge(false);
            nm.createNotificationChannel(ch);
        } catch (Throwable th) {
        }
        this.channelReady = true;
    }

    private Notification.Builder builder(Context ctx) {
        return new Notification.Builder(ctx, "dy_download");
    }

    private void notify(Context ctx, int nid, Notification n) {
        try {
            NotificationManager nm = (NotificationManager) ctx.getSystemService("notification");
            nm.notify(nid, n);
        } catch (Throwable t) {
            log("通知失败: " + t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyProgress(Context ctx, int nid, String name, int pct, boolean indeterminate) {
        Notification n = builder(ctx).setSmallIcon(17301633).setContentTitle("正在下载 " + name).setContentText(indeterminate ? "连接中…" : pct + "%").setOngoing(true).setProgress(100, pct, indeterminate).setOnlyAlertOnce(true).build();
        notify(ctx, nid, n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDone(Context ctx, int nid, String name, Uri uri, String mime) {
        Notification.Builder b = builder(ctx).setSmallIcon(17301634).setContentTitle("下载完成").setContentText(name).setOngoing(false).setAutoCancel(true);
        try {
            Intent view = new Intent("android.intent.action.VIEW");
            view.setDataAndType(uri, mime);
            view.addFlags(268435457);
            int flags = 134217728 | 67108864;
            b.setContentIntent(PendingIntent.getActivity(ctx, nid, view, flags));
        } catch (Throwable th) {
        }
        notify(ctx, nid, b.build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyFailed(Context ctx, int nid, String name, String reason) {
        Notification n = builder(ctx).setSmallIcon(17301634).setContentTitle("下载失败").setContentText(name + "  " + reason).setOngoing(false).setAutoCancel(true).build();
        notify(ctx, nid, n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OkHttpClient client() {
        if (this.http == null) {
            synchronized (this) {
                if (this.http == null) {
                    this.http = new OkHttpClient();
                }
            }
        }
        return this.http;
    }

    private Object deepFindAweme(Object root, int maxDepth) {
        Object obj;
        Object obj2 = null;
        if (root == null) {
            return null;
        }
        IdentityHashMap<Object, Boolean> seen = new IdentityHashMap<>();
        ArrayDeque<Object[]> q = new ArrayDeque<>();
        int i = 0;
        q.add(new Object[]{root, 0});
        int budget = 4000;
        while (!q.isEmpty()) {
            int budget2 = budget - 1;
            if (budget <= 0) {
                return obj2;
            }
            Object[] cur = q.poll();
            Object o = cur[i];
            boolean z = true;
            int d = ((Integer) cur[1]).intValue();
            if (o == null) {
                obj = obj2;
            } else if (seen.containsKey(o)) {
                obj = obj2;
            } else {
                seen.put(o, Boolean.TRUE);
                if (this.awemeCls.isInstance(o)) {
                    return o;
                }
                if (d >= maxDepth) {
                    obj = obj2;
                } else {
                    try {
                        if (o instanceof Collection) {
                            for (Object e : (Collection) o) {
                                q.add(new Object[]{e, Integer.valueOf(d + 1)});
                            }
                            obj = obj2;
                        } else if (o instanceof Map) {
                            for (Object e2 : ((Map) o).values()) {
                                q.add(new Object[]{e2, Integer.valueOf(d + 1)});
                            }
                            obj = obj2;
                        } else if (o instanceof Bundle) {
                            Bundle b = (Bundle) o;
                            for (String k : b.keySet()) {
                                q.add(new Object[]{b.get(k), Integer.valueOf(d + 1)});
                            }
                            obj = obj2;
                        } else if (o.getClass().isArray()) {
                            if (!o.getClass().getComponentType().isPrimitive()) {
                                Object[] arr = (Object[]) o;
                                int length = arr.length;
                                for (int i2 = i; i2 < length; i2++) {
                                    Object e3 = arr[i2];
                                    q.add(new Object[]{e3, Integer.valueOf(d + 1)});
                                }
                            }
                            obj = obj2;
                        } else if (isLeaf(o)) {
                            obj = obj2;
                        } else {
                            Class<?> c = o.getClass();
                            while (c != null && c != Object.class) {
                                Field[] declaredFields = c.getDeclaredFields();
                                int length2 = declaredFields.length;
                                obj = obj2;
                                int i3 = i;
                                while (i3 < length2) {
                                    try {
                                        Field f = declaredFields[i3];
                                        if (!Modifier.isStatic(f.getModifiers())) {
                                            Class<?> ft = f.getType();
                                            if (!ft.isPrimitive()) {
                                                try {
                                                    f.setAccessible(z);
                                                    Object v = f.get(o);
                                                    if (v != null) {
                                                        q.add(new Object[]{v, Integer.valueOf(d + 1)});
                                                    }
                                                } catch (Throwable th) {
                                                }
                                            }
                                        }
                                        i3++;
                                        z = true;
                                    } catch (Throwable th2) {
                                    }
                                }
                                c = c.getSuperclass();
                                obj2 = obj;
                                i = 0;
                                z = true;
                            }
                            obj = obj2;
                        }
                    } catch (Throwable th3) {
                        obj = obj2;
                    }
                }
            }
            budget = budget2;
            obj2 = obj;
            i = 0;
        }
        return obj2;
    }

    private boolean isLeaf(Object o) {
        if ((o instanceof CharSequence) || (o instanceof Number) || (o instanceof Boolean) || (o instanceof Character)) {
            return true;
        }
        String n = o.getClass().getName();
        return n.startsWith("java.") || n.startsWith("android.view.") || n.startsWith("android.widget.") || n.startsWith("android.content.Context") || n.startsWith("android.app.") || n.startsWith("androidx.");
    }

    private boolean isImagePost(Object aweme) {
        Object images = getBySerializedName(aweme, "images");
        return (images instanceof List) && !((List) images).isEmpty();
    }

    private Object getBySerializedName(Object obj, String name) {
        Field f;
        if (obj == null || (f = findFieldBySerializedName(obj.getClass(), name)) == null) {
            return null;
        }
        try {
            return f.get(obj);
        } catch (Throwable th) {
            return null;
        }
    }

    private Field findFieldBySerializedName(Class<?> cls, String name) {
        for (Class<?> c = cls; c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                if (serializedNameMatches(f, name)) {
                    f.setAccessible(true);
                    return f;
                }
            }
        }
        return null;
    }

    private boolean serializedNameMatches(Field f, String name) {
        for (Annotation a : f.getDeclaredAnnotations()) {
            if (a.annotationType().getName().equals("com.google.gson.annotations.SerializedName")) {
                try {
                    Object value = a.annotationType().getMethod("value", new Class[0]).invoke(a, new Object[0]);
                    if (name.equals(value)) {
                        return true;
                    }
                    Object alt = a.annotationType().getMethod("alternate", new Class[0]).invoke(a, new Object[0]);
                    if (alt instanceof String[]) {
                        for (String s : (String[]) alt) {
                            if (name.equals(s)) {
                                return true;
                            }
                        }
                    }
                } catch (Throwable th) {
                }
                return false;
            }
        }
        return false;
    }

    private String firstUrl(Object urlListObj) {
        if (urlListObj instanceof List) {
            for (Object o : (List) urlListObj) {
                if ((o instanceof String) && !((String) o).isEmpty()) {
                    return (String) o;
                }
            }
            return null;
        }
        return null;
    }

    private String baseName(Object aweme) {
        Object aid = getBySerializedName(aweme, "aweme_id");
        String s = aid == null ? null : String.valueOf(aid);
        if (s == null || s.isEmpty() || "null".equals(s)) {
            return "dy_" + System.currentTimeMillis();
        }
        return s;
    }

    private Activity findActivity(Context c) {
        while (c instanceof ContextWrapper) {
            if (c instanceof Activity) {
                return (Activity) c;
            }
            c = ((ContextWrapper) c).getBaseContext();
        }
        return null;
    }

    private void toast(final Activity act, final String msg) {
        if (act == null) {
            return;
        }
        act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.DouyinDownloadHook.13
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(act, msg, 0).show();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String msg) {
        Log.i("DyDownload", msg);
        XposedBridge.log("[DyDownload] " + msg);
    }
}
