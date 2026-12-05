package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.SavingsGoalItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$updateSavingsGoal$1", f = "TakaPulseViewModel.kt", i = {0}, l = {745}, m = "invokeSuspend", n = {"updated"}, s = {"L$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$updateSavingsGoal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final SavingsGoalItem $goal;
    Object L$0;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$updateSavingsGoal$1(SavingsGoalItem savingsGoalItem, TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$updateSavingsGoal$1> continuation) {
        super(2, continuation);
        this.$goal = savingsGoalItem;
        this.this$0 = takaPulseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$updateSavingsGoal$1(this.$goal, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        TakaPulseRepository takaPulseRepository;
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                SavingsGoalItem copy$default = SavingsGoalItem.copy$default(this.$goal, 0L, null, 0.0d, 0.0d, null, null, null, null, null, this.$goal.getSavedAmount() >= this.$goal.getTargetAmount() && this.$goal.getTargetAmount() > 0.0d, 0L, 1535, null);
                takaPulseRepository = this.this$0.repository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(copy$default);
                this.label = 1;
                if (takaPulseRepository.updateSavingsGoal(copy$default, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        mutableStateFlow = this.this$0._userMessage;
        mutableStateFlow.setValue(Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "সঞ্চয় লক্ষ্য আপডেট হয়েছে" : "Savings goal updated");
        return Unit.INSTANCE;
    }
}
