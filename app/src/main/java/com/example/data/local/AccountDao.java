package com.example.data.local;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH§@¢\u0006\u0002\u0010\u000bJ\u0018\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u000eH§@¢\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0019\u001a\u00020\u0014H§@¢\u0006\u0002\u0010\u0007J\u001e\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001dH§@¢\u0006\u0002\u0010\u001e¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/example/data/local/AccountDao;", "", "getAllAccounts", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/AccountEntity;", "getAllAccountsDirect", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAccountByName", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAccount", "account", "(Lcom/example/data/local/AccountEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAccounts", "", "accounts", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAccount", "deleteAccount", "clearAllAccounts", "updateBalance", "accountId", "amountDelta", "", "(JDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public interface AccountDao {
    Object clearAllAccounts(Continuation<? super Unit> continuation);

    Object deleteAccount(AccountEntity accountEntity, Continuation<? super Unit> continuation);

    Object getAccountById(long j, Continuation<? super AccountEntity> continuation);

    Object getAccountByName(String str, Continuation<? super AccountEntity> continuation);

    Flow<List<AccountEntity>> getAllAccounts();

    Object getAllAccountsDirect(Continuation<? super List<AccountEntity>> continuation);

    Object insertAccount(AccountEntity accountEntity, Continuation<? super Long> continuation);

    Object insertAccounts(List<AccountEntity> list, Continuation<? super Unit> continuation);

    Object updateAccount(AccountEntity accountEntity, Continuation<? super Unit> continuation);

    Object updateBalance(long j, double d, Continuation<? super Unit> continuation);
}
