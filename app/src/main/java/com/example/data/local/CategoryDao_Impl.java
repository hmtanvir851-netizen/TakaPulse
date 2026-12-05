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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0096@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\u000eJ\u0014\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u0016H\u0016J\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0012H\u0096@¢\u0006\u0002\u0010\u0018J\u001c\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00120\u00162\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u0004\u0018\u00010\b2\u0006\u0010 \u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u0010H\u0096@¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/example/data/local/CategoryDao_Impl;", "Lcom/example/data/local/CategoryDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfCategoryEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/CategoryEntity;", "__deleteAdapterOfCategoryEntity", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "insertCategory", "", "category", "(Lcom/example/data/local/CategoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCategories", "", "categories", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCategory", "getAllCategories", "Lkotlinx/coroutines/flow/Flow;", "getAllCategoriesDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategoriesByType", "type", "", "getCategoryById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategoryByName", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllCategories", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class CategoryDao_Impl implements CategoryDao {
    private final RoomDatabase __db;
    private final EntityDeleteOrUpdateAdapter<CategoryEntity> __deleteAdapterOfCategoryEntity;
    private final EntityInsertAdapter<CategoryEntity> __insertAdapterOfCategoryEntity;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/CategoryDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public CategoryDao_Impl(RoomDatabase roomDatabase) {
        Intrinsics.checkNotNullParameter(roomDatabase, "__db");
        this.__db = roomDatabase;
        this.__insertAdapterOfCategoryEntity = new EntityInsertAdapter<CategoryEntity>() { // from class: com.example.data.local.CategoryDao_Impl.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, CategoryEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
                statement.mo11bindText(2, entity.getName());
                statement.mo11bindText(3, entity.getNameBn());
                statement.mo11bindText(4, entity.getType());
                statement.mo11bindText(5, entity.getIconName());
                statement.mo11bindText(6, entity.getColorHex());
                statement.mo9bindLong(7, entity.isCustom() ? 1L : 0L);
            }

            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `categories` (`id`,`name`,`nameBn`,`type`,`iconName`,`colorHex`,`isCustom`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfCategoryEntity = new EntityDeleteOrUpdateAdapter<CategoryEntity>() { // from class: com.example.data.local.CategoryDao_Impl.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public void bind(SQLiteStatement statement, CategoryEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo9bindLong(1, entity.getId());
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            protected String createQuery() {
                return "DELETE FROM `categories` WHERE `id` = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit clearAllCategories$lambda$8(String str, SQLiteConnection sQLiteConnection) {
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
    public static final Unit deleteCategory$lambda$2(CategoryDao_Impl categoryDao_Impl, CategoryEntity categoryEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        categoryDao_Impl.__deleteAdapterOfCategoryEntity.handle(sQLiteConnection, categoryEntity);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllCategories$lambda$3(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nameBn");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCustom");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new CategoryEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), ((int) prepare.getLong(columnIndexOrThrow7)) != 0));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getAllCategoriesDirect$lambda$4(String str, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nameBn");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCustom");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new CategoryEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), ((int) prepare.getLong(columnIndexOrThrow7)) != 0));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final List getCategoriesByType$lambda$5(String str, String str2, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        try {
            prepare.mo11bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nameBn");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCustom");
            ArrayList arrayList = new ArrayList();
            while (prepare.step()) {
                arrayList.add(new CategoryEntity(prepare.getLong(columnIndexOrThrow), prepare.getText(columnIndexOrThrow2), prepare.getText(columnIndexOrThrow3), prepare.getText(columnIndexOrThrow4), prepare.getText(columnIndexOrThrow5), prepare.getText(columnIndexOrThrow6), ((int) prepare.getLong(columnIndexOrThrow7)) != 0));
            }
            return arrayList;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final CategoryEntity getCategoryById$lambda$6(String str, long j, SQLiteConnection sQLiteConnection) {
        CategoryEntity categoryEntity;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        boolean z = true;
        try {
            prepare.mo9bindLong(1, j);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nameBn");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCustom");
            if (prepare.step()) {
                long j2 = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                String text2 = prepare.getText(columnIndexOrThrow3);
                String text3 = prepare.getText(columnIndexOrThrow4);
                String text4 = prepare.getText(columnIndexOrThrow5);
                String text5 = prepare.getText(columnIndexOrThrow6);
                if (((int) prepare.getLong(columnIndexOrThrow7)) == 0) {
                    z = false;
                }
                categoryEntity = new CategoryEntity(j2, text, text2, text3, text4, text5, z);
            } else {
                categoryEntity = null;
            }
            return categoryEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final CategoryEntity getCategoryByName$lambda$7(String str, String str2, SQLiteConnection sQLiteConnection) {
        CategoryEntity categoryEntity;
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        SQLiteStatement prepare = sQLiteConnection.prepare(str);
        boolean z = true;
        try {
            prepare.mo11bindText(1, str2);
            prepare.mo11bindText(2, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "name");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "nameBn");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "type");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "iconName");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "colorHex");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(prepare, "isCustom");
            if (prepare.step()) {
                long j = prepare.getLong(columnIndexOrThrow);
                String text = prepare.getText(columnIndexOrThrow2);
                String text2 = prepare.getText(columnIndexOrThrow3);
                String text3 = prepare.getText(columnIndexOrThrow4);
                String text4 = prepare.getText(columnIndexOrThrow5);
                String text5 = prepare.getText(columnIndexOrThrow6);
                if (((int) prepare.getLong(columnIndexOrThrow7)) == 0) {
                    z = false;
                }
                categoryEntity = new CategoryEntity(j, text, text2, text3, text4, text5, z);
            } else {
                categoryEntity = null;
            }
            return categoryEntity;
        } finally {
            prepare.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit insertCategories$lambda$1(CategoryDao_Impl categoryDao_Impl, List list, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        categoryDao_Impl.__insertAdapterOfCategoryEntity.insert(sQLiteConnection, list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final long insertCategory$lambda$0(CategoryDao_Impl categoryDao_Impl, CategoryEntity categoryEntity, SQLiteConnection sQLiteConnection) {
        Intrinsics.checkNotNullParameter(sQLiteConnection, "_connection");
        return categoryDao_Impl.__insertAdapterOfCategoryEntity.insertAndReturnId(sQLiteConnection, categoryEntity);
    }

    @Override // com.example.data.local.CategoryDao
    public Object clearAllCategories(Continuation<? super Unit> continuation) {
        final String str = "DELETE FROM categories";
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(str) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda8
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.clearAllCategories$lambda$8(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.CategoryDao
    public Object deleteCategory(final CategoryEntity categoryEntity, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, categoryEntity) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda6
            public final CategoryDao_Impl f$0;
            public final CategoryEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = categoryEntity;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.deleteCategory$lambda$2(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.CategoryDao
    public Flow<List<CategoryEntity>> getAllCategories() {
        final String str = "SELECT * FROM categories ORDER BY isCustom ASC, id ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"categories"}, new Function1(str) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda2
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.getAllCategories$lambda$3(this.f$0, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.CategoryDao
    public Object getAllCategoriesDirect(Continuation<? super List<CategoryEntity>> continuation) {
        final String str = "SELECT * FROM categories ORDER BY isCustom ASC, id ASC";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda4
            public final String f$0;

            {
                this.f$0 = str;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.getAllCategoriesDirect$lambda$4(this.f$0, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.CategoryDao
    public Flow<List<CategoryEntity>> getCategoriesByType(final String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final String str = "SELECT * FROM categories WHERE type = ? ORDER BY id ASC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"categories"}, new Function1(str, type) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda7
            public final String f$0;
            public final String f$1;

            {
                this.f$0 = str;
                this.f$1 = type;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.getCategoriesByType$lambda$5(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.example.data.local.CategoryDao
    public Object getCategoryById(final long j, Continuation<? super CategoryEntity> continuation) {
        final String str = "SELECT * FROM categories WHERE id = ?";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str, j) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda5
            public final String f$0;
            public final long f$1;

            {
                this.f$0 = str;
                this.f$1 = j;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.getCategoryById$lambda$6(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.CategoryDao
    public Object getCategoryByName(final String str, Continuation<? super CategoryEntity> continuation) {
        final String str2 = "SELECT * FROM categories WHERE LOWER(name) = LOWER(?) OR LOWER(nameBn) = LOWER(?) LIMIT 1";
        return DBUtil.performSuspending(this.__db, true, false, new Function1(str2, str) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda3
            public final String f$0;
            public final String f$1;

            {
                this.f$0 = str2;
                this.f$1 = str;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.getCategoryByName$lambda$7(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.example.data.local.CategoryDao
    public Object insertCategories(final List<CategoryEntity> list, Continuation<? super Unit> continuation) {
        Object performSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1(this, list) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda1
            public final CategoryDao_Impl f$0;
            public final List f$1;

            {
                this.f$0 = this;
                this.f$1 = list;
            }

            public final Object invoke(Object obj) {
                return CategoryDao_Impl.insertCategories$lambda$1(this.f$0, this.f$1, (SQLiteConnection) obj);
            }
        }, continuation);
        return performSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? performSuspending : Unit.INSTANCE;
    }

    @Override // com.example.data.local.CategoryDao
    public Object insertCategory(final CategoryEntity categoryEntity, Continuation<? super Long> continuation) {
        return DBUtil.performSuspending(this.__db, false, true, new Function1(this, categoryEntity) { // from class: com.example.data.local.CategoryDao_Impl$$ExternalSyntheticLambda0
            public final CategoryDao_Impl f$0;
            public final CategoryEntity f$1;

            {
                this.f$0 = this;
                this.f$1 = categoryEntity;
            }

            public final Object invoke(Object obj) {
                return Long.valueOf(CategoryDao_Impl.insertCategory$lambda$0(this.f$0, this.f$1, (SQLiteConnection) obj));
            }
        }, continuation);
    }
}
