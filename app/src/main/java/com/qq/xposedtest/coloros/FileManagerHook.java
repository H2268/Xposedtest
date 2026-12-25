package com.qq.xposedtest.coloros;

import android.text.InputFilter;
import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FileManagerHook.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/qq/xposedtest/coloros/FileManagerHook;", "", "<init>", "()V", "TAG", "", "install", "", "lpparam", "Lde/robv/android/xposed/callbacks/XC_LoadPackage$LoadPackageParam;", "log", "msg", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileManagerHook {
    public static final FileManagerHook INSTANCE = new FileManagerHook();
    private static final String TAG = "ColorOsFileManager";

    private FileManagerHook() {
    }

    public final void install(XC_LoadPackage.LoadPackageParam lpparam) {
        Object objM3559constructorimpl = null;
        Intrinsics.checkNotNullParameter(lpparam, "lpparam");
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            XposedHelpers.findAndHookConstructor(InputFilter.LengthFilter.class, new Object[]{Integer.TYPE, new XC_MethodHook() { // from class: com.qq.xposedtest.coloros.FileManagerHook$install$1$1
                protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (ColorOsPrefs.enabled$default(ColorOsPrefs.INSTANCE, "file_no_name_limit", false, 2, null)) {
                        Object obj = param.args[0];
                        Integer num = obj instanceof Integer ? (Integer) obj : null;
                        if (num == null) {
                            return;
                        }
                        int max = num.intValue();
                        if (1 <= max && max < 201) {
                            param.args[0] = 255;
                        }
                    }
                }
            }});
            log("已安装文件管理解除字数限制 Hook");
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            INSTANCE.log("文件管理解除字数限制 Hook 失败: " + thM3562exceptionOrNullimpl);
        }
    }

    private final void log(String msg) {
        Log.i("ColorOsFileManager", msg);
        XposedBridge.log("[ColorOsFileManager] " + msg);
    }
}
