package com.qq.xposedtest.wechat;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContactIndexServer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/qq/xposedtest/wechat/ContactIndexServer;", "", "<init>", "()V", "ACTION", "", "PERMISSION", "EXTRA_JSON", "install", "", "app", "Landroid/app/Application;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContactIndexServer {
    public static final String ACTION = "com.qq.xposedtest.CONTACT_INDEX";
    public static final String EXTRA_JSON = "json";
    public static final ContactIndexServer INSTANCE = new ContactIndexServer();
    public static final String PERMISSION = "com.qq.xposedtest.permission.CONTACT_INDEX";

    private ContactIndexServer() {
    }

    public final void install(Application app) {
        Intrinsics.checkNotNullParameter(app, "app");
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.qq.xposedtest.wechat.ContactIndexServer$install$receiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context c, Intent i) {
                Object objM3559constructorimpl = null;
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(i, "i");
                try {
                    Result.Companion companion = Result.Companion;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(WechatData.INSTANCE.contactIndexJson());
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
                }
                if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                    objM3559constructorimpl = null;
                }
                String json = (String) objM3559constructorimpl;
                if (json == null) {
                    setResultCode(0);
                    return;
                }
                setResultCode(-1);
                Bundle bundle = new Bundle();
                bundle.putString("json", json);
                setResultExtras(bundle);
                WechatData.INSTANCE.runLog("好友索引", "已提供给模块页面（" + json.length() + " 字节）");
            }
        };
        IntentFilter filter = new IntentFilter("com.qq.xposedtest.CONTACT_INDEX");
        if (Build.VERSION.SDK_INT >= 33) {
            app.registerReceiver(broadcastReceiver, filter, "com.qq.xposedtest.permission.CONTACT_INDEX", null, 2);
        } else {
            app.registerReceiver(broadcastReceiver, filter, "com.qq.xposedtest.permission.CONTACT_INDEX", null);
        }
        XposedBridge.log("[hxd_data] 好友索引服务已注册");
    }
}
