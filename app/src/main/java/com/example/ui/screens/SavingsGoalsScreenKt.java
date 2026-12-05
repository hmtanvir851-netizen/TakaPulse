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
import com.example.model.Currency;
import com.example.model.SavingsGoalItem;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: SavingsGoalsScreen.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"SavingsGoalsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "goals", "", "Lcom/example/model/SavingsGoalItem;", "currency", "Lcom/example/model/Currency;", "currentLang", "", "showAddDialog", "", "name", "targetText", "currentText"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class SavingsGoalsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$52(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        SavingsGoalsScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SavingsGoalsScreen(TakaPulseViewModel viewModel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        int $dirty;
        Object obj;
        Object obj2;
        MutableState name$delegate;
        Object obj3;
        Object obj4;
        Object obj5;
        final TakaPulseViewModel takaPulseViewModel = viewModel;
        Intrinsics.checkNotNullParameter(takaPulseViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(-1285102912);
        ComposerKt.sourceInformation($composer2, "C(SavingsGoalsScreen)P(1)34@1355L29,35@1431L29,36@1514L29,39@1605L34,42@1672L664,59@2369L418,71@2839L5323,41@1645L6517:SavingsGoalsScreen.kt#2thlc2");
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
                ComposerKt.traceEventStart(-1285102912, $dirty2, -1, "com.example.ui.screens.SavingsGoalsScreen (SavingsGoalsScreen.kt:33)");
            }
            final State goals$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getSavingsGoals(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(SavingsGoalsScreen$lambda$2(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, 1966696802, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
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
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(36265084, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj6, Object obj7) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$8(isBn, function0, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-608222375, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj6, Object obj7) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$11(showAddDialog$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-771771503, true, new Function3() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$18(goals$delegate, takaPulseViewModel, isBn, currency$delegate, (PaddingValues) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                }
            }, $composer2, 54), $composer2, 806903856, 429);
            $composer2 = $composer2;
            if (SavingsGoalsScreen$lambda$4(showAddDialog$delegate)) {
                $composer2.startReplaceGroup(844690922);
                ComposerKt.sourceInformation($composer2, "173@8209L31,174@8267L31,175@8326L32,178@8412L25,210@10185L1112,236@11327L196,179@8459L94,180@8574L1581,177@8368L3165");
                ComposerKt.sourceInformationMarkerStart($composer2, 1966908127, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
                Object rememberedValue2 = $composer2.rememberedValue();
                if (rememberedValue2 == Composer.Companion.getEmpty()) {
                    obj2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = rememberedValue2;
                }
                MutableState name$delegate2 = (MutableState) obj2;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 1966909983, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
                Object rememberedValue3 = $composer2.rememberedValue();
                if (rememberedValue3 == Composer.Companion.getEmpty()) {
                    name$delegate = name$delegate2;
                    obj3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj3);
                } else {
                    name$delegate = name$delegate2;
                    obj3 = rememberedValue3;
                }
                final MutableState targetText$delegate = (MutableState) obj3;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 1966911872, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
                Object rememberedValue4 = $composer2.rememberedValue();
                if (rememberedValue4 == Composer.Companion.getEmpty()) {
                    obj4 = SnapshotStateKt.mutableStateOf$default("0", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj4);
                } else {
                    obj4 = rememberedValue4;
                }
                final MutableState currentText$delegate = (MutableState) obj4;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 1966914617, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
                Object rememberedValue5 = $composer2.rememberedValue();
                if (rememberedValue5 == Composer.Companion.getEmpty()) {
                    obj5 = new Function0() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda19
                        public final Object invoke() {
                            return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$29$lambda$28(showAddDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(obj5);
                } else {
                    obj5 = rememberedValue5;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                takaPulseViewModel = viewModel;
                final MutableState name$delegate3 = name$delegate;
                final MutableState name$delegate4 = name$delegate;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj5, ComposableLambdaKt.rememberComposableLambda(-661022963, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda20
                    public final Object invoke(Object obj6, Object obj7) {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$33(takaPulseViewModel, targetText$delegate, currentText$delegate, name$delegate3, showAddDialog$delegate, isBn, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1846074511, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke(Object obj6, Object obj7) {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$37(showAddDialog$delegate, isBn, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(58204689, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda22
                    public final Object invoke(Object obj6, Object obj7) {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$38(isBn, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-835730222, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda23
                    public final Object invoke(Object obj6, Object obj7) {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$51(name$delegate4, isBn, targetText$delegate, currency$delegate, currentText$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2 = $composer2;
            } else {
                $composer2.startReplaceGroup(836464514);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj6, Object obj7) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$52(takaPulseViewModel, function0, $changed, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    private static final List<SavingsGoalItem> SavingsGoalsScreen$lambda$0(State<? extends List<SavingsGoalItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency SavingsGoalsScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String SavingsGoalsScreen$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean SavingsGoalsScreen$lambda$4(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void SavingsGoalsScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$8(final boolean $isBn, final Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C44@1721L250,51@2006L209,56@2260L52,43@1686L640:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(36265084, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous> (SavingsGoalsScreen.kt:43)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(1346170944, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$8$lambda$6($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1436231234, true, new Function2() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj, Object obj2) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$8$lambda$7($onNavigateBack, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 390, 186);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$8$lambda$6(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C45@1743L210:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1346170944, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:45)");
            }
            TextKt.Text--4IGK_g($isBn ? "সঞ্চয় লক্ষ্যসমূহ" : "Savings Goals", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$8$lambda$7(Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C52@2028L169:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1436231234, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:52)");
            }
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$SavingsGoalsScreenKt.INSTANCE.m25getLambda$2043444385$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$11(final MutableState $showAddDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C61@2431L24,60@2383L394:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-608222375, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous> (SavingsGoalsScreen.kt:60)");
            }
            long takaPulseRoyalPurple = ColorKt.getTakaPulseRoyalPurple();
            long j = Color.Companion.getWhite-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_savings_goal_fab");
            ComposerKt.sourceInformationMarkerStart($composer, -386148111, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$11$lambda$10$lambda$9($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, testTag, circleShape, takaPulseRoyalPurple, j, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$SavingsGoalsScreenKt.INSTANCE.getLambda$481324695$app(), $composer, 12610614, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$11$lambda$10$lambda$9(MutableState $showAddDialog$delegate) {
        SavingsGoalsScreen$lambda$5($showAddDialog$delegate, true);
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
    public static final kotlin.Unit SavingsGoalsScreen$lambda$18(final androidx.compose.runtime.State r80, final com.example.viewmodel.TakaPulseViewModel r81, final boolean r82, final androidx.compose.runtime.State r83, androidx.compose.foundation.layout.PaddingValues r84, androidx.compose.runtime.Composer r85, int r86) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$18(androidx.compose.runtime.State, com.example.viewmodel.TakaPulseViewModel, boolean, androidx.compose.runtime.State, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$18$lambda$17$lambda$16(State $goals$delegate, final TakaPulseViewModel $viewModel, final boolean $isBn, final State $currency$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List SavingsGoalsScreen$lambda$0 = SavingsGoalsScreen$lambda$0($goals$delegate);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda8
            public final Object invoke(Object obj) {
                return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$18$lambda$17$lambda$16$lambda$14((SavingsGoalItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$SavingsGoalsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m41invoke((SavingsGoalItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m41invoke(SavingsGoalItem savingsGoalItem) {
                return null;
            }
        };
        $this$LazyColumn.items(SavingsGoalsScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$SavingsGoalsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(SavingsGoalsScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$SavingsGoalsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke(SavingsGoalsScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$SavingsGoalsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$4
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
                final SavingsGoalItem savingsGoalItem = (SavingsGoalItem) SavingsGoalsScreen$lambda$0.get(it);
                $composer.startReplaceGroup(-1033997198);
                ComposerKt.sourceInformation($composer, "C*118@4978L40,119@5041L3073,115@4807L3307:SavingsGoalsScreen.kt#2thlc2");
                final float coerceIn = savingsGoalItem.getTargetAmount() > 0.0d ? RangesKt.coerceIn((float) (savingsGoalItem.getSavedAmount() / savingsGoalItem.getTargetAmount()), 0.0f, 1.0f) : 0.0f;
                final int i2 = (int) (100.0f * coerceIn);
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20));
                CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14);
                final TakaPulseViewModel takaPulseViewModel = $viewModel;
                final boolean z = $isBn;
                final State state = $currency$delegate;
                CardKt.Card(fillMaxWidth$default, shape, cardColors, (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(2101363636, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$SavingsGoalsScreen$3$2$1$2$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:102:0x05b4 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:104:0x0497 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:105:0x044e  */
                    /* JADX WARN: Removed duplicated region for block: B:107:0x0366 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:108:0x031d  */
                    /* JADX WARN: Removed duplicated region for block: B:111:0x01ff  */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x01ed  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x01f9  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x030b  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0317  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0350  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x043c  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x0448  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x0481  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x05a7  */
                    /* JADX WARN: Removed duplicated region for block: B:62:0x0634  */
                    /* JADX WARN: Removed duplicated region for block: B:67:0x0683  */
                    /* JADX WARN: Removed duplicated region for block: B:70:0x0724  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x0730  */
                    /* JADX WARN: Removed duplicated region for block: B:76:0x0767  */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x07cd  */
                    /* JADX WARN: Removed duplicated region for block: B:84:0x0837  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0873  */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x091e  */
                    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x0876  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x083c  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x07d0  */
                    /* JADX WARN: Removed duplicated region for block: B:97:0x077d A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:98:0x0736  */
                    /* JADX WARN: Removed duplicated region for block: B:99:0x0688  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(androidx.compose.foundation.layout.ColumnScope r120, androidx.compose.runtime.Composer r121, int r122) {
                        /*
                            Method dump skipped, instructions count: 2338
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SavingsGoalsScreenKt$SavingsGoalsScreen$3$2$1$2$1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object SavingsGoalsScreen$lambda$18$lambda$17$lambda$16$lambda$14(SavingsGoalItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    private static final String SavingsGoalsScreen$lambda$20(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SavingsGoalsScreen$lambda$23(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SavingsGoalsScreen$lambda$26(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$29$lambda$28(MutableState $showAddDialog$delegate) {
        SavingsGoalsScreen$lambda$5($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$38(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C179@8461L90:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(58204689, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous> (SavingsGoalsScreen.kt:179)");
            }
            TextKt.Text--4IGK_g($isBn ? "নতুন সঞ্চয় লক্ষ্য" : "Add Savings Goal", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SavingsGoalsScreen$lambda$51(final androidx.compose.runtime.MutableState r57, final boolean r58, final androidx.compose.runtime.MutableState r59, final androidx.compose.runtime.State r60, final androidx.compose.runtime.MutableState r61, androidx.compose.runtime.Composer r62, int r63) {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$51(androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$40$lambda$39(MutableState $name$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$41(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C185@8818L69:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(533641058, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:185)");
            }
            TextKt.Text--4IGK_g($isBn ? "লক্ষ্যের নাম (যেমন: ল্যাপটপ, বাইক)" : "Goal Name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$43$lambda$42(MutableState $targetText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $targetText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$44(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C193@9287L53:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(747813273, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:193)");
            }
            TextKt.Text--4IGK_g($isBn ? "টার্গেট পরিমাণ" : "Target Amount", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$45(State $currency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C194@9379L27:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1257941416, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:194)");
            }
            TextKt.Text--4IGK_g(SavingsGoalsScreen$lambda$1($currency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$47$lambda$46(MutableState $currentText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $currentText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$48(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C202@9810L61:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1966092890, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:202)");
            }
            TextKt.Text--4IGK_g($isBn ? "ইতিমধ্যে সঞ্চিত পরিমাণ" : "Already Saved", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$51$lambda$50$lambda$49(State $currency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C203@9910L27:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1818746263, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:203)");
            }
            TextKt.Text--4IGK_g(SavingsGoalsScreen$lambda$1($currency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$33(final TakaPulseViewModel $viewModel, final MutableState $targetText$delegate, final MutableState $currentText$delegate, final MutableState $name$delegate, final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C229@11007L51,212@10241L720,232@11206L77,211@10203L1080:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-661022963, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous> (SavingsGoalsScreen.kt:211)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "savings_goal_save_btn");
            ComposerKt.sourceInformationMarkerStart($composer, 412094877, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$33$lambda$31$lambda$30($viewModel, $targetText$delegate, $currentText$delegate, $name$delegate, $showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, testTag, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1640876291, true, new Function3() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$33$lambda$32($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$33$lambda$31$lambda$30(TakaPulseViewModel $viewModel, MutableState $targetText$delegate, MutableState $currentText$delegate, MutableState $name$delegate, MutableState $showAddDialog$delegate) {
        Double doubleOrNull = StringsKt.toDoubleOrNull(SavingsGoalsScreen$lambda$23($targetText$delegate));
        double target = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        Double doubleOrNull2 = StringsKt.toDoubleOrNull(SavingsGoalsScreen$lambda$26($currentText$delegate));
        double current = doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d;
        if (!StringsKt.isBlank(SavingsGoalsScreen$lambda$20($name$delegate)) && target > 0.0d) {
            $viewModel.addSavingsGoal(StringsKt.trim(SavingsGoalsScreen$lambda$20($name$delegate)).toString(), target, current, (Long) null, "Savings", "#5E17EB", "General", "");
            SavingsGoalsScreen$lambda$5($showAddDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$33$lambda$32(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C233@11228L37:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1640876291, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:233)");
            }
            TextKt.Text--4IGK_g($isBn ? "সংরক্ষণ" : "Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$37(final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C237@11370L25,237@11432L77,237@11345L164:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1846074511, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous> (SavingsGoalsScreen.kt:237)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 256113224, "CC(remember):SavingsGoalsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda6
                    public final Object invoke() {
                        return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$37$lambda$35$lambda$34($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-373143295, true, new Function3() { // from class: com.example.ui.screens.SavingsGoalsScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return SavingsGoalsScreenKt.SavingsGoalsScreen$lambda$37$lambda$36($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$37$lambda$35$lambda$34(MutableState $showAddDialog$delegate) {
        SavingsGoalsScreen$lambda$5($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SavingsGoalsScreen$lambda$37$lambda$36(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C238@11454L37:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-373143295, $changed, -1, "com.example.ui.screens.SavingsGoalsScreen.<anonymous>.<anonymous> (SavingsGoalsScreen.kt:238)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
