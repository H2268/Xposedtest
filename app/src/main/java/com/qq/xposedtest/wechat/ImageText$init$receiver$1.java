package com.qq.xposedtest.wechat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.qq.xposedtest.AutoReplyPrefs;
import com.qq.xposedtest.RemotePrefs;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ImageText.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/qq/xposedtest/wechat/ImageText$init$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "c", "Landroid/content/Context;", "i", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ImageText$init$receiver$1 extends BroadcastReceiver {
    ImageText$init$receiver$1() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context c, Intent i) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(i, "i");
        final long id = i.getLongExtra("msgId", -1L);
        final boolean api = i.getBooleanExtra("api", false);
        new Thread(new Runnable() { // from class: com.qq.xposedtest.wechat.ImageText$init$receiver$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ImageText$init$receiver$1.onReceive$lambda$3(ImageText$init$receiver$1.this, id, api);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$3(ImageText$init$receiver$1 this$0, long $id, boolean $api) {
        Object objM3559constructorimpl = null;
        String strTake;
        try {
            Result.Companion companion = com.qq.xposedtest.KtShim.Result.INSTANCE;
            byte[] bArrLoadImage = $id > 0 ? ImageText.INSTANCE.loadImage($id) : ImageText.INSTANCE.testImage();
            ImageText.INSTANCE.log("自测 msgId=" + $id + " 图片 " + (bArrLoadImage != null ? bArrLoadImage.length : -1) + " 字节");
            if (bArrLoadImage != null && ($api || $id <= 0)) {
                RemotePrefs remotePrefs = ImageText.prefs;
                remotePrefs.reload();
                String[] strArrVisionLlm = AutoReplyPrefs.visionLlm(remotePrefs);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ImageText imageText = ImageText.INSTANCE;
                Intrinsics.checkNotNull(strArrVisionLlm);
                Pair pairCall = imageText.call(strArrVisionLlm, bArrLoadImage);
                String str = (String) pairCall.component1();
                OpenAiCompat.Out out = (OpenAiCompat.Out) pairCall.component2();
                ImageText imageText2 = ImageText.INSTANCE;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                long j = out.in;
                long j2 = out.out;
                if ($id > 0) {
                    strTake = out.text.length() + " 字";
                } else {
                    String text = out.text;
                    Intrinsics.checkNotNullExpressionValue(text, "text");
                    strTake = StringsKt.take(text, 120);
                }
                imageText2.log("自测看图 [" + str + "] " + jCurrentTimeMillis2 + "ms 输入 " + j + " 输出 " + j2 + "：" + strTake);
            }
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = com.qq.xposedtest.KtShim.Result.INSTANCE;
            objM3559constructorimpl = com.qq.xposedtest.KtShim.Result.m3559constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM3562exceptionOrNullimpl = com.qq.xposedtest.KtShim.Result.m3562exceptionOrNullimpl(objM3559constructorimpl);
        if (thM3562exceptionOrNullimpl != null) {
            ImageText.INSTANCE.log("自测失败: " + thM3562exceptionOrNullimpl);
        }
    }
}
