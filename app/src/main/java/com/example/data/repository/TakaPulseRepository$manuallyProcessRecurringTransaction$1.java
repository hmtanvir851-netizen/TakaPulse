package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5}, l = {428, 443, 448, 449, 450, 467}, m = "manuallyProcessRecurringTransaction", n = {"recurringId", "currentTime", "entity", "txEntity", "recurringId", "currentTime", "entity", "txEntity", "txType", "recurringId", "currentTime", "entity", "txEntity", "txType", "recurringId", "currentTime", "entity", "txEntity", "txType", "recurringId", "currentTime", "entity", "txEntity", "txType", "freq", "updated", "recurringId", "currentTime", "nextDue"}, s = {"J$0", "J$1", "L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "J$1", "J$2"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$manuallyProcessRecurringTransaction$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    long J$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final TakaPulseRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseRepository$manuallyProcessRecurringTransaction$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$manuallyProcessRecurringTransaction$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.manuallyProcessRecurringTransaction(0L, 0L, (Continuation) this);
    }
}
