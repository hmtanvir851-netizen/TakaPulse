package com.example.ui.components;

import android.content.Context;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.DownloadKt;
import androidx.compose.material.icons.filled.PictureAsPdfKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.example.model.AccountItem;
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.ui.theme.ColorKt;
import com.example.util.PdfReportFilter;
import com.example.util.PdfReportGenerator;
import com.example.util.SafeActivityLauncher;
import com.example.viewmodel.TakaPulseViewModel;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u008a\u0084\u0002²\u0006\u0010\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001aX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u008a\u008e\u0002"}, d2 = {"PdfStatementModal", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onDismiss", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "currentLang", "", "currentCurrency", "Lcom/example/model/Currency;", "userName", "userEmail", "allTransactions", "", "Lcom/example/model/TransactionItem;", "allAccounts", "Lcom/example/model/AccountItem;", "selectedPeriod", "Lcom/example/ui/components/StatementPeriod;", "selectedAccountId", "", "selectedType", "Lcom/example/model/TransactionType;", "isGenerating", "", "statusMessage", "isError", "lastGeneratedPdfFile", "Ljava/io/File;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class PdfStatementModalKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StatementPeriod.values().length];
            try {
                iArr[StatementPeriod.THIS_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[StatementPeriod.LAST_MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[StatementPeriod.LAST_30_DAYS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[StatementPeriod.LAST_90_DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[StatementPeriod.THIS_YEAR.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[StatementPeriod.ALL_TIME.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:200:0x0238. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0407 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x040e A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PdfStatementModal(final com.example.viewmodel.TakaPulseViewModel r44, final kotlin.jvm.functions.Function0<kotlin.Unit> r45, androidx.compose.runtime.Composer r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.PdfStatementModalKt.PdfStatementModal(com.example.viewmodel.TakaPulseViewModel, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final String PdfStatementModal$lambda$0(State<String> state) {
        return (String) state.getValue();
    }

    private static final Currency PdfStatementModal$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final Long PdfStatementModal$lambda$10(MutableState<Long> mutableState) {
        return (Long) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101(final boolean z, final State state, final List list, final State state2, final double d, final double d2, final double d3, final Function1 function1, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, final Context context, Function0 function0, MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, ColumnScope columnScope, Composer composer, int i) {
        Composer composer2;
        Composer composer3;
        Intrinsics.checkNotNullParameter(columnScope, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C263@11406L17761:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1301322782, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous> (PdfStatementModal.kt:263)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxHeight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.92f), Dp.constructor-impl(20.0f), Dp.constructor-impl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer);
            Updater.set-impl(composer4, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer4, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -359618853, "C270@11625L1884,339@14931L41,344@15126L14031,341@14986L14171:PdfStatementModal.kt#qonjpd");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composer);
            Updater.set-impl(composer5, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer5, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1850003321, "C275@11843L1494,304@13354L141:PdfStatementModal.kt#qonjpd");
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifier2);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composer);
            Updater.set-impl(composer6, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer6.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer6, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1969546533, "C276@11917L607,290@12545L40,291@12606L713:PdfStatementModal.kt#qonjpd");
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(ColorKt.getCoralExpense(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifier3);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composer7 = Updater.constructor-impl(composer);
            Updater.set-impl(composer7, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer7.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer7, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2079237636, "C283@12237L265:PdfStatementModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(PictureAsPdfKt.getPictureAsPdf(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), ColorKt.getCoralExpense(), composer, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier4 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifier4);
            Function0 constructor5 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composer8 = Updater.constructor-impl(composer);
            Updater.set-impl(composer8, columnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer8, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer8.getInserting() || !Intrinsics.areEqual(composer8.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composer8.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composer8.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.set-impl(composer8, materializeModifier5, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1905990141, "C294@12799L10,295@12908L11,292@12639L316,299@13171L10,300@13243L11,297@12980L317:PdfStatementModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "পিডিএফ স্টেটমেন্ট ডাউনলোড" : "Download PDF Statement", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            TextKt.Text--4IGK_g(z ? "অফিসিয়াল ব্যাংক লেজার স্টাইল রিপোর্ট" : "Official bank & wallet ledger style report", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$PdfStatementModalKt.INSTANCE.m81getLambda$2125161909$app(), composer, 196608, 30);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final String PdfStatementModal$lambda$19 = PdfStatementModal$lambda$19(mutableState);
            if (PdfStatementModal$lambda$19 == null) {
                composer.startReplaceGroup(-358193072);
                composer.endReplaceGroup();
                composer2 = composer;
            } else {
                composer.startReplaceGroup(-358193071);
                ComposerKt.sourceInformation(composer, "*317@13916L987,311@13597L1306");
                SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12.0f), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(PdfStatementModal$lambda$22(mutableState2) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-276906171, true, new Function2(PdfStatementModal$lambda$19, mutableState2) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda11
                    public final String f$0;
                    public final MutableState f$1;

                    {
                        this.f$0 = PdfStatementModal$lambda$19;
                        this.f$1 = mutableState2;
                    }

                    public final Object invoke(Object obj, Object obj2) {
                        return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$53$lambda$52(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 12582918, 120);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), composer2, 6);
            Modifier weight$default = ColumnScope.weight$default(columnScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 265602587, "CC(remember):PdfStatementModal.kt#9igjgp");
            boolean changed = composer2.changed(z);
            boolean changed2 = composer2.changed(state);
            boolean changedInstance = composer2.changedInstance(list);
            boolean changed3 = composer2.changed(state2);
            boolean changed4 = composer2.changed(d);
            boolean changed5 = composer2.changed(d2);
            boolean changed6 = composer2.changed(d3);
            boolean changed7 = composer2.changed(function1);
            boolean changedInstance2 = composer2.changedInstance(managedActivityResultLauncher);
            boolean changed8 = composer2.changed(str);
            boolean changedInstance3 = composer2.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if (((changed7 | changed | changed2 | changedInstance | changed3 | changed4 | changed5 | changed6 | changedInstance2 | changed8) || changedInstance3) || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function1(z, mutableState3, mutableState4, state, list, d, state2, d2, d3, function1, managedActivityResultLauncher, str, context, mutableState5) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda22
                    public final boolean f$0;
                    public final MutableState f$1;
                    public final ManagedActivityResultLauncher f$10;
                    public final String f$11;
                    public final Context f$12;
                    public final MutableState f$13;
                    public final MutableState f$2;
                    public final State f$3;
                    public final List f$4;
                    public final double f$5;
                    public final State f$6;
                    public final double f$7;
                    public final double f$8;
                    public final Function1 f$9;

                    {
                        this.f$0 = z;
                        this.f$1 = mutableState3;
                        this.f$2 = mutableState4;
                        this.f$3 = state;
                        this.f$4 = list;
                        this.f$5 = d;
                        this.f$6 = state2;
                        this.f$7 = d2;
                        this.f$8 = d3;
                        this.f$9 = function1;
                        this.f$10 = managedActivityResultLauncher;
                        this.f$11 = str;
                        this.f$12 = context;
                        this.f$13 = mutableState5;
                    }

                    public final Object invoke(Object obj) {
                        return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, (LazyListScope) obj);
                    }
                };
                composer3 = composer;
                composer3.updateRememberedValue(rememberedValue);
            } else {
                composer3 = composer;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            LazyDslKt.LazyColumn(weight$default, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (Function1) rememberedValue, composer3, 24576, 238);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$53$lambda$52(String str, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C318@13938L947:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-276906171, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:318)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2121066621, "C322@14122L333,328@14480L40,331@14641L10,329@14545L318:PdfStatementModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(PdfStatementModal$lambda$22(mutableState) ? WarningKt.getWarning(Icons.INSTANCE.getDefault()) : CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), PdfStatementModal$lambda$22(mutableState) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), composer, 6);
            TextKt.Text--4IGK_g(str, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), PdfStatementModal$lambda$22(mutableState) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65528);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98(final boolean z, final MutableState mutableState, final MutableState mutableState2, final State state, final List list, final double d, final State state2, final double d2, final double d3, final Function1 function1, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, final Context context, final MutableState mutableState3, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(2107657752, true, new Function3(z, mutableState) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda7
            public final boolean f$0;
            public final MutableState f$1;

            {
                this.f$0 = z;
                this.f$1 = mutableState;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65(this.f$0, this.f$1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1705726529, true, new Function3(z, mutableState2, state) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda8
            public final boolean f$0;
            public final MutableState f$1;
            public final State f$2;

            {
                this.f$0 = z;
                this.f$1 = mutableState2;
                this.f$2 = state;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74(this.f$0, this.f$1, this.f$2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1629887968, true, new Function3(z, list, d, state2, d2, d3) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda9
            public final boolean f$0;
            public final List f$1;
            public final double f$2;
            public final State f$3;
            public final double f$4;
            public final double f$5;

            {
                this.f$0 = z;
                this.f$1 = list;
                this.f$2 = d;
                this.f$3 = state2;
                this.f$4 = d2;
                this.f$5 = d3;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$83(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1554049407, true, new Function3(list, function1, managedActivityResultLauncher, str, context, z, mutableState3) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda10
            public final List f$0;
            public final Function1 f$1;
            public final ManagedActivityResultLauncher f$2;
            public final String f$3;
            public final Context f$4;
            public final boolean f$5;
            public final MutableState f$6;

            {
                this.f$0 = list;
                this.f$1 = function1;
                this.f$2 = managedActivityResultLauncher;
                this.f$3 = str;
                this.f$4 = context;
                this.f$5 = z;
                this.f$6 = mutableState3;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v37, types: [com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65(final boolean z, final MutableState mutableState, LazyItemScope lazyItemScope, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C347@15207L2534:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2107657752, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:347)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -770832942, "C350@15406L10,351@15515L11,348@15240L322,353@15587L40,354@15652L990,370@16667L40,371@16732L987:PdfStatementModal.kt#qonjpd");
            String str3 = "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh";
            TextKt.Text--4IGK_g(z ? "সময়সীমা নির্বাচন করুন (Period)" : "Select Statement Period", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            Composer composer3 = composer;
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer3, 6);
            float f = 0.0f;
            boolean z2 = true;
            Object obj = null;
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            char c = 46872;
            String str4 = "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str3);
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            String str5 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp";
            char c2 = '1';
            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, str5);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor2);
            } else {
                composer3.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer4, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer4, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            String str6 = "C101@5126L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            String str7 = "C:PdfStatementModal.kt#qonjpd";
            ComposerKt.sourceInformationMarkerStart(composer3, 953925261, "C:PdfStatementModal.kt#qonjpd");
            composer3.startReplaceGroup(-523414663);
            ComposerKt.sourceInformation(composer3, "*361@16132L27,362@16205L72,363@16343L209,359@16001L585");
            char c3 = 3;
            Iterator it = CollectionsKt.listOf(new StatementPeriod[]{StatementPeriod.THIS_MONTH, StatementPeriod.LAST_MONTH, StatementPeriod.LAST_30_DAYS}).iterator();
            while (true) {
                i2 = 54;
                str = str6;
                str2 = "CC(remember):PdfStatementModal.kt#9igjgp";
                if (!it.hasNext()) {
                    break;
                }
                final StatementPeriod statementPeriod = (StatementPeriod) it.next();
                boolean z3 = PdfStatementModal$lambda$7(mutableState) == statementPeriod ? z2 : false;
                ComposerKt.sourceInformationMarkerStart(composer3, -1374473632, "CC(remember):PdfStatementModal.kt#9igjgp");
                boolean changed = composer3.changed(statementPeriod.ordinal());
                Function0 rememberedValue = composer3.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = new Function0(statementPeriod, mutableState) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda2
                        public final StatementPeriod f$0;
                        public final MutableState f$1;

                        {
                            this.f$0 = statementPeriod;
                            this.f$1 = mutableState;
                        }

                        public final Object invoke() {
                            return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$58$lambda$57$lambda$55$lambda$54(this.f$0, this.f$1);
                        }
                    };
                    composer3.updateRememberedValue((Object) rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3 = composer;
                ChipKt.FilterChip(z3, rememberedValue, ComposableLambdaKt.rememberComposableLambda(-1887512750, z2, new Function2(z, statementPeriod) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda3
                    public final boolean f$0;
                    public final StatementPeriod f$1;

                    {
                        this.f$0 = z;
                        this.f$1 = statementPeriod;
                    }

                    public final Object invoke(Object obj2, Object obj3) {
                        return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$58$lambda$57$lambda$56(this.f$0, this.f$1, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getEmeraldPrimary(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer3, 384, 0, 3832);
                str6 = str;
                f = f;
                str3 = str3;
                str7 = str7;
                str4 = str4;
                str5 = str5;
                z2 = true;
                obj = null;
                c3 = 3;
                c = 46872;
                c2 = '1';
            }
            String str8 = str7;
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer3, 6);
            boolean z4 = true;
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, f, 1, (Object) null);
            Arrangement.Horizontal horizontal2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 693286680, str4);
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontal2, Alignment.Companion.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1323940314, str3);
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer3, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer3, fillMaxWidth$default2);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -692256719, str5);
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composer3);
            Updater.set-impl(composer5, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer5, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, -407840262, str);
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -1216348761, str8);
            composer3.startReplaceGroup(930597058);
            ComposerKt.sourceInformation(composer3, "*378@17209L27,379@17282L72,380@17420L209,376@17078L585");
            for (final StatementPeriod statementPeriod2 : CollectionsKt.listOf(new StatementPeriod[]{StatementPeriod.LAST_90_DAYS, StatementPeriod.THIS_YEAR, StatementPeriod.ALL_TIME})) {
                boolean z5 = PdfStatementModal$lambda$7(mutableState) == statementPeriod2 ? z4 : false;
                ComposerKt.sourceInformationMarkerStart(composer3, -894268855, str2);
                boolean changed2 = composer3.changed(statementPeriod2.ordinal());
                Function0 rememberedValue2 = composer3.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                    rememberedValue2 = new Function0(statementPeriod2, mutableState) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda4
                        public final StatementPeriod f$0;
                        public final MutableState f$1;

                        {
                            this.f$0 = statementPeriod2;
                            this.f$1 = mutableState;
                        }

                        public final Object invoke() {
                            return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$63$lambda$62$lambda$60$lambda$59(this.f$0, this.f$1);
                        }
                    };
                    composer3.updateRememberedValue((Object) rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3 = composer;
                ChipKt.FilterChip(z5, rememberedValue2, ComposableLambdaKt.rememberComposableLambda(986865211, z4, new Function2(z, statementPeriod2) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda5
                    public final boolean f$0;
                    public final StatementPeriod f$1;

                    {
                        this.f$0 = z;
                        this.f$1 = statementPeriod2;
                    }

                    public final Object invoke(Object obj2, Object obj3) {
                        return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61(this.f$0, this.f$1, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, i2), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getEmeraldPrimary(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer3, 384, 0, 3832);
                i2 = i2;
                str2 = str2;
                z4 = z4;
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$58$lambda$57$lambda$55$lambda$54(StatementPeriod statementPeriod, MutableState mutableState) {
        mutableState.setValue(statementPeriod);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$58$lambda$57$lambda$56(boolean z, StatementPeriod statementPeriod, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C362@16207L68:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1887512750, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:362)");
            }
            TextKt.Text--4IGK_g(z ? statementPeriod.getLabelBn() : statementPeriod.getLabelEn(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 3072, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$63$lambda$62$lambda$60$lambda$59(StatementPeriod statementPeriod, MutableState mutableState) {
        mutableState.setValue(statementPeriod);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$65$lambda$64$lambda$63$lambda$62$lambda$61(boolean z, StatementPeriod statementPeriod, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C379@17284L68:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(986865211, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:379)");
            }
            TextKt.Text--4IGK_g(z ? statementPeriod.getLabelBn() : statementPeriod.getLabelEn(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 3072, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object, com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda14] */
    /* JADX WARN: Type inference failed for: r4v12 */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74(final boolean z, final MutableState mutableState, State state, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C392@17838L1914:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1705726529, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:392)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1823984523, "C395@18031L10,396@18140L11,393@17871L316,398@18212L40,399@18277L1453:PdfStatementModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "একাউন্ট নির্বাচন (Account Filter)" : "Account Filter", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(horizontal, Alignment.Companion.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer);
            Updater.set-impl(composer3, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2141345963, "C405@18605L28,406@18675L71,407@18808L191,403@18481L548:PdfStatementModal.kt#qonjpd");
            boolean z2 = PdfStatementModal$lambda$10(mutableState) == null;
            ComposerKt.sourceInformationMarkerStart(composer, -1870188221, "CC(remember):PdfStatementModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(mutableState) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda12
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$67$lambda$66(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer4 = composer;
            ChipKt.FilterChip(z2, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-73546476, true, new Function2(z) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda13
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$68(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getBankBlue(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer4, 432, 0, 3832);
            composer4.startReplaceGroup(-1870173107);
            ComposerKt.sourceInformation(composer4, "*415@19259L30,416@19335L36,417@19437L203,413@19125L549");
            for (final AccountItem accountItem : CollectionsKt.take(PdfStatementModal$lambda$5(state), 3)) {
                Long PdfStatementModal$lambda$10 = PdfStatementModal$lambda$10(mutableState);
                boolean z3 = PdfStatementModal$lambda$10 != null && PdfStatementModal$lambda$10.longValue() == accountItem.getId();
                ComposerKt.sourceInformationMarkerStart(composer4, -1870167291, "CC(remember):PdfStatementModal.kt#9igjgp");
                boolean changed = composer4.changed(accountItem);
                Function0 rememberedValue2 = composer4.rememberedValue();
                if (changed || rememberedValue2 == Composer.Companion.getEmpty()) {
                    rememberedValue2 = new Function0(accountItem, mutableState) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda14
                        public final AccountItem f$0;
                        public final MutableState f$1;

                        {
                            this.f$0 = accountItem;
                            this.f$1 = mutableState;
                        }

                        public final Object invoke() {
                            return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$70$lambda$69(this.f$0, this.f$1);
                        }
                    };
                    composer4.updateRememberedValue((Object) rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4 = composer;
                ChipKt.FilterChip(z3, rememberedValue2, ComposableLambdaKt.rememberComposableLambda(548370738, true, new Function2(accountItem) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda15
                    public final AccountItem f$0;

                    {
                        this.f$0 = accountItem;
                    }

                    public final Object invoke(Object obj, Object obj2) {
                        return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$71(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer4, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getBankBlue(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer4, 384, 0, 3832);
            }
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$67$lambda$66(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$68(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C406@18677L67:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-73546476, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:406)");
            }
            TextKt.Text--4IGK_g(z ? "সকল একাউন্ট" : "All Accounts", (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 3072, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$70$lambda$69(AccountItem accountItem, MutableState mutableState) {
        mutableState.setValue(Long.valueOf(accountItem.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$74$lambda$73$lambda$72$lambda$71(AccountItem accountItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C416@19337L32:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(548370738, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:416)");
            }
            TextKt.Text--4IGK_g(accountItem.getName(), (Modifier) null, 0L, TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 3072, 0, 131062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$83(final boolean z, final List list, final double d, final State state, final double d2, final double d3, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C432@20039L11,431@19968L142,435@20193L4390,429@19857L4726:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1629887968, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:429)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1161635502, true, new Function3(z, list, d, state, d2, d3) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda0
                public final boolean f$0;
                public final List f$1;
                public final double f$2;
                public final State f$3;
                public final double f$4;
                public final double f$5;

                {
                    this.f$0 = z;
                    this.f$1 = list;
                    this.f$2 = d;
                    this.f$3 = state;
                    this.f$4 = d2;
                    this.f$5 = d3;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$83$lambda$82(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$83$lambda$82(final boolean z, final List list, double d, State state, double d2, double d3, ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C436@20219L4342:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1161635502, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:436)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composer2 = Updater.constructor-impl(composer);
            Updater.set-impl(composer2, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1138971544, "C437@20292L1342,458@21663L41,460@21734L2801:PdfStatementModal.kt#qonjpd");
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default);
            Function0 constructor2 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composer);
            Updater.set-impl(composer3, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1753426809, "C444@20769L10,442@20590L269,449@21084L520,446@20892L712:PdfStatementModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "স্টেটমেন্ট সামারি প্রিভিউ" : "Statement Summary Preview", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-964557479, true, new Function2(list, z) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda23
                public final List f$0;
                public final boolean f$1;

                {
                    this.f$0 = list;
                    this.f$1 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$83$lambda$82$lambda$81$lambda$76$lambda$75(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 121);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer, 6);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.Companion.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
            Function0 constructor3 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composer4 = Updater.constructor-impl(composer);
            Updater.set-impl(composer4, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer4, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1256249395, "C464@21952L780,476@22765L785,488@23583L922:PdfStatementModal.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifier2);
            Function0 constructor4 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composer5 = Updater.constructor-impl(composer);
            Updater.set-impl(composer5, columnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 784633599, "C467@22162L10,468@22247L11,465@21997L316,472@22544L10,470@22350L348:PdfStatementModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "মোট জমা (Inflow)" : "Total Inflow", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
            String symbol = PdfStatementModal$lambda$1(state).getSymbol();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            TextKt.Text--4IGK_g("+" + symbol + format, (Modifier) null, ColorKt.getMintIncome(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifier3);
            Function0 constructor5 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composer6 = Updater.constructor-impl(composer);
            Updater.set-impl(composer6, columnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composer6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composer6.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.set-impl(composer6, materializeModifier5, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2104521967, "C479@22977L10,480@23062L11,477@22810L318,484@23360L10,482@23165L351:PdfStatementModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "মোট খরচ (Outflow)" : "Total Outflow", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
            String symbol2 = PdfStatementModal$lambda$1(state).getSymbol();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.US, "%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            TextKt.Text--4IGK_g("-" + symbol2 + format2, (Modifier) null, ColorKt.getCoralExpense(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier4 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, modifier4);
            Function0 constructor6 = ComposeUiNode.Companion.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer composer7 = Updater.constructor-impl(composer);
            Updater.set-impl(composer7, columnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composer7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composer7.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            Updater.set-impl(composer7, materializeModifier6, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 392209961, "C491@23789L10,492@23874L11,489@23628L312,497@24276L10,495@24051L420:PdfStatementModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "নিট ব্যালেন্স" : "Net Balance", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
            boolean z2 = d3 >= 0.0d;
            String str = z2 ? "+" : "";
            String symbol3 = PdfStatementModal$lambda$1(state).getSymbol();
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String format3 = String.format(Locale.US, "%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(d3)}, 1));
            Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
            TextKt.Text--4IGK_g(str + symbol3 + format3, (Modifier) null, z2 ? ColorKt.getEmeraldPrimary() : ColorKt.getCoralExpense(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$83$lambda$82$lambda$81$lambda$76$lambda$75(List list, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C452@21307L10,450@21122L448:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-964557479, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:450)");
            }
            TextKt.Text--4IGK_g(list.size() + " " + (z ? "টি লেনদেন" : "items"), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8.0f), Dp.constructor-impl(4.0f)), ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 432, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0174, code lost:
    
        if (r10 == androidx.compose.runtime.Composer.Companion.getEmpty()) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x027e, code lost:
    
        if (r8 == androidx.compose.runtime.Composer.Companion.getEmpty()) goto L55;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97(java.util.List r25, final kotlin.jvm.functions.Function1 r26, final androidx.activity.compose.ManagedActivityResultLauncher r27, final java.lang.String r28, final android.content.Context r29, final boolean r30, final androidx.compose.runtime.MutableState r31, androidx.compose.foundation.lazy.LazyItemScope r32, androidx.compose.runtime.Composer r33, int r34) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97(java.util.List, kotlin.jvm.functions.Function1, androidx.activity.compose.ManagedActivityResultLauncher, java.lang.String, android.content.Context, boolean, androidx.compose.runtime.MutableState, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$86$lambda$85(Function1 function1, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str) {
        function1.invoke(new Function2(managedActivityResultLauncher, str) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda6
            public final ManagedActivityResultLauncher f$0;
            public final String f$1;

            {
                this.f$0 = managedActivityResultLauncher;
                this.f$1 = str;
            }

            public final Object invoke(Object obj, Object obj2) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$86$lambda$85$lambda$84(this.f$0, this.f$1, (Uri) obj, (File) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$86$lambda$85$lambda$84(ManagedActivityResultLauncher managedActivityResultLauncher, String str, Uri uri, File file) {
        Intrinsics.checkNotNullParameter(uri, "<unused var>");
        Intrinsics.checkNotNullParameter(file, "file");
        managedActivityResultLauncher.launch(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$87(boolean z, MutableState mutableState, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
        ComposerKt.sourceInformation(composer, "C:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1707878695, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:523)");
            }
            if (PdfStatementModal$lambda$16(mutableState)) {
                composer.startReplaceGroup(-1231561658);
                ComposerKt.sourceInformation(composer, "524@25578L99");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, composer, 438, 24);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1231383625);
                ComposerKt.sourceInformation(composer, "526@25747L102,527@25882L39,528@25954L227");
                IconKt.Icon-ww6aTOc(DownloadKt.getDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), 0L, composer, 432, 8);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
                TextKt.Text--4IGK_g(z ? "পিডিএফ ডাউনলোড করুন (Save to Device)" : "Download PDF Statement", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196608, 0, 131038);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$90$lambda$89(Function1 function1, final Context context, final boolean z) {
        function1.invoke(new Function2(context, z) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda30
            public final Context f$0;
            public final boolean f$1;

            {
                this.f$0 = context;
                this.f$1 = z;
            }

            public final Object invoke(Object obj, Object obj2) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$90$lambda$89$lambda$88(this.f$0, this.f$1, (Uri) obj, (File) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$90$lambda$89$lambda$88(Context context, boolean z, Uri uri, File file) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(file, "<unused var>");
        SafeActivityLauncher.INSTANCE.launchSafely(context, PdfReportGenerator.INSTANCE.createViewPdfIntent(context, uri), z ? "পিডিএফ ওপেন করার কোনো অ্যাপ পাওয়া যায়নি" : "No PDF viewer app found on device");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$91(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C553@27298L121,554@27448L39,555@27516L260:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(365384343, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:553)");
            }
            IconKt.Icon-ww6aTOc(VisibilityKt.getVisibility(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.getBankBlue(), composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "পিডিএফ ওপেন করে দেখুন (Preview PDF)" : "Preview / Open PDF", (Modifier) null, ColorKt.getBankBlue(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$94$lambda$93(Function1 function1, final Context context) {
        function1.invoke(new Function2(context) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda1
            public final Context f$0;

            {
                this.f$0 = context;
            }

            public final Object invoke(Object obj, Object obj2) {
                return PdfStatementModalKt.PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$94$lambda$93$lambda$92(this.f$0, (Uri) obj, (File) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$94$lambda$93$lambda$92(Context context, Uri uri, File file) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(file, "file");
        PdfReportGenerator pdfReportGenerator = PdfReportGenerator.INSTANCE;
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        SafeActivityLauncher.launchSafely$default(SafeActivityLauncher.INSTANCE, context, pdfReportGenerator.createSharePdfIntent(context, uri, name), null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$101$lambda$100$lambda$99$lambda$98$lambda$97$lambda$96$lambda$95(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C576@28738L11,576@28617L143,577@28789L39,578@28857L220:PdfStatementModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(505193408, i, -1, "com.example.ui.components.PdfStatementModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PdfStatementModal.kt:576)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "পিডিএফ ফাইল শেয়ার করুন (WhatsApp / Drive / Email)" : "Share PDF File", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$102(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        PdfStatementModal(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final TransactionType PdfStatementModal$lambda$13(MutableState<TransactionType> mutableState) {
        return (TransactionType) ((State) mutableState).getValue();
    }

    private static final boolean PdfStatementModal$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void PdfStatementModal$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String PdfStatementModal$lambda$19(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String PdfStatementModal$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean PdfStatementModal$lambda$22(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void PdfStatementModal$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final File PdfStatementModal$lambda$25(MutableState<File> mutableState) {
        return (File) ((State) mutableState).getValue();
    }

    private static final String PdfStatementModal$lambda$3(State<String> state) {
        return (String) state.getValue();
    }

    private static final List<TransactionItem> PdfStatementModal$lambda$4(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$40$lambda$39(boolean z, TakaPulseViewModel takaPulseViewModel, Context context, MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Uri uri) {
        if (uri != null && PdfStatementModal$lambda$25(mutableState) != null) {
            PdfStatementModal$lambda$17(mutableState2, true);
            mutableState3.setValue(z ? "পিডিএফ ডকুমেন্টে সংরক্ষণ করা হচ্ছে..." : "Saving PDF document...");
            File PdfStatementModal$lambda$25 = PdfStatementModal$lambda$25(mutableState);
            Intrinsics.checkNotNull(PdfStatementModal$lambda$25);
            takaPulseViewModel.savePdfToUri(context, uri, PdfStatementModal$lambda$25, new Function2(mutableState2, mutableState4, mutableState3) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda25
                public final MutableState f$0;
                public final MutableState f$1;
                public final MutableState f$2;

                {
                    this.f$0 = mutableState2;
                    this.f$1 = mutableState4;
                    this.f$2 = mutableState3;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return PdfStatementModalKt.PdfStatementModal$lambda$40$lambda$39$lambda$38(this.f$0, this.f$1, this.f$2, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$40$lambda$39$lambda$38(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        PdfStatementModal$lambda$17(mutableState, false);
        PdfStatementModal$lambda$23(mutableState2, !z);
        mutableState3.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$46$lambda$45(final boolean z, String str, Long l, Long l2, String str2, TakaPulseViewModel takaPulseViewModel, Context context, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, State state, State state2, State state3, final MutableState mutableState5, final MutableState mutableState6, final Function2 function2) {
        Intrinsics.checkNotNullParameter(function2, "onPdfReady");
        PdfStatementModal$lambda$17(mutableState, true);
        mutableState2.setValue(z ? "পিডিএফ স্টেটমেন্ট তৈরি করা হচ্ছে..." : "Generating PDF statement...");
        Long PdfStatementModal$lambda$10 = PdfStatementModal$lambda$10(mutableState3);
        TransactionType PdfStatementModal$lambda$13 = PdfStatementModal$lambda$13(mutableState4);
        String PdfStatementModal$lambda$2 = PdfStatementModal$lambda$2(state);
        if (StringsKt.isBlank(PdfStatementModal$lambda$2)) {
            PdfStatementModal$lambda$2 = "TakaPulse User";
        }
        takaPulseViewModel.generatePdfReport(context, new PdfReportFilter("TakaPulse Financial Statement", str, l, l2, PdfStatementModal$lambda$10, str2, PdfStatementModal$lambda$13, PdfStatementModal$lambda$2, PdfStatementModal$lambda$3(state2), PdfStatementModal$lambda$1(state3).getCode(), PdfStatementModal$lambda$1(state3).getSymbol()), new Function1(mutableState, z, function2, mutableState5, mutableState6, mutableState2) { // from class: com.example.ui.components.PdfStatementModalKt$$ExternalSyntheticLambda24
            public final MutableState f$0;
            public final boolean f$1;
            public final Function2 f$2;
            public final MutableState f$3;
            public final MutableState f$4;
            public final MutableState f$5;

            {
                this.f$0 = mutableState;
                this.f$1 = z;
                this.f$2 = function2;
                this.f$3 = mutableState5;
                this.f$4 = mutableState6;
                this.f$5 = mutableState2;
            }

            public final Object invoke(Object obj) {
                return PdfStatementModalKt.PdfStatementModal$lambda$46$lambda$45$lambda$44(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Result) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PdfStatementModal$lambda$46$lambda$45$lambda$44(MutableState mutableState, boolean z, Function2 function2, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Result result) {
        PdfStatementModal$lambda$17(mutableState, false);
        Object obj = result.unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            Pair pair = (Pair) obj;
            Uri uri = (Uri) pair.component1();
            File file = (File) pair.component2();
            mutableState2.setValue(file);
            PdfStatementModal$lambda$23(mutableState3, false);
            mutableState4.setValue(z ? "পিডিএফ স্টেটমেন্ট প্রস্তুত!" : "PDF Statement is ready!");
            function2.invoke(uri, file);
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            PdfStatementModal$lambda$23(mutableState3, true);
            mutableState4.setValue((z ? "পিডিএফ তৈরি ব্যর্থ: " : "PDF generation failed: ") + th.getLocalizedMessage());
        }
        return Unit.INSTANCE;
    }

    private static final List<AccountItem> PdfStatementModal$lambda$5(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    private static final StatementPeriod PdfStatementModal$lambda$7(MutableState<StatementPeriod> mutableState) {
        return (StatementPeriod) ((State) mutableState).getValue();
    }
}
