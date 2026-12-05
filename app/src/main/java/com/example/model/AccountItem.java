package com.example.model;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003JY\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005HÆ\u0001J\u0013\u0010&\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u0006+"}, d2 = {"Lcom/example/model/AccountItem;", "", "id", "", "name", "", "type", "Lcom/example/model/AccountType;", "balance", "", "iconName", "colorHex", "isDefault", "", "accountNumber", "<init>", "(JLjava/lang/String;Lcom/example/model/AccountType;DLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getType", "()Lcom/example/model/AccountType;", "getBalance", "()D", "getIconName", "getColorHex", "()Z", "getAccountNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class AccountItem {
    public static final int $stable = 0;
    private final String accountNumber;
    private final double balance;
    private final String colorHex;
    private final String iconName;
    private final long id;
    private final boolean isDefault;
    private final String name;
    private final AccountType type;

    public AccountItem(long j, String str, AccountType accountType, double d, String str2, String str3, boolean z, String str4) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(accountType, "type");
        Intrinsics.checkNotNullParameter(str2, "iconName");
        Intrinsics.checkNotNullParameter(str3, "colorHex");
        Intrinsics.checkNotNullParameter(str4, "accountNumber");
        this.id = j;
        this.name = str;
        this.type = accountType;
        this.balance = d;
        this.iconName = str2;
        this.colorHex = str3;
        this.isDefault = z;
        this.accountNumber = str4;
    }

    public /* synthetic */ AccountItem(long j, String str, AccountType accountType, double d, String str2, String str3, boolean z, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, str, accountType, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? "account_balance_wallet" : str2, (i & 32) != 0 ? "#006C4C" : str3, (i & 64) != 0 ? false : z, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? "" : str4);
    }

    public static /* synthetic */ AccountItem copy$default(AccountItem accountItem, long j, String str, AccountType accountType, double d, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            j = accountItem.id;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = accountItem.name;
        }
        String str5 = str;
        if ((i & 4) != 0) {
            accountType = accountItem.type;
        }
        return accountItem.copy(j2, str5, accountType, (i & 8) != 0 ? accountItem.balance : d, (i & 16) != 0 ? accountItem.iconName : str2, (i & 32) != 0 ? accountItem.colorHex : str3, (i & 64) != 0 ? accountItem.isDefault : z, (i & UserVerificationMethods.USER_VERIFY_PATTERN) != 0 ? accountItem.accountNumber : str4);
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
    public final AccountType getType() {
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

    public final AccountItem copy(long id, String name, AccountType type, double balance, String iconName, String colorHex, boolean isDefault, String accountNumber) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(iconName, "iconName");
        Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        return new AccountItem(id, name, type, balance, iconName, colorHex, isDefault, accountNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountItem)) {
            return false;
        }
        AccountItem accountItem = (AccountItem) other;
        return this.id == accountItem.id && Intrinsics.areEqual(this.name, accountItem.name) && this.type == accountItem.type && Double.compare(this.balance, accountItem.balance) == 0 && Intrinsics.areEqual(this.iconName, accountItem.iconName) && Intrinsics.areEqual(this.colorHex, accountItem.colorHex) && this.isDefault == accountItem.isDefault && Intrinsics.areEqual(this.accountNumber, accountItem.accountNumber);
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

    public final AccountType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31) + Double.hashCode(this.balance)) * 31) + this.iconName.hashCode()) * 31) + this.colorHex.hashCode()) * 31) + Boolean.hashCode(this.isDefault)) * 31) + this.accountNumber.hashCode();
    }

    public final boolean isDefault() {
        return this.isDefault;
    }

    public String toString() {
        return "AccountItem(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", balance=" + this.balance + ", iconName=" + this.iconName + ", colorHex=" + this.colorHex + ", isDefault=" + this.isDefault + ", accountNumber=" + this.accountNumber + ")";
    }
}
