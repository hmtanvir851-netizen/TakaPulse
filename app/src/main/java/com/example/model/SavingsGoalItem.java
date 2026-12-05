package com.example.model;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001bJ\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0005HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u000fHÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J~\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010:J\u0013\u0010;\u001a\u00020\u000f2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020+HÖ\u0001J\t\u0010>\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010!R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014R\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b(\u0010\u0018R\u0011\u0010)\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b)\u0010!R\u0013\u0010*\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006?"}, d2 = {"Lcom/example/model/SavingsGoalItem;", "", "id", "", "title", "", "targetAmount", "", "savedAmount", "targetDate", "categoryBucket", "colorHex", "iconName", "notes", "isCompleted", "", "createdAt", "<init>", "(JLjava/lang/String;DDLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)V", "getId", "()J", "getTitle", "()Ljava/lang/String;", "getTargetAmount", "()D", "getSavedAmount", "getTargetDate", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getCategoryBucket", "getColorHex", "getIconName", "getNotes", "()Z", "getCreatedAt", "progressPercentage", "", "getProgressPercentage", "()F", "remainingAmount", "getRemainingAmount", "isTargetReached", "daysLeft", "", "getDaysLeft", "()Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(JLjava/lang/String;DDLjava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJ)Lcom/example/model/SavingsGoalItem;", "equals", "other", "hashCode", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class SavingsGoalItem {
    public static final int $stable = 0;
    private final String categoryBucket;
    private final String colorHex;
    private final long createdAt;
    private final String iconName;
    private final long id;
    private final boolean isCompleted;
    private final String notes;
    private final double savedAmount;
    private final double targetAmount;
    private final Long targetDate;
    private final String title;

    public SavingsGoalItem(long j, String str, double d, double d2, Long l, String str2, String str3, String str4, String str5, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "categoryBucket");
        Intrinsics.checkNotNullParameter(str3, "colorHex");
        Intrinsics.checkNotNullParameter(str4, "iconName");
        Intrinsics.checkNotNullParameter(str5, "notes");
        this.id = j;
        this.title = str;
        this.targetAmount = d;
        this.savedAmount = d2;
        this.targetDate = l;
        this.categoryBucket = str2;
        this.colorHex = str3;
        this.iconName = str4;
        this.notes = str5;
        this.isCompleted = z;
        this.createdAt = j2;
    }

    public /* synthetic */ SavingsGoalItem(long j, String str, double d, double d2, Long l, String str2, String str3, String str4, String str5, boolean z, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, d, (i & 8) != 0 ? 0.0d : d2, (i & 16) != 0 ? null : l, (i & 32) != 0 ? "General" : str2, (i & 64) != 0 ? "#006C4C" : str3, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "savings" : str4, (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? "" : str5, (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? false : z, (i & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? System.currentTimeMillis() : j2);
    }

    public static /* synthetic */ SavingsGoalItem copy$default(SavingsGoalItem savingsGoalItem, long j, String str, double d, double d2, Long l, String str2, String str3, String str4, String str5, boolean z, long j2, int i, Object obj) {
        long j3;
        long j4;
        long j5 = (i & 1) != 0 ? savingsGoalItem.id : j;
        String str6 = (i & 2) != 0 ? savingsGoalItem.title : str;
        double d3 = (i & 4) != 0 ? savingsGoalItem.targetAmount : d;
        double d4 = (i & 8) != 0 ? savingsGoalItem.savedAmount : d2;
        Long l2 = (i & 16) != 0 ? savingsGoalItem.targetDate : l;
        String str7 = (i & 32) != 0 ? savingsGoalItem.categoryBucket : str2;
        String str8 = (i & 64) != 0 ? savingsGoalItem.colorHex : str3;
        String str9 = (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? savingsGoalItem.iconName : str4;
        String str10 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? savingsGoalItem.notes : str5;
        boolean z2 = (i & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? savingsGoalItem.isCompleted : z;
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
            j3 = savingsGoalItem.createdAt;
            j4 = j5;
        } else {
            j3 = j2;
            j4 = j5;
        }
        return savingsGoalItem.copy(j4, str6, d3, d4, l2, str7, str8, str9, str10, z2, j3);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component10, reason: from getter */
    public final boolean getIsCompleted() {
        return this.isCompleted;
    }

    /* renamed from: component11, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component3, reason: from getter */
    public final double getTargetAmount() {
        return this.targetAmount;
    }

    /* renamed from: component4, reason: from getter */
    public final double getSavedAmount() {
        return this.savedAmount;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getTargetDate() {
        return this.targetDate;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCategoryBucket() {
        return this.categoryBucket;
    }

    /* renamed from: component7, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* renamed from: component8, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    /* renamed from: component9, reason: from getter */
    public final String getNotes() {
        return this.notes;
    }

    public final SavingsGoalItem copy(long id, String title, double targetAmount, double savedAmount, Long targetDate, String categoryBucket, String colorHex, String iconName, String notes, boolean isCompleted, long createdAt) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categoryBucket, "categoryBucket");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(notes, "notes");
        return new SavingsGoalItem(id, title, targetAmount, savedAmount, targetDate, categoryBucket, colorHex, iconName, notes, isCompleted, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SavingsGoalItem)) {
            return false;
        }
        SavingsGoalItem savingsGoalItem = (SavingsGoalItem) other;
        return this.id == savingsGoalItem.id && Intrinsics.areEqual(this.title, savingsGoalItem.title) && Double.compare(this.targetAmount, savingsGoalItem.targetAmount) == 0 && Double.compare(this.savedAmount, savingsGoalItem.savedAmount) == 0 && Intrinsics.areEqual(this.targetDate, savingsGoalItem.targetDate) && Intrinsics.areEqual(this.categoryBucket, savingsGoalItem.categoryBucket) && Intrinsics.areEqual(this.colorHex, savingsGoalItem.colorHex) && Intrinsics.areEqual(this.iconName, savingsGoalItem.iconName) && Intrinsics.areEqual(this.notes, savingsGoalItem.notes) && this.isCompleted == savingsGoalItem.isCompleted && this.createdAt == savingsGoalItem.createdAt;
    }

    public final String getCategoryBucket() {
        return this.categoryBucket;
    }

    public final String getColorHex() {
        return this.colorHex;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Integer getDaysLeft() {
        Long l = this.targetDate;
        if (l == null) {
            return null;
        }
        long longValue = l.longValue() - System.currentTimeMillis();
        return Integer.valueOf(longValue <= 0 ? 0 : (int) (longValue / 86400000));
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final long getId() {
        return this.id;
    }

    public final String getNotes() {
        return this.notes;
    }

    public final float getProgressPercentage() {
        if (this.targetAmount > 0.0d) {
            return RangesKt.coerceIn((float) ((this.savedAmount / this.targetAmount) * 100.0d), 0.0f, 100.0f);
        }
        return 0.0f;
    }

    public final double getRemainingAmount() {
        return RangesKt.coerceAtLeast(this.targetAmount - this.savedAmount, 0.0d);
    }

    public final double getSavedAmount() {
        return this.savedAmount;
    }

    public final double getTargetAmount() {
        return this.targetAmount;
    }

    public final Long getTargetDate() {
        return this.targetDate;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.id);
        int hashCode2 = this.title.hashCode();
        int hashCode3 = Double.hashCode(this.targetAmount);
        return (((((((((((((((((((hashCode * 31) + hashCode2) * 31) + hashCode3) * 31) + Double.hashCode(this.savedAmount)) * 31) + (this.targetDate == null ? 0 : this.targetDate.hashCode())) * 31) + this.categoryBucket.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + this.iconName.hashCode()) * 31) + this.notes.hashCode()) * 31) + Boolean.hashCode(this.isCompleted)) * 31) + Long.hashCode(this.createdAt);
    }

    public final boolean isCompleted() {
        return this.isCompleted;
    }

    public final boolean isTargetReached() {
        return this.savedAmount >= this.targetAmount && this.targetAmount > 0.0d;
    }

    public String toString() {
        return "SavingsGoalItem(id=" + this.id + ", title=" + this.title + ", targetAmount=" + this.targetAmount + ", savedAmount=" + this.savedAmount + ", targetDate=" + this.targetDate + ", categoryBucket=" + this.categoryBucket + ", colorHex=" + this.colorHex + ", iconName=" + this.iconName + ", notes=" + this.notes + ", isCompleted=" + this.isCompleted + ", createdAt=" + this.createdAt + ")";
    }
}
