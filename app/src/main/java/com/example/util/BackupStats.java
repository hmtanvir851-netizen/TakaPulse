package com.example.util;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003JY\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\t\u0010%\u001a\u00020\nHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016¨\u0006&"}, d2 = {"Lcom/example/util/BackupStats;", "", "accountsCount", "", "categoriesCount", "transactionsCount", "budgetsCount", "debtsCount", "recurringCount", "exportDateFormatted", "", "userName", "<init>", "(IIIIIILjava/lang/String;Ljava/lang/String;)V", "getAccountsCount", "()I", "getCategoriesCount", "getTransactionsCount", "getBudgetsCount", "getDebtsCount", "getRecurringCount", "getExportDateFormatted", "()Ljava/lang/String;", "getUserName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class BackupStats {
    public static final int $stable = 0;
    private final int accountsCount;
    private final int budgetsCount;
    private final int categoriesCount;
    private final int debtsCount;
    private final String exportDateFormatted;
    private final int recurringCount;
    private final int transactionsCount;
    private final String userName;

    public BackupStats(int i, int i2, int i3, int i4, int i5, int i6, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "exportDateFormatted");
        Intrinsics.checkNotNullParameter(str2, "userName");
        this.accountsCount = i;
        this.categoriesCount = i2;
        this.transactionsCount = i3;
        this.budgetsCount = i4;
        this.debtsCount = i5;
        this.recurringCount = i6;
        this.exportDateFormatted = str;
        this.userName = str2;
    }

    public static /* synthetic */ BackupStats copy$default(BackupStats backupStats, int i, int i2, int i3, int i4, int i5, int i6, String str, String str2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = backupStats.accountsCount;
        }
        if ((i7 & 2) != 0) {
            i2 = backupStats.categoriesCount;
        }
        if ((i7 & 4) != 0) {
            i3 = backupStats.transactionsCount;
        }
        if ((i7 & 8) != 0) {
            i4 = backupStats.budgetsCount;
        }
        if ((i7 & 16) != 0) {
            i5 = backupStats.debtsCount;
        }
        if ((i7 & 32) != 0) {
            i6 = backupStats.recurringCount;
        }
        if ((i7 & 64) != 0) {
            str = backupStats.exportDateFormatted;
        }
        if ((i7 & UserVerificationMethods.USER_VERIFY_PATTERN) != 0) {
            str2 = backupStats.userName;
        }
        String str3 = str;
        String str4 = str2;
        int i8 = i5;
        int i9 = i6;
        return backupStats.copy(i, i2, i3, i4, i8, i9, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final int getAccountsCount() {
        return this.accountsCount;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCategoriesCount() {
        return this.categoriesCount;
    }

    /* renamed from: component3, reason: from getter */
    public final int getTransactionsCount() {
        return this.transactionsCount;
    }

    /* renamed from: component4, reason: from getter */
    public final int getBudgetsCount() {
        return this.budgetsCount;
    }

    /* renamed from: component5, reason: from getter */
    public final int getDebtsCount() {
        return this.debtsCount;
    }

    /* renamed from: component6, reason: from getter */
    public final int getRecurringCount() {
        return this.recurringCount;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExportDateFormatted() {
        return this.exportDateFormatted;
    }

    /* renamed from: component8, reason: from getter */
    public final String getUserName() {
        return this.userName;
    }

    public final BackupStats copy(int accountsCount, int categoriesCount, int transactionsCount, int budgetsCount, int debtsCount, int recurringCount, String exportDateFormatted, String userName) {
        Intrinsics.checkNotNullParameter(exportDateFormatted, "exportDateFormatted");
        Intrinsics.checkNotNullParameter(userName, "userName");
        return new BackupStats(accountsCount, categoriesCount, transactionsCount, budgetsCount, debtsCount, recurringCount, exportDateFormatted, userName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupStats)) {
            return false;
        }
        BackupStats backupStats = (BackupStats) other;
        return this.accountsCount == backupStats.accountsCount && this.categoriesCount == backupStats.categoriesCount && this.transactionsCount == backupStats.transactionsCount && this.budgetsCount == backupStats.budgetsCount && this.debtsCount == backupStats.debtsCount && this.recurringCount == backupStats.recurringCount && Intrinsics.areEqual(this.exportDateFormatted, backupStats.exportDateFormatted) && Intrinsics.areEqual(this.userName, backupStats.userName);
    }

    public final int getAccountsCount() {
        return this.accountsCount;
    }

    public final int getBudgetsCount() {
        return this.budgetsCount;
    }

    public final int getCategoriesCount() {
        return this.categoriesCount;
    }

    public final int getDebtsCount() {
        return this.debtsCount;
    }

    public final String getExportDateFormatted() {
        return this.exportDateFormatted;
    }

    public final int getRecurringCount() {
        return this.recurringCount;
    }

    public final int getTransactionsCount() {
        return this.transactionsCount;
    }

    public final String getUserName() {
        return this.userName;
    }

    public int hashCode() {
        return (((((((((((((Integer.hashCode(this.accountsCount) * 31) + Integer.hashCode(this.categoriesCount)) * 31) + Integer.hashCode(this.transactionsCount)) * 31) + Integer.hashCode(this.budgetsCount)) * 31) + Integer.hashCode(this.debtsCount)) * 31) + Integer.hashCode(this.recurringCount)) * 31) + this.exportDateFormatted.hashCode()) * 31) + this.userName.hashCode();
    }

    public String toString() {
        return "BackupStats(accountsCount=" + this.accountsCount + ", categoriesCount=" + this.categoriesCount + ", transactionsCount=" + this.transactionsCount + ", budgetsCount=" + this.budgetsCount + ", debtsCount=" + this.debtsCount + ", recurringCount=" + this.recurringCount + ", exportDateFormatted=" + this.exportDateFormatted + ", userName=" + this.userName + ")";
    }
}
