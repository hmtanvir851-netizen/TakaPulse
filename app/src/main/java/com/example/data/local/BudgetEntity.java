package com.example.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010¨\u0006 "}, d2 = {"Lcom/example/data/local/BudgetEntity;", "", "id", "", "categoryId", "categoryName", "", "monthlyLimit", "", "monthYear", "<init>", "(JJLjava/lang/String;DLjava/lang/String;)V", "getId", "()J", "getCategoryId", "getCategoryName", "()Ljava/lang/String;", "getMonthlyLimit", "()D", "getMonthYear", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class BudgetEntity {
    public static final int $stable = 0;
    private final long categoryId;
    private final String categoryName;
    private final long id;
    private final String monthYear;
    private final double monthlyLimit;

    public BudgetEntity(long j, long j2, String str, double d, String str2) {
        Intrinsics.checkNotNullParameter(str, "categoryName");
        Intrinsics.checkNotNullParameter(str2, "monthYear");
        this.id = j;
        this.categoryId = j2;
        this.categoryName = str;
        this.monthlyLimit = d;
        this.monthYear = str2;
    }

    public /* synthetic */ BudgetEntity(long j, long j2, String str, double d, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, j2, str, d, (i & 16) != 0 ? "" : str2);
    }

    public static /* synthetic */ BudgetEntity copy$default(BudgetEntity budgetEntity, long j, long j2, String str, double d, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = budgetEntity.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            j2 = budgetEntity.categoryId;
        }
        long j4 = j2;
        if ((i & 4) != 0) {
            str = budgetEntity.categoryName;
        }
        return budgetEntity.copy(j3, j4, str, (i & 8) != 0 ? budgetEntity.monthlyLimit : d, (i & 16) != 0 ? budgetEntity.monthYear : str2);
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
    public final String getMonthYear() {
        return this.monthYear;
    }

    public final BudgetEntity copy(long id, long categoryId, String categoryName, double monthlyLimit, String monthYear) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(monthYear, "monthYear");
        return new BudgetEntity(id, categoryId, categoryName, monthlyLimit, monthYear);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetEntity)) {
            return false;
        }
        BudgetEntity budgetEntity = (BudgetEntity) other;
        return this.id == budgetEntity.id && this.categoryId == budgetEntity.categoryId && Intrinsics.areEqual(this.categoryName, budgetEntity.categoryName) && Double.compare(this.monthlyLimit, budgetEntity.monthlyLimit) == 0 && Intrinsics.areEqual(this.monthYear, budgetEntity.monthYear);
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

    public int hashCode() {
        return (((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.categoryId)) * 31) + this.categoryName.hashCode()) * 31) + Double.hashCode(this.monthlyLimit)) * 31) + this.monthYear.hashCode();
    }

    public String toString() {
        return "BudgetEntity(id=" + this.id + ", categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", monthlyLimit=" + this.monthlyLimit + ", monthYear=" + this.monthYear + ")";
    }
}
