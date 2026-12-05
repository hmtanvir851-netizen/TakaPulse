package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0018\u001a\u00020\u0013H§@¢\u0006\u0002\u0010\u0007J&\u0010\u0019\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001eJ(\u0010\u001f\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\rH§@¢\u0006\u0002\u0010\"¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/example/data/local/DebtDao;", "", "getAllDebts", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/DebtEntity;", "getAllDebtsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDebtsByType", "type", "", "getDebtById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDebt", "debt", "(Lcom/example/data/local/DebtEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDebts", "", "debts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDebt", "deleteDebt", "clearAllDebts", "updateDebtSettlement", "remaining", "", "isSettled", "", "(JDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDebtReminder", "hasReminder", "reminderTime", "(JZLjava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface DebtDao {
    Object clearAllDebts(Continuation<? super Unit> continuation);

    Object deleteDebt(DebtEntity debtEntity, Continuation<? super Unit> continuation);

    Flow<List<DebtEntity>> getAllDebts();

    Object getAllDebtsDirect(Continuation<? super List<DebtEntity>> continuation);

    Object getDebtById(long j, Continuation<? super DebtEntity> continuation);

    Flow<List<DebtEntity>> getDebtsByType(String type);

    Object insertDebt(DebtEntity debtEntity, Continuation<? super Long> continuation);

    Object insertDebts(List<DebtEntity> list, Continuation<? super Unit> continuation);

    Object updateDebt(DebtEntity debtEntity, Continuation<? super Unit> continuation);

    Object updateDebtReminder(long j, boolean z, Long l, Continuation<? super Unit> continuation);

    Object updateDebtSettlement(long j, double d, boolean z, Continuation<? super Unit> continuation);
}
