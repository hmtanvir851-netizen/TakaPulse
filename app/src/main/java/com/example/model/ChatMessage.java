package com.example.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0011¨\u0006#"}, d2 = {"Lcom/example/model/ChatMessage;", "", "id", "", "text", "isUser", "", "timestamp", "", "modelUsed", "roleId", "isError", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getText", "()Z", "getTimestamp", "()J", "getModelUsed", "getRoleId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class ChatMessage {
    public static final int $stable = 0;
    private final String id;
    private final boolean isError;
    private final boolean isUser;
    private final String modelUsed;
    private final String roleId;
    private final String text;
    private final long timestamp;

    public ChatMessage(String str, String str2, boolean z, long j, String str3, String str4, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "text");
        this.id = str;
        this.text = str2;
        this.isUser = z;
        this.timestamp = j;
        this.modelUsed = str3;
        this.roleId = str4;
        this.isError = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ ChatMessage(java.lang.String r11, java.lang.String r12, boolean r13, long r14, java.lang.String r16, java.lang.String r17, boolean r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
        /*
            r10 = this;
            r0 = r19 & 1
            if (r0 == 0) goto L11
            java.util.UUID r11 = java.util.UUID.randomUUID()
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r0)
        L11:
            r2 = r11
            r11 = r19 & 8
            if (r11 == 0) goto L1c
            long r0 = java.lang.System.currentTimeMillis()
            r5 = r0
            goto L1d
        L1c:
            r5 = r14
        L1d:
            r11 = r19 & 16
            r0 = 0
            if (r11 == 0) goto L24
            r7 = r0
            goto L26
        L24:
            r7 = r16
        L26:
            r11 = r19 & 32
            if (r11 == 0) goto L2c
            r8 = r0
            goto L2e
        L2c:
            r8 = r17
        L2e:
            r11 = r19 & 64
            if (r11 == 0) goto L35
            r11 = 0
            r9 = r11
            goto L37
        L35:
            r9 = r18
        L37:
            r1 = r10
            r3 = r12
            r4 = r13
            r1.<init>(r2, r3, r4, r5, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.model.ChatMessage.<init>(java.lang.String, java.lang.String, boolean, long, java.lang.String, java.lang.String, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ ChatMessage copy$default(ChatMessage chatMessage, String str, String str2, boolean z, long j, String str3, String str4, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = chatMessage.id;
        }
        if ((i & 2) != 0) {
            str2 = chatMessage.text;
        }
        if ((i & 4) != 0) {
            z = chatMessage.isUser;
        }
        if ((i & 8) != 0) {
            j = chatMessage.timestamp;
        }
        if ((i & 16) != 0) {
            str3 = chatMessage.modelUsed;
        }
        if ((i & 32) != 0) {
            str4 = chatMessage.roleId;
        }
        if ((i & 64) != 0) {
            z2 = chatMessage.isError;
        }
        boolean z3 = z2;
        String str5 = str3;
        long j2 = j;
        boolean z4 = z;
        return chatMessage.copy(str, str2, z4, j2, str5, str4, z3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsUser() {
        return this.isUser;
    }

    /* renamed from: component4, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component5, reason: from getter */
    public final String getModelUsed() {
        return this.modelUsed;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRoleId() {
        return this.roleId;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsError() {
        return this.isError;
    }

    public final ChatMessage copy(String id, String text, boolean isUser, long timestamp, String modelUsed, String roleId, boolean isError) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        return new ChatMessage(id, text, isUser, timestamp, modelUsed, roleId, isError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessage)) {
            return false;
        }
        ChatMessage chatMessage = (ChatMessage) other;
        return Intrinsics.areEqual(this.id, chatMessage.id) && Intrinsics.areEqual(this.text, chatMessage.text) && this.isUser == chatMessage.isUser && this.timestamp == chatMessage.timestamp && Intrinsics.areEqual(this.modelUsed, chatMessage.modelUsed) && Intrinsics.areEqual(this.roleId, chatMessage.roleId) && this.isError == chatMessage.isError;
    }

    public final String getId() {
        return this.id;
    }

    public final String getModelUsed() {
        return this.modelUsed;
    }

    public final String getRoleId() {
        return this.roleId;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int hashCode = this.id.hashCode();
        int hashCode2 = this.text.hashCode();
        int hashCode3 = Boolean.hashCode(this.isUser);
        int hashCode4 = Long.hashCode(this.timestamp);
        return (((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + (this.modelUsed == null ? 0 : this.modelUsed.hashCode())) * 31) + (this.roleId != null ? this.roleId.hashCode() : 0)) * 31) + Boolean.hashCode(this.isError);
    }

    public final boolean isError() {
        return this.isError;
    }

    public final boolean isUser() {
        return this.isUser;
    }

    public String toString() {
        return "ChatMessage(id=" + this.id + ", text=" + this.text + ", isUser=" + this.isUser + ", timestamp=" + this.timestamp + ", modelUsed=" + this.modelUsed + ", roleId=" + this.roleId + ", isError=" + this.isError + ")";
    }
}
