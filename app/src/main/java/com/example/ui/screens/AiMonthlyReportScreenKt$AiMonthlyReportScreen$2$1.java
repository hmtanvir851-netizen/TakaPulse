package com.example.ui.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.model.Currency;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AiMonthlyReportScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$2$1", f = "AiMonthlyReportScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class AiMonthlyReportScreenKt$AiMonthlyReportScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $aiAdviceText$delegate;
    final /* synthetic */ List<Pair<String, Double>> $categoryExpenses;
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ State<Currency> $currency$delegate;
    final /* synthetic */ MutableState<Boolean> $isAuditing$delegate;
    final /* synthetic */ boolean $isBn;
    final /* synthetic */ double $monthExpense;
    final /* synthetic */ double $monthIncome;
    final /* synthetic */ String $monthName;
    final /* synthetic */ double $netSavings;
    final /* synthetic */ double $savingsRate;
    final /* synthetic */ TakaPulseViewModel $viewModel;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMonthlyReportScreenKt$AiMonthlyReportScreen$2$1(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, List<Pair<String, Double>> list, TakaPulseViewModel takaPulseViewModel, String str, double d, double d2, double d3, double d4, boolean z, State<Currency> state, MutableState<String> mutableState2, Continuation<? super AiMonthlyReportScreenKt$AiMonthlyReportScreen$2$1> continuation) {
        super(2, continuation);
        this.$coroutineScope = coroutineScope;
        this.$isAuditing$delegate = mutableState;
        this.$categoryExpenses = list;
        this.$viewModel = takaPulseViewModel;
        this.$monthName = str;
        this.$monthIncome = d;
        this.$monthExpense = d2;
        this.$netSavings = d3;
        this.$savingsRate = d4;
        this.$isBn = z;
        this.$currency$delegate = state;
        this.$aiAdviceText$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiMonthlyReportScreenKt$AiMonthlyReportScreen$2$1(this.$coroutineScope, this.$isAuditing$delegate, this.$categoryExpenses, this.$viewModel, this.$monthName, this.$monthIncome, this.$monthExpense, this.$netSavings, this.$savingsRate, this.$isBn, this.$currency$delegate, this.$aiAdviceText$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                AiMonthlyReportScreenKt.AiMonthlyReportScreen$runSmartAudit(this.$coroutineScope, this.$isAuditing$delegate, this.$categoryExpenses, this.$viewModel, this.$monthName, this.$monthIncome, this.$monthExpense, this.$netSavings, this.$savingsRate, this.$isBn, this.$currency$delegate, this.$aiAdviceText$delegate);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
