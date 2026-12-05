package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {365, 383, 388, 389, 390, 417}, m = "processDueRecurringTransactions", n = {"processedTitles", "currentTime", "processedTitles", "dueEntities", "entity", "txEntity", "currentTime", "processedTitles", "dueEntities", "entity", "txEntity", "txType", "currentTime", "processedTitles", "dueEntities", "entity", "txEntity", "txType", "currentTime", "processedTitles", "dueEntities", "entity", "txEntity", "txType", "currentTime", "processedTitles", "dueEntities", "entity", "txEntity", "txType", "freq", "updated", "currentTime", "nextDue"}, s = {"L$0", "J$0", "L$0", "L$1", "L$3", "L$4", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$processDueRecurringTransactions$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    int label;
    Object result;
    final TakaPulseRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseRepository$processDueRecurringTransactions$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$processDueRecurringTransactions$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.processDueRecurringTransactions(0L, (Continuation) this);
    }
}
