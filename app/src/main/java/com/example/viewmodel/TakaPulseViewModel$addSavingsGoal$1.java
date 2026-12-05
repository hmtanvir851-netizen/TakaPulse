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

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$addSavingsGoal$1", f = "TakaPulseViewModel.kt", i = {0}, l = {737}, m = "invokeSuspend", n = {"goal"}, s = {"L$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$addSavingsGoal$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final String $categoryBucket;
    final String $colorHex;
    final String $iconName;
    final String $notes;
    final double $savedAmount;
    final double $targetAmount;
    final Long $targetDate;
    final String $title;
    Object L$0;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$addSavingsGoal$1(String str, double d, double d2, Long l, String str2, String str3, String str4, String str5, TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$addSavingsGoal$1> continuation) {
        super(2, continuation);
        this.$title = str;
        this.$targetAmount = d;
        this.$savedAmount = d2;
        this.$targetDate = l;
        this.$categoryBucket = str2;
        this.$colorHex = str3;
        this.$iconName = str4;
        this.$notes = str5;
        this.this$0 = takaPulseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$addSavingsGoal$1(this.$title, this.$targetAmount, this.$savedAmount, this.$targetDate, this.$categoryBucket, this.$colorHex, this.$iconName, this.$notes, this.this$0, continuation);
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
                SavingsGoalItem savingsGoalItem = new SavingsGoalItem(0L, this.$title, this.$targetAmount, this.$savedAmount, this.$targetDate, this.$categoryBucket, this.$colorHex, this.$iconName, this.$notes, this.$savedAmount >= this.$targetAmount && this.$targetAmount > 0.0d, 0L, 1025, null);
                takaPulseRepository = this.this$0.repository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(savingsGoalItem);
                this.label = 1;
                if (takaPulseRepository.insertSavingsGoal(savingsGoalItem, (Continuation) this) == coroutine_suspended) {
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
        mutableStateFlow.setValue(Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "সঞ্চয় লক্ষ্য সফলভাবে তৈরি হয়েছে! 🎯" : "Savings goal created! 🎯");
        return Unit.INSTANCE;
    }
}
