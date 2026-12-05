package com.example.data.repository;

import com.example.data.local.BudgetEntity;
import com.example.data.local.TransactionEntity;
import com.example.model.BudgetItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00040\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/example/model/BudgetItem;", "budgets", "Lcom/example/data/local/BudgetEntity;", "transactions", "Lcom/example/data/local/TransactionEntity;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository$getBudgetsWithSpent$1", f = "TakaPulseRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseRepository$getBudgetsWithSpent$1 extends SuspendLambda implements Function3<List<? extends BudgetEntity>, List<? extends TransactionEntity>, Continuation<? super List<? extends BudgetItem>>, Object> {
    final String $currentMonthYear;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseRepository$getBudgetsWithSpent$1(String str, Continuation<? super TakaPulseRepository$getBudgetsWithSpent$1> continuation) {
        super(3, continuation);
        this.$currentMonthYear = str;
    }

    public final Object invoke(List<BudgetEntity> list, List<TransactionEntity> list2, Continuation<? super List<BudgetItem>> continuation) {
        TakaPulseRepository$getBudgetsWithSpent$1 takaPulseRepository$getBudgetsWithSpent$1 = new TakaPulseRepository$getBudgetsWithSpent$1(this.$currentMonthYear, continuation);
        takaPulseRepository$getBudgetsWithSpent$1.L$0 = list;
        takaPulseRepository$getBudgetsWithSpent$1.L$1 = list2;
        return takaPulseRepository$getBudgetsWithSpent$1.invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        List list = (List) this.L$0;
        List list2 = (List) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        List<BudgetEntity> list3 = list;
                        String str = this.$currentMonthYear;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        for (BudgetEntity budgetEntity : list3) {
                            Double d = (Double) linkedHashMap.get(Boxing.boxLong(budgetEntity.getCategoryId()));
                            double doubleValue = d != null ? d.doubleValue() : 0.0d;
                            long id = budgetEntity.getId();
                            long categoryId = budgetEntity.getCategoryId();
                            String categoryName = budgetEntity.getCategoryName();
                            double monthlyLimit = budgetEntity.getMonthlyLimit();
                            String monthYear = budgetEntity.getMonthYear();
                            if (monthYear.length() == 0) {
                                monthYear = str;
                            }
                            arrayList.add(new BudgetItem(id, categoryId, categoryName, monthlyLimit, doubleValue, monthYear));
                        }
                        return arrayList;
                    }
                    TransactionEntity transactionEntity = (TransactionEntity) it.next();
                    if (Intrinsics.areEqual(transactionEntity.getType(), "EXPENSE")) {
                        Long boxLong = Boxing.boxLong(transactionEntity.getCategoryId());
                        Double d2 = (Double) linkedHashMap.get(Boxing.boxLong(transactionEntity.getCategoryId()));
                        linkedHashMap.put(boxLong, Boxing.boxDouble((d2 != null ? d2.doubleValue() : 0.0d) + transactionEntity.getAmount()));
                    }
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
