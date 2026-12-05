package com.example.viewmodel;

import com.example.util.BackupStats;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$restoreFromJsonString$1", f = "TakaPulseViewModel.kt", i = {0, 0, 0}, l = {1332}, m = "invokeSuspend", n = {"parseResult", "bundle\\1", "$i$a$-onSuccess-TakaPulseViewModel$restoreFromJsonString$1$1\\1\\1331\\0"}, s = {"L$0", "L$4", "I$0"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$restoreFromJsonString$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final String $jsonString;
    final Function1<Result<BackupStats>, Unit> $onResult;
    final boolean $overwrite;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$restoreFromJsonString$1(String str, Function1<? super Result<BackupStats>, Unit> function1, TakaPulseViewModel takaPulseViewModel, boolean z, Continuation<? super TakaPulseViewModel$restoreFromJsonString$1> continuation) {
        super(2, continuation);
        this.$jsonString = str;
        this.$onResult = function1;
        this.this$0 = takaPulseViewModel;
        this.$overwrite = z;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$restoreFromJsonString$1(this.$jsonString, this.$onResult, this.this$0, this.$overwrite, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x006d A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:8:0x001f, B:9:0x005d, B:11:0x006d, B:12:0x0098, B:13:0x00cd, B:14:0x00e5, B:16:0x00ed, B:20:0x00a1, B:22:0x0026, B:24:0x003a), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ed A[Catch: Exception -> 0x00ff, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ff, blocks: (B:8:0x001f, B:9:0x005d, B:11:0x006d, B:12:0x0098, B:13:0x00cd, B:14:0x00e5, B:16:0x00ed, B:20:0x00a1, B:22:0x0026, B:24:0x003a), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a1 A[Catch: Exception -> 0x00ff, TryCatch #0 {Exception -> 0x00ff, blocks: (B:8:0x001f, B:9:0x005d, B:11:0x006d, B:12:0x0098, B:13:0x00cd, B:14:0x00e5, B:16:0x00ed, B:20:0x00a1, B:22:0x0026, B:24:0x003a), top: B:2:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.TakaPulseViewModel$restoreFromJsonString$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
