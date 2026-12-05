package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.RecurringTransactionItem;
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
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$payRecurringNow$1", f = "TakaPulseViewModel.kt", i = {}, l = {1205}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$payRecurringNow$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final RecurringTransactionItem $item;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$payRecurringNow$1(TakaPulseViewModel takaPulseViewModel, RecurringTransactionItem recurringTransactionItem, Continuation<? super TakaPulseViewModel$payRecurringNow$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$item = recurringTransactionItem;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$payRecurringNow$1(this.this$0, this.$item, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        TakaPulseRepository takaPulseRepository;
        MutableStateFlow mutableStateFlow;
        StringBuilder append;
        String str;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                takaPulseRepository = this.this$0.repository;
                this.label = 1;
                obj = TakaPulseRepository.manuallyProcessRecurringTransaction$default(takaPulseRepository, this.$item.getId(), 0L, (Continuation) this, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (((Boolean) obj).booleanValue()) {
            boolean areEqual = Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn");
            mutableStateFlow = this.this$0._userMessage;
            RecurringTransactionItem recurringTransactionItem = this.$item;
            if (areEqual) {
                append = new StringBuilder().append(recurringTransactionItem.getTitle());
                str = " পরিশোধ ও লেনদেনে যুক্ত করা হয়েছে";
            } else {
                append = new StringBuilder().append(recurringTransactionItem.getTitle());
                str = " recorded & deducted successfully";
            }
            mutableStateFlow.setValue(append.append(str).toString());
        }
        return Unit.INSTANCE;
    }
}
