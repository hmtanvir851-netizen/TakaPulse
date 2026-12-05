package com.example.data.local;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003JY\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006)"}, d2 = {"Lcom/example/data/local/AccountEntity;", "", "id", "", "name", "", "type", "balance", "", "iconName", "colorHex", "isDefault", "", "accountNumber", "<init>", "(JLjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getType", "getBalance", "()D", "getIconName", "getColorHex", "()Z", "getAccountNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class AccountEntity {
    public static final int $stable = 0;
    private final String accountNumber;
    private final double balance;
    private final String colorHex;
    private final String iconName;
    private final long id;
    private final boolean isDefault;
    private final String name;
    private final String type;

    public AccountEntity(long j, String str, String str2, double d, String str3, String str4, boolean z, String str5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(str3, "iconName");
        Intrinsics.checkNotNullParameter(str4, "colorHex");
        Intrinsics.checkNotNullParameter(str5, "accountNumber");
        this.id = j;
        this.name = str;
        this.type = str2;
        this.balance = d;
        this.iconName = str3;
        this.colorHex = str4;
        this.isDefault = z;
        this.accountNumber = str5;
    }

    public /* synthetic */ AccountEntity(long j, String str, String str2, double d, String str3, String str4, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, str2, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? "account_balance_wallet" : str3, (i & 32) != 0 ? "#006C4C" : str4, (i & 64) != 0 ? false : z, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str5);
    }

    public static /* synthetic */ AccountEntity copy$default(AccountEntity accountEntity, long j, String str, String str2, double d, String str3, String str4, boolean z, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            j = accountEntity.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = accountEntity.name;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = accountEntity.type;
        }
        return accountEntity.copy(j2, str6, str2, (i & 8) != 0 ? accountEntity.balance : d, (i & 16) != 0 ? accountEntity.iconName : str3, (i & 32) != 0 ? accountEntity.colorHex : str4, (i & 64) != 0 ? accountEntity.isDefault : z, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? accountEntity.accountNumber : str5);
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
    public final String getType() {
        return this.type;
    }

    /* renamed from: component4, reason: from getter */
    public final double getBalance() {
        return this.balance;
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
    public final boolean getIsDefault() {
        return this.isDefault;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final AccountEntity copy(long id, String name, String type, double balance, String iconName, String colorHex, boolean isDefault, String accountNumber) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        return new AccountEntity(id, name, type, balance, iconName, colorHex, isDefault, accountNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountEntity)) {
            return false;
        }
        AccountEntity accountEntity = (AccountEntity) other;
        return this.id == accountEntity.id && Intrinsics.areEqual(this.name, accountEntity.name) && Intrinsics.areEqual(this.type, accountEntity.type) && Double.compare(this.balance, accountEntity.balance) == 0 && Intrinsics.areEqual(this.iconName, accountEntity.iconName) && Intrinsics.areEqual(this.colorHex, accountEntity.colorHex) && this.isDefault == accountEntity.isDefault && Intrinsics.areEqual(this.accountNumber, accountEntity.accountNumber);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final double getBalance() {
        return this.balance;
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

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + Double.hashCode(this.balance)) * 31) + this.iconName.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + Boolean.hashCode(this.isDefault)) * 31) + this.accountNumber.hashCode();
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public String toString() {
        return "AccountEntity(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", balance=" + this.balance + ", iconName=" + this.iconName + ", colorHex=" + this.colorHex + ", isDefault=" + this.isDefault + ", accountNumber=" + this.accountNumber + ")";
    }
}
