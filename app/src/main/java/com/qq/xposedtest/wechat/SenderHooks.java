package com.qq.xposedtest.wechat;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003JQ\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/qq/xposedtest/wechat/SenderHooks;", "", "sendMsgCtor", "Ljava/lang/reflect/Constructor;", "doScene", "Ljava/lang/reflect/Method;", "queueCls", "Ljava/lang/Class;", "baseCls", "queueGetter", "<init>", "(Ljava/lang/reflect/Constructor;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Method;)V", "getSendMsgCtor", "()Ljava/lang/reflect/Constructor;", "getDoScene", "()Ljava/lang/reflect/Method;", "getQueueCls", "()Ljava/lang/Class;", "getBaseCls", "getQueueGetter", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SenderHooks {
    private final Class<?> baseCls;
    private final Method doScene;
    private final Class<?> queueCls;
    private final Method queueGetter;
    private final Constructor<?> sendMsgCtor;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SenderHooks copy$default(SenderHooks senderHooks, Constructor constructor, Method method, Class cls, Class cls2, Method method2, int i, Object obj) {
        if ((i & 1) != 0) {
            constructor = senderHooks.sendMsgCtor;
        }
        if ((i & 2) != 0) {
            method = senderHooks.doScene;
        }
        if ((i & 4) != 0) {
            cls = senderHooks.queueCls;
        }
        if ((i & 8) != 0) {
            cls2 = senderHooks.baseCls;
        }
        if ((i & 16) != 0) {
            method2 = senderHooks.queueGetter;
        }
        Method method3 = method2;
        Class cls3 = cls;
        return senderHooks.copy(constructor, method, cls3, cls2, method3);
    }

    public final Constructor<?> component1() {
        return this.sendMsgCtor;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Method component2() {
        return this.doScene;
    }

    public final Class<?> component3() {
        return this.queueCls;
    }

    public final Class<?> component4() {
        return this.baseCls;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Method component5() {
        return this.queueGetter;
    }

    public final SenderHooks copy(Constructor<?> sendMsgCtor, Method doScene, Class<?> queueCls, Class<?> baseCls, Method queueGetter) {
        return new SenderHooks(sendMsgCtor, doScene, queueCls, baseCls, queueGetter);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SenderHooks)) {
            return false;
        }
        SenderHooks senderHooks = (SenderHooks) other;
        return Intrinsics.areEqual(this.sendMsgCtor, senderHooks.sendMsgCtor) && Intrinsics.areEqual(this.doScene, senderHooks.doScene) && Intrinsics.areEqual(this.queueCls, senderHooks.queueCls) && Intrinsics.areEqual(this.baseCls, senderHooks.baseCls) && Intrinsics.areEqual(this.queueGetter, senderHooks.queueGetter);
    }

    public int hashCode() {
        return ((((((((this.sendMsgCtor == null ? 0 : this.sendMsgCtor.hashCode()) * 31) + (this.doScene == null ? 0 : this.doScene.hashCode())) * 31) + (this.queueCls == null ? 0 : this.queueCls.hashCode())) * 31) + (this.baseCls == null ? 0 : this.baseCls.hashCode())) * 31) + (this.queueGetter != null ? this.queueGetter.hashCode() : 0);
    }

    public String toString() {
        return "SenderHooks(sendMsgCtor=" + this.sendMsgCtor + ", doScene=" + this.doScene + ", queueCls=" + this.queueCls + ", baseCls=" + this.baseCls + ", queueGetter=" + this.queueGetter + ")";
    }

    public SenderHooks(Constructor<?> constructor, Method doScene, Class<?> cls, Class<?> cls2, Method queueGetter) {
        this.sendMsgCtor = constructor;
        this.doScene = doScene;
        this.queueCls = cls;
        this.baseCls = cls2;
        this.queueGetter = queueGetter;
    }

    public final Constructor<?> getSendMsgCtor() {
        return this.sendMsgCtor;
    }

    public final Method getDoScene() {
        return this.doScene;
    }

    public final Class<?> getQueueCls() {
        return this.queueCls;
    }

    public final Class<?> getBaseCls() {
        return this.baseCls;
    }

    public final Method getQueueGetter() {
        return this.queueGetter;
    }
}
