package com.qq.xposedtest;

import android.view.View;
import de.robv.android.xposed.XC_MethodHook;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiliEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1 extends XC_MethodHook {
    final /* synthetic */ Function1<View, Unit> $collapseChain;

    /* JADX WARN: Multi-variable type inference failed */
    BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1(Function1<? super View, Unit> function1) {
        this.$collapseChain = (Function1<View, Unit>) function1;
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.thisObject;
        View v = obj instanceof View ? (View) obj : null;
        if (v == null) {
            return;
        }
        this.$collapseChain.invoke(v);
        v.addOnAttachStateChangeListener(new BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1$afterHookedMethod$1(this.$collapseChain));
        final Function1<View, Unit> function1 = this.$collapseChain;
        v.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1.afterHookedMethod$lambda$0(function1, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void afterHookedMethod$lambda$0(Function1 $collapseChain, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNull(view);
        $collapseChain.invoke(view);
    }
}
