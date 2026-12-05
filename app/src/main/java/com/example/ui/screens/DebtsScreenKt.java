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
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.model.Currency;
import com.example.model.DebtItem;
import com.example.model.DebtType;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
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

/* compiled from: DebtsScreen.kt */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aA\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0003¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0012X\u008a\u0084\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"DebtsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "(Lcom/example/viewmodel/TakaPulseViewModel;Landroidx/compose/runtime/Composer;I)V", "DebtCardItem", "debt", "Lcom/example/model/DebtItem;", "currency", "Lcom/example/model/Currency;", "isBn", "", "onSettle", "Lkotlin/Function0;", "onDelete", "(Lcom/example/model/DebtItem;Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "debts", "", "currentLang", "", "selectedTab", "", "showAddDialog", "personName", "phoneText", "amountText", "debtType", "Lcom/example/model/DebtType;", "note"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class DebtsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtCardItem$lambda$99(DebtItem debtItem, Currency currency, boolean z, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        DebtCardItem(debtItem, currency, z, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$92(TakaPulseViewModel takaPulseViewModel, int i, Composer composer, int i2) {
        DebtsScreen(takaPulseViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DebtsScreen(final TakaPulseViewModel viewModel, Composer $composer, final int $changed) {
        Object obj;
        boolean z;
        Object obj2;
        Object obj3;
        List willGetDebts;
        Object obj4;
        SnapshotMutationPolicy snapshotMutationPolicy;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        final MutableState showAddDialog$delegate;
        Object obj10;
        final TakaPulseViewModel takaPulseViewModel = viewModel;
        Intrinsics.checkNotNullParameter(takaPulseViewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(-1058917722);
        ComposerKt.sourceInformation($composer2, "C(DebtsScreen)29@1152L29,30@1228L29,31@1311L29,34@1400L33,35@1504L34,37@1563L89,38@1677L89,44@1932L425,56@2390L416,68@2858L6450,43@1905L7403:DebtsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(takaPulseViewModel) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1058917722, $dirty2, -1, "com.example.ui.screens.DebtsScreen (DebtsScreen.kt:28)");
            }
            State debts$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getDebts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(DebtsScreen$lambda$2(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, 287330567, "CC(remember):DebtsScreen.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            final MutableIntState selectedTab$delegate = (MutableIntState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 287333896, "CC(remember):DebtsScreen.kt#9igjgp");
            Object rememberedValue2 = $composer2.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                z = false;
                obj2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj2);
            } else {
                z = false;
                obj2 = rememberedValue2;
            }
            final MutableState showAddDialog$delegate2 = (MutableState) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            List<DebtItem> DebtsScreen$lambda$0 = DebtsScreen$lambda$0(debts$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, 287335839, "CC(remember):DebtsScreen.kt#9igjgp");
            boolean changed = $composer2.changed(DebtsScreen$lambda$0);
            Object rememberedValue3 = $composer2.rememberedValue();
            if (changed || rememberedValue3 == Composer.Companion.getEmpty()) {
                Iterable DebtsScreen$lambda$02 = DebtsScreen$lambda$0(debts$delegate);
                Collection arrayList = new ArrayList();
                for (Object obj11 : DebtsScreen$lambda$02) {
                    DebtItem debtItem = (DebtItem) obj11;
                    boolean z2 = changed;
                    if ((debtItem.getType() != DebtType.LENT_TO_RECEIVE || debtItem.isSettled()) ? z : true) {
                        arrayList.add(obj11);
                    }
                    changed = z2;
                }
                obj3 = (List) arrayList;
                $composer2.updateRememberedValue(obj3);
            } else {
                obj3 = rememberedValue3;
            }
            List willGetDebts2 = (List) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            List<DebtItem> DebtsScreen$lambda$03 = DebtsScreen$lambda$0(debts$delegate);
            ComposerKt.sourceInformationMarkerStart($composer2, 287339487, "CC(remember):DebtsScreen.kt#9igjgp");
            boolean changed2 = $composer2.changed(DebtsScreen$lambda$03);
            int i = 0;
            Object rememberedValue4 = $composer2.rememberedValue();
            if (changed2 || rememberedValue4 == Composer.Companion.getEmpty()) {
                Iterable DebtsScreen$lambda$04 = DebtsScreen$lambda$0(debts$delegate);
                willGetDebts = willGetDebts2;
                Collection arrayList2 = new ArrayList();
                for (Object obj12 : DebtsScreen$lambda$04) {
                    boolean z3 = changed2;
                    DebtItem debtItem2 = (DebtItem) obj12;
                    int i2 = i;
                    Object obj13 = rememberedValue4;
                    if ((debtItem2.getType() != DebtType.BORROWED_TO_PAY || debtItem2.isSettled()) ? z : true) {
                        arrayList2.add(obj12);
                    }
                    changed2 = z3;
                    i = i2;
                    rememberedValue4 = obj13;
                }
                obj4 = (List) arrayList2;
                $composer2.updateRememberedValue(obj4);
            } else {
                willGetDebts = willGetDebts2;
                obj4 = rememberedValue4;
            }
            final List willGiveDebts = (List) obj4;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Iterator it = willGetDebts.iterator();
            double totalWillGive = 0.0d;
            double totalWillGet = 0.0d;
            while (it.hasNext()) {
                totalWillGet += ((DebtItem) it.next()).getRemainingAmount();
            }
            Iterator it2 = willGiveDebts.iterator();
            while (it2.hasNext()) {
                totalWillGive += ((DebtItem) it2.next()).getRemainingAmount();
            }
            Function2 rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1155735650, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj14, Object obj15) {
                    return DebtsScreenKt.DebtsScreen$lambda$16(isBn, (Composer) obj14, ((Integer) obj15).intValue());
                }
            }, $composer2, 54);
            Function2 rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1644327361, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj14, Object obj15) {
                    return DebtsScreenKt.DebtsScreen$lambda$19(showAddDialog$delegate2, (Composer) obj14, ((Integer) obj15).intValue());
                }
            }, $composer2, 54);
            final List willGetDebts3 = willGetDebts;
            final double totalWillGive2 = totalWillGive;
            final double totalWillGet2 = totalWillGet;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, rememberComposableLambda, (Function2) null, (Function2) null, rememberComposableLambda2, 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-1326111113, true, new Function3() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj14, Object obj15, Object obj16) {
                    return DebtsScreenKt.DebtsScreen$lambda$43(willGetDebts3, willGiveDebts, currency$delegate, isBn, viewModel, totalWillGet2, totalWillGive2, selectedTab$delegate, (PaddingValues) obj14, (Composer) obj15, ((Integer) obj16).intValue());
                }
            }, $composer2, 54), $composer2, 806903856, 429);
            if (DebtsScreen$lambda$7(showAddDialog$delegate2)) {
                $composer2.startReplaceGroup(325347722);
                ComposerKt.sourceInformation($composer2, "216@9361L31,217@9418L31,218@9476L31,219@9532L105,220@9658L31,223@9743L25,290@13385L1068,313@14483L196,224@9790L98,225@9909L3446,222@9699L4990");
                ComposerKt.sourceInformationMarkerStart($composer2, 287585317, "CC(remember):DebtsScreen.kt#9igjgp");
                Object rememberedValue5 = $composer2.rememberedValue();
                if (rememberedValue5 == Composer.Companion.getEmpty()) {
                    snapshotMutationPolicy = null;
                    obj5 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                    $composer2.updateRememberedValue(obj5);
                } else {
                    snapshotMutationPolicy = null;
                    obj5 = rememberedValue5;
                }
                final MutableState personName$delegate = (MutableState) obj5;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 287587141, "CC(remember):DebtsScreen.kt#9igjgp");
                Object rememberedValue6 = $composer2.rememberedValue();
                if (rememberedValue6 == Composer.Companion.getEmpty()) {
                    obj6 = SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    $composer2.updateRememberedValue(obj6);
                } else {
                    obj6 = rememberedValue6;
                }
                final MutableState phoneText$delegate = (MutableState) obj6;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 287588997, "CC(remember):DebtsScreen.kt#9igjgp");
                Object rememberedValue7 = $composer2.rememberedValue();
                if (rememberedValue7 == Composer.Companion.getEmpty()) {
                    obj7 = SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    $composer2.updateRememberedValue(obj7);
                } else {
                    obj7 = rememberedValue7;
                }
                final MutableState amountText$delegate = (MutableState) obj7;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 287590863, "CC(remember):DebtsScreen.kt#9igjgp");
                Object rememberedValue8 = $composer2.rememberedValue();
                if (rememberedValue8 == Composer.Companion.getEmpty()) {
                    obj8 = SnapshotStateKt.mutableStateOf$default(DebtsScreen$lambda$4(selectedTab$delegate) == 0 ? DebtType.LENT_TO_RECEIVE : DebtType.BORROWED_TO_PAY, snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    $composer2.updateRememberedValue(obj8);
                } else {
                    obj8 = rememberedValue8;
                }
                final MutableState debtType$delegate = (MutableState) obj8;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 287594821, "CC(remember):DebtsScreen.kt#9igjgp");
                Object rememberedValue9 = $composer2.rememberedValue();
                if (rememberedValue9 == Composer.Companion.getEmpty()) {
                    obj9 = SnapshotStateKt.mutableStateOf$default("", snapshotMutationPolicy, 2, snapshotMutationPolicy);
                    $composer2.updateRememberedValue(obj9);
                } else {
                    obj9 = rememberedValue9;
                }
                final MutableState note$delegate = (MutableState) obj9;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerStart($composer2, 287597535, "CC(remember):DebtsScreen.kt#9igjgp");
                Object rememberedValue10 = $composer2.rememberedValue();
                if (rememberedValue10 == Composer.Companion.getEmpty()) {
                    showAddDialog$delegate = showAddDialog$delegate2;
                    obj10 = new Function0() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda12
                        public final Object invoke() {
                            return DebtsScreenKt.DebtsScreen$lambda$60$lambda$59(showAddDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(obj10);
                } else {
                    showAddDialog$delegate = showAddDialog$delegate2;
                    obj10 = rememberedValue10;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                takaPulseViewModel = viewModel;
                final MutableState showAddDialog$delegate3 = showAddDialog$delegate;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj10, ComposableLambdaKt.rememberComposableLambda(-1111573005, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda13
                    public final Object invoke(Object obj14, Object obj15) {
                        return DebtsScreenKt.DebtsScreen$lambda$64(takaPulseViewModel, amountText$delegate, personName$delegate, phoneText$delegate, debtType$delegate, note$delegate, showAddDialog$delegate3, isBn, (Composer) obj14, ((Integer) obj15).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(817359221, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda14
                    public final Object invoke(Object obj14, Object obj15) {
                        return DebtsScreenKt.DebtsScreen$lambda$68(showAddDialog$delegate3, isBn, (Composer) obj14, ((Integer) obj15).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-1548675849, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke(Object obj14, Object obj15) {
                        return DebtsScreenKt.DebtsScreen$lambda$69(isBn, (Composer) obj14, ((Integer) obj15).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(1563273912, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda16
                    public final Object invoke(Object obj14, Object obj15) {
                        return DebtsScreenKt.DebtsScreen$lambda$91(debtType$delegate, isBn, personName$delegate, phoneText$delegate, amountText$delegate, currency$delegate, note$delegate, (Composer) obj14, ((Integer) obj15).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
                $composer2 = $composer2;
            } else {
                takaPulseViewModel = viewModel;
                $composer2 = $composer2;
                $composer2.startReplaceGroup(315922172);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj14, Object obj15) {
                    return DebtsScreenKt.DebtsScreen$lambda$92(takaPulseViewModel, $changed, (Composer) obj14, ((Integer) obj15).intValue());
                }
            });
        }
    }

    private static final List<DebtItem> DebtsScreen$lambda$0(State<? extends List<DebtItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency DebtsScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String DebtsScreen$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final int DebtsScreen$lambda$4(MutableIntState $selectedTab$delegate) {
        return ((IntState) $selectedTab$delegate).getIntValue();
    }

    private static final boolean DebtsScreen$lambda$7(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void DebtsScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$16(final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C46@1981L255,53@2281L52,45@1946L401:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1155735650, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous> (DebtsScreen.kt:45)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(-1658273754, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda25
                public final Object invoke(Object obj, Object obj2) {
                    return DebtsScreenKt.DebtsScreen$lambda$16$lambda$15($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, (Function2) null, (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 6, 190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$16$lambda$15(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C47@2003L215:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1658273754, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous> (DebtsScreen.kt:47)");
            }
            TextKt.Text--4IGK_g($isBn ? "দেনা-পাওনা খাতা" : "Debt & Khata Manager", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$19(final MutableState $showAddDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C58@2452L24,57@2404L392:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1644327361, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous> (DebtsScreen.kt:57)");
            }
            long takaPulseRoyalPurple = ColorKt.getTakaPulseRoyalPurple();
            long j = Color.Companion.getWhite-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_debt_fab");
            ComposerKt.sourceInformationMarkerStart($composer, 349373015, "CC(remember):DebtsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda31
                    public final Object invoke() {
                        return DebtsScreenKt.DebtsScreen$lambda$19$lambda$18$lambda$17($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, testTag, circleShape, takaPulseRoyalPurple, j, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$DebtsScreenKt.INSTANCE.getLambda$1782256509$app(), $composer, 12610614, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$19$lambda$18$lambda$17(MutableState $showAddDialog$delegate) {
        DebtsScreen$lambda$8($showAddDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x07de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DebtsScreen$lambda$43(final java.util.List r101, final java.util.List r102, final androidx.compose.runtime.State r103, final boolean r104, final com.example.viewmodel.TakaPulseViewModel r105, final double r106, final double r108, final androidx.compose.runtime.MutableIntState r110, androidx.compose.foundation.layout.PaddingValues r111, androidx.compose.runtime.Composer r112, int r113) {
        /*
            Method dump skipped, instructions count: 2020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.DebtsScreenKt.DebtsScreen$lambda$43(java.util.List, java.util.List, androidx.compose.runtime.State, boolean, com.example.viewmodel.TakaPulseViewModel, double, double, androidx.compose.runtime.MutableIntState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DebtsScreen$lambda$43$lambda$42$lambda$26$lambda$22(double r83, boolean r85, androidx.compose.runtime.State r86, androidx.compose.foundation.layout.ColumnScope r87, androidx.compose.runtime.Composer r88, int r89) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$26$lambda$22(double, boolean, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DebtsScreen$lambda$43$lambda$42$lambda$26$lambda$25(double r83, boolean r85, androidx.compose.runtime.State r86, androidx.compose.foundation.layout.ColumnScope r87, androidx.compose.runtime.Composer r88, int r89) {
        /*
            Method dump skipped, instructions count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$26$lambda$25(double, boolean, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$43$lambda$42$lambda$33(final MutableIntState $selectedTab$delegate, final boolean $isBn, final List $willGetDebts, final List $willGiveDebts, Composer $composer, int $changed) {
        Object obj;
        final MutableIntState mutableIntState;
        Object obj2;
        ComposerKt.sourceInformation($composer, "C150@6569L19,151@6617L299,148@6485L449,160@7035L19,161@7083L297,158@6951L447:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(34206341, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:148)");
            }
            boolean z = DebtsScreen$lambda$4($selectedTab$delegate) == 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1487441384, "CC(remember):DebtsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$28$lambda$27($selectedTab$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabKt.Tab-wqdebIU(z, (Function0) obj, (Modifier) null, false, ComposableLambdaKt.rememberComposableLambda(-517057045, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj3, Object obj4) {
                    return DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$29($isBn, $willGetDebts, $selectedTab$delegate, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), (Function2) null, 0L, 0L, (MutableInteractionSource) null, $composer, 24624, 492);
            boolean z2 = DebtsScreen$lambda$4($selectedTab$delegate) == 1;
            ComposerKt.sourceInformationMarkerStart($composer, -1487426472, "CC(remember):DebtsScreen.kt#9igjgp");
            Object rememberedValue2 = $composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                mutableIntState = $selectedTab$delegate;
                obj2 = new Function0() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda20
                    public final Object invoke() {
                        return DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$31$lambda$30(mutableIntState);
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                mutableIntState = $selectedTab$delegate;
                obj2 = rememberedValue2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TabKt.Tab-wqdebIU(z2, (Function0) obj2, (Modifier) null, false, ComposableLambdaKt.rememberComposableLambda(1767040802, true, new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj3, Object obj4) {
                    return DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$32($isBn, $willGiveDebts, mutableIntState, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), (Function2) null, 0L, 0L, (MutableInteractionSource) null, $composer, 24624, 492);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$28$lambda$27(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$29(boolean $isBn, List $willGetDebts, MutableIntState $selectedTab$delegate, Composer $composer, int $changed) {
        StringBuilder sb;
        String str;
        ComposerKt.sourceInformation($composer, "C152@6643L251:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-517057045, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:152)");
            }
            int size = $willGetDebts.size();
            if ($isBn) {
                sb = new StringBuilder();
                str = "পাওনা (";
            } else {
                sb = new StringBuilder();
                str = "Receivable (";
            }
            TextKt.Text--4IGK_g(sb.append(str).append(size).append(")").toString(), (Modifier) null, 0L, 0L, (FontStyle) null, DebtsScreen$lambda$4($selectedTab$delegate) == 0 ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$31$lambda$30(MutableIntState $selectedTab$delegate) {
        $selectedTab$delegate.setIntValue(1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$43$lambda$42$lambda$33$lambda$32(boolean $isBn, List $willGiveDebts, MutableIntState $selectedTab$delegate, Composer $composer, int $changed) {
        StringBuilder sb;
        String str;
        ComposerKt.sourceInformation($composer, "C162@7109L249:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1767040802, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:162)");
            }
            int size = $willGiveDebts.size();
            if ($isBn) {
                sb = new StringBuilder();
                str = "দেনা (";
            } else {
                sb = new StringBuilder();
                str = "Payable (";
            }
            TextKt.Text--4IGK_g(sb.append(str).append(size).append(")").toString(), (Modifier) null, 0L, 0L, (FontStyle) null, DebtsScreen$lambda$4($selectedTab$delegate) == 1 ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40(final List $currentList, final boolean $isBn, final TakaPulseViewModel $viewModel, final State $currency$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda32
            public final Object invoke(Object obj) {
                return DebtsScreenKt.DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36((DebtItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.DebtsScreenKt$DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m29invoke((DebtItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m29invoke(DebtItem debtItem) {
                return null;
            }
        };
        $this$LazyColumn.items($currentList.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.DebtsScreenKt$DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($currentList.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.DebtsScreenKt$DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke($currentList.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.DebtsScreenKt$DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x0112  */
            /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.foundation.lazy.LazyItemScope r20, int r21, androidx.compose.runtime.Composer r22, int r23) {
                /*
                    Method dump skipped, instructions count: 278
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.DebtsScreenKt$DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$$inlined$items$default$4.invoke(androidx.compose.foundation.lazy.LazyItemScope, int, androidx.compose.runtime.Composer, int):void");
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object DebtsScreen$lambda$43$lambda$42$lambda$41$lambda$40$lambda$36(DebtItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    private static final String DebtsScreen$lambda$45(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DebtsScreen$lambda$48(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String DebtsScreen$lambda$51(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final DebtType DebtsScreen$lambda$54(MutableState<DebtType> mutableState) {
        return (DebtType) ((State) mutableState).getValue();
    }

    private static final String DebtsScreen$lambda$57(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$60$lambda$59(MutableState $showAddDialog$delegate) {
        DebtsScreen$lambda$8($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$69(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C224@9792L94:DebtsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1548675849, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous> (DebtsScreen.kt:224)");
            }
            TextKt.Text--4IGK_g($isBn ? "নতুন দেনা/পাওনা যোগ" : "Add New Debt Record", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DebtsScreen$lambda$91(final androidx.compose.runtime.MutableState r64, final boolean r65, final androidx.compose.runtime.MutableState r66, final androidx.compose.runtime.MutableState r67, final androidx.compose.runtime.MutableState r68, final androidx.compose.runtime.State r69, final androidx.compose.runtime.MutableState r70, androidx.compose.runtime.Composer r71, int r72) {
        /*
            Method dump skipped, instructions count: 1745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.DebtsScreenKt.DebtsScreen$lambda$91(androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$76$lambda$71$lambda$70(MutableState $debtType$delegate) {
        $debtType$delegate.setValue(DebtType.LENT_TO_RECEIVE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$76$lambda$72(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C237@10744L37:DebtsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1820470658, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:237)");
            }
            TextKt.Text--4IGK_g($isBn ? "পাব" : "Will Get", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$76$lambda$74$lambda$73(MutableState $debtType$delegate) {
        $debtType$delegate.setValue(DebtType.BORROWED_TO_PAY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$76$lambda$75(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C248@11449L38:DebtsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-160194823, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:248)");
            }
            TextKt.Text--4IGK_g($isBn ? "দেব" : "Will Give", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$78$lambda$77(MutableState $personName$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $personName$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$79(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C255@11715L51:DebtsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(501697864, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:255)");
            }
            TextKt.Text--4IGK_g($isBn ? "ব্যক্তির নাম" : "Person's Name", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$81$lambda$80(MutableState $phoneText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $phoneText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$82(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C264@12159L70:DebtsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1736457089, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:264)");
            }
            TextKt.Text--4IGK_g($isBn ? "মোবাইল নম্বর (ঐচ্ছিক)" : "Phone Number (Optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$84$lambda$83(MutableState $amountText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $amountText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$85(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C273@12595L44:DebtsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-729534400, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:273)");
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
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$86(State $currency$delegate, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C274@12678L27:DebtsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-514941617, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:274)");
            }
            TextKt.Text--4IGK_g(DebtsScreen$lambda$1($currency$delegate).getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$88$lambda$87(MutableState $note$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $note$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$91$lambda$90$lambda$89(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C283@13088L49:DebtsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(277388289, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:283)");
            }
            TextKt.Text--4IGK_g($isBn ? "নোট / কারণ" : "Note / Reason", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$64(final TakaPulseViewModel $viewModel, final MutableState $amountText$delegate, final MutableState $personName$delegate, final MutableState $phoneText$delegate, final MutableState $debtType$delegate, final MutableState $note$delegate, final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C306@14168L51,292@13441L681,309@14362L77,291@13403L1036:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1111573005, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous> (DebtsScreen.kt:291)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "debt_save_button");
            ComposerKt.sourceInformationMarkerStart($composer, 1225201372, "CC(remember):DebtsScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda23
                    public final Object invoke() {
                        return DebtsScreenKt.DebtsScreen$lambda$64$lambda$62$lambda$61($viewModel, $amountText$delegate, $personName$delegate, $phoneText$delegate, $debtType$delegate, $note$delegate, $showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, testTag, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1538010595, true, new Function3() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return DebtsScreenKt.DebtsScreen$lambda$64$lambda$63($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$64$lambda$62$lambda$61(TakaPulseViewModel $viewModel, MutableState $amountText$delegate, MutableState $personName$delegate, MutableState $phoneText$delegate, MutableState $debtType$delegate, MutableState $note$delegate, MutableState $showAddDialog$delegate) {
        Double doubleOrNull = StringsKt.toDoubleOrNull(DebtsScreen$lambda$51($amountText$delegate));
        double amount = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        if (!StringsKt.isBlank(DebtsScreen$lambda$45($personName$delegate)) && amount > 0.0d) {
            $viewModel.addDebt(StringsKt.trim(DebtsScreen$lambda$45($personName$delegate)).toString(), StringsKt.trim(DebtsScreen$lambda$48($phoneText$delegate)).toString(), amount, DebtsScreen$lambda$54($debtType$delegate), Long.valueOf(System.currentTimeMillis() + 604800000), DebtsScreen$lambda$57($note$delegate));
            DebtsScreen$lambda$8($showAddDialog$delegate, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$64$lambda$63(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C310@14384L37:DebtsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1538010595, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous> (DebtsScreen.kt:310)");
            }
            TextKt.Text--4IGK_g($isBn ? "সংরক্ষণ" : "Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$68(final MutableState $showAddDialog$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C314@14526L25,314@14588L77,314@14501L164:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(817359221, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous> (DebtsScreen.kt:314)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -496802386, "CC(remember):DebtsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return DebtsScreenKt.DebtsScreen$lambda$68$lambda$66$lambda$65($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(1270156263, true, new Function3() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return DebtsScreenKt.DebtsScreen$lambda$68$lambda$67($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$68$lambda$66$lambda$65(MutableState $showAddDialog$delegate) {
        DebtsScreen$lambda$8($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtsScreen$lambda$68$lambda$67(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C315@14610L37:DebtsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1270156263, $changed, -1, "com.example.ui.screens.DebtsScreen.<anonymous>.<anonymous> (DebtsScreen.kt:315)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DebtCardItem(final DebtItem debt, final Currency currency, final boolean isBn, final Function0<Unit> function0, final Function0<Unit> function02, Composer $composer, final int $changed) {
        DebtItem debtItem;
        Currency currency2;
        boolean z;
        Function0<Unit> function03;
        Composer $composer2 = $composer.startRestartGroup(1180651989);
        ComposerKt.sourceInformation($composer2, "C(DebtCardItem)P(1!2,4)336@15096L40,337@15143L2104,333@14973L2274:DebtsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            debtItem = debt;
            $dirty |= $composer2.changedInstance(debtItem) ? 4 : 2;
        } else {
            debtItem = debt;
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
            function03 = function0;
            $dirty |= $composer2.changedInstance(function03) ? 2048 : 1024;
        } else {
            function03 = function0;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function02) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1180651989, $dirty, -1, "com.example.ui.screens.DebtCardItem (DebtsScreen.kt:329)");
            }
            final double remaining = debtItem.getRemainingAmount();
            boolean isGet = debtItem.getType() == DebtType.LENT_TO_RECEIVE;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18));
            final boolean isGet2 = isGet;
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getWhite-0d7_KjU(), 0L, 0L, 0L, $composer2, (CardDefaults.$stable << 12) | 6, 14);
            $composer2 = $composer2;
            final DebtItem debtItem2 = debtItem;
            final Currency currency3 = currency2;
            final boolean z2 = z;
            final Function0<Unit> function04 = function03;
            CardKt.Card(fillMaxWidth$default, shape, cardColors, (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-593141085, true, new Function3() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return DebtsScreenKt.DebtCardItem$lambda$98(debtItem2, currency3, remaining, isGet2, function04, function02, z2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.DebtsScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj, Object obj2) {
                    return DebtsScreenKt.DebtCardItem$lambda$99(debt, currency, isBn, function0, function02, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0703  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0452 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DebtCardItem$lambda$98(com.example.model.DebtItem r91, com.example.model.Currency r92, double r93, boolean r95, kotlin.jvm.functions.Function0 r96, kotlin.jvm.functions.Function0 r97, final boolean r98, androidx.compose.foundation.layout.ColumnScope r99, androidx.compose.runtime.Composer r100, int r101) {
        /*
            Method dump skipped, instructions count: 1801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.DebtsScreenKt.DebtCardItem$lambda$98(com.example.model.DebtItem, com.example.model.Currency, double, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DebtCardItem$lambda$98$lambda$97$lambda$96$lambda$95$lambda$94(boolean $isBn, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C379@16831L86:DebtsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-271793871, $changed, -1, "com.example.ui.screens.DebtCardItem.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DebtsScreen.kt:379)");
            }
            TextKt.Text--4IGK_g($isBn ? "পরিশোধ" : "Settle", (Modifier) null, ColorKt.getTakaPulseRoyalPurple(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3456, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
