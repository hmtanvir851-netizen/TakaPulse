package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.DebtItem;
import com.example.model.DebtType;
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
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$addDebt$1", f = "TakaPulseViewModel.kt", i = {}, l = {647}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$addDebt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final double $amount;
    final Long $dueDate;
    final String $notes;
    final String $personName;
    final String $phone;
    final DebtType $type;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$addDebt$1(TakaPulseViewModel takaPulseViewModel, String str, String str2, double d, DebtType debtType, Long l, String str3, Continuation<? super TakaPulseViewModel$addDebt$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$personName = str;
        this.$phone = str2;
        this.$amount = d;
        this.$type = debtType;
        this.$dueDate = l;
        this.$notes = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$addDebt$1(this.this$0, this.$personName, this.$phone, this.$amount, this.$type, this.$dueDate, this.$notes, continuation);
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
                takaPulseRepository = this.this$0.repository;
                this.label = 1;
                if (takaPulseRepository.insertDebt(new DebtItem(0L, this.$personName, this.$phone, this.$amount, this.$amount, this.$type, this.$dueDate, 0L, this.$notes, false, false, null, 3713, null), (Continuation) this) == coroutine_suspended) {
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
        mutableStateFlow.setValue(Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "দেনা-পাওনা এন্ট্রি যুক্ত হয়েছে" : "Debt entry added");
        return Unit.INSTANCE;
    }
}
