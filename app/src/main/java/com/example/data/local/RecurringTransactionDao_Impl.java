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

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u001d\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001eJ\u0016\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\"\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aJ\u001e\u0010#\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\r2\u0006\u0010$\u001a\u00020%H\u0096@¢\u0006\u0002\u0010&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/example/data/local/RecurringTransactionDao_Impl;", "Lcom/example/data/local/RecurringTransactionDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfRecurringTransactionEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/RecurringTransactionEntity;", "__deleteAdapterOfRecurringTransactionEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfRecurringTransactionEntity", "insertRecurring", "", "item", "(Lcom/example/data/local/RecurringTransactionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAllRecurring", "", "items", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteRecurring", "updateRecurring", "getAllRecurring", "Lkotlinx/coroutines/flow/Flow;", "getAllRecurringDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveRecurring", "getDueRecurringList", "currentTime", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringById", "id", "deleteRecurringById", "clearAllRecurring", "setRecurringActive", "isActive", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class RecurringTransactionDao_Impl implements RecurringTransactionDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<RecurringTransactionEntity> __deleteAdapterOfRecurringTransactionEntity;
    private final EntityInsertAdapter<RecurringTransactionEntity> __insertAdapterOfRecurringTransactionEntity;
    private final EntityDeleteOrUpdateAdapter<RecurringTransactionEntity> __updateAdapterOfRecurringTransactionEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/RecurringTransactionDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public RecurringTransactionDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfRecurringTransactionEntity = new EntityInsertAdapter<RecurringTransactionEntity>() { // from class: com.example.data.local.RecurringTransactionDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, RecurringTransactionEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getTitle());
                statement.mo8bindDouble(3, entity.getAmount());
                statement.mo11bindText(4, entity.getType());
                statement.mo9bindLong(5, entity.getCategoryId());
                statement.mo11bindText(6, entity.getCategoryName());
                statement.mo9bindLong(7, entity.getAccountId());
                statement.mo11bindText(8, entity.getAccountName());
                statement.mo11bindText(9, entity.getFrequency());
                statement.mo9bindLong(10, entity.getIntervalDays());
                statement.mo9bindLong(11, entity.getDayOfMonth());
                statement.mo9bindLong(12, entity.getStartDate());
                statement.mo9bindLong(13, entity.getNextDueDate());
                Long lastProcessedDate = entity.getLastProcessedDate();
                if (lastProcessedDate == null) {
                    statement.mo10bindNull(14);
                } else {
                    statement.mo9bindLong(14, lastProcessedDate.longValue());
                }
                statement.mo9bindLong(15, entity.getAutoDeduct() ? 1L : 0L);
                statement.mo9bindLong(16, entity.isActive() ? 1L : 0L);
                statement.mo11bindText(17, entity.getNote());
                statement.mo9bindLong(18, entity.getTotalOccurrencesProcessed());
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `recurring_transactions` (`id`,`title`,`amount`,`type`,`categoryId`,`categoryName`,`accountId`,`accountName`,`frequency`,`intervalDays`,`dayOfMonth`,`startDate`,`nextDueDate`,`lastProcessedDate`,`autoDeduct`,`isActive`,`note`,`totalOccurrencesProcessed`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfRecurringTransactionEntity = new EntityDeleteOrUpdateAdapter<RecurringTransactionEntity>() { // from class: com.example.data.local.RecurringTransactionDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, RecurringTransactionEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `recurring_transactions` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfRecurringTransactionEntity = new EntityDeleteOrUpdateAdapter<RecurringTransactionEntity>() { // from class: com.example.data.local.RecurringTransactionDao_Impl.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, RecurringTransactionEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getTitle());
                statement.mo8bindDouble(3, entity.getAmount());
                statement.mo11bindText(4, entity.getType());
                statement.mo9bindLong(5, entity.getCategoryId());
                statement.mo11bindText(6, entity.getCategoryName());
                statement.mo9bindLong(7, entity.getAccountId());
                statement.mo11bindText(8, entity.getAccountName());
                statement.mo11bindText(9, entity.getFrequency());
                statement.mo9bindLong(10, entity.getIntervalDays());
                statement.mo9bindLong(11, entity.getDayOfMonth());
                statement.mo9bindLong(12, entity.getStartDate());
                statement.mo9bindLong(13, entity.getNextDueDate());
                Long lastProcessedDate = entity.getLastProcessedDate();
                if (lastProcessedDate == null) {
                    statement.mo10bindNull(14);
                } else {
                    statement.mo9bindLong(14, lastProcessedDate.longValue());
                }
                statement.mo9bindLong(15, entity.getAutoDeduct() ? 1L : 0L);
                statement.mo9bindLong(16, entity.isActive() ? 1L : 0L);
                statement.mo11bindText(17, entity.getNote());
                statement.mo9bindLong(18, entity.getTotalOccurrencesProcessed());
                statement.mo9bindLong(19, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `recurring_transactions` SET `id` = ?,`title` = ?,`amount` = ?,`type` = ?,`categoryId` = ?,`categoryName` = ?,`accountId` = ?,`accountName` = ?,`frequency` = ?,`intervalDays` = ?,`dayOfMonth` = ?,`startDate` = ?,`nextDueDate` = ?,`lastProcessedDate` = ?,`autoDeduct` = ?,`isActive` = ?,`note` = ?,`totalOccurrencesProcessed` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllRecurring$lambda$10(String str, SQLiteConnection sQLiteConnection) {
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
    public static final Unit deleteRecurring$lambda$2(RecurringTransactionDao_Impl recurringTransactionDao_Impl, RecurringTransactionEntity recurringTransactionEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        recurringTransactionDao_Impl.__deleteAdapterOfRecurringTransactionEntity.handle(sQLiteConnection, recurringTransactionEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit deleteRecurringById$lambda$9(String str, long j, SQLiteConnection sQLiteConnection) {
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
    public static final List getActiveRecurring$lambda$6(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "frequency");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "intervalDays");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dayOfMonth");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "startDate");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nextDueDate");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "lastProcessedDate");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "autoDeduct");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isActive");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "totalOccurrencesProcessed");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                double d = prepare.getDouble(columnIndexOrThrow3);
                String text2 = prepare.getText(columnIndexOrThrow4);
                long j2 = prepare.getLong(columnIndexOrThrow5);
                String text3 = prepare.getText(columnIndexOrThrow6);
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                int i3 = columnIndexOrThrow5;
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow4;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow6;
                int i8 = columnIndexOrThrow17;
                int i9 = columnIndexOrThrow18;
                arrayList.add(new RecurringTransactionEntity(j, text, d, text2, j2, text3, prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), (int) prepare.getLong(columnIndexOrThrow10), (int) prepare.getLong(columnIndexOrThrow11), prepare.getLong(columnIndexOrThrow12), prepare.getLong(columnIndexOrThrow13), prepare.isNull(columnIndexOrThrow14) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow14)), ((int) prepare.getLong(i4)) != 0, ((int) prepare.getLong(i6)) != 0, prepare.getText(i8), (int) prepare.getLong(i9)));
                columnIndexOrThrow18 = i9;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow6 = i7;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow5 = i3;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllRecurring$lambda$4(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "frequency");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "intervalDays");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dayOfMonth");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "startDate");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nextDueDate");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "lastProcessedDate");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "autoDeduct");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isActive");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "totalOccurrencesProcessed");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                double d = prepare.getDouble(columnIndexOrThrow3);
                String text2 = prepare.getText(columnIndexOrThrow4);
                long j2 = prepare.getLong(columnIndexOrThrow5);
                String text3 = prepare.getText(columnIndexOrThrow6);
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                int i3 = columnIndexOrThrow5;
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow4;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow6;
                int i8 = columnIndexOrThrow17;
                int i9 = columnIndexOrThrow18;
                arrayList.add(new RecurringTransactionEntity(j, text, d, text2, j2, text3, prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), (int) prepare.getLong(columnIndexOrThrow10), (int) prepare.getLong(columnIndexOrThrow11), prepare.getLong(columnIndexOrThrow12), prepare.getLong(columnIndexOrThrow13), prepare.isNull(columnIndexOrThrow14) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow14)), ((int) prepare.getLong(i4)) != 0, ((int) prepare.getLong(i6)) != 0, prepare.getText(i8), (int) prepare.getLong(i9)));
                columnIndexOrThrow18 = i9;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow6 = i7;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow5 = i3;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllRecurringDirect$lambda$5(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "frequency");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "intervalDays");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dayOfMonth");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "startDate");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nextDueDate");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "lastProcessedDate");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "autoDeduct");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isActive");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "totalOccurrencesProcessed");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                double d = prepare.getDouble(columnIndexOrThrow3);
                String text2 = prepare.getText(columnIndexOrThrow4);
                long j2 = prepare.getLong(columnIndexOrThrow5);
                String text3 = prepare.getText(columnIndexOrThrow6);
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                int i3 = columnIndexOrThrow5;
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow4;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow6;
                int i8 = columnIndexOrThrow17;
                int i9 = columnIndexOrThrow18;
                arrayList.add(new RecurringTransactionEntity(j, text, d, text2, j2, text3, prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), (int) prepare.getLong(columnIndexOrThrow10), (int) prepare.getLong(columnIndexOrThrow11), prepare.getLong(columnIndexOrThrow12), prepare.getLong(columnIndexOrThrow13), prepare.isNull(columnIndexOrThrow14) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow14)), ((int) prepare.getLong(i4)) != 0, ((int) prepare.getLong(i6)) != 0, prepare.getText(i8), (int) prepare.getLong(i9)));
                columnIndexOrThrow18 = i9;
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
                columnIndexOrThrow6 = i7;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow4 = i5;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow5 = i3;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getDueRecurringList$lambda$7(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "frequency");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "intervalDays");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dayOfMonth");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "startDate");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nextDueDate");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "lastProcessedDate");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "autoDeduct");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isActive");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "totalOccurrencesProcessed");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                long j2 = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                double d = prepare.getDouble(columnIndexOrThrow3);
                String text2 = prepare.getText(columnIndexOrThrow4);
                long j3 = prepare.getLong(columnIndexOrThrow5);
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                int i3 = columnIndexOrThrow4;
                int i4 = columnIndexOrThrow15;
                int i5 = columnIndexOrThrow3;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow5;
                int i8 = columnIndexOrThrow17;
                int i9 = columnIndexOrThrow18;
                arrayList.add(new RecurringTransactionEntity(j2, text, d, text2, j3, prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), (int) prepare.getLong(columnIndexOrThrow10), (int) prepare.getLong(columnIndexOrThrow11), prepare.getLong(columnIndexOrThrow12), prepare.getLong(columnIndexOrThrow13), prepare.isNull(columnIndexOrThrow14) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow14)), ((int) prepare.getLong(i4)) != 0, ((int) prepare.getLong(i6)) != 0, prepare.getText(i8), (int) prepare.getLong(i9)));
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow15 = i4;
                columnIndexOrThrow18 = i9;
                columnIndexOrThrow5 = i7;
                columnIndexOrThrow16 = i6;
                columnIndexOrThrow17 = i8;
                columnIndexOrThrow = i;
                columnIndexOrThrow2 = i2;
                columnIndexOrThrow4 = i3;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final RecurringTransactionEntity getRecurringById$lambda$8(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "frequency");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "intervalDays");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "dayOfMonth");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "startDate");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nextDueDate");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "lastProcessedDate");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "autoDeduct");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isActive");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "totalOccurrencesProcessed");
            RecurringTransactionEntity recurringTransactionEntity = null;
            if (prepare.step()) {
                recurringTransactionEntity = new RecurringTransactionEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getLong(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.getText(columnIndexOrThrow9), (int) prepare.getLong(columnIndexOrThrow10), (int) prepare.getLong(columnIndexOrThrow11), prepare.getLong(columnIndexOrThrow12), prepare.getLong(columnIndexOrThrow13), prepare.isNull(columnIndexOrThrow14) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow14)), ((int) prepare.getLong(columnIndexOrThrow15)) != 0, ((int) prepare.getLong(columnIndexOrThrow16)) != 0, prepare.getText(columnIndexOrThrow17), (int) prepare.getLong(columnIndexOrThrow18));
            }
            return recurringTransactionEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertAllRecurring$lambda$1(RecurringTransactionDao_Impl recurringTransactionDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        recurringTransactionDao_Impl.__insertAdapterOfRecurringTransactionEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertRecurring$lambda$0(RecurringTransactionDao_Impl recurringTransactionDao_Impl, RecurringTransactionEntity recurringTransactionEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return recurringTransactionDao_Impl.__insertAdapterOfRecurringTransactionEntity.insertAndReturnId(sQLiteConnection, recurringTransactionEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit setRecurringActive$lambda$11(String str, boolean z, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, z ? 1L : 0L);
            prepare.mo9bindLong(2, j);
            prepare.step();
            prepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            prepare.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateRecurring$lambda$3(RecurringTransactionDao_Impl recurringTransactionDao_Impl, RecurringTransactionEntity recurringTransactionEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        recurringTransactionDao_Impl.__updateAdapterOfRecurringTransactionEntity.handle(sQLiteConnection, recurringTransactionEntity);
        return Unit.INSTANCE;
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object clearAllRecurring(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM recurring_transactions";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda7
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.clearAllRecurring$lambda$10(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object deleteRecurring(final RecurringTransactionEntity recurringTransactionEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, recurringTransactionEntity) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda6
            public final RecurringTransactionDao_Impl f$0;
            public final RecurringTransactionEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = recurringTransactionEntity;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.deleteRecurring$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object deleteRecurringById(final long j, Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM recurring_transactions WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, j) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda11
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.deleteRecurringById$lambda$9(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Flow<List<RecurringTransactionEntity>> getActiveRecurring() {
        final String str = "SELECT * FROM recurring_transactions WHERE isActive = 1 ORDER BY nextDueDate ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"recurring_transactions"}, new Function1(str) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda4
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.getActiveRecurring$lambda$6(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Flow<List<RecurringTransactionEntity>> getAllRecurring() {
        final String str = "SELECT * FROM recurring_transactions ORDER BY isActive DESC, nextDueDate ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"recurring_transactions"}, new Function1(str) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda5
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.getAllRecurring$lambda$4(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object getAllRecurringDirect(Continuation<? super List<RecurringTransactionEntity>> continuation) {
        final String str = "SELECT * FROM recurring_transactions ORDER BY isActive DESC, nextDueDate ASC";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda1
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.getAllRecurringDirect$lambda$5(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object getDueRecurringList(final long j, Continuation<? super List<RecurringTransactionEntity>> continuation) {
        final String str = "SELECT * FROM recurring_transactions WHERE isActive = 1 AND nextDueDate <= ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda3
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.getDueRecurringList$lambda$7(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object getRecurringById(final long j, Continuation<? super RecurringTransactionEntity> continuation) {
        final String str = "SELECT * FROM recurring_transactions WHERE id = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda0
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.getRecurringById$lambda$8(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object insertAllRecurring(final List<RecurringTransactionEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda2
            public final RecurringTransactionDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.insertAllRecurring$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object insertRecurring(final RecurringTransactionEntity recurringTransactionEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, recurringTransactionEntity) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda8
            public final RecurringTransactionDao_Impl f$0;
            public final RecurringTransactionEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = recurringTransactionEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(RecurringTransactionDao_Impl.insertRecurring$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object setRecurringActive(final long j, final boolean z, Continuation<? super Unit> continuation) {
        final String str = "UPDATE recurring_transactions SET isActive = ? WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, z, j) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda10
            public final String f$0;
            public final boolean f$1;
            public final long f$2;

            {
                this.f$0 = str;
                this.f$1 = z;
                this.f$2 = j;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.setRecurringActive$lambda$11(this.f$0, this.f$1, this.f$2, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.RecurringTransactionDao
    public Object updateRecurring(final RecurringTransactionEntity recurringTransactionEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, recurringTransactionEntity) { // from class: com.example.data.local.RecurringTransactionDao_Impl$$ExternalSyntheticLambda9
            public final RecurringTransactionDao_Impl f$0;
            public final RecurringTransactionEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = recurringTransactionEntity;
            }

            public final Object invoke(Object obj) {
                return RecurringTransactionDao_Impl.updateRecurring$lambda$3(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }
}
