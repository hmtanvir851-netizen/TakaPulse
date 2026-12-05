package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {6, 6, 6, 6, 6, 6}, l = {667, 668, 669, 670, 671, 672, 674}, m = "clearAllDemoDataAndResetToZero", n = {"existingAccounts", "$this$forEach\\1", "element\\1", "acc\\2", "$i$f$forEach\\1\\673", "$i$a$-forEach-TakaPulseRepository$clearAllDemoDataAndResetToZero$2\\2\\830\\0"}, s = {"L$0", "L$1", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$clearAllDemoDataAndResetToZero$1 extends ContinuationImpl {
    int I$0;
    int I$1;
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
    public TakaPulseRepository$clearAllDemoDataAndResetToZero$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$clearAllDemoDataAndResetToZero$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearAllDemoDataAndResetToZero((Continuation) this);
    }
}
