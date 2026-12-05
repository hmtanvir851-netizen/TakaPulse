package com.example.ui.navigation;

import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.State;
import com.example.BuildConfig;
import com.example.viewmodel.TakaPulseViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TakaPulseNavGraph.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.navigation.TakaPulseNavGraphKt$TakaPulseApp$2$1", f = "TakaPulseNavGraph.kt", i = {0, 0}, l = {158}, m = "invokeSuspend", n = {"msg\\1", "$i$a$-let-TakaPulseNavGraphKt$TakaPulseApp$2$1$1\\1\\157\\0"}, s = {"L$1", "I$0"})
/* loaded from: /tmp/apk_res/resources/classes6.dex */
public final class TakaPulseNavGraphKt$TakaPulseApp$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ State<String> $userMessage$delegate;
    final /* synthetic */ TakaPulseViewModel $viewModel;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseNavGraphKt$TakaPulseApp$2$1(State<String> state, SnackbarHostState snackbarHostState, TakaPulseViewModel takaPulseViewModel, Continuation<? super TakaPulseNavGraphKt$TakaPulseApp$2$1> continuation) {
        super(2, continuation);
        this.$userMessage$delegate = state;
        this.$snackbarHostState = snackbarHostState;
        this.$viewModel = takaPulseViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseNavGraphKt$TakaPulseApp$2$1(this.$userMessage$delegate, this.$snackbarHostState, this.$viewModel, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0006. Please report as an issue. */
    public final Object invokeSuspend(Object $result) {
        String TakaPulseApp$lambda$6;
        TakaPulseViewModel takaPulseViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                TakaPulseApp$lambda$6 = TakaPulseNavGraphKt.TakaPulseApp$lambda$6(this.$userMessage$delegate);
                if (TakaPulseApp$lambda$6 != null) {
                    SnackbarHostState snackbarHostState = this.$snackbarHostState;
                    TakaPulseViewModel takaPulseViewModel2 = this.$viewModel;
                    this.L$0 = takaPulseViewModel2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(TakaPulseApp$lambda$6);
                    this.I$0 = 0;
                    this.label = 1;
                    if (SnackbarHostState.showSnackbar$default(snackbarHostState, TakaPulseApp$lambda$6, (String) null, false, (SnackbarDuration) null, this, 14, (Object) null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    takaPulseViewModel = takaPulseViewModel2;
                    takaPulseViewModel.clearUserMessage();
                }
                return Unit.INSTANCE;
            case BuildConfig.VERSION_CODE /* 1 */:
                int i = this.I$0;
                takaPulseViewModel = (TakaPulseViewModel) this.L$0;
                ResultKt.throwOnFailure($result);
                takaPulseViewModel.clearUserMessage();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
