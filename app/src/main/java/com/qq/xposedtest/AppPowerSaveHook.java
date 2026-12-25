package com.qq.xposedtest;

import android.app.Activity;
import android.app.Application;
import android.app.Instrumentation;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.qq.xposedtest.coloros.ColorOsPrefs;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppPowerSaveHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001c\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019H\u0002J\u0018\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\u0013H\u0002J\b\u0010(\u001a\u00020\u001eH\u0002J\b\u0010)\u001a\u00020\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bRf\u0010\u000e\u001aZ\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0013 \u0011*\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u0012 \u0011*,\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0013 \u0011*\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u0012\u0018\u00010\u00140\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/qq/xposedtest/AppPowerSaveHook;", "Lde/robv/android/xposed/IXposedHookLoadPackage;", "<init>", "()V", "installed", "Ljava/util/concurrent/atomic/AtomicBoolean;", "startedActivities", "Ljava/util/concurrent/atomic/AtomicInteger;", "mainHandler", "Landroid/os/Handler;", "getMainHandler", "()Landroid/os/Handler;", "mainHandler$delegate", "Lkotlin/Lazy;", "trackedSensors", "", "Landroid/hardware/SensorEventListener;", "kotlin.jvm.PlatformType", "", "Lcom/qq/xposedtest/AppPowerSaveHook$SensorReg;", "", "internalSensorOp", "Ljava/lang/ThreadLocal;", "", "currentPkg", "", "bgCleanupRunnable", "Ljava/lang/Runnable;", "isForeground", "handleLoadPackage", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "installGuards", "app", "Landroid/app/Application;", "pkg", "recordSensorReg", "listener", "reg", "pauseMotionSensorsInBackground", "resumePausedMotionSensors", "Companion", "SensorReg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppPowerSaveHook implements IXposedHookLoadPackage {
    /* private */ static final String TAG = "AppPowerSaveHook";
    /* private */ static final Set<String> TARGET_PKGS = SetsKt.setOf(new String[]{"com.xingin.xhs", "tv.danmaku.bili"});
    /* private */ static final Set<Integer> MOTION_SENSOR_TYPES = SetsKt.setOf(new Integer[]{1, 4, 9, 10, 11, 15, 17, 18, 19, 20, 16, 35});
    /* private */ final AtomicBoolean installed = new AtomicBoolean(false);
    /* private */ final AtomicInteger startedActivities = new AtomicInteger(0);

    /* JADX INFO: renamed from: mainHandler$delegate, reason: from kotlin metadata */
    /* private */ final Lazy mainHandler = LazyKt.lazy(new Function0() { // from class: com.qq.xposedtest.AppPowerSaveHook$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppPowerSaveHook.mainHandler_delegate$lambda$0();
        }
    });
    /* private */ final Map<SensorEventListener, List<SensorReg>> trackedSensors = Collections.synchronizedMap(new WeakHashMap());
    /* private */ final ThreadLocal<Boolean> internalSensorOp = new ThreadLocal<>();
    /* private */ String currentPkg = "";
    /* private */ final Runnable bgCleanupRunnable = new Runnable() { // from class: com.qq.xposedtest.AppPowerSaveHook$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            AppPowerSaveHook.this.pauseMotionSensorsInBackground();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AppPowerSaveHook.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JS\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/qq/xposedtest/AppPowerSaveHook$SensorReg;", "", "managerRef", "Ljava/lang/ref/WeakReference;", "Landroid/hardware/SensorManager;", "sensor", "Landroid/hardware/Sensor;", "samplingPeriodUs", "", "maxReportLatencyUs", "handlerRef", "Landroid/os/Handler;", "pausedInBg", "", "<init>", "(Ljava/lang/ref/WeakReference;Landroid/hardware/Sensor;IILjava/lang/ref/WeakReference;Z)V", "getManagerRef", "()Ljava/lang/ref/WeakReference;", "getSensor", "()Landroid/hardware/Sensor;", "getSamplingPeriodUs", "()I", "getMaxReportLatencyUs", "getHandlerRef", "getPausedInBg", "()Z", "setPausedInBg", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class SensorReg {
        private final WeakReference<Handler> handlerRef;
        private final WeakReference<SensorManager> managerRef;
        private final int maxReportLatencyUs;
        private boolean pausedInBg;
        private final int samplingPeriodUs;
        private final Sensor sensor;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SensorReg copy$default(SensorReg sensorReg, WeakReference weakReference, Sensor sensor, int i, int i2, WeakReference weakReference2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                weakReference = sensorReg.managerRef;
            }
            if ((i3 & 2) != 0) {
                sensor = sensorReg.sensor;
            }
            if ((i3 & 4) != 0) {
                i = sensorReg.samplingPeriodUs;
            }
            if ((i3 & 8) != 0) {
                i2 = sensorReg.maxReportLatencyUs;
            }
            if ((i3 & 16) != 0) {
                weakReference2 = sensorReg.handlerRef;
            }
            if ((i3 & 32) != 0) {
                z = sensorReg.pausedInBg;
            }
            WeakReference weakReference3 = weakReference2;
            boolean z2 = z;
            return sensorReg.copy(weakReference, sensor, i, i2, weakReference3, z2);
        }

        public final WeakReference<SensorManager> component1() {
            return this.managerRef;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Sensor component2() {
            return this.sensor;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int component3() {
            return this.samplingPeriodUs;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int component4() {
            return this.maxReportLatencyUs;
        }

        public final WeakReference<Handler> component5() {
            return this.handlerRef;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean component6() {
            return this.pausedInBg;
        }

        public final SensorReg copy(WeakReference<SensorManager> managerRef, Sensor sensor, int samplingPeriodUs, int maxReportLatencyUs, WeakReference<Handler> handlerRef, boolean pausedInBg) {
            Intrinsics.checkNotNullParameter(managerRef, "managerRef");
            Intrinsics.checkNotNullParameter(sensor, "sensor");
            return new SensorReg(managerRef, sensor, samplingPeriodUs, maxReportLatencyUs, handlerRef, pausedInBg);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SensorReg)) {
                return false;
            }
            SensorReg sensorReg = (SensorReg) other;
            return Intrinsics.areEqual(this.managerRef, sensorReg.managerRef) && Intrinsics.areEqual(this.sensor, sensorReg.sensor) && this.samplingPeriodUs == sensorReg.samplingPeriodUs && this.maxReportLatencyUs == sensorReg.maxReportLatencyUs && Intrinsics.areEqual(this.handlerRef, sensorReg.handlerRef) && this.pausedInBg == sensorReg.pausedInBg;
        }

        public int hashCode() {
            return (((((((((this.managerRef.hashCode() * 31) + this.sensor.hashCode()) * 31) + Integer.hashCode(this.samplingPeriodUs)) * 31) + Integer.hashCode(this.maxReportLatencyUs)) * 31) + (this.handlerRef == null ? 0 : this.handlerRef.hashCode())) * 31) + Boolean.hashCode(this.pausedInBg);
        }

        public String toString() {
            return "SensorReg(managerRef=" + this.managerRef + ", sensor=" + this.sensor + ", samplingPeriodUs=" + this.samplingPeriodUs + ", maxReportLatencyUs=" + this.maxReportLatencyUs + ", handlerRef=" + this.handlerRef + ", pausedInBg=" + this.pausedInBg + ")";
        }

        public SensorReg(WeakReference<SensorManager> managerRef, Sensor sensor, int samplingPeriodUs, int maxReportLatencyUs, WeakReference<Handler> weakReference, boolean pausedInBg) {
            Intrinsics.checkNotNullParameter(managerRef, "managerRef");
            Intrinsics.checkNotNullParameter(sensor, "sensor");
            this.managerRef = managerRef;
            this.sensor = sensor;
            this.samplingPeriodUs = samplingPeriodUs;
            this.maxReportLatencyUs = maxReportLatencyUs;
            this.handlerRef = weakReference;
            this.pausedInBg = pausedInBg;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ SensorReg(WeakReference weakReference, Sensor sensor, int i, int i2, WeakReference weakReference2, boolean z, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(weakReference, sensor, i, i2, weakReference2, (i3 & 32) == 0 ? z : false);
        }

        public final WeakReference<SensorManager> getManagerRef() {
            return this.managerRef;
        }

        public final Sensor getSensor() {
            return this.sensor;
        }

        public final int getSamplingPeriodUs() {
            return this.samplingPeriodUs;
        }

        public final int getMaxReportLatencyUs() {
            return this.maxReportLatencyUs;
        }

        public final WeakReference<Handler> getHandlerRef() {
            return this.handlerRef;
        }

        public final boolean getPausedInBg() {
            return this.pausedInBg;
        }

        public final void setPausedInBg(boolean z) {
            this.pausedInBg = z;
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

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isForeground() {
        return this.startedActivities.get() > 0;
    }

    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        final String pkg = lpparam.packageName;
        if (TARGET_PKGS.contains(pkg)) {
            Intrinsics.checkNotNull(pkg);
            this.currentPkg = pkg;
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                final AppPowerSaveHook appPowerSaveHook = this;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(Instrumentation.class, "callApplicationOnCreate", new Object[]{Application.class, new XC_MethodHook() { // from class: com.qq.xposedtest.AppPowerSaveHook$handleLoadPackage$1$1
                    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        Object obj = param.args[0];
                        Application app = obj instanceof Application ? (Application) obj : null;
                        if (app != null && AppPowerSaveHook.this.installed.compareAndSet(false, true)) {
                            AppPowerSaveHook appPowerSaveHook2 = AppPowerSaveHook.this;
                            String str = pkg;
                            Intrinsics.checkNotNull(str);
                            appPowerSaveHook2.installGuards(app, str);
                        }
                    }
                }}));
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                Log.w("AppPowerSaveHook", "[" + pkg + "] Hook callApplicationOnCreate failed: " + thM3562exceptionOrNullimpl.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void installGuards(Application app, final String pkg) {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Object objM3559constructorimpl3 = null;
        app.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.qq.xposedtest.AppPowerSaveHook.installGuards.1
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                int prev = AppPowerSaveHook.this.startedActivities.getAndIncrement();
                if (prev == 0) {
                    AppPowerSaveHook.this.getMainHandler().removeCallbacks(AppPowerSaveHook.this.bgCleanupRunnable);
                    AppPowerSaveHook.this.resumePausedMotionSensors();
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                int cur = RangesKt.coerceAtLeast(AppPowerSaveHook.this.startedActivities.decrementAndGet(), 0);
                if (cur == 0) {
                    AppPowerSaveHook.this.startedActivities.set(0);
                    AppPowerSaveHook.this.getMainHandler().removeCallbacks(AppPowerSaveHook.this.bgCleanupRunnable);
                    AppPowerSaveHook.this.getMainHandler().postDelayed(AppPowerSaveHook.this.bgCleanupRunnable, 3000L);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity a, Bundle b) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity a, Bundle outState) {
                Intrinsics.checkNotNullParameter(a, "a");
                Intrinsics.checkNotNullParameter(outState, "outState");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity a) {
                Intrinsics.checkNotNullParameter(a, "a");
            }
        });
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final AppPowerSaveHook appPowerSaveHook = this;
            XposedBridge.hookAllMethods(SensorManager.class, "registerListener", new XC_MethodHook() { // from class: com.qq.xposedtest.AppPowerSaveHook$installGuards$2$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Object[] args;
                    Object obj;
                    Object obj2;
                    Object obj3;
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (Intrinsics.areEqual(AppPowerSaveHook.this.internalSensorOp.get(), (Object) true) || !ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "power_save_xhs_bili", false, 2, null) || (args = param.args) == null) {
                        return;
                    }
                    int length = args.length;
                    int i = 0;
                    while (true) {
                        if (i < length) {
                            obj = args[i];
                            if (obj instanceof SensorEventListener) {
                                break;
                            } else {
                                i++;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    SensorEventListener listener = obj instanceof SensorEventListener ? (SensorEventListener) obj : null;
                    if (listener == null) {
                        return;
                    }
                    int length2 = args.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            obj2 = args[i2];
                            if (obj2 instanceof Sensor) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    Sensor sensor = obj2 instanceof Sensor ? (Sensor) obj2 : null;
                    if (sensor == null) {
                        return;
                    }
                    Sensor sensor2 = sensor;
                    if (AppPowerSaveHook.MOTION_SENSOR_TYPES.contains(Integer.valueOf(sensor2.getType()))) {
                        String name = listener.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) name, (CharSequence) "OrientationEventListener", false, 2, (Object) null)) {
                            return;
                        }
                        Object obj4 = param.thisObject;
                        SensorManager sm = obj4 instanceof SensorManager ? (SensorManager) obj4 : null;
                        if (sm == null) {
                            return;
                        }
                        Collection arrayList = new ArrayList();
                        for (Object obj5 : args) {
                            if (obj5 instanceof Integer) {
                                arrayList.add(obj5);
                            }
                        }
                        List intArgs = (List) arrayList;
                        Integer num = (Integer) CollectionsKt.getOrNull(intArgs, 0);
                        int samplingUs = num != null ? num.intValue() : 3;
                        Integer num2 = (Integer) CollectionsKt.getOrNull(intArgs, 1);
                        int maxLatencyUs = num2 != null ? num2.intValue() : 0;
                        int length3 = args.length;
                        int i3 = 0;
                        while (true) {
                            if (i3 < length3) {
                                obj3 = args[i3];
                                if (obj3 instanceof Handler) {
                                    break;
                                } else {
                                    i3++;
                                }
                            } else {
                                obj3 = null;
                                break;
                            }
                        }
                        Handler handler = obj3 instanceof Handler ? (Handler) obj3 : null;
                        if (!AppPowerSaveHook.this.isForeground()) {
                            AppPowerSaveHook.this.recordSensorReg(listener, new AppPowerSaveHook.SensorReg(new WeakReference(sm), sensor2, samplingUs, maxLatencyUs, handler != null ? new WeakReference(handler) : null, true));
                            param.setResult(false);
                            Log.i("AppPowerSaveHook", "[" + pkg + "] Blocked bg sensor register: type=" + sensor2.getType());
                            return;
                        }
                        AppPowerSaveHook.this.recordSensorReg(listener, new AppPowerSaveHook.SensorReg(new WeakReference(sm), sensor2, samplingUs, maxLatencyUs, handler != null ? new WeakReference(handler) : null, false));
                    }
                }
            });
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedBridge.hookAllMethods(SensorManager.class, "unregisterListener", new AppPowerSaveHook$installGuards$2$2(appPowerSaveHook)));
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            Log.w("AppPowerSaveHook", "[" + pkg + "] Sensor guard failed: " + thM3562exceptionOrNullimpl.getMessage());
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final AppPowerSaveHook appPowerSaveHook2 = this;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedHelpers.findAndHookMethod(WifiManager.class, "startScan", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.AppPowerSaveHook$installGuards$4$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "power_save_xhs_bili", false, 2, null) && !AppPowerSaveHook.this.isForeground()) {
                        param.setResult(false);
                        Log.i("AppPowerSaveHook", "[" + pkg + "] Blocked bg WifiManager.startScan");
                    }
                }
            }}));
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM3562exceptionOrNullimpl2 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl2);
        if (thM3562exceptionOrNullimpl2 != null) {
            Log.w("AppPowerSaveHook", "[" + pkg + "] Wifi scan guard failed: " + thM3562exceptionOrNullimpl2.getMessage());
        }
        try {
            Result.Companion companion5 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final AppPowerSaveHook appPowerSaveHook3 = this;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(XposedBridge.hookAllMethods(LocationManager.class, "requestLocationUpdates", new XC_MethodHook() { // from class: com.qq.xposedtest.AppPowerSaveHook$installGuards$6$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "power_save_xhs_bili", false, 2, null) && !AppPowerSaveHook.this.isForeground()) {
                        param.setResult((Object) null);
                        Log.i("AppPowerSaveHook", "[" + pkg + "] Blocked bg LocationManager.requestLocationUpdates");
                    }
                }
            }));
        } catch (Throwable th3) {
            Result.Companion companion6 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl3 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
        }
        Throwable thM3562exceptionOrNullimpl3 = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl3);
        if (thM3562exceptionOrNullimpl3 != null) {
            Log.w("AppPowerSaveHook", "[" + pkg + "] Location guard failed: " + thM3562exceptionOrNullimpl3.getMessage());
        }
        Log.i("AppPowerSaveHook", "[" + pkg + "] Lightweight power-save guards installed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSensorReg(SensorEventListener listener, final SensorReg reg) {
        List<SensorReg> arrayList;
        Map<SensorEventListener, List<SensorReg>> trackedSensors = this.trackedSensors;
        Intrinsics.checkNotNullExpressionValue(trackedSensors, "trackedSensors");
        synchronized (trackedSensors) {
            Map<SensorEventListener, List<SensorReg>> trackedSensors2 = this.trackedSensors;
            Intrinsics.checkNotNullExpressionValue(trackedSensors2, "trackedSensors");
            List<SensorReg> list = trackedSensors2.get(listener);
            if (list == null) {
                arrayList = new ArrayList(2);
                trackedSensors2.put(listener, arrayList);
            } else {
                arrayList = list;
            }
            List<SensorReg> list2 = arrayList;
            CollectionsKt.removeAll((List) list2, new Function1() { // from class: com.qq.xposedtest.AppPowerSaveHook$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(AppPowerSaveHook.recordSensorReg$lambda$12$lambda$11(reg, (AppPowerSaveHook.SensorReg) obj));
                }
            });
            list2.add(reg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recordSensorReg$lambda$12$lambda$11(SensorReg $reg, SensorReg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getSensor(), $reg.getSensor());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseMotionSensorsInBackground() {
        boolean z = false;
        List<Pair> snapshot;
        SensorManager sm;
        if (isForeground()) {
            return;
        }
        boolean z2 = false;
        if (!ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "power_save_xhs_bili", false, 2, null)) {
            return;
        }
        int paused = 0;
        Map<SensorEventListener, List<SensorReg>> trackedSensors = this.trackedSensors;
        Intrinsics.checkNotNullExpressionValue(trackedSensors, "trackedSensors");
        synchronized (trackedSensors) {
            Iterable<Map.Entry> iterableEntrySet = (Iterable) this.trackedSensors.entrySet();
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableEntrySet, 10));
            for (Map.Entry entry : iterableEntrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                arrayList.add(TuplesKt.to(key, CollectionsKt.toList((Iterable) value)));
            }
            z = z2;
            snapshot = (List) arrayList;
        }
        this.internalSensorOp.set(true);
        try {
            for (Pair pair : snapshot) {
                SensorEventListener listener = (SensorEventListener) pair.component1();
                List<SensorReg> regs = (List) pair.component2();
                for (SensorReg reg : regs) {
                    if (!reg.getPausedInBg() && (sm = reg.getManagerRef().get()) != null) {
                        try {
                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            AppPowerSaveHook appPowerSaveHook = this;
                            sm.unregisterListener(listener, reg.getSensor());
                            reg.setPausedInBg(true);
                            int paused2 = paused + 1;
                            try {
                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(paused));
                                paused = paused2;
                            } catch (Throwable th) {
                                paused = paused2;
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable ignored) {}
                    }
                }
            }
            this.internalSensorOp.set(Boolean.valueOf(z));
            if (paused > 0) {
                Log.i("AppPowerSaveHook", "[" + this.currentPkg + "] Paused " + paused + " motion sensor(s) in background");
            }
        } catch (Throwable th3) {
            this.internalSensorOp.set(Boolean.valueOf(z));
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumePausedMotionSensors() {
        List<Pair> snapshot;
        SensorManager sm;
        int resumed = 0;
        Map<SensorEventListener, List<SensorReg>> trackedSensors = this.trackedSensors;
        Intrinsics.checkNotNullExpressionValue(trackedSensors, "trackedSensors");
        synchronized (trackedSensors) {
            Iterable<Map.Entry> iterableEntrySet = (Iterable) this.trackedSensors.entrySet();
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableEntrySet, 10));
            for (Map.Entry entry : iterableEntrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                arrayList.add(TuplesKt.to(key, CollectionsKt.toList((Iterable) value)));
            }
            snapshot = (List) arrayList;
        }
        this.internalSensorOp.set(true);
        try {
            for (Pair pair : snapshot) {
                SensorEventListener listener = (SensorEventListener) pair.component1();
                List<SensorReg> regs = (List) pair.component2();
                for (SensorReg reg : regs) {
                    if (reg.getPausedInBg() && (sm = reg.getManagerRef().get()) != null) {
                        try {
                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            AppPowerSaveHook appPowerSaveHook = this;
                            WeakReference<Handler> handlerRef = reg.getHandlerRef();
                            Handler handler = handlerRef != null ? handlerRef.get() : null;
                            if (handler != null) {
                                sm.registerListener(listener, reg.getSensor(), reg.getSamplingPeriodUs(), reg.getMaxReportLatencyUs(), handler);
                            } else {
                                sm.registerListener(listener, reg.getSensor(), reg.getSamplingPeriodUs(), reg.getMaxReportLatencyUs());
                            }
                            reg.setPausedInBg(false);
                            int resumed2 = resumed + 1;
                            try {
                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(resumed));
                                resumed = resumed2;
                            } catch (Throwable th) {
                                resumed = resumed2;
                                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable ignored) {}
                    }
                }
            }
            this.internalSensorOp.set(false);
            if (resumed > 0) {
                Log.i("AppPowerSaveHook", "[" + this.currentPkg + "] Resumed " + resumed + " motion sensor(s) on foreground");
            }
        } catch (Throwable th3) {
            this.internalSensorOp.set(false);
            throw th3;
        }
    }
}
