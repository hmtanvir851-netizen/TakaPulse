package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u0014\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u0018\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u0016\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\fJ\u000e\u0010\u0019\u001a\u00020\u0013H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH§@¢\u0006\u0002\u0010\u001d¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/example/data/local/RecurringTransactionDao;", "", "getAllRecurring", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/RecurringTransactionEntity;", "getAllRecurringDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveRecurring", "getDueRecurringList", "currentTime", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecurringById", "id", "insertRecurring", "item", "(Lcom/example/data/local/RecurringTransactionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAllRecurring", "", "items", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRecurring", "deleteRecurring", "deleteRecurringById", "clearAllRecurring", "setRecurringActive", "isActive", "", "(JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface RecurringTransactionDao {
    Object clearAllRecurring(Continuation<? super Unit> continuation);

    Object deleteRecurring(RecurringTransactionEntity recurringTransactionEntity, Continuation<? super Unit> continuation);

    Object deleteRecurringById(long j, Continuation<? super Unit> continuation);

    Flow<List<RecurringTransactionEntity>> getActiveRecurring();

    Flow<List<RecurringTransactionEntity>> getAllRecurring();

    Object getAllRecurringDirect(Continuation<? super List<RecurringTransactionEntity>> continuation);

    Object getDueRecurringList(long j, Continuation<? super List<RecurringTransactionEntity>> continuation);

    Object getRecurringById(long j, Continuation<? super RecurringTransactionEntity> continuation);

    Object insertAllRecurring(List<RecurringTransactionEntity> list, Continuation<? super Unit> continuation);

    Object insertRecurring(RecurringTransactionEntity recurringTransactionEntity, Continuation<? super Long> continuation);

    Object setRecurringActive(long j, boolean z, Continuation<? super Unit> continuation);

    Object updateRecurring(RecurringTransactionEntity recurringTransactionEntity, Continuation<? super Unit> continuation);
}
