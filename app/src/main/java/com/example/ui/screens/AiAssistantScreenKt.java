package com.example.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import com.example.model.AccountItem;
import com.example.model.AiParsedTransaction;
import com.example.model.Currency;
import com.example.ui.theme.ColorKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AiAssistantScreen.kt */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"AiAssistantScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "(Lcom/example/viewmodel/TakaPulseViewModel;Landroidx/compose/runtime/Composer;I)V", "app", "currency", "Lcom/example/model/Currency;", "isAiProcessing", "", "parsedTx", "Lcom/example/model/AiParsedTransaction;", "accounts", "", "Lcom/example/model/AccountItem;", "currentLang", "", "inputText"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class AiAssistantScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$42(TakaPulseViewModel takaPulseViewModel, int i, Composer composer, int i2) {
        AiAssistantScreen(takaPulseViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AiAssistantScreen(final TakaPulseViewModel viewModel, Composer $composer, final int $changed) {
        State isAiProcessing$delegate;
        int $dirty;
        Object obj;
        MutableState inputText$delegate;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer $composer2 = $composer.startRestartGroup(1565172282);
        ComposerKt.sourceInformation($composer2, "C(AiAssistantScreen)32@1354L29,33@1435L29,34@1515L29,35@1584L29,36@1667L29,39@1754L31,40@1805L382,51@2220L1286,81@3558L8571,50@2193L9936:AiAssistantScreen.kt#2thlc2");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1565172282, $dirty2, -1, "com.example.ui.screens.AiAssistantScreen (AiAssistantScreen.kt:31)");
            }
            final State currency$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentCurrency(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State isAiProcessing$delegate2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.isAiProcessing(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State parsedTx$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getParsedAiTransaction(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final State accounts$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getAccounts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            State currentLang$delegate = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, $composer2, 0, 7);
            final boolean isBn = Intrinsics.areEqual(AiAssistantScreen$lambda$4(currentLang$delegate), "bn");
            ComposerKt.sourceInformationMarkerStart($composer2, 892027129, "CC(remember):AiAssistantScreen.kt#9igjgp");
            Object rememberedValue = $composer2.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                isAiProcessing$delegate = isAiProcessing$delegate2;
                $dirty = $dirty2;
                obj = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(obj);
            } else {
                isAiProcessing$delegate = isAiProcessing$delegate2;
                $dirty = $dirty2;
                obj = rememberedValue;
            }
            MutableState inputText$delegate2 = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerStart($composer2, 892029112, "CC(remember):AiAssistantScreen.kt#9igjgp");
            Object rememberedValue2 = $composer2.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                Pair[] pairArr = new Pair[1];
                if (isBn) {
                    inputText$delegate = inputText$delegate2;
                    obj3 = "হ্যালো! আমি TakaPulse এআই সহকারী। যেকোনো খরচ লিখে দিন (যেমন: 'রিকশা ভাড়া ৫০ টাকা') বা আর্থিক পরামর্শ চান।";
                } else {
                    inputText$delegate = inputText$delegate2;
                    obj3 = "Hello! I am your TakaPulse AI Assistant. Type your expense (e.g. 'Lunch 250 tk') or ask for money management tips.";
                }
                pairArr[0] = new Pair(false, obj3);
                obj2 = SnapshotStateKt.mutableStateListOf(pairArr);
                $composer2.updateRememberedValue(obj2);
            } else {
                inputText$delegate = inputText$delegate2;
                obj2 = rememberedValue2;
            }
            final SnapshotStateList messages = (SnapshotStateList) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final State isAiProcessing$delegate3 = isAiProcessing$delegate;
            final MutableState inputText$delegate3 = inputText$delegate;
            ScaffoldKt.Scaffold-TvnljyQ((Modifier) null, ComposableLambdaKt.rememberComposableLambda(1451808246, true, new Function2() { // from class: com.example.ui.screens.AiAssistantScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj4, Object obj5) {
                    return AiAssistantScreenKt.AiAssistantScreen$lambda$12(isBn, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, 0, ColorKt.getSoftGrayBackground(), 0L, (WindowInsets) null, ComposableLambdaKt.rememberComposableLambda(-629054325, true, new Function3() { // from class: com.example.ui.screens.AiAssistantScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return AiAssistantScreenKt.AiAssistantScreen$lambda$41(isAiProcessing$delegate3, isBn, inputText$delegate3, parsedTx$delegate, accounts$delegate, viewModel, currency$delegate, messages, (PaddingValues) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), $composer2, 806879280, 445);
            $composer2 = $composer2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AiAssistantScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj4, Object obj5) {
                    return AiAssistantScreenKt.AiAssistantScreen$lambda$42(viewModel, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final Currency AiAssistantScreen$lambda$0(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final boolean AiAssistantScreen$lambda$1(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final AiParsedTransaction AiAssistantScreen$lambda$2(State<AiParsedTransaction> state) {
        return (AiParsedTransaction) state.getValue();
    }

    private static final List<AccountItem> AiAssistantScreen$lambda$3(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    private static final String AiAssistantScreen$lambda$4(State<String> state) {
        return (String) state.getValue();
    }

    private static final String AiAssistantScreen$lambda$6(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$12(final boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C53@2269L1116,77@3430L52,52@2234L1262:AiAssistantScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1451808246, $changed, -1, "com.example.ui.screens.AiAssistantScreen.<anonymous> (AiAssistantScreen.kt:52)");
            }
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(1823010746, true, new Function2() { // from class: com.example.ui.screens.AiAssistantScreenKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj, Object obj2) {
                    return AiAssistantScreenKt.AiAssistantScreen$lambda$12$lambda$11($isBn, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer, 54), (Modifier) null, (Function2) null, (Function3) null, 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(ColorKt.getSoftGrayBackground(), 0L, 0L, 0L, 0L, $composer, (TopAppBarDefaults.$stable << 15) | 6, 30), (TopAppBarScrollBehavior) null, $composer, 6, 190);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiAssistantScreen$lambda$12$lambda$11(boolean r58, androidx.compose.runtime.Composer r59, int r60) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiAssistantScreenKt.AiAssistantScreen$lambda$12$lambda$11(boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03b4 A[EDGE_INSN: B:57:0x03b4->B:58:0x03b4 BREAK  A[LOOP:0: B:45:0x02f4->B:53:0x0346], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x05aa  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x07a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x05f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiAssistantScreen$lambda$41(final androidx.compose.runtime.State r173, boolean r174, final androidx.compose.runtime.MutableState r175, androidx.compose.runtime.State r176, final androidx.compose.runtime.State r177, com.example.viewmodel.TakaPulseViewModel r178, final androidx.compose.runtime.State r179, final androidx.compose.runtime.snapshots.SnapshotStateList r180, androidx.compose.foundation.layout.PaddingValues r181, androidx.compose.runtime.Composer r182, int r183) {
        /*
            Method dump skipped, instructions count: 2108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiAssistantScreenKt.AiAssistantScreen$lambda$41(androidx.compose.runtime.State, boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.runtime.State, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.State, androidx.compose.runtime.snapshots.SnapshotStateList, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$17$lambda$16$lambda$14$lambda$13(String $prompt, MutableState $inputText$delegate) {
        $inputText$delegate.setValue($prompt);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$17$lambda$16$lambda$15(String $prompt, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C108@4686L263:AiAssistantScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(710189306, $changed, -1, "com.example.ui.screens.AiAssistantScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:108)");
            }
            TextKt.Text--4IGK_g($prompt, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(12), Dp.constructor-impl(6)), ColorKt.getSlateSubText(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3504, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AiAssistantScreen$lambda$41$lambda$40$lambda$27$lambda$26(final com.example.model.AiParsedTransaction r88, final androidx.compose.runtime.State r89, final com.example.viewmodel.TakaPulseViewModel r90, final boolean r91, androidx.compose.runtime.State r92, androidx.compose.foundation.layout.ColumnScope r93, androidx.compose.runtime.Composer r94, int r95) {
        /*
            Method dump skipped, instructions count: 1195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiAssistantScreenKt.AiAssistantScreen$lambda$41$lambda$40$lambda$27$lambda$26(com.example.model.AiParsedTransaction, androidx.compose.runtime.State, com.example.viewmodel.TakaPulseViewModel, boolean, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25$lambda$20$lambda$19$lambda$18(TakaPulseViewModel $viewModel) {
        $viewModel.clearAiParsedTransaction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25$lambda$23$lambda$22(TakaPulseViewModel $viewModel, AiParsedTransaction $parsed, State $accounts$delegate) {
        String str;
        AccountItem acc = (AccountItem) CollectionsKt.firstOrNull(AiAssistantScreen$lambda$3($accounts$delegate));
        long id = acc != null ? acc.getId() : 1L;
        if (acc == null || (str = acc.getName()) == null) {
            str = "Cash";
        }
        String str2 = str;
        String categoryName = $parsed.getCategoryName();
        if (StringsKt.isBlank(categoryName)) {
            categoryName = "General";
        }
        $viewModel.confirmAiParsedTransaction($parsed, id, str2, 1L, categoryName);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$27$lambda$26$lambda$25$lambda$24(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C170@7825L85,171@7939L39,172@8007L59:AiAssistantScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-354555399, $changed, -1, "com.example.ui.screens.AiAssistantScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:170)");
            }
            IconKt.Icon-ww6aTOc(CheckKt.getCheck(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            TextKt.Text--4IGK_g($isBn ? "লেনদেন নিশ্চিত করুন" : "Confirm & Save", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32(SnapshotStateList $messages, State $isAiProcessing$delegate, final boolean $isBn, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        final List list = (List) $messages;
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.AiAssistantScreenKt$AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m5invoke((Pair<? extends Boolean, ? extends String>) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m5invoke(Pair<? extends Boolean, ? extends String> pair) {
                return null;
            }
        };
        $this$LazyColumn.items(list.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.example.ui.screens.AiAssistantScreenKt$AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32$$inlined$items$default$3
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
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AiAssistantScreenKt$AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Removed duplicated region for block: B:40:0x01a1  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x0216  */
            /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:46:0x01a6  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke(androidx.compose.foundation.lazy.LazyItemScope r48, int r49, androidx.compose.runtime.Composer r50, int r51) {
                /*
                    Method dump skipped, instructions count: 538
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.AiAssistantScreenKt$AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32$$inlined$items$default$4.invoke(androidx.compose.foundation.lazy.LazyItemScope, int, androidx.compose.runtime.Composer, int):void");
            }
        }));
        if (AiAssistantScreen$lambda$1($isAiProcessing$delegate)) {
            LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(723295984, true, new Function3() { // from class: com.example.ui.screens.AiAssistantScreenKt$$ExternalSyntheticLambda11
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AiAssistantScreenKt.AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31($isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$33$lambda$32$lambda$31(boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C207@9468L674:AiAssistantScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(723295984, $changed, -1, "com.example.ui.screens.AiAssistantScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:207)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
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
            Updater.set-impl(composer, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i3 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -1345583367, "C208@9550L234,213@9813L39,214@9881L235:AiAssistantScreen.kt#2thlc2");
            ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), ColorKt.getTakaPulseRoyalPurple(), Dp.constructor-impl(2), 0L, 0, $composer, 438, 24);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g($isBn ? "এআই চিন্তা করছে..." : "AI is analyzing...", (Modifier) null, ColorKt.getSlateSubText(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3456, 0, 131058);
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
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$39$lambda$35$lambda$34(MutableState $inputText$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $inputText$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$39$lambda$36(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C234@10623L84:AiAssistantScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1122475605, $changed, -1, "com.example.ui.screens.AiAssistantScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AiAssistantScreen.kt:234)");
            }
            TextKt.Text--4IGK_g($isBn ? "খরচ লিখুন বা প্রশ্ন করুন..." : "Type transaction or ask tips...", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AiAssistantScreen$lambda$41$lambda$40$lambda$39$lambda$38$lambda$37(SnapshotStateList $messages, TakaPulseViewModel $viewModel, MutableState $inputText$delegate) {
        String text = StringsKt.trim(AiAssistantScreen$lambda$6($inputText$delegate)).toString();
        if (!StringsKt.isBlank(text)) {
            $messages.add(new Pair(true, text));
            $inputText$delegate.setValue("");
            $viewModel.parseAiInput(text);
        }
        return Unit.INSTANCE;
    }
}
