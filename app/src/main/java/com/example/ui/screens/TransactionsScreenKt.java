package com.example.ui.screens;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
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
import androidx.compose.material3.FloatingActionButtonElevation;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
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
import com.example.model.AccountItem;
import com.example.model.CategoryItem;
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.ui.components.CommonComponentsKt;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: TransactionsScreen.kt */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a)\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0007\u001a\u008b\u0001\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122B\u0010\u0013\u001a>\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00010\u0014H\u0003¢\u0006\u0002\u0010\u0019\u001ak\u0010\u001a\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u001220\u0010\u0013\u001a,\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\u001bH\u0003¢\u0006\u0002\u0010\u001c¨\u0006\u001d²\u0006\u0010\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\fX\u008a\u0084\u0002²\u0006\n\u0010\t\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0017X\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\f\u0010(\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u000fX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0015X\u008a\u008e\u0002"}, d2 = {"TransactionsScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "showAddDialogInitial", "", "showTransferDialogInitial", "(Lcom/example/viewmodel/TakaPulseViewModel;ZZLandroidx/compose/runtime/Composer;II)V", "AddTransactionModal", "currency", "Lcom/example/model/Currency;", "accounts", "", "Lcom/example/model/AccountItem;", "categories", "Lcom/example/model/CategoryItem;", "isBn", "onDismiss", "Lkotlin/Function0;", "onConfirm", "Lkotlin/Function9;", "", "", "Lcom/example/model/TransactionType;", "", "(Lcom/example/model/Currency;Ljava/util/List;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function9;Landroidx/compose/runtime/Composer;I)V", "QuickTransferModal", "Lkotlin/Function6;", "(Lcom/example/model/Currency;Ljava/util/List;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function6;Landroidx/compose/runtime/Composer;I)V", "app", "transactions", "Lcom/example/model/TransactionItem;", "currentLang", "selectedFilter", "searchQuery", "showAddDialog", "showTransferDialog", "title", "amountText", "type", "selectedAcc", "selectedCat", "note", "fromAcc", "toAcc"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class TransactionsScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$112(Currency currency, List list, List list2, boolean z, Function0 function0, Function9 function9, int i, Composer composer, int i2) {
        AddTransactionModal(currency, list, list2, z, function0, function9, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$117(Currency currency, List list, boolean z, Function0 function0, Function6 function6, int i, Composer composer, int i2) {
        QuickTransferModal(currency, list, z, function0, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$146(Currency currency, List list, boolean z, Function0 function0, Function6 function6, int i, Composer composer, int i2) {
        QuickTransferModal(currency, list, z, function0, function6, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$66(TakaPulseViewModel takaPulseViewModel, boolean z, boolean z2, int i, int i2, Composer composer, int i3) {
        TransactionsScreen(takaPulseViewModel, z, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0335 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0502  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TransactionsScreen(com.example.viewmodel.TakaPulseViewModel r36, boolean r37, boolean r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.TransactionsScreenKt.TransactionsScreen(com.example.viewmodel.TakaPulseViewModel, boolean, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final List<TransactionItem> TransactionsScreen$lambda$0(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Currency TransactionsScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String TransactionsScreen$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final List<AccountItem> TransactionsScreen$lambda$3(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    private static final List<CategoryItem> TransactionsScreen$lambda$4(State<? extends List<CategoryItem>> state) {
        return (List) state.getValue();
    }

    private static final TransactionType TransactionsScreen$lambda$6(MutableState<TransactionType> mutableState) {
        return (TransactionType) ((State) mutableState).getValue();
    }

    private static final String TransactionsScreen$lambda$9(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean TransactionsScreen$lambda$12(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TransactionsScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TransactionsScreen$lambda$15(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TransactionsScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$26(final boolean $isBn, final TakaPulseViewModel $viewModel, final Context $context, final List $filteredTransactions, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C69@2906L253,76@3187L562,88@3794L52,68@2871L989:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(621891664, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous> (TransactionsScreen.kt:68)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(221249812, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda43
                public final Object invoke(Object obj, Object obj2) {
                    return TransactionsScreenKt.TransactionsScreen$lambda$26$lambda$21($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(554097023, true, new Function3() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda45
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TransactionsScreenKt.TransactionsScreen$lambda$26$lambda$25($viewModel, $context, $filteredTransactions, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 3078, 182);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$26$lambda$21(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C70@2928L213:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(221249812, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous> (TransactionsScreen.kt:70)");
            }
            TextKt.Text--4IGK_g($isBn ? "লেনদেন খতিয়ান" : "Transaction History", (Modifier) null, ColorKt.getDeepSlateText(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$26$lambda$25(final TakaPulseViewModel $viewModel, final Context $context, final List $filteredTransactions, RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation($composer, "C78@3255L228,77@3209L522:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(554097023, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous> (TransactionsScreen.kt:77)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -88703197, "CC(remember):TransactionsScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel) | $composer.changedInstance($context) | $composer.changedInstance($filteredTransactions);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda41
                    public final Object invoke() {
                        return TransactionsScreenKt.TransactionsScreen$lambda$26$lambda$25$lambda$24$lambda$23($viewModel, $context, $filteredTransactions);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            IconButtonKt.IconButton((Function0) obj, TestTagKt.testTag(Modifier.Companion, "export_csv_button"), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$TransactionsScreenKt.INSTANCE.getLambda$948895426$app(), $composer, 196656, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$26$lambda$25$lambda$24$lambda$23(TakaPulseViewModel $viewModel, final Context $context, List $filteredTransactions) {
        $viewModel.exportAndShareCsv($context, $filteredTransactions, new Function1() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda18
            public final Object invoke(Object obj) {
                return TransactionsScreenKt.TransactionsScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22($context, (Intent) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22(Context $context, Intent shareIntent) {
        Intrinsics.checkNotNullParameter(shareIntent, "shareIntent");
        $context.startActivity(shareIntent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$29(final MutableState $showAddDialog$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C93@3965L24,92@3917L400:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1055120749, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous> (TransactionsScreen.kt:92)");
            }
            long takaPulseRoyalPurple = ColorKt.getTakaPulseRoyalPurple();
            long j = Color.Companion.getWhite-0d7_KjU();
            Shape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_transaction_fab");
            ComposerKt.sourceInformationMarkerStart($composer, 358759941, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda25
                    public final Object invoke() {
                        return TransactionsScreenKt.TransactionsScreen$lambda$29$lambda$28$lambda$27($showAddDialog$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            FloatingActionButtonKt.FloatingActionButton-X-z6DiA((Function0) obj, testTag, circleShape, takaPulseRoyalPurple, j, (FloatingActionButtonElevation) null, (MutableInteractionSource) null, ComposableSingletons$TransactionsScreenKt.INSTANCE.m26getLambda$1026874837$app(), $composer, 12610614, 96);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$29$lambda$28$lambda$27(MutableState $showAddDialog$delegate) {
        TransactionsScreen$lambda$13($showAddDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x09c2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0607  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0562  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0957  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TransactionsScreen$lambda$57(final java.util.List r140, final androidx.compose.runtime.State r141, final com.example.viewmodel.TakaPulseViewModel r142, final androidx.compose.runtime.MutableState r143, final boolean r144, final androidx.compose.runtime.MutableState r145, androidx.compose.foundation.layout.PaddingValues r146, androidx.compose.runtime.Composer r147, int r148) {
        /*
            Method dump skipped, instructions count: 2682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.TransactionsScreenKt.TransactionsScreen$lambda$57(java.util.List, androidx.compose.runtime.State, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$31$lambda$30(MutableState $searchQuery$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $searchQuery$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$32(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C114@4744L64:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-986516204, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:114)");
            }
            TextKt.Text--4IGK_g($isBn ? "লেনদেন খুঁজুন..." : "Search transactions...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$35(final MutableState $searchQuery$delegate, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1686582574, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:117)");
            }
            if (TransactionsScreen$lambda$9($searchQuery$delegate).length() > 0) {
                $composer.startReplaceGroup(1840991718);
                ComposerKt.sourceInformation($composer, "118@5052L20,118@5031L154");
                ComposerKt.sourceInformationMarkerStart($composer, -1603179834, "CC(remember):TransactionsScreen.kt#9igjgp");
                Object rememberedValue = $composer.rememberedValue();
                if (rememberedValue == Composer.Companion.getEmpty()) {
                    obj = new Function0() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda38
                        public final Object invoke() {
                            return TransactionsScreenKt.TransactionsScreen$lambda$57$lambda$56$lambda$35$lambda$34$lambda$33($searchQuery$delegate);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                IconButtonKt.IconButton((Function0) obj, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$TransactionsScreenKt.INSTANCE.getLambda$1175384538$app(), $composer, 196614, 30);
            } else {
                $composer.startReplaceGroup(1836019504);
            }
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$35$lambda$34$lambda$33(MutableState $searchQuery$delegate) {
        $searchQuery$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$37$lambda$36(MutableState $selectedFilter$delegate) {
        $selectedFilter$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$38(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C144@6135L31:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1602270158, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:144)");
            }
            TextKt.Text--4IGK_g($isBn ? "সব" : "All", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$40$lambda$39(MutableState $selectedFilter$delegate) {
        $selectedFilter$delegate.setValue(TransactionType.INCOME);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$41(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C153@6610L35:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1953083735, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:153)");
            }
            TextKt.Text--4IGK_g($isBn ? "আয়" : "Income", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$43$lambda$42(MutableState $selectedFilter$delegate) {
        $selectedFilter$delegate.setValue(TransactionType.EXPENSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$44(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C162@7091L38:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1406691094, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:162)");
            }
            TextKt.Text--4IGK_g($isBn ? "ব্যয়" : "Expense", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$46$lambda$45(MutableState $selectedFilter$delegate) {
        $selectedFilter$delegate.setValue(TransactionType.TRANSFER);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$48$lambda$47(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C171@7575L44:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-860298453, $changed, -1, "com.example.ui.screens.TransactionsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:171)");
            }
            TextKt.Text--4IGK_g($isBn ? "স্থানান্তর" : "Transfer", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54(final List $filteredTransactions, final TakaPulseViewModel $viewModel, final State $currency$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda46
            public final Object invoke(Object obj) {
                return TransactionsScreenKt.TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54$lambda$51((TransactionItem) obj);
            }
        };
        final Function1 function12 = new Function1() { // from class: com.example.ui.screens.TransactionsScreenKt$TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m44invoke((TransactionItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m44invoke(TransactionItem transactionItem) {
                return null;
            }
        };
        $this$LazyColumn.items($filteredTransactions.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.TransactionsScreenKt$TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($filteredTransactions.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.TransactionsScreenKt$TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function12.invoke($filteredTransactions.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.TransactionsScreenKt$TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Currency TransactionsScreen$lambda$1;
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
                final TransactionItem transactionItem = (TransactionItem) $filteredTransactions.get(it);
                $composer.startReplaceGroup(-743259502);
                ComposerKt.sourceInformation($composer, "C*214@9491L37,211@9343L211:TransactionsScreen.kt#2thlc2");
                TransactionsScreen$lambda$1 = TransactionsScreenKt.TransactionsScreen$lambda$1($currency$delegate);
                ComposerKt.sourceInformationMarkerStart($composer, -2102181533, "CC(remember):TransactionsScreen.kt#9igjgp");
                boolean changedInstance = $composer.changedInstance($viewModel) | $composer.changedInstance(transactionItem);
                Object rememberedValue = $composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                    final TakaPulseViewModel takaPulseViewModel = $viewModel;
                    obj = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.TransactionsScreenKt$TransactionsScreen$5$1$6$1$2$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m45invoke();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m45invoke() {
                            takaPulseViewModel.deleteTransaction(transactionItem);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                CommonComponentsKt.TransactionRowItem(transactionItem, TransactionsScreen$lambda$1, null, (Function0) obj, $composer, (i >> 3) & 14, 4);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Object TransactionsScreen$lambda$57$lambda$56$lambda$55$lambda$54$lambda$51(TransactionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Long.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$59$lambda$58(MutableState $showAddDialog$delegate) {
        TransactionsScreen$lambda$13($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$61$lambda$60(TakaPulseViewModel $viewModel, MutableState $showAddDialog$delegate, String title, double amount, TransactionType type, long accId, String accName, long catId, String catName, String note, long timestamp) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(accName, "accName");
        Intrinsics.checkNotNullParameter(catName, "catName");
        Intrinsics.checkNotNullParameter(note, "note");
        $viewModel.addTransaction(title, amount, type, accId, accName, catId, catName, (Long) null, (String) null, note, timestamp, false);
        TransactionsScreen$lambda$13($showAddDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$63$lambda$62(MutableState $showTransferDialog$delegate) {
        TransactionsScreen$lambda$16($showTransferDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionsScreen$lambda$65$lambda$64(TakaPulseViewModel $viewModel, MutableState $showTransferDialog$delegate, long fromId, String fromName, long toId, String toName, double amount, String note) {
        Intrinsics.checkNotNullParameter(fromName, "fromName");
        Intrinsics.checkNotNullParameter(toName, "toName");
        Intrinsics.checkNotNullParameter(note, "note");
        $viewModel.transferFunds(fromId, fromName, toId, toName, amount, note);
        TransactionsScreen$lambda$16($showTransferDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void AddTransactionModal(final Currency currency, final List<AccountItem> list, final List<CategoryItem> list2, final boolean isBn, final Function0<Unit> function0, final Function9<? super String, ? super Double, ? super TransactionType, ? super Long, ? super String, ? super Long, ? super String, ? super String, ? super Long, Unit> function9, Composer $composer, final int $changed) {
        Currency currency2;
        List<AccountItem> list3;
        List<CategoryItem> list4;
        Function9<? super String, ? super Double, ? super TransactionType, ? super Long, ? super String, ? super Long, ? super String, ? super String, ? super Long, Unit> function92;
        Object obj;
        Object obj2;
        MutableState title$delegate;
        MutableState type$delegate;
        Object obj3;
        MutableState selectedAcc$delegate;
        Object obj4;
        MutableState selectedCat$delegate;
        Object obj5;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1313583425);
        ComposerKt.sourceInformation($composer3, "C(AddTransactionModal)P(2!3,5)279@11377L31,280@11431L31,281@11479L52,282@11555L51,283@11630L53,284@11700L31,345@14701L1056,370@15783L164,288@11804L99,289@11920L2755,286@11737L4216:TransactionsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            currency2 = currency;
            $dirty |= $composer3.changedInstance(currency2) ? 4 : 2;
        } else {
            currency2 = currency;
        }
        if (($changed & 48) == 0) {
            list3 = list;
            $dirty |= $composer3.changedInstance(list3) ? 32 : 16;
        } else {
            list3 = list;
        }
        if (($changed & 384) == 0) {
            list4 = list2;
            $dirty |= $composer3.changedInstance(list4) ? 256 : 128;
        } else {
            list4 = list2;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(isBn) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            function92 = function9;
            $dirty |= $composer3.changedInstance(function92) ? 131072 : 65536;
        } else {
            function92 = function9;
        }
        int $dirty2 = $dirty;
        if ((74899 & $dirty2) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1313583425, $dirty2, -1, "com.example.ui.screens.AddTransactionModal (TransactionsScreen.kt:278)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 366723358, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            MutableState title$delegate2 = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 366725086, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                obj2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue2;
            }
            final MutableState amountText$delegate = (MutableState) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 366726643, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue3 = $composer3.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                title$delegate = title$delegate2;
                rememberedValue3 = SnapshotStateKt.mutableStateOf$default(TransactionType.EXPENSE, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(rememberedValue3);
            } else {
                title$delegate = title$delegate2;
            }
            MutableState type$delegate2 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 366729074, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue4 = $composer3.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                type$delegate = type$delegate2;
                obj3 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.firstOrNull(list3), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj3);
            } else {
                type$delegate = type$delegate2;
                obj3 = rememberedValue4;
            }
            MutableState selectedAcc$delegate2 = (MutableState) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 366731476, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue5 = $composer3.rememberedValue();
            if (rememberedValue5 == Composer.Companion.getEmpty()) {
                selectedAcc$delegate = selectedAcc$delegate2;
                obj4 = SnapshotStateKt.mutableStateOf$default(CollectionsKt.firstOrNull(list4), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj4);
            } else {
                selectedAcc$delegate = selectedAcc$delegate2;
                obj4 = rememberedValue5;
            }
            MutableState selectedCat$delegate2 = (MutableState) obj4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, 366733694, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue6 = $composer3.rememberedValue();
            if (rememberedValue6 == Composer.Companion.getEmpty()) {
                selectedCat$delegate = selectedCat$delegate2;
                obj5 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj5);
            } else {
                selectedCat$delegate = selectedCat$delegate2;
                obj5 = rememberedValue6;
            }
            final MutableState note$delegate = (MutableState) obj5;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Function9<? super String, ? super Double, ? super TransactionType, ? super Long, ? super String, ? super Long, ? super String, ? super String, ? super Long, Unit> function93 = function92;
            final MutableState selectedAcc$delegate3 = selectedAcc$delegate;
            final MutableState title$delegate3 = title$delegate;
            final MutableState type$delegate3 = type$delegate;
            final MutableState selectedCat$delegate3 = selectedCat$delegate;
            final Currency currency3 = currency2;
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-1811076233, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj6, Object obj7) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$89(function93, amountText$delegate, selectedAcc$delegate3, title$delegate3, type$delegate3, selectedCat$delegate3, note$delegate, isBn, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-2075723723, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj6, Object obj7) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$91(function0, isBn, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer3, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(1954596083, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda21
                public final Object invoke(Object obj6, Object obj7) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$92(isBn, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1822272338, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj6, Object obj7) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$111(type$delegate3, isBn, amountText$delegate, currency3, title$delegate3, note$delegate, (Composer) obj6, ((Integer) obj7).intValue());
                }
            }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty2 >> 12) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda24
                public final Object invoke(Object obj6, Object obj7) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$112(currency, list, list2, isBn, function0, function9, $changed, (Composer) obj6, ((Integer) obj7).intValue());
                }
            });
        }
    }

    private static final String AddTransactionModal$lambda$68(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String AddTransactionModal$lambda$71(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final TransactionType AddTransactionModal$lambda$74(MutableState<TransactionType> mutableState) {
        return (TransactionType) ((State) mutableState).getValue();
    }

    private static final AccountItem AddTransactionModal$lambda$77(MutableState<AccountItem> mutableState) {
        return (AccountItem) ((State) mutableState).getValue();
    }

    private static final CategoryItem AddTransactionModal$lambda$80(MutableState<CategoryItem> mutableState) {
        return (CategoryItem) ((State) mutableState).getValue();
    }

    private static final String AddTransactionModal$lambda$83(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$92(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C288@11806L95:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1954596083, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous> (TransactionsScreen.kt:288)");
            }
            TextKt.Text--4IGK_g($isBn ? "নতুন লেনদেন যোগ করুন" : "Add New Transaction", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0631  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AddTransactionModal$lambda$111(final androidx.compose.runtime.MutableState r64, final boolean r65, final androidx.compose.runtime.MutableState r66, final com.example.model.Currency r67, final androidx.compose.runtime.MutableState r68, final androidx.compose.runtime.MutableState r69, androidx.compose.runtime.Composer r70, int r71) {
        /*
            Method dump skipped, instructions count: 1591
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.TransactionsScreenKt.AddTransactionModal$lambda$111(androidx.compose.runtime.MutableState, boolean, androidx.compose.runtime.MutableState, com.example.model.Currency, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$99$lambda$94$lambda$93(MutableState $type$delegate) {
        $type$delegate.setValue(TransactionType.EXPENSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$99$lambda$95(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C301@12690L38:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-193844792, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:301)");
            }
            TextKt.Text--4IGK_g($isBn ? "ব্যয়" : "Expense", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$99$lambda$97$lambda$96(MutableState $type$delegate) {
        $type$delegate.setValue(TransactionType.INCOME);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$99$lambda$98(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C312@13336L35:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1678310607, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:312)");
            }
            TextKt.Text--4IGK_g($isBn ? "আয়" : "Income", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$101$lambda$100(MutableState $amountText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $amountText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$102(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C319@13575L38:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-486630718, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:319)");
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
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$103(Currency $currency, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C320@13648L27:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1123699667, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:320)");
            }
            TextKt.Text--4IGK_g($currency.getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$105$lambda$104(MutableState $title$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $title$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$106(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C329@14030L46:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(23340651, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:329)");
            }
            TextKt.Text--4IGK_g($isBn ? "বিবরণ / শিরোনাম" : "Title", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$108$lambda$107(MutableState $note$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $note$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$111$lambda$110$lambda$109(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C338@14428L53:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1312033078, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:338)");
            }
            TextKt.Text--4IGK_g($isBn ? "নোট (ঐচ্ছিক)" : "Note (Optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$89(final Function9 $onConfirm, final MutableState $amountText$delegate, final MutableState $selectedAcc$delegate, final MutableState $title$delegate, final MutableState $type$delegate, final MutableState $selectedCat$delegate, final MutableState $note$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C363@15493L51,347@14749L702,366@15677L70,346@14715L1032:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1811076233, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous> (TransactionsScreen.kt:346)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "add_tx_confirm_btn");
            ComposerKt.sourceInformationMarkerStart($composer, -982502795, "CC(remember):TransactionsScreen.kt#9igjgp");
            boolean changed = $composer.changed($onConfirm);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda39
                    public final Object invoke() {
                        return TransactionsScreenKt.AddTransactionModal$lambda$89$lambda$87$lambda$86($onConfirm, $amountText$delegate, $selectedAcc$delegate, $title$delegate, $type$delegate, $selectedCat$delegate, $note$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, testTag, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(999389575, true, new Function3() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda40
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$89$lambda$88($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$89$lambda$87$lambda$86(Function9 $onConfirm, MutableState $amountText$delegate, MutableState $selectedAcc$delegate, MutableState $title$delegate, MutableState $type$delegate, MutableState $selectedCat$delegate, MutableState $note$delegate) {
        String str;
        Double doubleOrNull = StringsKt.toDoubleOrNull(AddTransactionModal$lambda$71($amountText$delegate));
        double amount = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        if (amount > 0.0d && AddTransactionModal$lambda$77($selectedAcc$delegate) != null) {
            String AddTransactionModal$lambda$68 = AddTransactionModal$lambda$68($title$delegate);
            if (StringsKt.isBlank(AddTransactionModal$lambda$68)) {
                AddTransactionModal$lambda$68 = AddTransactionModal$lambda$74($type$delegate) == TransactionType.INCOME ? "Income" : "Expense";
            }
            String str2 = AddTransactionModal$lambda$68;
            Double valueOf = Double.valueOf(amount);
            TransactionType AddTransactionModal$lambda$74 = AddTransactionModal$lambda$74($type$delegate);
            AccountItem AddTransactionModal$lambda$77 = AddTransactionModal$lambda$77($selectedAcc$delegate);
            Intrinsics.checkNotNull(AddTransactionModal$lambda$77);
            Long valueOf2 = Long.valueOf(AddTransactionModal$lambda$77.getId());
            AccountItem AddTransactionModal$lambda$772 = AddTransactionModal$lambda$77($selectedAcc$delegate);
            Intrinsics.checkNotNull(AddTransactionModal$lambda$772);
            String name = AddTransactionModal$lambda$772.getName();
            CategoryItem AddTransactionModal$lambda$80 = AddTransactionModal$lambda$80($selectedCat$delegate);
            Long valueOf3 = Long.valueOf(AddTransactionModal$lambda$80 != null ? AddTransactionModal$lambda$80.getId() : 1L);
            CategoryItem AddTransactionModal$lambda$802 = AddTransactionModal$lambda$80($selectedCat$delegate);
            if (AddTransactionModal$lambda$802 == null || (str = AddTransactionModal$lambda$802.getName()) == null) {
                str = "General";
            }
            $onConfirm.invoke(str2, valueOf, AddTransactionModal$lambda$74, valueOf2, name, valueOf3, str, AddTransactionModal$lambda$83($note$delegate), Long.valueOf(System.currentTimeMillis()));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$89$lambda$88(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C367@15695L38:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(999389575, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous> (TransactionsScreen.kt:367)");
            }
            TextKt.Text--4IGK_g($isBn ? "যোগ করুন" : "Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$91(Function0 $onDismiss, final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C371@15868L69,371@15797L140:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2075723723, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous> (TransactionsScreen.kt:371)");
            }
            ButtonKt.OutlinedButton($onDismiss, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-316969981, true, new Function3() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda37
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TransactionsScreenKt.AddTransactionModal$lambda$91$lambda$90($isBn, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306368, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AddTransactionModal$lambda$91$lambda$90(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C372@15886L37:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-316969981, $changed, -1, "com.example.ui.screens.AddTransactionModal.<anonymous>.<anonymous> (TransactionsScreen.kt:372)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void QuickTransferModal(final Currency currency, final List<AccountItem> list, final boolean isBn, final Function0<Unit> function0, final Function6<? super Long, ? super String, ? super Long, ? super String, ? super Double, ? super String, Unit> function6, Composer $composer, final int $changed) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1096683611);
        ComposerKt.sourceInformation($composer3, "C(QuickTransferModal)P(1!2,4)398@16689L40,399@16747L40,400@16810L31,401@16858L31,440@18550L636,455@19212L164,405@16962L102,406@17081L1443,403@16895L2487:TransactionsScreen.kt#2thlc2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(currency) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(isBn) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function6) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1096683611, $dirty, -1, "com.example.ui.screens.QuickTransferModal (TransactionsScreen.kt:385)");
            }
            if (list.size() < 2) {
                $composer3.startReplaceGroup(515023820);
                ComposerKt.sourceInformation($composer3, "391@16538L99,389@16288L70,390@16379L129,387@16213L434");
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(-64397192, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj5, Object obj6) {
                        return TransactionsScreenKt.QuickTransferModal$lambda$114(function0, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer3, 54), (Modifier) null, (Function2) null, (Function2) null, ComposableLambdaKt.rememberComposableLambda(-570696716, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj5, Object obj6) {
                        return TransactionsScreenKt.QuickTransferModal$lambda$115(isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(376470227, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj5, Object obj6) {
                        return TransactionsScreenKt.QuickTransferModal$lambda$116(isBn, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, (($dirty >> 9) & 14) | 1769520, 0, 16284);
                $composer3.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope endRestartGroup = $composer3.endRestartGroup();
                if (endRestartGroup != null) {
                    endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke(Object obj5, Object obj6) {
                            return TransactionsScreenKt.QuickTransferModal$lambda$117(currency, list, isBn, function0, function6, $changed, (Composer) obj5, ((Integer) obj6).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            int $dirty2 = $dirty;
            $composer3.startReplaceGroup(498935037);
            $composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart($composer3, -1645939187, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default(list.get(0), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            final MutableState fromAcc$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1645937331, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                obj2 = SnapshotStateKt.mutableStateOf$default(list.get(1), (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue2;
            }
            final MutableState toAcc$delegate = (MutableState) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1645935324, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue3 = $composer3.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                obj3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj3);
            } else {
                obj3 = rememberedValue3;
            }
            final MutableState amountText$delegate = (MutableState) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -1645933788, "CC(remember):TransactionsScreen.kt#9igjgp");
            Object rememberedValue4 = $composer3.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                obj4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj4);
            } else {
                obj4 = rememberedValue4;
            }
            final MutableState note$delegate = (MutableState) obj4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2 = $composer3;
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function0, ComposableLambdaKt.rememberComposableLambda(422360669, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj5, Object obj6) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$133(function6, amountText$delegate, fromAcc$delegate, toAcc$delegate, note$delegate, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-118068837, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj5, Object obj6) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$135(function0, isBn, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer3, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(-658498343, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj5, Object obj6) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$136(isBn, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(1218770552, true, new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj5, Object obj6) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$145(isBn, currency, amountText$delegate, fromAcc$delegate, toAcc$delegate, note$delegate, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer3, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, (($dirty2 >> 9) & 14) | 1772592, 0, 16276);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup2 = $composer2.endRestartGroup();
        if (endRestartGroup2 != null) {
            endRestartGroup2.updateScope(new Function2() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj5, Object obj6) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$146(currency, list, isBn, function0, function6, $changed, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$115(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C389@16290L66:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-570696716, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous> (TransactionsScreen.kt:389)");
            }
            TextKt.Text--4IGK_g($isBn ? "স্থানান্তর সম্ভব নয়" : "Transfer Unavailable", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$116(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C390@16381L125:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(376470227, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous> (TransactionsScreen.kt:390)");
            }
            TextKt.Text--4IGK_g($isBn ? "টাকা স্থানান্তর করতে অন্তত ২টি ওয়ালেট প্রয়োজন।" : "At least 2 accounts are required to transfer funds.", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$114(Function0 $onDismiss, final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C392@16584L39,392@16556L67:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-64397192, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous> (TransactionsScreen.kt:392)");
            }
            ButtonKt.Button($onDismiss, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1917311352, true, new Function3() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$114$lambda$113($isBn, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$114$lambda$113(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C392@16586L35:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1917311352, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous>.<anonymous> (TransactionsScreen.kt:392)");
            }
            TextKt.Text--4IGK_g($isBn ? "ঠিক আছে" : "OK", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final AccountItem QuickTransferModal$lambda$119(MutableState<AccountItem> mutableState) {
        return (AccountItem) ((State) mutableState).getValue();
    }

    private static final AccountItem QuickTransferModal$lambda$122(MutableState<AccountItem> mutableState) {
        return (AccountItem) ((State) mutableState).getValue();
    }

    private static final String QuickTransferModal$lambda$125(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String QuickTransferModal$lambda$128(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$136(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C405@16964L98:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-658498343, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous> (TransactionsScreen.kt:405)");
            }
            TextKt.Text--4IGK_g($isBn ? "ওয়ালেট স্থানান্তর (Transfer)" : "Fund Transfer", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit QuickTransferModal$lambda$145(final boolean r60, final com.example.model.Currency r61, final androidx.compose.runtime.MutableState r62, androidx.compose.runtime.MutableState r63, androidx.compose.runtime.MutableState r64, final androidx.compose.runtime.MutableState r65, androidx.compose.runtime.Composer r66, int r67) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.TransactionsScreenKt.QuickTransferModal$lambda$145(boolean, com.example.model.Currency, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$145$lambda$144$lambda$138$lambda$137(MutableState $amountText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $amountText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$145$lambda$144$lambda$139(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C411@17317L51:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1735771672, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:411)");
            }
            TextKt.Text--4IGK_g($isBn ? "স্থানান্তরের পরিমাণ" : "Amount", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$145$lambda$144$lambda$140(Currency $currency, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C412@17403L27:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1193298873, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:412)");
            }
            TextKt.Text--4IGK_g($currency.getSymbol() + " ", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$145$lambda$144$lambda$142$lambda$141(MutableState $note$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $note$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$145$lambda$144$lambda$143(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C433@18277L53:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(642250833, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous>.<anonymous>.<anonymous> (TransactionsScreen.kt:433)");
            }
            TextKt.Text--4IGK_g($isBn ? "নোট (ঐচ্ছিক)" : "Note (Optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$133(final Function6 $onConfirm, final MutableState $amountText$delegate, final MutableState $fromAcc$delegate, final MutableState $toAcc$delegate, final MutableState $note$delegate, final boolean $isBn, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C448@18909L51,442@18598L269,451@19095L81,441@18564L612:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(422360669, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous> (TransactionsScreen.kt:441)");
            }
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getTakaPulseRoyalPurple(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10));
            Modifier testTag = TestTagKt.testTag(Modifier.Companion, "transfer_confirm_btn");
            ComposerKt.sourceInformationMarkerStart($composer, -2133288406, "CC(remember):TransactionsScreen.kt#9igjgp");
            boolean changed = $composer.changed($onConfirm);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda26
                    public final Object invoke() {
                        return TransactionsScreenKt.QuickTransferModal$lambda$133$lambda$131$lambda$130($onConfirm, $amountText$delegate, $fromAcc$delegate, $toAcc$delegate, $note$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, testTag, false, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1790390163, true, new Function3() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda27
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$133$lambda$132($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306416, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$133$lambda$131$lambda$130(Function6 $onConfirm, MutableState $amountText$delegate, MutableState $fromAcc$delegate, MutableState $toAcc$delegate, MutableState $note$delegate) {
        Double doubleOrNull = StringsKt.toDoubleOrNull(QuickTransferModal$lambda$125($amountText$delegate));
        double amount = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
        if (amount > 0.0d && QuickTransferModal$lambda$119($fromAcc$delegate).getId() != QuickTransferModal$lambda$122($toAcc$delegate).getId()) {
            $onConfirm.invoke(Long.valueOf(QuickTransferModal$lambda$119($fromAcc$delegate).getId()), QuickTransferModal$lambda$119($fromAcc$delegate).getName(), Long.valueOf(QuickTransferModal$lambda$122($toAcc$delegate).getId()), QuickTransferModal$lambda$122($toAcc$delegate).getName(), Double.valueOf(amount), QuickTransferModal$lambda$128($note$delegate));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$133$lambda$132(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C452@19113L49:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1790390163, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous>.<anonymous> (TransactionsScreen.kt:452)");
            }
            TextKt.Text--4IGK_g($isBn ? "স্থানান্তর করুন" : "Transfer", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$135(Function0 $onDismiss, final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C456@19297L69,456@19226L140:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-118068837, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous> (TransactionsScreen.kt:456)");
            }
            ButtonKt.OutlinedButton($onDismiss, (Modifier) null, false, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10)), (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-404140055, true, new Function3() { // from class: com.example.ui.screens.TransactionsScreenKt$$ExternalSyntheticLambda42
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TransactionsScreenKt.QuickTransferModal$lambda$135$lambda$134($isBn, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 805306368, 502);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit QuickTransferModal$lambda$135$lambda$134(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C457@19315L37:TransactionsScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-404140055, $changed, -1, "com.example.ui.screens.QuickTransferModal.<anonymous>.<anonymous> (TransactionsScreen.kt:457)");
            }
            TextKt.Text--4IGK_g($isBn ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
