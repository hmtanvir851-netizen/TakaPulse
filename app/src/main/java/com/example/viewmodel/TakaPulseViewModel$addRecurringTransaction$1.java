package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.RecurringFrequency;
import com.example.model.RecurringTransactionItem;
import com.example.model.TransactionType;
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
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$addRecurringTransaction$1", f = "TakaPulseViewModel.kt", i = {0}, l = {1168}, m = "invokeSuspend", n = {"item"}, s = {"L$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$addRecurringTransaction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $accountId;
    final String $accountName;
    final double $amount;
    final boolean $autoDeduct;
    final long $categoryId;
    final String $categoryName;
    final int $dayOfMonth;
    final RecurringFrequency $frequency;
    final int $intervalDays;
    final long $nextDueDate;
    final String $note;
    final long $startDate;
    final String $title;
    final TransactionType $type;
    Object L$0;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$addRecurringTransaction$1(String str, double d, TransactionType transactionType, long j, String str2, long j2, String str3, RecurringFrequency recurringFrequency, int i, int i2, long j3, long j4, boolean z, String str4, TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$addRecurringTransaction$1> continuation) {
        super(2, continuation);
        this.$title = str;
        this.$amount = d;
        this.$type = transactionType;
        this.$categoryId = j;
        this.$categoryName = str2;
        this.$accountId = j2;
        this.$accountName = str3;
        this.$frequency = recurringFrequency;
        this.$intervalDays = i;
        this.$dayOfMonth = i2;
        this.$startDate = j3;
        this.$nextDueDate = j4;
        this.$autoDeduct = z;
        this.$note = str4;
        this.this$0 = takaPulseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$addRecurringTransaction$1(this.$title, this.$amount, this.$type, this.$categoryId, this.$categoryName, this.$accountId, this.$accountName, this.$frequency, this.$intervalDays, this.$dayOfMonth, this.$startDate, this.$nextDueDate, this.$autoDeduct, this.$note, this.this$0, continuation);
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
                RecurringTransactionItem recurringTransactionItem = new RecurringTransactionItem(0L, this.$title, this.$amount, this.$type, this.$categoryId, this.$categoryName, this.$accountId, this.$accountName, this.$frequency, this.$intervalDays, this.$dayOfMonth, this.$startDate, this.$nextDueDate, null, this.$autoDeduct, true, this.$note, 0, 139265, null);
                takaPulseRepository = this.this$0.repository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(recurringTransactionItem);
                this.label = 1;
                if (takaPulseRepository.insertRecurring(recurringTransactionItem, (Continuation) this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean areEqual = Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn");
        mutableStateFlow = this.this$0._userMessage;
        mutableStateFlow.setValue(areEqual ? "পুনরাবৃত্ত লেনদেন/বিল সফলভাবে সেট করা হয়েছে" : "Recurring bill/subscription scheduled successfully");
        return Unit.INSTANCE;
    }
}
