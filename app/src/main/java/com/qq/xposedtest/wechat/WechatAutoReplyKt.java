package com.qq.xposedtest.wechat;

import android.util.Log;
import de.robv.android.xposed.XposedBridge;
import kotlin.Metadata;

/* JADX INFO: compiled from: WechatAutoReply.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\u001a\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0001H\u0002\u001a\u001c\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"TAG", "", "MAX_INCOMING", "", "MAX_REPLY_LEN", "DAILY_PER_CONTACT", "DAILY_TOTAL", "STAGE_WAIT", "logI", "", "msg", "logE", "t", "", "app_debug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatAutoReplyKt {
    private static final int DAILY_PER_CONTACT = 40;
    private static final int DAILY_TOTAL = 200;
    private static final int MAX_INCOMING = 500;
    private static final int MAX_REPLY_LEN = 80;
    private static final String STAGE_WAIT = "等对方说完";
    private static final String TAG = "hxd_autoreply";

    public static final /* synthetic */ void access$logE(String msg, Throwable t) {
        logE(msg, t);
    }

    public static final /* synthetic */ void access$logI(String msg) {
        logI(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logI(String msg) {
        Log.i("hxd_autoreply", msg);
        XposedBridge.log("[hxd_autoreply] " + msg);
        WechatData.INSTANCE.runLog("自动回复", msg);
    }

    static /* synthetic */ void logE$default(String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        logE(str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void logE(String msg, Throwable t) {
        String str;
        String str2;
        Log.e("hxd_autoreply", msg, t);
        String str3 = "";
        if (t == null || (str = " : " + t) == null) {
            str = "";
        }
        XposedBridge.log("[hxd_autoreply] " + msg + str);
        WechatData wechatData = WechatData.INSTANCE;
        if (t != null && (str2 = " : " + t) != null) {
            str3 = str2;
        }
        wechatData.runLog("自动回复", "❌ " + msg + str3);
    }
}
