package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.model.CategoryItem;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$transferFunds$1", f = "TakaPulseViewModel.kt", i = {0}, l = {586}, m = "invokeSuspend", n = {"transferCat"}, s = {"J$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$transferFunds$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final double $amount;
    final long $fromAccountId;
    final String $fromAccountName;
    final String $note;
    final long $toAccountId;
    final String $toAccountName;
    long J$0;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$transferFunds$1(TakaPulseViewModel takaPulseViewModel, String str, String str2, double d, long j, long j2, String str3, Continuation<? super TakaPulseViewModel$transferFunds$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$fromAccountName = str;
        this.$toAccountName = str2;
        this.$amount = d;
        this.$fromAccountId = j;
        this.$toAccountId = j2;
        this.$note = str3;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$transferFunds$1(this.this$0, this.$fromAccountName, this.$toAccountName, this.$amount, this.$fromAccountId, this.$toAccountId, this.$note, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        TakaPulseRepository takaPulseRepository;
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Iterator it = ((Iterable) this.this$0.getCategories().getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (StringsKt.contains(((CategoryItem) obj2).getName(), "Transfer", true)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                CategoryItem categoryItem = (CategoryItem) obj2;
                long id = categoryItem != null ? categoryItem.getId() : 0L;
                takaPulseRepository = this.this$0.repository;
                String str = "Transfer: " + this.$fromAccountName + " → " + this.$toAccountName;
                TransactionType transactionType = TransactionType.TRANSFER;
                long currentTimeMillis = System.currentTimeMillis();
                this.J$0 = id;
                this.label = 1;
                if (takaPulseRepository.addTransaction(new TransactionItem(0L, str, this.$amount, transactionType, id, "Fund Transfer", this.$fromAccountId, this.$fromAccountName, Boxing.boxLong(this.$toAccountId), this.$toAccountName, currentTimeMillis, this.$note, false, 4097, null), (Continuation) this) == coroutine_suspended) {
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
        mutableStateFlow.setValue(Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "টাকা সফলভাবে ট্রান্সফার হয়েছে!" : "Funds transferred successfully!");
        return Unit.INSTANCE;
    }
}
