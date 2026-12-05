package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\nJ \u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0018\u001a\u00020\u0013H§@¢\u0006\u0002\u0010\n¨\u0006\u0019À\u0006\u0003"}, d2 = {"Lcom/example/data/local/BudgetDao;", "", "getBudgetsForMonth", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/BudgetEntity;", "monthYear", "", "getAllBudgets", "getAllBudgetsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetForCategoryAndMonth", "categoryId", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBudget", "budget", "(Lcom/example/data/local/BudgetEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertBudgets", "", "budgets", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBudget", "deleteBudget", "clearAllBudgets", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface BudgetDao {
    Object clearAllBudgets(Continuation<? super Unit> continuation);

    Object deleteBudget(BudgetEntity budgetEntity, Continuation<? super Unit> continuation);

    Flow<List<BudgetEntity>> getAllBudgets();

    Object getAllBudgetsDirect(Continuation<? super List<BudgetEntity>> continuation);

    Object getBudgetForCategoryAndMonth(long j, String str, Continuation<? super BudgetEntity> continuation);

    Flow<List<BudgetEntity>> getBudgetsForMonth(String monthYear);

    Object insertBudget(BudgetEntity budgetEntity, Continuation<? super Long> continuation);

    Object insertBudgets(List<BudgetEntity> list, Continuation<? super Unit> continuation);

    Object updateBudget(BudgetEntity budgetEntity, Continuation<? super Unit> continuation);
}
