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

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aJ&\u0010\"\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'J(\u0010(\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010)\u001a\u00020&2\b\u0010*\u001a\u0004\u0018\u00010\rH\u0096@¢\u0006\u0002\u0010+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/example/data/local/DebtDao_Impl;", "Lcom/example/data/local/DebtDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfDebtEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/DebtEntity;", "__deleteAdapterOfDebtEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfDebtEntity", "insertDebt", "", "debt", "(Lcom/example/data/local/DebtEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDebts", "", "debts", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDebt", "updateDebt", "getAllDebts", "Lkotlinx/coroutines/flow/Flow;", "getAllDebtsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDebtsByType", "type", "", "getDebtById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllDebts", "updateDebtSettlement", "remaining", "", "isSettled", "", "(JDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDebtReminder", "hasReminder", "reminderTime", "(JZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class DebtDao_Impl implements DebtDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<DebtEntity> __deleteAdapterOfDebtEntity;
    private final EntityInsertAdapter<DebtEntity> __insertAdapterOfDebtEntity;
    private final EntityDeleteOrUpdateAdapter<DebtEntity> __updateAdapterOfDebtEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/DebtDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public DebtDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfDebtEntity = new EntityInsertAdapter<DebtEntity>() { // from class: com.example.data.local.DebtDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, DebtEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getPersonName());
                statement.mo11bindText(3, entity.getPhone());
                statement.mo8bindDouble(4, entity.getAmount());
                statement.mo8bindDouble(5, entity.getRemainingAmount());
                statement.mo11bindText(6, entity.getType());
                Long dueDate = entity.getDueDate();
                if (dueDate == null) {
                    statement.mo10bindNull(7);
                } else {
                    statement.mo9bindLong(7, dueDate.longValue());
                }
                statement.mo9bindLong(8, entity.getTimestamp());
                statement.mo11bindText(9, entity.getNotes());
                statement.mo9bindLong(10, entity.isSettled() ? 1L : 0L);
                statement.mo9bindLong(11, entity.getHasReminder() ? 1L : 0L);
                Long reminderTimeMillis = entity.getReminderTimeMillis();
                if (reminderTimeMillis == null) {
                    statement.mo10bindNull(12);
                } else {
                    statement.mo9bindLong(12, reminderTimeMillis.longValue());
                }
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `debts` (`id`,`personName`,`phone`,`amount`,`remainingAmount`,`type`,`dueDate`,`timestamp`,`notes`,`isSettled`,`hasReminder`,`reminderTimeMillis`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfDebtEntity = new EntityDeleteOrUpdateAdapter<DebtEntity>() { // from class: com.example.data.local.DebtDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, DebtEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `debts` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfDebtEntity = new EntityDeleteOrUpdateAdapter<DebtEntity>() { // from class: com.example.data.local.DebtDao_Impl.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, DebtEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getPersonName());
                statement.mo11bindText(3, entity.getPhone());
                statement.mo8bindDouble(4, entity.getAmount());
                statement.mo8bindDouble(5, entity.getRemainingAmount());
                statement.mo11bindText(6, entity.getType());
                Long dueDate = entity.getDueDate();
                if (dueDate == null) {
                    statement.mo10bindNull(7);
                } else {
                    statement.mo9bindLong(7, dueDate.longValue());
                }
                statement.mo9bindLong(8, entity.getTimestamp());
                statement.mo11bindText(9, entity.getNotes());
                statement.mo9bindLong(10, entity.isSettled() ? 1L : 0L);
                statement.mo9bindLong(11, entity.getHasReminder() ? 1L : 0L);
                Long reminderTimeMillis = entity.getReminderTimeMillis();
                if (reminderTimeMillis == null) {
                    statement.mo10bindNull(12);
                } else {
                    statement.mo9bindLong(12, reminderTimeMillis.longValue());
                }
                statement.mo9bindLong(13, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `debts` SET `id` = ?,`personName` = ?,`phone` = ?,`amount` = ?,`remainingAmount` = ?,`type` = ?,`dueDate` = ?,`timestamp` = ?,`notes` = ?,`isSettled` = ?,`hasReminder` = ?,`reminderTimeMillis` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllDebts$lambda$8(String str, SQLiteConnection sQLiteConnection) {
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
    public static final Unit deleteDebt$lambda$2(DebtDao_Impl debtDao_Impl, DebtEntity debtEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        debtDao_Impl.__deleteAdapterOfDebtEntity.handle(sQLiteConnection, debtEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllDebts$lambda$4(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "personName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "phone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "remainingAmount");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isSettled");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "hasReminder");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "reminderTimeMillis");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                int i3 = columnIndexOrThrow4;
                arrayList.add(new DebtEntity(j, text, prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getDouble(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow7)), prepare.getLong(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), ((int) prepare.getLong(columnIndexOrThrow10)) != 0, ((int) prepare.getLong(columnIndexOrThrow11)) != 0, prepare.isNull(columnIndexOrThrow12) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow12))));
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow4 = i3;
                columnIndexOrThrow2 = i;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllDebtsDirect$lambda$5(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "personName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "phone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "remainingAmount");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isSettled");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "hasReminder");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "reminderTimeMillis");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                int i3 = columnIndexOrThrow4;
                arrayList.add(new DebtEntity(j, text, prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getDouble(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow7)), prepare.getLong(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), ((int) prepare.getLong(columnIndexOrThrow10)) != 0, ((int) prepare.getLong(columnIndexOrThrow11)) != 0, prepare.isNull(columnIndexOrThrow12) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow12))));
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow4 = i3;
                columnIndexOrThrow2 = i;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final DebtEntity getDebtById$lambda$7(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "personName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "phone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "remainingAmount");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isSettled");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "hasReminder");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "reminderTimeMillis");
            DebtEntity debtEntity = null;
            if (prepare.step()) {
                debtEntity = new DebtEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getDouble(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow7)), prepare.getLong(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), ((int) prepare.getLong(columnIndexOrThrow10)) != 0, ((int) prepare.getLong(columnIndexOrThrow11)) != 0, prepare.isNull(columnIndexOrThrow12) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow12)));
            }
            return debtEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getDebtsByType$lambda$6(String str, String str2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo11bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "personName");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "phone");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "remainingAmount");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dueDate");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "notes");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isSettled");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "hasReminder");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "reminderTimeMillis");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow3;
                arrayList.add(new DebtEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getDouble(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.isNull(columnIndexOrThrow7) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow7)), prepare.getLong(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), ((int) prepare.getLong(columnIndexOrThrow10)) != 0, ((int) prepare.getLong(columnIndexOrThrow11)) != 0, prepare.isNull(columnIndexOrThrow12) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow12))));
                columnIndexOrThrow = i;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow3 = i3;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertDebt$lambda$0(DebtDao_Impl debtDao_Impl, DebtEntity debtEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return debtDao_Impl.__insertAdapterOfDebtEntity.insertAndReturnId(sQLiteConnection, debtEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertDebts$lambda$1(DebtDao_Impl debtDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        debtDao_Impl.__insertAdapterOfDebtEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateDebt$lambda$3(DebtDao_Impl debtDao_Impl, DebtEntity debtEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        debtDao_Impl.__updateAdapterOfDebtEntity.handle(sQLiteConnection, debtEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateDebtReminder$lambda$10(String str, boolean z, Long l, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, z ? 1L : 0L);
            if (l == null) {
                prepare.mo10bindNull(2);
            } else {
                prepare.mo9bindLong(2, l.longValue());
            }
            prepare.mo9bindLong(3, j);
            prepare.step();
            prepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            prepare.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateDebtSettlement$lambda$9(String str, double d, boolean z, long j, SQLiteConnection sQLiteConnection) {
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

    @Override // com.example.data.local.DebtDao
    public Object clearAllDebts(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM debts";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda1
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.clearAllDebts$lambda$8(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.DebtDao
    public Object deleteDebt(final DebtEntity debtEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, debtEntity) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda2
            public final DebtDao_Impl f$0;
            public final DebtEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = debtEntity;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.deleteDebt$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.DebtDao
    public Flow<List<DebtEntity>> getAllDebts() {
        final String str = "SELECT * FROM debts ORDER BY isSettled ASC, dueDate ASC, timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"debts"}, new Function1(str) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda8
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.getAllDebts$lambda$4(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.DebtDao
    public Object getAllDebtsDirect(Continuation<? super List<DebtEntity>> continuation) {
        final String str = "SELECT * FROM debts ORDER BY isSettled ASC, dueDate ASC, timestamp DESC";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda6
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.getAllDebtsDirect$lambda$5(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.DebtDao
    public Object getDebtById(final long j, Continuation<? super DebtEntity> continuation) {
        final String str = "SELECT * FROM debts WHERE id = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda3
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.getDebtById$lambda$7(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.DebtDao
    public Flow<List<DebtEntity>> getDebtsByType(final String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final String str = "SELECT * FROM debts WHERE type = ? ORDER BY isSettled ASC, dueDate ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"debts"}, new Function1(str, type) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda5
            public final String f$0;
            public final String f$1;

            {
                this.f$0 = str;
                this.f$1 = type;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.getDebtsByType$lambda$6(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.DebtDao
    public Object insertDebt(final DebtEntity debtEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, debtEntity) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda0
            public final DebtDao_Impl f$0;
            public final DebtEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = debtEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(DebtDao_Impl.insertDebt$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    @Override // com.example.data.local.DebtDao
    public Object insertDebts(final List<DebtEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda4
            public final DebtDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.insertDebts$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.DebtDao
    public Object updateDebt(final DebtEntity debtEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, debtEntity) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda9
            public final DebtDao_Impl f$0;
            public final DebtEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = debtEntity;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.updateDebt$lambda$3(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.DebtDao
    public Object updateDebtReminder(final long j, final boolean z, final Long l, Continuation<? super Unit> continuation) {
        final String str = "UPDATE debts SET hasReminder = ?, reminderTimeMillis = ? WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, z, l, j) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda10
            public final String f$0;
            public final boolean f$1;
            public final Long f$2;
            public final long f$3;

            {
                this.f$0 = str;
                this.f$1 = z;
                this.f$2 = l;
                this.f$3 = j;
            }

            public final Object invoke(Object obj) {
                return DebtDao_Impl.updateDebtReminder$lambda$10(this.f$0, this.f$1, this.f$2, this.f$3, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.DebtDao
    public Object updateDebtSettlement(final long j, final double d, final boolean z, Continuation<? super Unit> continuation) {
        final String str = "UPDATE debts SET remainingAmount = ?, isSettled = ? WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, d, z, j) { // from class: com.example.data.local.DebtDao_Impl$$ExternalSyntheticLambda7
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
                return DebtDao_Impl.updateDebtSettlement$lambda$9(this.f$0, this.f$1, this.f$2, this.f$3, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }
}
