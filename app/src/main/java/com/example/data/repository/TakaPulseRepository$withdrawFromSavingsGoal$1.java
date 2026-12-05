package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {273, 276, 280, 292}, m = "withdrawFromSavingsGoal", n = {"toAccountId", "toAccountName", "note", "goalId", "amount", "toAccountId", "toAccountName", "note", "goal", "goalId", "amount", "newSaved", "isCompleted", "toAccountId", "toAccountName", "note", "goal", "goalId", "amount", "newSaved", "isCompleted", "toAccountId", "toAccountName", "note", "goal", "tx", "goalId", "amount", "newSaved", "isCompleted"}, s = {"L$0", "L$1", "L$2", "J$0", "D$0", "L$0", "L$1", "L$2", "L$3", "J$0", "D$0", "D$1", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "D$0", "D$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "D$0", "D$1", "I$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$withdrawFromSavingsGoal$1 extends ContinuationImpl {
    double D$0;
    double D$1;
    int I$0;
    long J$0;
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
    public TakaPulseRepository$withdrawFromSavingsGoal$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$withdrawFromSavingsGoal$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.withdrawFromSavingsGoal(0L, 0.0d, null, null, null, (Continuation) this);
    }
}
