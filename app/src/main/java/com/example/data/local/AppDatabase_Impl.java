package com.example.data.local;

import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\"\u0010\u0019\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001c0\u001aH\u0014J\u0016\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001b0\u001eH\u0016J*\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001c2\u001a\u0010\"\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\u001b\u0012\u0004\u0012\u00020\u001f0\u001aH\u0016J\b\u0010#\u001a\u00020\u0006H\u0016J\b\u0010$\u001a\u00020\bH\u0016J\b\u0010%\u001a\u00020\nH\u0016J\b\u0010&\u001a\u00020\fH\u0016J\b\u0010'\u001a\u00020\u000eH\u0016J\b\u0010(\u001a\u00020\u0010H\u0016J\b\u0010)\u001a\u00020\u0012H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/example/data/local/AppDatabase_Impl;", "Lcom/example/data/local/AppDatabase;", "<init>", "()V", "_accountDao", "Lkotlin/Lazy;", "Lcom/example/data/local/AccountDao;", "_categoryDao", "Lcom/example/data/local/CategoryDao;", "_transactionDao", "Lcom/example/data/local/TransactionDao;", "_budgetDao", "Lcom/example/data/local/BudgetDao;", "_debtDao", "Lcom/example/data/local/DebtDao;", "_recurringTransactionDao", "Lcom/example/data/local/RecurringTransactionDao;", "_savingsGoalDao", "Lcom/example/data/local/SavingsGoalDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "accountDao", "categoryDao", "transactionDao", "budgetDao", "debtDao", "recurringTransactionDao", "savingsGoalDao", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class AppDatabase_Impl extends AppDatabase {
    public static final int $stable = 8;
    private final Lazy<AccountDao> _accountDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda0
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._accountDao$lambda$0(this.f$0);
        }
    });
    private final Lazy<CategoryDao> _categoryDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda1
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._categoryDao$lambda$1(this.f$0);
        }
    });
    private final Lazy<TransactionDao> _transactionDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda2
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._transactionDao$lambda$2(this.f$0);
        }
    });
    private final Lazy<BudgetDao> _budgetDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda3
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._budgetDao$lambda$3(this.f$0);
        }
    });
    private final Lazy<DebtDao> _debtDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda4
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._debtDao$lambda$4(this.f$0);
        }
    });
    private final Lazy<RecurringTransactionDao> _recurringTransactionDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda5
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._recurringTransactionDao$lambda$5(this.f$0);
        }
    });
    private final Lazy<SavingsGoalDao> _savingsGoalDao = LazyKt.lazy(new Function0(this) { // from class: com.example.data.local.AppDatabase_Impl$$ExternalSyntheticLambda6
        public final AppDatabase_Impl f$0;

        {
            this.f$0 = this;
        }

        public final Object invoke() {
            return AppDatabase_Impl._savingsGoalDao$lambda$6(this.f$0);
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final AccountDao_Impl _accountDao$lambda$0(AppDatabase_Impl appDatabase_Impl) {
        return new AccountDao_Impl(appDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final BudgetDao_Impl _budgetDao$lambda$3(AppDatabase_Impl appDatabase_Impl) {
        return new BudgetDao_Impl(appDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final CategoryDao_Impl _categoryDao$lambda$1(AppDatabase_Impl appDatabase_Impl) {
        return new CategoryDao_Impl(appDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final DebtDao_Impl _debtDao$lambda$4(AppDatabase_Impl appDatabase_Impl) {
        return new DebtDao_Impl(appDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final RecurringTransactionDao_Impl _recurringTransactionDao$lambda$5(AppDatabase_Impl appDatabase_Impl) {
        return new RecurringTransactionDao_Impl(appDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final SavingsGoalDao_Impl _savingsGoalDao$lambda$6(AppDatabase_Impl appDatabase_Impl) {
        return new SavingsGoalDao_Impl(appDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final TransactionDao_Impl _transactionDao$lambda$2(AppDatabase_Impl appDatabase_Impl) {
        return new TransactionDao_Impl(appDatabase_Impl);
    }

    @Override // com.example.data.local.AppDatabase
    public AccountDao accountDao() {
        return (AccountDao) this._accountDao.getValue();
    }

    @Override // com.example.data.local.AppDatabase
    public BudgetDao budgetDao() {
        return (BudgetDao) this._budgetDao.getValue();
    }

    @Override // com.example.data.local.AppDatabase
    public CategoryDao categoryDao() {
        return (CategoryDao) this._categoryDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "accounts", "categories", "transactions", "budgets", "debts", "recurring_transactions", "savings_goals");
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> createAutoMigrations(Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "accounts", "categories", "transactions", "budgets", "debts", "recurring_transactions", "savings_goals");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate(this) { // from class: com.example.data.local.AppDatabase_Impl$createOpenDelegate$_openDelegate$1
            final AppDatabase_Impl this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4, "d27cc1d0973cccedaca76de936344417", "7b57b1affe0fbd9a76a882e0250a1897");
                this.this$0 = this;
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `accounts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `type` TEXT NOT NULL, `balance` REAL NOT NULL, `iconName` TEXT NOT NULL, `colorHex` TEXT NOT NULL, `isDefault` INTEGER NOT NULL, `accountNumber` TEXT NOT NULL)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `categories` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `nameBn` TEXT NOT NULL, `type` TEXT NOT NULL, `iconName` TEXT NOT NULL, `colorHex` TEXT NOT NULL, `isCustom` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `transactions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `amount` REAL NOT NULL, `type` TEXT NOT NULL, `categoryId` INTEGER NOT NULL, `categoryName` TEXT NOT NULL, `accountId` INTEGER NOT NULL, `accountName` TEXT NOT NULL, `toAccountId` INTEGER, `toAccountName` TEXT, `timestamp` INTEGER NOT NULL, `note` TEXT NOT NULL, `isAiGenerated` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_transactions_timestamp` ON `transactions` (`timestamp`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_transactions_accountId` ON `transactions` (`accountId`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_transactions_categoryId` ON `transactions` (`categoryId`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_transactions_type` ON `transactions` (`type`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `budgets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `categoryId` INTEGER NOT NULL, `categoryName` TEXT NOT NULL, `monthlyLimit` REAL NOT NULL, `monthYear` TEXT NOT NULL)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_budgets_monthYear` ON `budgets` (`monthYear`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_budgets_categoryId` ON `budgets` (`categoryId`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `debts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `personName` TEXT NOT NULL, `phone` TEXT NOT NULL, `amount` REAL NOT NULL, `remainingAmount` REAL NOT NULL, `type` TEXT NOT NULL, `dueDate` INTEGER, `timestamp` INTEGER NOT NULL, `notes` TEXT NOT NULL, `isSettled` INTEGER NOT NULL, `hasReminder` INTEGER NOT NULL, `reminderTimeMillis` INTEGER)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_debts_isSettled_dueDate` ON `debts` (`isSettled`, `dueDate`)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_debts_type` ON `debts` (`type`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `recurring_transactions` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `amount` REAL NOT NULL, `type` TEXT NOT NULL, `categoryId` INTEGER NOT NULL, `categoryName` TEXT NOT NULL, `accountId` INTEGER NOT NULL, `accountName` TEXT NOT NULL, `frequency` TEXT NOT NULL, `intervalDays` INTEGER NOT NULL, `dayOfMonth` INTEGER NOT NULL, `startDate` INTEGER NOT NULL, `nextDueDate` INTEGER NOT NULL, `lastProcessedDate` INTEGER, `autoDeduct` INTEGER NOT NULL, `isActive` INTEGER NOT NULL, `note` TEXT NOT NULL, `totalOccurrencesProcessed` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_recurring_transactions_isActive_nextDueDate` ON `recurring_transactions` (`isActive`, `nextDueDate`)");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `savings_goals` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `targetAmount` REAL NOT NULL, `savedAmount` REAL NOT NULL, `targetDate` INTEGER, `categoryBucket` TEXT NOT NULL, `colorHex` TEXT NOT NULL, `iconName` TEXT NOT NULL, `notes` TEXT NOT NULL, `isCompleted` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
                SQLite.execSQL(connection, "CREATE INDEX IF NOT EXISTS `index_savings_goals_isCompleted_targetDate` ON `savings_goals` (`isCompleted`, `targetDate`)");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd27cc1d0973cccedaca76de936344417')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `accounts`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `categories`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `transactions`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `budgets`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `debts`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `recurring_transactions`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `savings_goals`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                linkedHashMap.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                linkedHashMap.put("balance", new TableInfo.Column("balance", "REAL", true, 0, null, 1));
                linkedHashMap.put("iconName", new TableInfo.Column("iconName", "TEXT", true, 0, null, 1));
                linkedHashMap.put("colorHex", new TableInfo.Column("colorHex", "TEXT", true, 0, null, 1));
                linkedHashMap.put("isDefault", new TableInfo.Column("isDefault", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("accountNumber", new TableInfo.Column("accountNumber", "TEXT", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("accounts", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo read = TableInfo.INSTANCE.read(connection, "accounts");
                if (!tableInfo.equals(read)) {
                    return new RoomOpenDelegate.ValidationResult(false, "accounts(com.example.data.local.AccountEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + read);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap2.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("nameBn", new TableInfo.Column("nameBn", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("iconName", new TableInfo.Column("iconName", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("colorHex", new TableInfo.Column("colorHex", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("isCustom", new TableInfo.Column("isCustom", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo2 = new TableInfo("categories", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                TableInfo read2 = TableInfo.INSTANCE.read(connection, "categories");
                if (!tableInfo2.equals(read2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "categories(com.example.data.local.CategoryEntity).\n Expected:\n" + tableInfo2 + "\n Found:\n" + read2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap3.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, 1));
                linkedHashMap3.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("categoryName", new TableInfo.Column("categoryName", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("accountId", new TableInfo.Column("accountId", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("accountName", new TableInfo.Column("accountName", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("toAccountId", new TableInfo.Column("toAccountId", "INTEGER", false, 0, null, 1));
                linkedHashMap3.put("toAccountName", new TableInfo.Column("toAccountName", "TEXT", false, 0, null, 1));
                linkedHashMap3.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("note", new TableInfo.Column("note", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("isAiGenerated", new TableInfo.Column("isAiGenerated", "INTEGER", true, 0, null, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new TableInfo.Index("index_transactions_timestamp", false, CollectionsKt.listOf("timestamp"), CollectionsKt.listOf("ASC")));
                linkedHashSet2.add(new TableInfo.Index("index_transactions_accountId", false, CollectionsKt.listOf("accountId"), CollectionsKt.listOf("ASC")));
                linkedHashSet2.add(new TableInfo.Index("index_transactions_categoryId", false, CollectionsKt.listOf("categoryId"), CollectionsKt.listOf("ASC")));
                linkedHashSet2.add(new TableInfo.Index("index_transactions_type", false, CollectionsKt.listOf("type"), CollectionsKt.listOf("ASC")));
                TableInfo tableInfo3 = new TableInfo("transactions", linkedHashMap3, linkedHashSet, linkedHashSet2);
                TableInfo read3 = TableInfo.INSTANCE.read(connection, "transactions");
                if (!tableInfo3.equals(read3)) {
                    return new RoomOpenDelegate.ValidationResult(false, "transactions(com.example.data.local.TransactionEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + read3);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap4.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, 1));
                linkedHashMap4.put("categoryName", new TableInfo.Column("categoryName", "TEXT", true, 0, null, 1));
                linkedHashMap4.put("monthlyLimit", new TableInfo.Column("monthlyLimit", "REAL", true, 0, null, 1));
                linkedHashMap4.put("monthYear", new TableInfo.Column("monthYear", "TEXT", true, 0, null, 1));
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                LinkedHashSet linkedHashSet4 = new LinkedHashSet();
                linkedHashSet4.add(new TableInfo.Index("index_budgets_monthYear", false, CollectionsKt.listOf("monthYear"), CollectionsKt.listOf("ASC")));
                linkedHashSet4.add(new TableInfo.Index("index_budgets_categoryId", false, CollectionsKt.listOf("categoryId"), CollectionsKt.listOf("ASC")));
                TableInfo tableInfo4 = new TableInfo("budgets", linkedHashMap4, linkedHashSet3, linkedHashSet4);
                TableInfo read4 = TableInfo.INSTANCE.read(connection, "budgets");
                if (!tableInfo4.equals(read4)) {
                    return new RoomOpenDelegate.ValidationResult(false, "budgets(com.example.data.local.BudgetEntity).\n Expected:\n" + tableInfo4 + "\n Found:\n" + read4);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap5.put("personName", new TableInfo.Column("personName", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("phone", new TableInfo.Column("phone", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, 1));
                linkedHashMap5.put("remainingAmount", new TableInfo.Column("remainingAmount", "REAL", true, 0, null, 1));
                linkedHashMap5.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("dueDate", new TableInfo.Column("dueDate", "INTEGER", false, 0, null, 1));
                linkedHashMap5.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                linkedHashMap5.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("isSettled", new TableInfo.Column("isSettled", "INTEGER", true, 0, null, 1));
                linkedHashMap5.put("hasReminder", new TableInfo.Column("hasReminder", "INTEGER", true, 0, null, 1));
                linkedHashMap5.put("reminderTimeMillis", new TableInfo.Column("reminderTimeMillis", "INTEGER", false, 0, null, 1));
                LinkedHashSet linkedHashSet5 = new LinkedHashSet();
                LinkedHashSet linkedHashSet6 = new LinkedHashSet();
                linkedHashSet6.add(new TableInfo.Index("index_debts_isSettled_dueDate", false, CollectionsKt.listOf(new String[]{"isSettled", "dueDate"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                linkedHashSet6.add(new TableInfo.Index("index_debts_type", false, CollectionsKt.listOf("type"), CollectionsKt.listOf("ASC")));
                TableInfo tableInfo5 = new TableInfo("debts", linkedHashMap5, linkedHashSet5, linkedHashSet6);
                TableInfo read5 = TableInfo.INSTANCE.read(connection, "debts");
                if (!tableInfo5.equals(read5)) {
                    return new RoomOpenDelegate.ValidationResult(false, "debts(com.example.data.local.DebtEntity).\n Expected:\n" + tableInfo5 + "\n Found:\n" + read5);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap6.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("amount", new TableInfo.Column("amount", "REAL", true, 0, null, 1));
                linkedHashMap6.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("categoryName", new TableInfo.Column("categoryName", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("accountId", new TableInfo.Column("accountId", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("accountName", new TableInfo.Column("accountName", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("frequency", new TableInfo.Column("frequency", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("intervalDays", new TableInfo.Column("intervalDays", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("dayOfMonth", new TableInfo.Column("dayOfMonth", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("startDate", new TableInfo.Column("startDate", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("nextDueDate", new TableInfo.Column("nextDueDate", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("lastProcessedDate", new TableInfo.Column("lastProcessedDate", "INTEGER", false, 0, null, 1));
                linkedHashMap6.put("autoDeduct", new TableInfo.Column("autoDeduct", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("note", new TableInfo.Column("note", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("totalOccurrencesProcessed", new TableInfo.Column("totalOccurrencesProcessed", "INTEGER", true, 0, null, 1));
                LinkedHashSet linkedHashSet7 = new LinkedHashSet();
                LinkedHashSet linkedHashSet8 = new LinkedHashSet();
                linkedHashSet8.add(new TableInfo.Index("index_recurring_transactions_isActive_nextDueDate", false, CollectionsKt.listOf(new String[]{"isActive", "nextDueDate"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                TableInfo tableInfo6 = new TableInfo("recurring_transactions", linkedHashMap6, linkedHashSet7, linkedHashSet8);
                TableInfo read6 = TableInfo.INSTANCE.read(connection, "recurring_transactions");
                if (!tableInfo6.equals(read6)) {
                    return new RoomOpenDelegate.ValidationResult(false, "recurring_transactions(com.example.data.local.RecurringTransactionEntity).\n Expected:\n" + tableInfo6 + "\n Found:\n" + read6);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                linkedHashMap7.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                linkedHashMap7.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, 1));
                linkedHashMap7.put("targetAmount", new TableInfo.Column("targetAmount", "REAL", true, 0, null, 1));
                linkedHashMap7.put("savedAmount", new TableInfo.Column("savedAmount", "REAL", true, 0, null, 1));
                linkedHashMap7.put("targetDate", new TableInfo.Column("targetDate", "INTEGER", false, 0, null, 1));
                linkedHashMap7.put("categoryBucket", new TableInfo.Column("categoryBucket", "TEXT", true, 0, null, 1));
                linkedHashMap7.put("colorHex", new TableInfo.Column("colorHex", "TEXT", true, 0, null, 1));
                linkedHashMap7.put("iconName", new TableInfo.Column("iconName", "TEXT", true, 0, null, 1));
                linkedHashMap7.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, 1));
                linkedHashMap7.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, 1));
                linkedHashMap7.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                LinkedHashSet linkedHashSet9 = new LinkedHashSet();
                LinkedHashSet linkedHashSet10 = new LinkedHashSet();
                linkedHashSet10.add(new TableInfo.Index("index_savings_goals_isCompleted_targetDate", false, CollectionsKt.listOf(new String[]{"isCompleted", "targetDate"}), CollectionsKt.listOf(new String[]{"ASC", "ASC"})));
                TableInfo tableInfo7 = new TableInfo("savings_goals", linkedHashMap7, linkedHashSet9, linkedHashSet10);
                TableInfo read7 = TableInfo.INSTANCE.read(connection, "savings_goals");
                return !tableInfo7.equals(read7) ? new RoomOpenDelegate.ValidationResult(false, "savings_goals(com.example.data.local.SavingsGoalEntity).\n Expected:\n" + tableInfo7 + "\n Found:\n" + read7) : new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
    }

    @Override // com.example.data.local.AppDatabase
    public DebtDao debtDao() {
        return (DebtDao) this._debtDao.getValue();
    }

    @Override // androidx.room.RoomDatabase
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(AccountDao.class), AccountDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(CategoryDao.class), CategoryDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(TransactionDao.class), TransactionDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(BudgetDao.class), BudgetDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(DebtDao.class), DebtDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(RecurringTransactionDao.class), RecurringTransactionDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(SavingsGoalDao.class), SavingsGoalDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // com.example.data.local.AppDatabase
    public RecurringTransactionDao recurringTransactionDao() {
        return (RecurringTransactionDao) this._recurringTransactionDao.getValue();
    }

    @Override // com.example.data.local.AppDatabase
    public SavingsGoalDao savingsGoalDao() {
        return (SavingsGoalDao) this._savingsGoalDao.getValue();
    }

    @Override // com.example.data.local.AppDatabase
    public TransactionDao transactionDao() {
        return (TransactionDao) this._transactionDao.getValue();
    }
}
