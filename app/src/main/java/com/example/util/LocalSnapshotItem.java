package com.example.util;

import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/example/util/LocalSnapshotItem;", "", "file", "Ljava/io/File;", "name", "", "sizeBytes", "", "lastModified", "formattedDate", "<init>", "(Ljava/io/File;Ljava/lang/String;JJLjava/lang/String;)V", "getFile", "()Ljava/io/File;", "getName", "()Ljava/lang/String;", "getSizeBytes", "()J", "getLastModified", "getFormattedDate", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class LocalSnapshotItem {
    public static final int $stable = 8;
    private final File file;
    private final String formattedDate;
    private final long lastModified;
    private final String name;
    private final long sizeBytes;

    public LocalSnapshotItem(File file, String str, long j, long j2, String str2) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "formattedDate");
        this.file = file;
        this.name = str;
        this.sizeBytes = j;
        this.lastModified = j2;
        this.formattedDate = str2;
    }

    public static /* synthetic */ LocalSnapshotItem copy$default(LocalSnapshotItem localSnapshotItem, File file, String str, long j, long j2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            file = localSnapshotItem.file;
        }
        if ((i & 2) != 0) {
            str = localSnapshotItem.name;
        }
        if ((i & 4) != 0) {
            j = localSnapshotItem.sizeBytes;
        }
        if ((i & 8) != 0) {
            j2 = localSnapshotItem.lastModified;
        }
        if ((i & 16) != 0) {
            str2 = localSnapshotItem.formattedDate;
        }
        String str3 = str2;
        long j3 = j2;
        return localSnapshotItem.copy(file, str, j, j3, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final File getFile() {
        return this.file;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    /* renamed from: component4, reason: from getter */
    public final long getLastModified() {
        return this.lastModified;
    }

    /* renamed from: component5, reason: from getter */
    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public final LocalSnapshotItem copy(File file, String name, long sizeBytes, long lastModified, String formattedDate) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(formattedDate, "formattedDate");
        return new LocalSnapshotItem(file, name, sizeBytes, lastModified, formattedDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalSnapshotItem)) {
            return false;
        }
        LocalSnapshotItem localSnapshotItem = (LocalSnapshotItem) other;
        return Intrinsics.areEqual(this.file, localSnapshotItem.file) && Intrinsics.areEqual(this.name, localSnapshotItem.name) && this.sizeBytes == localSnapshotItem.sizeBytes && this.lastModified == localSnapshotItem.lastModified && Intrinsics.areEqual(this.formattedDate, localSnapshotItem.formattedDate);
    }

    public final File getFile() {
        return this.file;
    }

    public final String getFormattedDate() {
        return this.formattedDate;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSizeBytes() {
        return this.sizeBytes;
    }

    public int hashCode() {
        return (((((((this.file.hashCode() * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.sizeBytes)) * 31) + Long.hashCode(this.lastModified)) * 31) + this.formattedDate.hashCode();
    }

    public String toString() {
        return "LocalSnapshotItem(file=" + this.file + ", name=" + this.name + ", sizeBytes=" + this.sizeBytes + ", lastModified=" + this.lastModified + ", formattedDate=" + this.formattedDate + ")";
    }
}
