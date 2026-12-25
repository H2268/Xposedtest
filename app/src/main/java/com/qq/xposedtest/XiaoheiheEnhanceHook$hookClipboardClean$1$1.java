package com.qq.xposedtest;

import android.content.ClipData;
import android.content.ClipDescription;
import de.robv.android.xposed.XC_MethodHook;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;

/* JADX INFO: compiled from: XiaoheiheEnhanceHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/XiaoheiheEnhanceHook$hookClipboardClean$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "beforeHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XiaoheiheEnhanceHook$hookClipboardClean$1$1 extends XC_MethodHook {
    final /* synthetic */ XiaoheiheEnhanceHook $this_runCatching;

    XiaoheiheEnhanceHook$hookClipboardClean$1$1(XiaoheiheEnhanceHook $receiver) {
        this.$this_runCatching = $receiver;
    }

    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
        CharSequence text;
        String raw;
        String label;
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(this.$this_runCatching.cleaningClip.get(), (Object) true)) {
            return;
        }
        Object[] objArr = param.args;
        Object objFirstOrNull = objArr != null ? ArraysKt.firstOrNull(objArr) : null;
        ClipData clip = objFirstOrNull instanceof ClipData ? (ClipData) objFirstOrNull : null;
        if (clip != null && clip.getItemCount() > 0) {
            ClipData.Item itemAt = clip.getItemAt(0);
            if (itemAt == null || (text = itemAt.getText()) == null || (raw = text.toString()) == null || !XiaoheiheEnhanceHook.HEYBOX_URL_REGEX.containsMatchIn(raw)) {
                return;
            }
            final XiaoheiheEnhanceHook xiaoheiheEnhanceHook = this.$this_runCatching;
            String cleaned = XiaoheiheEnhanceHook.HEYBOX_URL_REGEX.replace(raw, new Function1() { // from class: com.qq.xposedtest.XiaoheiheEnhanceHook$hookClipboardClean$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return XiaoheiheEnhanceHook$hookClipboardClean$1$1.beforeHookedMethod$lambda$0(xiaoheiheEnhanceHook, (MatchResult) obj);
                }
            });
            if (Intrinsics.areEqual(cleaned, raw)) {
                return;
            }
            this.$this_runCatching.cleaningClip.set(true);
            try {
                Object[] objArr2 = param.args;
                ClipDescription description = clip.getDescription();
                CharSequence _lbl = description != null ? description.getLabel() : null; label = _lbl != null ? _lbl.toString() : "";
                objArr2[0] = ClipData.newPlainText(label, cleaned);
                this.$this_runCatching.logI("Cleaned Xiaoheihe share link in clipboard");
            } finally {
                this.$this_runCatching.cleaningClip.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence beforeHookedMethod$lambda$0(XiaoheiheEnhanceHook $this_runCatching, MatchResult m) {
        Intrinsics.checkNotNullParameter(m, "m");
        return $this_runCatching.cleanUrl(m.getValue());
    }
}
