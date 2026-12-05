package com.example.ui.components;

import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import com.example.BuildConfig;
import com.example.model.Currencies;
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.ui.theme.ColorKt;
import com.example.util.SafeActivityLauncher;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: NagadTransactionReceiptDialog.kt */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a'\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0007H\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0007X\u008a\u008e\u0002"}, d2 = {"NagadTransactionReceiptDialog", "", "transaction", "Lcom/example/model/TransactionItem;", "currency", "Lcom/example/model/Currency;", "isBangla", "", "onDismiss", "Lkotlin/Function0;", "onDelete", "Lkotlin/Function1;", "(Lcom/example/model/TransactionItem;Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ReceiptRow", "label", "", "value", "isMonospace", "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/Composer;II)V", "app", "showConfirmDelete"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes8.dex */
public final class NagadTransactionReceiptDialogKt {

    /* compiled from: NagadTransactionReceiptDialog.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes8.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransactionType.values().length];
            try {
                iArr[TransactionType.EXPENSE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TransactionType.INCOME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TransactionType.TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$39(TransactionItem transactionItem, Currency currency, boolean z, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        NagadTransactionReceiptDialog(transactionItem, currency, z, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptRow$lambda$41(String str, String str2, boolean z, int i, int i2, Composer composer, int i3) {
        ReceiptRow(str, str2, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void NagadTransactionReceiptDialog(final TransactionItem transaction, final Currency currency, final boolean isBangla, final Function0<Unit> function0, final Function1<? super TransactionItem, Unit> function1, Composer $composer, final int $changed) {
        Object obj;
        Object format;
        Object obj2;
        long amountColor;
        final String typeLabel;
        Composer $composer2;
        Object obj3;
        final TransactionItem transactionItem = transaction;
        final boolean z = isBangla;
        Intrinsics.checkNotNullParameter(transactionItem, "transaction");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Intrinsics.checkNotNullParameter(function1, "onDelete");
        Composer $composer3 = $composer.startRestartGroup(846375998);
        ComposerKt.sourceInformation($composer3, "C(NagadTransactionReceiptDialog)P(4!2,3)80@3319L7,81@3356L34,83@3416L222,88@3656L125,142@6293L11199,139@6170L11322:NagadTransactionReceiptDialog.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(transactionItem) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(currency) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(z) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 16384 : 8192;
        }
        if (($dirty & 9363) == 9362 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(846375998, $dirty, -1, "com.example.ui.components.NagadTransactionReceiptDialog (NagadTransactionReceiptDialog.kt:79)");
            }
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object consume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context context = (Context) consume;
            ComposerKt.sourceInformationMarkerStart($composer3, 1618523712, "CC(remember):NagadTransactionReceiptDialog.kt#9igjgp");
            Object rememberedValue = $composer3.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer3.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            final MutableState showConfirmDelete$delegate = (MutableState) obj;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            long timestamp = transaction.getTimestamp();
            ComposerKt.sourceInformationMarkerStart($composer3, 1618525820, "CC(remember):NagadTransactionReceiptDialog.kt#9igjgp");
            boolean changed = $composer3.changed(timestamp);
            Object rememberedValue2 = $composer3.rememberedValue();
            if (changed || rememberedValue2 == Composer.Companion.getEmpty()) {
                format = new SimpleDateFormat(z ? "dd MMMM, yyyy • hh:mm a" : "dd MMM, yyyy • hh:mm a", Locale.getDefault()).format(new Date(transaction.getTimestamp()));
                $composer3.updateRememberedValue(format);
            } else {
                format = rememberedValue2;
            }
            final String dateFormatted = (String) format;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            long id = transaction.getId();
            ComposerKt.sourceInformationMarkerStart($composer3, 1618533403, "CC(remember):NagadTransactionReceiptDialog.kt#9igjgp");
            boolean changed2 = $composer3.changed(id);
            Object rememberedValue3 = $composer3.rememberedValue();
            if (changed2 || rememberedValue3 == Composer.Companion.getEmpty()) {
                obj2 = "TRX" + ((((transaction.getId() * 73939) + 10427) % 9000000) + 1000000) + "BD";
                $composer3.updateRememberedValue(obj2);
            } else {
                obj2 = rememberedValue3;
            }
            final String trxId = (String) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final boolean isExpense = transaction.getType() == TransactionType.EXPENSE;
            final boolean isTransfer = transaction.getType() == TransactionType.TRANSFER;
            switch (WhenMappings.$EnumSwitchMapping$0[transaction.getType().ordinal()]) {
                case BuildConfig.VERSION_CODE /* 1 */:
                    amountColor = ColorKt.getCrimsonRedNegative();
                    break;
                case 2:
                    amountColor = ColorKt.getEmeraldGreenPositive();
                    break;
                case 3:
                    amountColor = androidx.compose.ui.graphics.ColorKt.Color(4278221567L);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            switch (WhenMappings.$EnumSwitchMapping$0[transaction.getType().ordinal()]) {
                case BuildConfig.VERSION_CODE /* 1 */:
                    typeLabel = isBangla ? "খরচ (Expense)" : "Expense";
                    break;
                case 2:
                    typeLabel = isBangla ? "আয় (Income)" : "Income";
                    break;
                case 3:
                    typeLabel = isBangla ? "ফান্ড ট্রান্সফার" : "Fund Transfer";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            final long amountColor2 = amountColor;
            AndroidDialog_androidKt.Dialog(function0, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-782639851, true, new Function2() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj4, Object obj5) {
                    return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$26(function0, isBangla, isExpense, isTransfer, transaction, currency, amountColor2, typeLabel, dateFormatted, trxId, context, showConfirmDelete$delegate, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, $composer3, 54), $composer3, (($dirty >> 9) & 14) | 432, 0);
            if (NagadTransactionReceiptDialog$lambda$1(showConfirmDelete$delegate)) {
                $composer3.startReplaceGroup(-1351279506);
                ComposerKt.sourceInformation($composer3, "375@17575L29,390@18239L437,402@18706L165,376@17626L200,382@17847L362,374@17531L1350");
                ComposerKt.sourceInformationMarkerStart($composer3, 1618978715, "CC(remember):NagadTransactionReceiptDialog.kt#9igjgp");
                Object rememberedValue4 = $composer3.rememberedValue();
                if (rememberedValue4 == Composer.Companion.getEmpty()) {
                    obj3 = new Function0() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$28$lambda$27(showConfirmDelete$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(obj3);
                } else {
                    obj3 = rememberedValue4;
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer2 = $composer3;
                transactionItem = transaction;
                z = isBangla;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) obj3, ComposableLambdaKt.rememberComposableLambda(408252305, true, new Function2() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda3
                    public final Object invoke(Object obj4, Object obj5) {
                        return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$32(function1, transaction, function0, showConfirmDelete$delegate, isBangla, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-1665980849, true, new Function2() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda4
                    public final Object invoke(Object obj4, Object obj5) {
                        return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$36(showConfirmDelete$delegate, z, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), (Function2) null, ComposableLambdaKt.rememberComposableLambda(554753293, true, new Function2() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda5
                    public final Object invoke(Object obj4, Object obj5) {
                        return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$37(z, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-482363284, true, new Function2() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj4, Object obj5) {
                        return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$38(z, transactionItem, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer2, 1772598, 0, 16276);
            } else {
                transactionItem = transaction;
                z = isBangla;
                $composer2 = $composer3;
                $composer2.startReplaceGroup(-1368703676);
            }
            $composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda7
                public final Object invoke(Object obj4, Object obj5) {
                    return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$39(transactionItem, currency, z, function0, function1, $changed, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final boolean NagadTransactionReceiptDialog$lambda$1(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void NagadTransactionReceiptDialog$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final void NagadTransactionReceiptDialog$shareReceipt(boolean $isBangla, Context context, boolean isExpense, boolean isTransfer, TransactionItem $transaction, Currency $currency, String dateFormatted, String trxId) {
        StringBuilder sb = new StringBuilder();
        sb.append("🧾 *" + ($isBangla ? "TakaPulse ডিজিটাল রসিদ" : "TakaPulse Digital Receipt") + "*\n");
        sb.append("━━━━━━━━━━━━━━━━━━━━\n");
        sb.append("✔ *" + ($isBangla ? "স্ট্যাটাস" : "Status") + ":* " + ($isBangla ? "সফল (Successful)" : "Successful") + "\n");
        sb.append("💰 *" + ($isBangla ? "পরিমাণ" : "Amount") + ":* " + (isExpense ? "-" : isTransfer ? "↔ " : "+") + Currencies.INSTANCE.format($transaction.getAmount(), $currency) + "\n");
        sb.append("🏷️ *" + ($isBangla ? "বিবরণ" : "Title") + ":* " + $transaction.getTitle() + "\n");
        sb.append("📂 *" + ($isBangla ? "ক্যাটাগরি" : "Category") + ":* " + $transaction.getCategoryName() + "\n");
        sb.append("👛 *" + ($isBangla ? "ওয়ালেট" : "Wallet") + ":* " + $transaction.getAccountName());
        if (isTransfer) {
            String toAccountName = $transaction.getToAccountName();
            if (!(toAccountName == null || StringsKt.isBlank(toAccountName))) {
                sb.append(" ➔ " + $transaction.getToAccountName());
            }
        }
        sb.append("\n");
        sb.append("📅 *" + ($isBangla ? "তারিখ ও সময়" : "Date & Time") + ":* " + dateFormatted + "\n");
        sb.append("🆔 *TrxID:* " + trxId + "\n");
        if (!StringsKt.isBlank($transaction.getNote())) {
            sb.append("📝 *" + ($isBangla ? "নোট" : "Note") + ":* " + $transaction.getNote() + "\n");
        }
        sb.append("━━━━━━━━━━━━━━━━━━━━\n");
        sb.append("স্মার্ট মানি ম্যানেজমেন্ট - TakaPulse\n");
        String shareText = sb.toString();
        Intent sendIntent = new Intent();
        sendIntent.setAction("android.intent.action.SEND");
        sendIntent.putExtra("android.intent.extra.TEXT", shareText);
        sendIntent.setType("text/plain");
        Intent chooser = Intent.createChooser(sendIntent, $isBangla ? "রসিদ শেয়ার করুন" : "Share Receipt");
        SafeActivityLauncher safeActivityLauncher = SafeActivityLauncher.INSTANCE;
        Intrinsics.checkNotNull(chooser);
        SafeActivityLauncher.launchSafely$default(safeActivityLauncher, context, chooser, (String) null, 4, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0ae3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0b16  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0bf5  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0e2e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0e3a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0e6c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0f4a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x101d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x10ec  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x102f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0f5c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0e82 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0e3e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0bf8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0b2c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0ae7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0980  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x08ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0862  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x073c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x085c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0895  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0ad7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadTransactionReceiptDialog$lambda$26(kotlin.jvm.functions.Function0 r208, final boolean r209, final boolean r210, final boolean r211, final com.example.model.TransactionItem r212, final com.example.model.Currency r213, long r214, final java.lang.String r216, final java.lang.String r217, final java.lang.String r218, final android.content.Context r219, final androidx.compose.runtime.MutableState r220, androidx.compose.runtime.Composer r221, int r222) {
        /*
            Method dump skipped, instructions count: 4338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$26(kotlin.jvm.functions.Function0, boolean, boolean, boolean, com.example.model.TransactionItem, com.example.model.Currency, long, java.lang.String, java.lang.String, java.lang.String, android.content.Context, androidx.compose.runtime.MutableState, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0191  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$13(boolean r83, androidx.compose.runtime.Composer r84, int r85) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$13(boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$15(boolean r44, java.lang.String r45, com.example.model.TransactionItem r46, boolean r47, java.lang.String r48, java.lang.String r49, androidx.compose.runtime.Composer r50, int r51) {
        /*
            Method dump skipped, instructions count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$15(boolean, java.lang.String, com.example.model.TransactionItem, boolean, java.lang.String, java.lang.String, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$17$lambda$16(MutableState $showConfirmDelete$delegate) {
        NagadTransactionReceiptDialog$lambda$2($showConfirmDelete$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$18(boolean $isBangla, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C335@15884L226,340@16139L39,341@16207L172:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(611493597, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NagadTransactionReceiptDialog.kt:335)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            TextKt.Text--4IGK_g($isBangla ? "মুছুন" : "Delete", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$20$lambda$19(boolean $isBangla, Context $context, boolean $isExpense, boolean $isTransfer, TransactionItem $transaction, Currency $currency, String $dateFormatted, String $trxId) {
        NagadTransactionReceiptDialog$shareReceipt($isBangla, $context, $isExpense, $isTransfer, $transaction, $currency, $dateFormatted, $trxId);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$26$lambda$25$lambda$24$lambda$23$lambda$22$lambda$21(boolean $isBangla, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C356@16893L225,361@17147L39,362@17215L181:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(869825499, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NagadTransactionReceiptDialog.kt:356)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, $composer, 432, 8);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6)), $composer, 6);
            TextKt.Text--4IGK_g($isBangla ? "রসিদ শেয়ার" : "Share Slip", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$28$lambda$27(MutableState $showConfirmDelete$delegate) {
        NagadTransactionReceiptDialog$lambda$2($showConfirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$37(boolean $isBangla, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C377@17644L168:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(554753293, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous> (NagadTransactionReceiptDialog.kt:377)");
            }
            TextKt.Text--4IGK_g($isBangla ? "লেনদেনটি মুছে ফেলতে চান?" : "Delete Transaction?", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 196608, 0, 131038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$38(boolean $isBangla, TransactionItem $transaction, Composer $composer, int $changed) {
        String str;
        ComposerKt.sourceInformation($composer, "C383@17865L330:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-482363284, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous> (NagadTransactionReceiptDialog.kt:383)");
            }
            if ($isBangla) {
                str = "\"" + $transaction.getTitle() + "\" মুছে ফেললে আপনার সংশ্লিষ্ট ওয়ালেটের ব্যালেন্স আগের অবস্থায় ফিরে যাবে।";
            } else {
                str = "Deleting \"" + $transaction.getTitle() + "\" will safely revert its balance effect on the linked wallet.";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$32(final Function1 $onDelete, final TransactionItem $transaction, final Function0 $onDismiss, final MutableState $showConfirmDelete$delegate, final boolean $isBangla, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C392@18295L155,397@18496L49,398@18564L98,391@18257L405:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(408252305, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous> (NagadTransactionReceiptDialog.kt:391)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1488443116, "CC(remember):NagadTransactionReceiptDialog.kt#9igjgp");
            boolean changed = $composer.changed($onDelete) | $composer.changedInstance($transaction) | $composer.changed($onDismiss);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda14
                    public final Object invoke() {
                        return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$32$lambda$30$lambda$29($onDelete, $transaction, $onDismiss, $showConfirmDelete$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.Button((Function0) obj, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getCrimsonRedNegative(), 0L, 0L, 0L, $composer, (ButtonDefaults.$stable << 12) | 6, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-2097779295, true, new Function3() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda15
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$32$lambda$31($isBangla, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306368, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$32$lambda$30$lambda$29(Function1 $onDelete, TransactionItem $transaction, Function0 $onDismiss, MutableState $showConfirmDelete$delegate) {
        NagadTransactionReceiptDialog$lambda$2($showConfirmDelete$delegate, false);
        $onDelete.invoke($transaction);
        $onDismiss.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$32$lambda$31(boolean $isBangla, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C399@18586L58:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2097779295, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous>.<anonymous> (NagadTransactionReceiptDialog.kt:399)");
            }
            TextKt.Text--4IGK_g($isBangla ? "হ্যাঁ, মুছে ফেলুন" : "Yes, Delete", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$36(final MutableState $showConfirmDelete$delegate, final boolean $isBangla, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C403@18745L29,403@18776L81,403@18724L133:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1665980849, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous> (NagadTransactionReceiptDialog.kt:403)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, 1015206796, "CC(remember):NagadTransactionReceiptDialog.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda16
                    public final Object invoke() {
                        return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$36$lambda$34$lambda$33($showConfirmDelete$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.TextButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1176252238, true, new Function3() { // from class: com.example.ui.components.NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return NagadTransactionReceiptDialogKt.NagadTransactionReceiptDialog$lambda$36$lambda$35($isBangla, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$36$lambda$34$lambda$33(MutableState $showConfirmDelete$delegate) {
        NagadTransactionReceiptDialog$lambda$2($showConfirmDelete$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit NagadTransactionReceiptDialog$lambda$36$lambda$35(boolean $isBangla, RowScope $this$TextButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$TextButton, "$this$TextButton");
        ComposerKt.sourceInformation($composer, "C404@18798L41:NagadTransactionReceiptDialog.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1176252238, $changed, -1, "com.example.ui.components.NagadTransactionReceiptDialog.<anonymous>.<anonymous> (NagadTransactionReceiptDialog.kt:404)");
            }
            TextKt.Text--4IGK_g($isBangla ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void ReceiptRow(final java.lang.String r82, final java.lang.String r83, boolean r84, androidx.compose.runtime.Composer r85, final int r86, final int r87) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.NagadTransactionReceiptDialogKt.ReceiptRow(java.lang.String, java.lang.String, boolean, androidx.compose.runtime.Composer, int, int):void");
    }
}
