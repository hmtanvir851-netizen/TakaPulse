package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0014\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u0015\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0007J&\u0010\u0017\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH§@¢\u0006\u0002\u0010\u001c¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/example/data/local/SavingsGoalDao;", "", "getAllGoals", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/SavingsGoalEntity;", "getAllGoalsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGoalById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertGoal", "goal", "(Lcom/example/data/local/SavingsGoalEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertGoals", "", "goals", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateGoal", "deleteGoal", "deleteGoalById", "clearAllGoals", "updateGoalSavings", "savedAmount", "", "isCompleted", "", "(JDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface SavingsGoalDao {
    Object clearAllGoals(Continuation<? super Unit> continuation);

    Object deleteGoal(SavingsGoalEntity savingsGoalEntity, Continuation<? super Unit> continuation);

    Object deleteGoalById(long j, Continuation<? super Unit> continuation);

    Flow<List<SavingsGoalEntity>> getAllGoals();

    Object getAllGoalsDirect(Continuation<? super List<SavingsGoalEntity>> continuation);

    Object getGoalById(long j, Continuation<? super SavingsGoalEntity> continuation);

    Object insertGoal(SavingsGoalEntity savingsGoalEntity, Continuation<? super Long> continuation);

    Object insertGoals(List<SavingsGoalEntity> list, Continuation<? super Unit> continuation);

    Object updateGoal(SavingsGoalEntity savingsGoalEntity, Continuation<? super Unit> continuation);

    Object updateGoalSavings(long j, double d, boolean z, Continuation<? super Unit> continuation);
}
