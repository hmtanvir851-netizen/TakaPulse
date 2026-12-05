package com.example.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel", f = "TakaPulseViewModel.kt", i = {0}, l = {1239}, m = "generateBackupJsonString", n = {"metadata"}, s = {"L$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$generateBackupJsonString$1 extends ContinuationImpl {
    Object L$0;
    int label;
    Object result;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$generateBackupJsonString$1(TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseViewModel$generateBackupJsonString$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseViewModel;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.generateBackupJsonString((Continuation) this);
    }
}
