package com.qq.xposedtest;

import android.view.View;
import de.robv.android.xposed.XC_MethodHook;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XhsEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/XhsEnhanceHook$hookFreeTextCopy$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "afterHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XhsEnhanceHook$hookFreeTextCopy$1$1 extends XC_MethodHook {
    final /* synthetic */ XhsEnhanceHook $this_runCatching;

    XhsEnhanceHook$hookFreeTextCopy$1$1(XhsEnhanceHook $receiver) {
        this.$this_runCatching = $receiver;
    }

    protected void afterHookedMethod(XC_MethodHook.MethodHookParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.thisObject;
        final View root = obj instanceof View ? (View) obj : null;
        if (root == null) {
            return;
        }
        final XhsEnhanceHook xhsEnhanceHook = this.$this_runCatching;
        root.post(new Runnable() { // from class: com.qq.xposedtest.XhsEnhanceHook$hookFreeTextCopy$1$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                xhsEnhanceHook.attachLongClickCopyToTextViews(root);
            }
        });
    }
}
