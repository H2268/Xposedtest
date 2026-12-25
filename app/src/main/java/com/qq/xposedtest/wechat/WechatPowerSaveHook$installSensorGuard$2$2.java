package com.qq.xposedtest.wechat;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import de.robv.android.xposed.XC_MethodHook;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatPowerSaveHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatPowerSaveHook$installSensorGuard$2$2", "Lde/robv/android/xposed/XC_MethodHook;", "beforeHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatPowerSaveHook$installSensorGuard$2$2 extends XC_MethodHook {
    WechatPowerSaveHook$installSensorGuard$2$2() {
    }

    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
        Object[] args;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(WechatPowerSaveHook.internalSensorOp.get(), (Object) true) || (args = param.args) == null) {
            return;
        }
        int length = args.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                obj = args[i2];
                if (obj instanceof SensorEventListener) {
                    break;
                } else {
                    i2++;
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
        while (true) {
            if (i < length2) {
                obj2 = args[i];
                if (obj2 instanceof Sensor) {
                    break;
                } else {
                    i++;
                }
            } else {
                obj2 = null;
                break;
            }
        }
        final Sensor sensor = obj2 instanceof Sensor ? (Sensor) obj2 : null;
        Map map = WechatPowerSaveHook.trackedSensors;
        Intrinsics.checkNotNullExpressionValue(map, "access$getTrackedSensors$p(...)");
        synchronized (map) {
            try {
                if (sensor == null) {
                    WechatPowerSaveHook.trackedSensors.remove(listener);
                } else {
                    List list = (List) WechatPowerSaveHook.trackedSensors.get(listener);
                    if (list == null) {
                        return;
                    }
                    CollectionsKt.removeAll(list, new Function1() { // from class: com.qq.xposedtest.wechat.WechatPowerSaveHook$installSensorGuard$2$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return Boolean.valueOf(WechatPowerSaveHook$installSensorGuard$2$2.beforeHookedMethod$lambda$3$lambda$2(sensor, (WechatPowerSaveHook.SensorReg) obj3));
                        }
                    });
                    if (list.isEmpty()) {
                        WechatPowerSaveHook.trackedSensors.remove(listener);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean beforeHookedMethod$lambda$3$lambda$2(Sensor $sensor, WechatPowerSaveHook.SensorReg it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.areEqual(it.getSensor(), $sensor);
    }
}
