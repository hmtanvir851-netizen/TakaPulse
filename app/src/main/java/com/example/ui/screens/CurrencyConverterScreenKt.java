package com.example.ui.screens;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.example.model.Currencies;
import com.example.model.Currency;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* compiled from: CurrencyConverterScreen.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"CurrencyConverterScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "currentCurrency", "Lcom/example/model/Currency;", "currentLang", "", "amountText", "fromCurrency", "toCurrency"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class CurrencyConverterScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$33(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        CurrencyConverterScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CurrencyConverterScreen(final TakaPulseViewModel viewModel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(-684136044);
        ComposerKt.sourceInformation($composer2, "C(CurrencyConverterScreen)P(1)31@1239L29,32@1322L29,35@1410L34,36@1469L79,37@1571L79,60@2310L683,78@3045L7188,59@2283L7950:CurrencyConverterScreen.kt#2thlc2");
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
                ComposerKt.traceEventStart(-684136044, $dirty2, -1, "com.example.ui.screens.CurrencyConverterScreen (CurrencyConverterScreen.kt:30)");
            }
            FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(CurrencyConverterScreen$lambda$1(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, -324729962, "CC(remember):CurrencyConverterScreen.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default("100", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            final MutableState amountText$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -324728029, "CC(remember):CurrencyConverterScreen.kt#9igjgp");
            Object rememberedValue2 = $composer2.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                Currency findByCode = Currencies.INSTANCE.findByCode("USD");
                if (findByCode == null) {
                    findByCode = Currencies.INSTANCE.getDEFAULT();
                }
                obj2 = SnapshotStateKt.mutableStateOf$default(findByCode, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue2;
            }
            final MutableState fromCurrency$delegate = (MutableState) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, -324724765, "CC(remember):CurrencyConverterScreen.kt#9igjgp");
            Object rememberedValue3 = $composer2.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                Currency findByCode2 = Currencies.INSTANCE.findByCode("BDT");
                if (findByCode2 == null) {
                    findByCode2 = Currencies.INSTANCE.getDEFAULT();
                }
                obj3 = SnapshotStateKt.mutableStateOf$default(findByCode2, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj3);
            } else {
                obj3 = rememberedValue3;
            }
            final MutableState toCurrency$delegate = (MutableState) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Map ratesToUsd = MapsKt.mapOf(new Pair[]{TuplesKt.to("USD", Double.valueOf(1.0d)), TuplesKt.to("BDT", Double.valueOf(121.5d)), TuplesKt.to("EUR", Double.valueOf(0.92d)), TuplesKt.to("GBP", Double.valueOf(0.79d)), TuplesKt.to("INR", Double.valueOf(86.8d)), TuplesKt.to("SAR", Double.valueOf(3.75d)), TuplesKt.to("AED", Double.valueOf(3.67d)), TuplesKt.to("MYR", Double.valueOf(4.45d)), TuplesKt.to("SGD", Double.valueOf(1.34d)), TuplesKt.to("CAD", Double.valueOf(1.4d))});
            Double doubleOrNull = StringsKt.toDoubleOrNull(CurrencyConverterScreen$lambda$3(amountText$delegate));
            double inputAmount = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
            Double d = (Double) ratesToUsd.get(CurrencyConverterScreen$lambda$6(fromCurrency$delegate).getCode());
            double fromRate = d != null ? d.doubleValue() : 1.0d;
            Double d2 = (Double) ratesToUsd.get(CurrencyConverterScreen$lambda$9(toCurrency$delegate).getCode());
            double toRate = d2 != null ? d2.doubleValue() : 121.5d;
            final double convertedAmount = fromRate > 0.0d ? (inputAmount / fromRate) * toRate : 0.0d;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1947506608, true, new Function2() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj4, Object obj5) {
                    return CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$13(isBn, function0, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-138172123, true, new Function3() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$32(isBn, amountText$delegate, fromCurrency$delegate, toCurrency$delegate, convertedAmount, ratesToUsd, (PaddingValues) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), $composer2, 806879280, 445);
            $composer2 = $composer2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj4, Object obj5) {
                    return CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$33(viewModel, function0, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final Currency CurrencyConverterScreen$lambda$0(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String CurrencyConverterScreen$lambda$1(State<String> state) {
        return (String) state.getValue();
    }

    private static final String CurrencyConverterScreen$lambda$3(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final Currency CurrencyConverterScreen$lambda$6(MutableState<Currency> mutableState) {
        return (Currency) ((State) mutableState).getValue();
    }

    private static final Currency CurrencyConverterScreen$lambda$9(MutableState<Currency> mutableState) {
        return (Currency) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$13(final boolean $isBn, final Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C62@2359L269,69@2663L209,74@2917L52,61@2324L659:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1947506608, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous> (CurrencyConverterScreen.kt:61)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(-268691692, true, new Function2() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$13$lambda$11($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1084738922, true, new Function2() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$13$lambda$12($onNavigateBack, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 390, 186);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$13$lambda$11(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C63@2381L229:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-268691692, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:63)");
            }
            TextKt.Text--4IGK_g($isBn ? "মুদ্রা রূপান্তর ও এক্সচেঞ্জ রেট" : "Currency Converter", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$13$lambda$12(Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C70@2685L169:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1084738922, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:70)");
            }
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$CurrencyConverterScreenKt.INSTANCE.getLambda$80252787$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CurrencyConverterScreen$lambda$32(final boolean r56, final androidx.compose.runtime.MutableState r57, final androidx.compose.runtime.MutableState r58, final androidx.compose.runtime.MutableState r59, final double r60, final java.util.Map r62, androidx.compose.foundation.layout.PaddingValues r63, androidx.compose.runtime.Composer r64, int r65) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$32(boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, double, java.util.Map, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26(final boolean r67, final androidx.compose.runtime.MutableState r68, final androidx.compose.runtime.MutableState r69, final androidx.compose.runtime.MutableState r70, final double r71, androidx.compose.foundation.layout.ColumnScope r73, androidx.compose.runtime.Composer r74, int r75) {
        /*
            Method dump skipped, instructions count: 1377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.CurrencyConverterScreenKt.CurrencyConverterScreen$lambda$32$lambda$31$lambda$26(boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, double, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$15$lambda$14(MutableState $amountText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $amountText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$16(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C104@4098L38:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(564823453, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:104)");
            }
            TextKt.Text--4IGK_g($isBn ? "পরিমাণ" : "Amount", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$17(MutableState $fromCurrency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C105@4175L31:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1346323604, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:105)");
            }
            TextKt.Text--4IGK_g(CurrencyConverterScreen$lambda$6($fromCurrency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$22$lambda$18(MutableState $fromCurrency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C123@5014L314:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1433579458, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:123)");
            }
            TextKt.Text--4IGK_g(CurrencyConverterScreen$lambda$6($fromCurrency$delegate).getCode() + " (" + CurrencyConverterScreen$lambda$6($fromCurrency$delegate).getSymbol() + ")", PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), ColorKt.getTakaPulseRoyalPurple(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 197040, 0, 131032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$22$lambda$20$lambda$19(MutableState $fromCurrency$delegate, MutableState $toCurrency$delegate) {
        Currency temp = CurrencyConverterScreen$lambda$6($fromCurrency$delegate);
        $fromCurrency$delegate.setValue(CurrencyConverterScreen$lambda$9($toCurrency$delegate));
        $toCurrency$delegate.setValue(temp);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$22$lambda$21(MutableState $toCurrency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C147@6141L310:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1896678535, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:147)");
            }
            TextKt.Text--4IGK_g(CurrencyConverterScreen$lambda$9($toCurrency$delegate).getCode() + " (" + CurrencyConverterScreen$lambda$9($toCurrency$delegate).getSymbol() + ")", PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14)), ColorKt.getTakaPulseRoyalPurple(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 197040, 0, 131032);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$26$lambda$25$lambda$24(boolean $isBn, double $convertedAmount, MutableState $toCurrency$delegate, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C164@6899L749:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(897928949, $changed, -1, "com.example.ui.screens.CurrencyConverterScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CurrencyConverterScreen.kt:164)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                $composer.createNode(constructor);
            } else {
                $composer.useNode();
            }
            Composer composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1790647342, "C165@6972L233,170@7234L40,171@7303L319:CurrencyConverterScreen.kt#2thlc2");
            TextKt.Text--4IGK_g($isBn ? "রূপান্তরিত ফলাফল:" : "Converted Result:", (Modifier) null, ColorKt.getSlateSubText(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3456, 0, 131058);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            String symbol = CurrencyConverterScreen$lambda$9($toCurrency$delegate).getSymbol();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%,.2f", Arrays.copyOf(new Object[]{Double.valueOf($convertedAmount)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            TextKt.Text--4IGK_g(symbol + " " + format, (Modifier) null, ColorKt.getTakaPulseRoyalPurple(), TextUnitKt.getSp(26), (FontStyle) null, FontWeight.Companion.getExtraBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 200064, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurrencyConverterScreen$lambda$32$lambda$31$lambda$30$lambda$29(Map $ratesToUsd, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : $ratesToUsd.entrySet()) {
            if (!Intrinsics.areEqual((String) entry.getKey(), "BDT")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        final List list = MapsKt.toList(linkedHashMap);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$CurrencyConverterScreen$lambda$32$lambda$31$lambda$30$lambda$29$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m28invoke((Pair<? extends String, ? extends Double>) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m28invoke(Pair<? extends String, ? extends Double> pair) {
                return null;
            }
        };
        $this$LazyColumn.items(list.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$CurrencyConverterScreen$lambda$32$lambda$31$lambda$30$lambda$29$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(list.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$CurrencyConverterScreen$lambda$32$lambda$31$lambda$30$lambda$29$$inlined$items$default$4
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
                Pair pair = (Pair) list.get(it);
                $composer.startReplaceGroup(1173954978);
                ComposerKt.sourceInformation($composer, "C*203@8675L40,204@8738L1447,200@8504L1681:CurrencyConverterScreen.kt#2thlc2");
                final String str = (String) pair.component1();
                final double doubleValue = 121.5d / ((Number) pair.component2()).doubleValue();
                CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(86724201, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.CurrencyConverterScreenKt$CurrencyConverterScreen$2$1$2$1$2$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x01cf  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x01db  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x02ff  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x030b  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0342  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x04e3  */
                    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:50:0x0358 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:51:0x0311  */
                    /* JADX WARN: Removed duplicated region for block: B:54:0x01e1  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(androidx.compose.foundation.layout.ColumnScope r89, androidx.compose.runtime.Composer r90, int r91) {
                        /*
                            Method dump skipped, instructions count: 1255
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.CurrencyConverterScreenKt$CurrencyConverterScreen$2$1$2$1$2$1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
                    }
                }, $composer, 54), $composer, 196614, 24);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }
}
