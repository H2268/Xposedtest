package com.qq.xposedtest.coloros;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.materialswitch.MaterialSwitch;
import com.qq.xposedtest.R;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WirelessAdbHelper.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000eH\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0002R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/qq/xposedtest/coloros/WirelessAdbHelper;", "", "<init>", "()V", "io", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "PORT", "", "bind", "", "act", "Landroid/app/Activity;", "readProp", "", "key", "runSu", "", "cmd", "getWlanIpv4", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WirelessAdbHelper {
    private static final int PORT = 5555;
    public static final WirelessAdbHelper INSTANCE = new WirelessAdbHelper();
    private static final ExecutorService io = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda3
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return WirelessAdbHelper.io$lambda$1(runnable);
        }
    });

    private WirelessAdbHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread io$lambda$1(Runnable r) {
        Thread thread = new Thread(r, "wireless-adb");
        thread.setDaemon(true);
        return thread;
    }

    @JvmStatic
    public static final void bind(final Activity act) {
        final TextView statusTv;
        final MaterialButton copyBtn;
        MaterialButton refreshBtn;
        Intrinsics.checkNotNullParameter(act, "act");
        final MaterialSwitch sw = (MaterialSwitch) act.findViewById(R.id.adb_wifi_switch);
        if (sw == null || (statusTv = (TextView) act.findViewById(R.id.adb_wifi_status)) == null || (copyBtn = (MaterialButton) act.findViewById(R.id.adb_wifi_copy)) == null || (refreshBtn = (MaterialButton) act.findViewById(R.id.adb_wifi_refresh)) == null) {
            return;
        }
        final Ref.BooleanRef programmatic = new Ref.BooleanRef();
        final Ref.ObjectRef currentCmd = new Ref.ObjectRef();
        currentCmd.element = "";
        sw.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda4
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                WirelessAdbHelper.bind$lambda$7(programmatic, sw, statusTv, act, currentCmd, copyBtn, compoundButton, z);
            }
        });
        copyBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WirelessAdbHelper.bind$lambda$8(currentCmd, act, view);
            }
        });
        refreshBtn.setOnClickListener(new View.OnClickListener() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WirelessAdbHelper.bind$refresh(act, currentCmd, programmatic, sw, statusTv, copyBtn);
            }
        });
        bind$refresh(act, currentCmd, programmatic, sw, statusTv, copyBtn);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$refresh(final Activity $act, final Ref.ObjectRef<String> objectRef, final Ref.BooleanRef programmatic, final MaterialSwitch sw, final TextView statusTv, final MaterialButton copyBtn) {
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WirelessAdbHelper.bind$refresh$lambda$4($act, objectRef, programmatic, sw, statusTv, copyBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$refresh$lambda$4(final Activity $act, final Ref.ObjectRef $currentCmd, final Ref.BooleanRef $programmatic, final MaterialSwitch $sw, final TextView $statusTv, final MaterialButton $copyBtn) {
        final String statusText;
        String port = StringsKt.trim((CharSequence) INSTANCE.readProp("service.adb.tcp.port")).toString();
        Integer intOrNull = StringsKt.toIntOrNull(port);
        boolean z = false;
        if (intOrNull != null) {
            if ((intOrNull.intValue() > 0 ? 1 : 0) == 1) {
                z = true;
            }
        }
        final boolean enabled = z;
        String activePort = enabled ? port : "5555";
        String ip = INSTANCE.getWlanIpv4();
        final String cmd = ip != null ? "adb connect " + ip + ":" + activePort : "";
        if (enabled && ip != null) {
            statusText = "已开启 · 端口 " + activePort + "\n连接命令：" + cmd;
        } else if (enabled) {
            statusText = "已开启 · 端口 " + activePort + "（未检测到 Wi-Fi IPv4）";
        } else {
            statusText = ip != null ? "未开启 · 当前 Wi-Fi IP：" + ip + "\n打开开关后可用 " + cmd + " 连接" : "未开启 · 请先连接 Wi-Fi";
        }
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                WirelessAdbHelper.bind$refresh$lambda$4$lambda$3($act, $currentCmd, cmd, $programmatic, $sw, enabled, $statusTv, statusText, $copyBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void bind$refresh$lambda$4$lambda$3(Activity $act, Ref.ObjectRef $currentCmd, String str, Ref.BooleanRef $programmatic, MaterialSwitch $sw, boolean $enabled, TextView $statusTv, String $statusText, MaterialButton $copyBtn) {
        if ($act.isFinishing() || $act.isDestroyed()) {
            return;
        }
        $currentCmd.element = str;
        boolean z = true;
        $programmatic.element = true;
        $sw.setChecked($enabled);
        $programmatic.element = false;
        $statusTv.setText($statusText);
        if (str.length() <= 0) {
            z = false;
        }
        $copyBtn.setEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7(final Ref.BooleanRef $programmatic, final MaterialSwitch $sw, final TextView $statusTv, final Activity $act, final Ref.ObjectRef $currentCmd, final MaterialButton $copyBtn, CompoundButton compoundButton, final boolean checked) {
        if ($programmatic.element) {
            return;
        }
        $sw.setEnabled(false);
        $statusTv.setText(checked ? "正在通过 Root 开启无线调试（5555）…" : "正在关闭无线调试…");
        io.execute(new Runnable() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WirelessAdbHelper.bind$lambda$7$lambda$6(checked, $act, $sw, $currentCmd, $programmatic, $statusTv, $copyBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7$lambda$6(final boolean $checked, final Activity $act, final MaterialSwitch $sw, final Ref.ObjectRef $currentCmd, final Ref.BooleanRef $programmatic, final TextView $statusTv, final MaterialButton $copyBtn) {
        String target = $checked ? "5555" : "-1";
        final boolean ok = INSTANCE.runSu("setprop service.adb.tcp.port " + target + " && stop adbd && start adbd");
        $act.runOnUiThread(new Runnable() { // from class: com.qq.xposedtest.coloros.WirelessAdbHelper$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                WirelessAdbHelper.bind$lambda$7$lambda$6$lambda$5($act, $sw, ok, $checked, $currentCmd, $programmatic, $statusTv, $copyBtn);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$7$lambda$6$lambda$5(Activity $act, MaterialSwitch $sw, boolean $ok, boolean $checked, Ref.ObjectRef $currentCmd, Ref.BooleanRef $programmatic, TextView $statusTv, MaterialButton $copyBtn) {
        if (!$act.isFinishing() && !$act.isDestroyed()) {
            $sw.setEnabled(true);
            if ($ok) {
                Toast.makeText($act, $checked ? "无线调试已开启（端口 5555）" : "无线调试已关闭", 0).show();
            } else {
                Toast.makeText($act, "切换失败：请确认已授予本应用 Root 权限", 1).show();
            }
            bind$refresh($act, $currentCmd, $programmatic, $sw, $statusTv, $copyBtn);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$8(Ref.ObjectRef $currentCmd, Activity $act, View it) {
        if (((CharSequence) $currentCmd.element).length() == 0) {
            return;
        }
        Object systemService = $act.getSystemService("clipboard");
        ClipboardManager cm = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText("adb_connect", (CharSequence) $currentCmd.element));
        }
        Toast.makeText($act, "已复制：" + $currentCmd.element, 0).show();
    }

    private final String readProp(String key) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WirelessAdbHelper wirelessAdbHelper = this;
            Object objInvoke = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, key, "");
            String str = objInvoke instanceof String ? (String) objInvoke : null;
            if (str == null) {
                str = "";
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? "" : objM3559constructorimpl);
    }

    private final boolean runSu(String cmd) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WirelessAdbHelper wirelessAdbHelper = this;
            boolean z = true;
            Process processStart = new ProcessBuilder("su", "-c", cmd).redirectErrorStream(true).start();
            InputStream inputStream = processStart.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                if (processStart.waitFor() != 0) {
                    z = false;
                }
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = false;
        }
        return ((Boolean) objM3559constructorimpl).booleanValue();
    }

    private final String getWlanIpv4() {
        Object objM3559constructorimpl = null;
        String hostAddress;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WirelessAdbHelper wirelessAdbHelper = this;
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return null;
            }
            String str = null;
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if ((inetAddressNextElement instanceof Inet4Address) && !((Inet4Address) inetAddressNextElement).isLoopbackAddress() && (hostAddress = ((Inet4Address) inetAddressNextElement).getHostAddress()) != null) {
                            String name = networkInterfaceNextElement.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (com.qq.xposedtest.KtShim.Strings.startsWith$default(name, "wlan", false, 2, (Object) null)) {
                                return hostAddress;
                            }
                            if (str == null) {
                                str = hostAddress;
                            }
                        }
                    }
                }
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
    }
}
