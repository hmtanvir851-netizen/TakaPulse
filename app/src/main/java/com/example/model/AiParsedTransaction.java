package com.example.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006&"}, d2 = {"Lcom/example/model/AiParsedTransaction;", "", "amount", "", "type", "Lcom/example/model/TransactionType;", "categoryName", "", "accountName", "title", "note", "rawText", "<init>", "(DLcom/example/model/TransactionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAmount", "()D", "getType", "()Lcom/example/model/TransactionType;", "getCategoryName", "()Ljava/lang/String;", "getAccountName", "getTitle", "getNote", "getRawText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class AiParsedTransaction {
    public static final int $stable = 0;
    private final String accountName;
    private final double amount;
    private final String categoryName;
    private final String note;
    private final String rawText;
    private final String title;
    private final TransactionType type;

    public AiParsedTransaction(double d, TransactionType transactionType, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(transactionType, "type");
        Intrinsics.checkNotNullParameter(str, "categoryName");
        Intrinsics.checkNotNullParameter(str2, "accountName");
        Intrinsics.checkNotNullParameter(str3, "title");
        Intrinsics.checkNotNullParameter(str4, "note");
        Intrinsics.checkNotNullParameter(str5, "rawText");
        this.amount = d;
        this.type = transactionType;
        this.categoryName = str;
        this.accountName = str2;
        this.title = str3;
        this.note = str4;
        this.rawText = str5;
    }

    public /* synthetic */ AiParsedTransaction(double d, TransactionType transactionType, String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, transactionType, str, str2, str3, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5);
    }

    public static /* synthetic */ AiParsedTransaction copy$default(AiParsedTransaction aiParsedTransaction, double d, TransactionType transactionType, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            d = aiParsedTransaction.amount;
        }
        double d2 = d;
        if ((i & 2) != 0) {
            transactionType = aiParsedTransaction.type;
        }
        TransactionType transactionType2 = transactionType;
        if ((i & 4) != 0) {
            str = aiParsedTransaction.categoryName;
        }
        String str6 = str;
        if ((i & 8) != 0) {
            str2 = aiParsedTransaction.accountName;
        }
        String str7 = str2;
        if ((i & 16) != 0) {
            str3 = aiParsedTransaction.title;
        }
        return aiParsedTransaction.copy(d2, transactionType2, str6, str7, str3, (i & 32) != 0 ? aiParsedTransaction.note : str4, (i & 64) != 0 ? aiParsedTransaction.rawText : str5);
    }

    /* renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final TransactionType getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component6, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRawText() {
        return this.rawText;
    }

    public final AiParsedTransaction copy(double amount, TransactionType type, String categoryName, String accountName, String title, String note, String rawText) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(rawText, "rawText");
        return new AiParsedTransaction(amount, type, categoryName, accountName, title, note, rawText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiParsedTransaction)) {
            return false;
        }
        AiParsedTransaction aiParsedTransaction = (AiParsedTransaction) other;
        return Double.compare(this.amount, aiParsedTransaction.amount) == 0 && this.type == aiParsedTransaction.type && Intrinsics.areEqual(this.categoryName, aiParsedTransaction.categoryName) && Intrinsics.areEqual(this.accountName, aiParsedTransaction.accountName) && Intrinsics.areEqual(this.title, aiParsedTransaction.title) && Intrinsics.areEqual(this.note, aiParsedTransaction.note) && Intrinsics.areEqual(this.rawText, aiParsedTransaction.rawText);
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

    public final String getNote() {
        return this.note;
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TransactionType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.amount) * 31) + this.type.hashCode()) * 31) + this.categoryName.hashCode()) * 31) + this.accountName.hashCode()) * 31) + this.title.hashCode()) * 31) + this.note.hashCode()) * 31) + this.rawText.hashCode();
    }

    public String toString() {
        return "AiParsedTransaction(amount=" + this.amount + ", type=" + this.type + ", categoryName=" + this.categoryName + ", accountName=" + this.accountName + ", title=" + this.title + ", note=" + this.note + ", rawText=" + this.rawText + ")";
    }
}
