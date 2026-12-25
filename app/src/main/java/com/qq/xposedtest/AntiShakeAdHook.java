package com.qq.xposedtest;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import android.util.Log;
import com.qq.xposedtest.coloros.ColorOsPrefs;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AntiShakeAdHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/qq/xposedtest/AntiShakeAdHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "shouldSkipPackage", "", "pkg", "", "detectShakeAdReason", "listenerName", "processStartMs", "", "Companion", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AntiShakeAdHook implements IXposedHookLoadPackage {
    private static final long COLD_START_WINDOW_MS = 6000;
    private static final String TAG = "AntiShakeAdHook";
    private static final String[] EXCLUDED_PREFIXES = {"android", "com.android.", "com.oplus.", "com.coloros.", "com.oneplus.", "com.qualcomm.", "com.google.android.gms", "com.qq.xposedtest"};
    private static final Set<String> EXCLUDED_PACKAGES = SetsKt.setOf(new String[]{"com.autonavi.minimap", "com.baidu.BaiduMap", "com.tencent.map"});
    private static final Set<Integer> MOTION_SENSOR_TYPES = SetsKt.setOf(new Integer[]{1, 4, 9, 10, 11, 15, 16, 35});
    private static final String[] AD_KEYWORDS = {"openadsdk", "bytedance.sdk.openadsdk", "pangle", "gromore", "qq.e.comm", "qq.e.ads", "kwad", "opos.mobad", "heytap.msp.mobad", "baidu.mobads", "sigmob", "mbridge", "beizi", "tanx", "anythink", "topon", "jad.core", "jd.ad", "meizu.advertise", "xiaomi.ad", "vivo.mobilead", "huawei.hms.ads", "splash", "shake", "twist"};
    private static final AtomicInteger blockedCount = new AtomicInteger(0);

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        final String pkg = lpparam.packageName;
        Intrinsics.checkNotNull(pkg);
        if (shouldSkipPackage(pkg)) {
            return;
        }
        final long processStartMs = SystemClock.elapsedRealtime();
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final AntiShakeAdHook antiShakeAdHook = this;
            if (XposedBridge.hookAllMethods(XposedHelpers.findClass("android.hardware.SystemSensorManager", lpparam.classLoader), "registerListenerImpl", new XC_MethodHook() { // from class: com.qq.xposedtest.AntiShakeAdHook$handleLoadPackage$1$hooks$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object[] args;
                    String reason;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "global_anti_shake_ad", false, 2, null) && (args = param.args) != null) {
                        Object orNull = ArraysKt.getOrNull(args, 0);
                        SensorEventListener listener = orNull instanceof SensorEventListener ? (SensorEventListener) orNull : null;
                        if (listener == null) {
                            return;
                        }
                        Object orNull2 = ArraysKt.getOrNull(args, 1);
                        Sensor sensor = orNull2 instanceof Sensor ? (Sensor) orNull2 : null;
                        if (sensor != null && AntiShakeAdHook.MOTION_SENSOR_TYPES.contains(Integer.valueOf(sensor.getType()))) {
                            String listenerName = listener.getClass().getName();
                            Intrinsics.checkNotNull(listenerName);
                            if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) listenerName, (CharSequence) "OrientationEventListener", false, 2, (Object) null) || (reason = AntiShakeAdHook.this.detectShakeAdReason(listenerName, processStartMs)) == null) {
                                return;
                            }
                            int count = AntiShakeAdHook.blockedCount.incrementAndGet();
                            Log.i("AntiShakeAdHook", "[" + pkg + "] Blocked shake sensor #" + count + " (" + reason + ") type=" + sensor.getType() + " listener=" + listenerName);
                            param.setResult(false);
                        }
                    }
                }
            }).isEmpty()) {
                Log.w("AntiShakeAdHook", "[" + pkg + "] No registerListenerImpl method found on SystemSensorManager");
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("AntiShakeAdHook", "[" + pkg + "] Hook SystemSensorManager.registerListenerImpl failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
    }

    private final boolean shouldSkipPackage(String pkg) {
        if (EXCLUDED_PACKAGES.contains(pkg)) {
            return true;
        }
        for (String str : EXCLUDED_PREFIXES) {
            if (Intrinsics.areEqual(pkg, str) || com.qq.xposedtest.KtShim.Strings.startsWith$default(pkg, str, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String detectShakeAdReason(String listenerName, long processStartMs) {
        String lowerName = listenerName.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerName, "toLowerCase(...)");
        boolean z = false;
        for (String kw : AD_KEYWORDS) {
            if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) lowerName, (CharSequence) kw, false, 2, (Object) null)) {
                return "listener:" + kw;
            }
        }
        StackTraceElement[] stack = new Throwable().getStackTrace();
        int limit = Math.min(stack.length, 14);
        for (int i = 2; i < limit; i++) {
            String className = stack[i].getClassName();
            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
            String frame = className.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(frame, "toLowerCase(...)");
            if (!com.qq.xposedtest.KtShim.Strings.startsWith$default(frame, "android.", false, 2, (Object) null) && !com.qq.xposedtest.KtShim.Strings.startsWith$default(frame, "java.", false, 2, (Object) null) && !com.qq.xposedtest.KtShim.Strings.startsWith$default(frame, "de.robv.", false, 2, (Object) null) && !com.qq.xposedtest.KtShim.Strings.startsWith$default(frame, "com.qq.xposedtest.", false, 2, (Object) null)) {
                for (String kw2 : AD_KEYWORDS) {
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) frame, (CharSequence) kw2, false, 2, (Object) null)) {
                        return "stack:" + kw2;
                    }
                }
            }
        }
        long elapsed = SystemClock.elapsedRealtime() - processStartMs;
        if (0 <= elapsed && elapsed < 6001) {
            z = true;
        }
        if (z) {
            return "cold_start:" + elapsed + "ms";
        }
        return null;
    }
}
