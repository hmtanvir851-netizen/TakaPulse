package com.example.ui.screens;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxWithConstraintsKt;
import androidx.compose.foundation.layout.BoxWithConstraintsScope;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.platform.TestTagKt;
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
import com.example.model.AccountItem;
import com.example.model.BudgetItem;
import com.example.model.Currency;
import com.example.model.DebtType;
import com.example.model.RecurringTransactionItem;
import com.example.model.SavingsGoalItem;
import com.example.model.TransactionItem;
import com.example.ui.components.CommonComponentsKt;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: HomeScreen.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¿\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0011\u001a\u008d\u0001\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010!\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u001f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010&\u001aS\u0010'\u001a\u00020\u00012\u0006\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010*\u001a\u0081\u0001\u0010+\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u001f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010-\u001aY\u0010.\u001a\u00020\u00012\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001f2\u0006\u00102\u001a\u00020\u001f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u00103\u001aW\u00104\u001a\u00020\u00012\f\u00105\u001a\b\u0012\u0004\u0012\u000206002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u0001082\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u00109\u001aI\u0010:\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u001f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010;\u001a-\u0010<\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u001f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010=\u001aS\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020\u001d2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0002\u0010B\u001a?\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020H2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010$\u001a\u00020%H\u0003¢\u0006\u0004\bJ\u0010K¨\u0006L²\u0006\n\u0010M\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010(\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010!\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\u0010\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u008a\u0084\u0002²\u0006\u0010\u0010N\u001a\b\u0012\u0004\u0012\u00020600X\u008a\u0084\u0002²\u0006\u0010\u0010O\u001a\b\u0012\u0004\u0012\u00020A00X\u008a\u0084\u0002²\u0006\n\u0010?\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010P\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\u0010\u0010Q\u001a\b\u0012\u0004\u0012\u00020R00X\u008a\u0084\u0002²\u0006\n\u0010S\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\u0010\u0010T\u001a\b\u0012\u0004\u0012\u00020U00X\u008a\u0084\u0002²\u0006\n\u0010V\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u008e\u0002²\u0006\f\u0010W\u001a\u0004\u0018\u000106X\u008a\u008e\u0002²\u0006\n\u0010X\u001a\u00020\u001fX\u008a\u008e\u0002"}, d2 = {"HomeScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateToAi", "Lkotlin/Function0;", "onNavigateToTransactions", "onNavigateToBudgets", "onNavigateToSettings", "onNavigateToRecurring", "onNavigateToSavingsGoals", "onNavigateToReceiptScanner", "onNavigateToAiMonthlyReport", "onNavigateToCurrencyConverter", "onAddTransactionClick", "onTransferClick", "onNavigateToDebts", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "TakaPulseHeroCard", "greeting", "", "displayName", "userPhotoUri", "userAvatarEmoji", "accountsCount", "", "currency", "Lcom/example/model/Currency;", "totalBalance", "", "isBalanceRevealed", "", "onToggleReveal", "totalToReceive", "totalToPay", "isBn", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/example/model/Currency;DZLkotlin/jvm/functions/Function0;DDZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;III)V", "DesktopFinancialStatsCard", "thisMonthIncome", "thisMonthExpense", "(DDLcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "NagadQuickServicesCard", "onSplitBillClick", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "WalletsSection", "accounts", "", "Lcom/example/model/AccountItem;", "isDesktop", "(Ljava/util/List;Lcom/example/model/Currency;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "RecentTransactionsCard", "recentDisplayTransactions", "Lcom/example/model/TransactionItem;", "onSelectReceipt", "Lkotlin/Function1;", "(Ljava/util/List;Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "NagadPromoCarousel", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "GeminiAiChatCard", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "BudgetPlannerAlertHub", "overallMonthlyBudget", "warningBudgets", "Lcom/example/model/BudgetItem;", "(DDLjava/util/List;Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "NagadServiceTile", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "iconBgColor", "Landroidx/compose/ui/graphics/Color;", "onClick", "NagadServiceTile-T042LqI", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "currentLang", "recentTransactions", "budgets", "todayExpense", "recurringList", "Lcom/example/model/RecurringTransactionItem;", "monthlyRecurringTotal", "savingsGoals", "Lcom/example/model/SavingsGoalItem;", "userName", "selectedReceiptTransaction", "showSplitBillDialog"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class HomeScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BudgetPlannerAlertHub$lambda$186(double d, double d2, List list, Currency currency, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        BudgetPlannerAlertHub(d, d2, list, currency, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit DesktopFinancialStatsCard$lambda$121(double d, double d2, Currency currency, boolean z, Function0 function0, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        DesktopFinancialStatsCard(d, d2, currency, z, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit GeminiAiChatCard$lambda$179(boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        GeminiAiChatCard(z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$81(TakaPulseViewModel takaPulseViewModel, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Function0 function08, Function0 function09, Function0 function010, Function0 function011, Function0 function012, int i, int i2, int i3, Composer composer, int i4) {
        HomeScreen(takaPulseViewModel, function0, function02, function03, function04, function05, function06, function07, function08, function09, function010, function011, function012, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadPromoCarousel$lambda$170(boolean z, Function0 function0, Function0 function02, Function0 function03, Modifier modifier, int i, int i2, Composer composer, int i3) {
        NagadPromoCarousel(z, function0, function02, function03, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadQuickServicesCard$lambda$126(boolean z, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, Function0 function07, Modifier modifier, int i, int i2, Composer composer, int i3) {
        NagadQuickServicesCard(z, function0, function02, function03, function04, function05, function06, function07, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadServiceTile_T042LqI$lambda$190(ImageVector imageVector, String str, long j, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m32NagadServiceTileT042LqI(imageVector, str, j, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecentTransactionsCard$lambda$149(List list, Currency currency, boolean z, Function0 function0, Function1 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        RecentTransactionsCard(list, currency, z, function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseHeroCard$lambda$105(String str, String str2, String str3, String str4, int i, Currency currency, double d, boolean z, Function0 function0, double d2, double d3, boolean z2, Function0 function02, Modifier modifier, int i2, int i3, int i4, Composer composer, int i5) {
        TakaPulseHeroCard(str, str2, str3, str4, i, currency, d, z, function0, d2, d3, z2, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), RecomposeScopeImplKt.updateChangedFlags(i3), i4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletsSection$lambda$140(List list, Currency currency, boolean z, boolean z2, Function0 function0, Function0 function02, Modifier modifier, int i, int i2, Composer composer, int i3) {
        WalletsSection(list, currency, z, z2, function0, function02, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0694  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0682  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void HomeScreen(final com.example.viewmodel.TakaPulseViewModel r54, final kotlin.jvm.functions.Function0<kotlin.Unit> r55, final kotlin.jvm.functions.Function0<kotlin.Unit> r56, final kotlin.jvm.functions.Function0<kotlin.Unit> r57, final kotlin.jvm.functions.Function0<kotlin.Unit> r58, final kotlin.jvm.functions.Function0<kotlin.Unit> r59, final kotlin.jvm.functions.Function0<kotlin.Unit> r60, final kotlin.jvm.functions.Function0<kotlin.Unit> r61, final kotlin.jvm.functions.Function0<kotlin.Unit> r62, final kotlin.jvm.functions.Function0<kotlin.Unit> r63, final kotlin.jvm.functions.Function0<kotlin.Unit> r64, final kotlin.jvm.functions.Function0<kotlin.Unit> r65, kotlin.jvm.functions.Function0<kotlin.Unit> r66, androidx.compose.runtime.Composer r67, final int r68, final int r69, final int r70) {
        /*
            Method dump skipped, instructions count: 1743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.HomeScreen(com.example.viewmodel.TakaPulseViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int, int):void");
    }

    private static final String HomeScreen$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final Currency HomeScreen$lambda$3(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final double HomeScreen$lambda$4(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final double HomeScreen$lambda$5(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final double HomeScreen$lambda$6(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final double HomeScreen$lambda$7(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final double HomeScreen$lambda$8(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final List<AccountItem> HomeScreen$lambda$9(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    private static final List<TransactionItem> HomeScreen$lambda$10(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    private static final List<BudgetItem> HomeScreen$lambda$11(State<? extends List<BudgetItem>> state) {
        return (List) state.getValue();
    }

    private static final double HomeScreen$lambda$12(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    private static final List<RecurringTransactionItem> HomeScreen$lambda$14(State<? extends List<RecurringTransactionItem>> state) {
        return (List) state.getValue();
    }

    private static final List<SavingsGoalItem> HomeScreen$lambda$16(State<? extends List<SavingsGoalItem>> state) {
        return (List) state.getValue();
    }

    private static final String HomeScreen$lambda$17(State<String> state) {
        return (String) state.getValue();
    }

    private static final String HomeScreen$lambda$18(State<String> state) {
        return (String) state.getValue();
    }

    private static final String HomeScreen$lambda$19(State<String> state) {
        return (String) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean HomeScreen$lambda$21(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HomeScreen$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final TransactionItem HomeScreen$lambda$25(MutableState<TransactionItem> mutableState) {
        return (TransactionItem) ((State) mutableState).getValue();
    }

    private static final boolean HomeScreen$lambda$28(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void HomeScreen$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$35(boolean $isBn, final TakaPulseViewModel $viewModel, Function0 $onNavigateToSettings, State $currentLang$delegate, State $currency$delegate, State $totalBalance$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C181@8509L35,177@8248L455:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1461541560, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous> (HomeScreen.kt:177)");
            }
            String str = $isBn ? "টাকা পালস" : "TakaPulse";
            String str2 = $isBn ? "স্মার্ট মানি ও ফিন্যান্স" : "Smart Money & Finance";
            String HomeScreen$lambda$2 = HomeScreen$lambda$2($currentLang$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 87142203, "CC(remember):HomeScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda28
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$35$lambda$34$lambda$33($viewModel);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            CommonComponentsKt.TakaPulseTopBar(str, str2, HomeScreen$lambda$2, (Function0) obj, HomeScreen$lambda$3($currency$delegate), $onNavigateToSettings, null, null, false, Double.valueOf(HomeScreen$lambda$4($totalBalance$delegate)), $composer, 0, 448);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$35$lambda$34$lambda$33(TakaPulseViewModel $viewModel) {
        $viewModel.toggleQuickLanguage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$36(Function0 $onAddTransactionClick, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C190@8878L11,188@8760L569:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1202571051, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous> (HomeScreen.kt:188)");
            }
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA($onAddTransactionClick, TestTagKt.testTag(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(58)), "home_add_tx_fab"), RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), ColorKt.getPureWhite(), (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$55686035$app(), $composer, 12607536, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72(final String $greeting, final State $userName$delegate, final boolean $isBn, final State $userPhotoUri$delegate, final State $userAvatarEmoji$delegate, final State $accounts$delegate, final State $currency$delegate, final State $totalBalance$delegate, final State $totalToReceive$delegate, final State $totalToPay$delegate, final Function0 $onNavigateToSettings, final State $thisMonthIncome$delegate, final State $thisMonthExpense$delegate, final Function0 $onNavigateToAi, final Function0 $onNavigateToAiMonthlyReport, final Function0 $onAddTransactionClick, final Function0 $onTransferClick, final Function0 $onNavigateToRecurring, final Function0 $onNavigateToDebts, final Function0 $onNavigateToReceiptScanner, final Function0 $onNavigateToSavingsGoals, final Function0 $onNavigateToTransactions, final State $overallMonthlyBudget$delegate, final List $warningBudgets, final Function0 $onNavigateToBudgets, final State $recentTransactions$delegate, final MutableState $isBalanceRevealed$delegate, final MutableState $showSplitBillDialog$delegate, final MutableState $selectedReceiptTransaction$delegate, PaddingValues innerPadding, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation($composer, "C208@9497L11,210@9570L11134,205@9372L11332:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer.changed(innerPadding) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-905136371, $dirty2, -1, "com.example.ui.screens.HomeScreen.<anonymous> (HomeScreen.kt:205)");
            }
            BoxWithConstraintsKt.BoxWithConstraints(PaddingKt.padding(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getBackground-0d7_KjU(), (Shape) null, 2, (Object) null), innerPadding), (Alignment) null, false, ComposableLambdaKt.rememberComposableLambda(-830727453, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda57
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.HomeScreen$lambda$72$lambda$71($greeting, $userName$delegate, $isBn, $userPhotoUri$delegate, $userAvatarEmoji$delegate, $accounts$delegate, $currency$delegate, $totalBalance$delegate, $totalToReceive$delegate, $totalToPay$delegate, $onNavigateToSettings, $thisMonthIncome$delegate, $thisMonthExpense$delegate, $onNavigateToAi, $onNavigateToAiMonthlyReport, $onAddTransactionClick, $onTransferClick, $onNavigateToRecurring, $onNavigateToDebts, $onNavigateToReceiptScanner, $onNavigateToSavingsGoals, $onNavigateToTransactions, $overallMonthlyBudget$delegate, $warningBudgets, $onNavigateToBudgets, $recentTransactions$delegate, $isBalanceRevealed$delegate, $showSplitBillDialog$delegate, $selectedReceiptTransaction$delegate, (BoxWithConstraintsScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 3072, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit HomeScreen$lambda$72$lambda$71(final java.lang.String r43, final androidx.compose.runtime.State r44, final boolean r45, final androidx.compose.runtime.State r46, final androidx.compose.runtime.State r47, final androidx.compose.runtime.State r48, final androidx.compose.runtime.State r49, final androidx.compose.runtime.State r50, final androidx.compose.runtime.State r51, final androidx.compose.runtime.State r52, final kotlin.jvm.functions.Function0 r53, final androidx.compose.runtime.State r54, final androidx.compose.runtime.State r55, final kotlin.jvm.functions.Function0 r56, final kotlin.jvm.functions.Function0 r57, final kotlin.jvm.functions.Function0 r58, final kotlin.jvm.functions.Function0 r59, final kotlin.jvm.functions.Function0 r60, final kotlin.jvm.functions.Function0 r61, final kotlin.jvm.functions.Function0 r62, final kotlin.jvm.functions.Function0 r63, final kotlin.jvm.functions.Function0 r64, final androidx.compose.runtime.State r65, final java.util.List r66, final kotlin.jvm.functions.Function0 r67, androidx.compose.runtime.State r68, final androidx.compose.runtime.MutableState r69, final androidx.compose.runtime.MutableState r70, final androidx.compose.runtime.MutableState r71, androidx.compose.foundation.layout.BoxWithConstraintsScope r72, androidx.compose.runtime.Composer r73, int r74) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.HomeScreen$lambda$72$lambda$71(java.lang.String, androidx.compose.runtime.State, boolean, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, androidx.compose.runtime.State, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.State, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.State, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53(final String $greeting, final boolean $isBn, final Function0 $onNavigateToSettings, final State $userName$delegate, final State $userPhotoUri$delegate, final State $userAvatarEmoji$delegate, final State $accounts$delegate, final State $currency$delegate, final State $totalBalance$delegate, final MutableState $isBalanceRevealed$delegate, final State $totalToReceive$delegate, final State $totalToPay$delegate, final Function0 $onNavigateToAi, final Function0 $onNavigateToAiMonthlyReport, final State $thisMonthIncome$delegate, final State $thisMonthExpense$delegate, final Function0 $onAddTransactionClick, final Function0 $onTransferClick, final Function0 $onNavigateToRecurring, final Function0 $onNavigateToDebts, final Function0 $onNavigateToReceiptScanner, final Function0 $onNavigateToSavingsGoals, final Function0 $onNavigateToTransactions, final List $warningBudgets, final Function0 $onNavigateToBudgets, final MutableState $showSplitBillDialog$delegate, final State $overallMonthlyBudget$delegate, final List $recentDisplayTransactions, final MutableState $selectedReceiptTransaction$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "desktop_top_row", (Object) null, ComposableLambdaKt.composableLambdaInstance(1066512402, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda37
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$44($greeting, $isBn, $onNavigateToSettings, $userName$delegate, $userPhotoUri$delegate, $userAvatarEmoji$delegate, $accounts$delegate, $currency$delegate, $totalBalance$delegate, $isBalanceRevealed$delegate, $totalToReceive$delegate, $totalToPay$delegate, $onNavigateToAi, $onNavigateToAiMonthlyReport, $thisMonthIncome$delegate, $thisMonthExpense$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "desktop_main_section", (Object) null, ComposableLambdaKt.composableLambdaInstance(-948160055, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda38
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$52($isBn, $onAddTransactionClick, $onTransferClick, $onNavigateToRecurring, $onNavigateToDebts, $onNavigateToReceiptScanner, $onNavigateToSavingsGoals, $onNavigateToTransactions, $warningBudgets, $onNavigateToBudgets, $showSplitBillDialog$delegate, $accounts$delegate, $currency$delegate, $overallMonthlyBudget$delegate, $thisMonthExpense$delegate, $recentDisplayTransactions, $onNavigateToAiMonthlyReport, $selectedReceiptTransaction$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "desktop_bottom_spacer", (Object) null, ComposableSingletons$HomeScreenKt.INSTANCE.m19getLambda$1278607542$app(), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$44(java.lang.String r75, boolean r76, kotlin.jvm.functions.Function0 r77, androidx.compose.runtime.State r78, androidx.compose.runtime.State r79, androidx.compose.runtime.State r80, androidx.compose.runtime.State r81, androidx.compose.runtime.State r82, androidx.compose.runtime.State r83, final androidx.compose.runtime.MutableState r84, androidx.compose.runtime.State r85, androidx.compose.runtime.State r86, kotlin.jvm.functions.Function0 r87, kotlin.jvm.functions.Function0 r88, androidx.compose.runtime.State r89, androidx.compose.runtime.State r90, androidx.compose.foundation.lazy.LazyItemScope r91, androidx.compose.runtime.Composer r92, int r93) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$44(java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$44$lambda$43$lambda$41$lambda$40$lambda$39(MutableState $isBalanceRevealed$delegate) {
        HomeScreen$lambda$22($isBalanceRevealed$delegate, !HomeScreen$lambda$21($isBalanceRevealed$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$52(boolean r76, kotlin.jvm.functions.Function0 r77, kotlin.jvm.functions.Function0 r78, kotlin.jvm.functions.Function0 r79, kotlin.jvm.functions.Function0 r80, kotlin.jvm.functions.Function0 r81, kotlin.jvm.functions.Function0 r82, kotlin.jvm.functions.Function0 r83, java.util.List r84, kotlin.jvm.functions.Function0 r85, final androidx.compose.runtime.MutableState r86, androidx.compose.runtime.State r87, androidx.compose.runtime.State r88, androidx.compose.runtime.State r89, androidx.compose.runtime.State r90, java.util.List r91, kotlin.jvm.functions.Function0 r92, final androidx.compose.runtime.MutableState r93, androidx.compose.foundation.lazy.LazyItemScope r94, androidx.compose.runtime.Composer r95, int r96) {
        /*
            Method dump skipped, instructions count: 1300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$52(boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, java.util.List, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$52$lambda$51$lambda$47$lambda$46$lambda$45(MutableState $showSplitBillDialog$delegate) {
        HomeScreen$lambda$29($showSplitBillDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$54$lambda$53$lambda$52$lambda$51$lambda$50$lambda$49$lambda$48(MutableState $selectedReceiptTransaction$delegate, TransactionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $selectedReceiptTransaction$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69(final String $greeting, final boolean $isBn, final Function0 $onNavigateToSettings, final State $userName$delegate, final State $userPhotoUri$delegate, final State $userAvatarEmoji$delegate, final State $accounts$delegate, final State $currency$delegate, final State $totalBalance$delegate, final MutableState $isBalanceRevealed$delegate, final State $totalToReceive$delegate, final State $totalToPay$delegate, final Function0 $onAddTransactionClick, final Function0 $onTransferClick, final Function0 $onNavigateToRecurring, final Function0 $onNavigateToDebts, final Function0 $onNavigateToReceiptScanner, final Function0 $onNavigateToSavingsGoals, final MutableState $showSplitBillDialog$delegate, final Function0 $onNavigateToAiMonthlyReport, final Function0 $onNavigateToAi, final List $warningBudgets, final Function0 $onNavigateToBudgets, final State $overallMonthlyBudget$delegate, final State $thisMonthExpense$delegate, final Function0 $onNavigateToTransactions, final List $recentDisplayTransactions, final MutableState $selectedReceiptTransaction$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "takapulse_hero_card", (Object) null, ComposableLambdaKt.composableLambdaInstance(-884439013, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda5
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$58($greeting, $isBn, $onNavigateToSettings, $userName$delegate, $userPhotoUri$delegate, $userAvatarEmoji$delegate, $accounts$delegate, $currency$delegate, $totalBalance$delegate, $isBalanceRevealed$delegate, $totalToReceive$delegate, $totalToPay$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "nagad_quick_services_grid", (Object) null, ComposableLambdaKt.composableLambdaInstance(1021842322, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda6
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$61($isBn, $onAddTransactionClick, $onTransferClick, $onNavigateToRecurring, $onNavigateToDebts, $onNavigateToReceiptScanner, $onNavigateToSavingsGoals, $showSplitBillDialog$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "nagad_promo_carousel", (Object) null, ComposableLambdaKt.composableLambdaInstance(-247773869, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$62($isBn, $onNavigateToSavingsGoals, $onTransferClick, $onNavigateToAiMonthlyReport, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "gemini_ai_card", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1517390060, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda8
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$63($isBn, $onNavigateToAi, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "budget_planner_hub", (Object) null, ComposableLambdaKt.composableLambdaInstance(1507961045, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda9
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$64($warningBudgets, $isBn, $onNavigateToBudgets, $overallMonthlyBudget$delegate, $thisMonthExpense$delegate, $currency$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "wallets_carousel", (Object) null, ComposableLambdaKt.composableLambdaInstance(238344854, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda10
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$65($isBn, $onTransferClick, $onNavigateToTransactions, $accounts$delegate, $currency$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "recent_transactions_header", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1031271337, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda12
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68($recentDisplayTransactions, $isBn, $onNavigateToTransactions, $currency$delegate, $selectedReceiptTransaction$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "home_bottom_spacer", (Object) null, ComposableSingletons$HomeScreenKt.INSTANCE.getLambda$1994079768$app(), 2, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$58(String $greeting, boolean $isBn, Function0 $onNavigateToSettings, State $userName$delegate, State $userPhotoUri$delegate, State $userAvatarEmoji$delegate, State $accounts$delegate, State $currency$delegate, State $totalBalance$delegate, final MutableState $isBalanceRevealed$delegate, State $totalToReceive$delegate, State $totalToPay$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C345@17335L42,336@16769L862:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-884439013, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:336)");
            }
            String obj2 = StringsKt.trim(HomeScreen$lambda$17($userName$delegate)).toString();
            if (StringsKt.isBlank(obj2)) {
                obj2 = $isBn ? "ইউজার" : "User";
            }
            String str = obj2;
            String HomeScreen$lambda$18 = HomeScreen$lambda$18($userPhotoUri$delegate);
            String HomeScreen$lambda$19 = HomeScreen$lambda$19($userAvatarEmoji$delegate);
            int size = HomeScreen$lambda$9($accounts$delegate).size();
            Currency HomeScreen$lambda$3 = HomeScreen$lambda$3($currency$delegate);
            double HomeScreen$lambda$4 = HomeScreen$lambda$4($totalBalance$delegate);
            boolean HomeScreen$lambda$21 = HomeScreen$lambda$21($isBalanceRevealed$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 457652101, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda45
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$58$lambda$57$lambda$56($isBalanceRevealed$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            TakaPulseHeroCard($greeting, str, HomeScreen$lambda$18, HomeScreen$lambda$19, size, HomeScreen$lambda$3, HomeScreen$lambda$4, HomeScreen$lambda$21, (Function0) obj, HomeScreen$lambda$7($totalToReceive$delegate), HomeScreen$lambda$8($totalToPay$delegate), $isBn, $onNavigateToSettings, null, $composer, 100663296, 0, 8192);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$58$lambda$57$lambda$56(MutableState $isBalanceRevealed$delegate) {
        HomeScreen$lambda$22($isBalanceRevealed$delegate, !HomeScreen$lambda$21($isBalanceRevealed$delegate));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$61(boolean $isBn, Function0 $onAddTransactionClick, Function0 $onTransferClick, Function0 $onNavigateToRecurring, Function0 $onNavigateToDebts, Function0 $onNavigateToReceiptScanner, Function0 $onNavigateToSavingsGoals, final MutableState $showSplitBillDialog$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C361@18218L30,354@17741L614:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1021842322, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:354)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1557023216, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda58
                    public final Object invoke() {
                        return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$61$lambda$60$lambda$59($showSplitBillDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            NagadQuickServicesCard($isBn, $onAddTransactionClick, $onTransferClick, $onNavigateToRecurring, $onNavigateToDebts, $onNavigateToReceiptScanner, (Function0) obj, $onNavigateToSavingsGoals, null, $composer, 1572864, 256);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$61$lambda$60$lambda$59(MutableState $showSplitBillDialog$delegate) {
        HomeScreen$lambda$29($showSplitBillDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$62(boolean $isBn, Function0 $onNavigateToSavingsGoals, Function0 $onTransferClick, Function0 $onNavigateToAiMonthlyReport, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C367@18460L316:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-247773869, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:367)");
            }
            NagadPromoCarousel($isBn, $onNavigateToSavingsGoals, $onTransferClick, $onNavigateToAiMonthlyReport, null, $composer, 0, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$63(boolean $isBn, Function0 $onNavigateToAi, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C376@18875L144:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1517390060, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:376)");
            }
            GeminiAiChatCard($isBn, $onNavigateToAi, null, $composer, 0, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$64(List $warningBudgets, boolean $isBn, Function0 $onNavigateToBudgets, State $overallMonthlyBudget$delegate, State $thisMonthExpense$delegate, State $currency$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C383@19122L407:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1507961045, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:383)");
            }
            BudgetPlannerAlertHub(HomeScreen$lambda$12($overallMonthlyBudget$delegate), HomeScreen$lambda$6($thisMonthExpense$delegate), $warningBudgets, HomeScreen$lambda$3($currency$delegate), $isBn, $onNavigateToBudgets, null, $composer, 0, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$65(boolean $isBn, Function0 $onTransferClick, Function0 $onNavigateToTransactions, State $accounts$delegate, State $currency$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C394@19630L370:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(238344854, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:394)");
            }
            WalletsSection(HomeScreen$lambda$9($accounts$delegate), HomeScreen$lambda$3($currency$delegate), $isBn, false, $onTransferClick, $onNavigateToTransactions, null, $composer, 3072, 64);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68(List $recentDisplayTransactions, boolean $isBn, Function0 $onNavigateToTransactions, State $currency$delegate, final MutableState $selectedReceiptTransaction$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C410@20435L35,405@20111L385:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1031271337, $changed, -1, "com.example.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:405)");
            }
            Currency HomeScreen$lambda$3 = HomeScreen$lambda$3($currency$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1085701754, "CC(remember):HomeScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj2) {
                        return HomeScreenKt.HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66($selectedReceiptTransaction$delegate, (TransactionItem) obj2);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            RecentTransactionsCard($recentDisplayTransactions, HomeScreen$lambda$3, $isBn, $onNavigateToTransactions, (Function1) obj, null, $composer, 24576, 32);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$72$lambda$71$lambda$70$lambda$69$lambda$68$lambda$67$lambda$66(MutableState $selectedReceiptTransaction$delegate, TransactionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $selectedReceiptTransaction$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$74$lambda$73(MutableState $selectedReceiptTransaction$delegate) {
        $selectedReceiptTransaction$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$76$lambda$75(TakaPulseViewModel $viewModel, MutableState $selectedReceiptTransaction$delegate, TransactionItem tx) {
        Intrinsics.checkNotNullParameter(tx, "tx");
        $viewModel.deleteTransaction(tx);
        $selectedReceiptTransaction$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$78$lambda$77(MutableState $showSplitBillDialog$delegate) {
        HomeScreen$lambda$29($showSplitBillDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit HomeScreen$lambda$80$lambda$79(TakaPulseViewModel $viewModel, String person, double amount, String note) {
        Intrinsics.checkNotNullParameter(person, "person");
        Intrinsics.checkNotNullParameter(note, "note");
        $viewModel.addDebt(person, "", amount, DebtType.LENT_TO_RECEIVE, (Long) null, note);
        return Unit.INSTANCE;
    }

    private static final void TakaPulseHeroCard(final String greeting, final String displayName, final String userPhotoUri, final String userAvatarEmoji, final int accountsCount, final Currency currency, final double totalBalance, final boolean isBalanceRevealed, final Function0<Unit> function0, final double totalToReceive, final double totalToPay, final boolean isBn, final Function0<Unit> function02, Modifier modifier, Composer $composer, final int $changed, final int $changed1, final int i) {
        String str;
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        final Modifier modifier4;
        Composer $composer3 = $composer.startRestartGroup(-27447953);
        ComposerKt.sourceInformation($composer3, "C(TakaPulseHeroCard)P(3,2,13,12!2,9!1,8,11,10!1,7)482@22610L46,483@22691L38,487@22837L11922,480@22531L12228:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 6) == 0) {
            str = greeting;
            $dirty |= $composer3.changed(str) ? 4 : 2;
        } else {
            str = greeting;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(displayName) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(userPhotoUri) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(userAvatarEmoji) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changed(accountsCount) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer3.changedInstance(currency) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changed(totalBalance) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            $dirty |= $composer3.changed(isBalanceRevealed) ? 8388608 : 4194304;
        }
        if ((100663296 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changed(totalToReceive) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changed(totalToPay) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changed(isBn) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer3.changedInstance(function02) ? 256 : 128;
        }
        int i2 = i & 8192;
        if (i2 != 0) {
            $dirty1 |= 3072;
            modifier2 = modifier;
        } else if (($changed1 & 3072) == 0) {
            modifier2 = modifier;
            $dirty1 |= $composer3.changed(modifier2) ? 2048 : 1024;
        } else {
            modifier2 = modifier;
        }
        if ((306783379 & $dirty) == 306783378 && ($dirty1 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier4 = modifier2;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-27447953, $dirty, $dirty1, "com.example.ui.screens.TakaPulseHeroCard (HomeScreen.kt:479)");
            }
            final String str2 = str;
            CardKt.Card(TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), "takapulse_hero_card"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer3, (CardDefaults.$stable << 12) | 6, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, (CardDefaults.$stable << 18) | 6, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-879188383, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.TakaPulseHeroCard$lambda$104(function02, userPhotoUri, userAvatarEmoji, str2, displayName, isBn, accountsCount, function0, totalToReceive, totalToPay, isBalanceRevealed, currency, totalBalance, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196608, 16);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.TakaPulseHeroCard$lambda$105(greeting, displayName, userPhotoUri, userAvatarEmoji, accountsCount, currency, totalBalance, isBalanceRevealed, function0, totalToReceive, totalToPay, isBn, function02, modifier4, $changed, $changed1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0b08  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0b14  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0b47  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0c49  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0f66  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0cfe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0d0a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0d41  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0dac  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0e61  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0ef4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0e4c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0d57  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0d10  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0b5b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0b18  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x09a5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x08c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x06f6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0631 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0556 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x047e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0363 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x08aa  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x09a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseHeroCard$lambda$104(final kotlin.jvm.functions.Function0 r188, java.lang.String r189, java.lang.String r190, java.lang.String r191, java.lang.String r192, final boolean r193, final int r194, kotlin.jvm.functions.Function0 r195, final double r196, final double r198, final boolean r200, final com.example.model.Currency r201, final double r202, androidx.compose.foundation.layout.ColumnScope r204, androidx.compose.runtime.Composer r205, int r206) {
        /*
            Method dump skipped, instructions count: 3948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.TakaPulseHeroCard$lambda$104(kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, int, kotlin.jvm.functions.Function0, double, double, boolean, com.example.model.Currency, double, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$88$lambda$86$lambda$83$lambda$82(Function0 $onNavigateToSettings) {
        $onNavigateToSettings.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$88$lambda$87(int $accountsCount, boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C562@26531L10,560@26383L371:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(152457308, $changed, -1, "com.example.ui.screens.TakaPulseHeroCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:560)");
            }
            TextKt.Text--4IGK_g($accountsCount + " " + ($isBn ? "ওয়ালেট" : "Wallets"), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(10), Dp.constructor-impl(4)), ColorKt.getPureWhite(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), $composer, 432, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$95(boolean r104, final com.example.model.Currency r105, final double r106, final boolean r108, androidx.compose.runtime.Composer r109, int r110) {
        /*
            Method dump skipped, instructions count: 958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$95(boolean, com.example.model.Currency, double, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final ContentTransform TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$95$lambda$94$lambda$91$lambda$90(AnimatedContentTransitionScope $this$AnimatedContent) {
        Intrinsics.checkNotNullParameter($this$AnimatedContent, "$this$AnimatedContent");
        return AnimatedContentKt.togetherWith(EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(220, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null), EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(180, 0, (Easing) null, 6, (Object) null), 0.0f, 2, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$95$lambda$94$lambda$93(double r83, com.example.model.Currency r85, boolean r86, androidx.compose.animation.AnimatedContentScope r87, boolean r88, androidx.compose.runtime.Composer r89, int r90) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$95$lambda$94$lambda$93(double, com.example.model.Currency, boolean, androidx.compose.animation.AnimatedContentScope, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$100$lambda$97(boolean r83, double r84, com.example.model.Currency r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$100$lambda$97(boolean, double, com.example.model.Currency, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99(boolean r83, double r84, com.example.model.Currency r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.TakaPulseHeroCard$lambda$104$lambda$103$lambda$102$lambda$101$lambda$100$lambda$99(boolean, double, com.example.model.Currency, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final void DesktopFinancialStatsCard(final double thisMonthIncome, final double thisMonthExpense, final Currency currency, final boolean isBn, final Function0<Unit> function0, final Function0<Unit> function02, Modifier modifier, Composer $composer, final int $changed, final int i) {
        final Currency currency2;
        Function0<Unit> function03;
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        final Modifier modifier4;
        Composer $composer3 = $composer.startRestartGroup(-1621821665);
        ComposerKt.sourceInformation($composer3, "C(DesktopFinancialStatsCard)P(6,5!2,3,4)726@35413L11,726@35371L62,727@35485L11,728@35566L38,730@35655L7378,724@35292L7741:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(thisMonthIncome) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(thisMonthExpense) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            currency2 = currency;
            $dirty |= $composer3.changedInstance(currency2) ? 256 : 128;
        } else {
            currency2 = currency;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(isBn) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            function03 = function0;
            $dirty |= $composer3.changedInstance(function03) ? 16384 : 8192;
        } else {
            function03 = function0;
        }
        int i2 = i & 64;
        if (i2 != 0) {
            $dirty |= 1572864;
            modifier2 = modifier;
        } else if ((1572864 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 1048576 : 524288;
        } else {
            modifier2 = modifier;
        }
        if ((533651 & $dirty) == 533650 && $composer3.getSkipping()) {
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
                ComposerKt.traceEventStart(-1621821665, $dirty, -1, "com.example.ui.screens.DesktopFinancialStatsCard (HomeScreen.kt:720)");
            }
            double netSavings = thisMonthIncome - thisMonthExpense;
            int savingsRate = thisMonthIncome > 0.0d ? (int) ((netSavings / thisMonthIncome) * 100.0d) : 0;
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(22));
            Modifier modifier5 = modifier3;
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14);
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            CardElevation cardElevation = CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, (CardDefaults.$stable << 18) | 6, 62);
            final int savingsRate2 = savingsRate;
            final Function0<Unit> function04 = function03;
            CardKt.Card(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, (Object) null), shape, cardColors, cardElevation, borderStroke, ComposableLambdaKt.rememberComposableLambda(2053276269, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda41
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.DesktopFinancialStatsCard$lambda$120(function04, isBn, savingsRate2, thisMonthIncome, currency2, thisMonthExpense, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196608, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda42
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.DesktopFinancialStatsCard$lambda$121(thisMonthIncome, thisMonthExpense, currency, isBn, function0, function02, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DesktopFinancialStatsCard$lambda$120(kotlin.jvm.functions.Function0 r115, final boolean r116, final int r117, final double r118, final com.example.model.Currency r120, final double r121, androidx.compose.foundation.layout.ColumnScope r123, androidx.compose.runtime.Composer r124, int r125) {
        /*
            Method dump skipped, instructions count: 1585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.DesktopFinancialStatsCard$lambda$120(kotlin.jvm.functions.Function0, boolean, int, double, com.example.model.Currency, double, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String, long] */
    public static final Unit DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$107$lambda$106(boolean $isBn, int $savingsRate, Composer $composer, int $changed) {
        StringBuilder sb;
        String str;
        ComposerKt.sourceInformation($composer, "C753@36764L10,751@36612L413:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1482229080, $changed, -1, "com.example.ui.screens.DesktopFinancialStatsCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:751)");
            }
            if ($isBn) {
                sb = new StringBuilder();
                str = "সঞ্চয় হার: ";
            } else {
                sb = new StringBuilder();
                str = "Savings: ";
            }
            sb.append(str).append($savingsRate).append("%").toString();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
            ?? emeraldGreenPositive = $savingsRate >= 20 ? ColorKt.getEmeraldGreenPositive() : ColorKt.getNagadOrange();
            TextKt.Text--4IGK_g((String) emeraldGreenPositive, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8), Dp.constructor-impl(4)), (long) emeraldGreenPositive, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, $composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$112$lambda$109(boolean r83, double r84, com.example.model.Currency r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$112$lambda$109(boolean, double, com.example.model.Currency, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$112$lambda$111(boolean r83, double r84, com.example.model.Currency r86, androidx.compose.runtime.Composer r87, int r88) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$112$lambda$111(boolean, double, com.example.model.Currency, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x061f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x037f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$118(boolean r137, androidx.compose.runtime.Composer r138, int r139) {
        /*
            Method dump skipped, instructions count: 2091
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.DesktopFinancialStatsCard$lambda$120$lambda$119$lambda$118(boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final void NagadQuickServicesCard(final boolean isBn, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final Function0<Unit> function06, final Function0<Unit> function07, Modifier modifier, Composer $composer, final int $changed, final int i) {
        boolean z;
        Function0<Unit> function08;
        Function0<Unit> function09;
        Function0<Unit> function010;
        Function0<Unit> function011;
        Function0<Unit> function012;
        Function0<Unit> function013;
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        final Modifier modifier4;
        Composer $composer3 = $composer.startRestartGroup(762284364);
        ComposerKt.sourceInformation($composer3, "C(NagadQuickServicesCard)P(!1,2,8,5,3,4,7,6)899@43597L11,899@43555L62,900@43669L11,901@43743L38,903@43832L3557,897@43476L3913:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            z = isBn;
            $dirty |= $composer3.changed(z) ? 4 : 2;
        } else {
            z = isBn;
        }
        if (($changed & 48) == 0) {
            function08 = function0;
            $dirty |= $composer3.changedInstance(function08) ? 32 : 16;
        } else {
            function08 = function0;
        }
        if (($changed & 384) == 0) {
            function09 = function02;
            $dirty |= $composer3.changedInstance(function09) ? 256 : 128;
        } else {
            function09 = function02;
        }
        if (($changed & 3072) == 0) {
            function010 = function03;
            $dirty |= $composer3.changedInstance(function010) ? 2048 : 1024;
        } else {
            function010 = function03;
        }
        if (($changed & 24576) == 0) {
            function011 = function04;
            $dirty |= $composer3.changedInstance(function011) ? 16384 : 8192;
        } else {
            function011 = function04;
        }
        if ((196608 & $changed) == 0) {
            function012 = function05;
            $dirty |= $composer3.changedInstance(function012) ? 131072 : 65536;
        } else {
            function012 = function05;
        }
        if ((1572864 & $changed) == 0) {
            function013 = function06;
            $dirty |= $composer3.changedInstance(function013) ? 1048576 : 524288;
        } else {
            function013 = function06;
        }
        if ((12582912 & $changed) == 0) {
            $dirty |= $composer3.changedInstance(function07) ? 8388608 : 4194304;
        }
        int i2 = i & 256;
        if (i2 != 0) {
            $dirty |= 100663296;
            modifier2 = modifier;
        } else if ((100663296 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 67108864 : 33554432;
        } else {
            modifier2 = modifier;
        }
        if ((38347923 & $dirty) == 38347922 && $composer3.getSkipping()) {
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
                ComposerKt.traceEventStart(762284364, $dirty, -1, "com.example.ui.screens.NagadQuickServicesCard (HomeScreen.kt:896)");
            }
            final Function0<Unit> function014 = function08;
            final boolean z2 = z;
            final Function0<Unit> function015 = function09;
            final Function0<Unit> function016 = function010;
            final Function0<Unit> function017 = function011;
            final Function0<Unit> function018 = function012;
            final Function0<Unit> function019 = function013;
            CardKt.Card(SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, (CardDefaults.$stable << 18) | 6, 62), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(1912834714, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.NagadQuickServicesCard$lambda$125(z2, function014, function015, function016, function017, function018, function019, function07, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196608, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier3;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.NagadQuickServicesCard$lambda$126(isBn, function0, function02, function03, function04, function05, function06, function07, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0692  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x05b3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0519 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadQuickServicesCard$lambda$125(boolean r90, kotlin.jvm.functions.Function0 r91, kotlin.jvm.functions.Function0 r92, kotlin.jvm.functions.Function0 r93, kotlin.jvm.functions.Function0 r94, kotlin.jvm.functions.Function0 r95, kotlin.jvm.functions.Function0 r96, kotlin.jvm.functions.Function0 r97, androidx.compose.foundation.layout.ColumnScope r98, androidx.compose.runtime.Composer r99, int r100) {
        /*
            Method dump skipped, instructions count: 1688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.NagadQuickServicesCard$lambda$125(boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final void WalletsSection(final List<AccountItem> list, final Currency currency, final boolean isBn, final boolean isDesktop, final Function0<Unit> function0, final Function0<Unit> function02, Modifier modifier, Composer $composer, final int $changed, final int i) {
        List<AccountItem> list2;
        Currency currency2;
        boolean z;
        boolean z2;
        Function0<Unit> function03;
        Function0<Unit> function04;
        Modifier modifier2;
        Modifier modifier3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(2138289062);
        ComposerKt.sourceInformation($composer2, "C(WalletsSection)P(!4,6,5)1007@47864L11,1007@47822L62,1008@47936L11,1009@48010L38,1011@48099L3063,1005@47743L3419:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            list2 = list;
            $dirty |= $composer2.changedInstance(list2) ? 4 : 2;
        } else {
            list2 = list;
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
            z2 = isDesktop;
            $dirty |= $composer2.changed(z2) ? 2048 : 1024;
        } else {
            z2 = isDesktop;
        }
        if (($changed & 24576) == 0) {
            function03 = function0;
            $dirty |= $composer2.changedInstance(function03) ? 16384 : 8192;
        } else {
            function03 = function0;
        }
        if ((196608 & $changed) == 0) {
            function04 = function02;
            $dirty |= $composer2.changedInstance(function04) ? 131072 : 65536;
        } else {
            function04 = function02;
        }
        int i2 = i & 64;
        if (i2 != 0) {
            $dirty |= 1572864;
            modifier2 = modifier;
        } else if ((1572864 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 1048576 : 524288;
        } else {
            modifier2 = modifier;
        }
        if ((599187 & $dirty) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2138289062, $dirty, -1, "com.example.ui.screens.WalletsSection (HomeScreen.kt:1004)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20));
            Modifier modifier5 = modifier3;
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer2, CardDefaults.$stable << 12, 14);
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            CardElevation cardElevation = CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, (CardDefaults.$stable << 18) | 6, 62);
            $composer2 = $composer2;
            final List<AccountItem> list3 = list2;
            final Currency currency3 = currency2;
            final boolean z3 = z;
            final boolean z4 = z2;
            final Function0<Unit> function05 = function03;
            final Function0<Unit> function06 = function04;
            CardKt.Card(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, (Object) null), shape, cardColors, cardElevation, borderStroke, ComposableLambdaKt.rememberComposableLambda(-1469234188, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda59
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.WalletsSection$lambda$139(z4, list3, currency3, function06, z3, function05, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, 196608, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda60
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.WalletsSection$lambda$140(list, currency, isBn, isDesktop, function0, function02, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x06f4 A[LOOP:1: B:73:0x06ee->B:75:0x06f4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x08b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit WalletsSection$lambda$139(boolean r121, final java.util.List r122, final com.example.model.Currency r123, final kotlin.jvm.functions.Function0 r124, boolean r125, kotlin.jvm.functions.Function0 r126, androidx.compose.foundation.layout.ColumnScope r127, androidx.compose.runtime.Composer r128, int r129) {
        /*
            Method dump skipped, instructions count: 2232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.WalletsSection$lambda$139(boolean, java.util.List, com.example.model.Currency, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136(final List $accounts, final Currency $currency, final Function0 $onNavigateToTransactions, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda30
            public final Object invoke(Object obj) {
                return HomeScreenKt.WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136$lambda$134((AccountItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.HomeScreenKt$WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m33invoke((AccountItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m33invoke(AccountItem accountItem) {
                return null;
            }
        };
        $this$LazyRow.items($accounts.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.HomeScreenKt$WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($accounts.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.HomeScreenKt$WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke($accounts.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.HomeScreenKt$WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136$$inlined$items$default$4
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
                AccountItem accountItem = (AccountItem) $accounts.get(it);
                $composer.startReplaceGroup(1218622920);
                ComposerKt.sourceInformation($composer, "C*1074@50895L197:HomeScreen.kt#2thlc2");
                CommonComponentsKt.AccountCard(accountItem, $currency, null, $onNavigateToTransactions, $composer, (($dirty & 14) >> 3) & 14, 4);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object WalletsSection$lambda$139$lambda$138$lambda$137$lambda$136$lambda$134(AccountItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    private static final void RecentTransactionsCard(final List<TransactionItem> list, final Currency currency, final boolean isBn, final Function0<Unit> function0, final Function1<? super TransactionItem, Unit> function1, Modifier modifier, Composer $composer, final int $changed, final int i) {
        List<TransactionItem> list2;
        Currency currency2;
        boolean z;
        Function0<Unit> function02;
        Function1<? super TransactionItem, Unit> function12;
        Modifier modifier2;
        Modifier modifier3;
        Composer $composer2;
        final Modifier modifier4;
        Composer $composer3 = $composer.startRestartGroup(2051031200);
        ComposerKt.sourceInformation($composer3, "C(RecentTransactionsCard)P(5!2,3,4)1100@51600L11,1100@51558L62,1101@51672L11,1102@51746L38,1104@51835L2304,1098@51479L2660:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            list2 = list;
            $dirty |= $composer3.changedInstance(list2) ? 4 : 2;
        } else {
            list2 = list;
        }
        if (($changed & 48) == 0) {
            currency2 = currency;
            $dirty |= $composer3.changedInstance(currency2) ? 32 : 16;
        } else {
            currency2 = currency;
        }
        if (($changed & 384) == 0) {
            z = isBn;
            $dirty |= $composer3.changed(z) ? 256 : 128;
        } else {
            z = isBn;
        }
        if (($changed & 3072) == 0) {
            function02 = function0;
            $dirty |= $composer3.changedInstance(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if (($changed & 24576) == 0) {
            function12 = function1;
            $dirty |= $composer3.changedInstance(function12) ? 16384 : 8192;
        } else {
            function12 = function1;
        }
        int i2 = i & 32;
        if (i2 != 0) {
            $dirty |= 196608;
            modifier2 = modifier;
        } else if ((196608 & $changed) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 131072 : 65536;
        } else {
            modifier2 = modifier;
        }
        if ((74899 & $dirty) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier4 = modifier2;
            $composer2 = $composer3;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2051031200, $dirty, -1, "com.example.ui.screens.RecentTransactionsCard (HomeScreen.kt:1097)");
            }
            Modifier modifier5 = modifier3;
            final List<TransactionItem> list3 = list2;
            final Currency currency3 = currency2;
            final Function0<Unit> function03 = function02;
            final Function1<? super TransactionItem, Unit> function13 = function12;
            final boolean z2 = z;
            CardKt.Card(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(20)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, (CardDefaults.$stable << 18) | 6, 62), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-1556492050, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda67
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.RecentTransactionsCard$lambda$148(list3, z2, function03, currency3, function13, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196608, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.RecentTransactionsCard$lambda$149(list, currency, isBn, function0, function1, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit RecentTransactionsCard$lambda$148(java.util.List r117, boolean r118, kotlin.jvm.functions.Function0 r119, com.example.model.Currency r120, final kotlin.jvm.functions.Function1 r121, androidx.compose.foundation.layout.ColumnScope r122, androidx.compose.runtime.Composer r123, int r124) {
        /*
            Method dump skipped, instructions count: 1930
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.RecentTransactionsCard$lambda$148(java.util.List, boolean, kotlin.jvm.functions.Function0, com.example.model.Currency, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit RecentTransactionsCard$lambda$148$lambda$147$lambda$146$lambda$145$lambda$144$lambda$143(Function1 $onSelectReceipt, TransactionItem $tx) {
        $onSelectReceipt.invoke($tx);
        return Unit.INSTANCE;
    }

    private static final void NagadPromoCarousel(final boolean isBn, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Modifier modifier3;
        Modifier modifier4;
        Object obj;
        Composer $composer2;
        final Modifier modifier5;
        Composer $composer3 = $composer.startRestartGroup(1551982096);
        ComposerKt.sourceInformation($composer3, "C(NagadPromoCarousel)P(!1,3,4,2)1178@54548L7712,1175@54429L7831:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(isBn) ? 4 : 2;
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
        int i2 = i & 16;
        if (i2 != 0) {
            $dirty |= 24576;
            modifier2 = modifier;
        } else if (($changed & 24576) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 16384 : 8192;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            modifier5 = modifier2;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551982096, $dirty, -1, "com.example.ui.screens.NagadPromoCarousel (HomeScreen.kt:1174)");
            }
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier3, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12));
            ComposerKt.sourceInformationMarkerStart($composer3, 1101161264, "CC(remember):HomeScreen.kt#9igjgp");
            boolean z = (($dirty & 14) == 4) | (($dirty & 112) == 32) | (($dirty & 896) == 256) | (($dirty & 7168) == 2048);
            Object rememberedValue = $composer3.rememberedValue();
            if (z || rememberedValue == Composer.Companion.getEmpty()) {
                modifier4 = fillMaxWidth$default;
                obj = new Function1() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda18
                    public final Object invoke(Object obj2) {
                        return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168(function0, isBn, function02, function03, (LazyListScope) obj2);
                    }
                };
                $composer3.updateRememberedValue(obj);
            } else {
                modifier4 = fillMaxWidth$default;
                obj = rememberedValue;
            }
            Function1 function1 = (Function1) obj;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Modifier modifier6 = modifier3;
            $composer2 = $composer3;
            LazyDslKt.LazyRow(modifier4, (LazyListState) null, (PaddingValues) null, false, horizontal, (Alignment.Vertical) null, (FlingBehavior) null, false, function1, $composer2, 24576, 238);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier5 = modifier6;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj2, Object obj3) {
                    return HomeScreenKt.NagadPromoCarousel$lambda$170(isBn, function0, function02, function03, modifier5, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadPromoCarousel$lambda$169$lambda$168(final Function0 $onNavigateToSavingsGoals, final boolean $isBn, final Function0 $onTransferClick, final Function0 $onNavigateToAiMonthlyReport, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(82827570, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda25
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$155($onNavigateToSavingsGoals, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-900457879, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda26
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$161($onTransferClick, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-100883350, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda27
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$167($onNavigateToAiMonthlyReport, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadPromoCarousel$lambda$169$lambda$168$lambda$155(Function0 $onNavigateToSavingsGoals, final boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C1184@54769L46,1185@54858L38,1189@55019L2097,1181@54622L2494:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(82827570, $changed, -1, "com.example.ui.screens.NagadPromoCarousel.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1181)");
            }
            CardKt.Card($onNavigateToSavingsGoals, SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(280)), Dp.constructor-impl(105)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, (CardDefaults.$stable << 18) | 6, 62), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(2146865383, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$155$lambda$154($isBn, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 100663344, 196);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadPromoCarousel$lambda$169$lambda$168$lambda$155$lambda$154(boolean r108, androidx.compose.foundation.layout.ColumnScope r109, androidx.compose.runtime.Composer r110, int r111) {
        /*
            Method dump skipped, instructions count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$155$lambda$154(boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadPromoCarousel$lambda$169$lambda$168$lambda$161(Function0 $onTransferClick, final boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C1238@57338L46,1239@57427L38,1243@57588L2101,1235@57200L2489:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-900457879, $changed, -1, "com.example.ui.screens.NagadPromoCarousel.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1235)");
            }
            CardKt.Card($onTransferClick, SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(280)), Dp.constructor-impl(105)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, (CardDefaults.$stable << 18) | 6, 62), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1635010338, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda56
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$161$lambda$160($isBn, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 100663344, 196);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0684  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadPromoCarousel$lambda$169$lambda$168$lambda$161$lambda$160(boolean r108, androidx.compose.foundation.layout.ColumnScope r109, androidx.compose.runtime.Composer r110, int r111) {
        /*
            Method dump skipped, instructions count: 1674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$161$lambda$160(boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadPromoCarousel$lambda$169$lambda$168$lambda$167(Function0 $onNavigateToAiMonthlyReport, final boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C1292@59921L46,1293@60010L38,1297@60171L2073,1289@59771L2473:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-100883350, $changed, -1, "com.example.ui.screens.NagadPromoCarousel.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:1289)");
            }
            CardKt.Card($onNavigateToAiMonthlyReport, SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(280)), Dp.constructor-impl(105)), false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, $composer, (CardDefaults.$stable << 12) | 6, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer, (CardDefaults.$stable << 18) | 6, 62), (BorderStroke) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-835435809, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda43
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$167$lambda$166($isBn, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 100663344, 196);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0674  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0393 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadPromoCarousel$lambda$169$lambda$168$lambda$167$lambda$166(boolean r108, androidx.compose.foundation.layout.ColumnScope r109, androidx.compose.runtime.Composer r110, int r111) {
        /*
            Method dump skipped, instructions count: 1658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.NagadPromoCarousel$lambda$169$lambda$168$lambda$167$lambda$166(boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    private static final void GeminiAiChatCard(final boolean isBn, final Function0<Unit> function0, Modifier modifier, Composer $composer, final int $changed, final int i) {
        Function0<Unit> function02;
        Modifier modifier2;
        Modifier modifier3;
        final Modifier modifier4;
        Composer $composer2 = $composer.startRestartGroup(1470041093);
        ComposerKt.sourceInformation($composer2, "C(GeminiAiChatCard)P(!1,2)1355@62595L11,1355@62553L62,1356@62667L11,1357@62741L38,1361@62889L3814,1352@62440L4263:HomeScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isBn) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            function02 = function0;
            $dirty |= $composer2.changedInstance(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1470041093, $dirty, -1, "com.example.ui.screens.GeminiAiChatCard (HomeScreen.kt:1351)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18));
            Modifier modifier5 = modifier3;
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer2, CardDefaults.$stable << 12, 14);
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            CardElevation cardElevation = CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, (CardDefaults.$stable << 18) | 6, 62);
            $composer2 = $composer2;
            CardKt.Card(function02, TestTagKt.testTag(SizeKt.fillMaxWidth$default(modifier5, 0.0f, 1, (Object) null), "gemini_chat_home_card"), false, shape, cardColors, cardElevation, borderStroke, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1761756752, true, new Function3() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda39
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return HomeScreenKt.GeminiAiChatCard$lambda$178(isBn, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer2, 54), $composer2, (($dirty >> 3) & 14) | 100663296, 132);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier4 = modifier5;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.HomeScreenKt$$ExternalSyntheticLambda40
                public final Object invoke(Object obj, Object obj2) {
                    return HomeScreenKt.GeminiAiChatCard$lambda$179(isBn, function0, modifier4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0754  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0373 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit GeminiAiChatCard$lambda$178(final boolean r138, androidx.compose.foundation.layout.ColumnScope r139, androidx.compose.runtime.Composer r140, int r141) {
        /*
            Method dump skipped, instructions count: 2124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.GeminiAiChatCard$lambda$178(boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit GeminiAiChatCard$lambda$178$lambda$177$lambda$176(boolean r82, androidx.compose.runtime.Composer r83, int r84) {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.GeminiAiChatCard$lambda$178$lambda$177$lambda$176(boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x027c  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void BudgetPlannerAlertHub(final double r39, final double r41, final java.util.List<com.example.model.BudgetItem> r43, final com.example.model.Currency r44, final boolean r45, final kotlin.jvm.functions.Function0<kotlin.Unit> r46, androidx.compose.ui.Modifier r47, androidx.compose.runtime.Composer r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.BudgetPlannerAlertHub(double, double, java.util.List, com.example.model.Currency, boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BudgetPlannerAlertHub$lambda$182(boolean r80, boolean r81, double r82, com.example.model.Currency r84, double r85, int r87, androidx.compose.foundation.layout.ColumnScope r88, androidx.compose.runtime.Composer r89, int r90) {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.BudgetPlannerAlertHub$lambda$182(boolean, boolean, double, com.example.model.Currency, double, int, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0166  */
    /* JADX WARN: Type inference failed for: r1v18, types: [int, androidx.compose.ui.Modifier] */
    /* JADX WARN: Type inference failed for: r1v36, types: [kotlin.jvm.functions.Function2, int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [androidx.compose.runtime.Composer, int] */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.compose.foundation.layout.Arrangement$Vertical, int] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.lang.Object, int, androidx.compose.ui.Modifier] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit BudgetPlannerAlertHub$lambda$185(boolean r105, boolean r106, com.example.model.BudgetItem r107, com.example.model.Currency r108, androidx.compose.foundation.layout.ColumnScope r109, androidx.compose.runtime.Composer r110, int r111) {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.BudgetPlannerAlertHub$lambda$185(boolean, boolean, com.example.model.BudgetItem, com.example.model.Currency, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0336  */
    /* renamed from: NagadServiceTile-T042LqI, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void m32NagadServiceTileT042LqI(final androidx.compose.ui.graphics.vector.ImageVector r86, final java.lang.String r87, final long r88, final kotlin.jvm.functions.Function0<kotlin.Unit> r90, androidx.compose.ui.Modifier r91, androidx.compose.runtime.Composer r92, final int r93, final int r94) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.m32NagadServiceTileT042LqI(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, long, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadServiceTile_T042LqI$lambda$189$lambda$188(androidx.compose.ui.graphics.vector.ImageVector r32, java.lang.String r33, long r34, androidx.compose.runtime.Composer r36, int r37) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.HomeScreenKt.NagadServiceTile_T042LqI$lambda$189$lambda$188(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, long, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }
}
