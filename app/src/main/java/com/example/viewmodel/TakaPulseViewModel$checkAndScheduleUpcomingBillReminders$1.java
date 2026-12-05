package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.Currency;
import com.example.model.RecurringTransactionItem;
import com.example.util.GeneralReminderManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$checkAndScheduleUpcomingBillReminders$1", f = "TakaPulseViewModel.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$checkAndScheduleUpcomingBillReminders$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$checkAndScheduleUpcomingBillReminders$1(TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$checkAndScheduleUpcomingBillReminders$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$checkAndScheduleUpcomingBillReminders$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        TakaPulseRepository takaPulseRepository;
        Object firstOrNull;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                takaPulseRepository = this.this$0.repository;
                this.label = 1;
                firstOrNull = FlowKt.firstOrNull(takaPulseRepository.getActiveRecurringTransactions(), (Continuation) this);
                if (firstOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                firstOrNull = obj;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<RecurringTransactionItem> list = (List) firstOrNull;
        if (list == null) {
            return Unit.INSTANCE;
        }
        long currentTimeMillis = System.currentTimeMillis();
        boolean areEqual = Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn");
        for (RecurringTransactionItem recurringTransactionItem : list) {
            long nextDueDate = recurringTransactionItem.getNextDueDate();
            if (currentTimeMillis <= nextDueDate && nextDueDate <= 172800000 + currentTimeMillis) {
                GeneralReminderManager.INSTANCE.scheduleBillNotice(this.this$0.getApplication(), recurringTransactionItem.getId(), recurringTransactionItem.getTitle(), recurringTransactionItem.getAmount(), ((Currency) this.this$0.getCurrentCurrency().getValue()).getSymbol(), recurringTransactionItem.getNextDueDate(), areEqual);
            }
        }
        return Unit.INSTANCE;
    }
}
