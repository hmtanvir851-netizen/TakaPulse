package com.example.model;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u000fHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003Ju\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020\u000f2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014¨\u00060"}, d2 = {"Lcom/example/model/ReceiptScanResult;", "", "merchantName", "", "date", "items", "", "Lcom/example/model/ScannedReceiptItem;", "taxAmount", "", "totalAmount", "suggestedCategory", "suggestedAccount", "rawExtractedText", "isSuccess", "", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getMerchantName", "()Ljava/lang/String;", "getDate", "getItems", "()Ljava/util/List;", "getTaxAmount", "()D", "getTotalAmount", "getSuggestedCategory", "getSuggestedAccount", "getRawExtractedText", "()Z", "getErrorMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class ReceiptScanResult {
    public static final int $stable = 8;
    private final String date;
    private final String errorMessage;
    private final boolean isSuccess;
    private final List<ScannedReceiptItem> items;
    private final String merchantName;
    private final String rawExtractedText;
    private final String suggestedAccount;
    private final String suggestedCategory;
    private final double taxAmount;
    private final double totalAmount;

    public ReceiptScanResult(String str, String str2, List<ScannedReceiptItem> list, double d, double d2, String str3, String str4, String str5, boolean z, String str6) {
        Intrinsics.checkNotNullParameter(str, "merchantName");
        Intrinsics.checkNotNullParameter(str2, "date");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(str3, "suggestedCategory");
        Intrinsics.checkNotNullParameter(str4, "suggestedAccount");
        Intrinsics.checkNotNullParameter(str5, "rawExtractedText");
        this.merchantName = str;
        this.date = str2;
        this.items = list;
        this.taxAmount = d;
        this.totalAmount = d2;
        this.suggestedCategory = str3;
        this.suggestedAccount = str4;
        this.rawExtractedText = str5;
        this.isSuccess = z;
        this.errorMessage = str6;
    }

    public /* synthetic */ ReceiptScanResult(String str, String str2, List list, double d, double d2, String str3, String str4, String str5, boolean z, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? 0.0d : d, d2, str3, (i & 64) != 0 ? "Cash (ক্যাশ)" : str4, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str5, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? true : z, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? null : str6);
    }

    public static /* synthetic */ ReceiptScanResult copy$default(ReceiptScanResult receiptScanResult, String str, String str2, List list, double d, double d2, String str3, String str4, String str5, boolean z, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = receiptScanResult.merchantName;
        }
        if ((i & 2) != 0) {
            str2 = receiptScanResult.date;
        }
        if ((i & 4) != 0) {
            list = receiptScanResult.items;
        }
        if ((i & 8) != 0) {
            d = receiptScanResult.taxAmount;
        }
        if ((i & 16) != 0) {
            d2 = receiptScanResult.totalAmount;
        }
        if ((i & 32) != 0) {
            str3 = receiptScanResult.suggestedCategory;
        }
        if ((i & 64) != 0) {
            str4 = receiptScanResult.suggestedAccount;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str5 = receiptScanResult.rawExtractedText;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
            z = receiptScanResult.isSuccess;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
            str6 = receiptScanResult.errorMessage;
        }
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        double d3 = d2;
        double d4 = d;
        List list2 = list;
        return receiptScanResult.copy(str, str2, list2, d4, d3, str9, str4, str8, z, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMerchantName() {
        return this.merchantName;
    }

    /* renamed from: component10, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public final List<ScannedReceiptItem> component3() {
        return this.items;
    }

    /* renamed from: component4, reason: from getter */
    public final double getTaxAmount() {
        return this.taxAmount;
    }

    /* renamed from: component5, reason: from getter */
    public final double getTotalAmount() {
        return this.totalAmount;
    }

    /* renamed from: component6, reason: from getter */
    public final String getSuggestedCategory() {
        return this.suggestedCategory;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSuggestedAccount() {
        return this.suggestedAccount;
    }

    /* renamed from: component8, reason: from getter */
    public final String getRawExtractedText() {
        return this.rawExtractedText;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    public final ReceiptScanResult copy(String merchantName, String date, List<ScannedReceiptItem> items, double taxAmount, double totalAmount, String suggestedCategory, String suggestedAccount, String rawExtractedText, boolean isSuccess, String errorMessage) {
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(suggestedCategory, "suggestedCategory");
        Intrinsics.checkNotNullParameter(suggestedAccount, "suggestedAccount");
        Intrinsics.checkNotNullParameter(rawExtractedText, "rawExtractedText");
        return new ReceiptScanResult(merchantName, date, items, taxAmount, totalAmount, suggestedCategory, suggestedAccount, rawExtractedText, isSuccess, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReceiptScanResult)) {
            return false;
        }
        ReceiptScanResult receiptScanResult = (ReceiptScanResult) other;
        return Intrinsics.areEqual(this.merchantName, receiptScanResult.merchantName) && Intrinsics.areEqual(this.date, receiptScanResult.date) && Intrinsics.areEqual(this.items, receiptScanResult.items) && Double.compare(this.taxAmount, receiptScanResult.taxAmount) == 0 && Double.compare(this.totalAmount, receiptScanResult.totalAmount) == 0 && Intrinsics.areEqual(this.suggestedCategory, receiptScanResult.suggestedCategory) && Intrinsics.areEqual(this.suggestedAccount, receiptScanResult.suggestedAccount) && Intrinsics.areEqual(this.rawExtractedText, receiptScanResult.rawExtractedText) && this.isSuccess == receiptScanResult.isSuccess && Intrinsics.areEqual(this.errorMessage, receiptScanResult.errorMessage);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final List<ScannedReceiptItem> getItems() {
        return this.items;
    }

    public final String getMerchantName() {
        return this.merchantName;
    }

    public final String getRawExtractedText() {
        return this.rawExtractedText;
    }

    public final String getSuggestedAccount() {
        return this.suggestedAccount;
    }

    public final String getSuggestedCategory() {
        return this.suggestedCategory;
    }

    public final double getTaxAmount() {
        return this.taxAmount;
    }

    public final double getTotalAmount() {
        return this.totalAmount;
    }

    public int hashCode() {
        int hashCode = this.merchantName.hashCode();
        int hashCode2 = this.date.hashCode();
        int hashCode3 = this.items.hashCode();
        int hashCode4 = Double.hashCode(this.taxAmount);
        int hashCode5 = Double.hashCode(this.totalAmount);
        int hashCode6 = this.suggestedCategory.hashCode();
        int hashCode7 = this.suggestedAccount.hashCode();
        int hashCode8 = this.rawExtractedText.hashCode();
        return (((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + hashCode6) * 31) + hashCode7) * 31) + hashCode8) * 31) + Boolean.hashCode(this.isSuccess)) * 31) + (this.errorMessage == null ? 0 : this.errorMessage.hashCode());
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    public String toString() {
        return "ReceiptScanResult(merchantName=" + this.merchantName + ", date=" + this.date + ", items=" + this.items + ", taxAmount=" + this.taxAmount + ", totalAmount=" + this.totalAmount + ", suggestedCategory=" + this.suggestedCategory + ", suggestedAccount=" + this.suggestedAccount + ", rawExtractedText=" + this.rawExtractedText + ", isSuccess=" + this.isSuccess + ", errorMessage=" + this.errorMessage + ")";
    }
}
