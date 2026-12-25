package com.qq.xposedtest.wechat;

import kotlin.Metadata;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: compiled from: WechatHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"TAG", "", "SNAPSHOT_CACHE_LIMIT", "", "GROUP_SENDER_PREFIX", "Lkotlin/text/Regex;", "XML_TITLE_REGEX", "app_debug"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WechatHookKt {
    static final int SNAPSHOT_CACHE_LIMIT = 300;
    static final String TAG = "hxd111";
    static final Regex GROUP_SENDER_PREFIX = new Regex("^[A-Za-z0-9_\\-@.]+:\\s*\n");
    static final Regex XML_TITLE_REGEX = new Regex("<title>(.*?)</title>", RegexOption.DOT_MATCHES_ALL);
}
