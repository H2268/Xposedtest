package com.qq.xposedtest.wechat;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WechatHook.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/qq/xposedtest/wechat/MsgSnapshot;", "", "talker", "", "type", "", "content", "createTime", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;J)V", "getTalker", "()Ljava/lang/String;", "getType", "()I", "getContent", "getCreateTime", "()J", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class MsgSnapshot {
    private final String content;
    private final long createTime;
    private final String talker;
    private final int type;

    public static /* synthetic */ MsgSnapshot copy$default(MsgSnapshot msgSnapshot, String str, int i, String str2, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = msgSnapshot.talker;
        }
        if ((i2 & 2) != 0) {
            i = msgSnapshot.type;
        }
        if ((i2 & 4) != 0) {
            str2 = msgSnapshot.content;
        }
        if ((i2 & 8) != 0) {
            j = msgSnapshot.createTime;
        }
        String str3 = str2;
        return msgSnapshot.copy(str, i, str3, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String component1() {
        return this.talker;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int component2() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String component3() {
        return this.content;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long component4() {
        return this.createTime;
    }

    public final MsgSnapshot copy(String talker, int type, String content, long createTime) {
        Intrinsics.checkNotNullParameter(talker, "talker");
        Intrinsics.checkNotNullParameter(content, "content");
        return new MsgSnapshot(talker, type, content, createTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MsgSnapshot)) {
            return false;
        }
        MsgSnapshot msgSnapshot = (MsgSnapshot) other;
        return Intrinsics.areEqual(this.talker, msgSnapshot.talker) && this.type == msgSnapshot.type && Intrinsics.areEqual(this.content, msgSnapshot.content) && this.createTime == msgSnapshot.createTime;
    }

    public int hashCode() {
        return (((((this.talker.hashCode() * 31) + Integer.hashCode(this.type)) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.createTime);
    }

    public String toString() {
        return "MsgSnapshot(talker=" + this.talker + ", type=" + this.type + ", content=" + this.content + ", createTime=" + this.createTime + ")";
    }

    public MsgSnapshot(String talker, int type, String content, long createTime) {
        Intrinsics.checkNotNullParameter(talker, "talker");
        Intrinsics.checkNotNullParameter(content, "content");
        this.talker = talker;
        this.type = type;
        this.content = content;
        this.createTime = createTime;
    }

    public final String getTalker() {
        return this.talker;
    }

    public final int getType() {
        return this.type;
    }

    public final String getContent() {
        return this.content;
    }

    public final long getCreateTime() {
        return this.createTime;
    }
}
