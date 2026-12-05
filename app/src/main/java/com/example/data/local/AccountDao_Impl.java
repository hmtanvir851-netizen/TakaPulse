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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00130\u0018H\u0016J\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0013H\u0096@¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\rH\u0096@¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u001aJ\u001e\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020&H\u0096@¢\u0006\u0002\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/example/data/local/AccountDao_Impl;", "Lcom/example/data/local/AccountDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfAccountEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/AccountEntity;", "__deleteAdapterOfAccountEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__updateAdapterOfAccountEntity", "insertAccount", "", "account", "(Lcom/example/data/local/AccountEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAccounts", "", "accounts", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteAccount", "updateAccount", "getAllAccounts", "Lkotlinx/coroutines/flow/Flow;", "getAllAccountsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountByName", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllAccounts", "updateBalance", "accountId", "amountDelta", "", "(JDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class AccountDao_Impl implements AccountDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<AccountEntity> __deleteAdapterOfAccountEntity;
    private final EntityInsertAdapter<AccountEntity> __insertAdapterOfAccountEntity;
    private final EntityDeleteOrUpdateAdapter<AccountEntity> __updateAdapterOfAccountEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/AccountDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public AccountDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfAccountEntity = new EntityInsertAdapter<AccountEntity>() { // from class: com.example.data.local.AccountDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, AccountEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getName());
                statement.mo11bindText(3, entity.getType());
                statement.mo8bindDouble(4, entity.getBalance());
                statement.mo11bindText(5, entity.getIconName());
                statement.mo11bindText(6, entity.getColorHex());
                statement.mo9bindLong(7, entity.isDefault() ? 1L : 0L);
                statement.mo11bindText(8, entity.getAccountNumber());
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `accounts` (`id`,`name`,`type`,`balance`,`iconName`,`colorHex`,`isDefault`,`accountNumber`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfAccountEntity = new EntityDeleteOrUpdateAdapter<AccountEntity>() { // from class: com.example.data.local.AccountDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, AccountEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `accounts` WHERE `id` = ?";
            }
        };
        this.__updateAdapterOfAccountEntity = new EntityDeleteOrUpdateAdapter<AccountEntity>() { // from class: com.example.data.local.AccountDao_Impl.3
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, AccountEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getName());
                statement.mo11bindText(3, entity.getType());
                statement.mo8bindDouble(4, entity.getBalance());
                statement.mo11bindText(5, entity.getIconName());
                statement.mo11bindText(6, entity.getColorHex());
                statement.mo9bindLong(7, entity.isDefault() ? 1L : 0L);
                statement.mo11bindText(8, entity.getAccountNumber());
                statement.mo9bindLong(9, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "UPDATE OR ABORT `accounts` SET `id` = ?,`name` = ?,`type` = ?,`balance` = ?,`iconName` = ?,`colorHex` = ?,`isDefault` = ?,`accountNumber` = ? WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllAccounts$lambda$8(String str, SQLiteConnection sQLiteConnection) {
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
    public static final Unit deleteAccount$lambda$2(AccountDao_Impl accountDao_Impl, AccountEntity accountEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        accountDao_Impl.__deleteAdapterOfAccountEntity.handle(sQLiteConnection, accountEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final AccountEntity getAccountById$lambda$6(String str, long j, SQLiteConnection sQLiteConnection) {
        AccountEntity accountEntity;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        boolean z = true;
        try {
            prepare.mo9bindLong(1, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "balance");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isDefault");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountNumber");
            if (prepare.step()) {
                long j2 = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                String text2 = prepare.getText(columnIndexOrThrow3);
                double d = prepare.getDouble(columnIndexOrThrow4);
                String text3 = prepare.getText(columnIndexOrThrow5);
                String text4 = prepare.getText(columnIndexOrThrow6);
                if (((int) prepare.getLong(columnIndexOrThrow7)) == 0) {
                    z = false;
                }
                accountEntity = new AccountEntity(j2, text, text2, d, text3, text4, z, prepare.getText(columnIndexOrThrow8));
            } else {
                accountEntity = null;
            }
            return accountEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final AccountEntity getAccountByName$lambda$7(String str, String str2, SQLiteConnection sQLiteConnection) {
        AccountEntity accountEntity;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        boolean z = true;
        try {
            prepare.mo11bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "balance");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isDefault");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountNumber");
            if (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                String text2 = prepare.getText(columnIndexOrThrow3);
                double d = prepare.getDouble(columnIndexOrThrow4);
                String text3 = prepare.getText(columnIndexOrThrow5);
                String text4 = prepare.getText(columnIndexOrThrow6);
                if (((int) prepare.getLong(columnIndexOrThrow7)) == 0) {
                    z = false;
                }
                accountEntity = new AccountEntity(j, text, text2, d, text3, text4, z, prepare.getText(columnIndexOrThrow8));
            } else {
                accountEntity = null;
            }
            return accountEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllAccounts$lambda$4(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "balance");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isDefault");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountNumber");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new AccountEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), ((int) prepare.getLong(columnIndexOrThrow7)) != 0, prepare.getText(columnIndexOrThrow8)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllAccountsDirect$lambda$5(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "balance");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isDefault");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "accountNumber");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new AccountEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getDouble(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), ((int) prepare.getLong(columnIndexOrThrow7)) != 0, prepare.getText(columnIndexOrThrow8)));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertAccount$lambda$0(AccountDao_Impl accountDao_Impl, AccountEntity accountEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return accountDao_Impl.__insertAdapterOfAccountEntity.insertAndReturnId(sQLiteConnection, accountEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertAccounts$lambda$1(AccountDao_Impl accountDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        accountDao_Impl.__insertAdapterOfAccountEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateAccount$lambda$3(AccountDao_Impl accountDao_Impl, AccountEntity accountEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        accountDao_Impl.__updateAdapterOfAccountEntity.handle(sQLiteConnection, accountEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit updateBalance$lambda$9(String str, double d, long j, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo8bindDouble(1, d);
            prepare.mo9bindLong(2, j);
            prepare.step();
            prepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            prepare.close();
            throw th;
        }
    }

    @Override // com.example.data.local.AccountDao
    public Object clearAllAccounts(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM accounts";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda9
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.clearAllAccounts$lambda$8(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.AccountDao
    public Object deleteAccount(final AccountEntity accountEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, accountEntity) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda4
            public final AccountDao_Impl f$0;
            public final AccountEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = accountEntity;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.deleteAccount$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.AccountDao
    public Object getAccountById(final long j, Continuation<? super AccountEntity> continuation) {
        final String str = "SELECT * FROM accounts WHERE id = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda6
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.getAccountById$lambda$6(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.AccountDao
    public Object getAccountByName(final String str, Continuation<? super AccountEntity> continuation) {
        final String str2 = "SELECT * FROM accounts WHERE LOWER(name) = LOWER(?) LIMIT 1";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str2, str) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda8
            public final String f$0;
            public final String f$1;

            {
                this.f$0 = str2;
                this.f$1 = str;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.getAccountByName$lambda$7(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.AccountDao
    public Flow<List<AccountEntity>> getAllAccounts() {
        final String str = "SELECT * FROM accounts ORDER BY id ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"accounts"}, new Function1(str) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda5
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.getAllAccounts$lambda$4(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.AccountDao
    public Object getAllAccountsDirect(Continuation<? super List<AccountEntity>> continuation) {
        final String str = "SELECT * FROM accounts ORDER BY id ASC";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda2
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.getAllAccountsDirect$lambda$5(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.AccountDao
    public Object insertAccount(final AccountEntity accountEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, accountEntity) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda3
            public final AccountDao_Impl f$0;
            public final AccountEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = accountEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(AccountDao_Impl.insertAccount$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }

    @Override // com.example.data.local.AccountDao
    public Object insertAccounts(final List<AccountEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda0
            public final AccountDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.insertAccounts$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.AccountDao
    public Object updateAccount(final AccountEntity accountEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, accountEntity) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda7
            public final AccountDao_Impl f$0;
            public final AccountEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = accountEntity;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.updateAccount$lambda$3(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.AccountDao
    public Object updateBalance(final long j, final double d, Continuation<? super Unit> continuation) {
        final String str = "UPDATE accounts SET balance = balance + ? WHERE id = ?";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str, d, j) { // from class: com.example.data.local.AccountDao_Impl$$ExternalSyntheticLambda1
            public final String f$0;
            public final double f$1;
            public final long f$2;

            {
                this.f$0 = str;
                this.f$1 = d;
                this.f$2 = j;
            }

            public final Object invoke(Object obj) {
                return AccountDao_Impl.updateBalance$lambda$9(this.f$0, this.f$1, this.f$2, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }
}
