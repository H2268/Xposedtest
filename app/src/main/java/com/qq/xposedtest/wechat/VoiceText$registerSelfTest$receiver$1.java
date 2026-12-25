package com.qq.xposedtest.wechat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: VoiceText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/qq/xposedtest/wechat/VoiceText$registerSelfTest$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "c", "Landroid/content/Context;", "i", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VoiceText$registerSelfTest$receiver$1 extends BroadcastReceiver {
    VoiceText$registerSelfTest$receiver$1() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context c, Intent i) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(i, "i");
        final long id = i.getLongExtra("msgId", -1L);
        new Thread(new Runnable() { // from class: com.qq.xposedtest.wechat.VoiceText$registerSelfTest$receiver$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                try { VoiceText$registerSelfTest$receiver$1.onReceive$lambda$4(id, VoiceText$registerSelfTest$receiver$1.this); } catch (Exception e) { throw new RuntimeException(e); }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$4(long $id, VoiceText$registerSelfTest$receiver$1 this$0) throws IOException {
        Object objM3559constructorimpl = null;
        String text;
        String str = "";
        String str2 = "";
        Cursor cursorQuery = WechatData.INSTANCE.query("SELECT talker, imgPath FROM message WHERE msgId=? AND type=34", Long.valueOf($id));
        String string = null;
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                if (cursor2.moveToFirst()) {
                    String string2 = cursor2.getString(0);
                    if (string2 == null) {
                        string2 = "";
                    }
                    str = string2;
                    String string3 = cursor2.getString(1);
                    if (string3 == null) {
                        string3 = "";
                    }
                    str2 = string3;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        if (str2.length() == 0) {
            VoiceText.INSTANCE.log("自测：msgId=" + $id + " 不是语音");
            return;
        }
        long t0 = System.currentTimeMillis();
        synchronized (VoiceText.lock) {
            try {
                Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(VoiceText.INSTANCE.viaWechat($id, str, str2, 20000L));
            } catch (Throwable th3) {
                Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
                objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th3));
            }
            Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
            if (thM3562exceptionOrNullimpl != null) {
                VoiceText.INSTANCE.log("自测异常: " + thM3562exceptionOrNullimpl);
            }
            if (com.qq.xposedtest.KtShim.Result.m3565isFailureimpl(objM3559constructorimpl)) {
                objM3559constructorimpl = null;
            }
            text = (String) objM3559constructorimpl;
        }
        VoiceText voiceText = VoiceText.INSTANCE;
        int length = text != null ? text.length() : -1;
        if (text != null) {
            string = Integer.toString(text.hashCode(), CharsKt.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        voiceText.log("自测 msgId=" + $id + " 结果 " + length + " 字（指纹 " + string + "），用时 " + (System.currentTimeMillis() - t0) + "ms");
    }
}
