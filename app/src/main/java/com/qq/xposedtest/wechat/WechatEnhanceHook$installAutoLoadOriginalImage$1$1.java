package com.qq.xposedtest.wechat;

import android.app.Activity;
import android.widget.TextView;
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
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/wechat/WechatEnhanceHook$installAutoLoadOriginalImage$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatEnhanceHook$installAutoLoadOriginalImage$1$1 extends XC_MethodHook {
    final /* synthetic */ WechatEnhanceHook $this_runCatching;

    WechatEnhanceHook$installAutoLoadOriginalImage$1$1(WechatEnhanceHook $receiver) {
        this.$this_runCatching = $receiver;
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        CharSequence text;
        final String text2;
        Activity act;
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.args[0];
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null && num.intValue() == 0) {
            Object obj2 = param.thisObject;
            final TextView tv = obj2 instanceof TextView ? (TextView) obj2 : null;
            if (tv == null || (text = tv.getText()) == null || (text2 = text.toString()) == null || !com.qq.xposedtest.KtShim.Strings.startsWith$default(text2, "查看原图", false, 2, (Object) null) || !this.$this_runCatching.prefBool("enhance_original_img", true) || (act = this.$this_runCatching.findActivity(tv.getContext())) == null || !Intrinsics.areEqual(act.getClass().getName(), "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI")) {
                return;
            }
            String prev = (String) WechatEnhanceHook.clickedOriginButtons.get(tv);
            if (Intrinsics.areEqual(prev, text2)) {
                return;
            }
            Map map = WechatEnhanceHook.clickedOriginButtons;
            Intrinsics.checkNotNullExpressionValue(map, "access$getClickedOriginButtons$p(...)");
            map.put(tv, text2);
            final WechatEnhanceHook wechatEnhanceHook = this.$this_runCatching;
            tv.postDelayed(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatEnhanceHook$installAutoLoadOriginalImage$1$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    WechatEnhanceHook$installAutoLoadOriginalImage$1$1.afterHookedMethod$lambda$1(tv, WechatEnhanceHook$installAutoLoadOriginalImage$1$1.this, wechatEnhanceHook, text2);
                }
            }, 80L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afterHookedMethod$lambda$1(TextView $tv, WechatEnhanceHook$installAutoLoadOriginalImage$1$1 this$0, WechatEnhanceHook $this_runCatching, String $text) {
        String string;
        if ($tv.isShown()) {
            CharSequence text = $tv.getText();
            boolean z = false;
            if (text != null && (string = text.toString()) != null && com.qq.xposedtest.KtShim.Strings.startsWith$default(string, "查看原图", false, 2, (Object) null)) {
                z = true;
            }
            if (z) {
                try {
                    Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    $tv.performClick();
                    $this_runCatching.logI("自动加载原图: " + $text);
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                    com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
