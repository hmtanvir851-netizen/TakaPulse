package com.example.util;

import com.example.model.TransactionType;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jq\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020/HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00061"}, d2 = {"Lcom/example/util/ParsedCsvTransaction;", "", "title", "", "amount", "", "type", "Lcom/example/model/TransactionType;", "categoryName", "accountName", "toAccountName", "timestamp", "", "note", "isValid", "", "errorMessage", "<init>", "(Ljava/lang/String;DLcom/example/model/TransactionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getAmount", "()D", "getType", "()Lcom/example/model/TransactionType;", "getCategoryName", "getAccountName", "getToAccountName", "getTimestamp", "()J", "getNote", "()Z", "getErrorMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class ParsedCsvTransaction {
    public static final int $stable = 0;
    private final String accountName;
    private final double amount;
    private final String categoryName;
    private final String errorMessage;
    private final boolean isValid;
    private final String note;
    private final long timestamp;
    private final String title;
    private final String toAccountName;
    private final TransactionType type;

    public ParsedCsvTransaction(String str, double d, TransactionType transactionType, String str2, String str3, String str4, long j, String str5, boolean z, String str6) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(transactionType, "type");
        Intrinsics.checkNotNullParameter(str2, "categoryName");
        Intrinsics.checkNotNullParameter(str3, "accountName");
        Intrinsics.checkNotNullParameter(str5, "note");
        this.title = str;
        this.amount = d;
        this.type = transactionType;
        this.categoryName = str2;
        this.accountName = str3;
        this.toAccountName = str4;
        this.timestamp = j;
        this.note = str5;
        this.isValid = z;
        this.errorMessage = str6;
    }

    public /* synthetic */ ParsedCsvTransaction(String str, double d, TransactionType transactionType, String str2, String str3, String str4, long j, String str5, boolean z, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d, transactionType, str2, str3, (i & 32) != 0 ? null : str4, j, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str5, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? true : z, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str6);
    }

    public static /* synthetic */ ParsedCsvTransaction copy$default(ParsedCsvTransaction parsedCsvTransaction, String str, double d, TransactionType transactionType, String str2, String str3, String str4, long j, String str5, boolean z, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = parsedCsvTransaction.title;
        }
        if ((i & 2) != 0) {
            d = parsedCsvTransaction.amount;
        }
        if ((i & 4) != 0) {
            transactionType = parsedCsvTransaction.type;
        }
        if ((i & 8) != 0) {
            str2 = parsedCsvTransaction.categoryName;
        }
        if ((i & 16) != 0) {
            str3 = parsedCsvTransaction.accountName;
        }
        if ((i & 32) != 0) {
            str4 = parsedCsvTransaction.toAccountName;
        }
        if ((i & 64) != 0) {
            j = parsedCsvTransaction.timestamp;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str5 = parsedCsvTransaction.note;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
            z = parsedCsvTransaction.isValid;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
            str6 = parsedCsvTransaction.errorMessage;
        }
        String str7 = str6;
        String str8 = str5;
        long j2 = j;
        String str9 = str3;
        String str10 = str4;
        TransactionType transactionType2 = transactionType;
        return parsedCsvTransaction.copy(str, d, transactionType2, str2, str9, str10, j2, str8, z, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component2, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component3, reason: from getter */
    public final TransactionType getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getToAccountName() {
        return this.toAccountName;
    }

    /* renamed from: component7, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* renamed from: component8, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }

    public final ParsedCsvTransaction copy(String title, double amount, TransactionType type, String categoryName, String accountName, String toAccountName, long timestamp, String note, boolean isValid, String errorMessage) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(note, "note");
        return new ParsedCsvTransaction(title, amount, type, categoryName, accountName, toAccountName, timestamp, note, isValid, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParsedCsvTransaction)) {
            return false;
        }
        ParsedCsvTransaction parsedCsvTransaction = (ParsedCsvTransaction) other;
        return Intrinsics.areEqual(this.title, parsedCsvTransaction.title) && Double.compare(this.amount, parsedCsvTransaction.amount) == 0 && this.type == parsedCsvTransaction.type && Intrinsics.areEqual(this.categoryName, parsedCsvTransaction.categoryName) && Intrinsics.areEqual(this.accountName, parsedCsvTransaction.accountName) && Intrinsics.areEqual(this.toAccountName, parsedCsvTransaction.toAccountName) && this.timestamp == parsedCsvTransaction.timestamp && Intrinsics.areEqual(this.note, parsedCsvTransaction.note) && this.isValid == parsedCsvTransaction.isValid && Intrinsics.areEqual(this.errorMessage, parsedCsvTransaction.errorMessage);
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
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

    public final String getToAccountName() {
        return this.toAccountName;
    }

    public final TransactionType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.title.hashCode();
        int hashCode2 = Double.hashCode(this.amount);
        int hashCode3 = this.type.hashCode();
        int hashCode4 = this.categoryName.hashCode();
        int hashCode5 = this.accountName.hashCode();
        int hashCode6 = this.toAccountName == null ? 0 : this.toAccountName.hashCode();
        int hashCode7 = Long.hashCode(this.timestamp);
        int hashCode8 = this.note.hashCode();
        return (((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7) * 31) + hashCode8) * 31) + Boolean.hashCode(this.isValid)) * 31) + (this.errorMessage != null ? this.errorMessage.hashCode() : 0);
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        return "ParsedCsvTransaction(title=" + this.title + ", amount=" + this.amount + ", type=" + this.type + ", categoryName=" + this.categoryName + ", accountName=" + this.accountName + ", toAccountName=" + this.toAccountName + ", timestamp=" + this.timestamp + ", note=" + this.note + ", isValid=" + this.isValid + ", errorMessage=" + this.errorMessage + ")";
    }
}
