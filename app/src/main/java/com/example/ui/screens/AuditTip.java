package com.example.ui.screens;

import androidx.compose.ui.graphics.Color;
import com.example.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiMonthlyReportScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\u0017J`\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0013\u0010\n\u001a\u00020\u000b¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/example/ui/screens/AuditTip;", "", "titleBn", "", "titleEn", "descBn", "descEn", "potentialSavingBn", "potentialSavingEn", "categoryName", "iconColor", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getTitleBn", "()Ljava/lang/String;", "getTitleEn", "getDescBn", "getDescEn", "getPotentialSavingBn", "getPotentialSavingEn", "getCategoryName", "getIconColor-0d7_KjU", "()J", "J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component8-0d7_KjU", "copy", "copy-qcMF2vU", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/example/ui/screens/AuditTip;", "equals", "", "other", "hashCode", "", "toString", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final /* data */ class AuditTip {
    public static final int $stable = 0;
    private final String categoryName;
    private final String descBn;
    private final String descEn;
    private final long iconColor;
    private final String potentialSavingBn;
    private final String potentialSavingEn;
    private final String titleBn;
    private final String titleEn;

    public /* synthetic */ AuditTip(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, j);
    }

    /* renamed from: copy-qcMF2vU$default, reason: not valid java name */
    public static /* synthetic */ AuditTip m8copyqcMF2vU$default(AuditTip auditTip, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = auditTip.titleBn;
        }
        if ((i & 2) != 0) {
            str2 = auditTip.titleEn;
        }
        if ((i & 4) != 0) {
            str3 = auditTip.descBn;
        }
        if ((i & 8) != 0) {
            str4 = auditTip.descEn;
        }
        if ((i & 16) != 0) {
            str5 = auditTip.potentialSavingBn;
        }
        if ((i & 32) != 0) {
            str6 = auditTip.potentialSavingEn;
        }
        if ((i & 64) != 0) {
            str7 = auditTip.categoryName;
        }
        if ((i & 128) != 0) {
            j = auditTip.iconColor;
        }
        long j2 = j;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return auditTip.m10copyqcMF2vU(str, str2, str11, str4, str10, str8, str9, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitleBn() {
        return this.titleBn;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitleEn() {
        return this.titleEn;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDescBn() {
        return this.descBn;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDescEn() {
        return this.descEn;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPotentialSavingBn() {
        return this.potentialSavingBn;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPotentialSavingEn() {
        return this.potentialSavingEn;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getIconColor() {
        return this.iconColor;
    }

    /* renamed from: copy-qcMF2vU, reason: not valid java name */
    public final AuditTip m10copyqcMF2vU(String titleBn, String titleEn, String descBn, String descEn, String potentialSavingBn, String potentialSavingEn, String categoryName, long iconColor) {
        Intrinsics.checkNotNullParameter(titleBn, "titleBn");
        Intrinsics.checkNotNullParameter(titleEn, "titleEn");
        Intrinsics.checkNotNullParameter(descBn, "descBn");
        Intrinsics.checkNotNullParameter(descEn, "descEn");
        Intrinsics.checkNotNullParameter(potentialSavingBn, "potentialSavingBn");
        Intrinsics.checkNotNullParameter(potentialSavingEn, "potentialSavingEn");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        return new AuditTip(titleBn, titleEn, descBn, descEn, potentialSavingBn, potentialSavingEn, categoryName, iconColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuditTip)) {
            return false;
        }
        AuditTip auditTip = (AuditTip) other;
        return Intrinsics.areEqual(this.titleBn, auditTip.titleBn) && Intrinsics.areEqual(this.titleEn, auditTip.titleEn) && Intrinsics.areEqual(this.descBn, auditTip.descBn) && Intrinsics.areEqual(this.descEn, auditTip.descEn) && Intrinsics.areEqual(this.potentialSavingBn, auditTip.potentialSavingBn) && Intrinsics.areEqual(this.potentialSavingEn, auditTip.potentialSavingEn) && Intrinsics.areEqual(this.categoryName, auditTip.categoryName) && Color.equals-impl0(this.iconColor, auditTip.iconColor);
    }

    public int hashCode() {
        return (((((((((((((this.titleBn.hashCode() * 31) + this.titleEn.hashCode()) * 31) + this.descBn.hashCode()) * 31) + this.descEn.hashCode()) * 31) + this.potentialSavingBn.hashCode()) * 31) + this.potentialSavingEn.hashCode()) * 31) + this.categoryName.hashCode()) * 31) + Color.hashCode-impl(this.iconColor);
    }

    public String toString() {
        return "AuditTip(titleBn=" + this.titleBn + ", titleEn=" + this.titleEn + ", descBn=" + this.descBn + ", descEn=" + this.descEn + ", potentialSavingBn=" + this.potentialSavingBn + ", potentialSavingEn=" + this.potentialSavingEn + ", categoryName=" + this.categoryName + ", iconColor=" + Color.toString-impl(this.iconColor) + ")";
    }

    private AuditTip(String titleBn, String titleEn, String descBn, String descEn, String potentialSavingBn, String potentialSavingEn, String categoryName, long iconColor) {
        Intrinsics.checkNotNullParameter(titleBn, "titleBn");
        Intrinsics.checkNotNullParameter(titleEn, "titleEn");
        Intrinsics.checkNotNullParameter(descBn, "descBn");
        Intrinsics.checkNotNullParameter(descEn, "descEn");
        Intrinsics.checkNotNullParameter(potentialSavingBn, "potentialSavingBn");
        Intrinsics.checkNotNullParameter(potentialSavingEn, "potentialSavingEn");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        this.titleBn = titleBn;
        this.titleEn = titleEn;
        this.descBn = descBn;
        this.descEn = descEn;
        this.potentialSavingBn = potentialSavingBn;
        this.potentialSavingEn = potentialSavingEn;
        this.categoryName = categoryName;
        this.iconColor = iconColor;
    }

    public final String getTitleBn() {
        return this.titleBn;
    }

    public final String getTitleEn() {
        return this.titleEn;
    }

    public final String getDescBn() {
        return this.descBn;
    }

    public final String getDescEn() {
        return this.descEn;
    }

    public final String getPotentialSavingBn() {
        return this.potentialSavingBn;
    }

    public final String getPotentialSavingEn() {
        return this.potentialSavingEn;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    /* renamed from: getIconColor-0d7_KjU, reason: not valid java name */
    public final long m11getIconColor0d7_KjU() {
        return this.iconColor;
    }
}
