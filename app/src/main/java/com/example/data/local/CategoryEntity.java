package com.example.data.local;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u000b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016¨\u0006$"}, d2 = {"Lcom/example/data/local/CategoryEntity;", "", "id", "", "name", "", "nameBn", "type", "iconName", "colorHex", "isCustom", "", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getNameBn", "getType", "getIconName", "getColorHex", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class CategoryEntity {
    public static final int $stable = 0;
    private final String colorHex;
    private final String iconName;
    private final long id;
    private final boolean isCustom;
    private final String name;
    private final String nameBn;
    private final String type;

    public CategoryEntity(long j, String str, String str2, String str3, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "nameBn");
        Intrinsics.checkNotNullParameter(str3, "type");
        Intrinsics.checkNotNullParameter(str4, "iconName");
        Intrinsics.checkNotNullParameter(str5, "colorHex");
        this.id = j;
        this.name = str;
        this.nameBn = str2;
        this.type = str3;
        this.iconName = str4;
        this.colorHex = str5;
        this.isCustom = z;
    }

    public /* synthetic */ CategoryEntity(long j, String str, String str2, String str3, String str4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, str2, (i & 8) != 0 ? "EXPENSE" : str3, (i & 16) != 0 ? "category" : str4, (i & 32) != 0 ? "#E63946" : str5, (i & 64) != 0 ? false : z);
    }

    public static /* synthetic */ CategoryEntity copy$default(CategoryEntity categoryEntity, long j, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = categoryEntity.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = categoryEntity.name;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = categoryEntity.nameBn;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            str3 = categoryEntity.type;
        }
        String str8 = str3;
        if ((i & 16) != 0) {
            str4 = categoryEntity.iconName;
        }
        return categoryEntity.copy(j2, str6, str7, str8, str4, (i & 32) != 0 ? categoryEntity.colorHex : str5, (i & 64) != 0 ? categoryEntity.isCustom : z);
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
    public final String getType() {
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

    public final CategoryEntity copy(long id, String name, String nameBn, String type, String iconName, String colorHex, boolean isCustom) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nameBn, "nameBn");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        return new CategoryEntity(id, name, nameBn, type, iconName, colorHex, isCustom);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryEntity)) {
            return false;
        }
        CategoryEntity categoryEntity = (CategoryEntity) other;
        return this.id == categoryEntity.id && Intrinsics.areEqual(this.name, categoryEntity.name) && Intrinsics.areEqual(this.nameBn, categoryEntity.nameBn) && Intrinsics.areEqual(this.type, categoryEntity.type) && Intrinsics.areEqual(this.iconName, categoryEntity.iconName) && Intrinsics.areEqual(this.colorHex, categoryEntity.colorHex) && this.isCustom == categoryEntity.isCustom;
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

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.nameBn.hashCode()) * 31) + this.type.hashCode()) * 31) + this.iconName.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + Boolean.hashCode(this.isCustom);
    }

    public final boolean isCustom() {
        return this.isCustom;
    }

    public String toString() {
        return "CategoryEntity(id=" + this.id + ", name=" + this.name + ", nameBn=" + this.nameBn + ", type=" + this.type + ", iconName=" + this.iconName + ", colorHex=" + this.colorHex + ", isCustom=" + this.isCustom + ")";
    }
}
