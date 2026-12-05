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
import com.example.model.RecurringFrequency;
import com.example.model.RecurringTransactionItem;
import com.example.model.TransactionType;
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
import kotlin.text.StringsKt;

/* compiled from: RecurringBillsScreen.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"RecurringBillsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "recurringList", "", "Lcom/example/model/RecurringTransactionItem;", "currency", "Lcom/example/model/Currency;", "currentLang", "", "showAddDialog", "", "title", "amountText"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class RecurringBillsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$45(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        RecurringBillsScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RecurringBillsScreen(TakaPulseViewModel viewModel, final Function0<Unit> function0, Composer $composer, final int $changed) {
        int $dirty;
        Object obj;
        Object obj2;
        MutableState title$delegate;
        Object obj3;
        Object obj4;
        final TakaPulseViewModel takaPulseViewModel = viewModel;
        Intrinsics.checkNotNullParameter(takaPulseViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(1939213632);
        ComposerKt.sourceInformation($composer2, "C(RecurringBillsScreen)P(1)37@1522L29,38@1598L29,39@1681L29,42@1772L34,45@1839L691,62@2563L425,74@3040L4651,44@1812L5879:RecurringBillsScreen.kt#2thlc2");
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
                ComposerKt.traceEventStart(1939213632, $dirty2, -1, "com.example.ui.screens.RecurringBillsScreen (RecurringBillsScreen.kt:36)");
            }
            final State recurringList$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getRecurringTransactions(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(RecurringBillsScreen$lambda$2(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, -431491518, "CC(remember):RecurringBillsScreen.kt#9igjgp");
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
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1154304252, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj5, Object obj6) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$8(isBn, function0, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(19560793, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj5, Object obj6) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$11(showAddDialog$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(80219537, true, new Function3() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj5, Object obj6, Object obj7) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$18(recurringList$delegate, currency$delegate, takaPulseViewModel, isBn, (PaddingValues) obj5, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), $composer2, 806903856, 429);
            $composer2 = $composer2;
            if (RecurringBillsScreen$lambda$4(showAddDialog$delegate)) {
                $composer2.startReplaceGroup(-485346030);
                ComposerKt.sourceInformation($composer2, "159@7739L31,160@7797L31,163@7882L25,186@9151L1347,217@10528L196,164@7929L98,165@8048L1073,162@7838L2896");
                ComposerKt.sourceInformationMarkerStart($composer2, -431300577, "CC(remember):RecurringBillsScreen.kt#9igjgp");
                Object rememberedValue2 = $composer2.rememberedValue();
                if (rememberedValue2 == Composer.Companion.getEmpty()) {
                    obj2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj2);
                } else {
                    obj2 = rememberedValue2;
                }
                MutableState title$delegate2 = (MutableState) obj2;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -431298721, "CC(remember):RecurringBillsScreen.kt#9igjgp");
                Object rememberedValue3 = $composer2.rememberedValue();
                if (rememberedValue3 == Composer.Companion.getEmpty()) {
                    title$delegate = title$delegate2;
                    obj3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj3);
                } else {
                    title$delegate = title$delegate2;
                    obj3 = rememberedValue3;
                }
                final MutableState amountText$delegate = (MutableState) obj3;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -431296007, "CC(remember):RecurringBillsScreen.kt#9igjgp");
                Object rememberedValue4 = $composer2.rememberedValue();
                if (rememberedValue4 == Composer.Companion.getEmpty()) {
                    obj4 = new Function0() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            return RecurringBillsScreenKt.RecurringBillsScreen$lambda$26$lambda$25(showAddDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(obj4);
                } else {
                    obj4 = rememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                takaPulseViewModel = viewModel;
                final MutableState title$delegate3 = title$delegate;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj4, ComposableLambdaKt.rememberComposableLambda(-1668558067, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda17
                    public final Object invoke(Object obj5, Object obj6) {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$30(takaPulseViewModel, amountText$delegate, title$delegate3, showAddDialog$delegate, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1242003569, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj5, Object obj6) {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$34(showAddDialog$delegate, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-815449071, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda19
                    public final Object invoke(Object obj5, Object obj6) {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$35(isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1545311826, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda20
                    public final Object invoke(Object obj5, Object obj6) {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$44(title$delegate3, isBn, amountText$delegate, currency$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2 = $composer2;
            } else {
                $composer2.startReplaceGroup(-493095038);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj5, Object obj6) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$45(takaPulseViewModel, function0, $changed, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final List<RecurringTransactionItem> RecurringBillsScreen$lambda$0(State<? extends List<RecurringTransactionItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency RecurringBillsScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String RecurringBillsScreen$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean RecurringBillsScreen$lambda$4(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void RecurringBillsScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$8(final boolean $isBn, final Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C47@1888L277,54@2200L209,59@2454L52,46@1853L667:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1154304252, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous> (RecurringBillsScreen.kt:46)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(1940478656, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$8$lambda$6($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1827094590, true, new Function2() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$8$lambda$7($onNavigateBack, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 390, 186);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$8$lambda$6(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C48@1910L237:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1940478656, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous> (RecurringBillsScreen.kt:48)");
            }
            TextKt.Text--4IGK_g($isBn ? "নিয়মিত বিল ও সাবস্ক্রিপশন" : "Recurring Bills & Subscriptions", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$8$lambda$7(Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C55@2222L169:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1827094590, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous> (RecurringBillsScreen.kt:55)");
            }
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RecurringBillsScreenKt.INSTANCE.m24getLambda$674019745$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$11(final MutableState $showAddDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C64@2625L24,63@2577L401:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(19560793, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous> (RecurringBillsScreen.kt:63)");
            }
            long takaPulseRoyalPurple = ColorKt.getTakaPulseRoyalPurple();
            long j = Color.Companion.getWhite-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_recurring_fab");
            ComposerKt.sourceInformationMarkerStart($composer, 1618054897, "CC(remember):RecurringBillsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$11$lambda$10$lambda$9($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, testTag, circleShape, takaPulseRoyalPurple, j, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$RecurringBillsScreenKt.INSTANCE.m23getLambda$1023945321$app(), $composer, 12610614, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$11$lambda$10$lambda$9(MutableState $showAddDialog$delegate) {
        RecurringBillsScreen$lambda$5($showAddDialog$delegate, true);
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
    public static final kotlin.Unit RecurringBillsScreen$lambda$18(final androidx.compose.runtime.State r80, final androidx.compose.runtime.State r81, final com.example.viewmodel.TakaPulseViewModel r82, final boolean r83, androidx.compose.foundation.layout.PaddingValues r84, androidx.compose.runtime.Composer r85, int r86) {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.RecurringBillsScreenKt.RecurringBillsScreen$lambda$18(androidx.compose.runtime.State, androidx.compose.runtime.State, com.example.viewmodel.TakaPulseViewModel, boolean, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$18$lambda$17$lambda$16(State $recurringList$delegate, final State $currency$delegate, final TakaPulseViewModel $viewModel, final boolean $isBn, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List RecurringBillsScreen$lambda$0 = RecurringBillsScreen$lambda$0($recurringList$delegate);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return RecurringBillsScreenKt.RecurringBillsScreen$lambda$18$lambda$17$lambda$16$lambda$14((RecurringTransactionItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.RecurringBillsScreenKt$RecurringBillsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m38invoke((RecurringTransactionItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m38invoke(RecurringTransactionItem recurringTransactionItem) {
                return null;
            }
        };
        $this$LazyColumn.items(RecurringBillsScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.RecurringBillsScreenKt$RecurringBillsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(RecurringBillsScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.RecurringBillsScreenKt$RecurringBillsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke(RecurringBillsScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.RecurringBillsScreenKt$RecurringBillsScreen$lambda$18$lambda$17$lambda$16$$inlined$items$default$4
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
                final RecurringTransactionItem recurringTransactionItem = (RecurringTransactionItem) RecurringBillsScreen$lambda$0.get(it);
                $composer.startReplaceGroup(120529603);
                ComposerKt.sourceInformation($composer, "C*112@4885L40,113@4948L2695,109@4714L2929:RecurringBillsScreen.kt#2thlc2");
                Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20));
                CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14);
                final State state = $currency$delegate;
                final TakaPulseViewModel takaPulseViewModel = $viewModel;
                final boolean z = $isBn;
                CardKt.Card(fillMaxWidth$default, shape, cardColors, (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(589765661, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.RecurringBillsScreenKt$RecurringBillsScreen$3$2$1$2$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x01e8  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x01f4  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x031b  */
                    /* JADX WARN: Removed duplicated region for block: B:38:0x0327  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0360  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x048f  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x049b  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x04d4  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x0682  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x068e  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x06c5  */
                    /* JADX WARN: Removed duplicated region for block: B:68:0x0749  */
                    /* JADX WARN: Removed duplicated region for block: B:73:0x07d5  */
                    /* JADX WARN: Removed duplicated region for block: B:78:0x0856  */
                    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x07e2 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:84:0x0759  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x06db  */
                    /* JADX WARN: Removed duplicated region for block: B:87:0x0694  */
                    /* JADX WARN: Removed duplicated region for block: B:89:0x04ea A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:90:0x04a1  */
                    /* JADX WARN: Removed duplicated region for block: B:92:0x0376 A[ADDED_TO_REGION] */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x032d  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x01fa  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void invoke(androidx.compose.foundation.layout.ColumnScope r110, androidx.compose.runtime.Composer r111, int r112) {
                        /*
                            Method dump skipped, instructions count: 2138
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.RecurringBillsScreenKt$RecurringBillsScreen$3$2$1$2$1.invoke(androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):void");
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
    public static final Object RecurringBillsScreen$lambda$18$lambda$17$lambda$16$lambda$14(RecurringTransactionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    private static final String RecurringBillsScreen$lambda$20(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String RecurringBillsScreen$lambda$23(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$26$lambda$25(MutableState $showAddDialog$delegate) {
        RecurringBillsScreen$lambda$5($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$35(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C164@7931L94:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-815449071, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous> (RecurringBillsScreen.kt:164)");
            }
            TextKt.Text--4IGK_g($isBn ? "নতুন নিয়মিত বিল যোগ" : "Add Recurring Bill", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit RecurringBillsScreen$lambda$44(final androidx.compose.runtime.MutableState r56, final boolean r57, final androidx.compose.runtime.MutableState r58, final androidx.compose.runtime.State r59, androidx.compose.runtime.Composer r60, int r61) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.RecurringBillsScreenKt.RecurringBillsScreen$lambda$44(androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$44$lambda$43$lambda$37$lambda$36(MutableState $title$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $title$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$44$lambda$43$lambda$38(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C170@8294L67:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(148816098, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous>.<anonymous> (RecurringBillsScreen.kt:170)");
            }
            TextKt.Text--4IGK_g($isBn ? "বিলের নাম (যেমন: ইন্টারনেট বিল)" : "Bill Title", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$44$lambda$43$lambda$40$lambda$39(MutableState $amountText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $amountText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$44$lambda$43$lambda$41(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C178@8759L44:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(853069721, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous>.<anonymous> (RecurringBillsScreen.kt:178)");
            }
            TextKt.Text--4IGK_g($isBn ? "টাকার পরিমাণ" : "Amount", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$44$lambda$43$lambda$42(State $currency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C179@8842L27:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-56877016, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous>.<anonymous> (RecurringBillsScreen.kt:179)");
            }
            TextKt.Text--4IGK_g(RecurringBillsScreen$lambda$1($currency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$30(final TakaPulseViewModel $viewModel, final MutableState $amountText$delegate, final MutableState $title$delegate, final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C210@10211L51,188@9207L958,213@10407L77,187@9169L1315:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1668558067, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous> (RecurringBillsScreen.kt:187)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "recurring_save_btn");
            ComposerKt.sourceInformationMarkerStart($composer, -1461498229, "CC(remember):RecurringBillsScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda22
                    public final Object invoke() {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$30$lambda$28$lambda$27($viewModel, $amountText$delegate, $title$delegate, $showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, testTag, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1544357123, true, new Function3() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$30$lambda$29($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$30$lambda$28$lambda$27(TakaPulseViewModel $viewModel, MutableState $amountText$delegate, MutableState $title$delegate, MutableState $showAddDialog$delegate) {
        Double doubleOrNull = StringsKt.toDoubleOrNull(RecurringBillsScreen$lambda$23($amountText$delegate));
        double amount = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        if (!StringsKt.isBlank(RecurringBillsScreen$lambda$20($title$delegate)) && amount > 0.0d) {
            $viewModel.addRecurringTransaction(StringsKt.trim(RecurringBillsScreen$lambda$20($title$delegate)).toString(), amount, TransactionType.EXPENSE, 1L, "Cash", 1L, "Utilities", RecurringFrequency.MONTHLY, 1, 1, System.currentTimeMillis() + 2592000000L, 0L, false, "");
            RecurringBillsScreen$lambda$5($showAddDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$30$lambda$29(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C214@10429L37:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1544357123, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous> (RecurringBillsScreen.kt:214)");
            }
            TextKt.Text--4IGK_g($isBn ? "সংরক্ষণ" : "Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$34(final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C218@10571L25,218@10633L77,218@10546L164:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1242003569, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous> (RecurringBillsScreen.kt:218)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 435479880, "CC(remember):RecurringBillsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return RecurringBillsScreenKt.RecurringBillsScreen$lambda$34$lambda$32$lambda$31($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1520276735, true, new Function3() { // from class: com.example.ui.screens.RecurringBillsScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return RecurringBillsScreenKt.RecurringBillsScreen$lambda$34$lambda$33($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$34$lambda$32$lambda$31(MutableState $showAddDialog$delegate) {
        RecurringBillsScreen$lambda$5($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecurringBillsScreen$lambda$34$lambda$33(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C219@10655L37:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1520276735, $changed, -1, "com.example.ui.screens.RecurringBillsScreen.<anonymous>.<anonymous> (RecurringBillsScreen.kt:219)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
