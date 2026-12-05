package com.example.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.example.model.Currency;
import com.example.ui.theme.ColorKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: SplitBillDialog.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\u001ax\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072K\u0010\b\u001aG\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011²\u0006\n\u0010\u0012\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\nX\u008a\u008e\u0002"}, d2 = {"SplitBillDialog", "", "currency", "Lcom/example/model/Currency;", "isBangla", "", "onDismiss", "Lkotlin/Function0;", "onAddDebt", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "", "amount", "note", "(Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app", "totalAmount", "numberOfPeople", "friendName"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes8.dex */
public final class SplitBillDialogKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$38(Currency currency, boolean z, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        SplitBillDialog(currency, z, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SplitBillDialog(final Currency currency, final boolean isBangla, final Function0<Unit> function0, final Function3<? super String, ? super Double, ? super String, Unit> function3, Composer $composer, final int $changed) {
        Object obj;
        Object obj2;
        MutableState numberOfPeople$delegate;
        Object obj3;
        Object obj4;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function3, "onAddDebt");
        Composer $composer3 = $composer.startRestartGroup(462657847);
        ComposerKt.sourceInformation($composer3, "C(SplitBillDialog)P(!2,3)30@1100L31,31@1158L32,32@1213L31,33@1261L31,40@1582L7669,40@1545L7706:SplitBillDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(currency) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(isBangla) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 2048 : 1024;
        }
        if (($dirty & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(462657847, $dirty, -1, "com.example.ui.components.SplitBillDialog (SplitBillDialog.kt:29)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, -2062401322, "CC(remember):SplitBillDialog.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            final MutableState totalAmount$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2062399465, "CC(remember):SplitBillDialog.kt#9igjgp");
            Object rememberedValue2 = $composer3.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                obj2 = SnapshotStateKt.mutableStateOf$default("2", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue2;
            }
            MutableState numberOfPeople$delegate2 = (MutableState) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2062397706, "CC(remember):SplitBillDialog.kt#9igjgp");
            Object rememberedValue3 = $composer3.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                numberOfPeople$delegate = numberOfPeople$delegate2;
                obj3 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj3);
            } else {
                numberOfPeople$delegate = numberOfPeople$delegate2;
                obj3 = rememberedValue3;
            }
            final MutableState friendName$delegate = (MutableState) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerStart($composer3, -2062396170, "CC(remember):SplitBillDialog.kt#9igjgp");
            Object rememberedValue4 = $composer3.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                obj4 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj4);
            } else {
                obj4 = rememberedValue4;
            }
            final MutableState note$delegate = (MutableState) obj4;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Double doubleOrNull = StringsKt.toDoubleOrNull(SplitBillDialog$lambda$1(totalAmount$delegate));
            final double total = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
            Integer intOrNull = StringsKt.toIntOrNull(SplitBillDialog$lambda$4(numberOfPeople$delegate));
            int people = intOrNull != null ? RangesKt.coerceAtLeast(intOrNull.intValue(), 1) : 1;
            double perPerson = people > 0 ? total / people : 0.0d;
            double friendShare = people > 1 ? total - perPerson : 0.0d;
            final double perPerson2 = perPerson;
            final double perPerson3 = friendShare;
            final int people2 = people;
            final MutableState numberOfPeople$delegate3 = numberOfPeople$delegate;
            $composer2 = $composer3;
            AndroidDialog_androidKt.Dialog(function0, (DialogProperties) null, ComposableLambdaKt.rememberComposableLambda(-6344562, true, new Function2() { // from class: com.example.ui.components.SplitBillDialogKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj5, Object obj6) {
                    return SplitBillDialogKt.SplitBillDialog$lambda$37(function0, isBangla, totalAmount$delegate, currency, numberOfPeople$delegate3, perPerson2, people2, perPerson3, friendName$delegate, note$delegate, total, function3, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, $composer2, 54), $composer2, (($dirty >> 6) & 14) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.SplitBillDialogKt$$ExternalSyntheticLambda5
                public final Object invoke(Object obj5, Object obj6) {
                    return SplitBillDialogKt.SplitBillDialog$lambda$38(currency, isBangla, function0, function3, $changed, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final String SplitBillDialog$lambda$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SplitBillDialog$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SplitBillDialog$lambda$7(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String SplitBillDialog$lambda$10(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37(final Function0 $onDismiss, final boolean $isBangla, final MutableState $totalAmount$delegate, final Currency $currency, final MutableState $numberOfPeople$delegate, final double $perPerson, final int $people, final double $friendShare, final MutableState $friendName$delegate, final MutableState $note$delegate, final double $total, final Function3 $onAddDebt, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C47@1864L11,47@1822L62,48@1895L7350,41@1592L7653:SplitBillDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-6344562, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous> (SplitBillDialog.kt:41)");
            }
            CardKt.Card(TestTagKt.testTag(PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(16)), "split_bill_dialog"), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(24)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-153362560, true, new Function3() { // from class: com.example.ui.components.SplitBillDialogKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SplitBillDialogKt.SplitBillDialog$lambda$37$lambda$36($onDismiss, $isBangla, $totalAmount$delegate, $currency, $numberOfPeople$delegate, $perPerson, $people, $friendShare, $friendName$delegate, $note$delegate, $total, $onAddDebt, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x085e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0646  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0346 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x09fc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0a31  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0b39  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0b6e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0c1f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0b8b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0b3c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0a47 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x090a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit SplitBillDialog$lambda$37$lambda$36(final kotlin.jvm.functions.Function0 r112, final boolean r113, final androidx.compose.runtime.MutableState r114, final com.example.model.Currency r115, final androidx.compose.runtime.MutableState r116, final double r117, final int r119, final double r120, final androidx.compose.runtime.MutableState r122, final androidx.compose.runtime.MutableState r123, double r124, final kotlin.jvm.functions.Function3 r126, androidx.compose.foundation.layout.ColumnScope r127, androidx.compose.runtime.Composer r128, int r129) {
        /*
            Method dump skipped, instructions count: 3109
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.SplitBillDialogKt.SplitBillDialog$lambda$37$lambda$36(kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.MutableState, com.example.model.Currency, androidx.compose.runtime.MutableState, double, int, double, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, double, kotlin.jvm.functions.Function3, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$16$lambda$15(MutableState $totalAmount$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $totalAmount$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$17(boolean $isBangla, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C91@3890L63:SplitBillDialog.kt#qonjpd");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1429799440, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:91)");
            }
            TextKt.Text--4IGK_g($isBangla ? "মোট বিলের পরিমাণ" : "Total Bill Amount", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$18(Currency $currency, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C92@3988L27:SplitBillDialog.kt#qonjpd");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(490434271, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:92)");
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
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$20$lambda$19(MutableState $numberOfPeople$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $numberOfPeople$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$21(boolean $isBangla, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C104@4542L66:SplitBillDialog.kt#qonjpd");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-994295481, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:104)");
            }
            TextKt.Text--4IGK_g($isBangla ? "কতজনের মধ্যে ভাগ হবে" : "Number of People", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$23(boolean $isBangla, Currency $currency, double $perPerson, int $people, double $friendShare, ColumnScope $this$Card, Composer $composer, int $changed) {
        Composer composer;
        String str;
        Intrinsics.checkNotNullParameter($this$Card, "$this$Card");
        ComposerKt.sourceInformation($composer, "C119@5281L1217:SplitBillDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1450533736, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:119)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14));
            ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((6 << 3) & 112) << 6) & 896) | 6;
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
            Composer composer2 = Updater.constructor-impl($composer);
            Updater.set-impl(composer2, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer2, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer2.getInserting() || !Intrinsics.areEqual(composer2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer2.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer2, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i3 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -300403969, "C120@5350L227,125@5602L285:SplitBillDialog.kt#qonjpd");
            TextKt.Text--4IGK_g($isBangla ? "মাথাপিছু খরচ:" : "Per Person Share:", (Modifier) null, ColorKt.getOnRoyalPurpleContainer(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 3456, 0, 131058);
            String symbol = $currency.getSymbol();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf($perPerson)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            TextKt.Text--4IGK_g(symbol + " " + format, (Modifier) null, ColorKt.getTakaPulseRoyalPurple(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 200064, 0, 131026);
            Composer composer3 = $composer;
            if ($people > 1) {
                composer3.startReplaceGroup(-299848512);
                ComposerKt.sourceInformation(composer3, "132@5958L492");
                if ($isBangla) {
                    String symbol2 = $currency.getSymbol();
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    composer = composer3;
                    String format2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf($friendShare)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format2, "format(...)");
                    str = "বন্ধুদের মোট পাওনা: " + symbol2 + " " + format2;
                } else {
                    composer = composer3;
                    String symbol3 = $currency.getSymbol();
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
                    String format3 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf($friendShare)}, 1));
                    Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
                    str = "Friends' total share: " + symbol3 + " " + format3;
                }
                TextKt.Text--4IGK_g(str, (Modifier) null, Color.copy-wmQWz5c$default(ColorKt.getOnRoyalPurpleContainer(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 3456, 0, 131058);
                composer3 = composer;
            } else {
                composer3.startReplaceGroup(-305747068);
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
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
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$25$lambda$24(MutableState $friendName$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $friendName$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$26(boolean $isBangla, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C149@6739L91:SplitBillDialog.kt#qonjpd");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2059262712, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:149)");
            }
            TextKt.Text--4IGK_g($isBangla ? "বন্ধুর নাম (ঐচ্ছিক - খাতায় যোগ করতে)" : "Friend's Name (Optional)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$28$lambda$27(MutableState $note$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $note$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$29(boolean $isBangla, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C160@7244L71:SplitBillDialog.kt#qonjpd");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1170737353, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:160)");
            }
            TextKt.Text--4IGK_g($isBangla ? "নোট (যেমন: রাতের ডিনার)" : "Note (e.g. Dinner)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$34$lambda$30(boolean $isBangla, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C177@7972L41:SplitBillDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-181197693, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:177)");
            }
            TextKt.Text--4IGK_g($isBangla ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$34$lambda$32$lambda$31(double $friendShare, Function3 $onAddDebt, double $perPerson, Function0 $onDismiss, MutableState $friendName$delegate, MutableState $note$delegate) {
        String splitNote;
        if (!StringsKt.isBlank(SplitBillDialog$lambda$7($friendName$delegate)) && $friendShare > 0.0d) {
            if (StringsKt.isBlank(SplitBillDialog$lambda$10($note$delegate))) {
                splitNote = "Split bill share";
            } else {
                splitNote = "Split bill: " + SplitBillDialog$lambda$10($note$delegate);
            }
            $onAddDebt.invoke(StringsKt.trim(SplitBillDialog$lambda$7($friendName$delegate)).toString(), Double.valueOf($perPerson), splitNote);
        }
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SplitBillDialog$lambda$37$lambda$36$lambda$35$lambda$34$lambda$33(boolean $isBangla, MutableState $friendName$delegate, RowScope $this$Button, Composer $composer, int $changed) {
        String str;
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C193@8833L348:SplitBillDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(452274945, $changed, -1, "com.example.ui.components.SplitBillDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SplitBillDialog.kt:193)");
            }
            if (!StringsKt.isBlank(SplitBillDialog$lambda$7($friendName$delegate))) {
                str = $isBangla ? "খাতায় যোগ করুন" : "Add to Khata";
            } else {
                str = $isBangla ? "সম্পন্ন" : "Done";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
