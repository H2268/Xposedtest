package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import com.qq.xposedtest.R;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemBloatCleanupHelper.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001a\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016H\u0002J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0018\u001a\u00020\nH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/qq/xposedtest/coloros/SystemBloatCleanupHelper;", "", "<init>", "()V", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "TARGET_PACKAGES", "", "Lkotlin/Pair;", "", "getTARGET_PACKAGES", "()Ljava/util/List;", "bind", "", "act", "Landroid/app/Activity;", "applyDisableOrRestore", "Lcom/qq/xposedtest/coloros/SystemBloatCleanupHelper$ExecSummary;", "disable", "", "checkCurrentStatus", "Lkotlin/Triple;", "runSuScript", "script", "ExecSummary", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SystemBloatCleanupHelper {
    public static final SystemBloatCleanupHelper INSTANCE = new SystemBloatCleanupHelper();
    private static final ExecutorService io = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda6
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return SystemBloatCleanupHelper.io$lambda$1(runnable);
        }
    });
    private static final List<Pair<String, String>> TARGET_PACKAGES = CollectionsKt.listOf(new Pair[]{TuplesKt.to("com.nearme.instant.platform", "快应用中心"), TuplesKt.to("com.oppo.instant.local.service", "快应用本地服务"), TuplesKt.to("com.oppo.ctautoregist", "电信自注册"), TuplesKt.to("com.heytap.pictorial", "乐划锁屏"), TuplesKt.to("com.heytap.vip", "欢太会员"), TuplesKt.to("com.coloros.childrenspace", "儿童空间"), TuplesKt.to("com.coloros.karaoke", "K歌返听"), TuplesKt.to("com.coloros.systemclone", "系统分身"), TuplesKt.to("com.coloros.operationManual", "操作手册"), TuplesKt.to("com.oplus.upgradeguide", "升级向导"), TuplesKt.to("com.oplus.omoji", "Omoji虚拟形象"), TuplesKt.to("com.oplus.beaconlink", "无网畅聊"), TuplesKt.to("com.oplus.logtrial", "日志试用"), TuplesKt.to("com.heytap.mydevices", "设备空间"), TuplesKt.to("com.coloros.sceneservice", "情景服务"), TuplesKt.to("com.oplus.games", "游戏助手"), TuplesKt.to("com.coloros.gamesettings", "游戏设置"), TuplesKt.to("com.oplus.cardigitalkey", "数字车钥匙"), TuplesKt.to("com.oplus.travelengine", "智行引擎"), TuplesKt.to("com.oplus.ohome", "欢太家居"), TuplesKt.to("com.coloros.sharescreen", "屏幕共享"), TuplesKt.to("com.oplus.cast", "投屏"), TuplesKt.to("com.coloros.floatassistant", "悬浮球"), TuplesKt.to("com.oplus.healthservice", "健康服务"), TuplesKt.to("com.oplus.aimemory", "AI记忆"), TuplesKt.to("com.oplus.aiwidgets", "AI卡片")});

    private SystemBloatCleanupHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread io$lambda$1(Runnable r) {
        Thread thread = new Thread(r, "bloat-cleanup");
        thread.setDaemon(true);
        return thread;
    }

    public final List<Pair<String, String>> getTARGET_PACKAGES() {
        return TARGET_PACKAGES;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SystemBloatCleanupHelper.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0082\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/qq/xposedtest/coloros/SystemBloatCleanupHelper$ExecSummary;", "", "rootOk", "", "okCount", "", "missingCount", "totalCount", "errors", "", "", "statusDetail", "<init>", "(ZIIILjava/util/List;Ljava/lang/String;)V", "getRootOk", "()Z", "getOkCount", "()I", "getMissingCount", "getTotalCount", "getErrors", "()Ljava/util/List;", "getStatusDetail", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class ExecSummary {
        private final List<String> errors;
        private final int missingCount;
        private final int okCount;
        private final boolean rootOk;
        private final String statusDetail;
        private final int totalCount;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExecSummary copy$default(ExecSummary execSummary, boolean z, int i, int i2, int i3, List list, String str, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                z = execSummary.rootOk;
            }
            if ((i4 & 2) != 0) {
                i = execSummary.okCount;
            }
            if ((i4 & 4) != 0) {
                i2 = execSummary.missingCount;
            }
            if ((i4 & 8) != 0) {
                i3 = execSummary.totalCount;
            }
            if ((i4 & 16) != 0) {
                list = execSummary.errors;
            }
            if ((i4 & 32) != 0) {
                str = execSummary.statusDetail;
            }
            List list2 = list;
            String str2 = str;
            return execSummary.copy(z, i, i2, i3, list2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean component1() {
            return this.rootOk;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int component2() {
            return this.okCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int component3() {
            return this.missingCount;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int component4() {
            return this.totalCount;
        }

        public final List<String> component5() {
            return this.errors;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String component6() {
            return this.statusDetail;
        }

        public final ExecSummary copy(boolean rootOk, int okCount, int missingCount, int totalCount, List<String> errors, String statusDetail) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            Intrinsics.checkNotNullParameter(statusDetail, "statusDetail");
            return new ExecSummary(rootOk, okCount, missingCount, totalCount, errors, statusDetail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecSummary)) {
                return false;
            }
            ExecSummary execSummary = (ExecSummary) other;
            return this.rootOk == execSummary.rootOk && this.okCount == execSummary.okCount && this.missingCount == execSummary.missingCount && this.totalCount == execSummary.totalCount && Intrinsics.areEqual(this.errors, execSummary.errors) && Intrinsics.areEqual(this.statusDetail, execSummary.statusDetail);
        }

        public int hashCode() {
            return (((((((((Boolean.hashCode(this.rootOk) * 31) + Integer.hashCode(this.okCount)) * 31) + Integer.hashCode(this.missingCount)) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.errors.hashCode()) * 31) + this.statusDetail.hashCode();
        }

        public String toString() {
            return "ExecSummary(rootOk=" + this.rootOk + ", okCount=" + this.okCount + ", missingCount=" + this.missingCount + ", totalCount=" + this.totalCount + ", errors=" + this.errors + ", statusDetail=" + this.statusDetail + ")";
        }

        public ExecSummary(boolean rootOk, int okCount, int missingCount, int totalCount, List<String> errors, String statusDetail) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            Intrinsics.checkNotNullParameter(statusDetail, "statusDetail");
            this.rootOk = rootOk;
            this.okCount = okCount;
            this.missingCount = missingCount;
            this.totalCount = totalCount;
            this.errors = errors;
            this.statusDetail = statusDetail;
        }

        public final boolean getRootOk() {
            return this.rootOk;
        }

        public final int getOkCount() {
            return this.okCount;
        }

        public final int getMissingCount() {
            return this.missingCount;
        }

        public final int getTotalCount() {
            return this.totalCount;
        }

        public final List<String> getErrors() {
            return this.errors;
        }

        public final String getStatusDetail() {
            return this.statusDetail;
        }
    }

    @JvmStatic
    public static final void bind(final Activity act) {
        final MaterialButton disableBtn;
        final MaterialButton checkBtn;
        final MaterialButton restoreBtn;
        Intrinsics.checkNotNullParameter(act, "act");
        final TextView statusTv = (TextView) act.findViewById(R.id.bloat_status);
        if (statusTv == null || (disableBtn = (MaterialButton) act.findViewById(R.id.bloat_disable_btn)) == null || (checkBtn = (MaterialButton) act.findViewById(R.id.bloat_check_btn)) == null || (restoreBtn = (MaterialButton) act.findViewById(R.id.bloat_restore_btn)) == null) {
            return;
        }
        statusTv.setText("涵盖 " + TARGET_PACKAGES.size() + " 个冗余系统应用（快应用/情景服务/设备空间/游戏助手/画报/儿童空间/车钥匙/AI记忆等，已避开强依赖系统服务，保留红外遥控）。\nOTA 系统升级后点下方按钮即可重新一键停用（需 Root）。");
        disableBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemBloatCleanupHelper.bind$lambda$4(statusTv, disableBtn, checkBtn, restoreBtn, act, view);
            }
        });
        checkBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemBloatCleanupHelper.bind$lambda$7(statusTv, disableBtn, checkBtn, restoreBtn, act, view);
            }
        });
        restoreBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SystemBloatCleanupHelper.bind$lambda$11(act, statusTv, disableBtn, checkBtn, restoreBtn, view);
            }
        });
    }

    private static final void bind$setBusy(MaterialButton disableBtn, MaterialButton checkBtn, MaterialButton restoreBtn, boolean busy) {
        disableBtn.setEnabled(!busy);
        checkBtn.setEnabled(!busy);
        restoreBtn.setEnabled(!busy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4(final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn, final Activity $act, View it) {
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, true);
        $statusTv.setText("正在通过 Root 停用 " + TARGET_PACKAGES.size() + " 个冗余系统应用…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                SystemBloatCleanupHelper.bind$lambda$4$lambda$3($act, $statusTv, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn) {
        final ExecSummary summary = INSTANCE.applyDisableOrRestore(true);
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                SystemBloatCleanupHelper.bind$lambda$4$lambda$3$lambda$2($act, $statusTv, summary, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3$lambda$2(Activity $act, TextView $statusTv, ExecSummary $summary, MaterialButton $disableBtn, MaterialButton $checkBtn, MaterialButton $restoreBtn) {
        String toastMsg;
        String str;
        if ($act.isFinishing() || $act.isDestroyed()) {
            return;
        }
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, false);
        $statusTv.setText($summary.getStatusDetail());
        if (!$summary.getRootOk()) {
            toastMsg = "停用失败：无法获取 Root 权限";
        } else if ($summary.getErrors().isEmpty()) {
            int okCount = $summary.getOkCount();
            if ($summary.getMissingCount() > 0) {
                str = "（" + $summary.getMissingCount() + " 个未安装）";
            } else {
                str = "";
            }
            toastMsg = "停用成功：" + okCount + " 个已停用" + str;
        } else {
            toastMsg = "停用完成但有异常：成功 " + $summary.getOkCount() + "/" + $summary.getTotalCount() + "，失败 " + $summary.getErrors().size() + " 项";
        }
        Toast.makeText($act, toastMsg, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7(final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn, final Activity $act, View it) {
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, true);
        $statusTv.setText("正在检测当前停用状态…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                SystemBloatCleanupHelper.bind$lambda$7$lambda$6($act, $statusTv, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7$lambda$6(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn) {
        Triple<Boolean, String, String> tripleCheckCurrentStatus = INSTANCE.checkCurrentStatus();
        final boolean rootOk = tripleCheckCurrentStatus.component1().booleanValue();
        final String detail = tripleCheckCurrentStatus.component2();
        final String toastMsg = tripleCheckCurrentStatus.component3();
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SystemBloatCleanupHelper.bind$lambda$7$lambda$6$lambda$5($act, $statusTv, detail, rootOk, toastMsg, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7$lambda$6$lambda$5(Activity $act, TextView $statusTv, String $detail, boolean $rootOk, String $toastMsg, MaterialButton $disableBtn, MaterialButton $checkBtn, MaterialButton $restoreBtn) {
        if ($act.isFinishing() || $act.isDestroyed()) {
            return;
        }
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, false);
        $statusTv.setText($detail);
        Toast.makeText($act, $rootOk ? $toastMsg : "检测失败：无法获取 Root 权限", 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn, View it) {
        new AlertDialog.Builder($act).setTitle("确认还原？").setMessage("将重新启用全部 " + TARGET_PACKAGES.size() + " 个已停用的系统应用。").setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("还原", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SystemBloatCleanupHelper.bind$lambda$11$lambda$10($statusTv, $disableBtn, $checkBtn, $restoreBtn, $act, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11$lambda$10(final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn, final Activity $act, DialogInterface dialogInterface, int i) {
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, true);
        $statusTv.setText("正在通过 Root 还原系统应用…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SystemBloatCleanupHelper.bind$lambda$11$lambda$10$lambda$9($act, $statusTv, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11$lambda$10$lambda$9(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn) {
        final ExecSummary summary = INSTANCE.applyDisableOrRestore(false);
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.SystemBloatCleanupHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                SystemBloatCleanupHelper.bind$lambda$11$lambda$10$lambda$9$lambda$8($act, $statusTv, summary, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11$lambda$10$lambda$9$lambda$8(Activity $act, TextView $statusTv, ExecSummary $summary, MaterialButton $disableBtn, MaterialButton $checkBtn, MaterialButton $restoreBtn) {
        String toastMsg;
        if ($act.isFinishing() || $act.isDestroyed()) {
            return;
        }
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, false);
        $statusTv.setText($summary.getStatusDetail());
        if (!$summary.getRootOk()) {
            toastMsg = "还原失败：无法获取 Root 权限";
        } else if ($summary.getErrors().isEmpty()) {
            toastMsg = "还原成功：" + $summary.getOkCount() + " 个已恢复启用";
        } else {
            toastMsg = "还原有异常：成功 " + $summary.getOkCount() + "/" + $summary.getTotalCount() + "，失败 " + $summary.getErrors().size() + " 项";
        }
        Toast.makeText($act, toastMsg, 1).show();
    }

    /* JADX WARN: Type inference failed for: r1v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v5 */
    private final ExecSummary applyDisableOrRestore(boolean disable) {
        boolean z = false;
        String script = "";
        Object obj;
        String label;
        int total = TARGET_PACKAGES.size();
        StringBuilder sb = new StringBuilder();
        sb.append("echo ROOT_UID=$(id -u)").append('\n');
        sb.append("ALL_PKGS=$(pm list packages 2>/dev/null)").append('\n');
        Iterator<Pair<String, String>> it = TARGET_PACKAGES.iterator();
        while (it.hasNext()) {
            String strComponent1 = it.next().component1();
            sb.append("if ! echo \"$ALL_PKGS\" | grep -qx \"package:" + strComponent1 + "\"; then echo \"ITEM|SKIP|" + strComponent1 + "|not_installed\"; continue; fi").append('\n');
            if (disable) {
                sb.append("out=$(pm disable-user --user 0 '" + strComponent1 + "' 2>&1); rc=$?; am force-stop '" + strComponent1 + "' >/dev/null 2>&1; echo \"ITEM|$rc|" + strComponent1 + "|$(echo \"$out\" | tr '\\n' ' ')\"").append('\n');
            } else {
                sb.append("out=$(pm enable '" + strComponent1 + "' 2>&1); rc=$?; echo \"ITEM|$rc|" + strComponent1 + "|$(echo \"$out\" | tr '\\n' ' ')\"").append('\n');
            }
        }
        sb.append("exit 0").append('\n');
        String script2 = sb.toString();
        Pair<Boolean, String> pairRunSuScript = runSuScript(script2);
        boolean ok = pairRunSuScript.component1().booleanValue();
        String output = pairRunSuScript.component2();
        List<String> listLines = StringsKt.lines(output);
        int r1 = 0;
        int rc = 1;
        if (ok) {
            List<String> list = listLines;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    if (Intrinsics.areEqual((String) it2.next(), "ROOT_UID=0")) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (!z) {
                int okCount = 0;
                int missingCount = 0;
                List errors = new ArrayList();
                for (String line : listLines) {
                    if (com.qq.xposedtest.KtShim.Strings.startsWith$default(line, "ITEM|", false, 2, (Object) null)) {
                        String[] strArr = new String[rc];
                        strArr[0] = "|";
                        List parts = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) line, strArr, false, 4, 2, (Object) null);
                        if (parts.size() >= 4) {
                            String status = (String) parts.get(rc);
                            String pkg = (String) parts.get(2);
                            String msg = StringsKt.trim((CharSequence) parts.get(3)).toString();
                            if (Intrinsics.areEqual(status, "SKIP")) {
                                missingCount++;
                                r1 = 0;
                                rc = 1;
                            } else {
                                Integer intOrNull = StringsKt.toIntOrNull(status);
                                int rc2 = intOrNull != null ? intOrNull.intValue() : -1;
                                if (rc2 == 0) {
                                    okCount++;
                                    r1 = 0;
                                    rc = 1;
                                } else {
                                    Iterator it3 = TARGET_PACKAGES.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            script = script2;
                                            obj = null;
                                            break;
                                        }
                                        Object next = it3.next();
                                        script = script2;
                                        if (Intrinsics.areEqual(((Pair) next).getFirst(), pkg)) {
                                            obj = next;
                                            break;
                                        }
                                        script2 = script;
                                    }
                                    Pair pair = (Pair) obj;
                                    if (pair == null || (label = (String) pair.getSecond()) == null) {
                                        label = pkg;
                                    }
                                    String status2 = msg;
                                    if (status2.length() == 0) {
                                        status2 = "exit=" + rc2;
                                    }
                                    errors.add(label + ": " + StringsKt.take(status2, 60));
                                }
                            }
                        } else {
                            script = script2;
                        }
                    } else {
                        script = script2;
                    }
                    script2 = script;
                    r1 = 0;
                    rc = 1;
                }
                int total2 = total;
                String verb = disable ? "停用" : "还原";
                StringBuilder sb2 = new StringBuilder();
                if (errors.isEmpty()) {
                    sb2.append(verb + " 完成：" + okCount + " 个应用全部成功");
                    if (missingCount > 0) {
                        sb2.append("（" + missingCount + " 个本机未安装已跳过）");
                    }
                } else {
                    sb2.append(verb + " 完成：成功 " + okCount + "，异常 " + errors.size() + " 项");
                    Iterator it4 = CollectionsKt.take(errors, 5).iterator();
                    while (it4.hasNext()) {
                        sb2.append("\n• ").append((String) it4.next());
                    }
                    if (errors.size() > 5) {
                        sb2.append("\n… 其余 " + (errors.size() - 5) + " 项异常已省略");
                    }
                }
                String detail = sb2.toString();
                return new ExecSummary(true, okCount, missingCount, total2, errors, detail);
            }
        }
        String strTake = StringsKt.take(StringsKt.trim((CharSequence) output).toString(), 160);
        if (strTake.length() == 0) {
            strTake = "su 执行失败或被拒绝";
        }
        String reason = strTake;
        return new ExecSummary(false, 0, 0, total, CollectionsKt.listOf(reason), "Root 权限获取失败：" + reason);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    private final Triple<Boolean, String, String> checkCurrentStatus() {
        boolean z = false;
        String str = "";
        int r16 = 0;
        Object obj;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("echo ROOT_UID=$(id -u)").append('\n');
        sb.append("ALL_PKGS=$(pm list packages 2>/dev/null)").append('\n');
        sb.append("DISABLED_PKGS=$(pm list packages -d 2>/dev/null)").append('\n');
        Iterator<Pair<String, String>> it = TARGET_PACKAGES.iterator();
        while (it.hasNext()) {
            String strComponent1 = it.next().component1();
            sb.append("if ! echo \"$ALL_PKGS\" | grep -qx \"package:" + strComponent1 + "\"; then echo \"PKG|" + strComponent1 + "|missing\"; elif echo \"$DISABLED_PKGS\" | grep -qx \"package:" + strComponent1 + "\"; then echo \"PKG|" + strComponent1 + "|disabled\"; else echo \"PKG|" + strComponent1 + "|enabled\"; fi").append('\n');
        }
        sb.append("exit 0").append('\n');
        String string = sb.toString();
        Pair<Boolean, String> pairRunSuScript = runSuScript(string);
        boolean zBooleanValue = pairRunSuScript.component1().booleanValue();
        String strComponent2 = pairRunSuScript.component2();
        List<String> listLines = StringsKt.lines(strComponent2);
        int r5 = 0;
        if (zBooleanValue) {
            List<String> list = listLines;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    if (Intrinsics.areEqual((String) it2.next(), "ROOT_UID=0")) {
                        z = false;
                        break;
                    }
                }
            } else {
                z = true;
            }
            if (!z) {
                int i = 0;
                int i2 = 0;
                ArrayList arrayList = new ArrayList();
                for (String str3 : listLines) {
                    if (com.qq.xposedtest.KtShim.Strings.startsWith$default(str3, "PKG|", false, 2, (Object) null)) {
                        String[] strArr = new String[1];
                        strArr[0] = "|";
                        List listSplit$default = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) str3, strArr, false, 0, 6, (Object) null);
                        int r17 = r5;
                        if (listSplit$default.size() >= 3) {
                            String str4 = (String) listSplit$default.get(2);
                            if (Intrinsics.areEqual(str4, "disabled")) {
                                i++;
                                r5 = r17;
                            } else if (Intrinsics.areEqual(str4, "missing")) {
                                i2++;
                                r5 = r17;
                            } else {
                                Iterator it3 = TARGET_PACKAGES.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        str = string;
                                        obj = null;
                                        break;
                                    }
                                    Object next = it3.next();
                                    str = string;
                                    if (Intrinsics.areEqual(((Pair) next).getFirst(), listSplit$default.get(1))) {
                                        obj = next;
                                        break;
                                    }
                                    string = str;
                                }
                                Pair pair = (Pair) obj;
                                if (pair == null || (str2 = (String) pair.getSecond()) == null) {
                                    str2 = (String) listSplit$default.get(1);
                                }
                                arrayList.add(str2);
                                r16 = r17;
                            }
                        } else {
                            str = string;
                            r16 = r17;
                        }
                    } else {
                        str = string;
                        r16 = r5;
                    }
                    r5 = r16;
                    string = str;
                }
                int size = TARGET_PACKAGES.size() - i2;
                boolean zIsEmpty = arrayList.isEmpty();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("已停用：" + i + "/" + size);
                if (i2 > 0) {
                    sb2.append("（" + i2 + " 个未安装）");
                }
                if (arrayList.isEmpty()) {
                    sb2.append("\n状态正常：所有目标冗余系统应用均已停用");
                } else {
                    sb2.append("\n仍处于启用状态：" + com.qq.xposedtest.KtShim.Collections.joinToString$default(arrayList, "、", null, null, 0, null, null, 62, null));
                }
                return new Triple<>(true, sb2.toString(), zIsEmpty ? "检测完成：全部 " + i + " 个冗余应用均已停用" : "检测完成：已停用 " + i + "/" + size + "，可点击一键停用");
            }
        }
        String strTake = StringsKt.take(StringsKt.trim((CharSequence) strComponent2).toString(), 120);
        if ((strTake.length() == 0 ? 1 : r5) != 0) {
            strTake = "su 执行失败或被拒绝";
        }
        return new Triple<>(false, "检测失败（无 Root 权限）：" + strTake, "检测失败：无 Root 权限");
    }

    private final Pair<Boolean, String> runSuScript(String script) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            SystemBloatCleanupHelper systemBloatCleanupHelper = this;
            boolean z = true;
            Process processStart = new ProcessBuilder("su").redirectErrorStream(true).start();
            OutputStream outputStream = processStart.getOutputStream();
            Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream(...)");
            Writer outputStreamWriter = new OutputStreamWriter(outputStream, Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            try {
                BufferedWriter bufferedWriter2 = bufferedWriter;
                bufferedWriter2.write(script);
                bufferedWriter2.flush();
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedWriter, null);
                InputStream inputStream = processStart.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, null);
                    if (processStart.waitFor() != 0) {
                        z = false;
                    }
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(TuplesKt.to(Boolean.valueOf(z), text));
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    CloseableKt.closeFinally(bufferedWriter, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th5));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            String message = thM3562exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = thM3562exceptionOrNullimpl.toString();
            }
            objM3559constructorimpl = TuplesKt.to(false, message);
        }
        return (Pair) objM3559constructorimpl;
    }
}
