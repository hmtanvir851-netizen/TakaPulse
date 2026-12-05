package com.example.model;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\tHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0005HÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010#J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0013HÆ\u0003J\u0094\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0013HÆ\u0001¢\u0006\u0002\u00107J\u0013\u00108\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010(¨\u0006="}, d2 = {"Lcom/example/model/TransactionItem;", "", "id", "", "title", "", "amount", "", "type", "Lcom/example/model/TransactionType;", "categoryId", "categoryName", "accountId", "accountName", "toAccountId", "toAccountName", "timestamp", "note", "isAiGenerated", "", "<init>", "(JLjava/lang/String;DLcom/example/model/TransactionType;JLjava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;JLjava/lang/String;Z)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getAmount", "()D", "getType", "()Lcom/example/model/TransactionType;", "getCategoryId", "getCategoryName", "getAccountId", "getAccountName", "getToAccountId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getToAccountName", "getTimestamp", "getNote", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(JLjava/lang/String;DLcom/example/model/TransactionType;JLjava/lang/String;JLjava/lang/String;Ljava/lang/Long;Ljava/lang/String;JLjava/lang/String;Z)Lcom/example/model/TransactionItem;", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class TransactionItem {
    public static final int $stable = 0;
    private final long accountId;
    private final String accountName;
    private final double amount;
    private final long categoryId;
    private final String categoryName;
    private final long id;
    private final boolean isAiGenerated;
    private final String note;
    private final long timestamp;
    private final String title;
    private final Long toAccountId;
    private final String toAccountName;
    private final TransactionType type;

    public TransactionItem(long j, String str, double d, TransactionType transactionType, long j2, String str2, long j3, String str3, Long l, String str4, long j4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(transactionType, "type");
        Intrinsics.checkNotNullParameter(str2, "categoryName");
        Intrinsics.checkNotNullParameter(str3, "accountName");
        Intrinsics.checkNotNullParameter(str5, "note");
        this.id = j;
        this.title = str;
        this.amount = d;
        this.type = transactionType;
        this.categoryId = j2;
        this.categoryName = str2;
        this.accountId = j3;
        this.accountName = str3;
        this.toAccountId = l;
        this.toAccountName = str4;
        this.timestamp = j4;
        this.note = str5;
        this.isAiGenerated = z;
    }

    public /* synthetic */ TransactionItem(long j, String str, double d, TransactionType transactionType, long j2, String str2, long j3, String str3, Long l, String str4, long j4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, d, transactionType, j2, str2, j3, str3, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : l, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str4, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? System.currentTimeMillis() : j4, (i & 2048) != 0 ? "" : str5, (i & BlockstoreClient.MAX_SIZE) != 0 ? false : z);
    }

    public static /* synthetic */ TransactionItem copy$default(TransactionItem transactionItem, long j, String str, double d, TransactionType transactionType, long j2, String str2, long j3, String str3, Long l, String str4, long j4, String str5, boolean z, int i, Object obj) {
        long j5 = (i & 1) != 0 ? transactionItem.id : j;
        return transactionItem.copy(j5, (i & 2) != 0 ? transactionItem.title : str, (i & 4) != 0 ? transactionItem.amount : d, (i & 8) != 0 ? transactionItem.type : transactionType, (i & 16) != 0 ? transactionItem.categoryId : j2, (i & 32) != 0 ? transactionItem.categoryName : str2, (i & 64) != 0 ? transactionItem.accountId : j3, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? transactionItem.accountName : str3, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? transactionItem.toAccountId : l, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? transactionItem.toAccountName : str4, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? transactionItem.timestamp : j4, (i & 2048) != 0 ? transactionItem.note : str5, (i & BlockstoreClient.MAX_SIZE) != 0 ? transactionItem.isAiGenerated : z);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final String getToAccountName() {
        return this.toAccountName;
    }

    /* renamed from: component11, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component12, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* renamed from: component13, reason: from getter */
    public final boolean getIsAiGenerated() {
        return this.isAiGenerated;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component4, reason: from getter */
    public final TransactionType getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final long getCategoryId() {
        return this.categoryId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: component7, reason: from getter */
    public final long getAccountId() {
        return this.accountId;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    /* renamed from: component9, reason: from getter */
    public final Long getToAccountId() {
        return this.toAccountId;
    }

    public final TransactionItem copy(long id, String title, double amount, TransactionType type, long categoryId, String categoryName, long accountId, String accountName, Long toAccountId, String toAccountName, long timestamp, String note, boolean isAiGenerated) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(note, "note");
        return new TransactionItem(id, title, amount, type, categoryId, categoryName, accountId, accountName, toAccountId, toAccountName, timestamp, note, isAiGenerated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionItem)) {
            return false;
        }
        TransactionItem transactionItem = (TransactionItem) other;
        return this.id == transactionItem.id && Intrinsics.areEqual(this.title, transactionItem.title) && Double.compare(this.amount, transactionItem.amount) == 0 && this.type == transactionItem.type && this.categoryId == transactionItem.categoryId && Intrinsics.areEqual(this.categoryName, transactionItem.categoryName) && this.accountId == transactionItem.accountId && Intrinsics.areEqual(this.accountName, transactionItem.accountName) && Intrinsics.areEqual(this.toAccountId, transactionItem.toAccountId) && Intrinsics.areEqual(this.toAccountName, transactionItem.toAccountName) && this.timestamp == transactionItem.timestamp && Intrinsics.areEqual(this.note, transactionItem.note) && this.isAiGenerated == transactionItem.isAiGenerated;
    }

    public final long getAccountId() {
        return this.accountId;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final long getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final long getId() {
        return this.id;
    }

    public final String getNote() {
        return this.note;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getToAccountId() {
        return this.toAccountId;
    }

    public final String getToAccountName() {
        return this.toAccountName;
    }

    public final TransactionType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.id);
        int hashCode2 = this.title.hashCode();
        int hashCode3 = Double.hashCode(this.amount);
        int hashCode4 = this.type.hashCode();
        int hashCode5 = Long.hashCode(this.categoryId);
        int hashCode6 = this.categoryName.hashCode();
        int hashCode7 = Long.hashCode(this.accountId);
        int hashCode8 = this.accountName.hashCode();
        return (((((((((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7) * 31) + hashCode8) * 31) + (this.toAccountId == null ? 0 : this.toAccountId.hashCode())) * 31) + (this.toAccountName != null ? this.toAccountName.hashCode() : 0)) * 31) + Long.hashCode(this.timestamp)) * 31) + this.note.hashCode()) * 31) + Boolean.hashCode(this.isAiGenerated);
    }

    public final boolean isAiGenerated() {
        return this.isAiGenerated;
    }

    public String toString() {
        return "TransactionItem(id=" + this.id + ", title=" + this.title + ", amount=" + this.amount + ", type=" + this.type + ", categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", accountId=" + this.accountId + ", accountName=" + this.accountName + ", toAccountId=" + this.toAccountId + ", toAccountName=" + this.toAccountName + ", timestamp=" + this.timestamp + ", note=" + this.note + ", isAiGenerated=" + this.isAiGenerated + ")";
    }
}
