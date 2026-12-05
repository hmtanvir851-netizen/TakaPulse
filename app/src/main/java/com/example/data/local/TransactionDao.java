package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J$\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH'J\u001c\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\r\u001a\u00020\nH'J\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u000f\u001a\u00020\nH'J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\nH§@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u001d\u001a\u00020\u0017H§@¢\u0006\u0002\u0010\u0007¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/example/data/local/TransactionDao;", "", "getAllTransactions", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/TransactionEntity;", "getAllTransactionsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransactionsByDateRange", "startTime", "", "endTime", "getTransactionsByAccount", "accountId", "getTransactionsByCategory", "categoryId", "getTransactionById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertTransaction", "transaction", "(Lcom/example/data/local/TransactionEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertTransactions", "", "transactions", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTransaction", "deleteTransaction", "deleteTransactionById", "clearAllTransactions", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface TransactionDao {
    Object clearAllTransactions(Continuation<? super Unit> continuation);

    Object deleteTransaction(TransactionEntity transactionEntity, Continuation<? super Unit> continuation);

    Object deleteTransactionById(long j, Continuation<? super Unit> continuation);

    Flow<List<TransactionEntity>> getAllTransactions();

    Object getAllTransactionsDirect(Continuation<? super List<TransactionEntity>> continuation);

    Object getTransactionById(long j, Continuation<? super TransactionEntity> continuation);

    Flow<List<TransactionEntity>> getTransactionsByAccount(long accountId);

    Flow<List<TransactionEntity>> getTransactionsByCategory(long categoryId);

    Flow<List<TransactionEntity>> getTransactionsByDateRange(long startTime, long endTime);

    Object insertTransaction(TransactionEntity transactionEntity, Continuation<? super Long> continuation);

    Object insertTransactions(List<TransactionEntity> list, Continuation<? super Unit> continuation);

    Object updateTransaction(TransactionEntity transactionEntity, Continuation<? super Unit> continuation);
}
