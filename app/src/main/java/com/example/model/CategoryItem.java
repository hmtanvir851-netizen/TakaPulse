package com.example.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JO\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018¨\u0006&"}, d2 = {"Lcom/example/model/CategoryItem;", "", "id", "", "name", "", "nameBn", "type", "Lcom/example/model/TransactionType;", "iconName", "colorHex", "isCustom", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lcom/example/model/TransactionType;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getNameBn", "getType", "()Lcom/example/model/TransactionType;", "getIconName", "getColorHex", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class CategoryItem {
    public static final int $stable = 0;
    private final String colorHex;
    private final String iconName;
    private final long id;
    private final boolean isCustom;
    private final String name;
    private final String nameBn;
    private final TransactionType type;

    public CategoryItem(long j, String str, String str2, TransactionType transactionType, String str3, String str4, boolean z) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "nameBn");
        Intrinsics.checkNotNullParameter(transactionType, "type");
        Intrinsics.checkNotNullParameter(str3, "iconName");
        Intrinsics.checkNotNullParameter(str4, "colorHex");
        this.id = j;
        this.name = str;
        this.nameBn = str2;
        this.type = transactionType;
        this.iconName = str3;
        this.colorHex = str4;
        this.isCustom = z;
    }

    public /* synthetic */ CategoryItem(long j, String str, String str2, TransactionType transactionType, String str3, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, str2, (i & 8) != 0 ? TransactionType.EXPENSE : transactionType, (i & 16) != 0 ? "category" : str3, (i & 32) != 0 ? "#E63946" : str4, (i & 64) != 0 ? false : z);
    }

    public static /* synthetic */ CategoryItem copy$default(CategoryItem categoryItem, long j, String str, String str2, TransactionType transactionType, String str3, String str4, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = categoryItem.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = categoryItem.name;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            str2 = categoryItem.nameBn;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            transactionType = categoryItem.type;
        }
        TransactionType transactionType2 = transactionType;
        if ((i & 16) != 0) {
            str3 = categoryItem.iconName;
        }
        return categoryItem.copy(j2, str5, str6, transactionType2, str3, (i & 32) != 0 ? categoryItem.colorHex : str4, (i & 64) != 0 ? categoryItem.isCustom : z);
    }

    /* renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNameBn() {
        return this.nameBn;
    }

    /* renamed from: component4, reason: from getter */
    public final TransactionType getType() {
        return this.type;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIconName() {
        return this.iconName;
    }

    /* renamed from: component6, reason: from getter */
    public final String getColorHex() {
        return this.colorHex;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsCustom() {
        return this.isCustom;
    }

    public final CategoryItem copy(long id, String name, String nameBn, TransactionType type, String iconName, String colorHex, boolean isCustom) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameBn, "nameBn");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        return new CategoryItem(id, name, nameBn, type, iconName, colorHex, isCustom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryItem)) {
            return false;
        }
        CategoryItem categoryItem = (CategoryItem) other;
        return this.id == categoryItem.id && Intrinsics.areEqual(this.name, categoryItem.name) && Intrinsics.areEqual(this.nameBn, categoryItem.nameBn) && this.type == categoryItem.type && Intrinsics.areEqual(this.iconName, categoryItem.iconName) && Intrinsics.areEqual(this.colorHex, categoryItem.colorHex) && this.isCustom == categoryItem.isCustom;
    }

    public final String getColorHex() {
        return this.colorHex;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameBn() {
        return this.nameBn;
    }

    public final TransactionType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.nameBn.hashCode()) * 31) + this.type.hashCode()) * 31) + this.iconName.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + Boolean.hashCode(this.isCustom);
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public String toString() {
        return "CategoryItem(id=" + this.id + ", name=" + this.name + ", nameBn=" + this.nameBn + ", type=" + this.type + ", iconName=" + this.iconName + ", colorHex=" + this.colorHex + ", isCustom=" + this.isCustom + ")";
    }
}
