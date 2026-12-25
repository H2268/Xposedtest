package com.qq.xposedtest.wechat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatAutoReply.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/qq/xposedtest/wechat/WechatAutoReply$registerSelfTest$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "c", "Landroid/content/Context;", "i", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WechatAutoReply$registerSelfTest$receiver$1 extends BroadcastReceiver {
    final /* synthetic */ WechatAutoReply this$0;

    WechatAutoReply$registerSelfTest$receiver$1(WechatAutoReply $receiver) {
        this.this$0 = $receiver;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context c, Intent i) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(i, "i");
        ScheduledExecutorService scheduledExecutorService = this.this$0.worker;
        final WechatAutoReply wechatAutoReply = this.this$0;
        scheduledExecutorService.execute(new Runnable() { // from class: com.qq.xposedtest.wechat.WechatAutoReply$registerSelfTest$receiver$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WechatAutoReply$registerSelfTest$receiver$1.onReceive$lambda$0(wechatAutoReply);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(WechatAutoReply this$0) {
        boolean ok = this$0.sendText("filehelper", "[自动回复自测] 后台发送通道正常，消息库" + (this$0.getMsgDb() != null ? "已" : "未") + "连上");
        WechatAutoReplyKt.logI("自测发送结果 ok=" + ok + " queue=" + (this$0.queueInstance != null));
    }
}
