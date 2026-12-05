package com.example.ui.screens;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.Alignment;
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
import com.example.model.AccountItem;
import com.example.model.AccountType;
import com.example.model.Currency;
import com.example.ui.components.CommonComponentsKt;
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

/* compiled from: WalletScreen.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\u0010\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u008a\u0084\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010\u0011\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0012\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"WalletScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "(Lcom/example/viewmodel/TakaPulseViewModel;Landroidx/compose/runtime/Composer;I)V", "app", "accounts", "", "Lcom/example/model/AccountItem;", "totalBalance", "", "currency", "Lcom/example/model/Currency;", "currentLang", "", "showAddDialog", "", "name", "balanceText", "type", "Lcom/example/model/AccountType;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class WalletScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$52(TakaPulseViewModel takaPulseViewModel, int i, Composer composer, int i2) {
        WalletScreen(takaPulseViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WalletScreen(TakaPulseViewModel viewModel, Composer $composer, final int $changed) {
        Object obj;
        State accounts$delegate;
        Object obj2;
        MutableState name$delegate;
        Object obj3;
        MutableState balanceText$delegate;
        Object obj4;
        Object obj5;
        final TakaPulseViewModel takaPulseViewModel = viewModel;
        Intrinsics.checkNotNullParameter(takaPulseViewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(717317580);
        ComposerKt.sourceInformation($composer2, "C(WalletScreen)30@1215L29,31@1292L29,32@1368L29,33@1451L29,36@1542L34,39@1609L432,51@2074L414,63@2540L3182,38@1582L4140:WalletScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(takaPulseViewModel) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(717317580, $dirty, -1, "com.example.ui.screens.WalletScreen (WalletScreen.kt:29)");
            }
            final State accounts$delegate2 = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getAccounts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State totalBalance$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getTotalBalance(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(WalletScreen$lambda$3(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, 2147442030, "CC(remember):WalletScreen.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            final MutableState showAddDialog$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1304570744, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj6, Object obj7) {
                    return WalletScreenKt.WalletScreen$lambda$8(isBn, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(779370277, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj6, Object obj7) {
                    return WalletScreenKt.WalletScreen$lambda$11(showAddDialog$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer2, 54), 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(1642506589, true, new Function3() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                    return WalletScreenKt.WalletScreen$lambda$22(isBn, currency$delegate, totalBalance$delegate, accounts$delegate2, (PaddingValues) obj6, (Composer) obj7, ((Integer) obj8).intValue());
                }
            }, $composer2, 54), $composer2, 806903856, 429);
            $composer2 = $composer2;
            if (WalletScreen$lambda$5(showAddDialog$delegate)) {
                $composer2.startReplaceGroup(-2144510963);
                ComposerKt.sourceInformation($composer2, "140@5769L31,141@5828L31,142@5880L45,145@5979L25,168@7280L1210,195@8520L196,146@6026L99,147@6146L1104,144@5935L2791");
                ComposerKt.sourceInformationMarkerStart($composer2, -2147390005, "CC(remember):WalletScreen.kt#9igjgp");
                Object rememberedValue2 = $composer2.rememberedValue();
                if (rememberedValue2 == Composer.Companion.getEmpty()) {
                    accounts$delegate = accounts$delegate2;
                    obj2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj2);
                } else {
                    accounts$delegate = accounts$delegate2;
                    obj2 = rememberedValue2;
                }
                MutableState name$delegate2 = (MutableState) obj2;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -2147388117, "CC(remember):WalletScreen.kt#9igjgp");
                Object rememberedValue3 = $composer2.rememberedValue();
                if (rememberedValue3 == Composer.Companion.getEmpty()) {
                    name$delegate = name$delegate2;
                    obj3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj3);
                } else {
                    name$delegate = name$delegate2;
                    obj3 = rememberedValue3;
                }
                MutableState balanceText$delegate2 = (MutableState) obj3;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -2147386439, "CC(remember):WalletScreen.kt#9igjgp");
                Object rememberedValue4 = $composer2.rememberedValue();
                if (rememberedValue4 == Composer.Companion.getEmpty()) {
                    balanceText$delegate = balanceText$delegate2;
                    obj4 = SnapshotStateKt.mutableStateOf$default(AccountType.CASH, (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj4);
                } else {
                    balanceText$delegate = balanceText$delegate2;
                    obj4 = rememberedValue4;
                }
                final MutableState type$delegate = (MutableState) obj4;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, -2147383291, "CC(remember):WalletScreen.kt#9igjgp");
                Object rememberedValue5 = $composer2.rememberedValue();
                if (rememberedValue5 == Composer.Companion.getEmpty()) {
                    obj5 = new Function0() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda22
                        public final Object invoke() {
                            return WalletScreenKt.WalletScreen$lambda$33$lambda$32(showAddDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(obj5);
                } else {
                    obj5 = rememberedValue5;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                final MutableState name$delegate3 = name$delegate;
                final MutableState balanceText$delegate3 = balanceText$delegate;
                takaPulseViewModel = viewModel;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj5, ComposableLambdaKt.rememberComposableLambda(1655198169, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda23
                    public final Object invoke(Object obj6, Object obj7) {
                        return WalletScreenKt.WalletScreen$lambda$37(takaPulseViewModel, balanceText$delegate3, name$delegate3, type$delegate, showAddDialog$delegate, isBn, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-66804517, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke(Object obj6, Object obj7) {
                        return WalletScreenKt.WalletScreen$lambda$41(showAddDialog$delegate, isBn, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1788807203, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke(Object obj6, Object obj7) {
                        return WalletScreenKt.WalletScreen$lambda$42(isBn, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-502324898, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda2
                    public final Object invoke(Object obj6, Object obj7) {
                        return WalletScreenKt.WalletScreen$lambda$51(name$delegate3, isBn, balanceText$delegate3, currency$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2 = $composer2;
            } else {
                takaPulseViewModel = viewModel;
                $composer2.startReplaceGroup(2144661782);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj6, Object obj7) {
                    return WalletScreenKt.WalletScreen$lambda$52(takaPulseViewModel, $changed, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    private static final List<AccountItem> WalletScreen$lambda$0(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    private static final double WalletScreen$lambda$1(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency WalletScreen$lambda$2(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String WalletScreen$lambda$3(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean WalletScreen$lambda$5(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void WalletScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$8(final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C41@1658L262,48@1965L52,40@1623L408:WalletScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1304570744, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous> (WalletScreen.kt:40)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(261788492, true, new Function2() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj, Object obj2) {
                    return WalletScreenKt.WalletScreen$lambda$8$lambda$7($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, (Function2) null, (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 6, 190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$8$lambda$7(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C42@1680L222:WalletScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(261788492, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous> (WalletScreen.kt:42)");
            }
            TextKt.Text--4IGK_g($isBn ? "আমার ওয়ালেট ও ব্যাংক" : "My Wallets & Accounts", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$11(final MutableState $showAddDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C53@2136L24,52@2088L390:WalletScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(779370277, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous> (WalletScreen.kt:52)");
            }
            long takaPulseRoyalPurple = ColorKt.getTakaPulseRoyalPurple();
            long j = Color.Companion.getWhite-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_wallet_fab");
            ComposerKt.sourceInformationMarkerStart($composer, 1650528701, "CC(remember):WalletScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return WalletScreenKt.WalletScreen$lambda$11$lambda$10$lambda$9($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, testTag, circleShape, takaPulseRoyalPurple, j, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$WalletScreenKt.INSTANCE.m27getLambda$513446685$app(), $composer, 12610614, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$11$lambda$10$lambda$9(MutableState $showAddDialog$delegate) {
        WalletScreen$lambda$6($showAddDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$22(final boolean $isBn, final State $currency$delegate, final State $totalBalance$delegate, final State $accounts$delegate, PaddingValues padding, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation($composer, "C71@2848L2868,64@2561L3155:WalletScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(padding) ? 4 : 2;
        }
        if (($dirty & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1642506589, $dirty, -1, "com.example.ui.screens.WalletScreen.<anonymous> (WalletScreen.kt:64)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4$default(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), padding), Dp.constructor-impl(16), 0.0f, 2, (Object) null);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14));
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(80), 7, (Object) null);
            Arrangement.Vertical vertical2 = vertical;
            ComposerKt.sourceInformationMarkerStart($composer, -2099120175, "CC(remember):WalletScreen.kt#9igjgp");
            boolean changed = $composer.changed($isBn) | $composer.changed($currency$delegate) | $composer.changed($totalBalance$delegate) | $composer.changed($accounts$delegate);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke(Object obj2) {
                        return WalletScreenKt.WalletScreen$lambda$22$lambda$21$lambda$20($isBn, $currency$delegate, $totalBalance$delegate, $accounts$delegate, (LazyListScope) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            LazyDslKt.LazyColumn(modifier, (LazyListState) null, paddingValues, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (Function1) obj, $composer, 24960, 234);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$22$lambda$21$lambda$20(final boolean $isBn, final State $currency$delegate, final State $totalBalance$delegate, final State $accounts$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1460894449, true, new Function3() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda9
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WalletScreenKt.WalletScreen$lambda$22$lambda$21$lambda$20$lambda$15($isBn, $currency$delegate, $totalBalance$delegate, $accounts$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1294144872, true, new Function3() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda10
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return WalletScreenKt.WalletScreen$lambda$22$lambda$21$lambda$20$lambda$16($isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        final List WalletScreen$lambda$0 = WalletScreen$lambda$0($accounts$delegate);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda12
            public final Object invoke(Object obj) {
                return WalletScreenKt.WalletScreen$lambda$22$lambda$21$lambda$20$lambda$17((AccountItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.WalletScreenKt$WalletScreen$lambda$22$lambda$21$lambda$20$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m46invoke((AccountItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m46invoke(AccountItem accountItem) {
                return null;
            }
        };
        $this$LazyColumn.items(WalletScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.WalletScreenKt$WalletScreen$lambda$22$lambda$21$lambda$20$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke(WalletScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.WalletScreenKt$WalletScreen$lambda$22$lambda$21$lambda$20$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke(WalletScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.WalletScreenKt$WalletScreen$lambda$22$lambda$21$lambda$20$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Currency WalletScreen$lambda$2;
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
                AccountItem accountItem = (AccountItem) WalletScreen$lambda$0.get(it);
                $composer.startReplaceGroup(540890453);
                ComposerKt.sourceInformation($composer, "C*133@5652L22,130@5529L163:WalletScreen.kt#2thlc2");
                WalletScreen$lambda$2 = WalletScreenKt.WalletScreen$lambda$2($currency$delegate);
                ComposerKt.sourceInformationMarkerStart($composer, -1090926783, "CC(remember):WalletScreen.kt#9igjgp");
                Object rememberedValue = $composer.rememberedValue();
                if (rememberedValue == Composer.Companion.getEmpty()) {
                    obj = new Function0<Unit>() { // from class: com.example.ui.screens.WalletScreenKt$WalletScreen$3$1$1$4$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m47invoke();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m47invoke() {
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                CommonComponentsKt.AccountCard(accountItem, WalletScreen$lambda$2, null, (Function0) obj, $composer, ((i >> 3) & 14) | 3072, 4);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$22$lambda$21$lambda$20$lambda$15(final boolean $isBn, final State $currency$delegate, final State $totalBalance$delegate, final State $accounts$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C79@3196L46,80@3261L1803,74@2950L2114:WalletScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1460894449, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WalletScreen.kt:74)");
            }
            CardKt.Card(TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), "wallet_total_balance_card"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1027431779, true, new Function3() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return WalletScreenKt.WalletScreen$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14($isBn, $currency$delegate, $totalBalance$delegate, $accounts$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0206  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit WalletScreen$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(boolean r75, androidx.compose.runtime.State r76, androidx.compose.runtime.State r77, androidx.compose.runtime.State r78, androidx.compose.foundation.layout.ColumnScope r79, androidx.compose.runtime.Composer r80, int r81) {
        /*
            Method dump skipped, instructions count: 1066
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.WalletScreenKt.WalletScreen$lambda$22$lambda$21$lambda$20$lambda$15$lambda$14(boolean, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$22$lambda$21$lambda$20$lambda$16(boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C122@5245L10,120@5115L324:WalletScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1294144872, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WalletScreen.kt:120)");
            }
            String str = $isBn ? "অ্যাকাউন্ট তালিকা" : "Accounts & Cards";
            TextKt.Text--4IGK_g(str, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 197040, 0, 65496);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object WalletScreen$lambda$22$lambda$21$lambda$20$lambda$17(AccountItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    private static final String WalletScreen$lambda$24(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String WalletScreen$lambda$27(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final AccountType WalletScreen$lambda$30(MutableState<AccountType> mutableState) {
        return (AccountType) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$33$lambda$32(MutableState $showAddDialog$delegate) {
        WalletScreen$lambda$6($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$42(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C146@6028L95:WalletScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1788807203, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous> (WalletScreen.kt:146)");
            }
            TextKt.Text--4IGK_g($isBn ? "নতুন অ্যাকাউন্ট যোগ করুন" : "Add New Account", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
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
    public static final kotlin.Unit WalletScreen$lambda$51(final androidx.compose.runtime.MutableState r56, final boolean r57, final androidx.compose.runtime.MutableState r58, final androidx.compose.runtime.State r59, androidx.compose.runtime.Composer r60, int r61) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.WalletScreenKt.WalletScreen$lambda$51(androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$51$lambda$50$lambda$44$lambda$43(MutableState $name$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $name$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$51$lambda$50$lambda$45(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C152@6390L81:WalletScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1525309422, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous>.<anonymous> (WalletScreen.kt:152)");
            }
            TextKt.Text--4IGK_g($isBn ? "অ্যাকাউন্টের নাম (যেমন: সিটি ব্যাংক, বিকাশ)" : "Account Name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$51$lambda$50$lambda$47$lambda$46(MutableState $balanceText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $balanceText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$51$lambda$50$lambda$48(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C160@6872L57:WalletScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1857952411, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous>.<anonymous> (WalletScreen.kt:160)");
            }
            TextKt.Text--4IGK_g($isBn ? "শুরুর ব্যালেন্স" : "Starting Balance", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$51$lambda$50$lambda$49(State $currency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C161@6968L27:WalletScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1792718156, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous>.<anonymous> (WalletScreen.kt:161)");
            }
            TextKt.Text--4IGK_g(WalletScreen$lambda$2($currency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$37(final TakaPulseViewModel $viewModel, final MutableState $balanceText$delegate, final MutableState $name$delegate, final MutableState $type$delegate, final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C188@8193L51,170@7336L811,191@8394L82,169@7298L1178:WalletScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1655198169, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous> (WalletScreen.kt:169)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_account_confirm_btn");
            ComposerKt.sourceInformationMarkerStart($composer, 1507543492, "CC(remember):WalletScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return WalletScreenKt.WalletScreen$lambda$37$lambda$35$lambda$34($viewModel, $balanceText$delegate, $name$delegate, $type$delegate, $showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, testTag, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(989431241, true, new Function3() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return WalletScreenKt.WalletScreen$lambda$37$lambda$36($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$37$lambda$35$lambda$34(TakaPulseViewModel $viewModel, MutableState $balanceText$delegate, MutableState $name$delegate, MutableState $type$delegate, MutableState $showAddDialog$delegate) {
        Double doubleOrNull = StringsKt.toDoubleOrNull(WalletScreen$lambda$27($balanceText$delegate));
        double bal = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        if (!StringsKt.isBlank(WalletScreen$lambda$24($name$delegate))) {
            $viewModel.addAccount(new AccountItem(0L, StringsKt.trim(WalletScreen$lambda$24($name$delegate)).toString(), WalletScreen$lambda$30($type$delegate), bal, "AccountBalance", "#5E17EB", false, ""));
            WalletScreen$lambda$6($showAddDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$37$lambda$36(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C192@8416L42:WalletScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(989431241, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous> (WalletScreen.kt:192)");
            }
            TextKt.Text--4IGK_g($isBn ? "সংরক্ষণ করুন" : "Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$41(final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C196@8563L25,196@8625L77,196@8538L164:WalletScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-66804517, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous> (WalletScreen.kt:196)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 225370004, "CC(remember):WalletScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda17
                    public final Object invoke() {
                        return WalletScreenKt.WalletScreen$lambda$41$lambda$39$lambda$38($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1279455949, true, new Function3() { // from class: com.example.ui.screens.WalletScreenKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return WalletScreenKt.WalletScreen$lambda$41$lambda$40($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$41$lambda$39$lambda$38(MutableState $showAddDialog$delegate) {
        WalletScreen$lambda$6($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletScreen$lambda$41$lambda$40(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C197@8647L37:WalletScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1279455949, $changed, -1, "com.example.ui.screens.WalletScreen.<anonymous>.<anonymous> (WalletScreen.kt:197)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
