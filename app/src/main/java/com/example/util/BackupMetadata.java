package com.example.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/example/util/BackupMetadata;", "", "version", "", "appName", "", "exportedAt", "", "exportedAtFormatted", "userName", "userEmail", "currencyCode", "<init>", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()I", "getAppName", "()Ljava/lang/String;", "getExportedAt", "()J", "getExportedAtFormatted", "getUserName", "getUserEmail", "getCurrencyCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class BackupMetadata {
    public static final int $stable = 0;
    private final String appName;
    private final String currencyCode;
    private final long exportedAt;
    private final String exportedAtFormatted;
    private final String userEmail;
    private final String userName;
    private final int version;

    public BackupMetadata() {
        this(0, null, 0L, null, null, null, null, 127, null);
    }

    public BackupMetadata(int i, String str, long j, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "appName");
        Intrinsics.checkNotNullParameter(str2, "exportedAtFormatted");
        Intrinsics.checkNotNullParameter(str3, "userName");
        Intrinsics.checkNotNullParameter(str4, "userEmail");
        Intrinsics.checkNotNullParameter(str5, "currencyCode");
        this.version = i;
        this.appName = str;
        this.exportedAt = j;
        this.exportedAtFormatted = str2;
        this.userName = str3;
        this.userEmail = str4;
        this.currencyCode = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ BackupMetadata(int r2, java.lang.String r3, long r4, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r1 = this;
            r11 = r10 & 1
            if (r11 == 0) goto L5
            r2 = 1
        L5:
            r11 = r10 & 2
            if (r11 == 0) goto Lb
            java.lang.String r3 = "TakaPulse"
        Lb:
            r11 = r10 & 4
            if (r11 == 0) goto L13
            long r4 = java.lang.System.currentTimeMillis()
        L13:
            r11 = r10 & 8
            if (r11 == 0) goto L30
            java.text.SimpleDateFormat r6 = new java.text.SimpleDateFormat
            java.lang.String r11 = "yyyy-MM-dd HH:mm:ss"
            java.util.Locale r0 = java.util.Locale.getDefault()
            r6.<init>(r11, r0)
            java.util.Date r11 = new java.util.Date
            r11.<init>()
            java.lang.String r6 = r6.format(r11)
            java.lang.String r11 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r11)
        L30:
            r11 = r10 & 16
            java.lang.String r0 = ""
            if (r11 == 0) goto L37
            r7 = r0
        L37:
            r11 = r10 & 32
            if (r11 == 0) goto L3c
            r8 = r0
        L3c:
            r10 = r10 & 64
            if (r10 == 0) goto L42
            java.lang.String r9 = "BDT"
        L42:
            r10 = r8
            r11 = r9
            r8 = r6
            r9 = r7
            r6 = r4
            r4 = r2
            r5 = r3
            r3 = r1
            r3.<init>(r4, r5, r6, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.util.BackupMetadata.<init>(int, java.lang.String, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public static /* synthetic */ BackupMetadata copy$default(BackupMetadata backupMetadata, int i, String str, long j, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = backupMetadata.version;
        }
        if ((i2 & 2) != 0) {
            str = backupMetadata.appName;
        }
        if ((i2 & 4) != 0) {
            j = backupMetadata.exportedAt;
        }
        if ((i2 & 8) != 0) {
            str2 = backupMetadata.exportedAtFormatted;
        }
        if ((i2 & 16) != 0) {
            str3 = backupMetadata.userName;
        }
        if ((i2 & 32) != 0) {
            str4 = backupMetadata.userEmail;
        }
        if ((i2 & 64) != 0) {
            str5 = backupMetadata.currencyCode;
        }
        long j2 = j;
        return backupMetadata.copy(i, str, j2, str2, str3, str4, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* renamed from: component3, reason: from getter */
    public final long getExportedAt() {
        return this.exportedAt;
    }

    /* renamed from: component4, reason: from getter */
    public final String getExportedAtFormatted() {
        return this.exportedAtFormatted;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final BackupMetadata copy(int version, String appName, long exportedAt, String exportedAtFormatted, String userName, String userEmail, String currencyCode) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(exportedAtFormatted, "exportedAtFormatted");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        return new BackupMetadata(version, appName, exportedAt, exportedAtFormatted, userName, userEmail, currencyCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupMetadata)) {
            return false;
        }
        BackupMetadata backupMetadata = (BackupMetadata) other;
        return this.version == backupMetadata.version && Intrinsics.areEqual(this.appName, backupMetadata.appName) && this.exportedAt == backupMetadata.exportedAt && Intrinsics.areEqual(this.exportedAtFormatted, backupMetadata.exportedAtFormatted) && Intrinsics.areEqual(this.userName, backupMetadata.userName) && Intrinsics.areEqual(this.userEmail, backupMetadata.userEmail) && Intrinsics.areEqual(this.currencyCode, backupMetadata.currencyCode);
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final long getExportedAt() {
        return this.exportedAt;
    }

    public final String getExportedAtFormatted() {
        return this.exportedAtFormatted;
    }

    public final String getUserEmail() {
        return this.userEmail;
    }

    public final String getUserName() {
        return this.userName;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.version) * 31) + this.appName.hashCode()) * 31) + Long.hashCode(this.exportedAt)) * 31) + this.exportedAtFormatted.hashCode()) * 31) + this.userName.hashCode()) * 31) + this.userEmail.hashCode()) * 31) + this.currencyCode.hashCode();
    }

    public String toString() {
        return "BackupMetadata(version=" + this.version + ", appName=" + this.appName + ", exportedAt=" + this.exportedAt + ", exportedAtFormatted=" + this.exportedAtFormatted + ", userName=" + this.userName + ", userEmail=" + this.userEmail + ", currencyCode=" + this.currencyCode + ")";
    }
}
