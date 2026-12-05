package com.example.ui.components;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.FileDownloadKt;
import androidx.compose.material.icons.filled.FileUploadKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.SaveAltKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.CheckboxColors;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.FilterChipDefaults;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabPosition;
import androidx.compose.material3.TabRowDefaults;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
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
import androidx.compose.ui.semantics.Role;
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
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.ui.theme.ColorKt;
import com.example.util.CsvImportPreview;
import com.example.util.SafeActivityLauncher;
import com.example.viewmodel.TakaPulseViewModel;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\u0010\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u008a\u0084\u0002²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\tX\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\f\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u008a\u008e\u0002²\u0006\f\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"CsvImportExportModal", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onDismiss", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "currentLang", "", "currentCurrency", "Lcom/example/model/Currency;", "allTransactions", "", "Lcom/example/model/TransactionItem;", "allAccounts", "Lcom/example/model/AccountItem;", "selectedTab", "", "isProcessing", "", "statusMessage", "isError", "exportAccountFilter", "", "exportTypeFilter", "Lcom/example/model/TransactionType;", "importPreview", "Lcom/example/util/CsvImportPreview;", "updateBalancesOnImport"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class CsvImportExportModalKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0261 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025c A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void CsvImportExportModal(final com.example.viewmodel.TakaPulseViewModel r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.Composer r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1074
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CsvImportExportModalKt.CsvImportExportModal(com.example.viewmodel.TakaPulseViewModel, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final String CsvImportExportModal$lambda$0(State<String> state) {
        return (String) state.getValue();
    }

    private static final Currency CsvImportExportModal$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final String CsvImportExportModal$lambda$11(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124(final boolean z, final List list, final State state, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, final TakaPulseViewModel takaPulseViewModel, final Context context, final ManagedActivityResultLauncher managedActivityResultLauncher2, final State state2, Function0 function0, final MutableIntState mutableIntState, final MutableState mutableState, MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, final MutableState mutableState6, final MutableState mutableState7, ColumnScope columnScope, Composer composer, int i) {
        final MutableState mutableState8;
        Intrinsics.checkNotNullParameter(columnScope, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C178@8107L30693:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2044091854, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous> (CsvImportExportModal.kt:178)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1005681941, "C185@8326L1879,224@10219L41,229@10415L11,233@10616L278,240@10909L1987,227@10312L2584,311@14318L41:CsvImportExportModal.kt#qonjpd");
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
            ComposerKt.sourceInformationMarkerStart(composer, 647795456, "C190@8544L1489,219@10050L141:CsvImportExportModal.kt#qonjpd");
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
            ComposerKt.sourceInformationMarkerStart(composer, -258528098, "C191@8618L610,205@9249L40,206@9310L705:CsvImportExportModal.kt#qonjpd");
            Modifier modifier3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(42.0f)), RoundedCornerShapeKt.getCircleShape()), Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.15f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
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
            Composer composer5 = Updater.constructor-impl(composer);
            Updater.set-impl(composer5, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2096743855, "C198@8940L266:CsvImportExportModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(DescriptionKt.getDescription(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), ColorKt.getEmeraldPrimary(), composer, 3504, 0);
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
            Composer composer6 = Updater.constructor-impl(composer);
            Updater.set-impl(composer6, columnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composer6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composer6.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.set-impl(composer6, materializeModifier5, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 521288863, "C209@9498L10,210@9607L11,207@9343L311,214@9867L10,215@9939L11,212@9679L314:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "CSV ইমপোর্ট ও এক্সপোর্ট" : "CSV Import & Export", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            TextKt.Text--4IGK_g(z ? "এক্সেল ও শিট ফ্রেন্ডলি ডাটা মাইগ্রেশন" : "Excel & Sheets friendly data migration", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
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
            IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$CsvImportExportModalKt.INSTANCE.getLambda$199844215$app(), composer, 196608, 30);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composer, 6);
            TabRowKt.TabRow-pAZo6Ak(CsvImportExportModal$lambda$5(mutableIntState), SizeKt.fillMaxWidth$default(ClipKt.clip(Modifier.Companion, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f))), 0.0f, 1, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, ComposableLambdaKt.rememberComposableLambda(75214848, true, new Function3(mutableIntState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda47
                public final MutableIntState f$0;

                {
                    this.f$0 = mutableIntState;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$42(this.f$0, (List) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(2044149248, true, new Function2(mutableIntState, mutableState, z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda48
                public final MutableIntState f$0;
                public final MutableState f$1;
                public final boolean f$2;

                {
                    this.f$0 = mutableIntState;
                    this.f$1 = mutableState;
                    this.f$2 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$51(this.f$0, this.f$1, this.f$2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1597440, 40);
            Composer composer7 = composer;
            final String CsvImportExportModal$lambda$11 = CsvImportExportModal$lambda$11(mutableState);
            if (CsvImportExportModal$lambda$11 == null) {
                composer7.startReplaceGroup(-1001992540);
                composer7.endReplaceGroup();
                mutableState8 = mutableState2;
            } else {
                composer7.startReplaceGroup(-1001992539);
                ComposerKt.sourceInformation(composer7, "*289@13303L987,283@12984L1306");
                mutableState8 = mutableState2;
                SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12.0f), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(CsvImportExportModal$lambda$14(mutableState2) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1145150735, true, new Function2(CsvImportExportModal$lambda$11, mutableState8) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda49
                    public final String f$0;
                    public final MutableState f$1;

                    {
                        this.f$0 = CsvImportExportModal$lambda$11;
                        this.f$1 = mutableState8;
                    }

                    public final Object invoke(Object obj, Object obj2) {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$54$lambda$53(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer7, 54), composer, 12582918, 120);
                composer7 = composer;
                Unit unit = Unit.INSTANCE;
                composer7.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer7, 6);
            if (CsvImportExportModal$lambda$5(mutableIntState) == 0) {
                composer7.startReplaceGroup(-1000276472);
                ComposerKt.sourceInformation(composer7, "318@14632L10375,315@14480L10527");
                Modifier weight$default = ColumnScope.weight$default(columnScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                ComposerKt.sourceInformationMarkerStart(composer7, 1076119007, "CC(remember):CsvImportExportModal.kt#9igjgp");
                boolean changed = composer7.changed(z);
                boolean changedInstance = composer7.changedInstance(list);
                boolean changed2 = composer7.changed(state);
                boolean changedInstance2 = composer7.changedInstance(managedActivityResultLauncher);
                boolean changed3 = composer7.changed(str);
                boolean changedInstance3 = composer7.changedInstance(takaPulseViewModel);
                boolean changedInstance4 = composer7.changedInstance(context);
                Object rememberedValue = composer7.rememberedValue();
                if ((changed | changedInstance | changed2 | changedInstance2 | changed3 | changedInstance3 | changedInstance4) || rememberedValue == Composer.Companion.getEmpty()) {
                    rememberedValue = new Function1(z, list, mutableState3, state, mutableState4, managedActivityResultLauncher, str, takaPulseViewModel, context, mutableState5) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda1
                        public final boolean f$0;
                        public final List f$1;
                        public final MutableState f$2;
                        public final State f$3;
                        public final MutableState f$4;
                        public final ManagedActivityResultLauncher f$5;
                        public final String f$6;
                        public final TakaPulseViewModel f$7;
                        public final Context f$8;
                        public final MutableState f$9;

                        {
                            this.f$0 = z;
                            this.f$1 = list;
                            this.f$2 = mutableState3;
                            this.f$3 = state;
                            this.f$4 = mutableState4;
                            this.f$5 = managedActivityResultLauncher;
                            this.f$6 = str;
                            this.f$7 = takaPulseViewModel;
                            this.f$8 = context;
                            this.f$9 = mutableState5;
                        }

                        public final Object invoke(Object obj) {
                            return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, (LazyListScope) obj);
                        }
                    };
                    composer7.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                LazyDslKt.LazyColumn(weight$default, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (Function1) rememberedValue, composer7, 24576, 238);
                composer7.endReplaceGroup();
            } else {
                composer7.startReplaceGroup(-989632281);
                ComposerKt.sourceInformation(composer7, "496@25264L13512,493@25112L13664");
                Modifier weight$default2 = ColumnScope.weight$default(columnScope2, Modifier.Companion, 1.0f, false, 2, (Object) null);
                Arrangement.Vertical vertical2 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(14.0f));
                ComposerKt.sourceInformationMarkerStart(composer7, 1076462368, "CC(remember):CsvImportExportModal.kt#9igjgp");
                boolean changed4 = composer7.changed(z);
                boolean changedInstance5 = composer7.changedInstance(managedActivityResultLauncher2);
                boolean changed5 = composer7.changed(state2);
                boolean changedInstance6 = composer7.changedInstance(takaPulseViewModel);
                Object rememberedValue2 = composer7.rememberedValue();
                if ((changed4 | changedInstance5 | changed5 | changedInstance6) || rememberedValue2 == Composer.Companion.getEmpty()) {
                    final MutableState mutableState9 = mutableState8;
                    Function1 function1 = new Function1(z, managedActivityResultLauncher2, mutableState5, mutableState6, state2, mutableState7, takaPulseViewModel, mutableState, mutableState9) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda2
                        public final boolean f$0;
                        public final ManagedActivityResultLauncher f$1;
                        public final MutableState f$2;
                        public final MutableState f$3;
                        public final State f$4;
                        public final MutableState f$5;
                        public final TakaPulseViewModel f$6;
                        public final MutableState f$7;
                        public final MutableState f$8;

                        {
                            this.f$0 = z;
                            this.f$1 = managedActivityResultLauncher2;
                            this.f$2 = mutableState5;
                            this.f$3 = mutableState6;
                            this.f$4 = state2;
                            this.f$5 = mutableState7;
                            this.f$6 = takaPulseViewModel;
                            this.f$7 = mutableState;
                            this.f$8 = mutableState9;
                        }

                        public final Object invoke(Object obj) {
                            return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (LazyListScope) obj);
                        }
                    };
                    composer7.updateRememberedValue(function1);
                    rememberedValue2 = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                LazyDslKt.LazyColumn(weight$default2, (LazyListState) null, (PaddingValues) null, false, vertical2, (Alignment.Horizontal) null, (FlingBehavior) null, false, (Function1) rememberedValue2, composer7, 24576, 238);
                composer.endReplaceGroup();
            }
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121(final boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, final MutableState mutableState, final MutableState mutableState2, final State state, final MutableState mutableState3, final TakaPulseViewModel takaPulseViewModel, final MutableState mutableState4, final MutableState mutableState5, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1076876192, true, new Function3(z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda29
            public final boolean f$0;

            {
                this.f$0 = z;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$95(this.f$0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(174601417, true, new Function3(managedActivityResultLauncher, mutableState, z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda30
            public final ManagedActivityResultLauncher f$0;
            public final MutableState f$1;
            public final boolean f$2;

            {
                this.f$0 = managedActivityResultLauncher;
                this.f$1 = mutableState;
                this.f$2 = z;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$99(this.f$0, this.f$1, this.f$2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        final CsvImportPreview CsvImportExportModal$lambda$25 = CsvImportExportModal$lambda$25(mutableState2);
        if (CsvImportExportModal$lambda$25 != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1421993068, true, new Function3(z, CsvImportExportModal$lambda$25, state) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda31
                public final boolean f$0;
                public final CsvImportPreview f$1;
                public final State f$2;

                {
                    this.f$0 = z;
                    this.f$1 = CsvImportExportModal$lambda$25;
                    this.f$2 = state;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$107(this.f$0, this.f$1, this.f$2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1267706379, true, new Function3(mutableState3, z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda32
                public final MutableState f$0;
                public final boolean f$1;

                {
                    this.f$0 = mutableState3;
                    this.f$1 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$114(this.f$0, this.f$1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1444908852, true, new Function3(CsvImportExportModal$lambda$25, z, takaPulseViewModel, mutableState, mutableState4, mutableState3, mutableState5, mutableState2) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda34
                public final CsvImportPreview f$0;
                public final boolean f$1;
                public final TakaPulseViewModel f$2;
                public final MutableState f$3;
                public final MutableState f$4;
                public final MutableState f$5;
                public final MutableState f$6;
                public final MutableState f$7;

                {
                    this.f$0 = CsvImportExportModal$lambda$25;
                    this.f$1 = z;
                    this.f$2 = takaPulseViewModel;
                    this.f$3 = mutableState;
                    this.f$4 = mutableState4;
                    this.f$5 = mutableState3;
                    this.f$6 = mutableState5;
                    this.f$7 = mutableState2;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$107(final boolean z, final CsvImportPreview csvImportPreview, final State state, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C557@28963L133,561@29195L5417,555@28836L5776:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1421993068, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:555)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1121490438, true, new Function3(z, csvImportPreview, state) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda42
                public final boolean f$0;
                public final CsvImportPreview f$1;
                public final State f$2;

                {
                    this.f$0 = z;
                    this.f$1 = csvImportPreview;
                    this.f$2 = state;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$107$lambda$106(this.f$0, this.f$1, this.f$2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$107$lambda$106(boolean z, CsvImportPreview csvImportPreview, State state, ColumnScope columnScope, Composer composer, int i) {
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C562@29229L5353:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1121490438, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:562)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1125916945, "C565@29497L10,563@29310L345,568@29692L41,570@29771L2848,611@32657L41,612@32735L50,613@32822L41,615@32901L1167,631@34106L40,634@34398L10,635@34482L11,632@34183L365:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "CSV ফাইল যাচাইয়ের ফলাফল" : "CSV File Validation Preview", (Modifier) null, ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.Companion.getTop(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 535295587, "C574@30021L737,585@30799L796,597@31636L945:CsvImportExportModal.kt#qonjpd");
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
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
            Composer composer4 = Updater.constructor-impl(composer);
            Updater.set-impl(composer4, columnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer4, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -15324565, "C577@30247L10,578@30339L11,575@30074L339,582@30613L10,580@30458L258:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "মোট সারি:" : "Total Rows:", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
            TextKt.Text--4IGK_g(String.valueOf(csvImportPreview.getTotalRows()), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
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
            Composer composer5 = Updater.constructor-impl(composer);
            Updater.set-impl(composer5, columnMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1387174919, "C588@31027L10,586@30852L313,593@31378L10,591@31210L343:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "বৈধ লেনদেন:" : "Valid Txns:", (Modifier) null, ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 384, 0, 65530);
            TextKt.Text--4IGK_g(String.valueOf(csvImportPreview.getValidTransactions().size()), (Modifier) null, ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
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
            Composer composer6 = Updater.constructor-impl(composer);
            Updater.set-impl(composer6, columnMeasurePolicy4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composer6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composer6.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.set-impl(composer6, materializeModifier5, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1203161949, "C600@31866L10,598@31689L395,605@32291L10,603@32129L410:CsvImportExportModal.kt#qonjpd");
            String str = z ? "ত্রুটিযুক্ত সারি:" : "Errors:";
            TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall();
            if (csvImportPreview.getInvalidRowsCount() > 0) {
                composer.startReplaceGroup(-177350598);
                composer.endReplaceGroup();
                j = ColorKt.getCoralExpense();
            } else {
                composer.startReplaceGroup(-177349186);
                ComposerKt.sourceInformation(composer, "601@32010L11");
                j = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                composer.endReplaceGroup();
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, bodySmall, composer, 0, 0, 65530);
            int invalidRowsCount = csvImportPreview.getInvalidRowsCount();
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
            if (csvImportPreview.getInvalidRowsCount() > 0) {
                composer.startReplaceGroup(-177335814);
                composer.endReplaceGroup();
                j2 = ColorKt.getCoralExpense();
            } else {
                composer.startReplaceGroup(-177334409);
                ComposerKt.sourceInformation(composer, "606@32472L11");
                j2 = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU();
                composer.endReplaceGroup();
            }
            TextKt.Text--4IGK_g(String.valueOf(invalidRowsCount), (Modifier) null, j2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, composer, 0, 0, 65530);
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
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer, 6);
            DividerKt.Divider-9IZ8Weo((Modifier) null, 0.0f, Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), composer, 384, 3);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer, 6);
            Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, Alignment.Companion.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer, fillMaxWidth$default2);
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
            Updater.set-impl(composer7, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                composer7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                composer7.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
            }
            Updater.set-impl(composer7, materializeModifier6, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1934495869, "C621@33406L10,619@33151L416,626@33867L10,624@33608L422:CsvImportExportModal.kt#qonjpd");
            String str2 = z ? "মোট আয়: " : "Total Income: ";
            String symbol = CsvImportExportModal$lambda$1(state).getSymbol();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(csvImportPreview.getTotalIncome())}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            TextKt.Text--4IGK_g(str2 + "+" + symbol + format, (Modifier) null, ColorKt.getMintIncome(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            String str3 = z ? "মোট ব্যয়: " : "Total Expense: ";
            String symbol2 = CsvImportExportModal$lambda$1(state).getSymbol();
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String format2 = String.format(Locale.US, "%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(csvImportPreview.getTotalExpense())}, 1));
            Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
            TextKt.Text--4IGK_g(str3 + "-" + symbol2 + format2, (Modifier) null, ColorKt.getCoralExpense(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g((z ? "শনাক্তকৃত একাউন্ট: " : "Accounts: ") + CollectionsKt.joinToString$default(csvImportPreview.getUniqueAccounts(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$114(final MutableState mutableState, boolean z, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C647@34975L52,648@35090L11,643@34750L1733:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1267706379, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:643)");
            }
            Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)));
            ComposerKt.sourceInformationMarkerStart(composer, -1504873633, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda45
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$114$lambda$109$lambda$108(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifier = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClickableKt.clickable-XHw0xAI$default(clip, false, (String) null, (Role) null, (Function0) rememberedValue, 7, (Object) null), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null), Dp.constructor-impl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -906827372, "C654@35467L31,652@35333L199,656@35565L39,657@35637L816:CsvImportExportModal.kt#qonjpd");
            boolean CsvImportExportModal$lambda$28 = CsvImportExportModal$lambda$28(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1137627954, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = new Function1(mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda46
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke(Object obj) {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$114$lambda$113$lambda$111$lambda$110(this.f$0, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CheckboxKt.Checkbox(CsvImportExportModal$lambda$28, (Function1) rememberedValue2, (Modifier) null, false, (CheckboxColors) null, (MutableInteractionSource) null, composer, 48, 60);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifier2);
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
            Updater.set-impl(composer3, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1481163901, "C660@35871L10,658@35682L283,664@36269L10,665@36353L11,662@36002L417:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "একাউন্ট ব্যালেন্স সমন্বয় করুন" : "Adjust Account Balances", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g(z ? "ইমপোর্ট করা লেনদেনের উপর ভিত্তি করে একাউন্টের ব্যালেন্স আপডেট হবে" : "Account balances will be updated with imported inflows & outflows", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$114$lambda$109$lambda$108(MutableState mutableState) {
        CsvImportExportModal$lambda$29(mutableState, !CsvImportExportModal$lambda$28(mutableState));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$114$lambda$113$lambda$111$lambda$110(MutableState mutableState, boolean z) {
        CsvImportExportModal$lambda$29(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119(final CsvImportPreview csvImportPreview, final boolean z, final TakaPulseViewModel takaPulseViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, LazyItemScope lazyItemScope, Composer composer, int i) {
        boolean z2;
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C691@37785L45,674@36674L731,692@37861L849,673@36624L2086:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1444908852, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:673)");
            }
            boolean z3 = (CsvImportExportModal$lambda$8(mutableState) || csvImportPreview.getValidTransactions().isEmpty()) ? false : true;
            Modifier modifier = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(52.0f));
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(14.0f));
            ButtonColors buttonColors = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getEmeraldPrimary(), 0L, 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 6, 14);
            ComposerKt.sourceInformationMarkerStart(composer, -1282966873, "CC(remember):CsvImportExportModal.kt#9igjgp");
            boolean changed = composer.changed(z);
            boolean changedInstance = composer.changedInstance(takaPulseViewModel);
            boolean changedInstance2 = composer.changedInstance(csvImportPreview);
            Object rememberedValue = composer.rememberedValue();
            if (((changed | changedInstance) || changedInstance2) || rememberedValue == Composer.Companion.getEmpty()) {
                z2 = true;
                Function0 function0 = new Function0(z, takaPulseViewModel, csvImportPreview, mutableState, mutableState2, mutableState3, mutableState4, mutableState5) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda3
                    public final boolean f$0;
                    public final TakaPulseViewModel f$1;
                    public final CsvImportPreview f$2;
                    public final MutableState f$3;
                    public final MutableState f$4;
                    public final MutableState f$5;
                    public final MutableState f$6;
                    public final MutableState f$7;

                    {
                        this.f$0 = z;
                        this.f$1 = takaPulseViewModel;
                        this.f$2 = csvImportPreview;
                        this.f$3 = mutableState;
                        this.f$4 = mutableState2;
                        this.f$5 = mutableState3;
                        this.f$6 = mutableState4;
                        this.f$7 = mutableState5;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$117$lambda$116(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            } else {
                z2 = true;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) rememberedValue, modifier, z3, shape, buttonColors, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1672624964, z2, new Function3(z, csvImportPreview, mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda4
                public final boolean f$0;
                public final CsvImportPreview f$1;
                public final MutableState f$2;

                {
                    this.f$0 = z;
                    this.f$1 = csvImportPreview;
                    this.f$2 = mutableState;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$118(this.f$0, this.f$1, this.f$2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 480);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$117$lambda$116(boolean z, TakaPulseViewModel takaPulseViewModel, CsvImportPreview csvImportPreview, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5) {
        CsvImportExportModal$lambda$9(mutableState, true);
        mutableState2.setValue(z ? "লেনদেনসমূহ ডাটাবেজে সংরক্ষণ করা হচ্ছে..." : "Saving transactions to database...");
        takaPulseViewModel.importParsedCsv(csvImportPreview, CsvImportExportModal$lambda$28(mutableState3), new Function2(mutableState, mutableState4, mutableState2, mutableState5) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda43
            public final MutableState f$0;
            public final MutableState f$1;
            public final MutableState f$2;
            public final MutableState f$3;

            {
                this.f$0 = mutableState;
                this.f$1 = mutableState4;
                this.f$2 = mutableState2;
                this.f$3 = mutableState5;
            }

            public final Object invoke(Object obj, Object obj2) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$117$lambda$116$lambda$115(this.f$0, this.f$1, this.f$2, this.f$3, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$117$lambda$116$lambda$115(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        CsvImportExportModal$lambda$9(mutableState, false);
        CsvImportExportModal$lambda$15(mutableState2, !z);
        mutableState3.setValue(str);
        if (z) {
            mutableState4.setValue(null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$120$lambda$119$lambda$118(boolean z, CsvImportPreview csvImportPreview, MutableState mutableState, RowScope rowScope, Composer composer, int i) {
        StringBuilder append;
        String str;
        Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
        ComposerKt.sourceInformation(composer, "C:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1672624964, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:693)");
            }
            if (CsvImportExportModal$lambda$8(mutableState)) {
                composer.startReplaceGroup(1040322555);
                ComposerKt.sourceInformation(composer, "694@37951L99");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, composer, 438, 24);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(1040511128);
                ComposerKt.sourceInformation(composer, "696@38128L105,697@38270L39,698@38346L300");
                IconKt.Icon-ww6aTOc(CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), 0L, composer, 432, 8);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
                int size = csvImportPreview.getValidTransactions().size();
                StringBuilder sb = new StringBuilder();
                if (z) {
                    append = sb.append(size);
                    str = " টি লেনদেন ইমপোর্ট সম্পন্ন করুন";
                } else {
                    append = sb.append("Confirm Import (").append(size);
                    str = " Txns)";
                }
                TextKt.Text--4IGK_g(append.append(str).toString(), (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196608, 0, 131038);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$95(final boolean z, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C501@25511L11,500@25436L150,504@25677L1782,498@25317L2142:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1076876192, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:498)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1057648686, true, new Function3(z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda33
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$95$lambda$94(this.f$0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$95$lambda$94(boolean z, ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C505@25707L1726:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1057648686, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:505)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1956096728, "C506@25784L825,519@26642L40,523@27261L10,524@27341L11,520@26715L688:CsvImportExportModal.kt#qonjpd");
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifier2);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1239983250, "C507@25874L319,513@26230L39,516@26481L10,514@26306L269:CsvImportExportModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(InfoKt.getInfo(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.getEmeraldPrimary(), composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "CSV ইমপোর্ট নির্দেশিকা" : "CSV Import Guide", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "যেকোনো সাধারণ CSV ফাইল নির্বাচন করুন। সিস্টেমে Date, Title/Description, Amount, Type (Income/Expense), Category এবং Account অটোম্যাপ হয়ে যাবে। অনুপস্থিত ক্যাটাগরি ও একাউন্ট স্বয়ংক্রিয়ভাবে তৈরি হবে।" : "Select any CSV file. Columns for Date, Title/Description, Amount, Type, Category, and Account will be automatically mapped. Missing categories & accounts will be created automatically.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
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
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0086, code lost:
    
        if (r2 == androidx.compose.runtime.Composer.Companion.getEmpty()) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$99(final androidx.activity.compose.ManagedActivityResultLauncher r17, androidx.compose.runtime.MutableState r18, final boolean r19, androidx.compose.foundation.lazy.LazyItemScope r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            r0 = r17
            r10 = r21
            r1 = r22
            java.lang.String r2 = "$this$item"
            r3 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            java.lang.String r2 = "C541@28111L39,533@27626L171,542@28177L474,532@27580L1071:CsvImportExportModal.kt#qonjpd"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r2)
            r2 = r1 & 17
            r3 = 16
            if (r2 != r3) goto L24
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L1f
            goto L24
        L1f:
            r10.skipToGroupEnd()
            goto Lc5
        L24:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L33
            r2 = -1
            java.lang.String r3 = "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:532)"
            r4 = 174601417(0xa6834c9, float:1.11803215E-32)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r3)
        L33:
            boolean r13 = CsvImportExportModal$lambda$8(r18)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r2 = 0
            r3 = 0
            r14 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r1, r2, r14, r3)
            r2 = 1112539136(0x42500000, float:52.0)
            float r2 = androidx.compose.ui.unit.Dp.constructor-impl(r2)
            androidx.compose.ui.Modifier r15 = androidx.compose.foundation.layout.SizeKt.height-3ABfNKs(r1, r2)
            r1 = 1096810496(0x41600000, float:14.0)
            float r1 = androidx.compose.ui.unit.Dp.constructor-impl(r1)
            androidx.compose.foundation.shape.RoundedCornerShape r16 = androidx.compose.foundation.shape.RoundedCornerShapeKt.RoundedCornerShape-0680j_4(r1)
            androidx.compose.material3.ButtonDefaults r1 = androidx.compose.material3.ButtonDefaults.INSTANCE
            long r2 = com.example.ui.theme.ColorKt.getBankBlue()
            int r4 = androidx.compose.material3.ButtonDefaults.$stable
            int r4 = r4 << 12
            r11 = r4 | 6
            r12 = 14
            r4 = 0
            r6 = 0
            r8 = 0
            androidx.compose.material3.ButtonColors r4 = r1.buttonColors-ro_MJ88(r2, r4, r6, r8, r10, r11, r12)
            r1 = 288239668(0x112e3034, float:1.3741033E-28)
            java.lang.String r2 = "CC(remember):CsvImportExportModal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r2)
            boolean r1 = r10.changedInstance(r0)
            java.lang.Object r2 = r10.rememberedValue()
            if (r1 != 0) goto L88
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L90
        L88:
            com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda0 r2 = new com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda0
            r2.<init>(r0)
            r10.updateRememberedValue(r2)
        L90:
            r0 = r2
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r3 = r16
            androidx.compose.ui.graphics.Shape r3 = (androidx.compose.ui.graphics.Shape) r3
            r2 = r13 ^ 1
            com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda11 r1 = new com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda11
            r5 = r19
            r1.<init>(r5)
            r5 = 54
            r6 = -1946296615(0xffffffff8bfdded9, float:-9.778736E-32)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r14, r1, r10, r5)
            r9 = r1
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            r11 = 805306416(0x30000030, float:4.6566395E-10)
            r12 = 480(0x1e0, float:6.73E-43)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r15
            androidx.compose.material3.ButtonKt.Button(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lc5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lc5:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$99(androidx.activity.compose.ManagedActivityResultLauncher, androidx.compose.runtime.MutableState, boolean, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$99$lambda$97$lambda$96(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"text/csv", "text/comma-separated-values", "application/csv", "text/plain"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$122$lambda$121$lambda$99$lambda$98(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
        ComposerKt.sourceInformation(composer, "C543@28207L104,544@28340L39,545@28408L217:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1946296615, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:543)");
            }
            IconKt.Icon-ww6aTOc(FileUploadKt.getFileUpload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "ডিভাইস থেকে CSV ফাইল সিলেক্ট করুন" : "Select CSV File from Device", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$42(MutableIntState mutableIntState, List list, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(list, "tabPositions");
        ComposerKt.sourceInformation(composer, "C234@10669L207:CsvImportExportModal.kt#qonjpd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(75214848, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:234)");
        }
        TabRowDefaults.INSTANCE.SecondaryIndicator-9IZ8Weo(TabRowDefaults.INSTANCE.tabIndicatorOffset(Modifier.Companion, (TabPosition) list.get(CsvImportExportModal$lambda$5(mutableIntState))), Dp.constructor-impl(3.0f), ColorKt.getEmeraldPrimary(), composer, (TabRowDefaults.$stable << 9) | 432, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$51(final MutableIntState mutableIntState, final MutableState mutableState, final boolean z, Composer composer, int i) {
        final MutableIntState mutableIntState2;
        ComposerKt.sourceInformation(composer, "C243@11011L108,247@11148L584,258@11852L11,241@10927L971,262@11999L108,266@12136L580,277@12836L11,260@11915L967:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2044149248, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:241)");
            }
            boolean z2 = CsvImportExportModal$lambda$5(mutableIntState) == 0;
            ComposerKt.sourceInformationMarkerStart(composer, 1627376428, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(mutableIntState, mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda5
                    public final MutableIntState f$0;
                    public final MutableState f$1;

                    {
                        this.f$0 = mutableIntState;
                        this.f$1 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$44$lambda$43(this.f$0, this.f$1);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TabKt.Tab-wqdebIU(z2, (Function0) rememberedValue, (Modifier) null, false, ComposableLambdaKt.rememberComposableLambda(-465079334, true, new Function2(z, mutableIntState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda6
                public final boolean f$0;
                public final MutableIntState f$1;

                {
                    this.f$0 = z;
                    this.f$1 = mutableIntState;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$46(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2) null, ColorKt.getEmeraldPrimary(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (MutableInteractionSource) null, composer, 1597488, 300);
            boolean z3 = CsvImportExportModal$lambda$5(mutableIntState) == 1;
            ComposerKt.sourceInformationMarkerStart(composer, 1627408044, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                mutableIntState2 = mutableIntState;
                rememberedValue2 = new Function0(mutableIntState2, mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda7
                    public final MutableIntState f$0;
                    public final MutableState f$1;

                    {
                        this.f$0 = mutableIntState2;
                        this.f$1 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$48$lambda$47(this.f$0, this.f$1);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            } else {
                mutableIntState2 = mutableIntState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TabKt.Tab-wqdebIU(z3, (Function0) rememberedValue2, (Modifier) null, false, ComposableLambdaKt.rememberComposableLambda(-394231101, true, new Function2(z, mutableIntState2) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda8
                public final boolean f$0;
                public final MutableIntState f$1;

                {
                    this.f$0 = z;
                    this.f$1 = mutableIntState2;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$50(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2) null, ColorKt.getEmeraldPrimary(), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), (MutableInteractionSource) null, composer, 1597488, 300);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$44$lambda$43(MutableIntState mutableIntState, MutableState mutableState) {
        mutableIntState.setIntValue(0);
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$46(boolean z, MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C248@11174L536:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-465079334, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:248)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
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
            ComposerKt.sourceInformationMarkerStart(composer, 1787607321, "C249@11256L106,250@11391L39,251@11459L225:CsvImportExportModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(FileDownloadKt.getFileDownload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "CSV এক্সপোর্ট" : "Export CSV", (Modifier) null, 0L, 0L, (FontStyle) null, CsvImportExportModal$lambda$5(mutableIntState) == 0 ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131038);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$48$lambda$47(MutableIntState mutableIntState, MutableState mutableState) {
        mutableIntState.setIntValue(1);
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$51$lambda$50(boolean z, MutableIntState mutableIntState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C267@12162L532:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-394231101, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:267)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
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
            ComposerKt.sourceInformationMarkerStart(composer, 424967700, "C268@12244L104,269@12377L39,270@12445L223:CsvImportExportModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(FileUploadKt.getFileUpload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "CSV ইমপোর্ট" : "Import CSV", (Modifier) null, 0L, 0L, (FontStyle) null, CsvImportExportModal$lambda$5(mutableIntState) == 1 ? FontWeight.Companion.getBold() : FontWeight.Companion.getNormal(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131038);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$54$lambda$53(String str, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C290@13325L947:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1145150735, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:290)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1028094545, "C294@13509L333,300@13867L40,303@14028L10,301@13932L318:CsvImportExportModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(CsvImportExportModal$lambda$14(mutableState) ? WarningKt.getWarning(Icons.INSTANCE.getDefault()) : CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), CsvImportExportModal$lambda$14(mutableState) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), composer, 6);
            TextKt.Text--4IGK_g(str, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), CsvImportExportModal$lambda$14(mutableState) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65528);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90(final boolean z, final List list, final MutableState mutableState, final State state, final MutableState mutableState2, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, final TakaPulseViewModel takaPulseViewModel, final Context context, final MutableState mutableState3, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-840456119, true, new Function3(z, list) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda14
            public final boolean f$0;
            public final List f$1;

            {
                this.f$0 = z;
                this.f$1 = list;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$59(this.f$0, this.f$1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-761316750, true, new Function3(z, mutableState, state) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda15
            public final boolean f$0;
            public final MutableState f$1;
            public final State f$2;

            {
                this.f$0 = z;
                this.f$1 = mutableState;
                this.f$2 = state;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68(this.f$0, this.f$1, this.f$2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1722083345, true, new Function3(z, mutableState2) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda16
            public final boolean f$0;
            public final MutableState f$1;

            {
                this.f$0 = z;
                this.f$1 = mutableState2;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80(this.f$0, this.f$1, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-89483856, true, new Function3(list, managedActivityResultLauncher, str, takaPulseViewModel, context, mutableState3, z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda17
            public final List f$0;
            public final ManagedActivityResultLauncher f$1;
            public final String f$2;
            public final TakaPulseViewModel f$3;
            public final Context f$4;
            public final MutableState f$5;
            public final boolean f$6;

            {
                this.f$0 = list;
                this.f$1 = managedActivityResultLauncher;
                this.f$2 = str;
                this.f$3 = takaPulseViewModel;
                this.f$4 = context;
                this.f$5 = mutableState3;
                this.f$6 = z;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$59(final boolean z, final List list, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C322@14804L125,326@15020L2245,320@14685L2580:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-840456119, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:320)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, composer, (CardDefaults.$stable << 12) | 6, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1738551447, true, new Function3(z, list) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda44
                public final boolean f$0;
                public final List f$1;

                {
                    this.f$0 = z;
                    this.f$1 = list;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$59$lambda$58(this.f$0, this.f$1, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$59$lambda$58(final boolean z, final List list, ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C327@15050L2189:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1738551447, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:327)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1366869920, "C328@15127L1472,350@16632L40,354@17067L10,355@17147L11,351@16705L504:CsvImportExportModal.kt#qonjpd");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1961321414, "C335@15622L10,333@15445L335,341@16020L545,338@15817L748:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "এক্সপোর্ট প্রস্তুত লেনদেন" : "Ready to Export", (Modifier) null, ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.2f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1382512638, true, new Function2(list, z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda22
                public final List f$0;
                public final boolean f$1;

                {
                    this.f$0 = list;
                    this.f$1 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$59$lambda$58$lambda$57$lambda$56$lambda$55(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 121);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "কলামসমূহ: ID, Date, Time, Title, Type, Amount, Currency, Category, Account, To_Account, Note, Is_AI" : "Columns: ID, Date, Time, Title, Type, Amount, Currency, Category, Account, To_Account, Note, Is_AI", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$59$lambda$58$lambda$57$lambda$56$lambda$55(List list, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C344@16252L10,342@16062L465:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1382512638, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:342)");
            }
            TextKt.Text--4IGK_g(list.size() + " " + (z ? "টি লেনদেন" : "txns"), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8.0f), Dp.constructor-impl(4.0f)), ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 432, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19, types: [com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda12, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v20 */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68(final boolean z, final MutableState mutableState, State state, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C363@17384L2028:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-761316750, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:363)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 585499386, "C366@17591L10,367@17704L11,364@17421L334,369@17784L40,370@17853L1533:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "একাউন্ট ফিল্টার (ঐচ্ছিক)" : "Account Filter (Optional)", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1862916024, "C376@18207L30,377@18283L53,378@18402L209,374@18073L572:CsvImportExportModal.kt#qonjpd");
            boolean z2 = CsvImportExportModal$lambda$17(mutableState) == null;
            ComposerKt.sourceInformationMarkerStart(composer, 355550966, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda9
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$61$lambda$60(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer4 = composer;
            ChipKt.FilterChip(z2, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(1701816133, true, new Function2(z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda10
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$62(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getEmeraldPrimary(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer4, 432, 0, 3832);
            composer4.startReplaceGroup(355566686);
            ComposerKt.sourceInformation(composer4, "*386@18893L32,387@18975L18,388@19063L221,384@18749L573");
            for (final AccountItem accountItem : CollectionsKt.take(CsvImportExportModal$lambda$3(state), 3)) {
                Long CsvImportExportModal$lambda$17 = CsvImportExportModal$lambda$17(mutableState);
                boolean z3 = CsvImportExportModal$lambda$17 != null && CsvImportExportModal$lambda$17.longValue() == accountItem.getId();
                ComposerKt.sourceInformationMarkerStart(composer4, 355572920, "CC(remember):CsvImportExportModal.kt#9igjgp");
                boolean changed = composer4.changed(accountItem);
                Function0 rememberedValue2 = composer4.rememberedValue();
                if (changed || rememberedValue2 == Composer.Companion.getEmpty()) {
                    rememberedValue2 = new Function0(accountItem, mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda12
                        public final AccountItem f$0;
                        public final MutableState f$1;

                        {
                            this.f$0 = accountItem;
                            this.f$1 = mutableState;
                        }

                        public final Object invoke() {
                            return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$64$lambda$63(this.f$0, this.f$1);
                        }
                    };
                    composer4.updateRememberedValue((Object) rememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                composer4 = composer;
                ChipKt.FilterChip(z3, rememberedValue2, ComposableLambdaKt.rememberComposableLambda(746676067, true, new Function2(accountItem) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda13
                    public final AccountItem f$0;

                    {
                        this.f$0 = accountItem;
                    }

                    public final Object invoke(Object obj, Object obj2) {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$65(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer4, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getEmeraldPrimary(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer4, 384, 0, 3832);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$61$lambda$60(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$62(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C377@18285L49:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1701816133, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:377)");
            }
            TextKt.Text--4IGK_g(z ? "সকল একাউন্ট" : "All Accounts", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$64$lambda$63(AccountItem accountItem, MutableState mutableState) {
        mutableState.setValue(Long.valueOf(accountItem.getId()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$68$lambda$67$lambda$66$lambda$65(AccountItem accountItem, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C387@18977L14:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(746676067, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:387)");
            }
            TextKt.Text--4IGK_g(accountItem.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80(final boolean z, final MutableState mutableState, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C400@19528L2542:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1722083345, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:400)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1548895431, "C403@19734L10,404@19847L11,401@19565L333,406@19927L40,407@19996L2048:CsvImportExportModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "লেনদেনের ধরন (ঐচ্ছিক)" : "Transaction Type (Optional)", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            Modifier fillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            Arrangement.Horizontal horizontal = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 297656486, "C413@20347L27,414@20420L47,415@20533L209,411@20216L560,422@20959L46,423@21051L40,424@21157L207,420@20809L589,431@21580L45,432@21671L38,433@21775L205,429@21431L583:CsvImportExportModal.kt#qonjpd");
            boolean z2 = CsvImportExportModal$lambda$20(mutableState) == null;
            ComposerKt.sourceInformationMarkerStart(composer, -1098774414, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda36
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$70$lambda$69(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(z2, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-109751068, true, new Function2(z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda37
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$71(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getEmeraldPrimary(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 432, 0, 3832);
            boolean z3 = CsvImportExportModal$lambda$20(mutableState) == TransactionType.EXPENSE;
            ComposerKt.sourceInformationMarkerStart(composer, -1098754811, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = new Function0(mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda38
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$73$lambda$72(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(z3, (Function0) rememberedValue2, ComposableLambdaKt.rememberComposableLambda(2134968461, true, new Function2(z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda39
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$74(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getCoralExpense(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 432, 0, 3832);
            boolean z4 = CsvImportExportModal$lambda$20(mutableState) == TransactionType.INCOME;
            ComposerKt.sourceInformationMarkerStart(composer, -1098734940, "CC(remember):CsvImportExportModal.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = new Function0(mutableState) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda40
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$76$lambda$75(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ChipKt.FilterChip(z4, (Function0) rememberedValue3, ComposableLambdaKt.rememberComposableLambda(1575393580, true, new Function2(z) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda41
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$77(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, FilterChipDefaults.INSTANCE.filterChipColors-XqyqHi0(0L, 0L, 0L, 0L, 0L, 0L, 0L, ColorKt.getMintIncome(), 0L, Color.Companion.getWhite-0d7_KjU(), 0L, 0L, composer, 817889280, FilterChipDefaults.$stable << 6, 3455), (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, composer, 432, 0, 3832);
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
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$70$lambda$69(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$71(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C414@20422L43:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-109751068, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:414)");
            }
            TextKt.Text--4IGK_g(z ? "সব ধরনের" : "All Types", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$73$lambda$72(MutableState mutableState) {
        mutableState.setValue(TransactionType.EXPENSE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$74(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C423@21053L36:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2134968461, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:423)");
            }
            TextKt.Text--4IGK_g(z ? "খরচ" : "Expense", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$76$lambda$75(MutableState mutableState) {
        mutableState.setValue(TransactionType.INCOME);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$80$lambda$79$lambda$78$lambda$77(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C432@21673L34:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1575393580, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:432)");
            }
            TextKt.Text--4IGK_g(z ? "আয়" : "Income", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x016f, code lost:
    
        if (r9 == androidx.compose.runtime.Composer.Companion.getEmpty()) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89(final java.util.List r26, final androidx.activity.compose.ManagedActivityResultLauncher r27, final java.lang.String r28, final com.example.viewmodel.TakaPulseViewModel r29, final android.content.Context r30, final androidx.compose.runtime.MutableState r31, final boolean r32, androidx.compose.foundation.lazy.LazyItemScope r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89(java.util.List, androidx.activity.compose.ManagedActivityResultLauncher, java.lang.String, com.example.viewmodel.TakaPulseViewModel, android.content.Context, androidx.compose.runtime.MutableState, boolean, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89$lambda$88$lambda$82$lambda$81(ManagedActivityResultLauncher managedActivityResultLauncher, String str) {
        managedActivityResultLauncher.launch(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89$lambda$88$lambda$83(boolean z, MutableState mutableState, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
        ComposerKt.sourceInformation(composer, "C:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1920700170, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:456)");
            }
            if (CsvImportExportModal$lambda$8(mutableState)) {
                composer.startReplaceGroup(2024504045);
                ComposerKt.sourceInformation(composer, "457@22972L99");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), Color.Companion.getWhite-0d7_KjU(), Dp.constructor-impl(2.0f), 0L, 0, composer, 438, 24);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(2024690448);
                ComposerKt.sourceInformation(composer, "459@23149L101,460@23287L39,461@23363L234");
                IconKt.Icon-ww6aTOc(SaveAltKt.getSaveAlt(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), 0L, composer, 432, 8);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
                TextKt.Text--4IGK_g(z ? "লোকাল স্টোরেজে CSV ডাউনলোড করুন" : "Download CSV to Device", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196608, 0, 131038);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89$lambda$88$lambda$86$lambda$85(TakaPulseViewModel takaPulseViewModel, final Context context, List list) {
        takaPulseViewModel.exportAndShareCsv(context, list, new Function1(context) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda24
            public final Context f$0;

            {
                this.f$0 = context;
            }

            public final Object invoke(Object obj) {
                return CsvImportExportModalKt.CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89$lambda$88$lambda$86$lambda$85$lambda$84(this.f$0, (Intent) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89$lambda$88$lambda$86$lambda$85$lambda$84(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "shareIntent");
        SafeActivityLauncher.launchSafely$default(SafeActivityLauncher.INSTANCE, context, intent, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$124$lambda$123$lambda$91$lambda$90$lambda$89$lambda$88$lambda$87(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C480@24408L116,481@24557L39,482@24629L282:CsvImportExportModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-473182520, i, -1, "com.example.ui.components.CsvImportExportModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CsvImportExportModal.kt:480)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), ColorKt.getBankBlue(), composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "সরাসরি ড্রাইভ / ইমেইল এ শেয়ার করুন" : "Share CSV / Save to Drive", (Modifier) null, ColorKt.getBankBlue(), 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196992, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$125(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        CsvImportExportModal(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final boolean CsvImportExportModal$lambda$14(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void CsvImportExportModal$lambda$15(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Long CsvImportExportModal$lambda$17(MutableState<Long> mutableState) {
        return (Long) ((State) mutableState).getValue();
    }

    private static final List<TransactionItem> CsvImportExportModal$lambda$2(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    private static final TransactionType CsvImportExportModal$lambda$20(MutableState<TransactionType> mutableState) {
        return (TransactionType) ((State) mutableState).getValue();
    }

    private static final CsvImportPreview CsvImportExportModal$lambda$25(MutableState<CsvImportPreview> mutableState) {
        return (CsvImportPreview) ((State) mutableState).getValue();
    }

    private static final boolean CsvImportExportModal$lambda$28(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void CsvImportExportModal$lambda$29(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final List<AccountItem> CsvImportExportModal$lambda$3(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$32$lambda$31(boolean z, TakaPulseViewModel takaPulseViewModel, Context context, List list, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Uri uri) {
        if (uri != null) {
            CsvImportExportModal$lambda$9(mutableState, true);
            mutableState2.setValue(z ? "CSV সেভ করা হচ্ছে..." : "Saving CSV...");
            takaPulseViewModel.saveCsvToUri(context, uri, list, new Function2(mutableState, mutableState3, mutableState2) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda35
                public final MutableState f$0;
                public final MutableState f$1;
                public final MutableState f$2;

                {
                    this.f$0 = mutableState;
                    this.f$1 = mutableState3;
                    this.f$2 = mutableState2;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$32$lambda$31$lambda$30(this.f$0, this.f$1, this.f$2, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$32$lambda$31$lambda$30(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        CsvImportExportModal$lambda$9(mutableState, false);
        CsvImportExportModal$lambda$15(mutableState2, !z);
        mutableState3.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$37$lambda$36(final boolean z, TakaPulseViewModel takaPulseViewModel, Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Uri uri) {
        if (uri != null) {
            CsvImportExportModal$lambda$9(mutableState, true);
            mutableState2.setValue(z ? "CSV ফাইল রিড ও যাচাই করা হচ্ছে..." : "Reading & validating CSV...");
            takaPulseViewModel.parseCsvFromUri(context, uri, new Function1(mutableState, z, mutableState3, mutableState4, mutableState2) { // from class: com.example.ui.components.CsvImportExportModalKt$$ExternalSyntheticLambda18
                public final MutableState f$0;
                public final boolean f$1;
                public final MutableState f$2;
                public final MutableState f$3;
                public final MutableState f$4;

                {
                    this.f$0 = mutableState;
                    this.f$1 = z;
                    this.f$2 = mutableState3;
                    this.f$3 = mutableState4;
                    this.f$4 = mutableState2;
                }

                public final Object invoke(Object obj) {
                    return CsvImportExportModalKt.CsvImportExportModal$lambda$37$lambda$36$lambda$35(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Result) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CsvImportExportModal$lambda$37$lambda$36$lambda$35(MutableState mutableState, boolean z, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, Result result) {
        StringBuilder append;
        String str;
        String sb;
        CsvImportExportModal$lambda$9(mutableState, false);
        Object obj = result.unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            CsvImportPreview csvImportPreview = (CsvImportPreview) obj;
            mutableState2.setValue(csvImportPreview);
            if (csvImportPreview.getValidTransactions().isEmpty()) {
                CsvImportExportModal$lambda$15(mutableState3, true);
                sb = z ? "কোনো বৈধ লেনদেন পাওয়া যায়নি!" : "No valid transactions found in file";
            } else {
                CsvImportExportModal$lambda$15(mutableState3, false);
                int size = csvImportPreview.getValidTransactions().size();
                StringBuilder sb2 = new StringBuilder();
                if (z) {
                    append = sb2.append("CSV সফলভাবে যাচাই করা হয়েছে! (").append(size);
                    str = " টি লেনদেন প্রস্তুত)";
                } else {
                    append = sb2.append("CSV parsed successfully! (").append(size);
                    str = " transactions ready)";
                }
                sb = append.append(str).toString();
            }
            mutableState4.setValue(sb);
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            CsvImportExportModal$lambda$15(mutableState3, true);
            mutableState4.setValue((z ? "CSV পড়তে সমস্যা হয়েছে: " : "Failed to parse CSV: ") + th.getLocalizedMessage());
        }
        return Unit.INSTANCE;
    }

    private static final int CsvImportExportModal$lambda$5(MutableIntState mutableIntState) {
        return ((IntState) mutableIntState).getIntValue();
    }

    private static final boolean CsvImportExportModal$lambda$8(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void CsvImportExportModal$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }
}
