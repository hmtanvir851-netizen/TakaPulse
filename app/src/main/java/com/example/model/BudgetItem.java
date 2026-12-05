package com.example.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\bHÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010%\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001c¨\u0006*"}, d2 = {"Lcom/example/model/BudgetItem;", "", "id", "", "categoryId", "categoryName", "", "monthlyLimit", "", "spentAmount", "monthYear", "<init>", "(JJLjava/lang/String;DDLjava/lang/String;)V", "getId", "()J", "getCategoryId", "getCategoryName", "()Ljava/lang/String;", "getMonthlyLimit", "()D", "getSpentAmount", "getMonthYear", "percentageSpent", "", "getPercentageSpent", "()F", "isWarning80", "", "()Z", "isExceeded100", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class BudgetItem {
    public static final int $stable = 0;
    private final long categoryId;
    private final String categoryName;
    private final long id;
    private final String monthYear;
    private final double monthlyLimit;
    private final double spentAmount;

    public BudgetItem(long j, long j2, String str, double d, double d2, String str2) {
        Intrinsics.checkNotNullParameter(str, "categoryName");
        Intrinsics.checkNotNullParameter(str2, "monthYear");
        this.id = j;
        this.categoryId = j2;
        this.categoryName = str;
        this.monthlyLimit = d;
        this.spentAmount = d2;
        this.monthYear = str2;
    }

    public /* synthetic */ BudgetItem(long j, long j2, String str, double d, double d2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, j2, str, d, (i & 16) != 0 ? 0.0d : d2, (i & 32) != 0 ? "" : str2);
    }

    public static /* synthetic */ BudgetItem copy$default(BudgetItem budgetItem, long j, long j2, String str, double d, double d2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = budgetItem.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = budgetItem.categoryId;
        }
        return budgetItem.copy(j3, j2, (i & 4) != 0 ? budgetItem.categoryName : str, (i & 8) != 0 ? budgetItem.monthlyLimit : d, (i & 16) != 0 ? budgetItem.spentAmount : d2, (i & 32) != 0 ? budgetItem.monthYear : str2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final long getCategoryId() {
        return this.categoryId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: component4, reason: from getter */
    public final double getMonthlyLimit() {
        return this.monthlyLimit;
    }

    /* renamed from: component5, reason: from getter */
    public final double getSpentAmount() {
        return this.spentAmount;
    }

    /* renamed from: component6, reason: from getter */
    public final String getMonthYear() {
        return this.monthYear;
    }

    public final BudgetItem copy(long id, long categoryId, String categoryName, double monthlyLimit, double spentAmount, String monthYear) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(monthYear, "monthYear");
        return new BudgetItem(id, categoryId, categoryName, monthlyLimit, spentAmount, monthYear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetItem)) {
            return false;
        }
        BudgetItem budgetItem = (BudgetItem) other;
        return this.id == budgetItem.id && this.categoryId == budgetItem.categoryId && Intrinsics.areEqual(this.categoryName, budgetItem.categoryName) && Double.compare(this.monthlyLimit, budgetItem.monthlyLimit) == 0 && Double.compare(this.spentAmount, budgetItem.spentAmount) == 0 && Intrinsics.areEqual(this.monthYear, budgetItem.monthYear);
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

    public final String getMonthYear() {
        return this.monthYear;
    }

    public final double getMonthlyLimit() {
        return this.monthlyLimit;
    }

    public final float getPercentageSpent() {
        if (this.monthlyLimit > 0.0d) {
            return (float) ((this.spentAmount / this.monthlyLimit) * 100.0d);
        }
        return 0.0f;
    }

    public final double getSpentAmount() {
        return this.spentAmount;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.categoryId)) * 31) + this.categoryName.hashCode()) * 31) + Double.hashCode(this.monthlyLimit)) * 31) + Double.hashCode(this.spentAmount)) * 31) + this.monthYear.hashCode();
    }

    public final boolean isExceeded100() {
        return getPercentageSpent() >= 100.0f;
    }

    public final boolean isWarning80() {
        return getPercentageSpent() >= 80.0f && getPercentageSpent() < 100.0f;
    }

    public String toString() {
        return "BudgetItem(id=" + this.id + ", categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", monthlyLimit=" + this.monthlyLimit + ", spentAmount=" + this.spentAmount + ", monthYear=" + this.monthYear + ")";
    }
}
