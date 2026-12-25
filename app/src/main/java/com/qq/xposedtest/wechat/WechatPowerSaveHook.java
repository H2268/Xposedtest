package com.qq.xposedtest.wechat;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.qq.xposedtest.RemotePrefs;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: WechatPowerSaveHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0003\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020\u001dH\u0002J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0010J\u0018\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u0019H\u0002J\b\u0010,\u001a\u00020'H\u0002J\b\u0010-\u001a\u00020'H\u0002Jf\u0010.\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001022\b\u00106\u001a\u0004\u0018\u0001022\b\u00107\u001a\u0004\u0018\u0001022\b\u00108\u001a\u0004\u0018\u0001022\b\u00109\u001a\u0004\u0018\u000102J\u0016\u0010:\u001a\u00020'2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010/\u001a\u000200J\u000e\u0010;\u001a\u00020'2\u0006\u0010/\u001a\u000200J8\u0010<\u001a\u00020'2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u000102H\u0002J\u001a\u0010=\u001a\u00020'2\u0006\u0010/\u001a\u0002002\b\u00106\u001a\u0004\u0018\u000102H\u0002J.\u0010>\u001a\u00020'2\u0006\u0010/\u001a\u0002002\b\u00107\u001a\u0004\u0018\u0001022\b\u00108\u001a\u0004\u0018\u0001022\b\u00109\u001a\u0004\u0018\u000102H\u0002J\u0010\u0010?\u001a\u00020\u001d2\u0006\u0010/\u001a\u000200H\u0002J\u0010\u0010@\u001a\u00020'2\u0006\u0010A\u001a\u00020\"H\u0002J\u001c\u0010B\u001a\u00020'2\u0006\u0010A\u001a\u00020\"2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010DH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000Rf\u0010\u0014\u001aZ\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u0016\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0019 \u0017*\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00180\u0018 \u0017*,\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u0016\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0019 \u0017*\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00180\u0018\u0018\u00010\u001a0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006F"}, d2 = {"Lcom/qq/xposedtest/wechat/WechatPowerSaveHook;", "", "<init>", "()V", "prefs", "Lcom/qq/xposedtest/RemotePrefs;", "mainHandler", "Landroid/os/Handler;", "sensorInstalled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mainInstalled", "appBrandInstalled", "pushInstalled", "startedActivities", "Ljava/util/concurrent/atomic/AtomicInteger;", "appRef", "Landroid/app/Application;", "MOTION_SENSOR_TYPES", "", "", "trackedSensors", "", "Landroid/hardware/SensorEventListener;", "kotlin.jvm.PlatformType", "", "Lcom/qq/xposedtest/wechat/WechatPowerSaveHook$SensorReg;", "", "internalSensorOp", "Ljava/lang/ThreadLocal;", "", "bgCleanupRunnable", "Ljava/lang/Runnable;", "prefBool", "key", "", "def", "isForeground", "isInCallOrVoice", "installSensorGuard", "", "app", "recordSensorReg", "listener", "reg", "pauseMotionSensorsInBackground", "resumePausedMotionSensors", "installMainPowerSave", "cl", "Ljava/lang/ClassLoader;", "appBrandTryPreloadMethod", "Ljava/lang/reflect/Method;", "appBrandPreloadNextMethod", "webViewPreloadMethod", "webViewPreloadEnableMethod", "finderTabPreloadEnableMethod", "matrixTracerStartMethod", "matrixPluginReportMethod", "matrixTrafficStartMethod", "installAppBrandPowerSave", "installPushPowerSave", "installPreloadGuard", "installFinderPreloadGuard", "installMonitorTrim", "hookTrafficStatsReceiver", "logI", "msg", "logE", "t", "", "SensorReg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatPowerSaveHook {
    /* private */ static volatile Application appRef;
    public static final WechatPowerSaveHook INSTANCE = new WechatPowerSaveHook();
    /* private */ static final RemotePrefs prefs = RemotePrefs.INSTANCE.of("wechat_autoreply");
    /* private */ static final Handler mainHandler = new Handler(Looper.getMainLooper());
    /* private */ static final AtomicBoolean sensorInstalled = new AtomicBoolean(false);
    /* private */ static final AtomicBoolean mainInstalled = new AtomicBoolean(false);
    /* private */ static final AtomicBoolean appBrandInstalled = new AtomicBoolean(false);
    /* private */ static final AtomicBoolean pushInstalled = new AtomicBoolean(false);
    /* private */ static final AtomicInteger startedActivities = new AtomicInteger(0);
    /* private */ static final Set<Integer> MOTION_SENSOR_TYPES = SetsKt.setOf(new Integer[]{1, 4, 9, 10, 11, 15, 17, 18, 19, 20, 16, 35});
    /* private */ static final Map<SensorEventListener, List<SensorReg>> trackedSensors = Collections.synchronizedMap(new WeakHashMap());
    /* private */ static final ThreadLocal<Boolean> internalSensorOp = new ThreadLocal<>();
    /* private */ static final Runnable bgCleanupRunnable = new Runnable() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            WechatPowerSaveHook.bgCleanupRunnable$lambda$0();
        }
    };

    /* private */ WechatPowerSaveHook() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WechatPowerSaveHook.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JS\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\bHÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006("}, d2 = {"Lcom/qq/xposedtest/wechat/WechatPowerSaveHook$SensorReg;", "", "managerRef", "Ljava/lang/ref/WeakReference;", "Landroid/hardware/SensorManager;", "sensor", "Landroid/hardware/Sensor;", "samplingPeriodUs", "", "maxReportLatencyUs", "handlerRef", "Landroid/os/Handler;", "pausedInBg", "", "<init>", "(Ljava/lang/ref/WeakReference;Landroid/hardware/Sensor;IILjava/lang/ref/WeakReference;Z)V", "getManagerRef", "()Ljava/lang/ref/WeakReference;", "getSensor", "()Landroid/hardware/Sensor;", "getSamplingPeriodUs", "()I", "getMaxReportLatencyUs", "getHandlerRef", "getPausedInBg", "()Z", "setPausedInBg", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    public static final void bgCleanupRunnable$lambda$0() {
        INSTANCE.pauseMotionSensorsInBackground();
    }

    static /* synthetic */ boolean prefBool$default(WechatPowerSaveHook wechatPowerSaveHook, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return wechatPowerSaveHook.prefBool(str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean prefBool(String key, boolean def) {
        return prefs.getBoolean(key, def);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isForeground() {
        return startedActivities.get() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isInCallOrVoice() {
        Object objM3559constructorimpl = null;
        Object objM3559constructorimpl2 = null;
        Application app = appRef;
        if (app == null) {
            return false;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatPowerSaveHook wechatPowerSaveHook = this;
            Object systemService = app.getSystemService("audio");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(systemService instanceof AudioManager ? (AudioManager) systemService : null);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        AudioManager am = (AudioManager) (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl) ? null : objM3559constructorimpl);
        if (am == null) {
            return false;
        }
        try {
            Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            WechatPowerSaveHook wechatPowerSaveHook2 = this;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(am.getMode()));
        } catch (Throwable th2) {
            Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl2 = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th2));
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl2)) {
            objM3559constructorimpl2 = 0;
        }
        int mode = ((Number) objM3559constructorimpl2).intValue();
        return mode == 2 || mode == 3 || mode == 1;
    }

    public final void installSensorGuard(Application app) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(app, "app");
        if (sensorInstalled.compareAndSet(false, true)) {
            appRef = app;
            app.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installSensorGuard.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    int prev = WechatPowerSaveHook.startedActivities.getAndIncrement();
                    if (prev == 0) {
                        WechatPowerSaveHook.mainHandler.removeCallbacks(WechatPowerSaveHook.bgCleanupRunnable);
                        WechatPowerSaveHook.INSTANCE.resumePausedMotionSensors();
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    int cur = RangesKt.coerceAtLeast(WechatPowerSaveHook.startedActivities.decrementAndGet(), 0);
                    if (cur == 0) {
                        WechatPowerSaveHook.startedActivities.set(0);
                        WechatPowerSaveHook.mainHandler.removeCallbacks(WechatPowerSaveHook.bgCleanupRunnable);
                        WechatPowerSaveHook.mainHandler.postDelayed(WechatPowerSaveHook.bgCleanupRunnable, 3000L);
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
                final WechatPowerSaveHook wechatPowerSaveHook = this;
                XposedBridge.hookAllMethods(SensorManager.class, "registerListener", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installSensorGuard$2$1
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Object[] args;
                        Object obj;
                        Object obj2;
                        Object obj3;
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (Intrinsics.areEqual(WechatPowerSaveHook.internalSensorOp.get(), (Object) true) || !WechatPowerSaveHook.this.prefBool("enhance_ps_sensor", true) || (args = param.args) == null) {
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
                        if (WechatPowerSaveHook.MOTION_SENSOR_TYPES.contains(Integer.valueOf(sensor2.getType()))) {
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
                            if (WechatPowerSaveHook.this.isForeground() || WechatPowerSaveHook.this.isInCallOrVoice()) {
                                WechatPowerSaveHook.this.recordSensorReg(listener, new WechatPowerSaveHook.SensorReg(new WeakReference(sm), sensor2, samplingUs, maxLatencyUs, handler != null ? new WeakReference(handler) : null, false));
                                return;
                            }
                            WechatPowerSaveHook.this.recordSensorReg(listener, new WechatPowerSaveHook.SensorReg(new WeakReference(sm), sensor2, samplingUs, maxLatencyUs, handler != null ? new WeakReference(handler) : null, true));
                            param.setResult(false);
                            WechatPowerSaveHook.this.logI("已拦截后台传感器注册: " + sensor2.getName() + " (type=" + sensor2.getType() + ")");
                        }
                    }
                });
                XposedBridge.hookAllMethods(SensorManager.class, "unregisterListener", new WechatPowerSaveHook$installSensorGuard$2$2());
                XposedHelpers.findAndHookMethod(WifiManager.class, "startScan", new Object[]{new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installSensorGuard$2$3
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (WechatPowerSaveHook.this.prefBool("enhance_ps_sensor", true) && !WechatPowerSaveHook.this.isForeground()) {
                            param.setResult(false);
                            WechatPowerSaveHook.this.logI("已拦截后台 Wi-Fi 扫描");
                        }
                    }
                }});
                wechatPowerSaveHook.logI("后台传感器治理已安装");
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                INSTANCE.logE("后台传感器治理安装失败", thM3562exceptionOrNullimpl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void recordSensorReg(SensorEventListener listener, final SensorReg reg) {
        List<SensorReg> arrayList;
        Map<SensorEventListener, List<SensorReg>> trackedSensors2 = trackedSensors;
        Intrinsics.checkNotNullExpressionValue(trackedSensors2, "trackedSensors");
        synchronized (trackedSensors2) {
            Map<SensorEventListener, List<SensorReg>> trackedSensors3 = trackedSensors;
            Intrinsics.checkNotNullExpressionValue(trackedSensors3, "trackedSensors");
            List<SensorReg> list = trackedSensors3.get(listener);
            if (list == null) {
                arrayList = new ArrayList(2);
                trackedSensors3.put(listener, arrayList);
            } else {
                arrayList = list;
            }
            List<SensorReg> list2 = arrayList;
            CollectionsKt.removeAll((List) list2, new Function1() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(WechatPowerSaveHook.recordSensorReg$lambda$7$lambda$6(reg, (WechatPowerSaveHook.SensorReg) obj));
                }
            });
            list2.add(reg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean recordSensorReg$lambda$7$lambda$6(SensorReg $reg, SensorReg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getSensor(), $reg.getSensor());
    }

    /* private */ final void pauseMotionSensorsInBackground() {
        boolean z = false;
        List<Pair> snapshot;
        SensorManager sm;
        boolean z2 = false;
        boolean z3 = true;
        if (!prefBool("enhance_ps_sensor", true) || isForeground() || isInCallOrVoice()) {
            return;
        }
        int paused = 0;
        Map<SensorEventListener, List<SensorReg>> trackedSensors2 = trackedSensors;
        Intrinsics.checkNotNullExpressionValue(trackedSensors2, "trackedSensors");
        synchronized (trackedSensors2) {
            Iterable<Map.Entry> iterableEntrySet = (Iterable) trackedSensors.entrySet();
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableEntrySet, 10));
            for (Map.Entry entry : iterableEntrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                arrayList.add(TuplesKt.to(key, CollectionsKt.toList((Iterable) value)));
            }
            z = z3;
            snapshot = (List) arrayList;
        }
        internalSensorOp.set(Boolean.valueOf(z));
        try {
            for (Pair pair : snapshot) {
                SensorEventListener listener = (SensorEventListener) pair.component1();
                List<SensorReg> regs = (List) pair.component2();
                for (SensorReg reg : regs) {
                    if (reg.getPausedInBg() || (sm = reg.getManagerRef().get()) == null) {
                    } else {
                        try {
                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            WechatPowerSaveHook wechatPowerSaveHook = this;
                            sm.unregisterListener(listener, reg.getSensor());
                            z2 = z;
                            try {
                                reg.setPausedInBg(z2);
                                int paused2 = paused + 1;
                                try {
                                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(paused));
                                    z = z2;
                                    paused = paused2;
                                } catch (Throwable th) {
                                    paused = paused2;
                                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                                    z = z2;
                                }
                            } catch (Throwable ignored) {}
                        } catch (Throwable th3) {
                            Throwable th = th3;
                            z2 = z;
                        }
                    }
                }
            }
            internalSensorOp.set(false);
            if (paused > 0) {
                logI("切后台自动释放 " + paused + " 个运动传感器监听");
            }
        } catch (Throwable th4) {
            internalSensorOp.set(false);
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumePausedMotionSensors() {
        List<Pair> snapshot;
        SensorManager sm;
        int resumed = 0;
        Map<SensorEventListener, List<SensorReg>> trackedSensors2 = trackedSensors;
        Intrinsics.checkNotNullExpressionValue(trackedSensors2, "trackedSensors");
        synchronized (trackedSensors2) {
            Iterable<Map.Entry> iterableEntrySet = (Iterable) trackedSensors.entrySet();
            Collection arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterableEntrySet, 10));
            for (Map.Entry entry : iterableEntrySet) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                arrayList.add(TuplesKt.to(key, CollectionsKt.toList((Iterable) value)));
            }
            snapshot = (List) arrayList;
        }
        internalSensorOp.set(true);
        try {
            for (Pair pair : snapshot) {
                SensorEventListener listener = (SensorEventListener) pair.component1();
                List<SensorReg> regs = (List) pair.component2();
                for (SensorReg reg : regs) {
                    if (reg.getPausedInBg() && (sm = reg.getManagerRef().get()) != null) {
                        WeakReference<Handler> handlerRef = reg.getHandlerRef();
                        Handler handler = handlerRef != null ? handlerRef.get() : null;
                        try {
                            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                            WechatPowerSaveHook wechatPowerSaveHook = this;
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
            internalSensorOp.set(false);
            if (resumed > 0) {
                logI("回前台已恢复 " + resumed + " 个传感器监听");
            }
        } catch (Throwable th3) {
            internalSensorOp.set(false);
            throw th3;
        }
    }

    public final void installMainPowerSave(Application app, ClassLoader cl, Method appBrandTryPreloadMethod, Method appBrandPreloadNextMethod, Method webViewPreloadMethod, Method webViewPreloadEnableMethod, Method finderTabPreloadEnableMethod, Method matrixTracerStartMethod, Method matrixPluginReportMethod, Method matrixTrafficStartMethod) {
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (mainInstalled.compareAndSet(false, true)) {
            installSensorGuard(app);
            installPreloadGuard(cl, appBrandTryPreloadMethod, appBrandPreloadNextMethod, webViewPreloadMethod, webViewPreloadEnableMethod);
            installFinderPreloadGuard(cl, finderTabPreloadEnableMethod);
            installMonitorTrim(cl, matrixTracerStartMethod, matrixPluginReportMethod, matrixTrafficStartMethod);
        }
    }

    public final void installAppBrandPowerSave(Application app, ClassLoader cl) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(app, "app");
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (appBrandInstalled.compareAndSet(false, true)) {
            installSensorGuard(app);
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                final WechatPowerSaveHook wechatPowerSaveHook = this;
                XposedBridge.hookAllMethods(cl.loadClass("com.tencent.mm.plugin.appbrand.task.AppBrandTaskPreloadReceiver"), "onReceive", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installAppBrandPowerSave$1$1
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (WechatPowerSaveHook.this.prefBool("enhance_ps_preload", true)) {
                            param.setResult((Object) null);
                            WechatPowerSaveHook.this.logI("已拦截小程序进程预加载广播 (AppBrandTaskPreloadReceiver)");
                        }
                    }
                });
                wechatPowerSaveHook.logI(":appbrand 预加载拦截已安装");
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                INSTANCE.logE(":appbrand 预加载拦截安装失败", thM3562exceptionOrNullimpl);
            }
        }
    }

    public final void installPushPowerSave(ClassLoader cl) {
        Intrinsics.checkNotNullParameter(cl, "cl");
        if (pushInstalled.compareAndSet(false, true)) {
            hookTrafficStatsReceiver(cl);
        }
    }

    /* private */ final void installPreloadGuard(ClassLoader cl, Method appBrandTryPreloadMethod, Method appBrandPreloadNextMethod, Method webViewPreloadMethod, Method webViewPreloadEnableMethod) {
        int count;
        int count2 = 0;
        int count3 = 0;
        if (appBrandTryPreloadMethod != null) {
            XposedBridge.hookMethod(appBrandTryPreloadMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installPreloadGuard.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_preload", true)) {
                        param.setResult((Object) null);
                    }
                }
            });
            count3 = 0 + 1;
        }
        if (appBrandPreloadNextMethod == null) {
            count = count3;
        } else {
            XposedBridge.hookMethod(appBrandPreloadNextMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installPreloadGuard.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_preload", true)) {
                        param.setResult((Object) null);
                    }
                }
            });
            count = count3 + 1;
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatPowerSaveHook wechatPowerSaveHook = this;
            XposedBridge.hookAllMethods(cl.loadClass("com.tencent.mm.plugin.appbrand.task.preload.AppBrandBatchPreloadController"), "preload", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installPreloadGuard$3$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.this.prefBool("enhance_ps_preload", true)) {
                        param.setResult("fail:preloadList is empty");
                    }
                }
            });
            count2 = count + 1;
            try {
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(count));
            } catch (Throwable th) {
                count = count2;
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                count2 = count;
            }
        } catch (Throwable ignored) {}
        String[] strArr = {"com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin", "com.tencent.mm.feature.finderbox.flutter.model.BoxFlutterBizPlugin"};
        int i = 0;
        for (int count4 = 2; i < count4; count4 = 2) {
            String pluginName = strArr[i];
            try {
                Result.Companion companion3 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                final WechatPowerSaveHook wechatPowerSaveHook2 = this;
                Class<?> clsLoadClass = cl.loadClass(pluginName);
                String[] strArr2 = new String[3];
                strArr2[0] = "addToPreload";
                strArr2[1] = "addToGeneralPreload";
                strArr2[count4] = "preloadEnvForPluginApp";
                for (int i2 = 0; i2 < 3; i2++) {
                    XposedBridge.hookAllMethods(clsLoadClass, strArr2[i2], new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installPreloadGuard$4$1
                        protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                            Intrinsics.checkNotNullParameter(param, "param");
                            if (WechatPowerSaveHook.this.prefBool("enhance_ps_preload", true)) {
                                param.setResult((Object) null);
                            }
                        }
                    });
                }
                int count5 = count2 + 1;
                try {
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(count2));
                    count2 = count5;
                } catch (Throwable th3) {
                    Throwable th = th3;
                    count2 = count5;
                    Result.Companion companion4 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable ignored) {}
            i++;
        }
        if (webViewPreloadMethod != null) {
            XposedBridge.hookMethod(webViewPreloadMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installPreloadGuard.5
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_preload", true)) {
                        param.setResult((Object) null);
                    }
                }
            });
            count2++;
        }
        if (webViewPreloadEnableMethod != null) {
            XposedBridge.hookMethod(webViewPreloadEnableMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installPreloadGuard.6
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_preload", true)) {
                        param.setResult(false);
                    }
                }
            });
            count2++;
        }
        logI("小程序/XWeb 禁后台预加载已安装 (hooks=" + count2 + ", tryPreload=" + (appBrandTryPreloadMethod != null) + ", preloadNext=" + (appBrandPreloadNextMethod != null) + ", wvPreload=" + (webViewPreloadMethod != null) + ", wvEnable=" + (webViewPreloadEnableMethod != null) + ")");
    }

    /* private */ final void installFinderPreloadGuard(ClassLoader cl, Method finderTabPreloadEnableMethod) {
        int count;
        Throwable th;
        int count2 = 0;
        if (finderTabPreloadEnableMethod != null) {
            XposedBridge.hookMethod(finderTabPreloadEnableMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installFinderPreloadGuard.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_finder_preload", true)) {
                        param.setResult(false);
                    }
                }
            });
            count2 = 0 + 1;
        }
        String[] strArr = {"com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin", "com.tencent.mm.feature.finderbox.flutter.model.BoxFlutterBizPlugin"};
        for (int i = 0; i < 2; i++) {
            String pluginName = strArr[i];
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                final WechatPowerSaveHook wechatPowerSaveHook = this;
                Class<?> clsLoadClass = cl.loadClass(pluginName);
                XposedBridge.hookAllMethods(clsLoadClass, "tryPreloadFinderVideoArray", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installFinderPreloadGuard$2$1
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (WechatPowerSaveHook.this.prefBool("enhance_ps_finder_preload", true)) {
                            Object[] args = param.args;
                            Intrinsics.checkNotNullExpressionValue(args, "args");
                            if (!(args.length == 0) && (param.args[0] instanceof List)) {
                                param.args[0] = Collections.emptyList();
                            }
                        }
                    }
                });
                XposedBridge.hookAllMethods(clsLoadClass, "tryPreloadFinderVideo", new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installFinderPreloadGuard$2$2
                    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        if (WechatPowerSaveHook.this.prefBool("enhance_ps_finder_preload", true) && param.args.length == 4 && (param.args[0] instanceof String)) {
                            param.setResult((Object) null);
                        }
                    }
                });
                count = count2 + 1;
                try {
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Integer.valueOf(count2));
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            } catch (Throwable th3) {
                count = count2;
                th = th3;
            }
            count2 = count;
        }
        logI("视频号禁后台预加载已安装 (hooks=" + count2 + ", tabPreload=" + (finderTabPreloadEnableMethod != null) + ")");
    }

    /* private */ final void installMonitorTrim(ClassLoader cl, Method matrixTracerStartMethod, Method matrixPluginReportMethod, Method matrixTrafficStartMethod) {
        int count = hookTrafficStatsReceiver(cl) ? 0 + 1 : 0;
        if (matrixTracerStartMethod != null) {
            XposedBridge.hookMethod(matrixTracerStartMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installMonitorTrim.1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_monitor", true)) {
                        param.setResult((Object) null);
                    }
                }
            });
            count++;
        }
        if (matrixPluginReportMethod != null) {
            XposedBridge.hookMethod(matrixPluginReportMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installMonitorTrim.2
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_monitor", true)) {
                        param.setResult((Object) null);
                    }
                }
            });
            count++;
        }
        if (matrixTrafficStartMethod != null) {
            XposedBridge.hookMethod(matrixTrafficStartMethod, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook.installMonitorTrim.3
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.INSTANCE.prefBool("enhance_ps_monitor", true)) {
                        param.setResult((Object) null);
                    }
                }
            });
            count++;
        }
        logI("Matrix 监控精简已安装 (hooks=" + count + ", tracer=" + (matrixTracerStartMethod != null) + ", report=" + (matrixPluginReportMethod != null) + ", traffic=" + (matrixTrafficStartMethod != null) + ")");
    }

    /* private */ final boolean hookTrafficStatsReceiver(ClassLoader cl) {
        Object objM3559constructorimpl = null;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            final WechatPowerSaveHook wechatPowerSaveHook = this;
            XposedHelpers.findAndHookMethod(cl.loadClass("com.tencent.mm.booter.TrafficStatsReceiver"), "onReceive", new Object[]{Context.class, Intent.class, new XC_MethodHook() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$hookTrafficStatsReceiver$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (WechatPowerSaveHook.this.prefBool("enhance_ps_monitor", true)) {
                        param.setResult((Object) null);
                    }
                }
            }});
            wechatPowerSaveHook.logI("TrafficStatsReceiver 定时流量统计已拦截");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(true);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.logE("TrafficStatsReceiver 拦截失败", thM3562exceptionOrNullimpl);
        }
        if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
            objM3559constructorimpl = false;
        }
        return ((Boolean) objM3559constructorimpl).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String msg) {
        Log.i("hxd_powersave", msg);
        XposedBridge.log("[hxd_powersave] " + msg);
        WechatData.INSTANCE.runLog("省电", msg);
    }

    static /* synthetic */ void logE$default(WechatPowerSaveHook wechatPowerSaveHook, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        wechatPowerSaveHook.logE(str, th);
    }

    /* private */ final void logE(String msg, Throwable t) {
        String str;
        Log.e("hxd_powersave", msg, t);
        if (t == null || (str = " : " + t) == null) {
            str = "";
        }
        XposedBridge.log("[hxd_powersave] " + msg + str);
    }
}
