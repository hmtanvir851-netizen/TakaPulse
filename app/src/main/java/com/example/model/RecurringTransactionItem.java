package com.example.model;

import com.google.android.gms.auth.blockstore.BlockstoreClient;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b8\b\u0087\b\u0018\u00002\u00020\u0001B±\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\tHÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u000fHÆ\u0003J\t\u0010@\u001a\u00020\u0011HÆ\u0003J\t\u0010A\u001a\u00020\u0011HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00101J\t\u0010E\u001a\u00020\u0017HÆ\u0003J\t\u0010F\u001a\u00020\u0017HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0011HÆ\u0003JÄ\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u0011HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00172\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\u0011HÖ\u0001J\t\u0010N\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010 R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010 R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001eR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00102\u001a\u0004\b0\u00101R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0018\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u00104R\u0011\u0010\u0019\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010 R\u0011\u0010\u001a\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,¨\u0006O"}, d2 = {"Lcom/example/model/RecurringTransactionItem;", "", "id", "", "title", "", "amount", "", "type", "Lcom/example/model/TransactionType;", "categoryId", "categoryName", "accountId", "accountName", "frequency", "Lcom/example/model/RecurringFrequency;", "intervalDays", "", "dayOfMonth", "startDate", "nextDueDate", "lastProcessedDate", "autoDeduct", "", "isActive", "note", "totalOccurrencesProcessed", "<init>", "(JLjava/lang/String;DLcom/example/model/TransactionType;JLjava/lang/String;JLjava/lang/String;Lcom/example/model/RecurringFrequency;IIJJLjava/lang/Long;ZZLjava/lang/String;I)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getAmount", "()D", "getType", "()Lcom/example/model/TransactionType;", "getCategoryId", "getCategoryName", "getAccountId", "getAccountName", "getFrequency", "()Lcom/example/model/RecurringFrequency;", "getIntervalDays", "()I", "getDayOfMonth", "getStartDate", "getNextDueDate", "getLastProcessedDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAutoDeduct", "()Z", "getNote", "getTotalOccurrencesProcessed", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(JLjava/lang/String;DLcom/example/model/TransactionType;JLjava/lang/String;JLjava/lang/String;Lcom/example/model/RecurringFrequency;IIJJLjava/lang/Long;ZZLjava/lang/String;I)Lcom/example/model/RecurringTransactionItem;", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class RecurringTransactionItem {
    public static final int $stable = 0;
    private final long accountId;
    private final String accountName;
    private final double amount;
    private final boolean autoDeduct;
    private final long categoryId;
    private final String categoryName;
    private final int dayOfMonth;
    private final RecurringFrequency frequency;
    private final long id;
    private final int intervalDays;
    private final boolean isActive;
    private final Long lastProcessedDate;
    private final long nextDueDate;
    private final String note;
    private final long startDate;
    private final String title;
    private final int totalOccurrencesProcessed;
    private final TransactionType type;

    public RecurringTransactionItem(long j, String str, double d, TransactionType transactionType, long j2, String str2, long j3, String str3, RecurringFrequency recurringFrequency, int i, int i2, long j4, long j5, Long l, boolean z, boolean z2, String str4, int i3) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(transactionType, "type");
        Intrinsics.checkNotNullParameter(str2, "categoryName");
        Intrinsics.checkNotNullParameter(str3, "accountName");
        Intrinsics.checkNotNullParameter(recurringFrequency, "frequency");
        Intrinsics.checkNotNullParameter(str4, "note");
        this.id = j;
        this.title = str;
        this.amount = d;
        this.type = transactionType;
        this.categoryId = j2;
        this.categoryName = str2;
        this.accountId = j3;
        this.accountName = str3;
        this.frequency = recurringFrequency;
        this.intervalDays = i;
        this.dayOfMonth = i2;
        this.startDate = j4;
        this.nextDueDate = j5;
        this.lastProcessedDate = l;
        this.autoDeduct = z;
        this.isActive = z2;
        this.note = str4;
        this.totalOccurrencesProcessed = i3;
    }

    public /* synthetic */ RecurringTransactionItem(long j, String str, double d, TransactionType transactionType, long j2, String str2, long j3, String str3, RecurringFrequency recurringFrequency, int i, int i2, long j4, long j5, Long l, boolean z, boolean z2, String str4, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, str, d, (i4 & 8) != 0 ? TransactionType.EXPENSE : transactionType, j2, str2, j3, str3, (i4 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? RecurringFrequency.MONTHLY : recurringFrequency, (i4 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? 30 : i, (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? 1 : i2, (i4 & 2048) != 0 ? System.currentTimeMillis() : j4, (i4 & BlockstoreClient.MAX_SIZE) != 0 ? System.currentTimeMillis() : j5, (i4 & 8192) != 0 ? null : l, (i4 & 16384) != 0 ? true : z, (32768 & i4) != 0 ? true : z2, (65536 & i4) != 0 ? "" : str4, (i4 & 131072) != 0 ? 0 : i3);
    }

    public static /* synthetic */ RecurringTransactionItem copy$default(RecurringTransactionItem recurringTransactionItem, long j, String str, double d, TransactionType transactionType, long j2, String str2, long j3, String str3, RecurringFrequency recurringFrequency, int i, int i2, long j4, long j5, Long l, boolean z, boolean z2, String str4, int i3, int i4, Object obj) {
        int i5;
        String str5;
        long j6 = (i4 & 1) != 0 ? recurringTransactionItem.id : j;
        String str6 = (i4 & 2) != 0 ? recurringTransactionItem.title : str;
        double d2 = (i4 & 4) != 0 ? recurringTransactionItem.amount : d;
        TransactionType transactionType2 = (i4 & 8) != 0 ? recurringTransactionItem.type : transactionType;
        long j7 = (i4 & 16) != 0 ? recurringTransactionItem.categoryId : j2;
        String str7 = (i4 & 32) != 0 ? recurringTransactionItem.categoryName : str2;
        long j8 = (i4 & 64) != 0 ? recurringTransactionItem.accountId : j3;
        String str8 = (i4 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? recurringTransactionItem.accountName : str3;
        RecurringFrequency recurringFrequency2 = (i4 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? recurringTransactionItem.frequency : recurringFrequency;
        int i6 = (i4 & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? recurringTransactionItem.intervalDays : i;
        long j9 = j6;
        int i7 = (i4 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? recurringTransactionItem.dayOfMonth : i2;
        long j10 = (i4 & 2048) != 0 ? recurringTransactionItem.startDate : j4;
        long j11 = (i4 & BlockstoreClient.MAX_SIZE) != 0 ? recurringTransactionItem.nextDueDate : j5;
        Long l2 = (i4 & 8192) != 0 ? recurringTransactionItem.lastProcessedDate : l;
        boolean z3 = (i4 & 16384) != 0 ? recurringTransactionItem.autoDeduct : z;
        boolean z4 = (i4 & 32768) != 0 ? recurringTransactionItem.isActive : z2;
        String str9 = (i4 & 65536) != 0 ? recurringTransactionItem.note : str4;
        if ((i4 & 131072) != 0) {
            str5 = str9;
            i5 = recurringTransactionItem.totalOccurrencesProcessed;
        } else {
            i5 = i3;
            str5 = str9;
        }
        return recurringTransactionItem.copy(j9, str6, d2, transactionType2, j7, str7, j8, str8, recurringFrequency2, i6, i7, j10, j11, l2, z3, z4, str5, i5);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final int getIntervalDays() {
        return this.intervalDays;
    }

    /* renamed from: component11, reason: from getter */
    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    /* renamed from: component12, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component13, reason: from getter */
    public final long getNextDueDate() {
        return this.nextDueDate;
    }

    /* renamed from: component14, reason: from getter */
    public final Long getLastProcessedDate() {
        return this.lastProcessedDate;
    }

    /* renamed from: component15, reason: from getter */
    public final boolean getAutoDeduct() {
        return this.autoDeduct;
    }

    /* renamed from: component16, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* renamed from: component17, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* renamed from: component18, reason: from getter */
    public final int getTotalOccurrencesProcessed() {
        return this.totalOccurrencesProcessed;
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
    public final RecurringFrequency getFrequency() {
        return this.frequency;
    }

    public final RecurringTransactionItem copy(long id, String title, double amount, TransactionType type, long categoryId, String categoryName, long accountId, String accountName, RecurringFrequency frequency, int intervalDays, int dayOfMonth, long startDate, long nextDueDate, Long lastProcessedDate, boolean autoDeduct, boolean isActive, String note, int totalOccurrencesProcessed) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        Intrinsics.checkNotNullParameter(note, "note");
        return new RecurringTransactionItem(id, title, amount, type, categoryId, categoryName, accountId, accountName, frequency, intervalDays, dayOfMonth, startDate, nextDueDate, lastProcessedDate, autoDeduct, isActive, note, totalOccurrencesProcessed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecurringTransactionItem)) {
            return false;
        }
        RecurringTransactionItem recurringTransactionItem = (RecurringTransactionItem) other;
        return this.id == recurringTransactionItem.id && Intrinsics.areEqual(this.title, recurringTransactionItem.title) && Double.compare(this.amount, recurringTransactionItem.amount) == 0 && this.type == recurringTransactionItem.type && this.categoryId == recurringTransactionItem.categoryId && Intrinsics.areEqual(this.categoryName, recurringTransactionItem.categoryName) && this.accountId == recurringTransactionItem.accountId && Intrinsics.areEqual(this.accountName, recurringTransactionItem.accountName) && this.frequency == recurringTransactionItem.frequency && this.intervalDays == recurringTransactionItem.intervalDays && this.dayOfMonth == recurringTransactionItem.dayOfMonth && this.startDate == recurringTransactionItem.startDate && this.nextDueDate == recurringTransactionItem.nextDueDate && Intrinsics.areEqual(this.lastProcessedDate, recurringTransactionItem.lastProcessedDate) && this.autoDeduct == recurringTransactionItem.autoDeduct && this.isActive == recurringTransactionItem.isActive && Intrinsics.areEqual(this.note, recurringTransactionItem.note) && this.totalOccurrencesProcessed == recurringTransactionItem.totalOccurrencesProcessed;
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

    public final boolean getAutoDeduct() {
        return this.autoDeduct;
    }

    public final long getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final int getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final RecurringFrequency getFrequency() {
        return this.frequency;
    }

    public final long getId() {
        return this.id;
    }

    public final int getIntervalDays() {
        return this.intervalDays;
    }

    public final Long getLastProcessedDate() {
        return this.lastProcessedDate;
    }

    public final long getNextDueDate() {
        return this.nextDueDate;
    }

    public final String getNote() {
        return this.note;
    }

    public final long getStartDate() {
        return this.startDate;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalOccurrencesProcessed() {
        return this.totalOccurrencesProcessed;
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
        int hashCode9 = this.frequency.hashCode();
        int hashCode10 = Integer.hashCode(this.intervalDays);
        int hashCode11 = Integer.hashCode(this.dayOfMonth);
        int hashCode12 = Long.hashCode(this.startDate);
        return (((((((((((((((((((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7) * 31) + hashCode8) * 31) + hashCode9) * 31) + hashCode10) * 31) + hashCode11) * 31) + hashCode12) * 31) + Long.hashCode(this.nextDueDate)) * 31) + (this.lastProcessedDate == null ? 0 : this.lastProcessedDate.hashCode())) * 31) + Boolean.hashCode(this.autoDeduct)) * 31) + Boolean.hashCode(this.isActive)) * 31) + this.note.hashCode()) * 31) + Integer.hashCode(this.totalOccurrencesProcessed);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public String toString() {
        return "RecurringTransactionItem(id=" + this.id + ", title=" + this.title + ", amount=" + this.amount + ", type=" + this.type + ", categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", accountId=" + this.accountId + ", accountName=" + this.accountName + ", frequency=" + this.frequency + ", intervalDays=" + this.intervalDays + ", dayOfMonth=" + this.dayOfMonth + ", startDate=" + this.startDate + ", nextDueDate=" + this.nextDueDate + ", lastProcessedDate=" + this.lastProcessedDate + ", autoDeduct=" + this.autoDeduct + ", isActive=" + this.isActive + ", note=" + this.note + ", totalOccurrencesProcessed=" + this.totalOccurrencesProcessed + ")";
    }
}
