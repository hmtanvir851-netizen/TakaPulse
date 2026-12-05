package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0014J\u001c\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0014J\u000e\u0010\u001a\u001a\u00020\u0016H§@¢\u0006\u0002\u0010\u0007¨\u0006\u001bÀ\u0006\u0003"}, d2 = {"Lcom/example/data/local/CategoryDao;", "", "getAllCategories", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/CategoryEntity;", "getAllCategoriesDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategoriesByType", "type", "", "getCategoryById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategoryByName", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCategory", "category", "(Lcom/example/data/local/CategoryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertCategories", "", "categories", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCategory", "clearAllCategories", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface CategoryDao {
    Object clearAllCategories(Continuation<? super Unit> continuation);

    Object deleteCategory(CategoryEntity categoryEntity, Continuation<? super Unit> continuation);

    Flow<List<CategoryEntity>> getAllCategories();

    Object getAllCategoriesDirect(Continuation<? super List<CategoryEntity>> continuation);

    Flow<List<CategoryEntity>> getCategoriesByType(String type);

    Object getCategoryById(long j, Continuation<? super CategoryEntity> continuation);

    Object getCategoryByName(String str, Continuation<? super CategoryEntity> continuation);

    Object insertCategories(List<CategoryEntity> list, Continuation<? super Unit> continuation);

    Object insertCategory(CategoryEntity categoryEntity, Continuation<? super Long> continuation);
}
