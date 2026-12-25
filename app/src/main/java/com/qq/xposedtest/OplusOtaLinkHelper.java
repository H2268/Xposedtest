package com.qq.xposedtest;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: OplusOtaLinkHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001&B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0005H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0018\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0005H\u0002J\u0010\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/qq/xposedtest/OplusOtaLinkHelper;", "", "<init>", "()V", "INDEX_URL", "", "OPLUS_USER_ID", "executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "httpClient", "Lokhttp3/OkHttpClient;", "noRedirectClient", "SORT_NAME_REGEX", "Lkotlin/text/Regex;", "VERSION_NUM_REGEX", "DOWNLOAD_CHECK_REGEX", "lastDirectUrl", "bind", "", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "fetchPlk110Versions", "", "parseVersionKey", "", "name", "fetchDirectLink", "Lcom/qq/xposedtest/OplusOtaLinkHelper$DirectLinkResult;", "folderName", "httpGetText", "url", "copyToClipboard", "context", "Landroid/content/Context;", "text", "readSystemProp", "key", "DirectLinkResult", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OplusOtaLinkHelper {
    private static final String INDEX_URL = "https://yun.daxiaamu.com/OnePlus_Roms/%E4%B8%80%E5%8A%A0OnePlus%2015/";
    private static final String OPLUS_USER_ID = "oplus-ota|16002018";
    private static volatile String lastDirectUrl;
    public static final OplusOtaLinkHelper INSTANCE = new OplusOtaLinkHelper();
    private static final ExecutorService executor = Executors.newSingleThreadExecutor();
    private static final OkHttpClient httpClient = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(25, TimeUnit.SECONDS).build();
    private static final OkHttpClient noRedirectClient = httpClient.newBuilder().followRedirects(false).followSslRedirects(false).build();
    private static final Regex SORT_NAME_REGEX = new Regex("data-sort-name=\"([^\"]+)\"");
    private static final Regex VERSION_NUM_REGEX = new Regex("PLK110_(\\d+)\\.(\\d+)\\.(\\d+)\\.(\\d+)");
    private static final Regex DOWNLOAD_CHECK_REGEX = new Regex("https://component-ota[^\"'\\s<>)]+");

    private OplusOtaLinkHelper() {
    }

    @JvmStatic
    public static final void bind(final AppCompatActivity activity) {
        final Button btnLatest;
        final Button btnPick;
        final Button btnOpen;
        Intrinsics.checkNotNullParameter(activity, "activity");
        final TextView statusView = (TextView) activity.findViewById(R.id.ota_status);
        if (statusView == null || (btnLatest = (Button) activity.findViewById(R.id.ota_fetch_latest)) == null || (btnPick = (Button) activity.findViewById(R.id.ota_pick_version)) == null || (btnOpen = (Button) activity.findViewById(R.id.ota_open_browser)) == null) {
            return;
        }
        Button btnLocal = (Button) activity.findViewById(R.id.ota_open_local_install);
        if (btnLocal != null) {
            btnLocal.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OplusOtaLinkHelper.bind$lambda$4(activity, view);
                }
            });
        }
        String systemProp = INSTANCE.readSystemProp("ro.build.display.id");
        if (systemProp.length() == 0) {
            systemProp = Build.DISPLAY;
        }
        final String currentVer = systemProp;
        statusView.setText("当前系统：" + currentVer);
        btnLatest.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OplusOtaLinkHelper.bind$lambda$12(currentVer, activity, btnLatest, btnPick, statusView, btnOpen, view);
            }
        });
        btnPick.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OplusOtaLinkHelper.bind$lambda$16(currentVer, activity, btnLatest, btnPick, statusView, btnOpen, view);
            }
        });
        btnOpen.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OplusOtaLinkHelper.bind$lambda$17(activity, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4(final AppCompatActivity $activity, View it) {
        Object objM3559constructorimpl = null;
        OplusOtaLinkHelper oplusOtaLinkHelper = INSTANCE;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            Intent className = new Intent().setClassName("com.oplus.ota", "com.oplus.otaui.activity.EntryActivity");
            Intrinsics.checkNotNullExpressionValue(className, "setClassName(...)");
            className.addFlags(268435456);
            $activity.startActivity(className);
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = false;
        }
        boolean launched = ((Boolean) objM3559constructorimpl).booleanValue();
        if (!launched) {
            executor.execute(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    OplusOtaLinkHelper.bind$lambda$4$lambda$3($activity);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3(final AppCompatActivity $activity) {
        Object objM3559constructorimpl = null;
        OplusOtaLinkHelper oplusOtaLinkHelper = INSTANCE;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            boolean z = true;
            if (new ProcessBuilder("su", "-c", "am start -n com.oplus.ota/com.oplus.otaui.activity.EntryActivity").start().waitFor() != 0) {
                z = false;
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(z));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = false;
        }
        final boolean ok = ((Boolean) objM3559constructorimpl).booleanValue();
        $activity.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                OplusOtaLinkHelper.bind$lambda$4$lambda$3$lambda$2(ok, $activity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3$lambda$2(boolean $ok, AppCompatActivity $activity) {
        if (!$ok) {
            Toast.makeText($activity, "打开软件更新失败，请手动从设置进入", 0).show();
        }
    }

    static /* synthetic */ void bind$setLoading$default(AppCompatActivity appCompatActivity, Button button, Button button2, TextView textView, boolean z, String str, int i, Object obj) {
        if ((i & 32) != 0) {
            str = null;
        }
        bind$setLoading(appCompatActivity, button, button2, textView, z, str);
    }

    private static final void bind$setLoading(AppCompatActivity $activity, final Button btnLatest, final Button btnPick, final TextView statusView, final boolean loading, final String message) {
        $activity.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                OplusOtaLinkHelper.bind$setLoading$lambda$6(btnLatest, loading, btnPick, message, statusView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$setLoading$lambda$6(Button $btnLatest, boolean $loading, Button $btnPick, String $message, TextView $statusView) {
        $btnLatest.setEnabled(!$loading);
        $btnPick.setEnabled(!$loading);
        if ($message != null) {
            $statusView.setText($message);
        }
    }

    private static final void bind$resolveAndCopy(final String currentVer, final AppCompatActivity $activity, final Button btnLatest, final Button btnPick, final TextView statusView, final Button btnOpen, final String folderName) {
        bind$setLoading($activity, btnLatest, btnPick, statusView, true, "当前系统：" + currentVer + "\n正在解析 " + folderName + " 的官方直链…");
        executor.execute(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                OplusOtaLinkHelper.bind$resolveAndCopy$lambda$10(folderName, $activity, currentVer, btnOpen, statusView, btnLatest, btnPick);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$resolveAndCopy$lambda$10(final String $folderName, final AppCompatActivity $activity, final String $currentVer, final Button $btnOpen, final TextView $statusView, final Button $btnLatest, final Button $btnPick) {
        try {
            final DirectLinkResult result = INSTANCE.fetchDirectLink($folderName);
            lastDirectUrl = result.getDirectUrl();
            $activity.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OplusOtaLinkHelper.bind$resolveAndCopy$lambda$10$lambda$9($activity, result, $btnOpen, $statusView, $btnLatest, $btnPick, $currentVer, $folderName);
                }
            });
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            bind$setLoading($activity, $btnLatest, $btnPick, $statusView, false, "当前系统：" + $currentVer + "\n解析失败：" + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x004f  */
    public static final void bind$resolveAndCopy$lambda$10$lambda$9(AppCompatActivity $activity, DirectLinkResult $result, Button $btnOpen, TextView $statusView, Button $btnLatest, Button $btnPick, String $currentVer, String $folderName) {
        String expireText;
        INSTANCE.copyToClipboard($activity, $result.getDirectUrl());
        $btnOpen.setVisibility(0);
        Long expiresAt = $result.getExpiresAt();
        if (expiresAt != null) {
            expireText = "（有效期至 " + new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date(1000 * expiresAt.longValue())) + "）";
            if (expireText == null) {
                expireText = "";
            }
        } else {
            expireText = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("当前系统：").append($currentVer).append('\n');
        sb.append("已复制直链：").append($folderName).append('\n');
        sb.append("文件：").append($result.getFileName()).append(expireText).append('\n');
        sb.append("请尽快粘贴到浏览器开始下载");
        $statusView.setText(sb.toString());
        Toast.makeText($activity, "官方直链已复制到剪贴板", 0).show();
        $btnLatest.setEnabled(true);
        $btnPick.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$12(final String $currentVer, final AppCompatActivity $activity, final Button $btnLatest, final Button $btnPick, final TextView $statusView, final Button $btnOpen, View it) {
        bind$setLoading($activity, $btnLatest, $btnPick, $statusView, true, "当前系统：" + $currentVer + "\n正在查询一加 15 最新全量包…");
        executor.execute(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                OplusOtaLinkHelper.bind$lambda$12$lambda$11($currentVer, $activity, $btnLatest, $btnPick, $statusView, $btnOpen);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$12$lambda$11(String $currentVer, AppCompatActivity $activity, Button $btnLatest, Button $btnPick, TextView $statusView, Button $btnOpen) {
        try {
            List<String> listFetchPlk110Versions = INSTANCE.fetchPlk110Versions();
            if (listFetchPlk110Versions.isEmpty()) {
                bind$setLoading($activity, $btnLatest, $btnPick, $statusView, false, "当前系统：" + $currentVer + "\n未找到 PLK110 全量包列表");
            } else {
                bind$resolveAndCopy($currentVer, $activity, $btnLatest, $btnPick, $statusView, $btnOpen, (String) CollectionsKt.first((List) listFetchPlk110Versions));
            }
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getSimpleName();
            }
            bind$setLoading($activity, $btnLatest, $btnPick, $statusView, false, "当前系统：" + $currentVer + "\n查询失败：" + message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$16(final String $currentVer, final AppCompatActivity $activity, final Button $btnLatest, final Button $btnPick, final TextView $statusView, final Button $btnOpen, View it) {
        bind$setLoading($activity, $btnLatest, $btnPick, $statusView, true, "当前系统：" + $currentVer + "\n正在拉取版本列表…");
        executor.execute(new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                OplusOtaLinkHelper.bind$lambda$16$lambda$15($activity, $currentVer, $btnLatest, $btnPick, $statusView, $btnOpen);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$16$lambda$15(final AppCompatActivity $activity, String $currentVer, final Button $btnLatest, final Button $btnPick, final TextView $statusView, final Button $btnOpen) {
        final String $currentVer2;
        Button $btnLatest2;
        Button $btnLatest3;
        TextView $statusView2;
        Exception exc;
        try {
            final List<String> listFetchPlk110Versions = INSTANCE.fetchPlk110Versions();
            $currentVer2 = $currentVer;
            try {
                Runnable runnable = new Runnable() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda13
                    @Override // java.lang.Runnable
                    public final void run() {
                        OplusOtaLinkHelper.bind$lambda$16$lambda$15$lambda$14($btnLatest, $btnPick, listFetchPlk110Versions, $statusView, $currentVer2, $activity, $btnOpen);
                    }
                };
                $btnLatest2 = $btnLatest;
                $btnLatest3 = $btnPick;
                $statusView2 = $statusView;
                try {
                    $activity.runOnUiThread(runnable);
                } catch (Exception e) {
                    exc = e;
                    Exception e2 = exc;
                    String message = e2.getMessage();
                    if (message == null) {
                        message = e2.getClass().getSimpleName();
                    }
                    bind$setLoading($activity, $btnLatest2, $btnLatest3, $statusView2, false, "当前系统：" + $currentVer2 + "\n拉取列表失败：" + message);
                }
            } catch (Exception e3) {
                bind$setLoading($activity, $btnLatest, $btnPick, $statusView, false, "当前系统：" + $currentVer + "\n拉取列表失败：" + e3.getMessage());
            }
        } catch (Exception e4) {
            bind$setLoading($activity, $btnLatest, $btnPick, $statusView, false, "当前系统：" + $currentVer + "\n拉取列表失败：" + e4.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$16$lambda$15$lambda$14(final Button $btnLatest, final Button $btnPick, final List $versions, final TextView $statusView, final String $currentVer, final AppCompatActivity $activity, final Button $btnOpen) {
        $btnLatest.setEnabled(true);
        $btnPick.setEnabled(true);
        if ($versions.isEmpty()) {
            $statusView.setText("当前系统：" + $currentVer + "\n未找到 PLK110 全量包列表");
            return;
        }
        $statusView.setText("当前系统：" + $currentVer + "\n共找到 " + $versions.size() + " 个国行版本，请选择");
        new AlertDialog.Builder($activity).setTitle("选择一加 15 国行全量包").setItems((CharSequence[]) $versions.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda14
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                OplusOtaLinkHelper.bind$lambda$16$lambda$15$lambda$14$lambda$13($versions, $currentVer, $activity, $btnLatest, $btnPick, $statusView, $btnOpen, dialogInterface, i);
            }
        }).setNegativeButton("取消", (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$16$lambda$15$lambda$14$lambda$13(List $versions, String $currentVer, AppCompatActivity $activity, Button $btnLatest, Button $btnPick, TextView $statusView, Button $btnOpen, DialogInterface dialogInterface, int which) {
        bind$resolveAndCopy($currentVer, $activity, $btnLatest, $btnPick, $statusView, $btnOpen, (String) $versions.get(which));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$17(AppCompatActivity $activity, View it) {
        String url = lastDirectUrl;
        if (url == null) {
            return;
        }
        try {
            $activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            Toast.makeText($activity, "无法打开浏览器：" + e.getMessage(), 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: OplusOtaLinkHelper.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/qq/xposedtest/OplusOtaLinkHelper$DirectLinkResult;", "", "directUrl", "", "fileName", "expiresAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getDirectUrl", "()Ljava/lang/String;", "getFileName", "getExpiresAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/qq/xposedtest/OplusOtaLinkHelper$DirectLinkResult;", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class DirectLinkResult {
        private final String directUrl;
        private final Long expiresAt;
        private final String fileName;

        public static /* synthetic */ DirectLinkResult copy$default(DirectLinkResult directLinkResult, String str, String str2, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = directLinkResult.directUrl;
            }
            if ((i & 2) != 0) {
                str2 = directLinkResult.fileName;
            }
            if ((i & 4) != 0) {
                l = directLinkResult.expiresAt;
            }
            return directLinkResult.copy(str, str2, l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String component1() {
            return this.directUrl;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String component2() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Long component3() {
            return this.expiresAt;
        }

        public final DirectLinkResult copy(String directUrl, String fileName, Long expiresAt) {
            Intrinsics.checkNotNullParameter(directUrl, "directUrl");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            return new DirectLinkResult(directUrl, fileName, expiresAt);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectLinkResult)) {
                return false;
            }
            DirectLinkResult directLinkResult = (DirectLinkResult) other;
            return Intrinsics.areEqual(this.directUrl, directLinkResult.directUrl) && Intrinsics.areEqual(this.fileName, directLinkResult.fileName) && Intrinsics.areEqual(this.expiresAt, directLinkResult.expiresAt);
        }

        public int hashCode() {
            return (((this.directUrl.hashCode() * 31) + this.fileName.hashCode()) * 31) + (this.expiresAt == null ? 0 : this.expiresAt.hashCode());
        }

        public String toString() {
            return "DirectLinkResult(directUrl=" + this.directUrl + ", fileName=" + this.fileName + ", expiresAt=" + this.expiresAt + ")";
        }

        public DirectLinkResult(String directUrl, String fileName, Long expiresAt) {
            Intrinsics.checkNotNullParameter(directUrl, "directUrl");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            this.directUrl = directUrl;
            this.fileName = fileName;
            this.expiresAt = expiresAt;
        }

        public final String getDirectUrl() {
            return this.directUrl;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final Long getExpiresAt() {
            return this.expiresAt;
        }
    }

    private final List<String> fetchPlk110Versions() throws IOException {
        String html = httpGetText("https://yun.daxiaamu.com/OnePlus_Roms/%E4%B8%80%E5%8A%A0OnePlus%2015/");
        return SequencesKt.toList(SequencesKt.sortedWith(SequencesKt.distinct(SequencesKt.filter(SequencesKt.map(com.qq.xposedtest.KtShim.Regexes.findAll$default(SORT_NAME_REGEX, html, 0, 2, null), new Function1() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OplusOtaLinkHelper.fetchPlk110Versions$lambda$18((MatchResult) obj);
            }
        }), new Function1() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(OplusOtaLinkHelper.fetchPlk110Versions$lambda$19((String) obj));
            }
        })), new Comparator() { // from class: com.qq.xposedtest.OplusOtaLinkHelper$fetchPlk110Versions$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(Object t, Object t2) {
                return ComparisonsKt.compareValues(Long.valueOf(OplusOtaLinkHelper.INSTANCE.parseVersionKey((String) t2)), Long.valueOf(OplusOtaLinkHelper.INSTANCE.parseVersionKey((String) t)));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String fetchPlk110Versions$lambda$18(MatchResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.trim((CharSequence) it.getGroupValues().get(1)).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean fetchPlk110Versions$lambda$19(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (!com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "ColorOS PLK110_", false, 2, (Object) null) || StringsKt.contains((CharSequence) name, (CharSequence) "代用包", true) || com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) name, (CharSequence) "降级包", false, 2, (Object) null) || com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "OFP_", false, 2, (Object) null)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long parseVersionKey(String name) {
        MatchResult m = com.qq.xposedtest.KtShim.Regexes.find$default(VERSION_NUM_REGEX, name, 0, 2, null);
        if (m == null) {
            return 0L;
        }
        Long longOrNull = StringsKt.toLongOrNull(m.getGroupValues().get(1));
        long a = longOrNull != null ? longOrNull.longValue() : 0L;
        Long longOrNull2 = StringsKt.toLongOrNull(m.getGroupValues().get(2));
        long b = longOrNull2 != null ? longOrNull2.longValue() : 0L;
        Long longOrNull3 = StringsKt.toLongOrNull(m.getGroupValues().get(3));
        long c = longOrNull3 != null ? longOrNull3.longValue() : 0L;
        Long longOrNull4 = StringsKt.toLongOrNull(m.getGroupValues().get(4));
        long d = longOrNull4 != null ? longOrNull4.longValue() : 0L;
        return (((((a * 1000) + b) * 1000) + c) * 10000) + d;
    }

    private final DirectLinkResult fetchDirectLink(String folderName) throws IOException {
        String value;
        String checkUrl;
        String encodedFolder = Uri.encode(folderName);
        String pageUrl = "https://yun.daxiaamu.com/OnePlus_Roms/%E4%B8%80%E5%8A%A0OnePlus%2015/" + encodedFolder + "/";
        String html = httpGetText(pageUrl);
        MatchResult matchResultFind$default = com.qq.xposedtest.KtShim.Regexes.find$default(DOWNLOAD_CHECK_REGEX, html, 0, 2, null);
        if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null || (checkUrl = com.qq.xposedtest.KtShim.Strings.replace$default(value, "&amp;", "&", false, 4, (Object) null)) == null) {
            throw new IOException("页面未找到官方 downloadCheck 链接");
        }
        Request headReq = new Request.Builder().url(checkUrl).head().header("userId", "oplus-ota|16002018").build();
        Response responseExecute = noRedirectClient.newCall(headReq).execute();
        try {
            Response response = responseExecute;
            String location = com.qq.xposedtest.KtShim.OkHttp.header$default(response, "Location", null, 2, null);
            int iCode = response.code();
            if (300 <= iCode && iCode < 400) {
                String str = location;
                if (!(str == null || StringsKt.isBlank(str))) {
                    CloseableKt.closeFinally(responseExecute, null);
                    Uri uri = Uri.parse(location);
                    String fileName = uri.getLastPathSegment();
                    if (fileName == null) {
                        fileName = "ota.zip";
                    }
                    String queryParameter = uri.getQueryParameter("Expires");
                    Long expires = queryParameter != null ? StringsKt.toLongOrNull(queryParameter) : null;
                    return new DirectLinkResult(location, fileName, expires);
                }
            }
            throw new IOException("官方接口未返回跳转地址（HTTP " + response.code() + "）");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    private final String httpGetText(String url) throws IOException {
        String strString;
        Request req = new Request.Builder().url(url).header("User-Agent", "Mozilla/5.0 (Linux; Android 15)").build();
        Response responseExecute = httpClient.newCall(req).execute();
        try {
            Response response = responseExecute;
            if (!response.isSuccessful()) {
                throw new IOException("HTTP " + response.code());
            }
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                throw new IOException("空响应");
            }
            CloseableKt.closeFinally(responseExecute, null);
            return strString;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(responseExecute, th);
                throw th2;
            }
        }
    }

    private final void copyToClipboard(Context context, String text) {
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm == null) {
            return;
        }
        cm.setPrimaryClip(ClipData.newPlainText("OPlus OTA Direct Link", text));
    }

    private final String readSystemProp(String key) {
        try {
            Method get = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            Object objInvoke = get.invoke(null, key, "");
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            return str == null ? "" : str;
        } catch (Throwable th) {
            return "";
        }
    }
}
