package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 1, 2, 3, 3, 3, 4}, l = {112, 115, 118, 120, 124}, m = "deleteTransaction", n = {"transaction", "transaction", "transaction", "transaction", "toAccId\\1", "$i$a$-let-TakaPulseRepository$deleteTransaction$2\\1\\119\\0", "transaction"}, s = {"L$0", "L$0", "L$0", "L$0", "J$0", "I$0", "L$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$deleteTransaction$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    int label;
    Object result;
    final TakaPulseRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseRepository$deleteTransaction$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$deleteTransaction$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deleteTransaction(null, (Continuation) this);
    }
}
