package com.example.ui.screens;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnalyticsScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"AnalyticsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateToAiMonthlyReport", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "transactions", "", "Lcom/example/model/TransactionItem;", "currency", "Lcom/example/model/Currency;", "currentLang", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class AnalyticsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$41(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        AnalyticsScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AnalyticsScreen(final TakaPulseViewModel viewModel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object valueOf;
        double totalIncome;
        Object valueOf2;
        double totalExpense;
        Object sortedWith;
        Iterable iterable;
        Object obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToAiMonthlyReport");
        Composer $composer2 = $composer.startRestartGroup(-2112230106);
        ComposerKt.sourceInformation($composer2, "C(AnalyticsScreen)P(1)32@1274L29,33@1350L29,34@1433L29,38@1522L116,41@1662L117,46@1856L269,55@2158L1319,83@3529L6542,54@2131L7940:AnalyticsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2112230106, $dirty2, -1, "com.example.ui.screens.AnalyticsScreen (AnalyticsScreen.kt:31)");
            }
            State transactions$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getTransactions(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(AnalyticsScreen$lambda$2(currentLang$delegate), "bn");
            List<TransactionItem> AnalyticsScreen$lambda$0 = AnalyticsScreen$lambda$0(transactions$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, 1666413690, "CC(remember):AnalyticsScreen.kt#9igjgp");
            boolean changed = $composer2.changed(AnalyticsScreen$lambda$0);
            int i = 0;
            Object rememberedValue = $composer2.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                Iterable AnalyticsScreen$lambda$02 = AnalyticsScreen$lambda$0(transactions$delegate);
                Collection arrayList = new ArrayList();
                for (Object obj2 : AnalyticsScreen$lambda$02) {
                    boolean z = changed;
                    int i2 = i;
                    if (((TransactionItem) obj2).getType() == TransactionType.INCOME) {
                        arrayList.add(obj2);
                    }
                    changed = z;
                    i = i2;
                }
                Iterator it = ((List) arrayList).iterator();
                double d = 0.0d;
                while (it.hasNext()) {
                    d += ((TransactionItem) it.next()).getAmount();
                }
                valueOf = Double.valueOf(d);
                $composer2.updateRememberedValue(valueOf);
            } else {
                valueOf = rememberedValue;
            }
            double totalIncome2 = ((Number) valueOf).doubleValue();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            List<TransactionItem> AnalyticsScreen$lambda$03 = AnalyticsScreen$lambda$0(transactions$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, 1666418171, "CC(remember):AnalyticsScreen.kt#9igjgp");
            boolean changed2 = $composer2.changed(AnalyticsScreen$lambda$03);
            int i3 = 0;
            Object rememberedValue2 = $composer2.rememberedValue();
            if (changed2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                Iterable AnalyticsScreen$lambda$04 = AnalyticsScreen$lambda$0(transactions$delegate);
                totalIncome = totalIncome2;
                Collection arrayList2 = new ArrayList();
                Iterable iterable2 = AnalyticsScreen$lambda$04;
                for (Object obj3 : iterable2) {
                    Iterable iterable3 = iterable2;
                    boolean z2 = changed2;
                    int i4 = i3;
                    if (((TransactionItem) obj3).getType() == TransactionType.EXPENSE) {
                        arrayList2.add(obj3);
                    }
                    iterable2 = iterable3;
                    changed2 = z2;
                    i3 = i4;
                }
                Iterator it2 = ((List) arrayList2).iterator();
                double d2 = 0.0d;
                while (it2.hasNext()) {
                    d2 += ((TransactionItem) it2.next()).getAmount();
                }
                valueOf2 = Double.valueOf(d2);
                $composer2.updateRememberedValue(valueOf2);
            } else {
                totalIncome = totalIncome2;
                valueOf2 = rememberedValue2;
            }
            double totalExpense2 = ((Number) valueOf2).doubleValue();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final double netSavings = totalIncome - totalExpense2;
            List<TransactionItem> AnalyticsScreen$lambda$05 = AnalyticsScreen$lambda$0(transactions$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, 1666424531, "CC(remember):AnalyticsScreen.kt#9igjgp");
            boolean changed3 = $composer2.changed(AnalyticsScreen$lambda$05);
            int i5 = 0;
            Object rememberedValue3 = $composer2.rememberedValue();
            if (changed3 || rememberedValue3 == Composer.Companion.getEmpty()) {
                Iterable AnalyticsScreen$lambda$06 = AnalyticsScreen$lambda$0(transactions$delegate);
                totalExpense = totalExpense2;
                Collection arrayList3 = new ArrayList();
                Iterable iterable4 = AnalyticsScreen$lambda$06;
                for (Object obj4 : iterable4) {
                    Iterable iterable5 = iterable4;
                    boolean z3 = changed3;
                    int i6 = i5;
                    if (((TransactionItem) obj4).getType() == TransactionType.EXPENSE) {
                        arrayList3.add(obj4);
                    }
                    iterable4 = iterable5;
                    changed3 = z3;
                    i5 = i6;
                }
                Iterable iterable6 = (List) arrayList3;
                int i7 = 0;
                Map linkedHashMap = new LinkedHashMap();
                Iterable iterable7 = iterable6;
                for (Object obj5 : iterable7) {
                    Iterable iterable8 = iterable6;
                    String categoryName = ((TransactionItem) obj5).getCategoryName();
                    Map map = linkedHashMap;
                    int i8 = i7;
                    Object obj6 = map.get(categoryName);
                    if (obj6 == null) {
                        obj = new ArrayList();
                        iterable = iterable7;
                        map.put(categoryName, obj);
                    } else {
                        iterable = iterable7;
                        obj = obj6;
                    }
                    ((List) obj).add(obj5);
                    iterable6 = iterable8;
                    linkedHashMap = map;
                    i7 = i8;
                    iterable7 = iterable;
                }
                Map map2 = linkedHashMap;
                int i9 = 0;
                Map linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
                Map map3 = map2;
                for (Object obj7 : map3.entrySet()) {
                    int i10 = i9;
                    Object key = ((Map.Entry) obj7).getKey();
                    Iterator it3 = ((List) ((Map.Entry) obj7).getValue()).iterator();
                    double d3 = 0.0d;
                    while (it3.hasNext()) {
                        d3 += ((TransactionItem) it3.next()).getAmount();
                    }
                    linkedHashMap2.put(key, Double.valueOf(d3));
                    map3 = map3;
                    i9 = i10;
                }
                sortedWith = CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap2), new Comparator() { // from class: com.example.ui.screens.AnalyticsScreenKt$AnalyticsScreen$lambda$14$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues((Double) ((Pair) t2).getSecond(), (Double) ((Pair) t).getSecond());
                    }
                });
                $composer2.updateRememberedValue(sortedWith);
            } else {
                totalExpense = totalExpense2;
                sortedWith = rememberedValue3;
            }
            final List categoryExpenses = (List) sortedWith;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final double totalIncome3 = totalIncome;
            final double totalExpense3 = totalExpense;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-877042718, true, new Function2() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj8, Object obj9) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$18(isBn, function0, (Composer) obj8, ((Integer) obj9).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-191893833, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj8, Object obj9, Object obj10) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$40(isBn, currency$delegate, netSavings, totalIncome3, totalExpense3, categoryExpenses, (PaddingValues) obj8, (Composer) obj9, ((Integer) obj10).intValue());
                }
            }, $composer2, 54), $composer2, 806879280, 445);
            $composer2 = $composer2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj8, Object obj9) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$41(viewModel, function0, $changed, (Composer) obj8, ((Integer) obj9).intValue());
                }
            });
        }
    }

    private static final List<TransactionItem> AnalyticsScreen$lambda$0(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    private static final Currency AnalyticsScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String AnalyticsScreen$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$18(final boolean $isBn, final Function0 $onNavigateToAiMonthlyReport, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C57@2207L262,64@2497L859,79@3401L52,56@2172L1295:AnalyticsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-877042718, $changed, -1, "com.example.ui.screens.AnalyticsScreen.<anonymous> (AnalyticsScreen.kt:56)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(-974644570, true, new Function2() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$18$lambda$15($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-666371183, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$18$lambda$17($onNavigateToAiMonthlyReport, $isBn, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 3078, 182);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$18$lambda$15(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C58@2229L222:AnalyticsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-974644570, $changed, -1, "com.example.ui.screens.AnalyticsScreen.<anonymous>.<anonymous> (AnalyticsScreen.kt:58)");
            }
            TextKt.Text--4IGK_g($isBn ? "আর্থিক বিশ্লেষণ ও চার্ট" : "Financial Analytics", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$18$lambda$17(Function0 $onNavigateToAiMonthlyReport, final boolean $isBn, RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation($composer, "C67@2649L181,73@3006L332,65@2519L819:AnalyticsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-666371183, $changed, -1, "com.example.ui.screens.AnalyticsScreen.<anonymous>.<anonymous> (AnalyticsScreen.kt:65)");
            }
            ButtonKt.FilledTonalButton($onNavigateToAiMonthlyReport, TestTagKt.testTag(PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null), "open_ai_audit_btn"), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12)), ButtonDefaults.INSTANCE.filledTonalButtonColors-ro_MJ88(ColorKt.getRoyalPurpleContainer(), ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 54, 12), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(232547199, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$18$lambda$17$lambda$16($isBn, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$18$lambda$17$lambda$16(boolean $isBn, RowScope $this$FilledTonalButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$FilledTonalButton, "$this$FilledTonalButton");
        ComposerKt.sourceInformation($composer, "C74@3032L105,75@3162L39,76@3226L90:AnalyticsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(232547199, $changed, -1, "com.example.ui.screens.AnalyticsScreen.<anonymous>.<anonymous>.<anonymous> (AnalyticsScreen.kt:74)");
            }
            IconKt.Icon-ww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g($isBn ? "এআই অডিট" : "AI Audit", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AnalyticsScreen$lambda$40(final boolean r28, final androidx.compose.runtime.State r29, final double r30, final double r32, final double r34, final java.util.List r36, androidx.compose.foundation.layout.PaddingValues r37, androidx.compose.runtime.Composer r38, int r39) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AnalyticsScreenKt.AnalyticsScreen$lambda$40(boolean, androidx.compose.runtime.State, double, double, double, java.util.List, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$40$lambda$39$lambda$38(final boolean $isBn, final double $netSavings, final State $currency$delegate, final double $totalIncome, final double $totalExpense, final List $categoryExpenses, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1647253579, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AnalyticsScreenKt.AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$28($isBn, $netSavings, $currency$delegate, $totalIncome, $totalExpense, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(146859202, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda8
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AnalyticsScreenKt.AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$37($isBn, $categoryExpenses, $totalExpense, $currency$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$28(final boolean $isBn, final double $netSavings, final State $currency$delegate, final double $totalIncome, final double $totalExpense, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C97@4095L40,98@4154L3048,94@3906L3296:AnalyticsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1647253579, $changed, -1, "com.example.ui.screens.AnalyticsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnalyticsScreen.kt:94)");
            }
            CardKt.Card(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), "analytics_net_card"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1208363331, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$28$lambda$27($isBn, $netSavings, $currency$delegate, $totalIncome, $totalExpense, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0af9  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0b05  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0b3c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0ba1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0c8a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0ba4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0b0b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x09e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x099a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x06e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x056d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0432 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0731  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x085d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0896  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x09cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$28$lambda$27(boolean r132, double r133, androidx.compose.runtime.State r135, double r136, double r138, androidx.compose.foundation.layout.ColumnScope r140, androidx.compose.runtime.Composer r141, int r142) {
        /*
            Method dump skipped, instructions count: 3216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AnalyticsScreenKt.AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$28$lambda$27(boolean, double, androidx.compose.runtime.State, double, double, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$37(final boolean $isBn, final List $categoryExpenses, final double $totalExpense, final State $currency$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C153@7495L40,154@7554L2487,150@7300L2741:AnalyticsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(146859202, $changed, -1, "com.example.ui.screens.AnalyticsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AnalyticsScreen.kt:150)");
            }
            CardKt.Card(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), "analytics_breakdown_card"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(383110836, true, new Function3() { // from class: com.example.ui.screens.AnalyticsScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AnalyticsScreenKt.AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36($isBn, $categoryExpenses, $totalExpense, $currency$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(boolean r138, java.util.List r139, double r140, androidx.compose.runtime.State r142, androidx.compose.foundation.layout.ColumnScope r143, androidx.compose.runtime.Composer r144, int r145) {
        /*
            Method dump skipped, instructions count: 1714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AnalyticsScreenKt.AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36(boolean, java.util.List, double, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final float AnalyticsScreen$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33$lambda$32$lambda$31(float $fraction) {
        return $fraction;
    }
}
