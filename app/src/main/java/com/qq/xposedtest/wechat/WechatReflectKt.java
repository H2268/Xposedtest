package com.qq.xposedtest.wechat;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.luckypray.dexkit.DexKitBridge;

/* JADX INFO: compiled from: WechatReflect.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00010\u0005H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\b"}, d2 = {"withDexKit", "T", "cl", "Ljava/lang/ClassLoader;", "block", "Lkotlin/Function1;", "Lorg/luckypray/dexkit/DexKitBridge;", "(Ljava/lang/ClassLoader;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "app_debug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatReflectKt {
    public static final <T> T withDexKit(ClassLoader cl, Function1<? super DexKitBridge, ? extends T> block) throws IOException {
        Intrinsics.checkNotNullParameter(cl, "cl");
        Intrinsics.checkNotNullParameter(block, "block");
        System.loadLibrary("dexkit");
        DexKitBridge dexKitBridgeCreate = DexKitBridge.Companion.create(cl, true);
        try {
            T tInvoke = block.invoke(dexKitBridgeCreate);
            CloseableKt.closeFinally(dexKitBridgeCreate, null);
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(dexKitBridgeCreate, th);
                throw th2;
            }
        }
    }
}
