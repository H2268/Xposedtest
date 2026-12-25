package com.qq.xposedtest.wechat;

import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\bV\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0093\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010+\u001a\u00020,¢\u0006\u0004\b-\u0010.J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00030\rHÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010\u0080\u0001\u001a\u00020,HÆ\u0003Jä\u0003\u0010\u0081\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010+\u001a\u00020,HÆ\u0001J\u0016\u0010\u0082\u0001\u001a\u00030\u0083\u00012\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010\u0085\u0001\u001a\u00030\u0086\u0001HÖ\u0001J\u000b\u0010\u0087\u0001\u001a\u00030\u0088\u0001HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00100R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00100R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00100R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00100R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00100R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00100R\u0017\u0010\u0018\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bE\u0010FR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u00100R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bH\u00100R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u00100R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bJ\u00100R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00100R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u00100R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00100R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00100R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00100R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u00100R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00100R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00100R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00100R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00100R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00100R\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00100R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00100R\u0011\u0010+\u001a\u00020,¢\u0006\b\n\u0000\u001a\u0004\bX\u0010Y¨\u0006\u0089\u0001"}, d2 = {"Lcom/qq/xposedtest/wechat/ResolvedWechatHooks;", "", "insertMethod", "Ljava/lang/reflect/Method;", "revokeHandler", "setRevokeContent", "snsFilterMethod", "snsExec", "snsDelete", "snsUpdate", "snsRawQuery", "insertAd", "adQueryMethods", "", "feedPageList", "sendPatMethod", "voiceTransformMethod", "voiceEnterMethod", "chatBindMethod", "snsCopyStateMethod", "emojiDecodeMethod", "silkSetSpeedMethod", "silkStartPlayMethod", "voiceForwardPrepMethod", "uploadVoiceCls", "Ljava/lang/Class;", "sendTypingMethod", "chatMenuCreateMethod", "chatMenuClickMethod", "appBrandSplashAdMethod", "bizAdOpenMethod", "bizAdRecOpenMethod", "bizAdOftenReadOpenMethod", "bizAdNotifyFrameSetMethod", "bizAdNotifyServerInfoMethod", "appBrandTryPreloadMethod", "appBrandPreloadNextMethod", "webViewPreloadMethod", "webViewPreloadEnableMethod", "finderTabPreloadEnableMethod", "matrixTracerStartMethod", "matrixPluginReportMethod", "matrixTrafficStartMethod", "sender", "Lcom/qq/xposedtest/wechat/SenderHooks;", "<init>", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/util/List;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Lcom/qq/xposedtest/wechat/SenderHooks;)V", "getInsertMethod", "()Ljava/lang/reflect/Method;", "getRevokeHandler", "getSetRevokeContent", "getSnsFilterMethod", "getSnsExec", "getSnsDelete", "getSnsUpdate", "getSnsRawQuery", "getInsertAd", "getAdQueryMethods", "()Ljava/util/List;", "getFeedPageList", "getSendPatMethod", "getVoiceTransformMethod", "getVoiceEnterMethod", "getChatBindMethod", "getSnsCopyStateMethod", "getEmojiDecodeMethod", "getSilkSetSpeedMethod", "getSilkStartPlayMethod", "getVoiceForwardPrepMethod", "getUploadVoiceCls", "()Ljava/lang/Class;", "getSendTypingMethod", "getChatMenuCreateMethod", "getChatMenuClickMethod", "getAppBrandSplashAdMethod", "getBizAdOpenMethod", "getBizAdRecOpenMethod", "getBizAdOftenReadOpenMethod", "getBizAdNotifyFrameSetMethod", "getBizAdNotifyServerInfoMethod", "getAppBrandTryPreloadMethod", "getAppBrandPreloadNextMethod", "getWebViewPreloadMethod", "getWebViewPreloadEnableMethod", "getFinderTabPreloadEnableMethod", "getMatrixTracerStartMethod", "getMatrixPluginReportMethod", "getMatrixTrafficStartMethod", "getSender", "()Lcom/qq/xposedtest/wechat/SenderHooks;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ResolvedWechatHooks {
    private final List<Method> adQueryMethods;
    private final Method appBrandPreloadNextMethod;
    private final Method appBrandSplashAdMethod;
    private final Method appBrandTryPreloadMethod;
    private final Method bizAdNotifyFrameSetMethod;
    private final Method bizAdNotifyServerInfoMethod;
    private final Method bizAdOftenReadOpenMethod;
    private final Method bizAdOpenMethod;
    private final Method bizAdRecOpenMethod;
    private final Method chatBindMethod;
    private final Method chatMenuClickMethod;
    private final Method chatMenuCreateMethod;
    private final Method emojiDecodeMethod;
    private final Method feedPageList;
    private final Method finderTabPreloadEnableMethod;
    private final Method insertAd;
    private final Method insertMethod;
    private final Method matrixPluginReportMethod;
    private final Method matrixTracerStartMethod;
    private final Method matrixTrafficStartMethod;
    private final Method revokeHandler;
    private final Method sendPatMethod;
    private final Method sendTypingMethod;
    private final SenderHooks sender;
    private final Method setRevokeContent;
    private final Method silkSetSpeedMethod;
    private final Method silkStartPlayMethod;
    private final Method snsCopyStateMethod;
    private final Method snsDelete;
    private final Method snsExec;
    private final Method snsFilterMethod;
    private final Method snsRawQuery;
    private final Method snsUpdate;
    private final Class<?> uploadVoiceCls;
    private final Method voiceEnterMethod;
    private final Method voiceForwardPrepMethod;
    private final Method voiceTransformMethod;
    private final Method webViewPreloadEnableMethod;
    private final Method webViewPreloadMethod;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResolvedWechatHooks copy$default(ResolvedWechatHooks resolvedWechatHooks, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, Method method8, Method method9, List list, Method method10, Method method11, Method method12, Method method13, Method method14, Method method15, Method method16, Method method17, Method method18, Method method19, Class cls, Method method20, Method method21, Method method22, Method method23, Method method24, Method method25, Method method26, Method method27, Method method28, Method method29, Method method30, Method method31, Method method32, Method method33, Method method34, Method method35, Method method36, SenderHooks senderHooks, int i, int i2, Object obj) {
        SenderHooks senderHooks2;
        Method method37;
        Method method38 = (i & 1) != 0 ? resolvedWechatHooks.insertMethod : method;
        Method method39 = (i & 2) != 0 ? resolvedWechatHooks.revokeHandler : method2;
        Method method40 = (i & 4) != 0 ? resolvedWechatHooks.setRevokeContent : method3;
        Method method41 = (i & 8) != 0 ? resolvedWechatHooks.snsFilterMethod : method4;
        Method method42 = (i & 16) != 0 ? resolvedWechatHooks.snsExec : method5;
        Method method43 = (i & 32) != 0 ? resolvedWechatHooks.snsDelete : method6;
        Method method44 = (i & 64) != 0 ? resolvedWechatHooks.snsUpdate : method7;
        Method method45 = (i & 128) != 0 ? resolvedWechatHooks.snsRawQuery : method8;
        Method method46 = (i & 256) != 0 ? resolvedWechatHooks.insertAd : method9;
        List list2 = (i & 512) != 0 ? resolvedWechatHooks.adQueryMethods : list;
        Method method47 = (i & 1024) != 0 ? resolvedWechatHooks.feedPageList : method10;
        Method method48 = (i & 2048) != 0 ? resolvedWechatHooks.sendPatMethod : method11;
        Method method49 = (i & 4096) != 0 ? resolvedWechatHooks.voiceTransformMethod : method12;
        Method method50 = (i & 8192) != 0 ? resolvedWechatHooks.voiceEnterMethod : method13;
        Method method51 = method38;
        Method method52 = (i & 16384) != 0 ? resolvedWechatHooks.chatBindMethod : method14;
        Method method53 = (i & 32768) != 0 ? resolvedWechatHooks.snsCopyStateMethod : method15;
        Method method54 = (i & 65536) != 0 ? resolvedWechatHooks.emojiDecodeMethod : method16;
        Method method55 = (i & 131072) != 0 ? resolvedWechatHooks.silkSetSpeedMethod : method17;
        Method method56 = (i & 262144) != 0 ? resolvedWechatHooks.silkStartPlayMethod : method18;
        Method method57 = (i & 524288) != 0 ? resolvedWechatHooks.voiceForwardPrepMethod : method19;
        Class cls2 = (i & 1048576) != 0 ? resolvedWechatHooks.uploadVoiceCls : cls;
        Method method58 = (i & 2097152) != 0 ? resolvedWechatHooks.sendTypingMethod : method20;
        Method method59 = (i & 4194304) != 0 ? resolvedWechatHooks.chatMenuCreateMethod : method21;
        Method method60 = (i & 8388608) != 0 ? resolvedWechatHooks.chatMenuClickMethod : method22;
        Method method61 = (i & 16777216) != 0 ? resolvedWechatHooks.appBrandSplashAdMethod : method23;
        Method method62 = (i & 33554432) != 0 ? resolvedWechatHooks.bizAdOpenMethod : method24;
        Method method63 = (i & 67108864) != 0 ? resolvedWechatHooks.bizAdRecOpenMethod : method25;
        Method method64 = (i & 134217728) != 0 ? resolvedWechatHooks.bizAdOftenReadOpenMethod : method26;
        Method method65 = (i & 268435456) != 0 ? resolvedWechatHooks.bizAdNotifyFrameSetMethod : method27;
        Method method66 = (i & 536870912) != 0 ? resolvedWechatHooks.bizAdNotifyServerInfoMethod : method28;
        Method method67 = (i & 1073741824) != 0 ? resolvedWechatHooks.appBrandTryPreloadMethod : method29;
        Method method68 = (i & Integer.MIN_VALUE) != 0 ? resolvedWechatHooks.appBrandPreloadNextMethod : method30;
        Method method69 = (i2 & 1) != 0 ? resolvedWechatHooks.webViewPreloadMethod : method31;
        Method method70 = (i2 & 2) != 0 ? resolvedWechatHooks.webViewPreloadEnableMethod : method32;
        Method method71 = (i2 & 4) != 0 ? resolvedWechatHooks.finderTabPreloadEnableMethod : method33;
        Method method72 = (i2 & 8) != 0 ? resolvedWechatHooks.matrixTracerStartMethod : method34;
        Method method73 = (i2 & 16) != 0 ? resolvedWechatHooks.matrixPluginReportMethod : method35;
        Method method74 = (i2 & 32) != 0 ? resolvedWechatHooks.matrixTrafficStartMethod : method36;
        if ((i2 & 64) != 0) {
            method37 = method74;
            senderHooks2 = resolvedWechatHooks.sender;
        } else {
            senderHooks2 = senderHooks;
            method37 = method74;
        }
        return resolvedWechatHooks.copy(method51, method39, method40, method41, method42, method43, method44, method45, method46, list2, method47, method48, method49, method50, method52, method53, method54, method55, method56, method57, cls2, method58, method59, method60, method61, method62, method63, method64, method65, method66, method67, method68, method69, method70, method71, method72, method73, method37, senderHooks2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Method component1() {
        return this.insertMethod;
    }

    public final List<Method> component10() {
        return this.adQueryMethods;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Method component11() {
        return this.feedPageList;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Method component12() {
        return this.sendPatMethod;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Method component13() {
        return this.voiceTransformMethod;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Method component14() {
        return this.voiceEnterMethod;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Method component15() {
        return this.chatBindMethod;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Method component16() {
        return this.snsCopyStateMethod;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Method component17() {
        return this.emojiDecodeMethod;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Method component18() {
        return this.silkSetSpeedMethod;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Method component19() {
        return this.silkStartPlayMethod;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Method component2() {
        return this.revokeHandler;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final Method component20() {
        return this.voiceForwardPrepMethod;
    }

    public final Class<?> component21() {
        return this.uploadVoiceCls;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Method component22() {
        return this.sendTypingMethod;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Method component23() {
        return this.chatMenuCreateMethod;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Method component24() {
        return this.chatMenuClickMethod;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Method component25() {
        return this.appBrandSplashAdMethod;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Method component26() {
        return this.bizAdOpenMethod;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Method component27() {
        return this.bizAdRecOpenMethod;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Method component28() {
        return this.bizAdOftenReadOpenMethod;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Method component29() {
        return this.bizAdNotifyFrameSetMethod;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Method component3() {
        return this.setRevokeContent;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Method component30() {
        return this.bizAdNotifyServerInfoMethod;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Method component31() {
        return this.appBrandTryPreloadMethod;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Method component32() {
        return this.appBrandPreloadNextMethod;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Method component33() {
        return this.webViewPreloadMethod;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Method component34() {
        return this.webViewPreloadEnableMethod;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Method component35() {
        return this.finderTabPreloadEnableMethod;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final Method component36() {
        return this.matrixTracerStartMethod;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Method component37() {
        return this.matrixPluginReportMethod;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final Method component38() {
        return this.matrixTrafficStartMethod;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final SenderHooks component39() {
        return this.sender;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Method component4() {
        return this.snsFilterMethod;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Method component5() {
        return this.snsExec;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Method component6() {
        return this.snsDelete;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Method component7() {
        return this.snsUpdate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Method component8() {
        return this.snsRawQuery;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Method component9() {
        return this.insertAd;
    }

    public final ResolvedWechatHooks copy(Method insertMethod, Method revokeHandler, Method setRevokeContent, Method snsFilterMethod, Method snsExec, Method snsDelete, Method snsUpdate, Method snsRawQuery, Method insertAd, List<Method> adQueryMethods, Method feedPageList, Method sendPatMethod, Method voiceTransformMethod, Method voiceEnterMethod, Method chatBindMethod, Method snsCopyStateMethod, Method emojiDecodeMethod, Method silkSetSpeedMethod, Method silkStartPlayMethod, Method voiceForwardPrepMethod, Class<?> uploadVoiceCls, Method sendTypingMethod, Method chatMenuCreateMethod, Method chatMenuClickMethod, Method appBrandSplashAdMethod, Method bizAdOpenMethod, Method bizAdRecOpenMethod, Method bizAdOftenReadOpenMethod, Method bizAdNotifyFrameSetMethod, Method bizAdNotifyServerInfoMethod, Method appBrandTryPreloadMethod, Method appBrandPreloadNextMethod, Method webViewPreloadMethod, Method webViewPreloadEnableMethod, Method finderTabPreloadEnableMethod, Method matrixTracerStartMethod, Method matrixPluginReportMethod, Method matrixTrafficStartMethod, SenderHooks sender) {
        Intrinsics.checkNotNullParameter(adQueryMethods, "adQueryMethods");
        Intrinsics.checkNotNullParameter(sender, "sender");
        return new ResolvedWechatHooks(insertMethod, revokeHandler, setRevokeContent, snsFilterMethod, snsExec, snsDelete, snsUpdate, snsRawQuery, insertAd, adQueryMethods, feedPageList, sendPatMethod, voiceTransformMethod, voiceEnterMethod, chatBindMethod, snsCopyStateMethod, emojiDecodeMethod, silkSetSpeedMethod, silkStartPlayMethod, voiceForwardPrepMethod, uploadVoiceCls, sendTypingMethod, chatMenuCreateMethod, chatMenuClickMethod, appBrandSplashAdMethod, bizAdOpenMethod, bizAdRecOpenMethod, bizAdOftenReadOpenMethod, bizAdNotifyFrameSetMethod, bizAdNotifyServerInfoMethod, appBrandTryPreloadMethod, appBrandPreloadNextMethod, webViewPreloadMethod, webViewPreloadEnableMethod, finderTabPreloadEnableMethod, matrixTracerStartMethod, matrixPluginReportMethod, matrixTrafficStartMethod, sender);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedWechatHooks)) {
            return false;
        }
        ResolvedWechatHooks resolvedWechatHooks = (ResolvedWechatHooks) other;
        return Intrinsics.areEqual(this.insertMethod, resolvedWechatHooks.insertMethod) && Intrinsics.areEqual(this.revokeHandler, resolvedWechatHooks.revokeHandler) && Intrinsics.areEqual(this.setRevokeContent, resolvedWechatHooks.setRevokeContent) && Intrinsics.areEqual(this.snsFilterMethod, resolvedWechatHooks.snsFilterMethod) && Intrinsics.areEqual(this.snsExec, resolvedWechatHooks.snsExec) && Intrinsics.areEqual(this.snsDelete, resolvedWechatHooks.snsDelete) && Intrinsics.areEqual(this.snsUpdate, resolvedWechatHooks.snsUpdate) && Intrinsics.areEqual(this.snsRawQuery, resolvedWechatHooks.snsRawQuery) && Intrinsics.areEqual(this.insertAd, resolvedWechatHooks.insertAd) && Intrinsics.areEqual(this.adQueryMethods, resolvedWechatHooks.adQueryMethods) && Intrinsics.areEqual(this.feedPageList, resolvedWechatHooks.feedPageList) && Intrinsics.areEqual(this.sendPatMethod, resolvedWechatHooks.sendPatMethod) && Intrinsics.areEqual(this.voiceTransformMethod, resolvedWechatHooks.voiceTransformMethod) && Intrinsics.areEqual(this.voiceEnterMethod, resolvedWechatHooks.voiceEnterMethod) && Intrinsics.areEqual(this.chatBindMethod, resolvedWechatHooks.chatBindMethod) && Intrinsics.areEqual(this.snsCopyStateMethod, resolvedWechatHooks.snsCopyStateMethod) && Intrinsics.areEqual(this.emojiDecodeMethod, resolvedWechatHooks.emojiDecodeMethod) && Intrinsics.areEqual(this.silkSetSpeedMethod, resolvedWechatHooks.silkSetSpeedMethod) && Intrinsics.areEqual(this.silkStartPlayMethod, resolvedWechatHooks.silkStartPlayMethod) && Intrinsics.areEqual(this.voiceForwardPrepMethod, resolvedWechatHooks.voiceForwardPrepMethod) && Intrinsics.areEqual(this.uploadVoiceCls, resolvedWechatHooks.uploadVoiceCls) && Intrinsics.areEqual(this.sendTypingMethod, resolvedWechatHooks.sendTypingMethod) && Intrinsics.areEqual(this.chatMenuCreateMethod, resolvedWechatHooks.chatMenuCreateMethod) && Intrinsics.areEqual(this.chatMenuClickMethod, resolvedWechatHooks.chatMenuClickMethod) && Intrinsics.areEqual(this.appBrandSplashAdMethod, resolvedWechatHooks.appBrandSplashAdMethod) && Intrinsics.areEqual(this.bizAdOpenMethod, resolvedWechatHooks.bizAdOpenMethod) && Intrinsics.areEqual(this.bizAdRecOpenMethod, resolvedWechatHooks.bizAdRecOpenMethod) && Intrinsics.areEqual(this.bizAdOftenReadOpenMethod, resolvedWechatHooks.bizAdOftenReadOpenMethod) && Intrinsics.areEqual(this.bizAdNotifyFrameSetMethod, resolvedWechatHooks.bizAdNotifyFrameSetMethod) && Intrinsics.areEqual(this.bizAdNotifyServerInfoMethod, resolvedWechatHooks.bizAdNotifyServerInfoMethod) && Intrinsics.areEqual(this.appBrandTryPreloadMethod, resolvedWechatHooks.appBrandTryPreloadMethod) && Intrinsics.areEqual(this.appBrandPreloadNextMethod, resolvedWechatHooks.appBrandPreloadNextMethod) && Intrinsics.areEqual(this.webViewPreloadMethod, resolvedWechatHooks.webViewPreloadMethod) && Intrinsics.areEqual(this.webViewPreloadEnableMethod, resolvedWechatHooks.webViewPreloadEnableMethod) && Intrinsics.areEqual(this.finderTabPreloadEnableMethod, resolvedWechatHooks.finderTabPreloadEnableMethod) && Intrinsics.areEqual(this.matrixTracerStartMethod, resolvedWechatHooks.matrixTracerStartMethod) && Intrinsics.areEqual(this.matrixPluginReportMethod, resolvedWechatHooks.matrixPluginReportMethod) && Intrinsics.areEqual(this.matrixTrafficStartMethod, resolvedWechatHooks.matrixTrafficStartMethod) && Intrinsics.areEqual(this.sender, resolvedWechatHooks.sender);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((this.insertMethod == null ? 0 : this.insertMethod.hashCode()) * 31) + (this.revokeHandler == null ? 0 : this.revokeHandler.hashCode())) * 31) + (this.setRevokeContent == null ? 0 : this.setRevokeContent.hashCode())) * 31) + (this.snsFilterMethod == null ? 0 : this.snsFilterMethod.hashCode())) * 31) + (this.snsExec == null ? 0 : this.snsExec.hashCode())) * 31) + (this.snsDelete == null ? 0 : this.snsDelete.hashCode())) * 31) + (this.snsUpdate == null ? 0 : this.snsUpdate.hashCode())) * 31) + (this.snsRawQuery == null ? 0 : this.snsRawQuery.hashCode())) * 31) + (this.insertAd == null ? 0 : this.insertAd.hashCode())) * 31) + this.adQueryMethods.hashCode()) * 31) + (this.feedPageList == null ? 0 : this.feedPageList.hashCode())) * 31) + (this.sendPatMethod == null ? 0 : this.sendPatMethod.hashCode())) * 31) + (this.voiceTransformMethod == null ? 0 : this.voiceTransformMethod.hashCode())) * 31) + (this.voiceEnterMethod == null ? 0 : this.voiceEnterMethod.hashCode())) * 31) + (this.chatBindMethod == null ? 0 : this.chatBindMethod.hashCode())) * 31) + (this.snsCopyStateMethod == null ? 0 : this.snsCopyStateMethod.hashCode())) * 31) + (this.emojiDecodeMethod == null ? 0 : this.emojiDecodeMethod.hashCode())) * 31) + (this.silkSetSpeedMethod == null ? 0 : this.silkSetSpeedMethod.hashCode())) * 31) + (this.silkStartPlayMethod == null ? 0 : this.silkStartPlayMethod.hashCode())) * 31) + (this.voiceForwardPrepMethod == null ? 0 : this.voiceForwardPrepMethod.hashCode())) * 31) + (this.uploadVoiceCls == null ? 0 : this.uploadVoiceCls.hashCode())) * 31) + (this.sendTypingMethod == null ? 0 : this.sendTypingMethod.hashCode())) * 31) + (this.chatMenuCreateMethod == null ? 0 : this.chatMenuCreateMethod.hashCode())) * 31) + (this.chatMenuClickMethod == null ? 0 : this.chatMenuClickMethod.hashCode())) * 31) + (this.appBrandSplashAdMethod == null ? 0 : this.appBrandSplashAdMethod.hashCode())) * 31) + (this.bizAdOpenMethod == null ? 0 : this.bizAdOpenMethod.hashCode())) * 31) + (this.bizAdRecOpenMethod == null ? 0 : this.bizAdRecOpenMethod.hashCode())) * 31) + (this.bizAdOftenReadOpenMethod == null ? 0 : this.bizAdOftenReadOpenMethod.hashCode())) * 31) + (this.bizAdNotifyFrameSetMethod == null ? 0 : this.bizAdNotifyFrameSetMethod.hashCode())) * 31) + (this.bizAdNotifyServerInfoMethod == null ? 0 : this.bizAdNotifyServerInfoMethod.hashCode())) * 31) + (this.appBrandTryPreloadMethod == null ? 0 : this.appBrandTryPreloadMethod.hashCode())) * 31) + (this.appBrandPreloadNextMethod == null ? 0 : this.appBrandPreloadNextMethod.hashCode())) * 31) + (this.webViewPreloadMethod == null ? 0 : this.webViewPreloadMethod.hashCode())) * 31) + (this.webViewPreloadEnableMethod == null ? 0 : this.webViewPreloadEnableMethod.hashCode())) * 31) + (this.finderTabPreloadEnableMethod == null ? 0 : this.finderTabPreloadEnableMethod.hashCode())) * 31) + (this.matrixTracerStartMethod == null ? 0 : this.matrixTracerStartMethod.hashCode())) * 31) + (this.matrixPluginReportMethod == null ? 0 : this.matrixPluginReportMethod.hashCode())) * 31) + (this.matrixTrafficStartMethod != null ? this.matrixTrafficStartMethod.hashCode() : 0)) * 31) + this.sender.hashCode();
    }

    public String toString() {
        return "ResolvedWechatHooks(insertMethod=" + this.insertMethod + ", revokeHandler=" + this.revokeHandler + ", setRevokeContent=" + this.setRevokeContent + ", snsFilterMethod=" + this.snsFilterMethod + ", snsExec=" + this.snsExec + ", snsDelete=" + this.snsDelete + ", snsUpdate=" + this.snsUpdate + ", snsRawQuery=" + this.snsRawQuery + ", insertAd=" + this.insertAd + ", adQueryMethods=" + this.adQueryMethods + ", feedPageList=" + this.feedPageList + ", sendPatMethod=" + this.sendPatMethod + ", voiceTransformMethod=" + this.voiceTransformMethod + ", voiceEnterMethod=" + this.voiceEnterMethod + ", chatBindMethod=" + this.chatBindMethod + ", snsCopyStateMethod=" + this.snsCopyStateMethod + ", emojiDecodeMethod=" + this.emojiDecodeMethod + ", silkSetSpeedMethod=" + this.silkSetSpeedMethod + ", silkStartPlayMethod=" + this.silkStartPlayMethod + ", voiceForwardPrepMethod=" + this.voiceForwardPrepMethod + ", uploadVoiceCls=" + this.uploadVoiceCls + ", sendTypingMethod=" + this.sendTypingMethod + ", chatMenuCreateMethod=" + this.chatMenuCreateMethod + ", chatMenuClickMethod=" + this.chatMenuClickMethod + ", appBrandSplashAdMethod=" + this.appBrandSplashAdMethod + ", bizAdOpenMethod=" + this.bizAdOpenMethod + ", bizAdRecOpenMethod=" + this.bizAdRecOpenMethod + ", bizAdOftenReadOpenMethod=" + this.bizAdOftenReadOpenMethod + ", bizAdNotifyFrameSetMethod=" + this.bizAdNotifyFrameSetMethod + ", bizAdNotifyServerInfoMethod=" + this.bizAdNotifyServerInfoMethod + ", appBrandTryPreloadMethod=" + this.appBrandTryPreloadMethod + ", appBrandPreloadNextMethod=" + this.appBrandPreloadNextMethod + ", webViewPreloadMethod=" + this.webViewPreloadMethod + ", webViewPreloadEnableMethod=" + this.webViewPreloadEnableMethod + ", finderTabPreloadEnableMethod=" + this.finderTabPreloadEnableMethod + ", matrixTracerStartMethod=" + this.matrixTracerStartMethod + ", matrixPluginReportMethod=" + this.matrixPluginReportMethod + ", matrixTrafficStartMethod=" + this.matrixTrafficStartMethod + ", sender=" + this.sender + ")";
    }

    public ResolvedWechatHooks(Method insertMethod, Method revokeHandler, Method setRevokeContent, Method snsFilterMethod, Method snsExec, Method snsDelete, Method snsUpdate, Method snsRawQuery, Method insertAd, List<Method> adQueryMethods, Method feedPageList, Method sendPatMethod, Method voiceTransformMethod, Method voiceEnterMethod, Method chatBindMethod, Method snsCopyStateMethod, Method emojiDecodeMethod, Method silkSetSpeedMethod, Method silkStartPlayMethod, Method voiceForwardPrepMethod, Class<?> cls, Method sendTypingMethod, Method chatMenuCreateMethod, Method chatMenuClickMethod, Method appBrandSplashAdMethod, Method bizAdOpenMethod, Method bizAdRecOpenMethod, Method bizAdOftenReadOpenMethod, Method bizAdNotifyFrameSetMethod, Method bizAdNotifyServerInfoMethod, Method appBrandTryPreloadMethod, Method appBrandPreloadNextMethod, Method webViewPreloadMethod, Method webViewPreloadEnableMethod, Method finderTabPreloadEnableMethod, Method matrixTracerStartMethod, Method matrixPluginReportMethod, Method matrixTrafficStartMethod, SenderHooks sender) {
        Intrinsics.checkNotNullParameter(adQueryMethods, "adQueryMethods");
        Intrinsics.checkNotNullParameter(sender, "sender");
        this.insertMethod = insertMethod;
        this.revokeHandler = revokeHandler;
        this.setRevokeContent = setRevokeContent;
        this.snsFilterMethod = snsFilterMethod;
        this.snsExec = snsExec;
        this.snsDelete = snsDelete;
        this.snsUpdate = snsUpdate;
        this.snsRawQuery = snsRawQuery;
        this.insertAd = insertAd;
        this.adQueryMethods = adQueryMethods;
        this.feedPageList = feedPageList;
        this.sendPatMethod = sendPatMethod;
        this.voiceTransformMethod = voiceTransformMethod;
        this.voiceEnterMethod = voiceEnterMethod;
        this.chatBindMethod = chatBindMethod;
        this.snsCopyStateMethod = snsCopyStateMethod;
        this.emojiDecodeMethod = emojiDecodeMethod;
        this.silkSetSpeedMethod = silkSetSpeedMethod;
        this.silkStartPlayMethod = silkStartPlayMethod;
        this.voiceForwardPrepMethod = voiceForwardPrepMethod;
        this.uploadVoiceCls = cls;
        this.sendTypingMethod = sendTypingMethod;
        this.chatMenuCreateMethod = chatMenuCreateMethod;
        this.chatMenuClickMethod = chatMenuClickMethod;
        this.appBrandSplashAdMethod = appBrandSplashAdMethod;
        this.bizAdOpenMethod = bizAdOpenMethod;
        this.bizAdRecOpenMethod = bizAdRecOpenMethod;
        this.bizAdOftenReadOpenMethod = bizAdOftenReadOpenMethod;
        this.bizAdNotifyFrameSetMethod = bizAdNotifyFrameSetMethod;
        this.bizAdNotifyServerInfoMethod = bizAdNotifyServerInfoMethod;
        this.appBrandTryPreloadMethod = appBrandTryPreloadMethod;
        this.appBrandPreloadNextMethod = appBrandPreloadNextMethod;
        this.webViewPreloadMethod = webViewPreloadMethod;
        this.webViewPreloadEnableMethod = webViewPreloadEnableMethod;
        this.finderTabPreloadEnableMethod = finderTabPreloadEnableMethod;
        this.matrixTracerStartMethod = matrixTracerStartMethod;
        this.matrixPluginReportMethod = matrixPluginReportMethod;
        this.matrixTrafficStartMethod = matrixTrafficStartMethod;
        this.sender = sender;
    }

    public final Method getInsertMethod() {
        return this.insertMethod;
    }

    public final Method getRevokeHandler() {
        return this.revokeHandler;
    }

    public final Method getSetRevokeContent() {
        return this.setRevokeContent;
    }

    public final Method getSnsFilterMethod() {
        return this.snsFilterMethod;
    }

    public final Method getSnsExec() {
        return this.snsExec;
    }

    public final Method getSnsDelete() {
        return this.snsDelete;
    }

    public final Method getSnsUpdate() {
        return this.snsUpdate;
    }

    public final Method getSnsRawQuery() {
        return this.snsRawQuery;
    }

    public final Method getInsertAd() {
        return this.insertAd;
    }

    public final List<Method> getAdQueryMethods() {
        return this.adQueryMethods;
    }

    public final Method getFeedPageList() {
        return this.feedPageList;
    }

    public final Method getSendPatMethod() {
        return this.sendPatMethod;
    }

    public final Method getVoiceTransformMethod() {
        return this.voiceTransformMethod;
    }

    public final Method getVoiceEnterMethod() {
        return this.voiceEnterMethod;
    }

    public final Method getChatBindMethod() {
        return this.chatBindMethod;
    }

    public final Method getSnsCopyStateMethod() {
        return this.snsCopyStateMethod;
    }

    public final Method getEmojiDecodeMethod() {
        return this.emojiDecodeMethod;
    }

    public final Method getSilkSetSpeedMethod() {
        return this.silkSetSpeedMethod;
    }

    public final Method getSilkStartPlayMethod() {
        return this.silkStartPlayMethod;
    }

    public final Method getVoiceForwardPrepMethod() {
        return this.voiceForwardPrepMethod;
    }

    public final Class<?> getUploadVoiceCls() {
        return this.uploadVoiceCls;
    }

    public final Method getSendTypingMethod() {
        return this.sendTypingMethod;
    }

    public final Method getChatMenuCreateMethod() {
        return this.chatMenuCreateMethod;
    }

    public final Method getChatMenuClickMethod() {
        return this.chatMenuClickMethod;
    }

    public final Method getAppBrandSplashAdMethod() {
        return this.appBrandSplashAdMethod;
    }

    public final Method getBizAdOpenMethod() {
        return this.bizAdOpenMethod;
    }

    public final Method getBizAdRecOpenMethod() {
        return this.bizAdRecOpenMethod;
    }

    public final Method getBizAdOftenReadOpenMethod() {
        return this.bizAdOftenReadOpenMethod;
    }

    public final Method getBizAdNotifyFrameSetMethod() {
        return this.bizAdNotifyFrameSetMethod;
    }

    public final Method getBizAdNotifyServerInfoMethod() {
        return this.bizAdNotifyServerInfoMethod;
    }

    public final Method getAppBrandTryPreloadMethod() {
        return this.appBrandTryPreloadMethod;
    }

    public final Method getAppBrandPreloadNextMethod() {
        return this.appBrandPreloadNextMethod;
    }

    public final Method getWebViewPreloadMethod() {
        return this.webViewPreloadMethod;
    }

    public final Method getWebViewPreloadEnableMethod() {
        return this.webViewPreloadEnableMethod;
    }

    public final Method getFinderTabPreloadEnableMethod() {
        return this.finderTabPreloadEnableMethod;
    }

    public final Method getMatrixTracerStartMethod() {
        return this.matrixTracerStartMethod;
    }

    public final Method getMatrixPluginReportMethod() {
        return this.matrixPluginReportMethod;
    }

    public final Method getMatrixTrafficStartMethod() {
        return this.matrixTrafficStartMethod;
    }

    public final SenderHooks getSender() {
        return this.sender;
    }
}
