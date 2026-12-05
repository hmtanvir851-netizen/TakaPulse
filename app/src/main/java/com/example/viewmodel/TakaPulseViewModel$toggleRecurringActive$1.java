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
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$toggleRecurringActive$1", f = "TakaPulseViewModel.kt", i = {0}, l = {1193}, m = "invokeSuspend", n = {"newStatus"}, s = {"I$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$toggleRecurringActive$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final RecurringTransactionItem $item;
    int I$0;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$toggleRecurringActive$1(RecurringTransactionItem recurringTransactionItem, TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$toggleRecurringActive$1> continuation) {
        super(2, continuation);
        this.$item = recurringTransactionItem;
        this.this$0 = takaPulseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$toggleRecurringActive$1(this.$item, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        TakaPulseRepository takaPulseRepository;
        int i;
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                boolean z = !this.$item.isActive();
                takaPulseRepository = this.this$0.repository;
                this.I$0 = z ? 1 : 0;
                this.label = 1;
                if (takaPulseRepository.setRecurringActive(this.$item.getId(), z, (Continuation) this) != coroutine_suspended) {
                    i = z ? 1 : 0;
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                i = this.I$0;
                ResultKt.throwOnFailure(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean areEqual = Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn");
        mutableStateFlow = this.this$0._userMessage;
        mutableStateFlow.setValue(i != 0 ? areEqual ? "সাবস্ক্রিপশন পুনরায় চালু করা হয়েছে" : "Recurring transaction resumed" : areEqual ? "সাবস্ক্রিপশন সাময়িকভাবে বন্ধ করা হয়েছে" : "Recurring transaction paused");
        return Unit.INSTANCE;
    }
}
