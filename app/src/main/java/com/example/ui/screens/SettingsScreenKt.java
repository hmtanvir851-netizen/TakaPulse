package com.example.ui.screens;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AutoAwesomeKt;
import androidx.compose.material.icons.filled.AutorenewKt;
import androidx.compose.material.icons.filled.CurrencyExchangeKt;
import androidx.compose.material.icons.filled.PieChartKt;
import androidx.compose.material.icons.filled.ReceiptLongKt;
import androidx.compose.material.icons.filled.SavingsKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.model.Currency;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsScreen.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001ai\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000b\u001a3\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0013¨\u0006\u0014²\u0006\n\u0010\u0015\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0019X\u008a\u008e\u0002"}, d2 = {"SettingsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateToRecurring", "Lkotlin/Function0;", "onNavigateToSavingsGoals", "onNavigateToReceiptScanner", "onNavigateToAiMonthlyReport", "onNavigateToCurrencyConverter", "onNavigateToBudgets", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SettingsNavigationItem", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "title", "", "subtitle", "onClick", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "currentLang", "currency", "Lcom/example/model/Currency;", "isPinEnabled", "", "isBiometricEnabled", "userName", "userEmail", "showCurrencyDialog", "showLanguageDialog"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class SettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsNavigationItem$lambda$74(ImageVector imageVector, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        SettingsNavigationItem(imageVector, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$71(TakaPulseViewModel takaPulseViewModel, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int i, Composer composer, int i2) {
        SettingsScreen(takaPulseViewModel, function0, function02, function03, function04, function05, function06, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SettingsScreen(final TakaPulseViewModel viewModel, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final Function0<Unit> function06, Composer $composer, final int $changed) {
        Object obj;
        String str;
        Composer $composer2;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateToRecurring");
        Intrinsics.checkNotNullParameter(function02, "onNavigateToSavingsGoals");
        Intrinsics.checkNotNullParameter(function03, "onNavigateToReceiptScanner");
        Intrinsics.checkNotNullParameter(function04, "onNavigateToAiMonthlyReport");
        Intrinsics.checkNotNullParameter(function05, "onNavigateToCurrencyConverter");
        Intrinsics.checkNotNullParameter(function06, "onNavigateToBudgets");
        Composer $composer3 = $composer.startRestartGroup(-1721053372);
        ComposerKt.sourceInformation($composer3, "C(SettingsScreen)P(6,4,5,3!1,2)39@1557L29,40@1633L29,41@1710L29,42@1799L29,43@1868L29,44@1939L29,47@2035L34,48@2100L34,51@2167L425,64@2644L9289,50@2140L9793:SettingsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function02) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function03) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function04) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function05) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function06) ? 1048576 : 524288;
        }
        if ((599187 & $dirty) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1721053372, $dirty, -1, "com.example.ui.screens.SettingsScreen (SettingsScreen.kt:38)");
            }
            final State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer3, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer3, 0, 7);
            final State isPinEnabled$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.isPinEnabled(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer3, 0, 7);
            FlowExtKt.collectAsStateWithLifecycle(viewModel.isBiometricEnabled(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer3, 0, 7);
            final State userName$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUserName(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer3, 0, 7);
            final State userEmail$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getUserEmail(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer3, 0, 7);
            final boolean isBn = Intrinsics.areEqual(SettingsScreen$lambda$0(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer3, -369852858, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(rememberedValue);
            }
            final MutableState showCurrencyDialog$delegate = (MutableState) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -369850778, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj);
            } else {
                obj = rememberedValue2;
            }
            final MutableState showLanguageDialog$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1626120704, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj4, Object obj5) {
                    return SettingsScreenKt.SettingsScreen$lambda$13(isBn, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer3, 54), (Function2) null, (Function2) null, (Function2) null, 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1315637973, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return SettingsScreenKt.SettingsScreen$lambda$42(userName$delegate, isBn, userEmail$delegate, function02, function0, function06, function05, function04, function03, currency$delegate, isPinEnabled$delegate, viewModel, showLanguageDialog$delegate, showCurrencyDialog$delegate, (PaddingValues) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer3, 54), $composer3, 806879280, 445);
            if (SettingsScreen$lambda$7(showCurrencyDialog$delegate)) {
                $composer3.startReplaceGroup(1429368412);
                ComposerKt.sourceInformation($composer3, "238@12017L30,267@13676L129,239@12069L97,240@12187L1459,237@11973L1842");
                str = "CC(remember):SettingsScreen.kt#9igjgp";
                ComposerKt.sourceInformationMarkerStart($composer3, -369533438, str);
                Object rememberedValue3 = $composer3.rememberedValue();
                if (rememberedValue3 == Composer.Companion.getEmpty()) {
                    obj3 = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda8
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$44$lambda$43(showCurrencyDialog$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(obj3);
                } else {
                    obj3 = rememberedValue3;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj3, ComposableLambdaKt.rememberComposableLambda(380293969, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj4, Object obj5) {
                        return SettingsScreenKt.SettingsScreen$lambda$48(showCurrencyDialog$delegate, isBn, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer3, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-399419051, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj4, Object obj5) {
                        return SettingsScreenKt.SettingsScreen$lambda$49(isBn, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(-1668089130, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj4, Object obj5) {
                        return SettingsScreenKt.SettingsScreen$lambda$56(viewModel, showCurrencyDialog$delegate, currency$delegate, isBn, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1769526, 0, 16284);
            } else {
                str = "CC(remember):SettingsScreen.kt#9igjgp";
                $composer3.startReplaceGroup(1417442526);
            }
            $composer3.endReplaceGroup();
            if (SettingsScreen$lambda$10(showLanguageDialog$delegate)) {
                $composer3.startReplaceGroup(1431239169);
                ComposerKt.sourceInformation($composer3, "275@13905L30,304@15495L129,276@13957L88,277@14066L1399,274@13861L1773");
                ComposerKt.sourceInformationMarkerStart($composer3, -369473022, str);
                Object rememberedValue4 = $composer3.rememberedValue();
                if (rememberedValue4 == Composer.Companion.getEmpty()) {
                    obj2 = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return SettingsScreenKt.SettingsScreen$lambda$58$lambda$57(showLanguageDialog$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(obj2);
                } else {
                    obj2 = rememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj2, ComposableLambdaKt.rememberComposableLambda(1438464122, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke(Object obj4, Object obj5) {
                        return SettingsScreenKt.SettingsScreen$lambda$62(showLanguageDialog$delegate, isBn, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer3, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-541438594, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj4, Object obj5) {
                        return SettingsScreenKt.SettingsScreen$lambda$63(isBn, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(37327551, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke(Object obj4, Object obj5) {
                        return SettingsScreenKt.SettingsScreen$lambda$70(viewModel, showLanguageDialog$delegate, currentLang$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1769526, 0, 16284);
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
                $composer2.startReplaceGroup(1417442526);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj4, Object obj5) {
                    return SettingsScreenKt.SettingsScreen$lambda$71(viewModel, function0, function02, function03, function04, function05, function06, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final String SettingsScreen$lambda$0(State<String> state) {
        return (String) state.getValue();
    }

    private static final Currency SettingsScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final boolean SettingsScreen$lambda$2(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final String SettingsScreen$lambda$4(State<String> state) {
        return (String) state.getValue();
    }

    private static final String SettingsScreen$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean SettingsScreen$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SettingsScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SettingsScreen$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SettingsScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$13(final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C53@2216L255,60@2516L52,52@2181L401:SettingsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1626120704, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:52)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(-1105724220, true, new Function2() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda29
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreenKt.SettingsScreen$lambda$13$lambda$12($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, (Function2) null, (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 6, 190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$13$lambda$12(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C54@2238L215:SettingsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1105724220, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:54)");
            }
            TextKt.Text--4IGK_g($isBn ? "সেটিংস ও প্রোফাইল" : "Settings & Profile", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$42(final androidx.compose.runtime.State r33, final boolean r34, final androidx.compose.runtime.State r35, final kotlin.jvm.functions.Function0 r36, final kotlin.jvm.functions.Function0 r37, final kotlin.jvm.functions.Function0 r38, final kotlin.jvm.functions.Function0 r39, final kotlin.jvm.functions.Function0 r40, final kotlin.jvm.functions.Function0 r41, final androidx.compose.runtime.State r42, final androidx.compose.runtime.State r43, final com.example.viewmodel.TakaPulseViewModel r44, final androidx.compose.runtime.MutableState r45, final androidx.compose.runtime.MutableState r46, androidx.compose.foundation.layout.PaddingValues r47, androidx.compose.runtime.Composer r48, int r49) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$42(androidx.compose.runtime.State, boolean, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.State, androidx.compose.runtime.State, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40(final State $userName$delegate, final boolean $isBn, final State $userEmail$delegate, final Function0 $onNavigateToSavingsGoals, final Function0 $onNavigateToRecurring, final Function0 $onNavigateToBudgets, final Function0 $onNavigateToCurrencyConverter, final Function0 $onNavigateToAiMonthlyReport, final Function0 $onNavigateToReceiptScanner, final MutableState $showLanguageDialog$delegate, final State $currency$delegate, final MutableState $showCurrencyDialog$delegate, final TakaPulseViewModel $viewModel, final State $isPinEnabled$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(658586729, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda18
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22($userName$delegate, $isBn, $userEmail$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(2004983520, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda19
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$23($isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1493971361, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda20
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$26($isBn, $onNavigateToSavingsGoals, $onNavigateToRecurring, $onNavigateToBudgets, $onNavigateToCurrencyConverter, $onNavigateToAiMonthlyReport, $onNavigateToReceiptScanner, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(982959202, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda21
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$27($isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(471947043, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda23
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39($isBn, $showLanguageDialog$delegate, $currency$delegate, $showCurrencyDialog$delegate, $viewModel, $isPinEnabled$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22(final State $userName$delegate, final boolean $isBn, final State $userEmail$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C78@3214L40,79@3273L1678,75@3026L1925:SettingsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(658586729, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:75)");
            }
            CardKt.Card(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), "user_profile_card"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-325153061, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22$lambda$21($userName$delegate, $isBn, $userEmail$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0241  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22$lambda$21(final androidx.compose.runtime.State r71, boolean r72, androidx.compose.runtime.State r73, androidx.compose.foundation.layout.ColumnScope r74, androidx.compose.runtime.Composer r75, int r76) {
        /*
            Method dump skipped, instructions count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22$lambda$21(androidx.compose.runtime.State, boolean, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22$lambda$21$lambda$20$lambda$16(androidx.compose.runtime.State r49, androidx.compose.runtime.Composer r50, int r51) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$22$lambda$21$lambda$20$lambda$16(androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$23(boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C118@5039L307:SettingsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2004983520, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:118)");
            }
            String str = $isBn ? "স্মার্ট ফিচারসমূহ" : "Smart Features";
            String str2 = str;
            TextKt.Text--4IGK_g(str2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(4), Dp.constructor-impl(6), 0.0f, 0.0f, 12, (Object) null), ColorKt.getSlateSubText(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 200112, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$26(final boolean $isBn, final Function0 $onNavigateToSavingsGoals, final Function0 $onNavigateToRecurring, final Function0 $onNavigateToBudgets, final Function0 $onNavigateToCurrencyConverter, final Function0 $onNavigateToAiMonthlyReport, final Function0 $onNavigateToReceiptScanner, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C131@5556L40,132@5615L3160,128@5397L3378:SettingsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1493971361, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:128)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1012838291, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$26$lambda$25($isBn, $onNavigateToSavingsGoals, $onNavigateToRecurring, $onNavigateToBudgets, $onNavigateToCurrencyConverter, $onNavigateToAiMonthlyReport, $onNavigateToReceiptScanner, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$26$lambda$25(boolean $isBn, Function0 $onNavigateToSavingsGoals, Function0 $onNavigateToRecurring, Function0 $onNavigateToBudgets, Function0 $onNavigateToCurrencyConverter, Function0 $onNavigateToAiMonthlyReport, Function0 $onNavigateToReceiptScanner, ColumnScope $this$Card, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C133@5637L3120:SettingsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1012838291, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:133)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((0 << 3) & 112) << 6) & 896) | 6;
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
            int i3 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 751081537, "C134@5670L393,140@6088L90,141@6203L392,147@6620L90,148@6735L379,154@7139L90,155@7254L416,161@7695L90,162@7810L391,168@8226L90,169@8341L394:SettingsScreen.kt#2thlc2");
            SettingsNavigationItem(SavingsKt.getSavings(Icons.INSTANCE.getDefault()), $isBn ? "সঞ্চয় লক্ষ্য (Savings Goals)" : "Savings Goals", $isBn ? "নির্দিষ্ট লক্ষ্য পূরণে সঞ্চয় হিসাব" : "Track and reach your targets", $onNavigateToSavingsGoals, $composer, 0);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, ColorKt.getCardBorderGray(), $composer, 390, 2);
            SettingsNavigationItem(AutorenewKt.getAutorenew(Icons.INSTANCE.getDefault()), $isBn ? "বিল ও সাবস্ক্রিপশন (Recurring)" : "Recurring Bills", $isBn ? "নিয়মিত খরচ ও রিমাইন্ডার" : "Automatic monthly utility reminders", $onNavigateToRecurring, $composer, 0);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, ColorKt.getCardBorderGray(), $composer, 390, 2);
            SettingsNavigationItem(PieChartKt.getPieChart(Icons.INSTANCE.getDefault()), $isBn ? "বাজেট প্ল্যানার (Budgets)" : "Budget Planner", $isBn ? "ক্যাটাগরি ভিত্তিক খরচের সীমা" : "Set monthly category limits", $onNavigateToBudgets, $composer, 0);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, ColorKt.getCardBorderGray(), $composer, 390, 2);
            SettingsNavigationItem(CurrencyExchangeKt.getCurrencyExchange(Icons.INSTANCE.getDefault()), $isBn ? "মুদ্রা রূপান্তর ও রেট" : "Currency Converter", $isBn ? "রিয়েলটাইম এক্সচেঞ্জ ও রেমিট্যান্স রেট" : "Realtime exchange & remittance rates", $onNavigateToCurrencyConverter, $composer, 0);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, ColorKt.getCardBorderGray(), $composer, 390, 2);
            SettingsNavigationItem(AutoAwesomeKt.getAutoAwesome(Icons.INSTANCE.getDefault()), $isBn ? "এআই অডিট ও পরামর্শ" : "AI Financial Audit", $isBn ? "মাসিক ব্যয়ের স্মার্ট বিশ্লেষণ" : "Monthly spending health check", $onNavigateToAiMonthlyReport, $composer, 0);
            DividerKt.HorizontalDivider-9IZ8Weo(PaddingKt.padding-VpY3zN4$default(Modifier.Companion, Dp.constructor-impl(16), 0.0f, 2, (Object) null), 0.0f, ColorKt.getCardBorderGray(), $composer, 390, 2);
            SettingsNavigationItem(ReceiptLongKt.getReceiptLong(Icons.INSTANCE.getDefault()), $isBn ? "রসিদ ও মেমো স্ক্যানার" : "Receipt Scanner", $isBn ? "ছবি থেকে স্বয়ংক্রিয় খরচ এন্ট্রি" : "Smart scan receipts via camera", $onNavigateToReceiptScanner, $composer, 0);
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
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$27(boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C181@8857L306:SettingsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(982959202, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:181)");
            }
            String str = $isBn ? "অ্যাপ পছন্দসমূহ" : "App Preferences";
            String str2 = str;
            TextKt.Text--4IGK_g(str2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(4), Dp.constructor-impl(6), 0.0f, 0.0f, 12, (Object) null), ColorKt.getSlateSubText(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 200112, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39(final boolean $isBn, final MutableState $showLanguageDialog$delegate, final State $currency$delegate, final MutableState $showCurrencyDialog$delegate, final TakaPulseViewModel $viewModel, final State $isPinEnabled$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C194@9373L40,195@9432L2471,191@9214L2689:SettingsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(471947043, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:191)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-9186027, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda32
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38($isBn, $showLanguageDialog$delegate, $currency$delegate, $showCurrencyDialog$delegate, $viewModel, $isPinEnabled$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0489 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38(boolean r125, final androidx.compose.runtime.MutableState r126, androidx.compose.runtime.State r127, final androidx.compose.runtime.MutableState r128, final com.example.viewmodel.TakaPulseViewModel r129, androidx.compose.runtime.State r130, androidx.compose.foundation.layout.ColumnScope r131, androidx.compose.runtime.Composer r132, int r133) {
        /*
            Method dump skipped, instructions count: 1937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38(boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.MutableState, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$29$lambda$28(MutableState $showLanguageDialog$delegate) {
        SettingsScreen$lambda$11($showLanguageDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$31$lambda$30(MutableState $showCurrencyDialog$delegate) {
        SettingsScreen$lambda$8($showCurrencyDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$42$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(TakaPulseViewModel $viewModel, boolean it) {
        $viewModel.togglePinLock(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$44$lambda$43(MutableState $showCurrencyDialog$delegate) {
        SettingsScreen$lambda$8($showCurrencyDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$49(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C239@12071L93:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-399419051, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:239)");
            }
            TextKt.Text--4IGK_g($isBn ? "কারেন্সি নির্বাচন করুন" : "Select Currency", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0273  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$56(com.example.viewmodel.TakaPulseViewModel r47, final androidx.compose.runtime.MutableState r48, final androidx.compose.runtime.State r49, final boolean r50, androidx.compose.runtime.Composer r51, int r52) {
        /*
            Method dump skipped, instructions count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$56(com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$56$lambda$55$lambda$54$lambda$51$lambda$50(TakaPulseViewModel $viewModel, Currency $curr, MutableState $showCurrencyDialog$delegate) {
        $viewModel.setCurrency($curr.getCode());
        SettingsScreen$lambda$8($showCurrencyDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$56$lambda$55$lambda$54$lambda$53(com.example.model.Currency r51, boolean r52, androidx.compose.runtime.State r53, androidx.compose.runtime.Composer r54, int r55) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$56$lambda$55$lambda$54$lambda$53(com.example.model.Currency, boolean, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$48(final MutableState $showCurrencyDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C268@13715L30,268@13747L44,268@13694L97:SettingsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(380293969, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:268)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 390285327, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda33
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$48$lambda$46$lambda$45($showCurrencyDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-2000960946, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SettingsScreenKt.SettingsScreen$lambda$48$lambda$47($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$48$lambda$46$lambda$45(MutableState $showCurrencyDialog$delegate) {
        SettingsScreen$lambda$8($showCurrencyDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$48$lambda$47(boolean $isBn, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C268@13749L40:SettingsScreen.kt#2thlc2");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000960946, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:268)");
            }
            TextKt.Text--4IGK_g($isBn ? "বন্ধ করুন" : "Close", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$58$lambda$57(MutableState $showLanguageDialog$delegate) {
        SettingsScreen$lambda$11($showLanguageDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$63(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C276@13959L84:SettingsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-541438594, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:276)");
            }
            TextKt.Text--4IGK_g($isBn ? "ভাষা নির্বাচন" : "Select Language", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$70(com.example.viewmodel.TakaPulseViewModel r48, final androidx.compose.runtime.MutableState r49, final androidx.compose.runtime.State r50, androidx.compose.runtime.Composer r51, int r52) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$70(com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$70$lambda$69$lambda$68$lambda$65$lambda$64(TakaPulseViewModel $viewModel, String $code, MutableState $showLanguageDialog$delegate) {
        $viewModel.setLanguage($code);
        SettingsScreen$lambda$11($showLanguageDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SettingsScreen$lambda$70$lambda$69$lambda$68$lambda$67(java.lang.String r49, java.lang.String r50, androidx.compose.runtime.State r51, androidx.compose.runtime.Composer r52, int r53) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsScreen$lambda$70$lambda$69$lambda$68$lambda$67(java.lang.String, java.lang.String, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$62(final MutableState $showLanguageDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C305@15534L30,305@15566L44,305@15513L97:SettingsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1438464122, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous> (SettingsScreen.kt:305)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -615446792, "CC(remember):SettingsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return SettingsScreenKt.SettingsScreen$lambda$62$lambda$60$lambda$59($showLanguageDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-2024907721, true, new Function3() { // from class: com.example.ui.screens.SettingsScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SettingsScreenKt.SettingsScreen$lambda$62$lambda$61($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$62$lambda$60$lambda$59(MutableState $showLanguageDialog$delegate) {
        SettingsScreen$lambda$11($showLanguageDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SettingsScreen$lambda$62$lambda$61(boolean $isBn, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C305@15568L40:SettingsScreen.kt#2thlc2");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2024907721, $changed, -1, "com.example.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:305)");
            }
            TextKt.Text--4IGK_g($isBn ? "বন্ধ করুন" : "Close", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0294  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void SettingsNavigationItem(final androidx.compose.ui.graphics.vector.ImageVector r70, final java.lang.String r71, final java.lang.String r72, final kotlin.jvm.functions.Function0<kotlin.Unit> r73, androidx.compose.runtime.Composer r74, final int r75) {
        /*
            Method dump skipped, instructions count: 1057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SettingsScreenKt.SettingsNavigationItem(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }
}
