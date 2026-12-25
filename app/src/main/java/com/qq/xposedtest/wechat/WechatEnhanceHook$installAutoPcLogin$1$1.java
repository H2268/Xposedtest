package com.qq.xposedtest.wechat;

import android.app.Activity;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import de.robv.android.xposed.XC_MethodHook;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WechatEnhanceHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatEnhanceHook$installAutoPcLogin$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatEnhanceHook$installAutoPcLogin$1$1 extends XC_MethodHook {
    final /* synthetic */ WechatEnhanceHook $this_runCatching;

    WechatEnhanceHook$installAutoPcLogin$1$1(WechatEnhanceHook $receiver) {
        this.$this_runCatching = $receiver;
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (this.$this_runCatching.prefBool("enhance_auto_pc_login", true)) {
            Object obj = param.thisObject;
            final Activity act = obj instanceof Activity ? (Activity) obj : null;
            if (act == null || Intrinsics.areEqual(WechatEnhanceHook.autoConfirmedLoginActs.get(act), (Object) true)) {
                return;
            }
            long[] jArr = {250, 700, 1300};
            for (int i = 0; i < 3; i++) {
                long delay = jArr[i];
                Handler handler = WechatEnhanceHook.mainHandler;
                final WechatEnhanceHook wechatEnhanceHook = this.$this_runCatching;
                handler.postDelayed(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installAutoPcLogin$1$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WechatEnhanceHook$installAutoPcLogin$1$1.afterHookedMethod$lambda$1(act, wechatEnhanceHook, WechatEnhanceHook$installAutoPcLogin$1$1.this);
                    }
                }, delay);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afterHookedMethod$lambda$1(Activity $act, WechatEnhanceHook $this_runCatching, WechatEnhanceHook$installAutoPcLogin$1$1 this$0) {
        Window window;
        View root;
        TextView btn;
        String string;
        if ($act.isFinishing() || $act.isDestroyed() || Intrinsics.areEqual(WechatEnhanceHook.autoConfirmedLoginActs.get($act), (Object) true) || !$this_runCatching.prefBool("enhance_auto_pc_login", true) || (window = $act.getWindow()) == null || (root = window.getDecorView()) == null || (btn = $this_runCatching.findDesktopLoginConfirmButton(root)) == null) {
            return;
        }
        Map map = WechatEnhanceHook.autoConfirmedLoginActs;
        Intrinsics.checkNotNullExpressionValue(map, "access$getAutoConfirmedLoginActs$p(...)");
        map.put($act, true);
        CharSequence text = btn.getText();
        String label = (text == null || (string = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        if (label == null) {
            label = "";
        }
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            btn.performClick();
            $this_runCatching.logI("已自动确认桌面端登录: \"" + label + "\"");
            Toast.makeText($act.getApplicationContext(), "已自动确认桌面端登录", 0).show();
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
    }
}
