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

/* JADX INFO: compiled from: AntiFraudCleanupHelper.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001a\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0016H\u0002J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0018\u001a\u00020\nH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/qq/xposedtest/coloros/AntiFraudCleanupHelper;", "", "<init>", "()V", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "TARGET_PACKAGES", "", "Lkotlin/Pair;", "", "TARGET_COMPONENTS", "PRESCAN_KEY", "bind", "", "act", "Landroid/app/Activity;", "applyDisableOrRestore", "Lcom/qq/xposedtest/coloros/AntiFraudCleanupHelper$ExecSummary;", "disable", "", "checkCurrentStatus", "Lkotlin/Triple;", "runSuScript", "script", "ExecSummary", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AntiFraudCleanupHelper {
    private static final String PRESCAN_KEY = "oplus_customize_apk_prescan_switch";
    public static final AntiFraudCleanupHelper INSTANCE = new AntiFraudCleanupHelper();
    private static final ExecutorService io = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda5
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return AntiFraudCleanupHelper.io$lambda$1(runnable);
        }
    });
    private static final List<Pair<String, String>> TARGET_PACKAGES = CollectionsKt.listOf(new Pair[]{TuplesKt.to("com.coloros.securityguard", "安全事件(反诈采集)"), TuplesKt.to("com.oplus.appdetail", "应用安装器(云扫描)"), TuplesKt.to("com.coloros.remoteguardservice", "远程守护"), TuplesKt.to("com.oplus.statistics.rom", "系统统计上报")});
    private static final List<String> TARGET_COMPONENTS = CollectionsKt.listOf(new String[]{"com.coloros.phonemanager/com.oplus.phonemanager.virusdetect.receiver.RealTimeMonitorReceiver", "com.coloros.phonemanager/com.oplus.phonemanager.virusdetect.riskapptips.AppSwitchNotifyReceiver", "com.coloros.phonemanager/com.oplus.phonemanager.virusdetect.riskapptips.RiskAppTipsActivity", "com.coloros.phonemanager/com.oplus.phonemanager.virusdetect.service.AutoTestScanApksService", "com.coloros.phonemanager/com.oplus.phonemanager.adidentify.pullup.RiskPageAppSwitchReceiver", "com.coloros.phonemanager/com.oplus.phonemanager.aivoicecalldetect.receiver.InCallRiskDialogReceiver", "com.coloros.phonemanager/com.oplus.phonemanager.aivoicecalldetect.dialog.FraudRiskDialogActivity", "com.coloros.phonemanager/com.oplus.phonemanager.common.provider.FraudDetectRuleFilePipeProvider", "com.coloros.phonemanager/com.oplus.phonemanager.utfs.service.UtfsCheckService", "com.oplus.safecenter/.accessibility.provider.FraudRiskProvider"});

    private AntiFraudCleanupHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread io$lambda$1(Runnable r) {
        Thread thread = new Thread(r, "antifraud-cleanup");
        thread.setDaemon(true);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AntiFraudCleanupHelper.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/qq/xposedtest/coloros/AntiFraudCleanupHelper$ExecSummary;", "", "rootOk", "", "okCount", "", "totalCount", "errors", "", "", "statusDetail", "<init>", "(ZIILjava/util/List;Ljava/lang/String;)V", "getRootOk", "()Z", "getOkCount", "()I", "getTotalCount", "getErrors", "()Ljava/util/List;", "getStatusDetail", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class ExecSummary {
        private final List<String> errors;
        private final int okCount;
        private final boolean rootOk;
        private final String statusDetail;
        private final int totalCount;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ExecSummary copy$default(ExecSummary execSummary, boolean z, int i, int i2, List list, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                z = execSummary.rootOk;
            }
            if ((i3 & 2) != 0) {
                i = execSummary.okCount;
            }
            if ((i3 & 4) != 0) {
                i2 = execSummary.totalCount;
            }
            if ((i3 & 8) != 0) {
                list = execSummary.errors;
            }
            if ((i3 & 16) != 0) {
                str = execSummary.statusDetail;
            }
            String str2 = str;
            int i4 = i2;
            return execSummary.copy(z, i, i4, list, str2);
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
            return this.totalCount;
        }

        public final List<String> component4() {
            return this.errors;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String component5() {
            return this.statusDetail;
        }

        public final ExecSummary copy(boolean rootOk, int okCount, int totalCount, List<String> errors, String statusDetail) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            Intrinsics.checkNotNullParameter(statusDetail, "statusDetail");
            return new ExecSummary(rootOk, okCount, totalCount, errors, statusDetail);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExecSummary)) {
                return false;
            }
            ExecSummary execSummary = (ExecSummary) other;
            return this.rootOk == execSummary.rootOk && this.okCount == execSummary.okCount && this.totalCount == execSummary.totalCount && Intrinsics.areEqual(this.errors, execSummary.errors) && Intrinsics.areEqual(this.statusDetail, execSummary.statusDetail);
        }

        public int hashCode() {
            return (((((((Boolean.hashCode(this.rootOk) * 31) + Integer.hashCode(this.okCount)) * 31) + Integer.hashCode(this.totalCount)) * 31) + this.errors.hashCode()) * 31) + this.statusDetail.hashCode();
        }

        public String toString() {
            return "ExecSummary(rootOk=" + this.rootOk + ", okCount=" + this.okCount + ", totalCount=" + this.totalCount + ", errors=" + this.errors + ", statusDetail=" + this.statusDetail + ")";
        }

        public ExecSummary(boolean rootOk, int okCount, int totalCount, List<String> errors, String statusDetail) {
            Intrinsics.checkNotNullParameter(errors, "errors");
            Intrinsics.checkNotNullParameter(statusDetail, "statusDetail");
            this.rootOk = rootOk;
            this.okCount = okCount;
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
        final TextView statusTv = (TextView) act.findViewById(R.id.antifraud_status);
        if (statusTv == null || (disableBtn = (MaterialButton) act.findViewById(R.id.antifraud_disable_btn)) == null || (checkBtn = (MaterialButton) act.findViewById(R.id.antifraud_check_btn)) == null || (restoreBtn = (MaterialButton) act.findViewById(R.id.antifraud_restore_btn)) == null) {
            return;
        }
        statusTv.setText("涵盖：" + TARGET_PACKAGES.size() + " 个系统包（安全事件/安装助手/远程守护/统计上报） + " + TARGET_COMPONENTS.size() + " 个手机管家/安全中心反诈监测组件 + 预扫描开关。\nOTA 系统升级后点下方按钮即可重新一键停用（需 Root）。");
        disableBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AntiFraudCleanupHelper.bind$lambda$4(statusTv, disableBtn, checkBtn, restoreBtn, act, view);
            }
        });
        checkBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AntiFraudCleanupHelper.bind$lambda$7(statusTv, disableBtn, checkBtn, restoreBtn, act, view);
            }
        });
        restoreBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AntiFraudCleanupHelper.bind$lambda$11(act, statusTv, disableBtn, checkBtn, restoreBtn, view);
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
        $statusTv.setText("正在通过 Root 停用反诈与监测组件…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AntiFraudCleanupHelper.bind$lambda$4$lambda$3($act, $statusTv, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn) {
        final ExecSummary summary = INSTANCE.applyDisableOrRestore(true);
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AntiFraudCleanupHelper.bind$lambda$4$lambda$3$lambda$2($act, $statusTv, summary, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3$lambda$2(Activity $act, TextView $statusTv, ExecSummary $summary, MaterialButton $disableBtn, MaterialButton $checkBtn, MaterialButton $restoreBtn) {
        String toastMsg;
        if ($act.isFinishing() || $act.isDestroyed()) {
            return;
        }
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, false);
        $statusTv.setText($summary.getStatusDetail());
        if (!$summary.getRootOk()) {
            toastMsg = "停用失败：无法获取 Root 权限，请检查 KernelSU/Magisk 授权";
        } else if ($summary.getErrors().isEmpty()) {
            toastMsg = "停用成功：共 " + $summary.getOkCount() + "/" + $summary.getTotalCount() + " 项全部停用，无异常";
        } else {
            toastMsg = "停用完成但有异常：成功 " + $summary.getOkCount() + "/" + $summary.getTotalCount() + "，失败 " + $summary.getErrors().size() + " 项（" + CollectionsKt.first((List) $summary.getErrors()) + "）";
        }
        Toast.makeText($act, toastMsg, 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7(final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn, final Activity $act, View it) {
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, true);
        $statusTv.setText("正在检测当前停用状态…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AntiFraudCleanupHelper.bind$lambda$7$lambda$6($act, $statusTv, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7$lambda$6(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn) {
        Triple<Boolean, String, String> tripleCheckCurrentStatus = INSTANCE.checkCurrentStatus();
        final boolean rootOk = tripleCheckCurrentStatus.component1().booleanValue();
        final String detail = tripleCheckCurrentStatus.component2();
        final String toastMsg = tripleCheckCurrentStatus.component3();
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AntiFraudCleanupHelper.bind$lambda$7$lambda$6$lambda$5($act, $statusTv, detail, rootOk, toastMsg, $disableBtn, $checkBtn, $restoreBtn);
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
        new AlertDialog.Builder($act).setTitle("确认还原？").setMessage("将重新启用已停用的 4 个系统包、10 个监测组件，并恢复 APK 预扫描开关。").setNegativeButton("取消", (DialogInterface.OnClickListener) null).setPositiveButton("还原", new DialogInterface.OnClickListener() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda10
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                AntiFraudCleanupHelper.bind$lambda$11$lambda$10($statusTv, $disableBtn, $checkBtn, $restoreBtn, $act, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11$lambda$10(final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn, final Activity $act, DialogInterface dialogInterface, int i) {
        bind$setBusy($disableBtn, $checkBtn, $restoreBtn, true);
        $statusTv.setText("正在通过 Root 还原组件状态…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AntiFraudCleanupHelper.bind$lambda$11$lambda$10$lambda$9($act, $statusTv, $disableBtn, $checkBtn, $restoreBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$11$lambda$10$lambda$9(final Activity $act, final TextView $statusTv, final MaterialButton $disableBtn, final MaterialButton $checkBtn, final MaterialButton $restoreBtn) {
        final ExecSummary summary = INSTANCE.applyDisableOrRestore(false);
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.AntiFraudCleanupHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AntiFraudCleanupHelper.bind$lambda$11$lambda$10$lambda$9$lambda$8($act, $statusTv, summary, $disableBtn, $checkBtn, $restoreBtn);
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
            toastMsg = "还原成功：共 " + $summary.getOkCount() + "/" + $summary.getTotalCount() + " 项已恢复启用，无异常";
        } else {
            toastMsg = "还原有异常：成功 " + $summary.getOkCount() + "/" + $summary.getTotalCount() + "，失败 " + $summary.getErrors().size() + " 项（" + CollectionsKt.first((List) $summary.getErrors()) + "）";
        }
        Toast.makeText($act, toastMsg, 1).show();
    }

    private final ExecSummary applyDisableOrRestore(boolean disable) {
        int i;
        Object obj;
        boolean z = false;
        Object next;
        boolean z2 = false;
        int size = TARGET_PACKAGES.size() + TARGET_COMPONENTS.size() + 1;
        StringBuilder sb = new StringBuilder();
        sb.append("echo ROOT_UID=$(id -u)").append('\n');
        Iterator<Pair<String, String>> it = TARGET_PACKAGES.iterator();
        while (it.hasNext()) {
            String strComponent1 = it.next().component1();
            if (disable) {
                sb.append("out=$(pm disable-user --user 0 '" + strComponent1 + "' 2>&1); rc=$?; echo \"ITEM|$rc|pkg:" + strComponent1 + "|$(echo \"$out\" | tr '\\n' ' ')\"").append('\n');
            } else {
                sb.append("out=$(pm enable '" + strComponent1 + "' 2>&1); rc=$?; echo \"ITEM|$rc|pkg:" + strComponent1 + "|$(echo \"$out\" | tr '\\n' ' ')\"").append('\n');
            }
        }
        for (String str : TARGET_COMPONENTS) {
            sb.append("out=$(pm " + (disable ? "disable" : "enable") + " '" + str + "' 2>&1); rc=$?; echo \"ITEM|$rc|comp:" + str + "|$(echo \"$out\" | tr '\\n' ' ')\"").append('\n');
        }
        sb.append("out=$(settings put global oplus_customize_apk_prescan_switch " + (disable ? "0" : "1") + " 2>&1); rc=$?; echo \"ITEM|$rc|setting:oplus_customize_apk_prescan_switch|$(echo \"$out\" | tr '\\n' ' ')\"").append('\n');
        sb.append("exit 0").append('\n');
        String string = sb.toString();
        Pair<Boolean, String> pairRunSuScript = runSuScript(string);
        boolean zBooleanValue = pairRunSuScript.component1().booleanValue();
        String strComponent2 = pairRunSuScript.component2();
        List<String> listLines = StringsKt.lines(strComponent2);
        Iterator it2 = listLines.iterator();
        do {
            i = 2;
            obj = null;
            z = false;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!com.qq.xposedtest.KtShim.Strings.startsWith$default((String) next, "ROOT_UID=", false, 2, (Object) null));
        String str2 = (String) next;
        if (!(zBooleanValue && Intrinsics.areEqual(str2, "ROOT_UID=0"))) {
            String strTake = StringsKt.take(StringsKt.trim((CharSequence) strComponent2).toString(), 160);
            if (strTake.length() == 0) {
                strTake = "su 执行失败或被拒绝";
            }
            String str3 = strTake;
            return new ExecSummary(false, 0, size, CollectionsKt.listOf(str3), "Root 权限获取失败：" + str3);
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (String str4 : listLines) {
            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(str4, "ITEM|", z, i, obj)) {
                z2 = z;
                String[] strArr = new String[1];
                strArr[z2 ? 1 : 0] = "|";
                List listSplit$default = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) str4, strArr, false, 4, 2, (Object) null);
                if (listSplit$default.size() >= 4) {
                    Integer intOrNull = StringsKt.toIntOrNull((String) listSplit$default.get(1));
                    int iIntValue = intOrNull != null ? intOrNull.intValue() : -1;
                    String str5 = (String) listSplit$default.get(i);
                    String string2 = StringsKt.trim((CharSequence) listSplit$default.get(3)).toString();
                    if (iIntValue == 0) {
                        i2++;
                        z = z2;
                        i = 2;
                        obj = null;
                    } else {
                        String strSubstringAfterLast$default = com.qq.xposedtest.KtShim.Strings.substringAfterLast$default(str5, '.', (String) null, 2, (Object) null);
                        String str6 = string2;
                        if ((str6.length() == 0 ? (char) 1 : z2 ? 1 : 0) != 0) {
                            str6 = "exit=" + iIntValue;
                        }
                        arrayList.add(strSubstringAfterLast$default + ": " + StringsKt.take(str6, 80));
                    }
                }
            } else {
                z2 = z;
            }
            z = z2;
            i = 2;
            obj = null;
        }
        if (arrayList.size() + i2 < size) {
            arrayList.add("仅返回 " + (arrayList.size() + i2) + "/" + size + " 条结果，请重试");
        }
        String str7 = disable ? "停用" : "还原";
        StringBuilder sb2 = new StringBuilder();
        if (arrayList.isEmpty()) {
            sb2.append(str7 + " 完成：" + i2 + "/" + size + " 项全部成功，无异常");
        } else {
            sb2.append(str7 + " 完成：成功 " + i2 + "/" + size + "，异常 " + arrayList.size() + " 项");
            Iterator it3 = CollectionsKt.take(arrayList, 5).iterator();
            while (it3.hasNext()) {
                sb2.append("\n• ").append((String) it3.next());
            }
            if (arrayList.size() > 5) {
                sb2.append("\n… 其余 " + (arrayList.size() - 5) + " 项异常已省略");
            }
        }
        return new ExecSummary(true, i2, size, arrayList, sb2.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Triple<Boolean, String, String> checkCurrentStatus() {
        int i;
        boolean z = false;
        Object obj;
        Object[] objArr;
        String str = "";
        int i2 = 0;
        Object obj2 = null;
        Object next;
        String str2;
        StringBuilder sb = new StringBuilder();
        sb.append("echo ROOT_UID=$(id -u)").append('\n');
        sb.append("DISABLED_PKGS=$(pm list packages -d 2>/dev/null)").append('\n');
        Iterator<Pair<String, String>> it = TARGET_PACKAGES.iterator();
        while (it.hasNext()) {
            String strComponent1 = it.next().component1();
            sb.append("if echo \"$DISABLED_PKGS\" | grep -qx \"package:" + strComponent1 + "\"; then echo \"PKG|" + strComponent1 + "|disabled\"; else echo \"PKG|" + strComponent1 + "|enabled\"; fi").append('\n');
        }
        sb.append("PM_DUMP=$(dumpsys package com.coloros.phonemanager 2>/dev/null | sed -n '/disabledComponents:/,/enabledComponents:/p')").append('\n');
        sb.append("SC_DUMP=$(dumpsys package com.oplus.safecenter 2>/dev/null | sed -n '/disabledComponents:/,/enabledComponents:/p')").append('\n');
        Iterator<String> it2 = TARGET_COMPONENTS.iterator();
        while (true) {
            i = 2;
            z = false;
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            String next2 = it2.next();
            String strSubstringAfter$default = com.qq.xposedtest.KtShim.Strings.substringAfter$default(next2, '/', (String) null, 2, (Object) null);
            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(strSubstringAfter$default, ".", false, 2, (Object) null)) {
                strSubstringAfter$default = com.qq.xposedtest.KtShim.Strings.substringBefore$default(next2, '/', (String) null, 2, (Object) null) + strSubstringAfter$default;
            }
            sb.append("if echo \"" + (com.qq.xposedtest.KtShim.Strings.startsWith$default(next2, "com.oplus.safecenter", false, 2, (Object) null) ? "$SC_DUMP" : "$PM_DUMP") + "\" | grep -Fq \"" + strSubstringAfter$default + "\"; then echo \"COMP|" + next2 + "|disabled\"; else echo \"COMP|" + next2 + "|enabled\"; fi").append('\n');
        }
        sb.append("echo \"PRESCAN|$(settings get global oplus_customize_apk_prescan_switch 2>/dev/null)\"").append('\n');
        sb.append("exit 0").append('\n');
        String string = sb.toString();
        Pair<Boolean, String> pairRunSuScript = runSuScript(string);
        boolean zBooleanValue = pairRunSuScript.component1().booleanValue();
        String strComponent2 = pairRunSuScript.component2();
        List<String> listLines = StringsKt.lines(strComponent2);
        int i3 = 1;
        boolean zRootMissing = false;
        if (zBooleanValue) {
            List<String> list = listLines;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        zRootMissing = true;
                        break;
                    }
                    if (Intrinsics.areEqual((String) it3.next(), "ROOT_UID=0")) {
                        zRootMissing = false;
                        break;
                    }
                }
            } else {
                zRootMissing = true;
            }
            if (!zRootMissing) {
                int i4 = 0;
                ArrayList arrayList = new ArrayList();
                int i5 = 0;
                String string2 = "";
                for (String str3 : listLines) {
                    boolean z2 = z;
                    if (com.qq.xposedtest.KtShim.Strings.startsWith$default(str3, "PKG|", z, i, obj)) {
                        String[] strArr = new String[i3];
                        strArr[z2 ? 1 : 0] = "|";
                        List listSplit$default = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) str3, strArr, false, 0, 6, (Object) null);
                        if (listSplit$default.size() < 3) {
                            str = string;
                            i2 = 2;
                            obj2 = null;
                        } else if (Intrinsics.areEqual(listSplit$default.get(i), "disabled")) {
                            i4++;
                            z = z2;
                            i3 = 1;
                            obj = null;
                        } else {
                            Iterator it4 = TARGET_PACKAGES.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    str = string;
                                    next = null;
                                    break;
                                }
                                next = it4.next();
                                str = string;
                                if (Intrinsics.areEqual(((Pair) next).getFirst(), listSplit$default.get(1))) {
                                    break;
                                }
                                string = str;
                            }
                            Pair pair = (Pair) next;
                            if (pair == null || (str2 = (String) pair.getSecond()) == null) {
                                str2 = (String) listSplit$default.get(1);
                            }
                            arrayList.add(str2);
                            i2 = 2;
                            obj2 = null;
                        }
                        i3 = 1;
                        z = false;
                        obj = obj2;
                        string = str;
                        i = i2;
                    } else {
                        str = string;
                        if (com.qq.xposedtest.KtShim.Strings.startsWith$default(str3, "COMP|", z2, 2, (Object) null)) {
                            String[] strArr2 = new String[1];
                            strArr2[z2 ? 1 : 0] = "|";
                            List listSplit$default2 = com.qq.xposedtest.KtShim.Strings.split$default((CharSequence) str3, strArr2, false, 0, 6, (Object) null);
                            if (listSplit$default2.size() < 3 || !Intrinsics.areEqual(listSplit$default2.get(2), "disabled")) {
                                i2 = 2;
                                obj2 = null;
                                i3 = 1;
                                z = false;
                                obj = obj2;
                                string = str;
                                i = i2;
                            } else {
                                i5++;
                                i3 = 1;
                                i = 2;
                                z = false;
                                obj = null;
                                string = str;
                            }
                        } else {
                            i2 = 2;
                            obj2 = null;
                            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(str3, "PRESCAN|", false, 2, (Object) null)) {
                                string2 = StringsKt.trim((CharSequence) com.qq.xposedtest.KtShim.Strings.substringAfter$default(str3, "PRESCAN|", (String) null, 2, (Object) null)).toString();
                                i3 = 1;
                                z = false;
                                obj = null;
                                string = str;
                                i = 2;
                            } else {
                                i3 = 1;
                                z = false;
                                obj = obj2;
                                string = str;
                                i = i2;
                            }
                        }
                    }
                }
                boolean zAreEqual = Intrinsics.areEqual(string2, "0");
                boolean z3 = i4 == TARGET_PACKAGES.size() && i5 == TARGET_COMPONENTS.size() && zAreEqual;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("整包停用：" + i4 + "/" + TARGET_PACKAGES.size() + "  ·  组件停用：" + i5 + "/" + TARGET_COMPONENTS.size());
                sb2.append("\nAPK 预扫描开关：" + (zAreEqual ? "已关闭 (0)" : "未关闭 (" + ((Object) string2) + ")"));
                if (!arrayList.isEmpty()) {
                    sb2.append("\n仍处于启用状态：" + com.qq.xposedtest.KtShim.Collections.joinToString$default(arrayList, "、", null, null, 0, null, null, 62, null));
                } else if (z3) {
                    sb2.append("\n状态正常：所有反诈与监测项均已停用");
                }
                return new Triple<>(true, sb2.toString(), z3 ? "检测完成：全部 " + (TARGET_PACKAGES.size() + TARGET_COMPONENTS.size() + 1) + " 项均已停用" : "检测完成：整包 " + i4 + "/" + TARGET_PACKAGES.size() + "，组件 " + i5 + "/" + TARGET_COMPONENTS.size() + "，可点击一键停用");
            }
        }
        String strTake = StringsKt.take(StringsKt.trim((CharSequence) strComponent2).toString(), 120);
        if (strTake.length() == 0) {
            strTake = "su 执行失败或被拒绝";
        }
        return new Triple<>(false, "检测失败（无 Root 权限）：" + strTake, "检测失败：无 Root 权限");
    }

    private final Pair<Boolean, String> runSuScript(String script) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            AntiFraudCleanupHelper antiFraudCleanupHelper = this;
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
