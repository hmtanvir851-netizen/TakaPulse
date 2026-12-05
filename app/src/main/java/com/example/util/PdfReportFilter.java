package com.example.util;

import com.example.model.TransactionType;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010%\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0084\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0018\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013¨\u00064"}, d2 = {"Lcom/example/util/PdfReportFilter;", "", "title", "", "periodName", "startDate", "", "endDate", "accountId", "accountName", "typeFilter", "Lcom/example/model/TransactionType;", "userName", "userEmail", "currencyCode", "currencySymbol", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/example/model/TransactionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPeriodName", "getStartDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndDate", "getAccountId", "getAccountName", "getTypeFilter", "()Lcom/example/model/TransactionType;", "getUserName", "getUserEmail", "getCurrencyCode", "getCurrencySymbol", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/example/model/TransactionType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/example/util/PdfReportFilter;", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class PdfReportFilter {
    public static final int $stable = 0;
    private final Long accountId;
    private final String accountName;
    private final String currencyCode;
    private final String currencySymbol;
    private final Long endDate;
    private final String periodName;
    private final Long startDate;
    private final String title;
    private final TransactionType typeFilter;
    private final String userEmail;
    private final String userName;

    public PdfReportFilter() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public PdfReportFilter(String str, String str2, Long l, Long l2, Long l3, String str3, TransactionType transactionType, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "periodName");
        Intrinsics.checkNotNullParameter(str3, "accountName");
        Intrinsics.checkNotNullParameter(str4, "userName");
        Intrinsics.checkNotNullParameter(str5, "userEmail");
        Intrinsics.checkNotNullParameter(str6, "currencyCode");
        Intrinsics.checkNotNullParameter(str7, "currencySymbol");
        this.title = str;
        this.periodName = str2;
        this.startDate = l;
        this.endDate = l2;
        this.accountId = l3;
        this.accountName = str3;
        this.typeFilter = transactionType;
        this.userName = str4;
        this.userEmail = str5;
        this.currencyCode = str6;
        this.currencySymbol = str7;
    }

    public /* synthetic */ PdfReportFilter(String str, String str2, Long l, Long l2, Long l3, String str3, TransactionType transactionType, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "TakaPulse Financial Statement" : str, (i & 2) != 0 ? "All Time" : str2, (i & 4) != 0 ? null : l, (i & 8) != 0 ? null : l2, (i & 16) != 0 ? null : l3, (i & 32) != 0 ? "All Accounts" : str3, (i & 64) != 0 ? null : transactionType, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "User" : str4, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? "" : str5, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? "BDT" : str6, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? "৳" : str7);
    }

    public static /* synthetic */ PdfReportFilter copy$default(PdfReportFilter pdfReportFilter, String str, String str2, Long l, Long l2, Long l3, String str3, TransactionType transactionType, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pdfReportFilter.title;
        }
        if ((i & 2) != 0) {
            str2 = pdfReportFilter.periodName;
        }
        if ((i & 4) != 0) {
            l = pdfReportFilter.startDate;
        }
        if ((i & 8) != 0) {
            l2 = pdfReportFilter.endDate;
        }
        if ((i & 16) != 0) {
            l3 = pdfReportFilter.accountId;
        }
        if ((i & 32) != 0) {
            str3 = pdfReportFilter.accountName;
        }
        if ((i & 64) != 0) {
            transactionType = pdfReportFilter.typeFilter;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str4 = pdfReportFilter.userName;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0) {
            str5 = pdfReportFilter.userEmail;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_NONE) != 0) {
            str6 = pdfReportFilter.currencyCode;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
            str7 = pdfReportFilter.currencySymbol;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        String str12 = str3;
        TransactionType transactionType2 = transactionType;
        Long l4 = l3;
        Long l5 = l;
        return pdfReportFilter.copy(str, str2, l5, l2, l4, str12, transactionType2, str10, str11, str8, str9);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* renamed from: component11, reason: from getter */
    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPeriodName() {
        return this.periodName;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getEndDate() {
        return this.endDate;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getAccountId() {
        return this.accountId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAccountName() {
        return this.accountName;
    }

    /* renamed from: component7, reason: from getter */
    public final TransactionType getTypeFilter() {
        return this.typeFilter;
    }

    /* renamed from: component8, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    /* renamed from: component9, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    public final PdfReportFilter copy(String title, String periodName, Long startDate, Long endDate, Long accountId, String accountName, TransactionType typeFilter, String userName, String userEmail, String currencyCode, String currencySymbol) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(periodName, "periodName");
        Intrinsics.checkNotNullParameter(accountName, "accountName");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        return new PdfReportFilter(title, periodName, startDate, endDate, accountId, accountName, typeFilter, userName, userEmail, currencyCode, currencySymbol);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfReportFilter)) {
            return false;
        }
        PdfReportFilter pdfReportFilter = (PdfReportFilter) other;
        return Intrinsics.areEqual(this.title, pdfReportFilter.title) && Intrinsics.areEqual(this.periodName, pdfReportFilter.periodName) && Intrinsics.areEqual(this.startDate, pdfReportFilter.startDate) && Intrinsics.areEqual(this.endDate, pdfReportFilter.endDate) && Intrinsics.areEqual(this.accountId, pdfReportFilter.accountId) && Intrinsics.areEqual(this.accountName, pdfReportFilter.accountName) && this.typeFilter == pdfReportFilter.typeFilter && Intrinsics.areEqual(this.userName, pdfReportFilter.userName) && Intrinsics.areEqual(this.userEmail, pdfReportFilter.userEmail) && Intrinsics.areEqual(this.currencyCode, pdfReportFilter.currencyCode) && Intrinsics.areEqual(this.currencySymbol, pdfReportFilter.currencySymbol);
    }

    public final Long getAccountId() {
        return this.accountId;
    }

    public final String getAccountName() {
        return this.accountName;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getCurrencySymbol() {
        return this.currencySymbol;
    }

    public final Long getEndDate() {
        return this.endDate;
    }

    public final String getPeriodName() {
        return this.periodName;
    }

    public final Long getStartDate() {
        return this.startDate;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TransactionType getTypeFilter() {
        return this.typeFilter;
    }

    public final String getUserEmail() {
        return this.userEmail;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        int hashCode = this.title.hashCode();
        int hashCode2 = this.periodName.hashCode();
        int hashCode3 = this.startDate == null ? 0 : this.startDate.hashCode();
        int hashCode4 = this.endDate == null ? 0 : this.endDate.hashCode();
        int hashCode5 = this.accountId == null ? 0 : this.accountId.hashCode();
        return (((((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + hashCode4) * 31) + hashCode5) * 31) + this.accountName.hashCode()) * 31) + (this.typeFilter != null ? this.typeFilter.hashCode() : 0)) * 31) + this.userName.hashCode()) * 31) + this.userEmail.hashCode()) * 31) + this.currencyCode.hashCode()) * 31) + this.currencySymbol.hashCode();
    }

    public String toString() {
        return "PdfReportFilter(title=" + this.title + ", periodName=" + this.periodName + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ", accountId=" + this.accountId + ", accountName=" + this.accountName + ", typeFilter=" + this.typeFilter + ", userName=" + this.userName + ", userEmail=" + this.userEmail + ", currencyCode=" + this.currencyCode + ", currencySymbol=" + this.currencySymbol + ")";
    }
}
