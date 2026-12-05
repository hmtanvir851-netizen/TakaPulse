package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11}, l = {680, 681, 682, 683, 684, 685, 689, 692, 695, 698, 701, 704}, m = "restoreBackupBundle", n = {"bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite", "bundle", "overwrite"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$restoreBackupBundle$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    Object result;
    final TakaPulseRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseRepository$restoreBackupBundle$1(TakaPulseRepository takaPulseRepository, Continuation<? super TakaPulseRepository$restoreBackupBundle$1> continuation) {
        super(continuation);
        this.this$0 = takaPulseRepository;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.restoreBackupBundle(null, false, (Continuation) this);
    }
}
