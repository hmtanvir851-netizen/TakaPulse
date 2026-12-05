package com.example.ui.navigation;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.navigation.NavGraph;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.example.ui.navigation.Screen;
import com.example.viewmodel.TakaPulseViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TakaPulseNavGraph.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.navigation.TakaPulseNavGraphKt$TakaPulseApp$1$1", f = "TakaPulseNavGraph.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes6.dex */
public final class TakaPulseNavGraphKt$TakaPulseApp$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ State<Boolean> $openAddTxRequested$delegate;
    final /* synthetic */ MutableState<Boolean> $showAddDialogOnTx$delegate;
    final /* synthetic */ TakaPulseViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseNavGraphKt$TakaPulseApp$1$1(NavHostController navHostController, TakaPulseViewModel takaPulseViewModel, State<Boolean> state, MutableState<Boolean> mutableState, Continuation<? super TakaPulseNavGraphKt$TakaPulseApp$1$1> continuation) {
        super(2, continuation);
        this.$navController = navHostController;
        this.$viewModel = takaPulseViewModel;
        this.$openAddTxRequested$delegate = state;
        this.$showAddDialogOnTx$delegate = mutableState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseNavGraphKt$TakaPulseApp$1$1(this.$navController, this.$viewModel, this.$openAddTxRequested$delegate, this.$showAddDialogOnTx$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        boolean TakaPulseApp$lambda$14;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                TakaPulseApp$lambda$14 = TakaPulseNavGraphKt.TakaPulseApp$lambda$14(this.$openAddTxRequested$delegate);
                if (TakaPulseApp$lambda$14) {
                    TakaPulseNavGraphKt.TakaPulseApp$lambda$10(this.$showAddDialogOnTx$delegate, true);
                    NavHostController navHostController = this.$navController;
                    String route = Screen.Transactions.INSTANCE.getRoute();
                    final NavHostController navHostController2 = this.$navController;
                    navHostController.navigate(route, new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$TakaPulseApp$1$1$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return TakaPulseNavGraphKt$TakaPulseApp$1$1.invokeSuspend$lambda$1(navHostController2, (NavOptionsBuilder) obj);
                        }
                    });
                    this.$viewModel.consumeOpenAddTransactionEvent();
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit invokeSuspend$lambda$1(NavHostController $navController, NavOptionsBuilder $this$navigate) {
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$TakaPulseApp$1$1$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return TakaPulseNavGraphKt$TakaPulseApp$1$1.invokeSuspend$lambda$1$lambda$0((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit invokeSuspend$lambda$1$lambda$0(PopUpToBuilder $this$popUpTo) {
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }
}
