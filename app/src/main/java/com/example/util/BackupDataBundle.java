package com.example.util;

import com.example.data.local.AccountEntity;
import com.example.data.local.BudgetEntity;
import com.example.data.local.CategoryEntity;
import com.example.data.local.DebtEntity;
import com.example.data.local.RecurringTransactionEntity;
import com.example.data.local.TransactionEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0003Js\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00052\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, d2 = {"Lcom/example/util/BackupDataBundle;", "", "metadata", "Lcom/example/util/BackupMetadata;", "accounts", "", "Lcom/example/data/local/AccountEntity;", "categories", "Lcom/example/data/local/CategoryEntity;", "transactions", "Lcom/example/data/local/TransactionEntity;", "budgets", "Lcom/example/data/local/BudgetEntity;", "debts", "Lcom/example/data/local/DebtEntity;", "recurringTransactions", "Lcom/example/data/local/RecurringTransactionEntity;", "<init>", "(Lcom/example/util/BackupMetadata;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getMetadata", "()Lcom/example/util/BackupMetadata;", "getAccounts", "()Ljava/util/List;", "getCategories", "getTransactions", "getBudgets", "getDebts", "getRecurringTransactions", "stats", "Lcom/example/util/BackupStats;", "getStats", "()Lcom/example/util/BackupStats;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class BackupDataBundle {
    public static final int $stable = 8;
    private final List<AccountEntity> accounts;
    private final List<BudgetEntity> budgets;
    private final List<CategoryEntity> categories;
    private final List<DebtEntity> debts;
    private final BackupMetadata metadata;
    private final List<RecurringTransactionEntity> recurringTransactions;
    private final List<TransactionEntity> transactions;

    public BackupDataBundle(BackupMetadata backupMetadata, List<AccountEntity> list, List<CategoryEntity> list2, List<TransactionEntity> list3, List<BudgetEntity> list4, List<DebtEntity> list5, List<RecurringTransactionEntity> list6) {
        Intrinsics.checkNotNullParameter(backupMetadata, "metadata");
        Intrinsics.checkNotNullParameter(list, "accounts");
        Intrinsics.checkNotNullParameter(list2, "categories");
        Intrinsics.checkNotNullParameter(list3, "transactions");
        Intrinsics.checkNotNullParameter(list4, "budgets");
        Intrinsics.checkNotNullParameter(list5, "debts");
        Intrinsics.checkNotNullParameter(list6, "recurringTransactions");
        this.metadata = backupMetadata;
        this.accounts = list;
        this.categories = list2;
        this.transactions = list3;
        this.budgets = list4;
        this.debts = list5;
        this.recurringTransactions = list6;
    }

    public static /* synthetic */ BackupDataBundle copy$default(BackupDataBundle backupDataBundle, BackupMetadata backupMetadata, List list, List list2, List list3, List list4, List list5, List list6, int i, Object obj) {
        if ((i & 1) != 0) {
            backupMetadata = backupDataBundle.metadata;
        }
        if ((i & 2) != 0) {
            list = backupDataBundle.accounts;
        }
        if ((i & 4) != 0) {
            list2 = backupDataBundle.categories;
        }
        if ((i & 8) != 0) {
            list3 = backupDataBundle.transactions;
        }
        if ((i & 16) != 0) {
            list4 = backupDataBundle.budgets;
        }
        if ((i & 32) != 0) {
            list5 = backupDataBundle.debts;
        }
        if ((i & 64) != 0) {
            list6 = backupDataBundle.recurringTransactions;
        }
        List list7 = list5;
        List list8 = list6;
        List list9 = list4;
        List list10 = list2;
        return backupDataBundle.copy(backupMetadata, list, list10, list3, list9, list7, list8);
    }

    /* renamed from: component1, reason: from getter */
    public final BackupMetadata getMetadata() {
        return this.metadata;
    }

    public final List<AccountEntity> component2() {
        return this.accounts;
    }

    public final List<CategoryEntity> component3() {
        return this.categories;
    }

    public final List<TransactionEntity> component4() {
        return this.transactions;
    }

    public final List<BudgetEntity> component5() {
        return this.budgets;
    }

    public final List<DebtEntity> component6() {
        return this.debts;
    }

    public final List<RecurringTransactionEntity> component7() {
        return this.recurringTransactions;
    }

    public final BackupDataBundle copy(BackupMetadata metadata, List<AccountEntity> accounts, List<CategoryEntity> categories, List<TransactionEntity> transactions, List<BudgetEntity> budgets, List<DebtEntity> debts, List<RecurringTransactionEntity> recurringTransactions) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(budgets, "budgets");
        Intrinsics.checkNotNullParameter(debts, "debts");
        Intrinsics.checkNotNullParameter(recurringTransactions, "recurringTransactions");
        return new BackupDataBundle(metadata, accounts, categories, transactions, budgets, debts, recurringTransactions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BackupDataBundle)) {
            return false;
        }
        BackupDataBundle backupDataBundle = (BackupDataBundle) other;
        return Intrinsics.areEqual(this.metadata, backupDataBundle.metadata) && Intrinsics.areEqual(this.accounts, backupDataBundle.accounts) && Intrinsics.areEqual(this.categories, backupDataBundle.categories) && Intrinsics.areEqual(this.transactions, backupDataBundle.transactions) && Intrinsics.areEqual(this.budgets, backupDataBundle.budgets) && Intrinsics.areEqual(this.debts, backupDataBundle.debts) && Intrinsics.areEqual(this.recurringTransactions, backupDataBundle.recurringTransactions);
    }

    public final List<AccountEntity> getAccounts() {
        return this.accounts;
    }

    public final List<BudgetEntity> getBudgets() {
        return this.budgets;
    }

    public final List<CategoryEntity> getCategories() {
        return this.categories;
    }

    public final List<DebtEntity> getDebts() {
        return this.debts;
    }

    public final BackupMetadata getMetadata() {
        return this.metadata;
    }

    public final List<RecurringTransactionEntity> getRecurringTransactions() {
        return this.recurringTransactions;
    }

    public final BackupStats getStats() {
        return new BackupStats(this.accounts.size(), this.categories.size(), this.transactions.size(), this.budgets.size(), this.debts.size(), this.recurringTransactions.size(), this.metadata.getExportedAtFormatted(), this.metadata.getUserName());
    }

    public final List<TransactionEntity> getTransactions() {
        return this.transactions;
    }

    public int hashCode() {
        return (((((((((((this.metadata.hashCode() * 31) + this.accounts.hashCode()) * 31) + this.categories.hashCode()) * 31) + this.transactions.hashCode()) * 31) + this.budgets.hashCode()) * 31) + this.debts.hashCode()) * 31) + this.recurringTransactions.hashCode();
    }

    public String toString() {
        return "BackupDataBundle(metadata=" + this.metadata + ", accounts=" + this.accounts + ", categories=" + this.categories + ", transactions=" + this.transactions + ", budgets=" + this.budgets + ", debts=" + this.debts + ", recurringTransactions=" + this.recurringTransactions + ")";
    }
}
