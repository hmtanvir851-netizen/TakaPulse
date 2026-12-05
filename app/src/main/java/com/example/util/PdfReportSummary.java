package com.example.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006#"}, d2 = {"Lcom/example/util/PdfReportSummary;", "", "totalIncome", "", "totalExpense", "netBalance", "totalTransactionsCount", "", "fileSizeBytes", "", "pageCount", "<init>", "(DDDIJI)V", "getTotalIncome", "()D", "getTotalExpense", "getNetBalance", "getTotalTransactionsCount", "()I", "getFileSizeBytes", "()J", "getPageCount", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class PdfReportSummary {
    public static final int $stable = 0;
    private final long fileSizeBytes;
    private final double netBalance;
    private final int pageCount;
    private final double totalExpense;
    private final double totalIncome;
    private final int totalTransactionsCount;

    public PdfReportSummary(double d, double d2, double d3, int i, long j, int i2) {
        this.totalIncome = d;
        this.totalExpense = d2;
        this.netBalance = d3;
        this.totalTransactionsCount = i;
        this.fileSizeBytes = j;
        this.pageCount = i2;
    }

    public /* synthetic */ PdfReportSummary(double d, double d2, double d3, int i, long j, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(d, d2, d3, i, (i3 & 16) != 0 ? 0L : j, (i3 & 32) != 0 ? 1 : i2);
    }

    public static /* synthetic */ PdfReportSummary copy$default(PdfReportSummary pdfReportSummary, double d, double d2, double d3, int i, long j, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            d = pdfReportSummary.totalIncome;
        }
        double d4 = d;
        if ((i3 & 2) != 0) {
            d2 = pdfReportSummary.totalExpense;
        }
        return pdfReportSummary.copy(d4, d2, (i3 & 4) != 0 ? pdfReportSummary.netBalance : d3, (i3 & 8) != 0 ? pdfReportSummary.totalTransactionsCount : i, (i3 & 16) != 0 ? pdfReportSummary.fileSizeBytes : j, (i3 & 32) != 0 ? pdfReportSummary.pageCount : i2);
    }

    /* renamed from: component1, reason: from getter */
    public final double getTotalIncome() {
        return this.totalIncome;
    }

    /* renamed from: component2, reason: from getter */
    public final double getTotalExpense() {
        return this.totalExpense;
    }

    /* renamed from: component3, reason: from getter */
    public final double getNetBalance() {
        return this.netBalance;
    }

    /* renamed from: component4, reason: from getter */
    public final int getTotalTransactionsCount() {
        return this.totalTransactionsCount;
    }

    /* renamed from: component5, reason: from getter */
    public final long getFileSizeBytes() {
        return this.fileSizeBytes;
    }

    /* renamed from: component6, reason: from getter */
    public final int getPageCount() {
        return this.pageCount;
    }

    public final PdfReportSummary copy(double totalIncome, double totalExpense, double netBalance, int totalTransactionsCount, long fileSizeBytes, int pageCount) {
        return new PdfReportSummary(totalIncome, totalExpense, netBalance, totalTransactionsCount, fileSizeBytes, pageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfReportSummary)) {
            return false;
        }
        PdfReportSummary pdfReportSummary = (PdfReportSummary) other;
        return Double.compare(this.totalIncome, pdfReportSummary.totalIncome) == 0 && Double.compare(this.totalExpense, pdfReportSummary.totalExpense) == 0 && Double.compare(this.netBalance, pdfReportSummary.netBalance) == 0 && this.totalTransactionsCount == pdfReportSummary.totalTransactionsCount && this.fileSizeBytes == pdfReportSummary.fileSizeBytes && this.pageCount == pdfReportSummary.pageCount;
    }

    public final long getFileSizeBytes() {
        return this.fileSizeBytes;
    }

    public final double getNetBalance() {
        return this.netBalance;
    }

    public final int getPageCount() {
        return this.pageCount;
    }

    public final double getTotalExpense() {
        return this.totalExpense;
    }

    public final double getTotalIncome() {
        return this.totalIncome;
    }

    public final int getTotalTransactionsCount() {
        return this.totalTransactionsCount;
    }

    public int hashCode() {
        return (((((((((Double.hashCode(this.totalIncome) * 31) + Double.hashCode(this.totalExpense)) * 31) + Double.hashCode(this.netBalance)) * 31) + Integer.hashCode(this.totalTransactionsCount)) * 31) + Long.hashCode(this.fileSizeBytes)) * 31) + Integer.hashCode(this.pageCount);
    }

    public String toString() {
        return "PdfReportSummary(totalIncome=" + this.totalIncome + ", totalExpense=" + this.totalExpense + ", netBalance=" + this.netBalance + ", totalTransactionsCount=" + this.totalTransactionsCount + ", fileSizeBytes=" + this.fileSizeBytes + ", pageCount=" + this.pageCount + ")";
    }
}
