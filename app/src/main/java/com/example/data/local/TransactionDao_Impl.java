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

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00182\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0016J\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00182\u0006\u0010\u001f\u001a\u00020\rH\u0016J\u001c\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u00182\u0006\u0010!\u001a\u00020\rH\u0016J\u0018\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010$J\u0016\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010$J\u000e\u0010&\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/example/data/local/TransactionDao_Impl;", "Lcom/example/data/local/TransactionDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfTransactionEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/TransactionEntity;", "__deleteAdapterOfTransactionEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfTransactionEntity", "insertTransaction", "", "transaction", "(Lcom/example/data/local/TransactionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertTransactions", "", "transactions", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTransaction", "updateTransaction", "getAllTransactions", "Lkotlinx/coroutines/flow/Flow;", "getAllTransactionsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionsByDateRange", "startTime", "endTime", "getTransactionsByAccount", "accountId", "getTransactionsByCategory", "categoryId", "getTransactionById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteTransactionById", "clearAllTransactions", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TransactionDao_Impl implements TransactionDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<TransactionEntity> __deleteAdapterOfTransactionEntity;
    private final EntityInsertAdapter<TransactionEntity> __insertAdapterOfTransactionEntity;
    private final EntityDeleteOrUpdateAdapter<TransactionEntity> __updateAdapterOfTransactionEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/TransactionDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public TransactionDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfTransactionEntity = new EntityInsertAdapter<TransactionEntity>() { // from class: com.example.data.local.TransactionDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, TransactionEntity entity) {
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
                Long toAccountId = entity.getToAccountId();
                if (toAccountId == null) {
                    statement.mo10bindNull(9);
                } else {
                    statement.mo9bindLong(9, toAccountId.longValue());
                }
                String toAccountName = entity.getToAccountName();
                if (toAccountName == null) {
                    statement.mo10bindNull(10);
                } else {
                    statement.mo11bindText(10, toAccountName);
                }
                statement.mo9bindLong(11, entity.getTimestamp());
                statement.mo11bindText(12, entity.getNote());
                statement.mo9bindLong(13, entity.isAiGenerated() ? 1L : 0L);
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `transactions` (`id`,`title`,`amount`,`type`,`categoryId`,`categoryName`,`accountId`,`accountName`,`toAccountId`,`toAccountName`,`timestamp`,`note`,`isAiGenerated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfTransactionEntity = new EntityDeleteOrUpdateAdapter<TransactionEntity>() { // from class: com.example.data.local.TransactionDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, TransactionEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `transactions` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfTransactionEntity = new EntityDeleteOrUpdateAdapter<TransactionEntity>() { // from class: com.example.data.local.TransactionDao_Impl.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, TransactionEntity entity) {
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
                Long toAccountId = entity.getToAccountId();
                if (toAccountId == null) {
                    statement.mo10bindNull(9);
                } else {
                    statement.mo9bindLong(9, toAccountId.longValue());
                }
                String toAccountName = entity.getToAccountName();
                if (toAccountName == null) {
                    statement.mo10bindNull(10);
                } else {
                    statement.mo11bindText(10, toAccountName);
                }
                statement.mo9bindLong(11, entity.getTimestamp());
                statement.mo11bindText(12, entity.getNote());
                statement.mo9bindLong(13, entity.isAiGenerated() ? 1L : 0L);
                statement.mo9bindLong(14, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `transactions` SET `id` = ?,`title` = ?,`amount` = ?,`type` = ?,`categoryId` = ?,`categoryName` = ?,`accountId` = ?,`accountName` = ?,`toAccountId` = ?,`toAccountName` = ?,`timestamp` = ?,`note` = ?,`isAiGenerated` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllTransactions$lambda$11(String str, SQLiteConnection sQLiteConnection) {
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
    public static final Unit deleteTransaction$lambda$2(TransactionDao_Impl transactionDao_Impl, TransactionEntity transactionEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        transactionDao_Impl.__deleteAdapterOfTransactionEntity.handle(sQLiteConnection, transactionEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit deleteTransactionById$lambda$10(String str, long j, SQLiteConnection sQLiteConnection) {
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
    public static final List getAllTransactions$lambda$4(String str, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountId");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isAiGenerated");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                arrayList.add(new TransactionEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getLong(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow9)), prepare.isNull(columnIndexOrThrow10) ? null : prepare.getText(columnIndexOrThrow10), prepare.getLong(columnIndexOrThrow11), prepare.getText(columnIndexOrThrow12), ((int) prepare.getLong(columnIndexOrThrow13)) != 0));
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllTransactionsDirect$lambda$5(String str, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountId");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isAiGenerated");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                int i = columnIndexOrThrow2;
                int i2 = columnIndexOrThrow3;
                arrayList.add(new TransactionEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getLong(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow9)), prepare.isNull(columnIndexOrThrow10) ? null : prepare.getText(columnIndexOrThrow10), prepare.getLong(columnIndexOrThrow11), prepare.getText(columnIndexOrThrow12), ((int) prepare.getLong(columnIndexOrThrow13)) != 0));
                columnIndexOrThrow2 = i;
                columnIndexOrThrow3 = i2;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final TransactionEntity getTransactionById$lambda$9(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        boolean z = true;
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountId");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isAiGenerated");
            TransactionEntity transactionEntity = null;
            if (prepare.step()) {
                long j2 = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                double d = prepare.getDouble(columnIndexOrThrow3);
                String text2 = prepare.getText(columnIndexOrThrow4);
                long j3 = prepare.getLong(columnIndexOrThrow5);
                String text3 = prepare.getText(columnIndexOrThrow6);
                long j4 = prepare.getLong(columnIndexOrThrow7);
                String text4 = prepare.getText(columnIndexOrThrow8);
                Long valueOf = prepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow9));
                String text5 = prepare.isNull(columnIndexOrThrow10) ? null : prepare.getText(columnIndexOrThrow10);
                long j5 = prepare.getLong(columnIndexOrThrow11);
                String text6 = prepare.getText(columnIndexOrThrow12);
                if (((int) prepare.getLong(columnIndexOrThrow13)) == 0) {
                    z = false;
                }
                transactionEntity = new TransactionEntity(j2, text, d, text2, j3, text3, j4, text4, valueOf, text5, j5, text6, z);
            }
            return transactionEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getTransactionsByAccount$lambda$7(String str, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            prepare.mo9bindLong(2, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountId");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isAiGenerated");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                int i = columnIndexOrThrow3;
                arrayList.add(new TransactionEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getLong(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow9)), prepare.isNull(columnIndexOrThrow10) ? null : prepare.getText(columnIndexOrThrow10), prepare.getLong(columnIndexOrThrow11), prepare.getText(columnIndexOrThrow12), ((int) prepare.getLong(columnIndexOrThrow13)) != 0));
                columnIndexOrThrow3 = i;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getTransactionsByCategory$lambda$8(String str, long j, SQLiteConnection sQLiteConnection) {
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
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountId");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isAiGenerated");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                arrayList.add(new TransactionEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getLong(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow9)), prepare.isNull(columnIndexOrThrow10) ? null : prepare.getText(columnIndexOrThrow10), prepare.getLong(columnIndexOrThrow11), prepare.getText(columnIndexOrThrow12), ((int) prepare.getLong(columnIndexOrThrow13)) != 0));
                columnIndexOrThrow = i;
                columnIndexOrThrow2 = i2;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getTransactionsByDateRange$lambda$6(String str, long j, long j2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo9bindLong(1, j);
            prepare.mo9bindLong(2, j2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "title");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "amount");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryId");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "categoryName");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountId");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountName");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountId");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "toAccountName");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "timestamp");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "note");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isAiGenerated");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                arrayList.add(new TransactionEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getDouble(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getLong(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), prepare.getLong(columnIndexOrThrow7), prepare.getText(columnIndexOrThrow8), prepare.isNull(columnIndexOrThrow9) ? null : Long.valueOf(prepare.getLong(columnIndexOrThrow9)), prepare.isNull(columnIndexOrThrow10) ? null : prepare.getText(columnIndexOrThrow10), prepare.getLong(columnIndexOrThrow11), prepare.getText(columnIndexOrThrow12), ((int) prepare.getLong(columnIndexOrThrow13)) != 0));
                columnIndexOrThrow = i;
                columnIndexOrThrow2 = i2;
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertTransaction$lambda$0(TransactionDao_Impl transactionDao_Impl, TransactionEntity transactionEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return transactionDao_Impl.__insertAdapterOfTransactionEntity.insertAndReturnId(sQLiteConnection, transactionEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertTransactions$lambda$1(TransactionDao_Impl transactionDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        transactionDao_Impl.__insertAdapterOfTransactionEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateTransaction$lambda$3(TransactionDao_Impl transactionDao_Impl, TransactionEntity transactionEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        transactionDao_Impl.__updateAdapterOfTransactionEntity.handle(sQLiteConnection, transactionEntity);
        return Unit.INSTANCE;
    }

    @Override // com.example.data.local.TransactionDao
    public Object clearAllTransactions(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM transactions";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda8
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.clearAllTransactions$lambda$11(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.TransactionDao
    public Object deleteTransaction(final TransactionEntity transactionEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, transactionEntity) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda4
            public final TransactionDao_Impl f$0;
            public final TransactionEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = transactionEntity;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.deleteTransaction$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.TransactionDao
    public Object deleteTransactionById(final long j, Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM transactions WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, j) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda10
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.deleteTransactionById$lambda$10(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.TransactionDao
    public Flow<List<TransactionEntity>> getAllTransactions() {
        final String str = "SELECT * FROM transactions ORDER BY timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"transactions"}, new Function1(str) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda9
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.getAllTransactions$lambda$4(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.TransactionDao
    public Object getAllTransactionsDirect(Continuation<? super List<TransactionEntity>> continuation) {
        final String str = "SELECT * FROM transactions ORDER BY timestamp DESC";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda2
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.getAllTransactionsDirect$lambda$5(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.TransactionDao
    public Object getTransactionById(final long j, Continuation<? super TransactionEntity> continuation) {
        final String str = "SELECT * FROM transactions WHERE id = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda5
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.getTransactionById$lambda$9(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.TransactionDao
    public Flow<List<TransactionEntity>> getTransactionsByAccount(final long accountId) {
        final String str = "SELECT * FROM transactions WHERE accountId = ? OR toAccountId = ? ORDER BY timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"transactions"}, new Function1(str, accountId) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda0
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = accountId;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.getTransactionsByAccount$lambda$7(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.TransactionDao
    public Flow<List<TransactionEntity>> getTransactionsByCategory(final long categoryId) {
        final String str = "SELECT * FROM transactions WHERE categoryId = ? ORDER BY timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"transactions"}, new Function1(str, categoryId) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda6
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = categoryId;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.getTransactionsByCategory$lambda$8(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.TransactionDao
    public Flow<List<TransactionEntity>> getTransactionsByDateRange(final long startTime, final long endTime) {
        final String str = "SELECT * FROM transactions WHERE timestamp >= ? AND timestamp <= ? ORDER BY timestamp DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"transactions"}, new Function1(str, startTime, endTime) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda3
            public final String f$0;
            public final long f$1;
            public final long f$2;

            {
                this.f$0 = str;
                this.f$1 = startTime;
                this.f$2 = endTime;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.getTransactionsByDateRange$lambda$6(this.f$0, this.f$1, this.f$2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.TransactionDao
    public Object insertTransaction(final TransactionEntity transactionEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, transactionEntity) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda1
            public final TransactionDao_Impl f$0;
            public final TransactionEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = transactionEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(TransactionDao_Impl.insertTransaction$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    @Override // com.example.data.local.TransactionDao
    public Object insertTransactions(final List<TransactionEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda7
            public final TransactionDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.insertTransactions$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.TransactionDao
    public Object updateTransaction(final TransactionEntity transactionEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, transactionEntity) { // from class: com.example.data.local.TransactionDao_Impl$$ExternalSyntheticLambda11
            public final TransactionDao_Impl f$0;
            public final TransactionEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = transactionEntity;
            }

            public final Object invoke(Object obj) {
                return TransactionDao_Impl.updateTransaction$lambda$3(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }
}
