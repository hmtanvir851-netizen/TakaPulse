package com.example.data.repository;

import com.google.api.Endpoint;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4, 4, 4}, l = {88, 93, 96, 99, Endpoint.TARGET_FIELD_NUMBER}, m = "addTransaction", n = {"transaction", "entity", "transaction", "entity", "id", "transaction", "entity", "id", "transaction", "entity", "id", "transaction", "entity", "id", "toAccId\\1", "$i$a$-let-TakaPulseRepository$addTransaction$2\\1\\100\\0"}, s = {"L$0", "L$1", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "J$1", "I$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$addTransaction$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    Object result;
    final TakaPulseRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseRepository$addTransaction$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$addTransaction$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.addTransaction(null, (Continuation) this);
    }
}
