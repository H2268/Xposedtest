package com.qq.xposedtest;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiliEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/qq/xposedtest/BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1$afterHookedMethod$1", "Landroid/view/View$OnAttachStateChangeListener;", "onViewAttachedToWindow", "", "view", "Landroid/view/View;", "onViewDetachedFromWindow", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1$afterHookedMethod$1 implements View.OnAttachStateChangeListener {
    final /* synthetic */ Function1<View, Unit> $collapseChain;

    /* JADX WARN: Multi-variable type inference failed */
    BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1$afterHookedMethod$1(Function1<? super View, Unit> function1) {
        this.$collapseChain = (Function1<View, Unit>) function1;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.$collapseChain.invoke(view);
        final Function1<View, Unit> function1 = this.$collapseChain;
        view.post(new Runnable() { // from class: com.qq.xposedtest.BiliEnhanceHook$hookDetailUpperAdBanner$1$hooks$1$afterHookedMethod$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(view);
            }
        });
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
