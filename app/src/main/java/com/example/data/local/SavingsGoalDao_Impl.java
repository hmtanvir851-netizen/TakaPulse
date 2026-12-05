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

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001dJ\u000e\u0010\u001f\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aJ&\u0010 \u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0096@¢\u0006\u0002\u0010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/example/data/local/SavingsGoalDao_Impl;", "Lcom/example/data/local/SavingsGoalDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfSavingsGoalEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/SavingsGoalEntity;", "__deleteAdapterOfSavingsGoalEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfSavingsGoalEntity", "insertGoal", "", "goal", "(Lcom/example/data/local/SavingsGoalEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertGoals", "", "goals", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGoal", "updateGoal", "getAllGoals", "Lkotlinx/coroutines/flow/Flow;", "getAllGoalsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGoalById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteGoalById", "clearAllGoals", "updateGoalSavings", "savedAmount", "", "isCompleted", "", "(JDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class SavingsGoalDao_Impl implements SavingsGoalDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<SavingsGoalEntity> __deleteAdapterOfSavingsGoalEntity;
    private final EntityInsertAdapter<SavingsGoalEntity> __insertAdapterOfSavingsGoalEntity;
    private final EntityDeleteOrUpdateAdapter<SavingsGoalEntity> __updateAdapterOfSavingsGoalEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/SavingsGoalDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public SavingsGoalDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfSavingsGoalEntity = new EntityInsertAdapter<SavingsGoalEntity>() { // from class: com.example.data.local.SavingsGoalDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, SavingsGoalEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getTitle());
                statement.mo8bindDouble(3, entity.getTargetAmount());
                statement.mo8bindDouble(4, entity.getSavedAmount());
                Long targetDate = entity.getTargetDate();
                if (targetDate == null) {
                    statement.mo10bindNull(5);
                } else {
                    statement.mo9bindLong(5, targetDate.longValue());
                }
                statement.mo11bindText(6, entity.getCategoryBucket());
                statement.mo11bindText(7, entity.getColorHex());
                statement.mo11bindText(8, entity.getIconName());
                statement.mo11bindText(9, entity.getNotes());
                statement.mo9bindLong(10, entity.isCompleted() ? 1L : 0L);
                statement.mo9bindLong(11, entity.getCreatedAt());
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `savings_goals` (`id`,`title`,`targetAmount`,`savedAmount`,`targetDate`,`categoryBucket`,`colorHex`,`iconName`,`notes`,`isCompleted`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfSavingsGoalEntity = new EntityDeleteOrUpdateAdapter<SavingsGoalEntity>() { // from class: com.example.data.local.SavingsGoalDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, SavingsGoalEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `savings_goals` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfSavingsGoalEntity = new EntityDeleteOrUpdateAdapter<SavingsGoalEntity>() { // from class: com.example.data.local.SavingsGoalDao_Impl.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, SavingsGoalEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getTitle());
                statement.mo8bindDouble(3, entity.getTargetAmount());
                statement.mo8bindDouble(4, entity.getSavedAmount());
                Long targetDate = entity.getTargetDate();
                if (targetDate == null) {
                    statement.mo10bindNull(5);
                } else {
                    statement.mo9bindLong(5, targetDate.longValue());
                }
                statement.mo11bindText(6, entity.getCategoryBucket());
                statement.mo11bindText(7, entity.getColorHex());
                statement.mo11bindText(8, entity.getIconName());
                statement.mo11bindText(9, entity.getNotes());
                statement.mo9bindLong(10, entity.isCompleted() ? 1L : 0L);
                statement.mo9bindLong(11, entity.getCreatedAt());
                statement.mo9bindLong(12, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `savings_goals` SET `id` = ?,`title` = ?,`targetAmount` = ?,`savedAmount` = ?,`targetDate` = ?,`categoryBucket` = ?,`colorHex` = ?,`iconName` = ?,`notes` = ?,`isCompleted` = ?,`createdAt` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllGoals$lambda$8(String str, SQLiteConnection sQLiteConnection) {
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
    public static final Unit deleteGoal$lambda$2(SavingsGoalDao_Impl savingsGoalDao_Impl, SavingsGoalEntity savingsGoalEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        savingsGoalDao_Impl.__deleteAdapterOfSavingsGoalEntity.handle(sQLiteConnection, savingsGoalEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit deleteGoalById$lambda$7(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            prepare.step();
            prepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            prepare.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllGoals$lambda$4(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "targetAmount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "savedAmount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "targetDate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryBucket");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCompleted");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "createdAt");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new SavingsGoalEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow5)), prepare.getText(columnIndexOrThrow6), prepare.getText(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), ((int) prepare.getLong(columnIndexOrThrow10)) != 0, prepare.getLong(columnIndexOrThrow11)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllGoalsDirect$lambda$5(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "targetAmount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "savedAmount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "targetDate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryBucket");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCompleted");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "createdAt");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new SavingsGoalEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow5)), prepare.getText(columnIndexOrThrow6), prepare.getText(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), ((int) prepare.getLong(columnIndexOrThrow10)) != 0, prepare.getLong(columnIndexOrThrow11)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final SavingsGoalEntity getGoalById$lambda$6(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        boolean z = true;
        try {
            prepare.mo9bindLong(1, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "targetAmount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "savedAmount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "targetDate");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryBucket");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCompleted");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "createdAt");
            SavingsGoalEntity savingsGoalEntity = null;
            if (prepare.step()) {
                long j2 = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                double d = prepare.getDouble(columnIndexOrThrow3);
                double d2 = prepare.getDouble(columnIndexOrThrow4);
                Long valueOf = prepare.isNull(columnIndexOrThrow5) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow5));
                String text2 = prepare.getText(columnIndexOrThrow6);
                String text3 = prepare.getText(columnIndexOrThrow7);
                String text4 = prepare.getText(columnIndexOrThrow8);
                String text5 = prepare.getText(columnIndexOrThrow9);
                if (((int) prepare.getLong(columnIndexOrThrow10)) == 0) {
                    z = false;
                }
                savingsGoalEntity = new SavingsGoalEntity(j2, text, d, d2, valueOf, text2, text3, text4, text5, z, prepare.getLong(columnIndexOrThrow11));
            }
            return savingsGoalEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertGoal$lambda$0(SavingsGoalDao_Impl savingsGoalDao_Impl, SavingsGoalEntity savingsGoalEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return savingsGoalDao_Impl.__insertAdapterOfSavingsGoalEntity.insertAndReturnId(sQLiteConnection, savingsGoalEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertGoals$lambda$1(SavingsGoalDao_Impl savingsGoalDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        savingsGoalDao_Impl.__insertAdapterOfSavingsGoalEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateGoal$lambda$3(SavingsGoalDao_Impl savingsGoalDao_Impl, SavingsGoalEntity savingsGoalEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        savingsGoalDao_Impl.__updateAdapterOfSavingsGoalEntity.handle(sQLiteConnection, savingsGoalEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateGoalSavings$lambda$9(String str, double d, boolean z, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo8bindDouble(1, d);
            prepare.mo9bindLong(2, z ? 1L : 0L);
            prepare.mo9bindLong(3, j);
            prepare.step();
            prepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            prepare.close();
            throw th;
        }
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object clearAllGoals(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM savings_goals";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda3
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.clearAllGoals$lambda$8(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object deleteGoal(final SavingsGoalEntity savingsGoalEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, savingsGoalEntity) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda7
            public final SavingsGoalDao_Impl f$0;
            public final SavingsGoalEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = savingsGoalEntity;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.deleteGoal$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object deleteGoalById(final long j, Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM savings_goals WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, j) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda6
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.deleteGoalById$lambda$7(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Flow<List<SavingsGoalEntity>> getAllGoals() {
        final String str = "SELECT * FROM savings_goals ORDER BY isCompleted ASC, targetDate ASC, createdAt DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"savings_goals"}, new Function1(str) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda2
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.getAllGoals$lambda$4(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object getAllGoalsDirect(Continuation<? super List<SavingsGoalEntity>> continuation) {
        final String str = "SELECT * FROM savings_goals ORDER BY isCompleted ASC, targetDate ASC, createdAt DESC";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda8
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.getAllGoalsDirect$lambda$5(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object getGoalById(final long j, Continuation<? super SavingsGoalEntity> continuation) {
        final String str = "SELECT * FROM savings_goals WHERE id = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda0
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.getGoalById$lambda$6(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object insertGoal(final SavingsGoalEntity savingsGoalEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, savingsGoalEntity) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda9
            public final SavingsGoalDao_Impl f$0;
            public final SavingsGoalEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = savingsGoalEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(SavingsGoalDao_Impl.insertGoal$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object insertGoals(final List<SavingsGoalEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda1
            public final SavingsGoalDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.insertGoals$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object updateGoal(final SavingsGoalEntity savingsGoalEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, savingsGoalEntity) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda4
            public final SavingsGoalDao_Impl f$0;
            public final SavingsGoalEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = savingsGoalEntity;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.updateGoal$lambda$3(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.SavingsGoalDao
    public Object updateGoalSavings(final long j, final double d, final boolean z, Continuation<? super Unit> continuation) {
        final String str = "UPDATE savings_goals SET savedAmount = ?, isCompleted = ? WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, d, z, j) { // from class: com.example.data.local.SavingsGoalDao_Impl$$ExternalSyntheticLambda5
            public final String f$0;
            public final double f$1;
            public final boolean f$2;
            public final long f$3;

            {
                this.f$0 = str;
                this.f$1 = d;
                this.f$2 = z;
                this.f$3 = j;
            }

            public final Object invoke(Object obj) {
                return SavingsGoalDao_Impl.updateGoalSavings$lambda$9(this.f$0, this.f$1, this.f$2, this.f$3, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }
}
