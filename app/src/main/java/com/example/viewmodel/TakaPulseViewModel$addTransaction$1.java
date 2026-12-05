package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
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

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$addTransaction$1", f = "TakaPulseViewModel.kt", i = {}, l = {548}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$addTransaction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final long $accountId;
    final String $accountName;
    final double $amount;
    final long $categoryId;
    final String $categoryName;
    final boolean $isAi;
    final String $note;
    final long $timestamp;
    final String $title;
    final Long $toAccountId;
    final String $toAccountName;
    final TransactionType $type;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$addTransaction$1(TakaPulseViewModel takaPulseViewModel, String str, double d, TransactionType transactionType, long j, String str2, long j2, String str3, Long l, String str4, long j3, String str5, boolean z, Continuation<? super TakaPulseViewModel$addTransaction$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$title = str;
        this.$amount = d;
        this.$type = transactionType;
        this.$categoryId = j;
        this.$categoryName = str2;
        this.$accountId = j2;
        this.$accountName = str3;
        this.$toAccountId = l;
        this.$toAccountName = str4;
        this.$timestamp = j3;
        this.$note = str5;
        this.$isAi = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$addTransaction$1(this.this$0, this.$title, this.$amount, this.$type, this.$categoryId, this.$categoryName, this.$accountId, this.$accountName, this.$toAccountId, this.$toAccountName, this.$timestamp, this.$note, this.$isAi, continuation);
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
                if (takaPulseRepository.addTransaction(new TransactionItem(0L, this.$title, this.$amount, this.$type, this.$categoryId, this.$categoryName, this.$accountId, this.$accountName, this.$toAccountId, this.$toAccountName, this.$timestamp, this.$note, this.$isAi, 1, null), (Continuation) this) == coroutine_suspended) {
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
        mutableStateFlow.setValue(Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "লেনদেন সফলভাবে যুক্ত হয়েছে!" : "Transaction added successfully!");
        return Unit.INSTANCE;
    }
}
