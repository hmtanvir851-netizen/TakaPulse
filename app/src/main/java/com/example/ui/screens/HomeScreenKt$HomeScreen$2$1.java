package com.example.ui.screens;

import androidx.compose.runtime.MutableState;
import com.example.BuildConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.HomeScreenKt$HomeScreen$2$1", f = "HomeScreen.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class HomeScreenKt$HomeScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Boolean> $isBalanceRevealed$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeScreenKt$HomeScreen$2$1(MutableState<Boolean> mutableState, Continuation<? super HomeScreenKt$HomeScreen$2$1> continuation) {
        super(2, continuation);
        this.$isBalanceRevealed$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeScreenKt$HomeScreen$2$1(this.$isBalanceRevealed$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0006. Please report as an issue. */
    public final Object invokeSuspend(Object $result) {
        boolean HomeScreen$lambda$21;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                HomeScreen$lambda$21 = HomeScreenKt.HomeScreen$lambda$21(this.$isBalanceRevealed$delegate);
                if (HomeScreen$lambda$21) {
                    this.label = 1;
                    if (DelayKt.delay(5000L, (Continuation) this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    HomeScreenKt.HomeScreen$lambda$22(this.$isBalanceRevealed$delegate, false);
                }
                return Unit.INSTANCE;
            case BuildConfig.VERSION_CODE /* 1 */:
                ResultKt.throwOnFailure($result);
                HomeScreenKt.HomeScreen$lambda$22(this.$isBalanceRevealed$delegate, false);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
