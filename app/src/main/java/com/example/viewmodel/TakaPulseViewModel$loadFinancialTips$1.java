package com.example.viewmodel;

import com.example.model.BudgetItem;
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$loadFinancialTips$1", f = "TakaPulseViewModel.kt", i = {0, 0, 0, 0}, l = {909}, m = "invokeSuspend", n = {"topCats", "budgetSummary", "income", "expense"}, s = {"L$0", "L$1", "D$0", "D$1"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$loadFinancialTips$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    double D$0;
    double D$1;
    Object L$0;
    Object L$1;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$loadFinancialTips$1(TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$loadFinancialTips$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final CharSequence invokeSuspend$lambda$5(BudgetItem budgetItem) {
        return budgetItem.getCategoryName() + ": Spent " + budgetItem.getSpentAmount() + "/" + budgetItem.getMonthlyLimit() + " (" + ((int) budgetItem.getPercentageSpent()) + "%)";
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$loadFinancialTips$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object generateFinancialTips;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._isTipsLoading;
                mutableStateFlow.setValue(Boxing.boxBoolean(true));
                double doubleValue = ((Number) this.this$0.getThisMonthIncome().getValue()).doubleValue();
                double doubleValue2 = ((Number) this.this$0.getThisMonthExpense().getValue()).doubleValue();
                Iterable iterable = (Iterable) this.this$0.getCurrentMonthTransactions().getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    if (((TransactionItem) obj2).getType() == TransactionType.EXPENSE) {
                        arrayList.add(obj2);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : arrayList) {
                    String categoryName = ((TransactionItem) obj3).getCategoryName();
                    Object obj4 = linkedHashMap.get(categoryName);
                    if (obj4 == null) {
                        obj4 = (List) new ArrayList();
                        linkedHashMap.put(categoryName, obj4);
                    }
                    ((List) obj4).add(obj3);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    Iterator it = ((Iterable) entry.getValue()).iterator();
                    double d = 0.0d;
                    while (it.hasNext()) {
                        d += ((TransactionItem) it.next()).getAmount();
                    }
                    linkedHashMap2.put(key, Boxing.boxDouble(d));
                }
                List take = CollectionsKt.take(CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap2), new Comparator() { // from class: com.example.viewmodel.TakaPulseViewModel$loadFinancialTips$1$invokeSuspend$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues((Double) ((Pair) t2).getSecond(), (Double) ((Pair) t).getSecond());
                    }
                }), 3);
                String joinToString$default = CollectionsKt.joinToString$default((Iterable) this.this$0.getBudgets().getValue(), "; ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.viewmodel.TakaPulseViewModel$loadFinancialTips$1$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj5) {
                        return TakaPulseViewModel$loadFinancialTips$1.invokeSuspend$lambda$5((BudgetItem) obj5);
                    }
                }, 30, (Object) null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(take);
                this.L$1 = SpillingKt.nullOutSpilledVariable(joinToString$default);
                this.D$0 = doubleValue;
                this.D$1 = doubleValue2;
                this.label = 1;
                generateFinancialTips = this.this$0.getGeminiService().generateFinancialTips(doubleValue, doubleValue2, take, joinToString$default, ((Currency) this.this$0.getCurrentCurrency().getValue()).getSymbol(), (String) this.this$0.getCurrentLanguageCode().getValue(), (Continuation) this);
                if (generateFinancialTips == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                generateFinancialTips = obj;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableStateFlow2 = this.this$0._financialTips;
        mutableStateFlow2.setValue((List) generateFinancialTips);
        mutableStateFlow3 = this.this$0._isTipsLoading;
        mutableStateFlow3.setValue(Boxing.boxBoolean(false));
        return Unit.INSTANCE;
    }
}
