package com.example.data.local;

import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u001dJ \u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001aH\u0096@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/example/data/local/BudgetDao_Impl;", "Lcom/example/data/local/BudgetDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfBudgetEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/BudgetEntity;", "__deleteAdapterOfBudgetEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfBudgetEntity", "insertBudget", "", "budget", "(Lcom/example/data/local/BudgetEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBudgets", "", "budgets", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteBudget", "updateBudget", "getBudgetsForMonth", "Lkotlinx/coroutines/flow/Flow;", "monthYear", "", "getAllBudgets", "getAllBudgetsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetForCategoryAndMonth", "categoryId", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllBudgets", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class BudgetDao_Impl implements BudgetDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<BudgetEntity> __deleteAdapterOfBudgetEntity;
    private final EntityInsertAdapter<BudgetEntity> __insertAdapterOfBudgetEntity;
    private final EntityDeleteOrUpdateAdapter<BudgetEntity> __updateAdapterOfBudgetEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/BudgetDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }

    public BudgetDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfBudgetEntity = new EntityInsertAdapter<BudgetEntity>() { // from class: com.example.data.local.BudgetDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, BudgetEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo9bindLong(2, entity.getCategoryId());
                statement.mo11bindText(3, entity.getCategoryName());
                statement.mo8bindDouble(4, entity.getMonthlyLimit());
                statement.mo11bindText(5, entity.getMonthYear());
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `budgets` (`id`,`categoryId`,`categoryName`,`monthlyLimit`,`monthYear`) VALUES (nullif(?, 0),?,?,?,?)";
            }
        };
        this.__deleteAdapterOfBudgetEntity = new EntityDeleteOrUpdateAdapter<BudgetEntity>() { // from class: com.example.data.local.BudgetDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, BudgetEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `budgets` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfBudgetEntity = new EntityDeleteOrUpdateAdapter<BudgetEntity>() { // from class: com.example.data.local.BudgetDao_Impl.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, BudgetEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo9bindLong(2, entity.getCategoryId());
                statement.mo11bindText(3, entity.getCategoryName());
                statement.mo8bindDouble(4, entity.getMonthlyLimit());
                statement.mo11bindText(5, entity.getMonthYear());
                statement.mo9bindLong(6, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `budgets` SET `id` = ?,`categoryId` = ?,`categoryName` = ?,`monthlyLimit` = ?,`monthYear` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllBudgets$lambda$8(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.step();
            prepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            prepare.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit deleteBudget$lambda$2(BudgetDao_Impl budgetDao_Impl, BudgetEntity budgetEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        budgetDao_Impl.__deleteAdapterOfBudgetEntity.handle(sQLiteConnection, budgetEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllBudgets$lambda$5(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthlyLimit");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthYear");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new BudgetEntity(prepare.getLong(columnIndexOrThrow), prepare.getLong(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllBudgetsDirect$lambda$6(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthlyLimit");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthYear");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new BudgetEntity(prepare.getLong(columnIndexOrThrow), prepare.getLong(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final BudgetEntity getBudgetForCategoryAndMonth$lambda$7(String str, long j, String str2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            prepare.mo11bindText(2, str2);
            return prepare.step() ? new BudgetEntity(prepare.getLong(SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id")), prepare.getLong(SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId")), prepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName")), prepare.getDouble(SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthlyLimit")), prepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthYear"))) : null;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getBudgetsForMonth$lambda$4(String str, String str2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo11bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthlyLimit");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "monthYear");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new BudgetEntity(prepare.getLong(columnIndexOrThrow), prepare.getLong(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertBudget$lambda$0(BudgetDao_Impl budgetDao_Impl, BudgetEntity budgetEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return budgetDao_Impl.__insertAdapterOfBudgetEntity.insertAndReturnId(sQLiteConnection, budgetEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertBudgets$lambda$1(BudgetDao_Impl budgetDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        budgetDao_Impl.__insertAdapterOfBudgetEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateBudget$lambda$3(BudgetDao_Impl budgetDao_Impl, BudgetEntity budgetEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        budgetDao_Impl.__updateAdapterOfBudgetEntity.handle(sQLiteConnection, budgetEntity);
        return Unit.INSTANCE;
    }

    @Override // com.example.data.local.BudgetDao
    public Object clearAllBudgets(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM budgets";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda3
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.clearAllBudgets$lambda$8(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.BudgetDao
    public Object deleteBudget(final BudgetEntity budgetEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, budgetEntity) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda5
            public final BudgetDao_Impl f$0;
            public final BudgetEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = budgetEntity;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.deleteBudget$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.BudgetDao
    public Flow<List<BudgetEntity>> getAllBudgets() {
        final String str = "SELECT * FROM budgets";
        return FlowUtil.createFlow(this.__db, false, new String[]{"budgets"}, new Function1(str) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda4
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.getAllBudgets$lambda$5(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.BudgetDao
    public Object getAllBudgetsDirect(Continuation<? super List<BudgetEntity>> continuation) {
        final String str = "SELECT * FROM budgets";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda0
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.getAllBudgetsDirect$lambda$6(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.BudgetDao
    public Object getBudgetForCategoryAndMonth(final long j, final String str, Continuation<? super BudgetEntity> continuation) {
        final String str2 = "SELECT * FROM budgets WHERE categoryId = ? AND monthYear = ? LIMIT 1";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str2, j, str) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda2
            public final String f$0;
            public final long f$1;
            public final String f$2;

            {
                this.f$0 = str2;
                this.f$1 = j;
                this.f$2 = str;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.getBudgetForCategoryAndMonth$lambda$7(this.f$0, this.f$1, this.f$2, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.BudgetDao
    public Flow<List<BudgetEntity>> getBudgetsForMonth(final String monthYear) {
        Intrinsics.checkNotNullParameter(monthYear, "monthYear");
        final String str = "SELECT * FROM budgets WHERE monthYear = ?";
        return FlowUtil.createFlow(this.__db, false, new String[]{"budgets"}, new Function1(str, monthYear) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda8
            public final String f$0;
            public final String f$1;

            {
                this.f$0 = str;
                this.f$1 = monthYear;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.getBudgetsForMonth$lambda$4(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.BudgetDao
    public Object insertBudget(final BudgetEntity budgetEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, budgetEntity) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda6
            public final BudgetDao_Impl f$0;
            public final BudgetEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = budgetEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(BudgetDao_Impl.insertBudget$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    @Override // com.example.data.local.BudgetDao
    public Object insertBudgets(final List<BudgetEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda7
            public final BudgetDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.insertBudgets$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.BudgetDao
    public Object updateBudget(final BudgetEntity budgetEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, budgetEntity) { // from class: com.example.data.local.BudgetDao_Impl$$ExternalSyntheticLambda1
            public final BudgetDao_Impl f$0;
            public final BudgetEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = budgetEntity;
            }

            public final Object invoke(Object obj) {
                return BudgetDao_Impl.updateBudget$lambda$3(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }
}
