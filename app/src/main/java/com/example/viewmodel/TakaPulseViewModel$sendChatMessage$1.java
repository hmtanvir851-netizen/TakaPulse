package com.example.viewmodel;

import com.example.model.ChatMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$sendChatMessage$1", f = "TakaPulseViewModel.kt", i = {0, 0, 0}, l = {961}, m = "invokeSuspend", n = {"role", "model", "contextSummary"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$sendChatMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final List<ChatMessage> $updated;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$sendChatMessage$1(TakaPulseViewModel takaPulseViewModel, List<ChatMessage> list, Continuation<? super TakaPulseViewModel$sendChatMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$updated = list;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$sendChatMessage$1(this.this$0, this.$updated, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.TakaPulseViewModel$sendChatMessage$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
