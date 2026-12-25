package com.qq.xposedtest;

import de.robv.android.xposed.XC_MethodHook;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: XunleiHook.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, d2 = {"com/qq/xposedtest/XunleiHook$hookCastWhitelistProbe$1$1", "Lde/robv/android/xposed/XC_MethodHook;", "beforeHookedMethod", "", "param", "Lde/robv/android/xposed/XC_MethodHook$MethodHookParam;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class XunleiHook$hookCastWhitelistProbe$1$1 extends XC_MethodHook {
    final /* synthetic */ XunleiHook $this_runCatching;

    XunleiHook$hookCastWhitelistProbe$1$1(XunleiHook $receiver) {
        this.$this_runCatching = $receiver;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008c  */
    protected void beforeHookedMethod(XC_MethodHook.MethodHookParam param) {
        String s;
        boolean z = false;
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.args[0];
        if (obj != null && (s = obj.toString()) != null && com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) s, (CharSequence) "白名单", false, 2, (Object) null)) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
            StackTraceElement[] stackTraceElementArr = stackTrace;
            Collection arrayList = new ArrayList();
            int length = stackTraceElementArr.length;
            int i = 0;
            while (i < length) {
                StackTraceElement stackTraceElement = stackTraceElementArr[i];
                StackTraceElement stackTraceElement2 = stackTraceElement;
                String className = stackTraceElement2.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
                if (com.qq.xposedtest.KtShim.Strings.startsWith$default(className, "com.xunlei", false, 2, (Object) null)) {
                    z = true;
                } else {
                    String className2 = stackTraceElement2.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                    if (com.qq.xposedtest.KtShim.Strings.contains$default((CharSequence) className2, (CharSequence) "lelink", false, 2, (Object) null)) {
                        z = true;
                    } else {
                        String className3 = stackTraceElement2.getClassName();
                        Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
                        z = true;
                        if (!StringsKt.contains((CharSequence) className3, (CharSequence) "dlna", true)) {
                            z = false;
                        }
                    }
                }
                if (z) {
                    arrayList.add(stackTraceElement);
                }
                i++;
                stackTraceElementArr = stackTraceElementArr2;
            }
            String stack = com.qq.xposedtest.KtShim.Collections.joinToString$default(CollectionsKt.take((List) arrayList, 10), " <- ", null, null, 0, null, new Function1() { // from class: com.qq.xposedtest.XunleiHook$hookCastWhitelistProbe$1$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return XunleiHook$hookCastWhitelistProbe$1$1.beforeHookedMethod$lambda$1((StackTraceElement) obj2);
                }
            }, 30, null);
            this.$this_runCatching.log("捕获白名单文案 [" + s + "] 调用栈: " + stack);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence beforeHookedMethod$lambda$1(StackTraceElement it) {
        return it.getClassName() + "." + it.getMethodName() + ":" + it.getLineNumber();
    }
}
