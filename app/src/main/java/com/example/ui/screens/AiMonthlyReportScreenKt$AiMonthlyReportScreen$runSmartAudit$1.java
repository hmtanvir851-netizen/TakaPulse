package com.example.ui.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.BuildConfig;
import com.example.data.remote.GeminiService;
import com.example.model.Currency;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AiMonthlyReportScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1", f = "AiMonthlyReportScreen.kt", i = {0}, l = {315}, m = "invokeSuspend", n = {"catsSummary"}, s = {"L$0"})
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $aiAdviceText$delegate;
    final /* synthetic */ List<Pair<String, Double>> $categoryExpenses;
    final /* synthetic */ State<Currency> $currency$delegate;
    final /* synthetic */ MutableState<Boolean> $isAuditing$delegate;
    final /* synthetic */ boolean $isBn;
    final /* synthetic */ double $monthExpense;
    final /* synthetic */ double $monthIncome;
    final /* synthetic */ String $monthName;
    final /* synthetic */ double $netSavings;
    final /* synthetic */ double $savingsRate;
    final /* synthetic */ TakaPulseViewModel $viewModel;
    Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1(List<Pair<String, Double>> list, TakaPulseViewModel takaPulseViewModel, String str, double d, double d2, double d3, double d4, boolean z, State<Currency> state, MutableState<String> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1> continuation) {
        super(2, continuation);
        this.$categoryExpenses = list;
        this.$viewModel = takaPulseViewModel;
        this.$monthName = str;
        this.$monthIncome = d;
        this.$monthExpense = d2;
        this.$netSavings = d3;
        this.$savingsRate = d4;
        this.$isBn = z;
        this.$currency$delegate = state;
        this.$aiAdviceText$delegate = mutableState;
        this.$isAuditing$delegate = mutableState2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1(this.$categoryExpenses, this.$viewModel, this.$monthName, this.$monthIncome, this.$monthExpense, this.$netSavings, this.$savingsRate, this.$isBn, this.$currency$delegate, this.$aiAdviceText$delegate, this.$isAuditing$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        Currency AiMonthlyReportScreen$lambda$1;
        Currency AiMonthlyReportScreen$lambda$12;
        String str;
        Currency AiMonthlyReportScreen$lambda$13;
        Currency AiMonthlyReportScreen$lambda$14;
        Currency AiMonthlyReportScreen$lambda$15;
        Object generateMonthlyAuditAdvice;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        List take = CollectionsKt.take(this.$categoryExpenses, 4);
                        final State<Currency> state = this.$currency$delegate;
                        String catsSummary = CollectionsKt.joinToString$default(take, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1.invokeSuspend$lambda$0(state, (Pair) obj);
                            }
                        }, 31, (Object) null);
                        GeminiService geminiService = this.$viewModel.getGeminiService();
                        String str2 = this.$monthName;
                        Intrinsics.checkNotNull(str2);
                        double d = this.$monthIncome;
                        double d2 = this.$monthExpense;
                        double d3 = this.$netSavings;
                        int i = (int) this.$savingsRate;
                        AiMonthlyReportScreen$lambda$15 = AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$1(this.$currency$delegate);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(catsSummary);
                        this.label = 1;
                        generateMonthlyAuditAdvice = geminiService.generateMonthlyAuditAdvice(str2, d, d2, d3, i, catsSummary, AiMonthlyReportScreen$lambda$15.getSymbol(), this.$isBn, (Continuation) this);
                        if (generateMonthlyAuditAdvice != coroutine_suspended) {
                            break;
                        } else {
                            return coroutine_suspended;
                        }
                    case BuildConfig.VERSION_CODE /* 1 */:
                        ResultKt.throwOnFailure($result);
                        generateMonthlyAuditAdvice = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String advice = (String) generateMonthlyAuditAdvice;
                this.$aiAdviceText$delegate.setValue(advice);
            } catch (Exception e) {
                MutableState<String> mutableState = this.$aiAdviceText$delegate;
                boolean z = this.$isBn;
                State<Currency> state2 = this.$currency$delegate;
                if (z) {
                    AiMonthlyReportScreen$lambda$13 = AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$1(state2);
                    String symbol = AiMonthlyReportScreen$lambda$13.getSymbol();
                    int i2 = (int) this.$monthIncome;
                    AiMonthlyReportScreen$lambda$14 = AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$1(this.$currency$delegate);
                    str = "চলতি মাসে আপনার মোট আয় " + symbol + i2 + " এবং ব্যয় " + AiMonthlyReportScreen$lambda$14.getSymbol() + ((int) this.$monthExpense) + "। আপনার সঞ্চয় অনুপাত " + ((int) this.$savingsRate) + "%। অতিরিক্ত খরচ কমাতে শীর্ষ খাতে নিয়ন্ত্রণ রাখুন।";
                } else {
                    AiMonthlyReportScreen$lambda$1 = AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$1(state2);
                    String symbol2 = AiMonthlyReportScreen$lambda$1.getSymbol();
                    int i3 = (int) this.$monthIncome;
                    AiMonthlyReportScreen$lambda$12 = AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$1(this.$currency$delegate);
                    str = "Your monthly income was " + symbol2 + i3 + " and expenses were " + AiMonthlyReportScreen$lambda$12.getSymbol() + ((int) this.$monthExpense) + " with a " + ((int) this.$savingsRate) + "% savings rate. Focus on cutting discretionary spend.";
                }
                mutableState.setValue(str);
            }
            return Unit.INSTANCE;
        } finally {
            AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$12(this.$isAuditing$delegate, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final CharSequence invokeSuspend$lambda$0(State $currency$delegate, Pair it) {
        Currency AiMonthlyReportScreen$lambda$1;
        Object first = it.getFirst();
        AiMonthlyReportScreen$lambda$1 = AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$1($currency$delegate);
        return first + ": " + AiMonthlyReportScreen$lambda$1.getCode() + " " + it.getSecond();
    }
}
