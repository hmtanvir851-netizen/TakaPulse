package com.example.ui.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationRailItemColors;
import androidx.compose.material3.NavigationRailItemDefaults;
import androidx.compose.material3.NavigationRailKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import androidx.compose.ui.unit.TextUnitKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.PopUpToBuilder;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostKt;
import com.example.R;
import com.example.model.Currency;
import com.example.ui.components.FloatingCurvedBottomBarKt;
import com.example.ui.navigation.Screen;
import com.example.ui.screens.AiAssistantScreenKt;
import com.example.ui.screens.AiMonthlyReportScreenKt;
import com.example.ui.screens.AnalyticsScreenKt;
import com.example.ui.screens.BudgetsScreenKt;
import com.example.ui.screens.CurrencyConverterScreenKt;
import com.example.ui.screens.DebtsScreenKt;
import com.example.ui.screens.ReceiptScannerScreenKt;
import com.example.ui.screens.RecurringBillsScreenKt;
import com.example.ui.screens.SavingsGoalsScreenKt;
import com.example.ui.screens.SettingsScreenKt;
import com.example.ui.screens.TransactionsScreenKt;
import com.example.ui.screens.WalletScreenKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TakaPulseNavGraph.kt */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\u001a\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\u0010\t\u001aa\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003¢\u0006\u0002\u0010\u0016\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006 \u0010\"\u001a\u0018\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010#X\u008a\u008e\u0002²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u0084\u0002²\u0006\n\u0010&\u001a\u00020'X\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020)X\u008a\u0084\u0002"}, d2 = {"bottomNavItems", "", "Lcom/example/ui/navigation/Screen;", "getBottomNavItems", "()Ljava/util/List;", "TakaPulseApp", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "(Lcom/example/viewmodel/TakaPulseViewModel;Landroidx/compose/runtime/Composer;I)V", "TakaPulseNavContent", "navController", "Landroidx/navigation/NavHostController;", "showAddDialogOnTx", "", "showTransferDialogOnTx", "onResetAddTx", "Lkotlin/Function0;", "onResetTransferTx", "onOpenTransferTx", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/navigation/NavHostController;Lcom/example/viewmodel/TakaPulseViewModel;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "isOnboarded", "isUnlocked", "isPinEnabled", "isBiometricEnabled", "pinErrorMessage", "", "currentLang", "userMessage", "openAddTxRequested", "showAuthScreenAfterWelcome", "pendingWelcomeConfig", "Lkotlin/Triple;", "navBackStackEntry", "Landroidx/navigation/NavBackStackEntry;", "totalBalance", "", "currency", "Lcom/example/model/Currency;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes6.dex */
public final class TakaPulseNavGraphKt {
    private static final List<Screen> bottomNavItems = CollectionsKt.listOf(new Screen[]{Screen.Home.INSTANCE, Screen.Ai.INSTANCE, Screen.Analytics.INSTANCE, Screen.Wallets.INSTANCE, Screen.Debts.INSTANCE, Screen.Settings.INSTANCE});

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$29(TakaPulseViewModel takaPulseViewModel, int i, Composer composer, int i2) {
        TakaPulseApp(takaPulseViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$34(TakaPulseViewModel takaPulseViewModel, int i, Composer composer, int i2) {
        TakaPulseApp(takaPulseViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$88(TakaPulseViewModel takaPulseViewModel, int i, Composer composer, int i2) {
        TakaPulseApp(takaPulseViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$164(NavHostController navHostController, TakaPulseViewModel takaPulseViewModel, boolean z, boolean z2, Function0 function0, Function0 function02, Function0 function03, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TakaPulseNavContent(navHostController, takaPulseViewModel, z, z2, function0, function02, function03, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final List<Screen> getBottomNavItems() {
        return bottomNavItems;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0436  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TakaPulseApp(final com.example.viewmodel.TakaPulseViewModel r33, androidx.compose.runtime.Composer r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseApp(com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.Composer, int):void");
    }

    private static final boolean TakaPulseApp$lambda$0(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean TakaPulseApp$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean TakaPulseApp$lambda$2(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean TakaPulseApp$lambda$3(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final String TakaPulseApp$lambda$4(State<String> state) {
        return (String) state.getValue();
    }

    private static final String TakaPulseApp$lambda$5(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String TakaPulseApp$lambda$6(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TakaPulseApp$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TakaPulseApp$lambda$9(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final boolean TakaPulseApp$lambda$12(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void TakaPulseApp$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TakaPulseApp$lambda$14(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final boolean TakaPulseApp$lambda$18(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void TakaPulseApp$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Triple<String, String, String> TakaPulseApp$lambda$21(MutableState<Triple<String, String, String>> mutableState) {
        return (Triple) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$24$lambda$23(TakaPulseViewModel $viewModel, MutableState $pendingWelcomeConfig$delegate, MutableState $showAuthScreenAfterWelcome$delegate) {
        String str;
        String str2;
        Triple config = TakaPulseApp$lambda$21($pendingWelcomeConfig$delegate);
        if (config == null || (str = (String) config.getFirst()) == null) {
            str = "bn";
        }
        if (config == null || (str2 = (String) config.getSecond()) == null) {
            str2 = "BDT";
        }
        $viewModel.completeOnboarding(str, str2, config != null ? (String) config.getThird() : null);
        TakaPulseApp$lambda$19($showAuthScreenAfterWelcome$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$26$lambda$25(TakaPulseViewModel $viewModel, MutableState $pendingWelcomeConfig$delegate, MutableState $showAuthScreenAfterWelcome$delegate) {
        String str;
        String str2;
        Triple config = TakaPulseApp$lambda$21($pendingWelcomeConfig$delegate);
        if (config == null || (str = (String) config.getFirst()) == null) {
            str = "bn";
        }
        if (config == null || (str2 = (String) config.getSecond()) == null) {
            str2 = "BDT";
        }
        $viewModel.completeOnboarding(str, str2, config != null ? (String) config.getThird() : null);
        TakaPulseApp$lambda$19($showAuthScreenAfterWelcome$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$28$lambda$27(MutableState $pendingWelcomeConfig$delegate, MutableState $showAuthScreenAfterWelcome$delegate, String lang, String curr, String pin) {
        Intrinsics.checkNotNullParameter(lang, "lang");
        Intrinsics.checkNotNullParameter(curr, "curr");
        $pendingWelcomeConfig$delegate.setValue(new Triple(lang, curr, pin));
        TakaPulseApp$lambda$19($showAuthScreenAfterWelcome$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final boolean TakaPulseApp$lambda$31$lambda$30(TakaPulseViewModel $viewModel, String entered) {
        Intrinsics.checkNotNullParameter(entered, "entered");
        return $viewModel.verifyPin(entered);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$33$lambda$32(TakaPulseViewModel $viewModel) {
        $viewModel.unlockWithBiometric();
        return Unit.INSTANCE;
    }

    private static final NavBackStackEntry TakaPulseApp$lambda$35(State<NavBackStackEntry> state) {
        return (NavBackStackEntry) state.getValue();
    }

    private static final double TakaPulseApp$lambda$36(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final Currency TakaPulseApp$lambda$37(State<Currency> state) {
        return (Currency) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseApp$lambda$87(final boolean r74, final androidx.compose.runtime.State r75, final androidx.compose.runtime.State r76, final java.lang.String r77, final androidx.navigation.NavHostController r78, final com.example.viewmodel.TakaPulseViewModel r79, final androidx.compose.material3.SnackbarHostState r80, final androidx.compose.runtime.MutableState r81, final androidx.compose.runtime.MutableState r82, androidx.compose.foundation.layout.BoxWithConstraintsScope r83, androidx.compose.runtime.Composer r84, int r85) {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseApp$lambda$87(boolean, androidx.compose.runtime.State, androidx.compose.runtime.State, java.lang.String, androidx.navigation.NavHostController, com.example.viewmodel.TakaPulseViewModel, androidx.compose.material3.SnackbarHostState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x04dc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0364 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x087a A[EDGE_INSN: B:75:0x087a->B:76:0x087a BREAK  A[LOOP:0: B:60:0x077e->B:71:0x0832], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0949  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x09fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0b1e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0a0a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x095f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0918  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseApp$lambda$87$lambda$75$lambda$57(final boolean r163, final androidx.compose.runtime.State r164, final androidx.compose.runtime.State r165, final java.lang.String r166, final androidx.navigation.NavHostController r167, final com.example.viewmodel.TakaPulseViewModel r168, androidx.compose.runtime.Composer r169, int r170) {
        /*
            Method dump skipped, instructions count: 2852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$57(boolean, androidx.compose.runtime.State, androidx.compose.runtime.State, java.lang.String, androidx.navigation.NavHostController, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$40(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C289@14130L10,292@14365L11,287@13922L647:TakaPulseNavGraph.kt#biq6wt");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153798513, $changed, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:287)");
            }
            TextKt.Text--4IGK_g($isBn ? "উদ্যোগ ও পরিচালনায় OVRANEQ Technologies" : "Powered by OVRANEQ Technologies", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8), Dp.constructor-impl(6)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), TextUnitKt.getSp(9.5d), FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (Object) null), $composer, 48, 0, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$42(boolean r83, androidx.compose.runtime.State r84, androidx.compose.runtime.State r85, androidx.compose.runtime.Composer r86, int r87) {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$42(boolean, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$46$lambda$45(String $currentRoute, Screen $screen, final NavHostController $navController) {
        if (!Intrinsics.areEqual($currentRoute, $screen.getRoute())) {
            $navController.navigate($screen.getRoute(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj) {
                    return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$46$lambda$45$lambda$44($navController, (NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$46$lambda$45$lambda$44(NavHostController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda14
            public final Object invoke(Object obj) {
                return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$46$lambda$45$lambda$44$lambda$43((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$46$lambda$45$lambda$44$lambda$43(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$48(boolean r83, com.example.ui.navigation.Screen r84, boolean r85, androidx.compose.runtime.Composer r86, int r87) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$50$lambda$49$lambda$48(boolean, com.example.ui.navigation.Screen, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$55$lambda$52$lambda$51(TakaPulseViewModel $viewModel) {
        $viewModel.toggleQuickLanguage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$55$lambda$54(boolean r81, androidx.compose.runtime.Composer r82, int r83) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$57$lambda$56$lambda$55$lambda$54(boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$59(boolean $isBn, ColumnScope $this$NavigationRail, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter($this$NavigationRail, "$this$NavigationRail");
        ComposerKt.sourceInformation($composer, "C416@22517L1278:TakaPulseNavGraph.kt#biq6wt");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-588803626, $changed, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:416)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(18), 0.0f, Dp.constructor-impl(12), 5, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((390 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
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
            int i3 = ((390 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 2019253144, "C421@22843L68,420@22790L413,427@23236L40,430@23456L10,432@23616L11,428@23309L456:TakaPulseNavGraph.kt#biq6wt");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.takapulse_official_icon, $composer, 0), "TakaPulse Logo", ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12))), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, $composer, 48, 120);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
            TextKt.Text--4IGK_g($isBn ? "টাকা পালস" : "TakaPulse", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), TextUnitKt.getSp(10), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777208, (Object) null), $composer, 0, 0, 65534);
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
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$67(String $currentRoute, final NavHostController $navController, final boolean $isBn, ColumnScope $this$NavigationRail, Composer $composer, int $changed) {
        Object obj;
        final String str = $currentRoute;
        Composer composer = $composer;
        Intrinsics.checkNotNullParameter($this$NavigationRail, "$this$NavigationRail");
        ComposerKt.sourceInformation(composer, "C439@23870L38,480@26449L38:TakaPulseNavGraph.kt#biq6wt");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= composer.changed($this$NavigationRail) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(727962132, $dirty2, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:439)");
            }
            int i = 0;
            SpacerKt.Spacer(ColumnScope.weight$default($this$NavigationRail, Modifier.Companion, 1.0f, false, 2, (Object) null), composer, 0);
            composer.startReplaceGroup(-508054592);
            ComposerKt.sourceInformation(composer, "*444@24187L609,455@24837L382,462@25261L514,472@25923L11,473@26014L11,474@26102L11,475@26204L11,476@26306L11,471@25845L523,442@24070L2328");
            for (final Screen screen : bottomNavItems) {
                final boolean areEqual = Intrinsics.areEqual(str, screen.getRoute());
                ComposerKt.sourceInformationMarkerStart(composer, -543646774, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
                boolean changed = composer.changed(str) | composer.changed(screen) | composer.changedInstance($navController);
                Object rememberedValue = $composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda48
                        public final Object invoke() {
                            return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$63$lambda$62(str, screen, $navController);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Function2 rememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1609551535, true, new Function2() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda49
                    public final Object invoke(Object obj2, Object obj3) {
                        return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$64(areEqual, screen, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54);
                Function2 rememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1590360236, true, new Function2() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda50
                    public final Object invoke(Object obj2, Object obj3) {
                        return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$65($isBn, screen, areEqual, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54);
                NavigationRailItemColors navigationRailItemColors = NavigationRailItemDefaults.INSTANCE.colors-69fazGs(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, 0L, composer, NavigationRailItemDefaults.$stable << 21, 96);
                composer = $composer;
                NavigationRailKt.NavigationRailItem(areEqual, (Function0) obj, rememberComposableLambda, (Modifier) null, false, rememberComposableLambda2, false, navigationRailItemColors, (MutableInteractionSource) null, composer, 196992, 344);
                i = 0;
                $dirty2 = $dirty2;
                str = $currentRoute;
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(ColumnScope.weight$default($this$NavigationRail, Modifier.Companion, 1.0f, false, 2, (Object) null), composer, i);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$63$lambda$62(String $currentRoute, Screen $screen, final NavHostController $navController) {
        if (!Intrinsics.areEqual($currentRoute, $screen.getRoute())) {
            $navController.navigate($screen.getRoute(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$63$lambda$62$lambda$61($navController, (NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$63$lambda$62$lambda$61(NavHostController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$63$lambda$62$lambda$61$lambda$60((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$63$lambda$62$lambda$61$lambda$60(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$64(boolean $isSelected, Screen $screen, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C456@24875L310:TakaPulseNavGraph.kt#biq6wt");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1609551535, $changed, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:456)");
            }
            IconKt.Icon-ww6aTOc($isSelected ? $screen.getSelectedIcon() : $screen.getUnselectedIcon(), $screen.getTitleEn(), SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24)), 0L, $composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$67$lambda$66$lambda$65(boolean $isBn, Screen $screen, boolean $isSelected, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C465@25460L10,463@25299L442:TakaPulseNavGraph.kt#biq6wt");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1590360236, $changed, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:463)");
            }
            String titleBn = $isBn ? $screen.getTitleBn() : $screen.getTitleEn();
            TextStyle labelSmall = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
            FontWeight.Companion companion = FontWeight.Companion;
            TextKt.Text--4IGK_g(titleBn, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(labelSmall, 0L, TextUnitKt.getSp(11), $isSelected ? companion.getBold() : companion.getNormal(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$74$lambda$69$lambda$68(MutableState $showAddDialogOnTx$delegate) {
        TakaPulseApp$lambda$10($showAddDialogOnTx$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$74$lambda$71$lambda$70(MutableState $showTransferDialogOnTx$delegate) {
        TakaPulseApp$lambda$13($showTransferDialogOnTx$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$75$lambda$74$lambda$73$lambda$72(MutableState $showTransferDialogOnTx$delegate) {
        TakaPulseApp$lambda$13($showTransferDialogOnTx$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$79(SnackbarHostState $snackbarHostState, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C511@27807L31:TakaPulseNavGraph.kt#biq6wt");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1021142165, $changed, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:511)");
            }
            SnackbarHostKt.SnackbarHost($snackbarHostState, (Modifier) null, (Function3) null, $composer, 6, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$78(NavHostController $navController, String $currentRoute, boolean $isBn, final TakaPulseViewModel $viewModel, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C517@28125L93,513@27918L322:TakaPulseNavGraph.kt#biq6wt");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-128690122, $changed, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:513)");
            }
            NavController navController = (NavController) $navController;
            ComposerKt.sourceInformationMarkerStart($composer, 882852595, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$78$lambda$77$lambda$76($viewModel);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingCurvedBottomBarKt.FloatingCurvedBottomBar(navController, $currentRoute, $isBn, (Function0) obj, null, $composer, 0, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$78$lambda$77$lambda$76(TakaPulseViewModel $viewModel) {
        $viewModel.requestOpenAddTransaction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$86(NavHostController $navController, TakaPulseViewModel $viewModel, final MutableState $showAddDialogOnTx$delegate, final MutableState $showTransferDialogOnTx$delegate, PaddingValues innerPadding, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation($composer, "C528@28585L29,529@28656L34,530@28731L33,523@28307L602:TakaPulseNavGraph.kt#biq6wt");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(innerPadding) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1750984916, $dirty2, -1, "com.example.ui.navigation.TakaPulseApp.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:523)");
            }
            boolean TakaPulseApp$lambda$9 = TakaPulseApp$lambda$9($showAddDialogOnTx$delegate);
            boolean TakaPulseApp$lambda$12 = TakaPulseApp$lambda$12($showTransferDialogOnTx$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 930685769, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda10
                    public final Object invoke() {
                        return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$86$lambda$81$lambda$80($showAddDialogOnTx$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            Function0 function0 = (Function0) obj;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 930688046, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue2 = $composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                obj2 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda12
                    public final Object invoke() {
                        return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$86$lambda$83$lambda$82($showTransferDialogOnTx$delegate);
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue2;
            }
            Function0 function02 = (Function0) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerStart($composer, 930690445, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue3 = $composer.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                obj3 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return TakaPulseNavGraphKt.TakaPulseApp$lambda$87$lambda$86$lambda$85$lambda$84($showTransferDialogOnTx$delegate);
                    }
                };
                $composer.updateRememberedValue(obj3);
            } else {
                obj3 = rememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TakaPulseNavContent($navController, $viewModel, TakaPulseApp$lambda$9, TakaPulseApp$lambda$12, function0, function02, (Function0) obj3, PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), innerPadding), $composer, 1794048, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$86$lambda$81$lambda$80(MutableState $showAddDialogOnTx$delegate) {
        TakaPulseApp$lambda$10($showAddDialogOnTx$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$86$lambda$83$lambda$82(MutableState $showTransferDialogOnTx$delegate) {
        TakaPulseApp$lambda$13($showTransferDialogOnTx$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseApp$lambda$87$lambda$86$lambda$85$lambda$84(MutableState $showTransferDialogOnTx$delegate) {
        TakaPulseApp$lambda$13($showTransferDialogOnTx$delegate, true);
        return Unit.INSTANCE;
    }

    private static final void TakaPulseNavContent(final NavHostController navController, final TakaPulseViewModel viewModel, final boolean showAddDialogOnTx, final boolean showTransferDialogOnTx, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function04;
        Function0<Unit> function05;
        Modifier modifier2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        int $dirty;
        final Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(1597098408);
        ComposerKt.sourceInformation($composer2, "C(TakaPulseNavContent)P(1,7,5,6,3,4,2)555@29440L38,556@29505L39,557@29575L38,558@29643L39,559@29689L4611,551@29291L5009:TakaPulseNavGraph.kt#biq6wt");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(navController) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(viewModel) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changed(showAddDialogOnTx) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(showTransferDialogOnTx) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            function04 = function0;
            $dirty2 |= $composer2.changedInstance(function04) ? 16384 : 8192;
        } else {
            function04 = function0;
        }
        if ((196608 & $changed) == 0) {
            function05 = function02;
            $dirty2 |= $composer2.changedInstance(function05) ? 131072 : 65536;
        } else {
            function05 = function02;
        }
        if ((1572864 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function03) ? 1048576 : 524288;
        }
        int i2 = i & 128;
        if (i2 != 0) {
            $dirty2 |= 12582912;
            modifier2 = modifier;
        } else if (($changed & 12582912) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 8388608 : 4194304;
        } else {
            modifier2 = modifier;
        }
        if (($dirty2 & 4793491) == 4793490 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i2 != 0) {
                modifier2 = (Modifier) Modifier.Companion;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1597098408, $dirty2, -1, "com.example.ui.navigation.TakaPulseNavContent (TakaPulseNavGraph.kt:550)");
            }
            String route = Screen.Home.INSTANCE.getRoute();
            ComposerKt.sourceInformationMarkerStart($composer2, 1508261358, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda52
                    public final Object invoke(Object obj5) {
                        return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$90$lambda$89((AnimatedContentTransitionScope) obj5);
                    }
                };
                $composer2.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            Function1 function1 = (Function1) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1508263439, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue2 = $composer2.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                obj2 = new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda53
                    public final Object invoke(Object obj5) {
                        return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$92$lambda$91((AnimatedContentTransitionScope) obj5);
                    }
                };
                $composer2.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue2;
            }
            Function1 function12 = (Function1) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1508265678, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue3 = $composer2.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                obj3 = new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda54
                    public final Object invoke(Object obj5) {
                        return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$94$lambda$93((AnimatedContentTransitionScope) obj5);
                    }
                };
                $composer2.updateRememberedValue(obj3);
            } else {
                obj3 = rememberedValue3;
            }
            Function1 function13 = (Function1) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1508267855, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            Object rememberedValue4 = $composer2.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                obj4 = new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda56
                    public final Object invoke(Object obj5) {
                        return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$96$lambda$95((AnimatedContentTransitionScope) obj5);
                    }
                };
                $composer2.updateRememberedValue(obj4);
            } else {
                obj4 = rememberedValue4;
            }
            Function1 function14 = (Function1) obj4;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 1508273899, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
            boolean changedInstance = $composer2.changedInstance(viewModel) | $composer2.changedInstance(navController) | ((3670016 & $dirty2) == 1048576) | (($dirty2 & 896) == 256) | (($dirty2 & 7168) == 2048) | ((57344 & $dirty2) == 16384) | ((458752 & $dirty2) == 131072);
            Object rememberedValue5 = $composer2.rememberedValue();
            if (changedInstance || rememberedValue5 == Composer.Companion.getEmpty()) {
                $dirty = $dirty2;
                final Function0<Unit> function06 = function04;
                final Function0<Unit> function07 = function05;
                rememberedValue5 = new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda57
                    public final Object invoke(Object obj5) {
                        return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162(viewModel, navController, function03, showAddDialogOnTx, showTransferDialogOnTx, function06, function07, (NavGraphBuilder) obj5);
                    }
                };
                $composer2.updateRememberedValue(rememberedValue5);
            } else {
                $dirty = $dirty2;
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifier4 = modifier2;
            NavHostKt.NavHost(navController, route, modifier4, (Alignment) null, (String) null, function1, function12, function13, function14, (Function1) null, (Function1) rememberedValue5, $composer2, ($dirty & 14) | 115015680 | (($dirty >> 15) & 896), 0, 536);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda58
                public final Object invoke(Object obj5, Object obj6) {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$164(navController, viewModel, showAddDialogOnTx, showTransferDialogOnTx, function0, function02, function03, modifier3, $changed, i, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final EnterTransition TakaPulseNavContent$lambda$90$lambda$89(AnimatedContentTransitionScope $this$NavHost) {
        Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
        return EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(140, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final ExitTransition TakaPulseNavContent$lambda$92$lambda$91(AnimatedContentTransitionScope $this$NavHost) {
        Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
        return EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final EnterTransition TakaPulseNavContent$lambda$94$lambda$93(AnimatedContentTransitionScope $this$NavHost) {
        Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
        return EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(140, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final ExitTransition TakaPulseNavContent$lambda$96$lambda$95(AnimatedContentTransitionScope $this$NavHost) {
        Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
        return EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(140, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162(final TakaPulseViewModel $viewModel, final NavHostController $navController, final Function0 $onOpenTransferTx, final boolean $showAddDialogOnTx, final boolean $showTransferDialogOnTx, final Function0 $onResetAddTx, final Function0 $onResetTransferTx, NavGraphBuilder $this$NavHost) {
        Intrinsics.checkNotNullParameter($this$NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Home.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(434939557, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda22
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$123($viewModel, $navController, $onOpenTransferTx, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Ai.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(134949070, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda66
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$124($viewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Analytics.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(17312301, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda77
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$127($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Wallets.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-100324468, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda79
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$128($viewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Debts.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-217961237, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda80
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$129($viewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Settings.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-335598006, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda1
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.SavingsGoals.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-453234775, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda2
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$145($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.ReceiptScanner.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-570871544, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$148($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Recurring.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-688508313, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$151($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.AiMonthlyReport.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-806145082, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$154($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.CurrencyConverter.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1664383066, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda33
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$157($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Transactions.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1546746297, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda44
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$158($showAddDialogOnTx, $showTransferDialogOnTx, $onResetAddTx, $onResetTransferTx, $viewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        NavGraphBuilderKt.composable$default($this$NavHost, Screen.Budgets.INSTANCE.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(1429109528, true, new Function4() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda55
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$161($viewModel, $navController, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0277 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123(final com.example.viewmodel.TakaPulseViewModel r24, final androidx.navigation.NavHostController r25, final kotlin.jvm.functions.Function0 r26, androidx.compose.animation.AnimatedContentScope r27, androidx.navigation.NavBackStackEntry r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instructions count: 744
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.navigation.TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$123(com.example.viewmodel.TakaPulseViewModel, androidx.navigation.NavHostController, kotlin.jvm.functions.Function0, androidx.compose.animation.AnimatedContentScope, androidx.navigation.NavBackStackEntry, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$98$lambda$97(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Ai.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$100$lambda$99(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Transactions.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$102$lambda$101(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Budgets.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$104$lambda$103(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Settings.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$106$lambda$105(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Recurring.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$108$lambda$107(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.SavingsGoals.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$110$lambda$109(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.ReceiptScanner.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$112$lambda$111(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.AiMonthlyReport.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$114$lambda$113(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.CurrencyConverter.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$116$lambda$115(TakaPulseViewModel $viewModel) {
        $viewModel.requestOpenAddTransaction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$120$lambda$119(Function0 $onOpenTransferTx, final NavHostController $navController) {
        $onOpenTransferTx.invoke();
        $navController.navigate(Screen.Transactions.INSTANCE.getRoute(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda60
            public final Object invoke(Object obj) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$120$lambda$119$lambda$118($navController, (NavOptionsBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$120$lambda$119$lambda$118(NavHostController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$120$lambda$119$lambda$118$lambda$117((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$120$lambda$119$lambda$118$lambda$117(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$123$lambda$122$lambda$121(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Debts.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$124(TakaPulseViewModel $viewModel, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C591@31352L40:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(134949070, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:591)");
        }
        AiAssistantScreenKt.AiAssistantScreen($viewModel, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$127(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C597@31563L56,595@31461L172:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(17312301, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:595)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -542744155, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda16
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$127$lambda$126$lambda$125($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        AnalyticsScreenKt.AnalyticsScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$127$lambda$126$lambda$125(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.AiMonthlyReport.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$128(TakaPulseViewModel $viewModel, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C602@31700L35:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-100324468, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:602)");
        }
        WalletScreenKt.WalletScreen($viewModel, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$129(TakaPulseViewModel $viewModel, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C606@31800L34:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-217961237, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:606)");
        }
        DebtsScreenKt.DebtsScreen($viewModel, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C612@31997L50,613@32092L53,614@32192L55,615@32295L56,616@32401L58,617@32499L48,610@31902L659:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-335598006, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:610)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -387133028, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda18
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$131$lambda$130($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        Function0 function0 = (Function0) obj;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, -387129985, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance2 = $composer.changedInstance($navController);
        Object rememberedValue2 = $composer.rememberedValue();
        if (changedInstance2 || rememberedValue2 == Composer.Companion.getEmpty()) {
            obj2 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda19
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$133$lambda$132($navController);
                }
            };
            $composer.updateRememberedValue(obj2);
        } else {
            obj2 = rememberedValue2;
        }
        Function0 function02 = (Function0) obj2;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, -387126783, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance3 = $composer.changedInstance($navController);
        Object rememberedValue3 = $composer.rememberedValue();
        if (changedInstance3 || rememberedValue3 == Composer.Companion.getEmpty()) {
            obj3 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda20
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$135$lambda$134($navController);
                }
            };
            $composer.updateRememberedValue(obj3);
        } else {
            obj3 = rememberedValue3;
        }
        Function0 function03 = (Function0) obj3;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, -387123486, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance4 = $composer.changedInstance($navController);
        Object rememberedValue4 = $composer.rememberedValue();
        if (changedInstance4 || rememberedValue4 == Composer.Companion.getEmpty()) {
            obj4 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda21
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$137$lambda$136($navController);
                }
            };
            $composer.updateRememberedValue(obj4);
        } else {
            obj4 = rememberedValue4;
        }
        Function0 function04 = (Function0) obj4;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, -387120092, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance5 = $composer.changedInstance($navController);
        Object rememberedValue5 = $composer.rememberedValue();
        if (changedInstance5 || rememberedValue5 == Composer.Companion.getEmpty()) {
            obj5 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda23
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$139$lambda$138($navController);
                }
            };
            $composer.updateRememberedValue(obj5);
        } else {
            obj5 = rememberedValue5;
        }
        Function0 function05 = (Function0) obj5;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, -387116966, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance6 = $composer.changedInstance($navController);
        Object rememberedValue6 = $composer.rememberedValue();
        if (changedInstance6 || rememberedValue6 == Composer.Companion.getEmpty()) {
            obj6 = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda24
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$141$lambda$140($navController);
                }
            };
            $composer.updateRememberedValue(obj6);
        } else {
            obj6 = rememberedValue6;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        SettingsScreenKt.SettingsScreen($viewModel, function0, function02, function03, function04, function05, (Function0) obj6, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$131$lambda$130(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Recurring.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$133$lambda$132(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.SavingsGoals.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$135$lambda$134(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.ReceiptScanner.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$137$lambda$136(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.AiMonthlyReport.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$139$lambda$138(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.CurrencyConverter.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$142$lambda$141$lambda$140(NavHostController $navController) {
        NavController.navigate$default((NavController) $navController, Screen.Budgets.INSTANCE.getRoute(), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$145(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C624@32725L32,622@32633L138:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-453234775, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:622)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -1766918455, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda51
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$145$lambda$144$lambda$143($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        SavingsGoalsScreenKt.SavingsGoalsScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$145$lambda$144$lambda$143(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$148(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C631@32939L32,629@32845L140:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-570871544, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:629)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 1148263592, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda78
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$148$lambda$147$lambda$146($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        ReceiptScannerScreenKt.ReceiptScannerScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$148$lambda$147$lambda$146(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$151(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C638@33148L32,636@33054L140:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-688508313, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:636)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -231521721, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda59
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$151$lambda$150$lambda$149($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        RecurringBillsScreenKt.RecurringBillsScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$151$lambda$150$lambda$149(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$154(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C645@33364L32,643@33269L141:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-806145082, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:643)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -1611307002, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda17
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$154$lambda$153$lambda$152($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        AiMonthlyReportScreenKt.AiMonthlyReportScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$154$lambda$153$lambda$152(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$157(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C652@33584L32,650@33487L143:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1664383066, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:650)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 1744295898, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda6
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$157$lambda$156$lambda$155($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        CurrencyConverterScreenKt.CurrencyConverterScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$157$lambda$156$lambda$155(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$158(boolean $showAddDialogOnTx, boolean $showTransferDialogOnTx, Function0 $onResetAddTx, Function0 $onResetTransferTx, TakaPulseViewModel $viewModel, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C663@33901L183:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1546746297, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:657)");
        }
        $onResetAddTx.invoke();
        $onResetTransferTx.invoke();
        TransactionsScreenKt.TransactionsScreen($viewModel, $showAddDialogOnTx, $showTransferDialogOnTx, $composer, 0, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$161(TakaPulseViewModel $viewModel, final NavHostController $navController, AnimatedContentScope $this$composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C673@34238L32,671@34151L133:TakaPulseNavGraph.kt#biq6wt");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1429109528, $changed, -1, "com.example.ui.navigation.TakaPulseNavContent.<anonymous>.<anonymous>.<anonymous> (TakaPulseNavGraph.kt:671)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, -1015275048, "CC(remember):TakaPulseNavGraph.kt#9igjgp");
        boolean changedInstance = $composer.changedInstance($navController);
        Object rememberedValue = $composer.rememberedValue();
        if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
            obj = new Function0() { // from class: com.example.ui.navigation.TakaPulseNavGraphKt$$ExternalSyntheticLambda0
                public final Object invoke() {
                    return TakaPulseNavGraphKt.TakaPulseNavContent$lambda$163$lambda$162$lambda$161$lambda$160$lambda$159($navController);
                }
            };
            $composer.updateRememberedValue(obj);
        } else {
            obj = rememberedValue;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        BudgetsScreenKt.BudgetsScreen($viewModel, (Function0) obj, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseNavContent$lambda$163$lambda$162$lambda$161$lambda$160$lambda$159(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }
}
