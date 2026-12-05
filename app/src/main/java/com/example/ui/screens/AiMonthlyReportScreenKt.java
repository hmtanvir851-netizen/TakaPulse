package com.example.ui.screens;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import com.example.model.BudgetItem;
import com.example.model.Currency;
import com.example.model.DebtItem;
import com.example.model.SavingsGoalItem;
import com.example.model.TransactionItem;
import com.example.ui.components.CommonComponentsKt;
import com.example.util.SafeActivityLauncher;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: AiMonthlyReportScreen.kt */
@Metadata(d1 = {"\u0000f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a1\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u008a\u0084\u0002²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0016X\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0016X\u008a\u0084\u0002²\u0006\u0010\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020&X\u008a\u0084\u0002"}, d2 = {"AiMonthlyReportScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PillarScoreChip", "label", "", "value", "color", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "PillarScoreChip-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "currentLang", "currency", "Lcom/example/model/Currency;", "allTransactions", "", "Lcom/example/model/TransactionItem;", "debts", "Lcom/example/model/DebtItem;", "savingsGoals", "Lcom/example/model/SavingsGoalItem;", "budgets", "Lcom/example/model/BudgetItem;", "totalBalance", "", "selectedMonthOffset", "", "isAuditing", "", "aiAdviceText", "animatedScore", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class AiMonthlyReportScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$102(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        AiMonthlyReportScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PillarScoreChip_cf5BqRc$lambda$105(String str, String str2, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m6PillarScoreChipcf5BqRc(str, str2, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0cf1  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0c0f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x090c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0ae1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0b6b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x092a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0916  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0919  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x082f  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x074d A[LOOP:1: B:194:0x0747->B:196:0x074d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x04a7 A[LOOP:7: B:280:0x04a1->B:282:0x04a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x03fa A[LOOP:9: B:300:0x03f4->B:302:0x03fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0bef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AiMonthlyReportScreen(final com.example.viewmodel.TakaPulseViewModel r83, final kotlin.jvm.functions.Function0<kotlin.Unit> r84, androidx.compose.runtime.Composer r85, final int r86) {
        /*
            Method dump skipped, instructions count: 3336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen(com.example.viewmodel.TakaPulseViewModel, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final String AiMonthlyReportScreen$lambda$0(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency AiMonthlyReportScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final List<TransactionItem> AiMonthlyReportScreen$lambda$2(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    private static final List<DebtItem> AiMonthlyReportScreen$lambda$3(State<? extends List<DebtItem>> state) {
        return (List) state.getValue();
    }

    private static final List<SavingsGoalItem> AiMonthlyReportScreen$lambda$4(State<? extends List<SavingsGoalItem>> state) {
        return (List) state.getValue();
    }

    private static final List<BudgetItem> AiMonthlyReportScreen$lambda$5(State<? extends List<BudgetItem>> state) {
        return (List) state.getValue();
    }

    private static final double AiMonthlyReportScreen$lambda$6(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final int AiMonthlyReportScreen$lambda$8(MutableIntState $selectedMonthOffset$delegate) {
        return ((IntState) $selectedMonthOffset$delegate).getIntValue();
    }

    private static final boolean AiMonthlyReportScreen$lambda$11(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiMonthlyReportScreen$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AiMonthlyReportScreen$lambda$14(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final float AiMonthlyReportScreen$lambda$38(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AiMonthlyReportScreen$runSmartAudit(CoroutineScope coroutineScope, MutableState<Boolean> mutableState, List<Pair<String, Double>> list, TakaPulseViewModel $viewModel, String monthName, double monthIncome, double monthExpense, double netSavings, double savingsRate, boolean isBn, State<Currency> state, MutableState<String> mutableState2) {
        AiMonthlyReportScreen$lambda$12(mutableState, true);
        BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AiMonthlyReportScreenKt$AiMonthlyReportScreen$runSmartAudit$1(list, $viewModel, monthName, monthIncome, monthExpense, netSavings, savingsRate, isBn, state, mutableState2, mutableState, null), 3, (Object) null);
    }

    private static final void AiMonthlyReportScreen$shareReport(Context context, boolean isBn, String monthName, int healthScore, String statusBadge, double monthIncome, double monthExpense, double netSavings, double savingsRate, Pair<String, Double> pair, List<AuditTip> list, State<Currency> state) {
        StringBuilder sb = new StringBuilder();
        sb.append("📊 TakaPulse AI Financial Health Report Card\n");
        sb.append("📅 " + monthName + "\n");
        sb.append("⭐ Financial Health Score: " + healthScore + " / 100 (" + statusBadge + ")\n");
        sb.append("------------------------------------\n");
        sb.append("💵 Income: " + AiMonthlyReportScreen$lambda$1(state).getSymbol() + ((int) monthIncome) + "\n");
        sb.append("💸 Expense: " + AiMonthlyReportScreen$lambda$1(state).getSymbol() + ((int) monthExpense) + "\n");
        sb.append("💰 Net Saved: " + AiMonthlyReportScreen$lambda$1(state).getSymbol() + ((int) netSavings) + " (Savings Rate: " + ((int) savingsRate) + "%)\n");
        if (pair != null) {
            sb.append("📌 Top Expense: " + pair.getFirst() + " (" + AiMonthlyReportScreen$lambda$1(state).getSymbol() + ((int) ((Number) pair.getSecond()).doubleValue()) + ")\n");
        }
        sb.append("------------------------------------\n");
        sb.append("💡 Top AI Recommendation:\n");
        List<AuditTip> list2 = list;
        int i = 0;
        int i2 = 0;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            AuditTip auditTip = (AuditTip) next;
            Iterable iterable = list2;
            int i4 = i;
            sb.append((i2 + 1) + ". " + (isBn ? auditTip.getTitleBn() : auditTip.getTitleEn()) + " (" + (isBn ? auditTip.getPotentialSavingBn() : auditTip.getPotentialSavingEn()) + ")\n");
            i2 = i3;
            list2 = iterable;
            it = it;
            i = i4;
        }
        sb.append("\n📱 Managed with TakaPulse Smart Money Manager");
        String shareText = sb.toString();
        Intent sendIntent = new Intent();
        sendIntent.setAction("android.intent.action.SEND");
        sendIntent.putExtra("android.intent.extra.TEXT", shareText);
        sendIntent.setType("text/plain");
        SafeActivityLauncher safeActivityLauncher = SafeActivityLauncher.INSTANCE;
        Intent createChooser = Intent.createChooser(sendIntent, isBn ? "রিপোর্ট কার্ড শেয়ার করুন" : "Share Report Card");
        Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
        SafeActivityLauncher.launchSafely$default(safeActivityLauncher, context, createChooser, (String) null, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$53(final boolean $isBn, final String $monthName, final TakaPulseViewModel $viewModel, State $currentLang$delegate, final State $currency$delegate, State $totalBalance$delegate, final Function0 $onNavigateBack, final int $healthScore, final String $statusBadge, final double $monthIncome, final double $monthExpense, final double $netSavings, final double $savingsRate, final Pair $topCategory, final List $generatedTips, final Context $context, final CoroutineScope $coroutineScope, final List $categoryExpenses, final MutableState $isAuditing$delegate, final MutableState $aiAdviceText$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C376@16927L35,379@17086L291,387@17405L685,372@16708L1396:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1890245444, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous> (AiMonthlyReportScreen.kt:372)");
            }
            String str = $isBn ? "এআই মাসিক অডিট" : "AI Financial Audit";
            String AiMonthlyReportScreen$lambda$0 = AiMonthlyReportScreen$lambda$0($currentLang$delegate);
            Currency AiMonthlyReportScreen$lambda$1 = AiMonthlyReportScreen$lambda$1($currency$delegate);
            double AiMonthlyReportScreen$lambda$6 = AiMonthlyReportScreen$lambda$6($totalBalance$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 245302015, "CC(remember):AiMonthlyReportScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$53$lambda$46$lambda$45($viewModel);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            CommonComponentsKt.TakaPulseTopBar(str, $monthName, AiMonthlyReportScreen$lambda$0, (Function0) obj, AiMonthlyReportScreen$lambda$1, null, ComposableLambdaKt.rememberComposableLambda(-1199177511, true, new Function2() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj2, Object obj3) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$53$lambda$47($onNavigateBack, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), ComposableLambdaKt.rememberComposableLambda(1827119706, true, new Function2() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj2, Object obj3) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$53$lambda$52($monthName, $healthScore, $statusBadge, $currency$delegate, $monthIncome, $monthExpense, $netSavings, $savingsRate, $topCategory, $generatedTips, $isBn, $context, $coroutineScope, $categoryExpenses, $viewModel, $isAuditing$delegate, $aiAdviceText$delegate, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), false, Double.valueOf(AiMonthlyReportScreen$lambda$6), $composer, 14155776, 288);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$53$lambda$46$lambda$45(TakaPulseViewModel $viewModel) {
        $viewModel.toggleQuickLanguage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$53$lambda$47(Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C380@17108L251:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1199177511, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:380)");
            }
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$AiMonthlyReportScreenKt.INSTANCE.getLambda$1666357878$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$53$lambda$52(final String $monthName, final int $healthScore, final String $statusBadge, State $currency$delegate, final double $monthIncome, final double $monthExpense, final double $netSavings, final double $savingsRate, final Pair $topCategory, final List $generatedTips, boolean $isBn, final Context $context, final CoroutineScope $coroutineScope, final List $categoryExpenses, final TakaPulseViewModel $viewModel, final MutableState $isAuditing$delegate, final MutableState $aiAdviceText$delegate, Composer $composer, int $changed) {
        String str;
        double d;
        double d2;
        String str2;
        final State state = $currency$delegate;
        final boolean z = $isBn;
        ComposerKt.sourceInformation($composer, "C388@17448L17,388@17427L309,395@17778L19,395@17757L315:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1827119706, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:388)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -779585205, "CC(remember):AiMonthlyReportScreen.kt#9igjgp");
            boolean changed = $composer.changed($monthName) | $composer.changed($healthScore) | $composer.changed($statusBadge) | $composer.changed(state) | $composer.changed($monthIncome) | $composer.changed($monthExpense) | $composer.changed($netSavings) | $composer.changed($savingsRate) | $composer.changed($topCategory) | $composer.changedInstance($generatedTips) | $composer.changed(z) | $composer.changedInstance($context);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                str = "CC(remember):AiMonthlyReportScreen.kt#9igjgp";
                rememberedValue = new Function0() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$53$lambda$52$lambda$49$lambda$48($context, z, $monthName, $healthScore, $statusBadge, $monthIncome, $monthExpense, $netSavings, $savingsRate, $topCategory, $generatedTips, state);
                    }
                };
                z = z;
                d = $monthIncome;
                d2 = $monthExpense;
                state = state;
                str2 = $monthName;
                $composer.updateRememberedValue(rememberedValue);
            } else {
                str = "CC(remember):AiMonthlyReportScreen.kt#9igjgp";
                d = $monthIncome;
                d2 = $monthExpense;
                str2 = $monthName;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            IconButtonKt.IconButton((Function0) rememberedValue, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$AiMonthlyReportScreenKt.INSTANCE.getLambda$397687799$app(), $composer, 196608, 30);
            ComposerKt.sourceInformationMarkerStart($composer, -779574643, str);
            boolean changedInstance = $composer.changedInstance($coroutineScope) | $composer.changedInstance($categoryExpenses) | $composer.changed(state) | $composer.changedInstance($viewModel) | $composer.changed(str2) | $composer.changed(d) | $composer.changed(d2) | $composer.changed($netSavings) | $composer.changed($savingsRate) | $composer.changed(z);
            Object rememberedValue2 = $composer.rememberedValue();
            if (changedInstance || rememberedValue2 == Composer.Companion.getEmpty()) {
                final String str3 = str2;
                final double d3 = d;
                final double d4 = d2;
                rememberedValue2 = new Function0() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$53$lambda$52$lambda$51$lambda$50($coroutineScope, $isAuditing$delegate, $categoryExpenses, $viewModel, str3, d3, d4, $netSavings, $savingsRate, z, state, $aiAdviceText$delegate);
                    }
                };
                $composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            IconButtonKt.IconButton((Function0) rememberedValue2, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$AiMonthlyReportScreenKt.INSTANCE.m15getLambda$1464954322$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$53$lambda$52$lambda$49$lambda$48(Context $context, boolean $isBn, String $monthName, int $healthScore, String $statusBadge, double $monthIncome, double $monthExpense, double $netSavings, double $savingsRate, Pair $topCategory, List $generatedTips, State $currency$delegate) {
        AiMonthlyReportScreen$shareReport($context, $isBn, $monthName, $healthScore, $statusBadge, $monthIncome, $monthExpense, $netSavings, $savingsRate, $topCategory, $generatedTips, $currency$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$53$lambda$52$lambda$51$lambda$50(CoroutineScope $coroutineScope, MutableState $isAuditing$delegate, List $categoryExpenses, TakaPulseViewModel $viewModel, String $monthName, double $monthIncome, double $monthExpense, double $netSavings, double $savingsRate, boolean $isBn, State $currency$delegate, MutableState $aiAdviceText$delegate) {
        AiMonthlyReportScreen$runSmartAudit($coroutineScope, $isAuditing$delegate, $categoryExpenses, $viewModel, $monthName, $monthIncome, $monthExpense, $netSavings, $savingsRate, $isBn, $currency$delegate, $aiAdviceText$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiMonthlyReportScreen$lambda$101(final boolean r44, final long r45, final java.lang.String r47, final androidx.compose.runtime.State r48, final int r49, final java.lang.String r50, final double r51, final double r53, final double r55, final androidx.compose.runtime.State r57, final androidx.compose.runtime.State r58, final double r59, final kotlin.Pair r61, final java.util.List r62, final java.lang.String r63, final android.content.Context r64, final androidx.compose.runtime.MutableIntState r65, final androidx.compose.runtime.MutableState r66, final androidx.compose.runtime.MutableState r67, androidx.compose.foundation.layout.PaddingValues r68, androidx.compose.runtime.Composer r69, int r70) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101(boolean, long, java.lang.String, androidx.compose.runtime.State, int, java.lang.String, double, double, double, androidx.compose.runtime.State, androidx.compose.runtime.State, double, kotlin.Pair, java.util.List, java.lang.String, android.content.Context, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99(final List $generatedTips, final boolean $isBn, final MutableIntState $selectedMonthOffset$delegate, final String $statusTitle, final long $statusColor, final String $statusBadge, final State $animatedScore$delegate, final int $healthScore, final double $savingsRate, final double $monthExpense, final double $monthIncome, final State $debts$delegate, final Pair $topCategory, final State $currency$delegate, final double $netSavings, final MutableState $isAuditing$delegate, final MutableState $aiAdviceText$delegate, final String $monthName, final Context $context, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "month_selector_bar", (Object) null, ComposableLambdaKt.composableLambdaInstance(312116133, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda0
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60($isBn, $selectedMonthOffset$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "health_score_master_card", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1346218596, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda11
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76($statusTitle, $statusColor, $isBn, $statusBadge, $animatedScore$delegate, $healthScore, $savingsRate, $monthExpense, $monthIncome, $debts$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "monthly_financial_snapshot", (Object) null, ComposableLambdaKt.composableLambdaInstance(817083613, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda22
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86($isBn, $topCategory, $monthIncome, $currency$delegate, $monthExpense, $netSavings, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "ai_assessment_summary", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1314581474, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda23
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$91($isBn, $savingsRate, $isAuditing$delegate, $aiAdviceText$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "cost_cutting_header", (Object) null, ComposableLambdaKt.composableLambdaInstance(848720735, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda24
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$92($isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda25
            public final Object invoke(Object obj) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$93((AuditTip) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m7invoke((AuditTip) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m7invoke(AuditTip auditTip) {
                return null;
            }
        };
        $this$LazyColumn.items($generatedTips.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($generatedTips.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke($generatedTips.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                final AuditTip auditTip = (AuditTip) $generatedTips.get(it);
                $composer.startReplaceGroup(959728161);
                ComposerKt.sourceInformation($composer, "C*760@37668L11,760@37626L62,761@37752L11,762@37838L38,764@37951L2975,758@37523L3403:AiMonthlyReportScreen.kt#2thlc2");
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16));
                CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14);
                BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
                CardElevation cardElevation = CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(1), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, (CardDefaults.$stable << 18) | 6, 62);
                final boolean z = $isBn;
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), shape, cardColors, cardElevation, borderStroke, ComposableLambdaKt.rememberComposableLambda(1056770117, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$4$1$1$7$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x01fa  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x0206  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x037d  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0389  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x03c2  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x04a9  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x04b5  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x04ec  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x0551  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x05fe  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x06e1  */
                    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:66:0x0603  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x0556  */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x0502  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x04bb  */
                    /* JADX WARN: Removed duplicated region for block: B:72:0x03d8 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x038f  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x020c  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(androidx.compose.foundation.layout.ColumnScope r119, androidx.compose.runtime.Composer r120, int r121) {
                        /*
                            Method dump skipped, instructions count: 1765
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt$AiMonthlyReportScreen$4$1$1$7$1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                    }
                }, $composer, 54), $composer, 196614, 0);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default($this$LazyColumn, "share_cta_button", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1282944352, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda26
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$98($monthName, $healthScore, $statusBadge, $currency$delegate, $monthIncome, $monthExpense, $netSavings, $savingsRate, $topCategory, $generatedTips, $isBn, $context, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60(final boolean $isBn, final MutableIntState $selectedMonthOffset$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C418@18656L11,421@18793L1828,416@18550L2071:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(312116133, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:416)");
            }
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, Dp.constructor-impl(2), 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1529824448, true, new Function2() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60$lambda$59($isBn, $selectedMonthOffset$delegate, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), $composer, 12607494, 104);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60$lambda$59(boolean r56, final androidx.compose.runtime.MutableIntState r57, androidx.compose.runtime.Composer r58, int r59) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60$lambda$59(boolean, androidx.compose.runtime.MutableIntState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60$lambda$59$lambda$58$lambda$57$lambda$55$lambda$54(int $offset, MutableIntState $selectedMonthOffset$delegate) {
        $selectedMonthOffset$delegate.setIntValue($offset);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$60$lambda$59$lambda$58$lambda$57$lambda$56(boolean $isSelected, String $label, Composer $composer, int $changed) {
        long j;
        ComposerKt.sourceInformation($composer, "C443@20047L10,441@19933L592:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2030886330, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:441)");
            }
            TextStyle labelMedium = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
            FontWeight.Companion companion = FontWeight.Companion;
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(labelMedium, 0L, 0L, $isSelected ? companion.getBold() : companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
            if ($isSelected) {
                $composer.startReplaceGroup(1766623231);
                $composer.endReplaceGroup();
                j = Color.Companion.getWhite-0d7_KjU();
            } else {
                $composer.startReplaceGroup(1766624426);
                ComposerKt.sourceInformation($composer, "446@20314L11");
                j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                $composer.endReplaceGroup();
            }
            TextKt.Text--4IGK_g($label, PaddingKt.padding-VpY3zN4$default(Modifier.Companion, 0.0f, Dp.constructor-impl(10), 1, (Object) null), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, textStyle, $composer, 48, 0, 65016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76(final String $statusTitle, final long $statusColor, final boolean $isBn, final String $statusBadge, final State $animatedScore$delegate, final int $healthScore, final double $savingsRate, final double $monthExpense, final double $monthIncome, final State $debts$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C460@20894L11,460@20852L62,461@20978L11,462@21064L38,464@21177L6522,458@20749L6950:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1346218596, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:458)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, (CardDefaults.$stable << 18) | 6, 62), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-123870066, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76$lambda$75($statusTitle, $statusColor, $isBn, $statusBadge, $animatedScore$delegate, $healthScore, $savingsRate, $monthExpense, $monthIncome, $debts$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0bdd  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0c02  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0c2a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0c4a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0c72  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0c86  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0cb0  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0ccc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0d53  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0cfe  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0ce2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0cf5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0cb8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0c9b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0cad A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0c75  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0c4f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0c3d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0c2d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0c07  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0be0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0b45  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x090e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x071b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0494 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0355 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x06c0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0705  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0b33  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0b3f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0b76  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76$lambda$75(java.lang.String r144, final long r145, boolean r147, final java.lang.String r148, final androidx.compose.runtime.State r149, int r150, double r151, double r153, double r155, androidx.compose.runtime.State r157, androidx.compose.foundation.layout.ColumnScope r158, androidx.compose.runtime.Composer r159, int r160) {
        /*
            Method dump skipped, instructions count: 3417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76$lambda$75(java.lang.String, long, boolean, java.lang.String, androidx.compose.runtime.State, int, double, double, double, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76$lambda$75$lambda$74$lambda$64$lambda$63(String $statusBadge, long $statusColor, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C505@23425L10,503@23305L369:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-236356029, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:503)");
            }
            TextKt.Text--4IGK_g($statusBadge, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(10), Dp.constructor-impl(4)), $statusColor, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final float AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$76$lambda$75$lambda$74$lambda$70$lambda$66$lambda$65() {
        return 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86(final boolean $isBn, final Pair $topCategory, final double $monthIncome, final State $currency$delegate, final double $monthExpense, final double $netSavings, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C592@27984L11,592@27942L62,593@28068L11,594@28154L38,596@28267L5242,590@27839L5670:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(817083613, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:590)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, (CardDefaults.$stable << 18) | 6, 62), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(2039432143, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86$lambda$85($isBn, $topCategory, $monthIncome, $currency$delegate, $monthExpense, $netSavings, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x07ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x09ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07e4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x05a9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0452  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86$lambda$85(final boolean r146, final kotlin.Pair r147, double r148, final androidx.compose.runtime.State r150, double r151, double r153, androidx.compose.foundation.layout.ColumnScope r155, androidx.compose.runtime.Composer r156, int r157) {
        /*
            Method dump skipped, instructions count: 2544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86$lambda$85(boolean, kotlin.Pair, double, androidx.compose.runtime.State, double, double, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86$lambda$85$lambda$84$lambda$83(kotlin.Pair r91, boolean r92, androidx.compose.runtime.State r93, androidx.compose.runtime.Composer r94, int r95) {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$86$lambda$85$lambda$84$lambda$83(kotlin.Pair, boolean, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$91(final boolean $isBn, final double $savingsRate, final MutableState $isAuditing$delegate, final MutableState $aiAdviceText$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C692@33776L11,692@33734L91,693@33917L11,695@34032L2948,690@33631L3349:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1314581474, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:690)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), 0.25f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-92232944, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$91$lambda$90($isBn, $savingsRate, $isAuditing$delegate, $aiAdviceText$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x054a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$91$lambda$90(boolean r94, double r95, androidx.compose.runtime.MutableState r97, androidx.compose.runtime.MutableState r98, androidx.compose.foundation.layout.ColumnScope r99, androidx.compose.runtime.Composer r100, int r101) {
        /*
            Method dump skipped, instructions count: 1548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$91$lambda$90(boolean, double, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$92(boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C752@37284L10,753@37385L11,750@37120L307:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(848720735, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:750)");
            }
            TextKt.Text--4IGK_g($isBn ? "💡 খরচ কমানোর ৩টি বাস্তবসম্মত কৌশল" : "💡 3 Actionable Cost-Cutting Tips", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnBackground-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$93(AuditTip it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getTitleEn();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$98(final String $monthName, final int $healthScore, final String $statusBadge, final State $currency$delegate, final double $monthIncome, final double $monthExpense, final double $netSavings, final double $savingsRate, final Pair $topCategory, final List $generatedTips, final boolean $isBn, final Context $context, LazyItemScope $this$item, Composer $composer, int $changed) {
        final boolean z;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C830@41035L40,832@41130L17,837@41412L11,837@41368L64,838@41451L552,831@41092L911,850@42020L41:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1282944352, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:830)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            ComposerKt.sourceInformationMarkerStart($composer, -253904687, "CC(remember):AiMonthlyReportScreen.kt#9igjgp");
            boolean changed = $composer.changed($monthName) | $composer.changed($healthScore) | $composer.changed($statusBadge) | $composer.changed($currency$delegate) | $composer.changed($monthIncome) | $composer.changed($monthExpense) | $composer.changed($netSavings) | $composer.changed($savingsRate) | $composer.changed($topCategory) | $composer.changedInstance($generatedTips) | $composer.changed($isBn) | $composer.changedInstance($context);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$98$lambda$96$lambda$95($context, $isBn, $monthName, $healthScore, $statusBadge, $monthIncome, $monthExpense, $netSavings, $savingsRate, $topCategory, $generatedTips, $currency$delegate);
                    }
                };
                z = $isBn;
                $composer.updateRememberedValue(rememberedValue);
            } else {
                z = $isBn;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) rememberedValue, SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(449552016, true, new Function3() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AiMonthlyReportScreenKt.AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$98$lambda$96$lambda$95(Context $context, boolean $isBn, String $monthName, int $healthScore, String $statusBadge, double $monthIncome, double $monthExpense, double $netSavings, double $savingsRate, Pair $topCategory, List $generatedTips, State $currency$delegate) {
        AiMonthlyReportScreen$shareReport($context, $isBn, $monthName, $healthScore, $statusBadge, $monthIncome, $monthExpense, $netSavings, $savingsRate, $topCategory, $generatedTips, $currency$delegate);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiMonthlyReportScreen$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C839@41473L193,844@41687L39,847@41907L10,845@41747L238:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(449552016, $changed, -1, "com.example.ui.screens.AiMonthlyReportScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiMonthlyReportScreen.kt:839)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g($isBn ? "সম্পূর্ণ অডিট রিপোর্ট শেয়ার করুন" : "Share Full Audit Report", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: PillarScoreChip-cf5BqRc, reason: not valid java name */
    public static final void m6PillarScoreChipcf5BqRc(final String label, final String value, final long color, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Composer $composer3 = $composer.startRestartGroup(199577399);
        ComposerKt.sourceInformation($composer3, "C(PillarScoreChip)P(1,3,0:c#ui.graphics.Color)865@42308L11,867@42389L617,863@42226L780:AiMonthlyReportScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(label) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(value) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(color) ? 256 : 128;
        }
        int i2 = i & 8;
        if (i2 != 0) {
            $dirty |= 3072;
            modifier2 = modifier;
        } else if (($changed & 3072) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            modifier4 = modifier2;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(199577399, $dirty, -1, "com.example.ui.screens.PillarScoreChip (AiMonthlyReportScreen.kt:862)");
            }
            int i3 = (($dirty >> 9) & 14) | 12582912;
            $composer2 = $composer3;
            Modifier modifier5 = modifier3;
            SurfaceKt.Surface-T9BRK9s(modifier5, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(617600252, true, new Function2() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return AiMonthlyReportScreenKt.PillarScoreChip_cf5BqRc$lambda$104(label, value, color, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), $composer2, i3, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AiMonthlyReportScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2) {
                    return AiMonthlyReportScreenKt.PillarScoreChip_cf5BqRc$lambda$105(label, value, color, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PillarScoreChip_cf5BqRc$lambda$104(java.lang.String r83, java.lang.String r84, long r85, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiMonthlyReportScreenKt.PillarScoreChip_cf5BqRc$lambda$104(java.lang.String, java.lang.String, long, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }
}
