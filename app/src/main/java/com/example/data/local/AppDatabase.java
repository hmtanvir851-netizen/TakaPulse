package com.example.data.local;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&¨\u0006\u0013"}, d2 = {"Lcom/example/data/local/AppDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "accountDao", "Lcom/example/data/local/AccountDao;", "categoryDao", "Lcom/example/data/local/CategoryDao;", "transactionDao", "Lcom/example/data/local/TransactionDao;", "budgetDao", "Lcom/example/data/local/BudgetDao;", "debtDao", "Lcom/example/data/local/DebtDao;", "recurringTransactionDao", "Lcom/example/data/local/RecurringTransactionDao;", "savingsGoalDao", "Lcom/example/data/local/SavingsGoalDao;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public abstract class AppDatabase extends RoomDatabase {
    private static volatile AppDatabase INSTANCE;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Migration MIGRATION_2_3 = new Migration() { // from class: com.example.data.local.AppDatabase$Companion$MIGRATION_2_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_transactions_timestamp ON transactions(timestamp)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_transactions_accountId ON transactions(accountId)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_transactions_categoryId ON transactions(categoryId)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_transactions_type ON transactions(type)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_budgets_monthYear ON budgets(monthYear)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_budgets_categoryId ON budgets(categoryId)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_debts_isSettled_dueDate ON debts(isSettled, dueDate)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_debts_type ON debts(type)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_savings_goals_isCompleted_targetDate ON savings_goals(isCompleted, targetDate)");
            db.execSQL("CREATE INDEX IF NOT EXISTS index_recurring_transactions_isActive_nextDueDate ON recurring_transactions(isActive, nextDueDate)");
        }
    };
    private static final Migration MIGRATION_3_4 = new Migration() { // from class: com.example.data.local.AppDatabase$Companion$MIGRATION_3_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("DELETE FROM transactions");
            db.execSQL("DELETE FROM debts");
            db.execSQL("DELETE FROM budgets");
            db.execSQL("DELETE FROM recurring_transactions");
            db.execSQL("DELETE FROM savings_goals");
            db.execSQL("UPDATE accounts SET balance = 0.0");
        }
    };

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/example/data/local/AppDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/example/data/local/AppDatabase;", "MIGRATION_2_3", "Landroidx/room/migration/Migration;", "getMIGRATION_2_3", "()Landroidx/room/migration/Migration;", "MIGRATION_3_4", "getMIGRATION_3_4", "getDatabase", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "populateInitialData", "", "db", "(Lcom/example/data/local/AppDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DatabaseCallback", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final class Companion {

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/example/data/local/AppDatabase$Companion$DatabaseCallback;", "Landroidx/room/RoomDatabase$Callback;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "onCreate", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* loaded from: /tmp/apk_res/resources/classes10.dex */
        private static final class DatabaseCallback extends RoomDatabase.Callback {
            private final CoroutineScope scope;

            public DatabaseCallback(CoroutineScope coroutineScope) {
                Intrinsics.checkNotNullParameter(coroutineScope, "scope");
                this.scope = coroutineScope;
            }

            @Override // androidx.room.RoomDatabase.Callback
            public void onCreate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                super.onCreate(db);
                AppDatabase appDatabase = AppDatabase.INSTANCE;
                if (appDatabase != null) {
                    BuildersKt.launch$default(this.scope, Dispatchers.getIO(), (CoroutineStart) null, new AppDatabase$Companion$DatabaseCallback$onCreate$1$1(appDatabase, null), 2, (Object) null);
                }
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002d. Please report as an issue. */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0038  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0281 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object populateInitialData(com.example.data.local.AppDatabase r37, kotlin.coroutines.Continuation<? super kotlin.Unit> r38) {
            /*
                Method dump skipped, instructions count: 656
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.data.local.AppDatabase.Companion.populateInitialData(com.example.data.local.AppDatabase, kotlin.coroutines.Continuation):java.lang.Object");
        }

        public final AppDatabase getDatabase(Context context, CoroutineScope scope) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(scope, "scope");
            AppDatabase appDatabase = AppDatabase.INSTANCE;
            if (appDatabase == null) {
                synchronized (this) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    appDatabase = (AppDatabase) Room.databaseBuilder(applicationContext, AppDatabase.class, "takapulse_database").addMigrations(AppDatabase.INSTANCE.getMIGRATION_2_3(), AppDatabase.INSTANCE.getMIGRATION_3_4()).fallbackToDestructiveMigration().addCallback(new DatabaseCallback(scope)).build();
                    Companion companion = AppDatabase.INSTANCE;
                    AppDatabase.INSTANCE = appDatabase;
                }
            }
            return appDatabase;
        }

        public final Migration getMIGRATION_2_3() {
            return AppDatabase.MIGRATION_2_3;
        }

        public final Migration getMIGRATION_3_4() {
            return AppDatabase.MIGRATION_3_4;
        }
    }

    public abstract AccountDao accountDao();

    public abstract BudgetDao budgetDao();

    public abstract CategoryDao categoryDao();

    public abstract DebtDao debtDao();

    public abstract RecurringTransactionDao recurringTransactionDao();

    public abstract SavingsGoalDao savingsGoalDao();

    public abstract TransactionDao transactionDao();
}
