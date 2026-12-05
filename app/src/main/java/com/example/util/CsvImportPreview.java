package com.example.util;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\u000eHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u000eHÆ\u0003Jq\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001c¨\u0006,"}, d2 = {"Lcom/example/util/CsvImportPreview;", "", "totalRows", "", "validTransactions", "", "Lcom/example/util/ParsedCsvTransaction;", "invalidRowsCount", "errorSummary", "", "totalIncome", "", "totalExpense", "uniqueCategories", "", "uniqueAccounts", "<init>", "(ILjava/util/List;ILjava/util/List;DDLjava/util/Set;Ljava/util/Set;)V", "getTotalRows", "()I", "getValidTransactions", "()Ljava/util/List;", "getInvalidRowsCount", "getErrorSummary", "getTotalIncome", "()D", "getTotalExpense", "getUniqueCategories", "()Ljava/util/Set;", "getUniqueAccounts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class CsvImportPreview {
    public static final int $stable = 8;
    private final List<String> errorSummary;
    private final int invalidRowsCount;
    private final double totalExpense;
    private final double totalIncome;
    private final int totalRows;
    private final Set<String> uniqueAccounts;
    private final Set<String> uniqueCategories;
    private final List<ParsedCsvTransaction> validTransactions;

    public CsvImportPreview(int i, List<ParsedCsvTransaction> list, int i2, List<String> list2, double d, double d2, Set<String> set, Set<String> set2) {
        Intrinsics.checkNotNullParameter(list, "validTransactions");
        Intrinsics.checkNotNullParameter(list2, "errorSummary");
        Intrinsics.checkNotNullParameter(set, "uniqueCategories");
        Intrinsics.checkNotNullParameter(set2, "uniqueAccounts");
        this.totalRows = i;
        this.validTransactions = list;
        this.invalidRowsCount = i2;
        this.errorSummary = list2;
        this.totalIncome = d;
        this.totalExpense = d2;
        this.uniqueCategories = set;
        this.uniqueAccounts = set2;
    }

    public static /* synthetic */ CsvImportPreview copy$default(CsvImportPreview csvImportPreview, int i, List list, int i2, List list2, double d, double d2, Set set, Set set2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = csvImportPreview.totalRows;
        }
        if ((i3 & 2) != 0) {
            list = csvImportPreview.validTransactions;
        }
        if ((i3 & 4) != 0) {
            i2 = csvImportPreview.invalidRowsCount;
        }
        if ((i3 & 8) != 0) {
            list2 = csvImportPreview.errorSummary;
        }
        if ((i3 & 16) != 0) {
            d = csvImportPreview.totalIncome;
        }
        if ((i3 & 32) != 0) {
            d2 = csvImportPreview.totalExpense;
        }
        if ((i3 & 64) != 0) {
            set = csvImportPreview.uniqueCategories;
        }
        if ((i3 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            set2 = csvImportPreview.uniqueAccounts;
        }
        double d3 = d2;
        double d4 = d;
        int i4 = i2;
        List list3 = list2;
        return csvImportPreview.copy(i, list, i4, list3, d4, d3, set, set2);
    }

    /* renamed from: component1, reason: from getter */
    public final int getTotalRows() {
        return this.totalRows;
    }

    public final List<ParsedCsvTransaction> component2() {
        return this.validTransactions;
    }

    /* renamed from: component3, reason: from getter */
    public final int getInvalidRowsCount() {
        return this.invalidRowsCount;
    }

    public final List<String> component4() {
        return this.errorSummary;
    }

    /* renamed from: component5, reason: from getter */
    public final double getTotalIncome() {
        return this.totalIncome;
    }

    /* renamed from: component6, reason: from getter */
    public final double getTotalExpense() {
        return this.totalExpense;
    }

    public final Set<String> component7() {
        return this.uniqueCategories;
    }

    public final Set<String> component8() {
        return this.uniqueAccounts;
    }

    public final CsvImportPreview copy(int totalRows, List<ParsedCsvTransaction> validTransactions, int invalidRowsCount, List<String> errorSummary, double totalIncome, double totalExpense, Set<String> uniqueCategories, Set<String> uniqueAccounts) {
        Intrinsics.checkNotNullParameter(validTransactions, "validTransactions");
        Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
        Intrinsics.checkNotNullParameter(uniqueCategories, "uniqueCategories");
        Intrinsics.checkNotNullParameter(uniqueAccounts, "uniqueAccounts");
        return new CsvImportPreview(totalRows, validTransactions, invalidRowsCount, errorSummary, totalIncome, totalExpense, uniqueCategories, uniqueAccounts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CsvImportPreview)) {
            return false;
        }
        CsvImportPreview csvImportPreview = (CsvImportPreview) other;
        return this.totalRows == csvImportPreview.totalRows && Intrinsics.areEqual(this.validTransactions, csvImportPreview.validTransactions) && this.invalidRowsCount == csvImportPreview.invalidRowsCount && Intrinsics.areEqual(this.errorSummary, csvImportPreview.errorSummary) && Double.compare(this.totalIncome, csvImportPreview.totalIncome) == 0 && Double.compare(this.totalExpense, csvImportPreview.totalExpense) == 0 && Intrinsics.areEqual(this.uniqueCategories, csvImportPreview.uniqueCategories) && Intrinsics.areEqual(this.uniqueAccounts, csvImportPreview.uniqueAccounts);
    }

    public final List<String> getErrorSummary() {
        return this.errorSummary;
    }

    public final int getInvalidRowsCount() {
        return this.invalidRowsCount;
    }

    public final double getTotalExpense() {
        return this.totalExpense;
    }

    public final double getTotalIncome() {
        return this.totalIncome;
    }

    public final int getTotalRows() {
        return this.totalRows;
    }

    public final Set<String> getUniqueAccounts() {
        return this.uniqueAccounts;
    }

    public final Set<String> getUniqueCategories() {
        return this.uniqueCategories;
    }

    public final List<ParsedCsvTransaction> getValidTransactions() {
        return this.validTransactions;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.totalRows) * 31) + this.validTransactions.hashCode()) * 31) + Integer.hashCode(this.invalidRowsCount)) * 31) + this.errorSummary.hashCode()) * 31) + Double.hashCode(this.totalIncome)) * 31) + Double.hashCode(this.totalExpense)) * 31) + this.uniqueCategories.hashCode()) * 31) + this.uniqueAccounts.hashCode();
    }

    public String toString() {
        return "CsvImportPreview(totalRows=" + this.totalRows + ", validTransactions=" + this.validTransactions + ", invalidRowsCount=" + this.invalidRowsCount + ", errorSummary=" + this.errorSummary + ", totalIncome=" + this.totalIncome + ", totalExpense=" + this.totalExpense + ", uniqueCategories=" + this.uniqueCategories + ", uniqueAccounts=" + this.uniqueAccounts + ")";
    }
}
