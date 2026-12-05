package com.example.ui.screens;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.model.BudgetItem;
import com.example.model.CategoryItem;
import com.example.model.Currency;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: BudgetsScreen.kt */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a3\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012X\u008a\u0084\u0002²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012X\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"BudgetsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BudgetProgressCard", "budget", "Lcom/example/model/BudgetItem;", "currency", "Lcom/example/model/Currency;", "isBn", "", "onDelete", "(Lcom/example/model/BudgetItem;Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "budgets", "", "categories", "Lcom/example/model/CategoryItem;", "currentLang", "", "showAddDialog", "selectedCategory", "limitText"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class BudgetsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetProgressCard$lambda$51(BudgetItem budgetItem, Currency currency, boolean z, Function0 function0, int i, Composer composer, int i2) {
        BudgetProgressCard(budgetItem, currency, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$44(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        BudgetsScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BudgetsScreen(TakaPulseViewModel viewModel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        int $dirty;
        Object obj;
        Object obj2;
        MutableState selectedCategory$delegate;
        Object obj3;
        Object obj4;
        final TakaPulseViewModel takaPulseViewModel = viewModel;
        Intrinsics.checkNotNullParameter(takaPulseViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(1661672022);
        ComposerKt.sourceInformation($composer2, "C(BudgetsScreen)P(1)35@1380L29,36@1453L29,37@1529L29,38@1612L29,41@1703L34,44@1770L668,61@2471L414,73@2937L2051,43@1743L3245:BudgetsScreen.kt#2thlc2");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(takaPulseViewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1661672022, $dirty2, -1, "com.example.ui.screens.BudgetsScreen (BudgetsScreen.kt:34)");
            }
            final State budgets$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getBudgets(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State categories$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCategories(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(BudgetsScreen$lambda$3(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, -861004904, "CC(remember):BudgetsScreen.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                $dirty = $dirty2;
                obj = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj);
            } else {
                $dirty = $dirty2;
                obj = rememberedValue;
            }
            final MutableState showAddDialog$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(93015826, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj5, Object obj6) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$9(isBn, function0, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1741534767, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj5, Object obj6) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$12(showAddDialog$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1838845031, true, new Function3() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$20(budgets$delegate, currency$delegate, isBn, takaPulseViewModel, (PaddingValues) obj5, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), $composer2, 806903856, 429);
            $composer2 = $composer2;
            if (BudgetsScreen$lambda$5(showAddDialog$delegate)) {
                $composer2.startReplaceGroup(-917991256);
                ComposerKt.sourceInformation($composer2, "126@5047L53,127@5126L31,130@5211L25,151@6329L846,171@7205L196,131@5258L104,132@5383L916,129@5167L2244");
                ComposerKt.sourceInformationMarkerStart($composer2, -860897877, "CC(remember):BudgetsScreen.kt#9igjgp");
                Object rememberedValue2 = $composer2.rememberedValue();
                if (rememberedValue2 == Composer.Companion.getEmpty()) {
                    obj2 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.firstOrNull(BudgetsScreen$lambda$1(categories$delegate)), (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = rememberedValue2;
                }
                MutableState selectedCategory$delegate2 = (MutableState) obj2;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -860895371, "CC(remember):BudgetsScreen.kt#9igjgp");
                Object rememberedValue3 = $composer2.rememberedValue();
                if (rememberedValue3 == Composer.Companion.getEmpty()) {
                    selectedCategory$delegate = selectedCategory$delegate2;
                    obj3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj3);
                } else {
                    selectedCategory$delegate = selectedCategory$delegate2;
                    obj3 = rememberedValue3;
                }
                final MutableState limitText$delegate = (MutableState) obj3;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -860892657, "CC(remember):BudgetsScreen.kt#9igjgp");
                Object rememberedValue4 = $composer2.rememberedValue();
                if (rememberedValue4 == Composer.Companion.getEmpty()) {
                    obj4 = new Function0() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return BudgetsScreenKt.BudgetsScreen$lambda$28$lambda$27(showAddDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(obj4);
                } else {
                    obj4 = rememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                takaPulseViewModel = viewModel;
                final MutableState selectedCategory$delegate3 = selectedCategory$delegate;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj4, ComposableLambdaKt.rememberComposableLambda(-661169437, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj5, Object obj6) {
                        return BudgetsScreenKt.BudgetsScreen$lambda$32(takaPulseViewModel, limitText$delegate, selectedCategory$delegate3, showAddDialog$delegate, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1609221403, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj5, Object obj6) {
                        return BudgetsScreenKt.BudgetsScreen$lambda$36(showAddDialog$delegate, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1737693927, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj5, Object obj6) {
                        return BudgetsScreenKt.BudgetsScreen$lambda$37(isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1263667944, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke(Object obj5, Object obj6) {
                        return BudgetsScreenKt.BudgetsScreen$lambda$43(isBn, selectedCategory$delegate3, limitText$delegate, currency$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2 = $composer2;
            } else {
                $composer2.startReplaceGroup(-923039668);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj5, Object obj6) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$44(takaPulseViewModel, function0, $changed, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final List<BudgetItem> BudgetsScreen$lambda$0(State<? extends List<BudgetItem>> state) {
        return (List) state.getValue();
    }

    private static final List<CategoryItem> BudgetsScreen$lambda$1(State<? extends List<CategoryItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency BudgetsScreen$lambda$2(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String BudgetsScreen$lambda$3(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean BudgetsScreen$lambda$5(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void BudgetsScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$9(final boolean $isBn, final Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C46@1819L254,53@2108L209,58@2362L52,45@1784L644:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(93015826, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous> (BudgetsScreen.kt:45)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(336332758, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj, Object obj2) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$9$lambda$7($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1003714648, true, new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$9$lambda$8($onNavigateBack, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 390, 186);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$9$lambda$7(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C47@1841L214:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(336332758, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous>.<anonymous> (BudgetsScreen.kt:47)");
            }
            TextKt.Text--4IGK_g($isBn ? "মাসিক বাজেট ও লিমিট" : "Monthly Budgets", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$9$lambda$8(Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C54@2130L169:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1003714648, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous>.<anonymous> (BudgetsScreen.kt:54)");
            }
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BudgetsScreenKt.INSTANCE.m16getLambda$246733387$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$12(final MutableState $showAddDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C63@2533L24,62@2485L390:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1741534767, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous> (BudgetsScreen.kt:62)");
            }
            long takaPulseRoyalPurple = ColorKt.getTakaPulseRoyalPurple();
            long j = Color.Companion.getWhite-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_budget_fab");
            ComposerKt.sourceInformationMarkerStart($composer, -1422332345, "CC(remember):BudgetsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke() {
                        return BudgetsScreenKt.BudgetsScreen$lambda$12$lambda$11$lambda$10($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, testTag, circleShape, takaPulseRoyalPurple, j, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$BudgetsScreenKt.INSTANCE.getLambda$1185036013$app(), $composer, 12610614, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$12$lambda$11$lambda$10(MutableState $showAddDialog$delegate) {
        BudgetsScreen$lambda$6($showAddDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BudgetsScreen$lambda$20(final androidx.compose.runtime.State r80, final androidx.compose.runtime.State r81, final boolean r82, final com.example.viewmodel.TakaPulseViewModel r83, androidx.compose.foundation.layout.PaddingValues r84, androidx.compose.runtime.Composer r85, int r86) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.BudgetsScreenKt.BudgetsScreen$lambda$20(androidx.compose.runtime.State, androidx.compose.runtime.State, boolean, com.example.viewmodel.TakaPulseViewModel, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$20$lambda$19$lambda$18(State $budgets$delegate, final boolean $isBn, final TakaPulseViewModel $viewModel, final State $currency$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List BudgetsScreen$lambda$0 = BudgetsScreen$lambda$0($budgets$delegate);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return BudgetsScreenKt.BudgetsScreen$lambda$20$lambda$19$lambda$18$lambda$15((BudgetItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.BudgetsScreenKt$BudgetsScreen$lambda$20$lambda$19$lambda$18$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m12invoke((BudgetItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m12invoke(BudgetItem budgetItem) {
                return null;
            }
        };
        $this$LazyColumn.items(BudgetsScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.BudgetsScreenKt$BudgetsScreen$lambda$20$lambda$19$lambda$18$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(BudgetsScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.BudgetsScreenKt$BudgetsScreen$lambda$20$lambda$19$lambda$18$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke(BudgetsScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.BudgetsScreenKt$BudgetsScreen$lambda$20$lambda$19$lambda$18$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Currency BudgetsScreen$lambda$2;
                Object obj;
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
                final BudgetItem budgetItem = (BudgetItem) BudgetsScreen$lambda$0.get(it);
                $composer.startReplaceGroup(-1623400944);
                ComposerKt.sourceInformation($composer, "C*118@4884L34,114@4706L234:BudgetsScreen.kt#2thlc2");
                BudgetsScreen$lambda$2 = BudgetsScreenKt.BudgetsScreen$lambda$2($currency$delegate);
                boolean z = $isBn;
                ComposerKt.sourceInformationMarkerStart($composer, -606551605, "CC(remember):BudgetsScreen.kt#9igjgp");
                boolean changedInstance = $composer.changedInstance($viewModel) | $composer.changedInstance(budgetItem);
                Object rememberedValue = $composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                    final TakaPulseViewModel takaPulseViewModel = $viewModel;
                    obj = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.BudgetsScreenKt$BudgetsScreen$3$2$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m13invoke();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m13invoke() {
                            takaPulseViewModel.deleteBudget(budgetItem);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                BudgetsScreenKt.BudgetProgressCard(budgetItem, BudgetsScreen$lambda$2, z, (Function0) obj, $composer, (i >> 3) & 14);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object BudgetsScreen$lambda$20$lambda$19$lambda$18$lambda$15(BudgetItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    private static final CategoryItem BudgetsScreen$lambda$22(MutableState<CategoryItem> mutableState) {
        return (CategoryItem) ((State) mutableState).getValue();
    }

    private static final String BudgetsScreen$lambda$25(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$28$lambda$27(MutableState $showAddDialog$delegate) {
        BudgetsScreen$lambda$6($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$37(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C131@5260L100:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1737693927, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous> (BudgetsScreen.kt:131)");
            }
            TextKt.Text--4IGK_g($isBn ? "নতুন বাজেট সীমা নির্ধারণ" : "Set New Budget Limit", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BudgetsScreen$lambda$43(final boolean r55, androidx.compose.runtime.MutableState r56, final androidx.compose.runtime.MutableState r57, final androidx.compose.runtime.State r58, androidx.compose.runtime.Composer r59, int r60) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.BudgetsScreenKt.BudgetsScreen$lambda$43(boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$43$lambda$42$lambda$39$lambda$38(MutableState $limitText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $limitText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$43$lambda$42$lambda$40(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C143@5919L66:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(955511160, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous>.<anonymous>.<anonymous> (BudgetsScreen.kt:143)");
            }
            TextKt.Text--4IGK_g($isBn ? "মাসিক সর্বোচ্চ লিমিট" : "Monthly Limit Amount", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$43$lambda$42$lambda$41(State $currency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C144@6024L27:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(707805191, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous>.<anonymous>.<anonymous> (BudgetsScreen.kt:144)");
            }
            TextKt.Text--4IGK_g(BudgetsScreen$lambda$2($currency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$32(final TakaPulseViewModel $viewModel, final MutableState $limitText$delegate, final MutableState $selectedCategory$delegate, final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C165@6959L51,153@6385L528,167@7084L77,152@6347L814:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-661169437, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous> (BudgetsScreen.kt:152)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            ComposerKt.sourceInformationMarkerStart($composer, 271333171, "CC(remember):BudgetsScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BudgetsScreenKt.BudgetsScreen$lambda$32$lambda$30$lambda$29($viewModel, $limitText$delegate, $selectedCategory$delegate, $showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, (Modifier) null, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1955210963, true, new Function3() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$32$lambda$31($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306368, 486);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$32$lambda$30$lambda$29(TakaPulseViewModel $viewModel, MutableState $limitText$delegate, MutableState $selectedCategory$delegate, MutableState $showAddDialog$delegate) {
        Double doubleOrNull = StringsKt.toDoubleOrNull(BudgetsScreen$lambda$25($limitText$delegate));
        double limit = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        if (BudgetsScreen$lambda$22($selectedCategory$delegate) != null && limit > 0.0d) {
            CategoryItem BudgetsScreen$lambda$22 = BudgetsScreen$lambda$22($selectedCategory$delegate);
            Intrinsics.checkNotNull(BudgetsScreen$lambda$22);
            long id = BudgetsScreen$lambda$22.getId();
            CategoryItem BudgetsScreen$lambda$222 = BudgetsScreen$lambda$22($selectedCategory$delegate);
            Intrinsics.checkNotNull(BudgetsScreen$lambda$222);
            $viewModel.saveBudget(id, BudgetsScreen$lambda$222.getName(), limit, System.currentTimeMillis());
            BudgetsScreen$lambda$6($showAddDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$32$lambda$31(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C168@7106L37:BudgetsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1955210963, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous>.<anonymous> (BudgetsScreen.kt:168)");
            }
            TextKt.Text--4IGK_g($isBn ? "সংরক্ষণ" : "Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$36(final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C172@7248L25,172@7310L77,172@7223L164:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609221403, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous> (BudgetsScreen.kt:172)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -273540322, "CC(remember):BudgetsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return BudgetsScreenKt.BudgetsScreen$lambda$36$lambda$34$lambda$33($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1680092631, true, new Function3() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return BudgetsScreenKt.BudgetsScreen$lambda$36$lambda$35($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$36$lambda$34$lambda$33(MutableState $showAddDialog$delegate) {
        BudgetsScreen$lambda$6($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetsScreen$lambda$36$lambda$35(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C173@7332L37:BudgetsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1680092631, $changed, -1, "com.example.ui.screens.BudgetsScreen.<anonymous>.<anonymous> (BudgetsScreen.kt:173)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BudgetProgressCard(final BudgetItem budget, final Currency currency, final boolean isBn, final Function0<Unit> function0, Composer $composer, final int $changed) {
        BudgetItem budgetItem;
        Currency currency2;
        boolean z;
        Composer $composer2 = $composer.startRestartGroup(-375116395);
        ComposerKt.sourceInformation($composer2, "C(BudgetProgressCard)194@7922L40,195@7969L2012,191@7799L2182:BudgetsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            budgetItem = budget;
            $dirty |= $composer2.changedInstance(budgetItem) ? 4 : 2;
        } else {
            budgetItem = budget;
        }
        if (($changed & 48) == 0) {
            currency2 = currency;
            $dirty |= $composer2.changedInstance(currency2) ? 32 : 16;
        } else {
            currency2 = currency;
        }
        if (($changed & 384) == 0) {
            z = isBn;
            $dirty |= $composer2.changed(z) ? 256 : 128;
        } else {
            z = isBn;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 2048 : 1024;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-375116395, $dirty, -1, "com.example.ui.screens.BudgetProgressCard (BudgetsScreen.kt:186)");
            }
            final float progress = RangesKt.coerceIn((float) (budgetItem.getSpentAmount() / budgetItem.getMonthlyLimit()), 0.0f, 1.0f);
            final boolean isOver = budgetItem.getSpentAmount() > budgetItem.getMonthlyLimit();
            final boolean isWarning = budgetItem.getSpentAmount() >= budgetItem.getMonthlyLimit() * 0.8d;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20));
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer2, (CardDefaults.$stable << 12) | 6, 14);
            $composer2 = $composer2;
            final BudgetItem budgetItem2 = budgetItem;
            final Currency currency3 = currency2;
            final boolean isWarning2 = z;
            CardKt.Card(fillMaxWidth$default, shape, cardColors, (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(2146057827, true, new Function3() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BudgetsScreenKt.BudgetProgressCard$lambda$50(progress, isOver, isWarning, budgetItem2, function0, isWarning2, currency3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.BudgetsScreenKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj, Object obj2) {
                    return BudgetsScreenKt.BudgetProgressCard$lambda$51(budget, currency, isBn, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x053d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0483 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0337 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BudgetProgressCard$lambda$50(final float r84, boolean r85, boolean r86, com.example.model.BudgetItem r87, kotlin.jvm.functions.Function0 r88, boolean r89, com.example.model.Currency r90, androidx.compose.foundation.layout.ColumnScope r91, androidx.compose.runtime.Composer r92, int r93) {
        /*
            Method dump skipped, instructions count: 1564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.BudgetsScreenKt.BudgetProgressCard$lambda$50(float, boolean, boolean, com.example.model.BudgetItem, kotlin.jvm.functions.Function0, boolean, com.example.model.Currency, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final float BudgetProgressCard$lambda$50$lambda$49$lambda$47$lambda$46(float $progress) {
        return $progress;
    }
}
