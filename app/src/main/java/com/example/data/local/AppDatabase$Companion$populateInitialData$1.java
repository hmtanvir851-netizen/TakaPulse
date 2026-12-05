package com.example.data.local;

import com.example.data.local.AppDatabase;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.local.AppDatabase$Companion", f = "AppDatabase.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {107, 125}, m = "populateInitialData", n = {"db", "accountDao", "categoryDao", "defaultAccounts", "db", "accountDao", "categoryDao", "defaultAccounts", "defaultCategories"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class AppDatabase$Companion$populateInitialData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    Object result;
    final AppDatabase.Companion this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppDatabase$Companion$populateInitialData$1(AppDatabase.Companion companion, Continuation<? super AppDatabase$Companion$populateInitialData$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    public final Object invokeSuspend(Object obj) {
        Object populateInitialData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        populateInitialData = this.this$0.populateInitialData(null, (Continuation) this);
        return populateInitialData;
    }
}
