package com.example.ui.navigation;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AccountBalanceWalletKt;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.AutorenewKt;
import androidx.compose.material.icons.filled.HomeKt;
import androidx.compose.material.icons.filled.MenuBookKt;
import androidx.compose.material.icons.filled.PieChartKt;
import androidx.compose.material.icons.filled.ReceiptLongKt;
import androidx.compose.material.icons.filled.SavingsKt;
import androidx.compose.material.icons.filled.SettingsKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\r\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001eB1\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010\u0082\u0001\r\u001f !\"#$%&'()*+¨\u0006,"}, d2 = {"Lcom/example/ui/navigation/Screen;", "", "route", "", "titleEn", "titleBn", "selectedIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "unselectedIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/vector/ImageVector;)V", "getRoute", "()Ljava/lang/String;", "getTitleEn", "getTitleBn", "getSelectedIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getUnselectedIcon", "Home", "Ai", "Analytics", "Wallets", "Debts", "Settings", "Transactions", "Budgets", "Recurring", "SavingsGoals", "ReceiptScanner", "AiMonthlyReport", "CurrencyConverter", "Lcom/example/ui/navigation/Screen$Ai;", "Lcom/example/ui/navigation/Screen$AiMonthlyReport;", "Lcom/example/ui/navigation/Screen$Analytics;", "Lcom/example/ui/navigation/Screen$Budgets;", "Lcom/example/ui/navigation/Screen$CurrencyConverter;", "Lcom/example/ui/navigation/Screen$Debts;", "Lcom/example/ui/navigation/Screen$Home;", "Lcom/example/ui/navigation/Screen$ReceiptScanner;", "Lcom/example/ui/navigation/Screen$Recurring;", "Lcom/example/ui/navigation/Screen$SavingsGoals;", "Lcom/example/ui/navigation/Screen$Settings;", "Lcom/example/ui/navigation/Screen$Transactions;", "Lcom/example/ui/navigation/Screen$Wallets;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public abstract class Screen {
    public static final int $stable = 0;
    private final String route;
    private final ImageVector selectedIcon;
    private final String titleBn;
    private final String titleEn;
    private final ImageVector unselectedIcon;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Ai;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Ai extends Screen {
        public static final int $stable = 0;
        public static final Ai INSTANCE = new Ai();

        private Ai() {
            super("ai_assistant", "AI", "এআই", AutoAwesomeKt.getAutoAwesome(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Ai)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1927214151;
        }

        public String toString() {
            return "Ai";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$AiMonthlyReport;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class AiMonthlyReport extends Screen {
        public static final int $stable = 0;
        public static final AiMonthlyReport INSTANCE = new AiMonthlyReport();

        private AiMonthlyReport() {
            super("ai_monthly_report", "Monthly Audit", "মাসিক অডিট", AutoAwesomeKt.getAutoAwesome(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AiMonthlyReport)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1313174424;
        }

        public String toString() {
            return "AiMonthlyReport";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Analytics;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Analytics extends Screen {
        public static final int $stable = 0;
        public static final Analytics INSTANCE = new Analytics();

        private Analytics() {
            super("analytics", "Charts", "চার্ট", PieChartKt.getPieChart(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.PieChartKt.getPieChart(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Analytics)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 741549781;
        }

        public String toString() {
            return "Analytics";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Budgets;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Budgets extends Screen {
        public static final int $stable = 0;
        public static final Budgets INSTANCE = new Budgets();

        private Budgets() {
            super("budgets", "Budgets", "বাজেট", SavingsKt.getSavings(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.SavingsKt.getSavings(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Budgets)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -812626723;
        }

        public String toString() {
            return "Budgets";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$CurrencyConverter;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class CurrencyConverter extends Screen {
        public static final int $stable = 0;
        public static final CurrencyConverter INSTANCE = new CurrencyConverter();

        private CurrencyConverter() {
            super("currency_converter", "Currency & Rates", "কারেন্সি ও এক্সচেঞ্জ", AccountBalanceWalletKt.getAccountBalanceWallet(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.AccountBalanceWalletKt.getAccountBalanceWallet(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrencyConverter)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1444677854;
        }

        public String toString() {
            return "CurrencyConverter";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Debts;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Debts extends Screen {
        public static final int $stable = 0;
        public static final Debts INSTANCE = new Debts();

        private Debts() {
            super("debts", "Debts", "দেনা-পাওনা", MenuBookKt.getMenuBook(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.MenuBookKt.getMenuBook(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Debts)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1488789775;
        }

        public String toString() {
            return "Debts";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Home;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Home extends Screen {
        public static final int $stable = 0;
        public static final Home INSTANCE = new Home();

        private Home() {
            super("home", "Home", "হোম", HomeKt.getHome(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.HomeKt.getHome(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Home)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -921676752;
        }

        public String toString() {
            return "Home";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$ReceiptScanner;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class ReceiptScanner extends Screen {
        public static final int $stable = 0;
        public static final ReceiptScanner INSTANCE = new ReceiptScanner();

        private ReceiptScanner() {
            super("receipt_scanner", "Receipt Scanner", "মেমো স্ক্যানার", ReceiptLongKt.getReceiptLong(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.ReceiptLongKt.getReceiptLong(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReceiptScanner)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -697574729;
        }

        public String toString() {
            return "ReceiptScanner";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Recurring;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Recurring extends Screen {
        public static final int $stable = 0;
        public static final Recurring INSTANCE = new Recurring();

        private Recurring() {
            super("recurring", "Recurring", "বিল ও সাবস্ক্রিপশন", AutorenewKt.getAutorenew(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.AutorenewKt.getAutorenew(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recurring)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -694650324;
        }

        public String toString() {
            return "Recurring";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$SavingsGoals;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class SavingsGoals extends Screen {
        public static final int $stable = 0;
        public static final SavingsGoals INSTANCE = new SavingsGoals();

        private SavingsGoals() {
            super("savings_goals", "Savings Goals", "সঞ্চয় লক্ষ্য", SavingsKt.getSavings(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.SavingsKt.getSavings(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SavingsGoals)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -975892264;
        }

        public String toString() {
            return "SavingsGoals";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Settings;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Settings extends Screen {
        public static final int $stable = 0;
        public static final Settings INSTANCE = new Settings();

        private Settings() {
            super("settings", "Settings", "সেটিংস", SettingsKt.getSettings(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.SettingsKt.getSettings(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Settings)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -703591692;
        }

        public String toString() {
            return "Settings";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Transactions;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Transactions extends Screen {
        public static final int $stable = 0;
        public static final Transactions INSTANCE = new Transactions();

        private Transactions() {
            super("transactions", "History", "লেনদেন", ReceiptLongKt.getReceiptLong(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.ReceiptLongKt.getReceiptLong(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Transactions)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1026623398;
        }

        public String toString() {
            return "Transactions";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/example/ui/navigation/Screen$Wallets;", "Lcom/example/ui/navigation/Screen;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* data */ class Wallets extends Screen {
        public static final int $stable = 0;
        public static final Wallets INSTANCE = new Wallets();

        private Wallets() {
            super("wallets", "Wallet", "ওয়ালেট", AccountBalanceWalletKt.getAccountBalanceWallet(Icons.Filled.INSTANCE), androidx.compose.material.icons.outlined.AccountBalanceWalletKt.getAccountBalanceWallet(Icons.Outlined.INSTANCE), null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Wallets)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 80035497;
        }

        public String toString() {
            return "Wallets";
        }
    }

    private Screen(String str, String str2, String str3, ImageVector imageVector, ImageVector imageVector2) {
        this.route = str;
        this.titleEn = str2;
        this.titleBn = str3;
        this.selectedIcon = imageVector;
        this.unselectedIcon = imageVector2;
    }

    public /* synthetic */ Screen(String str, String str2, String str3, ImageVector imageVector, ImageVector imageVector2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, imageVector, imageVector2);
    }

    public final String getRoute() {
        return this.route;
    }

    public final ImageVector getSelectedIcon() {
        return this.selectedIcon;
    }

    public final String getTitleBn() {
        return this.titleBn;
    }

    public final String getTitleEn() {
        return this.titleEn;
    }

    public final ImageVector getUnselectedIcon() {
        return this.unselectedIcon;
    }
}
