package com.example.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.repository.TakaPulseRepository", f = "TakaPulseRepository.kt", i = {0, 0, 0, 0, 0, 0}, l = {757}, m = "importCsvTransactions$getOrCreateCategory", n = {"existingCategories", "this$0", "name", "type", "match", "newEntity"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseRepository$importCsvTransactions$getOrCreateCategory$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    Object result;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TakaPulseRepository$importCsvTransactions$getOrCreateCategory$1(Continuation<? super TakaPulseRepository$importCsvTransactions$getOrCreateCategory$1> continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object importCsvTransactions$getOrCreateCategory;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        importCsvTransactions$getOrCreateCategory = TakaPulseRepository.importCsvTransactions$getOrCreateCategory(null, null, null, null, (Continuation) this);
        return importCsvTransactions$getOrCreateCategory;
    }
}
