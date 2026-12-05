package com.example.ui.components;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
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
import androidx.compose.material.icons.filled.CloudDoneKt;
import androidx.compose.material.icons.filled.CloudUploadKt;
import androidx.compose.material.icons.filled.DescriptionKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.Inventory2Kt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.RestoreKt;
import androidx.compose.material.icons.filled.SaveAltKt;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ModalBottomSheetProperties;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.RadioButtonColors;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.model.AccountItem;
import com.example.model.BudgetItem;
import com.example.model.DebtItem;
import com.example.model.RecurringTransactionItem;
import com.example.model.TransactionItem;
import com.example.ui.theme.ColorKt;
import com.example.util.BackupDataBundle;
import com.example.util.BackupManager;
import com.example.util.BackupStats;
import com.example.util.LocalSnapshotItem;
import com.example.util.SafeActivityLauncher;
import com.example.viewmodel.TakaPulseViewModel;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

@Metadata(d1 = {"\u0000r\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a]\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a9\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u001d¨\u0006\u001e²\u0006\n\u0010\u001f\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020\u000eX\u008a\u0084\u0002²\u0006\u0010\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00190$X\u008a\u0084\u0002²\u0006\u0010\u0010%\u001a\b\u0012\u0004\u0012\u00020&0$X\u008a\u0084\u0002²\u0006\u0010\u0010'\u001a\b\u0012\u0004\u0012\u00020(0$X\u008a\u0084\u0002²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020*0$X\u008a\u0084\u0002²\u0006\u0010\u0010+\u001a\b\u0012\u0004\u0012\u00020,0$X\u008a\u0084\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020.0$X\u008a\u0084\u0002²\u0006\n\u0010/\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u00100\u001a\u0004\u0018\u00010\u000eX\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\f\u00102\u001a\u0004\u0018\u000103X\u008a\u008e\u0002²\u0006\n\u00104\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u00105\u001a\u00020\u0013X\u008a\u008e\u0002"}, d2 = {"BackupRestoreModal", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onDismiss", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BackupActionCard", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "iconTint", "Landroidx/compose/ui/graphics/Color;", "iconBg", "title", "", "description", "badge", "badgeColor", "enabled", "", "onClick", "BackupActionCard-oU-KxvU", "(Landroidx/compose/ui/graphics/vector/ImageVector;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "SnapshotItemRow", "snapshot", "Lcom/example/util/LocalSnapshotItem;", "isBn", "onRestore", "onDelete", "(Lcom/example/util/LocalSnapshotItem;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "currentLang", "lastBackupTime", "", "lastBackupType", "localSnapshots", "", "accounts", "Lcom/example/model/AccountItem;", "transactions", "Lcom/example/model/TransactionItem;", "budgets", "Lcom/example/model/BudgetItem;", "debts", "Lcom/example/model/DebtItem;", "recurringList", "Lcom/example/model/RecurringTransactionItem;", "isProcessing", "statusMessage", "isError", "pendingRestoreBundle", "Lcom/example/util/BackupDataBundle;", "showRestoreConfirmDialog", "restoreOverwriteMode"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class BackupRestoreModalKt {
    /* renamed from: BackupActionCard-oU-KxvU, reason: not valid java name */
    public static final void m76BackupActionCardoUKxvU(final ImageVector imageVector, final long j, final long j2, final String str, final String str2, final String str3, final long j3, final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        boolean z2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(imageVector, "icon");
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "description");
        Intrinsics.checkNotNullParameter(str3, "badge");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Composer startRestartGroup = composer.startRestartGroup(-823159174);
        ComposerKt.sourceInformation(startRestartGroup, "C(BackupActionCard)P(4,6:c#ui.graphics.Color,5:c#ui.graphics.Color,8,2!1,1:c#ui.graphics.Color)698@34480L11,698@34438L62,699@34535L38,704@34777L11,705@34857L2167,696@34359L2665:BackupRestoreModal.kt#qonjpd");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(j2) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changed(str) ? 2048 : UserVerificationMethods.USER_VERIFY_ALL;
        }
        if ((i & 24576) == 0) {
            i2 |= startRestartGroup.changed(str2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= startRestartGroup.changed(str3) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= startRestartGroup.changed(j3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            z2 = z;
            i2 |= startRestartGroup.changed(z2) ? 8388608 : 4194304;
        } else {
            z2 = z;
        }
        if ((100663296 & i) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) == 38347922 && startRestartGroup.getSkipping()) {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-823159174, i2, -1, "com.example.ui.components.BackupActionCard (BackupRestoreModal.kt:695)");
            }
            CardKt.Card(BorderKt.border-xT4_qwU(ClickableKt.clickable-XHw0xAI$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f))), z2, (String) null, (Role) null, function0, 6, (Object) null), Dp.constructor-impl(1.0f), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(startRestartGroup, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f))), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(18.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme(startRestartGroup, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, startRestartGroup, CardDefaults.$stable << 12, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(1.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, startRestartGroup, (CardDefaults.$stable << 18) | 6, 62), (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(1185779308, true, new Function3(j2, imageVector, j, str2, str, j3, str3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda44
                public final long f$0;
                public final ImageVector f$1;
                public final long f$2;
                public final String f$3;
                public final String f$4;
                public final long f$5;
                public final String f$6;

                {
                    this.f$0 = j2;
                    this.f$1 = imageVector;
                    this.f$2 = j;
                    this.f$3 = str2;
                    this.f$4 = str;
                    this.f$5 = j3;
                    this.f$6 = str3;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupActionCard_oU_KxvU$lambda$109(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, 196608, 16);
            composer2 = startRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2(imageVector, j, j2, str, str2, str3, j3, z, function0, i) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda45
                public final ImageVector f$0;
                public final long f$1;
                public final long f$2;
                public final String f$3;
                public final String f$4;
                public final String f$5;
                public final long f$6;
                public final boolean f$7;
                public final Function0 f$8;
                public final int f$9;

                {
                    this.f$0 = imageVector;
                    this.f$1 = j;
                    this.f$2 = j2;
                    this.f$3 = str;
                    this.f$4 = str2;
                    this.f$5 = str3;
                    this.f$6 = j3;
                    this.f$7 = z;
                    this.f$8 = function0;
                    this.f$9 = i;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.BackupActionCard_oU_KxvU$lambda$110(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupActionCard_oU_KxvU$lambda$109(long j, ImageVector imageVector, long j2, String str, String str2, final long j3, final String str3, ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C706@34867L2151:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1185779308, i, -1, "com.example.ui.components.BackupActionCard.<anonymous> (BackupRestoreModal.kt:706)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -418360753, "C712@35052L451,727@35517L40,729@35571L1437:BackupRestoreModal.kt#qonjpd");
            Modifier modifier2 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(44.0f)), RoundedCornerShapeKt.getCircleShape()), j, (Shape) null, 2, (Object) null);
            Alignment center = Alignment.Companion.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.set-impl(composer3, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 201173190, "C719@35290L199:BackupRestoreModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(imageVector, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), j2, composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(14.0f)), composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Updater.set-impl(composer4, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer4, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -155355225, "C730@35628L1004,751@36650L40,755@36796L10,756@36860L11,753@36708L286:BackupRestoreModal.kt#qonjpd");
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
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
            Updater.set-impl(composer5, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1538821705, "C733@35792L10,734@35899L11,731@35702L310,737@36033L39,741@36245L369,738@36093L521:BackupRestoreModal.kt#qonjpd");
            TextStyle textStyle = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyLarge(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null);
            TextKt.Text--4IGK_g(str2, rowScope2.weight(Modifier.Companion, 1.0f, false), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, textStyle, composer, 0, 0, 65528);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(6.0f)), Color.copy-wmQWz5c$default(j3, 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1139894715, true, new Function2(str3, j3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda11
                public final String f$0;
                public final long f$1;

                {
                    this.f$0 = str3;
                    this.f$1 = j3;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.BackupActionCard_oU_KxvU$lambda$109$lambda$108$lambda$107$lambda$106$lambda$105(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582912, 121);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), composer, 6);
            TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 3120, 55290);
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
    public static final Unit BackupActionCard_oU_KxvU$lambda$109$lambda$108$lambda$107$lambda$106$lambda$105(String str, long j, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C744@36369L10,742@36271L321:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1139894715, i, -1, "com.example.ui.components.BackupActionCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:742)");
            }
            TextKt.Text--4IGK_g(str, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(6.0f), Dp.constructor-impl(2.0f)), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupActionCard_oU_KxvU$lambda$110(ImageVector imageVector, long j, long j2, String str, String str2, String str3, long j3, boolean z, Function0 function0, int i, Composer composer, int i2) {
        m76BackupActionCardoUKxvU(imageVector, j, j2, str, str2, str3, j3, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void BackupRestoreModal(final TakaPulseViewModel takaPulseViewModel, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        final Context context;
        Object obj;
        final MutableState mutableState;
        final boolean z;
        final CoroutineScope coroutineScope;
        final TakaPulseViewModel takaPulseViewModel2;
        final MutableState mutableState2;
        Intrinsics.checkNotNullParameter(takaPulseViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(function0, "onDismiss");
        Composer startRestartGroup = composer.startRestartGroup(1848036235);
        ComposerKt.sourceInformation(startRestartGroup, "C(BackupRestoreModal)P(1)109@4919L59,110@5010L7,111@5043L24,113@5122L29,116@5239L29,117@5320L29,118@5401L29,120@5471L29,121@5548L29,122@5615L29,123@5678L29,124@5765L29,126@5820L34,127@5880L42,128@5942L34,131@6039L52,132@6128L34,133@6195L33,141@6624L359,139@6505L478,156@7156L1016,154@7057L1115,180@8199L53,180@8178L74,187@8386L11,189@8482L16549,184@8258L16773:BackupRestoreModal.kt#qonjpd");
        if ((i & 6) == 0) {
            i2 = i | (startRestartGroup.changedInstance(takaPulseViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 19) == 18 && startRestartGroup.getSkipping()) {
            startRestartGroup.skipToGroupEnd();
            takaPulseViewModel2 = takaPulseViewModel;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1848036235, i3, -1, "com.example.ui.components.BackupRestoreModal (BackupRestoreModal.kt:108)");
            }
            SheetState rememberModalBottomSheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) null, startRestartGroup, 6, 2);
            CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            Context context2 = (Context) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -954367824, "CC(remember):Effects.kt#9igjgp");
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, startRestartGroup));
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            CoroutineScope coroutineScope2 = ((CompositionScopedCoroutineScopeCanceller) rememberedValue).getCoroutineScope();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            boolean areEqual = Intrinsics.areEqual(BackupRestoreModal$lambda$0(FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getCurrentLanguageCode(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7)), "bn");
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getLastBackupTime(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            final State collectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getLastBackupType(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            final State collectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getLocalSnapshots(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getAccounts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            final State collectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getTransactions(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getBudgets(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getDebts(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            FlowExtKt.collectAsStateWithLifecycle(takaPulseViewModel.getRecurringTransactions(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, startRestartGroup, 0, 7);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141362637, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141364565, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            final MutableState mutableState4 = (MutableState) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141366541, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue4 = startRestartGroup.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                rememberedValue4 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            final MutableState mutableState5 = (MutableState) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141369663, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue5 = startRestartGroup.rememberedValue();
            if (rememberedValue5 == Composer.Companion.getEmpty()) {
                rememberedValue5 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                startRestartGroup.updateRememberedValue(rememberedValue5);
            }
            final MutableState mutableState6 = (MutableState) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141372493, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue6 = startRestartGroup.rememberedValue();
            if (rememberedValue6 == Composer.Companion.getEmpty()) {
                rememberedValue6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                startRestartGroup.updateRememberedValue(rememberedValue6);
            }
            final MutableState mutableState7 = (MutableState) rememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141374636, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue7 = startRestartGroup.rememberedValue();
            if (rememberedValue7 == Composer.Companion.getEmpty()) {
                rememberedValue7 = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy) null, 2, (Object) null);
                startRestartGroup.updateRememberedValue(rememberedValue7);
            }
            final MutableState mutableState8 = (MutableState) rememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final String str = "TakaPulse_Backup_" + new SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(new Date()) + ".json";
            ActivityResultContract createDocument = new ActivityResultContracts.CreateDocument("application/json");
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141388690, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(takaPulseViewModel);
            boolean changedInstance2 = startRestartGroup.changedInstance(context2);
            Object rememberedValue8 = startRestartGroup.rememberedValue();
            if ((changedInstance || changedInstance2) || rememberedValue8 == Composer.Companion.getEmpty()) {
                context = context2;
                obj = new Function1(takaPulseViewModel, context, mutableState3, mutableState5, mutableState4) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda29
                    public final TakaPulseViewModel f$0;
                    public final Context f$1;
                    public final MutableState f$2;
                    public final MutableState f$3;
                    public final MutableState f$4;

                    {
                        this.f$0 = takaPulseViewModel;
                        this.f$1 = context;
                        this.f$2 = mutableState3;
                        this.f$3 = mutableState5;
                        this.f$4 = mutableState4;
                    }

                    public final Object invoke(Object obj2) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$29$lambda$28(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Uri) obj2);
                    }
                };
                mutableState = mutableState4;
                startRestartGroup.updateRememberedValue(obj);
            } else {
                context = context2;
                obj = rememberedValue8;
                mutableState = mutableState4;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(createDocument, (Function1) obj, startRestartGroup, 0);
            ActivityResultContract openDocument = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141406371, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance3 = startRestartGroup.changedInstance(coroutineScope2);
            boolean changedInstance4 = startRestartGroup.changedInstance(context);
            boolean changed = startRestartGroup.changed(areEqual);
            Object rememberedValue9 = startRestartGroup.rememberedValue();
            if (((changedInstance3 | changedInstance4) || changed) || rememberedValue9 == Composer.Companion.getEmpty()) {
                final Context context3 = context;
                z = areEqual;
                final MutableState mutableState9 = mutableState;
                coroutineScope = coroutineScope2;
                rememberedValue9 = new Function1(coroutineScope, mutableState3, context3, z, mutableState6, mutableState7, mutableState5, mutableState9) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda30
                    public final CoroutineScope f$0;
                    public final MutableState f$1;
                    public final Context f$2;
                    public final boolean f$3;
                    public final MutableState f$4;
                    public final MutableState f$5;
                    public final MutableState f$6;
                    public final MutableState f$7;

                    {
                        this.f$0 = coroutineScope;
                        this.f$1 = mutableState3;
                        this.f$2 = context3;
                        this.f$3 = z;
                        this.f$4 = mutableState6;
                        this.f$5 = mutableState7;
                        this.f$6 = mutableState5;
                        this.f$7 = mutableState9;
                    }

                    public final Object invoke(Object obj2) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$31$lambda$30(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Uri) obj2);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue9);
            } else {
                z = areEqual;
                coroutineScope = coroutineScope2;
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            final ManagedActivityResultLauncher rememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) rememberedValue9, startRestartGroup, 0);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141438784, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance5 = startRestartGroup.changedInstance(takaPulseViewModel);
            boolean changedInstance6 = startRestartGroup.changedInstance(context);
            BackupRestoreModalKt$BackupRestoreModal$1$1 rememberedValue10 = startRestartGroup.rememberedValue();
            if ((changedInstance5 | changedInstance6) || rememberedValue10 == Composer.Companion.getEmpty()) {
                rememberedValue10 = new BackupRestoreModalKt$BackupRestoreModal$1$1(takaPulseViewModel, context, null);
                startRestartGroup.updateRememberedValue(rememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2) rememberedValue10, startRestartGroup, 6);
            final CoroutineScope coroutineScope3 = coroutineScope;
            final Context context4 = context;
            final boolean z2 = z;
            final MutableState mutableState10 = mutableState;
            ModalBottomSheetKt.ModalBottomSheet-dYc4hso(function0, (Modifier) null, rememberModalBottomSheetState, 0.0f, RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(Dp.constructor-impl(24.0f), Dp.constructor-impl(24.0f), 0.0f, 0.0f, 12, (Object) null), MaterialTheme.INSTANCE.getColorScheme(startRestartGroup, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0.0f, 0L, (Function2) null, (Function2) null, (ModalBottomSheetProperties) null, ComposableLambdaKt.rememberComposableLambda(2088291560, true, new Function3(z2, takaPulseViewModel, context4, rememberLauncherForActivityResult, str, collectAsStateWithLifecycle3, rememberLauncherForActivityResult2, coroutineScope3, function0, collectAsStateWithLifecycle, collectAsStateWithLifecycle2, collectAsStateWithLifecycle4, mutableState, mutableState5, mutableState3, mutableState6, mutableState7) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda31
                public final boolean f$0;
                public final TakaPulseViewModel f$1;
                public final State f$10;
                public final State f$11;
                public final MutableState f$12;
                public final MutableState f$13;
                public final MutableState f$14;
                public final MutableState f$15;
                public final MutableState f$16;
                public final Context f$2;
                public final ManagedActivityResultLauncher f$3;
                public final String f$4;
                public final State f$5;
                public final ManagedActivityResultLauncher f$6;
                public final CoroutineScope f$7;
                public final Function0 f$8;
                public final State f$9;

                {
                    this.f$0 = z2;
                    this.f$1 = takaPulseViewModel;
                    this.f$2 = context4;
                    this.f$3 = rememberLauncherForActivityResult;
                    this.f$4 = str;
                    this.f$5 = collectAsStateWithLifecycle3;
                    this.f$6 = rememberLauncherForActivityResult2;
                    this.f$7 = coroutineScope3;
                    this.f$8 = function0;
                    this.f$9 = collectAsStateWithLifecycle;
                    this.f$10 = collectAsStateWithLifecycle2;
                    this.f$11 = collectAsStateWithLifecycle4;
                    this.f$12 = mutableState;
                    this.f$13 = mutableState5;
                    this.f$14 = mutableState3;
                    this.f$15 = mutableState6;
                    this.f$16 = mutableState7;
                }

                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, this.f$14, this.f$15, this.f$16, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, startRestartGroup, 54), startRestartGroup, (i3 >> 3) & 14, 384, 4042);
            if (!BackupRestoreModal$lambda$22(mutableState7) || BackupRestoreModal$lambda$19(mutableState6) == null) {
                takaPulseViewModel2 = takaPulseViewModel;
                startRestartGroup = startRestartGroup;
                startRestartGroup.startReplaceGroup(1951956823);
            } else {
                startRestartGroup.startReplaceGroup(1977179818);
                ComposerKt.sourceInformation(startRestartGroup, "521@25243L36,637@31918L1982,675@33930L172,538@25914L251,545@26186L5702,520@25199L8913");
                final BackupDataBundle BackupRestoreModal$lambda$19 = BackupRestoreModal$lambda$19(mutableState6);
                Intrinsics.checkNotNull(BackupRestoreModal$lambda$19);
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2141984175, "CC(remember):BackupRestoreModal.kt#9igjgp");
                Object rememberedValue11 = startRestartGroup.rememberedValue();
                if (rememberedValue11 == Composer.Companion.getEmpty()) {
                    mutableState2 = mutableState7;
                    rememberedValue11 = new Function0(mutableState2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda32
                        public final MutableState f$0;

                        {
                            this.f$0 = mutableState2;
                        }

                        public final Object invoke() {
                            return BackupRestoreModalKt.BackupRestoreModal$lambda$74$lambda$73(this.f$0);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue11);
                } else {
                    mutableState2 = mutableState7;
                }
                Function0 function02 = (Function0) rememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                takaPulseViewModel2 = takaPulseViewModel;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(function02, ComposableLambdaKt.rememberComposableLambda(900372510, true, new Function2(takaPulseViewModel, BackupRestoreModal$lambda$19, z2, context4, mutableState2, mutableState3, mutableState8, mutableState5, mutableState10) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda34
                    public final TakaPulseViewModel f$0;
                    public final BackupDataBundle f$1;
                    public final boolean f$2;
                    public final Context f$3;
                    public final MutableState f$4;
                    public final MutableState f$5;
                    public final MutableState f$6;
                    public final MutableState f$7;
                    public final MutableState f$8;

                    {
                        this.f$0 = takaPulseViewModel;
                        this.f$1 = BackupRestoreModal$lambda$19;
                        this.f$2 = z2;
                        this.f$3 = context4;
                        this.f$4 = mutableState2;
                        this.f$5 = mutableState3;
                        this.f$6 = mutableState8;
                        this.f$7 = mutableState5;
                        this.f$8 = mutableState10;
                    }

                    public final Object invoke(Object obj2, Object obj3) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$81(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(359943004, true, new Function2(mutableState2, z2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda35
                    public final MutableState f$0;
                    public final boolean f$1;

                    {
                        this.f$0 = mutableState2;
                        this.f$1 = z2;
                    }

                    public final Object invoke(Object obj2, Object obj3) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$85(this.f$0, this.f$1, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), ComposableSingletons$BackupRestoreModalKt.INSTANCE.m80getLambda$2057755397$app(), ComposableLambdaKt.rememberComposableLambda(-180486502, true, new Function2(z2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda36
                    public final boolean f$0;

                    {
                        this.f$0 = z2;
                    }

                    public final Object invoke(Object obj2, Object obj3) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$86(this.f$0, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1696782393, true, new Function2(z2, BackupRestoreModal$lambda$19, mutableState8) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda37
                    public final boolean f$0;
                    public final BackupDataBundle f$1;
                    public final MutableState f$2;

                    {
                        this.f$0 = z2;
                        this.f$1 = BackupRestoreModal$lambda$19;
                        this.f$2 = mutableState8;
                    }

                    public final Object invoke(Object obj2, Object obj3) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$102(this.f$0, this.f$1, this.f$2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, startRestartGroup, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, startRestartGroup, 1797174, 0, 16260);
                startRestartGroup = startRestartGroup;
            }
            startRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2(takaPulseViewModel2, function0, i) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda38
                public final TakaPulseViewModel f$0;
                public final Function0 f$1;
                public final int f$2;

                {
                    this.f$0 = takaPulseViewModel2;
                    this.f$1 = function0;
                    this.f$2 = i;
                }

                public final Object invoke(Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$103(this.f$0, this.f$1, this.f$2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final String BackupRestoreModal$lambda$0(State<String> state) {
        return (String) state.getValue();
    }

    private static final long BackupRestoreModal$lambda$1(State<Long> state) {
        return ((Number) state.getValue()).longValue();
    }

    private static final boolean BackupRestoreModal$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$102(final boolean z, final BackupDataBundle backupDataBundle, final MutableState mutableState, Composer composer, int i) {
        final MutableState mutableState2;
        ComposerKt.sourceInformation(composer, "C546@26204L5670:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1696782393, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous> (BackupRestoreModal.kt:546)");
            }
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 708227356, "C549@26431L10,547@26284L225,554@26645L11,556@26773L1636,552@26531L1878,574@28431L40,577@28644L10,575@28492L233,585@28985L31,581@28792L1507,613@30553L32,609@30360L1496:BackupRestoreModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "ব্যাকআপ ফাইলের সারাংশ:" : "Backup File Summary:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1960201976, true, new Function2(z, backupDataBundle) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda22
                public final boolean f$0;
                public final BackupDataBundle f$1;

                {
                    this.f$0 = z;
                    this.f$1 = backupDataBundle;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$102$lambda$101$lambda$88(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 120);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "পুনরুদ্ধার পদ্ধতি বেছে নিন:" : "Select Restore Mode:", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            Modifier clip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10.0f)));
            ComposerKt.sourceInformationMarkerStart(composer, -669809726, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                mutableState2 = mutableState;
                rememberedValue = new Function0(mutableState2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda33
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState2;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$102$lambda$101$lambda$90$lambda$89(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            } else {
                mutableState2 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifier2 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClickableKt.clickable-XHw0xAI$default(clip, false, (String) null, (Role) null, (Function0) rememberedValue, 7, (Object) null), BackupRestoreModal$lambda$25(mutableState2) ? Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1889370391, "C592@29416L31,590@29304L169,594@29498L39,595@29562L715:BackupRestoreModal.kt#qonjpd");
            boolean BackupRestoreModal$lambda$25 = BackupRestoreModal$lambda$25(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composer, 199497406, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                rememberedValue2 = new Function0(mutableState2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda40
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState2;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$102$lambda$101$lambda$94$lambda$92$lambda$91(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadioButtonKt.RadioButton(BackupRestoreModal$lambda$25, (Function0) rememberedValue2, (Modifier) null, false, (RadioButtonColors) null, (MutableInteractionSource) null, composer, 48, 60);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash3 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifier3);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1619467218, "C598@29781L10,596@29599L272,602@30116L10,603@30193L11,600@29900L351:BackupRestoreModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "সম্পূর্ণ প্রতিস্থাপন (Replace All)" : "Clean Replace (Recommended)", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g(z ? "বর্তমান ডাটা মুছে ব্যাকআপ ফাইল হুবহু সেট করবে" : "Wipes current data and loads exact backup snapshot", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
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
            Modifier clip2 = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(10.0f)));
            ComposerKt.sourceInformationMarkerStart(composer, -669759549, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue3 = composer.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                rememberedValue3 = new Function0(mutableState) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda41
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$102$lambda$101$lambda$96$lambda$95(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifier4 = PaddingKt.padding-3ABfNKs(BackgroundKt.background-bw27NRU$default(ClickableKt.clickable-XHw0xAI$default(clip2, false, (String) null, (Role) null, (Function0) rememberedValue3, 7, (Object) null), !BackupRestoreModal$lambda$25(mutableState) ? Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.1f, 0.0f, 0.0f, 0.0f, 14, (Object) null) : Color.Companion.getTransparent-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(8.0f));
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash4 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifier4);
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
            Updater.set-impl(composer5, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -954846725, "C620@30987L32,618@30874L171,622@31070L39,623@31134L700:BackupRestoreModal.kt#qonjpd");
            boolean BackupRestoreModal$lambda$252 = BackupRestoreModal$lambda$25(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -723535480, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue4 = composer.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                rememberedValue4 = new Function0(mutableState) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda42
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$102$lambda$101$lambda$100$lambda$98$lambda$97(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadioButtonKt.RadioButton(!BackupRestoreModal$lambda$252, (Function0) rememberedValue4, (Modifier) null, false, (RadioButtonColors) null, (MutableInteractionSource) null, composer, 48, 60);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier5 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash5 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier5 = ComposedModifierKt.materializeModifier(composer, modifier5);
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
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1392717996, "C626@31343L10,624@31171L262,630@31673L10,631@31750L11,628@31462L346:BackupRestoreModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "মার্জ / সংযুক্ত করুন (Merge & Append)" : "Merge & Append", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g(z ? "বর্তমান ডাটা বজায় রেখে নতুন রেকর্ড যোগ করবে" : "Keeps existing items and inserts backup records", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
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
    public static final Unit BackupRestoreModal$lambda$102$lambda$101$lambda$100$lambda$98$lambda$97(MutableState mutableState) {
        BackupRestoreModal$lambda$26(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$102$lambda$101$lambda$88(boolean z, BackupDataBundle backupDataBundle, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C557@26799L1588:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1960201976, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:557)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f));
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(vertical, Alignment.Companion.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -727398330, "C558@27033L10,558@26922L132,559@27198L10,559@27083L136,560@27358L10,560@27248L131,561@27516L10,561@27408L129,562@27678L10,562@27566L133,563@27858L10,563@27728L151:BackupRestoreModal.kt#qonjpd");
            TextKt.Text--4IGK_g("• " + (z ? "একাউন্ট/ওয়ালেট:" : "Accounts:") + " " + backupDataBundle.getAccounts().size(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g("• " + (z ? "মোট লেনদেন:" : "Transactions:") + " " + backupDataBundle.getTransactions().size(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g("• " + (z ? "ক্যাটাগরি:" : "Categories:") + " " + backupDataBundle.getCategories().size(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g("• " + (z ? "বাজেট প্ল্যান:" : "Budgets:") + " " + backupDataBundle.getBudgets().size(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g("• " + (z ? "ধার/দেনা রেকর্ড:" : "Debts/Loans:") + " " + backupDataBundle.getDebts().size(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
            TextKt.Text--4IGK_g("• " + (z ? "পৌনঃপুনিক বিল:" : "Recurring Bills:") + " " + backupDataBundle.getRecurringTransactions().size(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65534);
            Composer composer3 = composer;
            if (backupDataBundle.getMetadata().getExportedAtFormatted().length() > 0) {
                composer3.startReplaceGroup(-726398891);
                ComposerKt.sourceInformation(composer3, "567@28197L10,568@28278L11,565@27996L335");
                TextKt.Text--4IGK_g("• " + (z ? "ব্যাকআপ তারিখ:" : "Backup Date:") + " " + backupDataBundle.getMetadata().getExportedAtFormatted(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer3, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer3, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
                composer3 = composer;
            } else {
                composer3.startReplaceGroup(-754150556);
            }
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$102$lambda$101$lambda$90$lambda$89(MutableState mutableState) {
        BackupRestoreModal$lambda$26(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$102$lambda$101$lambda$94$lambda$92$lambda$91(MutableState mutableState) {
        BackupRestoreModal$lambda$26(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$102$lambda$101$lambda$96$lambda$95(MutableState mutableState) {
        BackupRestoreModal$lambda$26(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$103(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        BackupRestoreModal(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupRestoreModal$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String BackupRestoreModal$lambda$13(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean BackupRestoreModal$lambda$16(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupRestoreModal$lambda$17(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final BackupDataBundle BackupRestoreModal$lambda$19(MutableState<BackupDataBundle> mutableState) {
        return (BackupDataBundle) ((State) mutableState).getValue();
    }

    private static final String BackupRestoreModal$lambda$2(State<String> state) {
        return (String) state.getValue();
    }

    private static final boolean BackupRestoreModal$lambda$22(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void BackupRestoreModal$lambda$23(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean BackupRestoreModal$lambda$25(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void BackupRestoreModal$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$29$lambda$28(TakaPulseViewModel takaPulseViewModel, final Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, Uri uri) {
        if (uri != null) {
            BackupRestoreModal$lambda$11(mutableState, true);
            takaPulseViewModel.saveBackupToStorageUri(context, uri, new Function2(context, mutableState, mutableState2, mutableState3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda24
                public final Context f$0;
                public final MutableState f$1;
                public final MutableState f$2;
                public final MutableState f$3;

                {
                    this.f$0 = context;
                    this.f$1 = mutableState;
                    this.f$2 = mutableState2;
                    this.f$3 = mutableState3;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$29$lambda$28$lambda$27(this.f$0, this.f$1, this.f$2, this.f$3, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$29$lambda$28$lambda$27(Context context, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        BackupRestoreModal$lambda$11(mutableState, false);
        BackupRestoreModal$lambda$17(mutableState2, !z);
        mutableState3.setValue(str);
        Toast.makeText(context, str, 1).show();
        return Unit.INSTANCE;
    }

    private static final List<LocalSnapshotItem> BackupRestoreModal$lambda$3(State<? extends List<LocalSnapshotItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$31$lambda$30(CoroutineScope coroutineScope, MutableState mutableState, Context context, boolean z, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, Uri uri) {
        if (uri != null) {
            BackupRestoreModal$lambda$11(mutableState, true);
            BuildersKt.launch$default(coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new BackupRestoreModalKt$BackupRestoreModal$openDocLauncher$1$1$1(context, uri, z, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private static final List<AccountItem> BackupRestoreModal$lambda$4(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    private static final List<TransactionItem> BackupRestoreModal$lambda$5(State<? extends List<TransactionItem>> state) {
        return (List) state.getValue();
    }

    private static final List<BudgetItem> BackupRestoreModal$lambda$6(State<? extends List<BudgetItem>> state) {
        return (List) state.getValue();
    }

    private static final List<DebtItem> BackupRestoreModal$lambda$7(State<? extends List<DebtItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72(final boolean z, final TakaPulseViewModel takaPulseViewModel, final Context context, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, final State state, final ManagedActivityResultLauncher managedActivityResultLauncher2, final CoroutineScope coroutineScope, Function0 function0, final State state2, final State state3, final State state4, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, ColumnScope columnScope, Composer composer, int i) {
        long j;
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(columnScope, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C190@8492L16533:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2088291560, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous> (BackupRestoreModal.kt:190)");
            }
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(PaddingKt.padding-VpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(20.0f), 0.0f, 2, (Object) null), 0.0f, 0.0f, 0.0f, Dp.constructor-impl(32.0f), 7, (Object) null);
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
            Composer composer3 = Updater.constructor-impl(composer);
            Updater.set-impl(composer3, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer3, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1764540338, "C197@8696L1881,237@10591L41,242@10782L191,246@11040L2578,240@10687L2931,296@13739L1504,296@13687L1556,327@15257L41,334@15523L8679,329@15312L8890:BackupRestoreModal.kt#qonjpd");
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
            Composer composer4 = Updater.constructor-impl(composer);
            Updater.set-impl(composer4, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer4, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 218944228, "C202@8914L1490,232@10422L141:BackupRestoreModal.kt#qonjpd");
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
            Composer composer5 = Updater.constructor-impl(composer);
            Updater.set-impl(composer5, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer5, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1387053469, "C203@8988L610,217@9619L40,218@9680L706:BackupRestoreModal.kt#qonjpd");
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
            Composer composer6 = Updater.constructor-impl(composer);
            Updater.set-impl(composer6, maybeCachedBoxMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer6, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer6.getInserting() || !Intrinsics.areEqual(composer6.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer6.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer6.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer6, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
            BoxScope boxScope = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -998241707, "C210@9310L266:BackupRestoreModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(CloudUploadKt.getCloudUpload(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), ColorKt.getEmeraldPrimary(), composer, 3504, 0);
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
            Composer composer7 = Updater.constructor-impl(composer);
            Updater.set-impl(composer7, columnMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer7, currentCompositionLocalMap5, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash5 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer7.getInserting() || !Intrinsics.areEqual(composer7.rememberedValue(), Integer.valueOf(currentCompositeKeyHash5))) {
                composer7.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash5));
                composer7.apply(Integer.valueOf(currentCompositeKeyHash5), setCompositeKeyHash5);
            }
            Updater.set-impl(composer7, materializeModifier5, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2022819484, "C221@9869L10,222@9977L11,219@9713L311,226@10238L10,227@10310L11,224@10049L315:BackupRestoreModal.kt#qonjpd");
            TextKt.Text--4IGK_g(z ? "ডাটা ব্যাকআপ ও রিস্টোর" : "Data Backup & Restore", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleLarge(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            TextKt.Text--4IGK_g(z ? "লোকাল স্টোরেজ অথবা গুগল ড্রাইভে সংরক্ষণ" : "Save to Local Storage or Google Drive", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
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
            IconButtonKt.IconButton(function0, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BackupRestoreModalKt.INSTANCE.getLambda$652872977$app(), composer, 196608, 30);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composer, 6);
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16.0f));
            CardDefaults cardDefaults = CardDefaults.INSTANCE;
            if (BackupRestoreModal$lambda$1(state2) > 0) {
                composer.startReplaceGroup(1165352613);
                composer.endReplaceGroup();
                j = Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.08f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            } else {
                composer.startReplaceGroup(1165354724);
                ComposerKt.sourceInformation(composer, "243@10910L11");
                j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
                composer.endReplaceGroup();
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), shape, cardDefaults.cardColors-ro_MJ88(j, 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-863485952, true, new Function3(state2, z, state3, state4) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda16
                public final State f$0;
                public final boolean f$1;
                public final State f$2;
                public final State f$3;

                {
                    this.f$0 = state2;
                    this.f$1 = z;
                    this.f$2 = state3;
                    this.f$3 = state4;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$40(this.f$0, this.f$1, this.f$2, this.f$3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196614, 24);
            AnimatedVisibilityKt.AnimatedVisibility(columnScope2, BackupRestoreModal$lambda$13(mutableState) != null, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-598189350, true, new Function3(mutableState, mutableState2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda17
                public final MutableState f$0;
                public final MutableState f$1;

                {
                    this.f$0 = mutableState;
                    this.f$1 = mutableState2;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$44(this.f$0, this.f$1, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1572870, 30);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), composer, 6);
            Modifier weight = columnScope2.weight(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 1.0f, false);
            Arrangement.Vertical vertical = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1165510137, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changed = composer.changed(z);
            boolean changedInstance = composer.changedInstance(takaPulseViewModel);
            boolean changedInstance2 = composer.changedInstance(context);
            boolean changedInstance3 = composer.changedInstance(managedActivityResultLauncher);
            boolean changed2 = composer.changed(str);
            boolean changed3 = composer.changed(state);
            boolean changedInstance4 = composer.changedInstance(managedActivityResultLauncher2);
            boolean changedInstance5 = composer.changedInstance(coroutineScope);
            Object rememberedValue = composer.rememberedValue();
            if (((changed | changedInstance | changedInstance2 | changedInstance3 | changed2 | changed3 | changedInstance4) || changedInstance5) || rememberedValue == Composer.Companion.getEmpty()) {
                i2 = 6;
                composer2 = composer;
                Function1 function1 = new Function1(z, takaPulseViewModel, context, mutableState3, managedActivityResultLauncher, str, state, mutableState2, mutableState, managedActivityResultLauncher2, coroutineScope, mutableState4, mutableState5) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda18
                    public final boolean f$0;
                    public final TakaPulseViewModel f$1;
                    public final CoroutineScope f$10;
                    public final MutableState f$11;
                    public final MutableState f$12;
                    public final Context f$2;
                    public final MutableState f$3;
                    public final ManagedActivityResultLauncher f$4;
                    public final String f$5;
                    public final State f$6;
                    public final MutableState f$7;
                    public final MutableState f$8;
                    public final ManagedActivityResultLauncher f$9;

                    {
                        this.f$0 = z;
                        this.f$1 = takaPulseViewModel;
                        this.f$2 = context;
                        this.f$3 = mutableState3;
                        this.f$4 = managedActivityResultLauncher;
                        this.f$5 = str;
                        this.f$6 = state;
                        this.f$7 = mutableState2;
                        this.f$8 = mutableState;
                        this.f$9 = managedActivityResultLauncher2;
                        this.f$10 = coroutineScope;
                        this.f$11 = mutableState4;
                        this.f$12 = mutableState5;
                    }

                    public final Object invoke(Object obj) {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, (LazyListScope) obj);
                    }
                };
                composer2.updateRememberedValue(function1);
                rememberedValue = function1;
            } else {
                composer2 = composer;
                i2 = 6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer8 = composer2;
            LazyDslKt.LazyColumn(weight, (LazyListState) null, (PaddingValues) null, false, vertical, (Alignment.Horizontal) null, (FlingBehavior) null, false, (Function1) rememberedValue, composer8, 24576, 238);
            Composer composer9 = composer8;
            if (BackupRestoreModal$lambda$10(mutableState3)) {
                composer9.startReplaceGroup(1779472355);
                ComposerKt.sourceInformation(composer9, "499@24252L41,500@24310L691");
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16.0f)), composer9, i2);
                Modifier fillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                Arrangement.Horizontal center2 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer9, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(center2, centerVertically3, composer9, 54);
                ComposerKt.sourceInformationMarkerStart(composer9, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                int currentCompositeKeyHash6 = ComposablesKt.getCurrentCompositeKeyHash(composer9, 0);
                CompositionLocalMap currentCompositionLocalMap6 = composer9.getCurrentCompositionLocalMap();
                Modifier materializeModifier6 = ComposedModifierKt.materializeModifier(composer9, fillMaxWidth$default2);
                Function0 constructor6 = ComposeUiNode.Companion.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer9, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                if (!(composer9.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer9.startReusableNode();
                if (composer9.getInserting()) {
                    composer9.createNode(constructor6);
                } else {
                    composer9.useNode();
                }
                Composer composer10 = Updater.constructor-impl(composer9);
                Updater.set-impl(composer10, rowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl(composer10, currentCompositionLocalMap6, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 setCompositeKeyHash6 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if (composer10.getInserting() || !Intrinsics.areEqual(composer10.rememberedValue(), Integer.valueOf(currentCompositeKeyHash6))) {
                    composer10.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash6));
                    composer10.apply(Integer.valueOf(currentCompositeKeyHash6), setCompositeKeyHash6);
                }
                Updater.set-impl(composer10, materializeModifier6, ComposeUiNode.Companion.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer9, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                RowScope rowScope3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer9, 1232649911, "C505@24542L78,506@24641L40,509@24873L10,510@24942L11,507@24702L281:BackupRestoreModal.kt#qonjpd");
                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(24.0f)), 0L, Dp.constructor-impl(2.0f), 0L, 0, composer9, 390, 26);
                SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer9, i2);
                TextKt.Text--4IGK_g(z ? "প্রসেস হচ্ছে, অনুগ্রহ করে অপেক্ষা করুন..." : "Processing backup data...", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer9, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer9, MaterialTheme.$stable).getBodyMedium(), composer, 0, 0, 65530);
                composer9 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                composer9.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
                ComposerKt.sourceInformationMarkerEnd(composer9);
            } else {
                composer9.startReplaceGroup(1755407024);
            }
            composer9.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            composer9.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$40(State state, final boolean z, State state2, final State state3, ColumnScope columnScope, Composer composer, int i) {
        long j;
        String str;
        String format;
        StringBuilder sb;
        String str2;
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C247@11058L2546:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-863485952, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:247)");
            }
            Modifier modifier = PaddingKt.padding-3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 1837880208, "C253@11291L366,259@11678L40,260@11739L1197,283@13120L11,284@13162L424,281@13007L579:BackupRestoreModal.kt#qonjpd");
            ImageVector cloudDone = BackupRestoreModal$lambda$1(state) > 0 ? CloudDoneKt.getCloudDone(Icons.INSTANCE.getDefault()) : InfoKt.getInfo(Icons.INSTANCE.getDefault());
            if (BackupRestoreModal$lambda$1(state) > 0) {
                composer.startReplaceGroup(890575370);
                composer.endReplaceGroup();
                j = ColorKt.getEmeraldPrimary();
            } else {
                composer.startReplaceGroup(890576844);
                ComposerKt.sourceInformation(composer, "256@11550L11");
                j = MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU();
                composer.endReplaceGroup();
            }
            IconKt.Icon-ww6aTOc(cloudDone, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(22.0f)), j, composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12.0f)), composer, 6);
            Modifier weight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1677283705, "C268@12349L10,269@12461L11,261@11804L704:BackupRestoreModal.kt#qonjpd");
            if (BackupRestoreModal$lambda$1(state) > 0) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM, yyyy - hh:mm a", Locale.getDefault());
                long BackupRestoreModal$lambda$1 = BackupRestoreModal$lambda$1(state);
                if (z) {
                    format = simpleDateFormat.format(new Date(BackupRestoreModal$lambda$1));
                    sb = new StringBuilder();
                    str2 = "সর্বশেষ ব্যাকআপ: ";
                } else {
                    format = simpleDateFormat.format(new Date(BackupRestoreModal$lambda$1));
                    sb = new StringBuilder();
                    str2 = "Last Backup: ";
                }
                str = sb.append(str2).append(format).toString();
            } else {
                str = z ? "এখনও কোনো ব্যাকআপ নেওয়া হয়নি" : "No backup taken yet";
            }
            TextKt.Text--4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            Composer composer4 = composer;
            if (BackupRestoreModal$lambda$2(state2).length() > 0) {
                composer4.startReplaceGroup(-1676551424);
                ComposerKt.sourceInformation(composer4, "274@12754L10,275@12830L11,272@12596L292");
                TextKt.Text--4IGK_g((z ? "গন্তব্য: " : "Target: ") + BackupRestoreModal$lambda$2(state2), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer4, MaterialTheme.$stable).getBodySmall(), composer, 0, 0, 65530);
                composer4 = composer;
            } else {
                composer4.startReplaceGroup(-1689028676);
            }
            composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            SurfaceKt.Surface-T9BRK9s((Modifier) null, RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(8.0f)), MaterialTheme.INSTANCE.getColorScheme(composer4, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1570976223, true, new Function2(z, state3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda21
                public final boolean f$0;
                public final State f$1;

                {
                    this.f$0 = z;
                    this.f$1 = state3;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$40$lambda$39$lambda$38(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer4, 54), composer4, 12582912, 121);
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
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$40$lambda$39$lambda$38(boolean z, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C287@13337L10,285@13188L376:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1570976223, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:285)");
            }
            TextKt.Text--4IGK_g(BackupRestoreModal$lambda$5(state).size() + " " + (z ? "লেনদেন" : "txns"), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(8.0f), Dp.constructor-impl(4.0f)), ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 432, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$44(MutableState mutableState, final MutableState mutableState2, AnimatedVisibilityScope animatedVisibilityScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(animatedVisibilityScope, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C:BackupRestoreModal.kt#qonjpd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-598189350, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:297)");
        }
        final String BackupRestoreModal$lambda$13 = BackupRestoreModal$lambda$13(mutableState);
        if (BackupRestoreModal$lambda$13 == null) {
            composer.startReplaceGroup(-839536842);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-839536841);
            ComposerKt.sourceInformation(composer, "*304@14148L1063,298@13805L1406");
            SurfaceKt.Surface-T9BRK9s(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(12.0f), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(BackupRestoreModal$lambda$16(mutableState2) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(244892211, true, new Function2(BackupRestoreModal$lambda$13, mutableState2) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda23
                public final String f$0;
                public final MutableState f$1;

                {
                    this.f$0 = BackupRestoreModal$lambda$13;
                    this.f$1 = mutableState2;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$44$lambda$43$lambda$42(this.f$0, this.f$1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 120);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$44$lambda$43$lambda$42(String str, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C305@14174L1015:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(244892211, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:305)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1580135137, "C309@14374L353,315@14756L40,318@14929L10,316@14825L338:BackupRestoreModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(BackupRestoreModal$lambda$16(mutableState) ? WarningKt.getWarning(Icons.INSTANCE.getDefault()) : CheckCircleKt.getCheckCircle(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20.0f)), BackupRestoreModal$lambda$16(mutableState) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), composer, 6);
            TextKt.Text--4IGK_g(str, RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null), BackupRestoreModal$lambda$16(mutableState) ? ColorKt.getCoralExpense() : ColorKt.getMintIncome(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65528);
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
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68(final boolean z, final TakaPulseViewModel takaPulseViewModel, final Context context, final MutableState mutableState, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, final State state, final MutableState mutableState2, final MutableState mutableState3, final ManagedActivityResultLauncher managedActivityResultLauncher2, final CoroutineScope coroutineScope, final MutableState mutableState4, final MutableState mutableState5, LazyListScope lazyListScope) {
        LazyListScope lazyListScope2;
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1058537886, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda7
            public final boolean f$0;

            {
                this.f$0 = z;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$45(this.f$0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1349689223, true, new Function3(z, takaPulseViewModel, context, mutableState) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda8
            public final boolean f$0;
            public final TakaPulseViewModel f$1;
            public final Context f$2;
            public final MutableState f$3;

            {
                this.f$0 = z;
                this.f$1 = takaPulseViewModel;
                this.f$2 = context;
                this.f$3 = mutableState;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$49(this.f$0, this.f$1, this.f$2, this.f$3, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1483276134, true, new Function3(z, managedActivityResultLauncher, str, mutableState) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda9
            public final boolean f$0;
            public final ManagedActivityResultLauncher f$1;
            public final String f$2;
            public final MutableState f$3;

            {
                this.f$0 = z;
                this.f$1 = managedActivityResultLauncher;
                this.f$2 = str;
                this.f$3 = mutableState;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$52(this.f$0, this.f$1, this.f$2, this.f$3, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1616863045, true, new Function3(z, takaPulseViewModel, context, state, mutableState, mutableState2, mutableState3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda10
            public final boolean f$0;
            public final TakaPulseViewModel f$1;
            public final Context f$2;
            public final State f$3;
            public final MutableState f$4;
            public final MutableState f$5;
            public final MutableState f$6;

            {
                this.f$0 = z;
                this.f$1 = takaPulseViewModel;
                this.f$2 = context;
                this.f$3 = state;
                this.f$4 = mutableState;
                this.f$5 = mutableState2;
                this.f$6 = mutableState3;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$56(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1750449956, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda12
            public final boolean f$0;

            {
                this.f$0 = z;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$57(this.f$0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1884036867, true, new Function3(z, managedActivityResultLauncher2, mutableState) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda13
            public final boolean f$0;
            public final ManagedActivityResultLauncher f$1;
            public final MutableState f$2;

            {
                this.f$0 = z;
                this.f$1 = managedActivityResultLauncher2;
                this.f$2 = mutableState;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$60(this.f$0, this.f$1, this.f$2, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        if (BackupRestoreModal$lambda$3(state).isEmpty()) {
            lazyListScope2 = lazyListScope;
        } else {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1954132195, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda14
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$61(this.f$0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
            lazyListScope2 = lazyListScope;
            final List take = CollectionsKt.take(BackupRestoreModal$lambda$3(state), 4);
            final BackupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$1 backupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return m77invoke((LocalSnapshotItem) obj);
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final Void m77invoke(LocalSnapshotItem localSnapshotItem) {
                    return null;
                }
            };
            lazyListScope2.items(take.size(), (Function1) null, new Function1<Integer, Object>(backupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$1, take) { // from class: com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$3
                final Function1 $contentType;
                final List $items;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.$contentType = backupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$1;
                    this.$items = take;
                }

                public final Object invoke(int i) {
                    return this.$contentType.invoke(this.$items.get(i));
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return invoke(((Number) obj).intValue());
                }
            }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>(take, z, coroutineScope, takaPulseViewModel, context, mutableState, mutableState4, mutableState5, mutableState2, mutableState3) { // from class: com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$$inlined$items$default$4
                final Context $context$inlined;
                final CoroutineScope $coroutineScope$inlined;
                final boolean $isBn$inlined;
                final MutableState $isError$delegate$inlined;
                final MutableState $isProcessing$delegate$inlined;
                final List $items;
                final MutableState $pendingRestoreBundle$delegate$inlined;
                final MutableState $showRestoreConfirmDialog$delegate$inlined;
                final MutableState $statusMessage$delegate$inlined;
                final TakaPulseViewModel $viewModel$inlined;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                    this.$items = take;
                    this.$isBn$inlined = z;
                    this.$coroutineScope$inlined = coroutineScope;
                    this.$viewModel$inlined = takaPulseViewModel;
                    this.$context$inlined = context;
                    this.$isProcessing$delegate$inlined = mutableState;
                    this.$pendingRestoreBundle$delegate$inlined = mutableState4;
                    this.$showRestoreConfirmDialog$delegate$inlined = mutableState5;
                    this.$isError$delegate$inlined = mutableState2;
                    this.$statusMessage$delegate$inlined = mutableState3;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    invoke((LazyItemScope) obj, ((Number) obj2).intValue(), (Composer) obj3, ((Number) obj4).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                    int i3;
                    LocalSnapshotItem localSnapshotItem;
                    ComposerKt.sourceInformation(composer, "C152@7074L22:LazyDsl.kt#428nma");
                    if ((i2 & 6) == 0) {
                        i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                    } else {
                        i3 = i2;
                    }
                    if ((i2 & 48) == 0) {
                        i3 |= composer.changed(i) ? 32 : 16;
                    }
                    if ((i3 & 147) == 146 && composer.getSkipping()) {
                        composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                    }
                    LocalSnapshotItem localSnapshotItem2 = (LocalSnapshotItem) this.$items.get(i);
                    composer.startReplaceGroup(755892467);
                    ComposerKt.sourceInformation(composer, "C*444@21461L855,459@22357L156,441@21314L1225:BackupRestoreModal.kt#qonjpd");
                    boolean z2 = this.$isBn$inlined;
                    ComposerKt.sourceInformationMarkerStart(composer, 162935294, "CC(remember):BackupRestoreModal.kt#9igjgp");
                    boolean changedInstance = composer.changedInstance(this.$coroutineScope$inlined);
                    boolean changedInstance2 = composer.changedInstance(localSnapshotItem2);
                    Object rememberedValue = composer.rememberedValue();
                    if ((changedInstance || changedInstance2) || rememberedValue == Composer.Companion.getEmpty()) {
                        localSnapshotItem = localSnapshotItem2;
                        rememberedValue = (Function0) new Function0<Unit>(this.$coroutineScope$inlined, this.$isProcessing$delegate$inlined, localSnapshotItem, this.$pendingRestoreBundle$delegate$inlined, this.$showRestoreConfirmDialog$delegate$inlined, this.$isError$delegate$inlined, this.$statusMessage$delegate$inlined) { // from class: com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$2$1$4$1$8$1$1
                            final CoroutineScope $coroutineScope;
                            final MutableState<Boolean> $isError$delegate;
                            final MutableState<Boolean> $isProcessing$delegate;
                            final MutableState<BackupDataBundle> $pendingRestoreBundle$delegate;
                            final MutableState<Boolean> $showRestoreConfirmDialog$delegate;
                            final LocalSnapshotItem $snapshot;
                            final MutableState<String> $statusMessage$delegate;

                            /* JADX INFO: Access modifiers changed from: package-private */
                            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
                            @DebugMetadata(c = "com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$2$1$4$1$8$1$1$1", f = "BackupRestoreModal.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                            /* renamed from: com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$2$1$4$1$8$1$1$1, reason: invalid class name */
                            /* loaded from: /tmp/apk_res/resources/classes10.dex */
                            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final MutableState<Boolean> $isError$delegate;
                                final MutableState<Boolean> $isProcessing$delegate;
                                final MutableState<BackupDataBundle> $pendingRestoreBundle$delegate;
                                final MutableState<Boolean> $showRestoreConfirmDialog$delegate;
                                final LocalSnapshotItem $snapshot;
                                final MutableState<String> $statusMessage$delegate;
                                int label;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(LocalSnapshotItem localSnapshotItem, MutableState<Boolean> mutableState, MutableState<BackupDataBundle> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.$snapshot = localSnapshotItem;
                                    this.$isProcessing$delegate = mutableState;
                                    this.$pendingRestoreBundle$delegate = mutableState2;
                                    this.$showRestoreConfirmDialog$delegate = mutableState3;
                                    this.$isError$delegate = mutableState4;
                                    this.$statusMessage$delegate = mutableState5;
                                }

                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new AnonymousClass1(this.$snapshot, this.$isProcessing$delegate, this.$pendingRestoreBundle$delegate, this.$showRestoreConfirmDialog$delegate, this.$isError$delegate, this.$statusMessage$delegate, continuation);
                                }

                                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
                                }

                                public final Object invokeSuspend(Object obj) {
                                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0:
                                            ResultKt.throwOnFailure(obj);
                                            Object m86parseBackupJsonIoAF18A = BackupManager.INSTANCE.m86parseBackupJsonIoAF18A(FilesKt.readText(this.$snapshot.getFile(), Charsets.UTF_8));
                                            BackupRestoreModalKt.BackupRestoreModal$lambda$11(this.$isProcessing$delegate, false);
                                            MutableState<BackupDataBundle> mutableState = this.$pendingRestoreBundle$delegate;
                                            MutableState<Boolean> mutableState2 = this.$showRestoreConfirmDialog$delegate;
                                            if (Result.isSuccess-impl(m86parseBackupJsonIoAF18A)) {
                                                mutableState.setValue((BackupDataBundle) m86parseBackupJsonIoAF18A);
                                                BackupRestoreModalKt.BackupRestoreModal$lambda$23(mutableState2, true);
                                            }
                                            MutableState<Boolean> mutableState3 = this.$isError$delegate;
                                            MutableState<String> mutableState4 = this.$statusMessage$delegate;
                                            Throwable th = Result.exceptionOrNull-impl(m86parseBackupJsonIoAF18A);
                                            if (th != null) {
                                                BackupRestoreModalKt.BackupRestoreModal$lambda$17(mutableState3, true);
                                                mutableState4.setValue("Snapshot read error: " + th.getLocalizedMessage());
                                            }
                                            return Unit.INSTANCE;
                                        default:
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                }
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.$coroutineScope = r1;
                                this.$isProcessing$delegate = r2;
                                this.$snapshot = localSnapshotItem;
                                this.$pendingRestoreBundle$delegate = r4;
                                this.$showRestoreConfirmDialog$delegate = r5;
                                this.$isError$delegate = r6;
                                this.$statusMessage$delegate = r7;
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m78invoke();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: collision with other method in class */
                            public final void m78invoke() {
                                BackupRestoreModalKt.BackupRestoreModal$lambda$11(this.$isProcessing$delegate, true);
                                BuildersKt.launch$default(this.$coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(this.$snapshot, this.$isProcessing$delegate, this.$pendingRestoreBundle$delegate, this.$showRestoreConfirmDialog$delegate, this.$isError$delegate, this.$statusMessage$delegate, null), 3, (Object) null);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue);
                    } else {
                        localSnapshotItem = localSnapshotItem2;
                    }
                    Function0 function0 = (Function0) rememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, 162963267, "CC(remember):BackupRestoreModal.kt#9igjgp");
                    boolean changedInstance3 = composer.changedInstance(localSnapshotItem);
                    boolean changedInstance4 = composer.changedInstance(this.$viewModel$inlined);
                    boolean changedInstance5 = composer.changedInstance(this.$context$inlined);
                    Object rememberedValue2 = composer.rememberedValue();
                    if ((changedInstance3 | changedInstance4 | changedInstance5) || rememberedValue2 == Composer.Companion.getEmpty()) {
                        rememberedValue2 = (Function0) new Function0<Unit>(localSnapshotItem, this.$viewModel$inlined, this.$context$inlined) { // from class: com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$2$1$4$1$8$2$1
                            final Context $context;
                            final LocalSnapshotItem $snapshot;
                            final TakaPulseViewModel $viewModel;

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.$snapshot = localSnapshotItem;
                                this.$viewModel = r2;
                                this.$context = r3;
                            }

                            public /* bridge */ /* synthetic */ Object invoke() {
                                m79invoke();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: collision with other method in class */
                            public final void m79invoke() {
                                this.$snapshot.getFile().delete();
                                this.$viewModel.loadLocalSnapshots(this.$context);
                            }
                        };
                        composer.updateRememberedValue(rememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    BackupRestoreModalKt.SnapshotItemRow(localSnapshotItem, z2, function0, (Function0) rememberedValue2, composer, 0);
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }));
        }
        LazyListScope.item$default(lazyListScope2, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(2017623778, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda15
            public final boolean f$0;

            {
                this.f$0 = z;
            }

            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$67(this.f$0, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$45(boolean z, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C339@15770L10,340@15874L11,337@15616L299:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1058537886, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:337)");
            }
            TextKt.Text--4IGK_g(z ? "১. ব্যাকআপ অপশন (Backup Options)" : "1. Backup Options", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$49(boolean z, final TakaPulseViewModel takaPulseViewModel, final Context context, MutableState mutableState, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C355@16743L237,346@16041L961:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1349689223, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:346)");
            }
            ImageVector cloudUpload = CloudUploadKt.getCloudUpload(Icons.INSTANCE.getDefault());
            long bankBlue = ColorKt.getBankBlue();
            long j = Color.copy-wmQWz5c$default(ColorKt.getBankBlue(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            String str = z ? "গুগল ড্রাইভে সেভ করুন (Google Drive)" : "Save to Google Drive / Cloud";
            String str2 = z ? "ব্যাকআপ ফাইল তৈরি করে সরাসরি Google Drive অথবা পছন্দের ক্লাউডে আপলোড করুন" : "Directly save .json backup file to Google Drive or cloud drive";
            String str3 = z ? "সুপারিশকৃত" : "Recommended";
            long bankBlue2 = ColorKt.getBankBlue();
            boolean BackupRestoreModal$lambda$10 = BackupRestoreModal$lambda$10(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -28756684, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(takaPulseViewModel);
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if ((changedInstance | changedInstance2) || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(takaPulseViewModel, context) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda26
                    public final TakaPulseViewModel f$0;
                    public final Context f$1;

                    {
                        this.f$0 = takaPulseViewModel;
                        this.f$1 = context;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$49$lambda$48$lambda$47(this.f$0, this.f$1);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m76BackupActionCardoUKxvU(cloudUpload, bankBlue, j, str, str2, str3, bankBlue2, !BackupRestoreModal$lambda$10, (Function0) rememberedValue, composer, 1573296);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$49$lambda$48$lambda$47(TakaPulseViewModel takaPulseViewModel, final Context context) {
        takaPulseViewModel.createShareBackupIntent(context, new Function1(context) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda0
            public final Context f$0;

            {
                this.f$0 = context;
            }

            public final Object invoke(Object obj) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$49$lambda$48$lambda$47$lambda$46(this.f$0, (Intent) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$49$lambda$48$lambda$47$lambda$46(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "chooserIntent");
        SafeActivityLauncher.launchSafely$default(SafeActivityLauncher.INSTANCE, context, intent, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$52(boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, final String str, MutableState mutableState, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C374@17844L103,365@17126L843:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1483276134, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:365)");
            }
            ImageVector saveAlt = SaveAltKt.getSaveAlt(Icons.INSTANCE.getDefault());
            long emeraldPrimary = ColorKt.getEmeraldPrimary();
            long j = Color.copy-wmQWz5c$default(ColorKt.getEmeraldPrimary(), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            String str2 = z ? "লোকাল স্টোরেজে সেভ করুন (Local Storage / SD Card)" : "Save to Local Storage / SD Card";
            String str3 = z ? "ফোনের Downloads বা যে কোনো ফোল্ডারে .json ব্যাকআপ ফাইল সংরক্ষণ করুন" : "Pick any folder, Downloads, or SD Card to store offline backup";
            String str4 = z ? "অফলাইন" : "Offline";
            long emeraldPrimary2 = ColorKt.getEmeraldPrimary();
            boolean BackupRestoreModal$lambda$10 = BackupRestoreModal$lambda$10(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -500753715, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher);
            boolean changed = composer.changed(str);
            Object rememberedValue = composer.rememberedValue();
            if ((changedInstance | changed) || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(managedActivityResultLauncher, str) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda3
                    public final ManagedActivityResultLauncher f$0;
                    public final String f$1;

                    {
                        this.f$0 = managedActivityResultLauncher;
                        this.f$1 = str;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$52$lambda$51$lambda$50(this.f$0, this.f$1);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m76BackupActionCardoUKxvU(saveAlt, emeraldPrimary, j, str2, str3, str4, emeraldPrimary2, !BackupRestoreModal$lambda$10, (Function0) rememberedValue, composer, 1573296);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$52$lambda$51$lambda$50(ManagedActivityResultLauncher managedActivityResultLauncher, String str) {
        managedActivityResultLauncher.launch(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$56(boolean z, final TakaPulseViewModel takaPulseViewModel, final Context context, State state, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C391@18808L344,382@18082L1092:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1616863045, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:382)");
            }
            ImageVector inventory2 = Inventory2Kt.getInventory2(Icons.INSTANCE.getDefault());
            long Color = androidx.compose.ui.graphics.ColorKt.Color(4293357393L);
            long j = Color.copy-wmQWz5c$default(androidx.compose.ui.graphics.ColorKt.Color(4293357393L), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            String str = z ? "ইন-অ্যাপ স্ন্যাপশট ব্যাকআপ (Quick Snapshot)" : "Quick In-App Snapshot";
            String str2 = z ? "অ্যাপের ভেতরে ১-ট্যাপে ইনস্ট্যান্ট ব্যাকআপ তৈরি করুন" : "Instantly create a local recovery snapshot inside app storage";
            String str3 = BackupRestoreModal$lambda$3(state).size() + " " + (z ? "সংরক্ষিত" : "saved");
            long Color2 = androidx.compose.ui.graphics.ColorKt.Color(4293357393L);
            boolean BackupRestoreModal$lambda$10 = BackupRestoreModal$lambda$10(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -972750627, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(takaPulseViewModel);
            boolean changedInstance2 = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if ((changedInstance | changedInstance2) || rememberedValue == Composer.Companion.getEmpty()) {
                Function0 function0 = new Function0(takaPulseViewModel, context, mutableState, mutableState2, mutableState3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda4
                    public final TakaPulseViewModel f$0;
                    public final Context f$1;
                    public final MutableState f$2;
                    public final MutableState f$3;
                    public final MutableState f$4;

                    {
                        this.f$0 = takaPulseViewModel;
                        this.f$1 = context;
                        this.f$2 = mutableState;
                        this.f$3 = mutableState2;
                        this.f$4 = mutableState3;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$56$lambda$55$lambda$54(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m76BackupActionCardoUKxvU(inventory2, Color, j, str, str2, str3, Color2, !BackupRestoreModal$lambda$10, (Function0) rememberedValue, composer, 1573296);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$56$lambda$55$lambda$54(TakaPulseViewModel takaPulseViewModel, Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3) {
        BackupRestoreModal$lambda$11(mutableState, true);
        takaPulseViewModel.saveLocalSnapshot(context, new Function2(mutableState, mutableState2, mutableState3) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda2
            public final MutableState f$0;
            public final MutableState f$1;
            public final MutableState f$2;

            {
                this.f$0 = mutableState;
                this.f$1 = mutableState2;
                this.f$2 = mutableState3;
            }

            public final Object invoke(Object obj, Object obj2) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$56$lambda$55$lambda$54$lambda$53(this.f$0, this.f$1, this.f$2, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$56$lambda$55$lambda$54$lambda$53(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "msg");
        BackupRestoreModal$lambda$11(mutableState, false);
        BackupRestoreModal$lambda$17(mutableState2, !z);
        mutableState3.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$57(boolean z, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C404@19279L40,407@19493L10,408@19597L11,405@19340L298:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1750449956, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:404)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(6.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "২. ডাটা পুনরুদ্ধার (Restore Data)" : "2. Restore Data", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$60(boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C423@20471L128,414@19770L851:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1884036867, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:414)");
            }
            ImageVector restore = RestoreKt.getRestore(Icons.INSTANCE.getDefault());
            long Color = androidx.compose.ui.graphics.ColorKt.Color(4286789868L);
            long j = Color.copy-wmQWz5c$default(androidx.compose.ui.graphics.ColorKt.Color(4286789868L), 0.12f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            String str = z ? "ফাইল বা গুগল ড্রাইভ থেকে রিস্টোর" : "Restore from File or Google Drive";
            String str2 = z ? "পূর্বে সেভ করা .json ফাইল সিলেক্ট করে সমস্ত হিসাব ফিরিয়ে আনুন" : "Select a previous .json backup file from device or Drive";
            String str3 = z ? "রিস্টোর" : "Restore";
            long Color2 = androidx.compose.ui.graphics.ColorKt.Color(4286789868L);
            boolean BackupRestoreModal$lambda$10 = BackupRestoreModal$lambda$10(mutableState);
            ComposerKt.sourceInformationMarkerStart(composer, -1916746461, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(managedActivityResultLauncher) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda43
                    public final ManagedActivityResultLauncher f$0;

                    {
                        this.f$0 = managedActivityResultLauncher;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$60$lambda$59$lambda$58(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m76BackupActionCardoUKxvU(restore, Color, j, str, str2, str3, Color2, !BackupRestoreModal$lambda$10, (Function0) rememberedValue, composer, 1573296);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$60$lambda$59$lambda$58(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(new String[]{"application/json", "text/plain", "*/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$61(boolean z, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C434@20970L10,435@21079L11,432@20797L405:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1954132195, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:432)");
            }
            String str = z ? "ইন-অ্যাপ পূর্ববর্তী ব্যাকআপ লিস্ট:" : "In-App Previous Snapshots:";
            String str2 = str;
            TextKt.Text--4IGK_g(str2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(4.0f), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 48, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$67(final boolean z, LazyItemScope lazyItemScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(lazyItemScope, "$this$item");
        ComposerKt.sourceInformation(composer, "C472@22845L11,471@22774L142,475@22999L1171,469@22663L1507:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2017623778, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:469)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), CardDefaults.INSTANCE.cardColors-ro_MJ88(Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, 0L, composer, CardDefaults.$stable << 12, 14), (CardElevation) null, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-1296397264, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda1
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$67$lambda$66(this.f$0, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 196614, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$72$lambda$71$lambda$69$lambda$68$lambda$67$lambda$66(boolean z, ColumnScope columnScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(columnScope, "$this$Card");
        ComposerKt.sourceInformation(composer, "C476@23025L1123:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1296397264, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:476)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -942254314, "C480@23225L279,486@23533L40,490@23987L10,491@24064L11,487@23602L520:BackupRestoreModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(LockKt.getLock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), ColorKt.getEmeraldPrimary(), composer, 3504, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(10.0f)), composer, 6);
            TextKt.Text--4IGK_g(z ? "আপনার ডাটা ১০০% নিরাপদ এবং অফলাইন। ব্যাকআপ ফাইলটি স্ট্যান্ডার্ড JSON ফরম্যাটে সংরক্ষিত হয় যা আপনি নিজে নিয়ন্ত্রণ করেন।" : "Your financial records are 100% private. Backups are exported in standard JSON under your full personal ownership.", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 0, 65530);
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
    public static final Unit BackupRestoreModal$lambda$74$lambda$73(MutableState mutableState) {
        BackupRestoreModal$lambda$23(mutableState, false);
        return Unit.INSTANCE;
    }

    private static final List<RecurringTransactionItem> BackupRestoreModal$lambda$8(State<? extends List<RecurringTransactionItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$81(final TakaPulseViewModel takaPulseViewModel, final BackupDataBundle backupDataBundle, final boolean z, final Context context, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C639@31974L1703,670@33723L45,671@33787L99,638@31936L1950:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900372510, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous> (BackupRestoreModal.kt:638)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1969559109, "CC(remember):BackupRestoreModal.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(takaPulseViewModel);
            boolean changedInstance2 = composer.changedInstance(backupDataBundle);
            boolean changed = composer.changed(z);
            boolean changedInstance3 = composer.changedInstance(context);
            Object rememberedValue = composer.rememberedValue();
            if ((changedInstance | changedInstance2 | changed | changedInstance3) || rememberedValue == Composer.Companion.getEmpty()) {
                Function0 function0 = new Function0(takaPulseViewModel, backupDataBundle, mutableState, mutableState2, mutableState3, z, context, mutableState4, mutableState5) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda19
                    public final TakaPulseViewModel f$0;
                    public final BackupDataBundle f$1;
                    public final MutableState f$2;
                    public final MutableState f$3;
                    public final MutableState f$4;
                    public final boolean f$5;
                    public final Context f$6;
                    public final MutableState f$7;
                    public final MutableState f$8;

                    {
                        this.f$0 = takaPulseViewModel;
                        this.f$1 = backupDataBundle;
                        this.f$2 = mutableState;
                        this.f$3 = mutableState2;
                        this.f$4 = mutableState3;
                        this.f$5 = z;
                        this.f$6 = context;
                        this.f$7 = mutableState4;
                        this.f$8 = mutableState5;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$81$lambda$79$lambda$78(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8);
                    }
                };
                composer.updateRememberedValue(function0);
                rememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) rememberedValue, (Modifier) null, false, (Shape) null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getEmeraldPrimary(), 0L, 0L, 0L, composer, (ButtonDefaults.$stable << 12) | 6, 14), (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1312378322, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda20
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$81$lambda$80(this.f$0, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$81$lambda$79$lambda$78(TakaPulseViewModel takaPulseViewModel, BackupDataBundle backupDataBundle, MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, final boolean z, final Context context, final MutableState mutableState4, final MutableState mutableState5) {
        BackupRestoreModal$lambda$23(mutableState, false);
        BackupRestoreModal$lambda$11(mutableState2, true);
        takaPulseViewModel.restoreFromJsonString(BackupManager.INSTANCE.generateBackupJson(backupDataBundle.getMetadata(), backupDataBundle.getAccounts(), backupDataBundle.getCategories(), backupDataBundle.getTransactions(), backupDataBundle.getBudgets(), backupDataBundle.getDebts(), backupDataBundle.getRecurringTransactions()), BackupRestoreModal$lambda$25(mutableState3), new Function1(mutableState2, z, context, mutableState4, mutableState5) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda39
            public final MutableState f$0;
            public final boolean f$1;
            public final Context f$2;
            public final MutableState f$3;
            public final MutableState f$4;

            {
                this.f$0 = mutableState2;
                this.f$1 = z;
                this.f$2 = context;
                this.f$3 = mutableState4;
                this.f$4 = mutableState5;
            }

            public final Object invoke(Object obj) {
                return BackupRestoreModalKt.BackupRestoreModal$lambda$81$lambda$79$lambda$78$lambda$77(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Result) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$81$lambda$79$lambda$78$lambda$77(MutableState mutableState, boolean z, Context context, MutableState mutableState2, MutableState mutableState3, Result result) {
        StringBuilder append;
        String str;
        BackupRestoreModal$lambda$11(mutableState, false);
        Object obj = result.unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            BackupStats backupStats = (BackupStats) obj;
            BackupRestoreModal$lambda$17(mutableState2, false);
            if (z) {
                append = new StringBuilder().append("সফলভাবে ").append(backupStats.getTransactionsCount());
                str = " টি লেনদেন পুনরুদ্ধার করা হয়েছে!";
            } else {
                append = new StringBuilder().append("Successfully restored ").append(backupStats.getTransactionsCount());
                str = " transactions!";
            }
            String sb = append.append(str).toString();
            mutableState3.setValue(sb);
            Toast.makeText(context, sb, 1).show();
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            BackupRestoreModal$lambda$17(mutableState2, true);
            String localizedMessage = th.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Restore failed";
            }
            mutableState3.setValue(localizedMessage);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$81$lambda$80(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$Button");
        ComposerKt.sourceInformation(composer, "C672@33809L59:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1312378322, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous> (BackupRestoreModal.kt:672)");
            }
            TextKt.Text--4IGK_g(z ? "পুনরুদ্ধার শুরু করুন" : "Start Restore", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$85(final MutableState mutableState, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C676@33973L36,676@34011L77,676@33948L140:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(359943004, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous> (BackupRestoreModal.kt:676)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1987122720, "CC(remember):BackupRestoreModal.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                rememberedValue = new Function0(mutableState) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda5
                    public final MutableState f$0;

                    {
                        this.f$0 = mutableState;
                    }

                    public final Object invoke() {
                        return BackupRestoreModalKt.BackupRestoreModal$lambda$85$lambda$83$lambda$82(this.f$0);
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) rememberedValue, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(73871786, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda6
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.BackupRestoreModal$lambda$85$lambda$84(this.f$0, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$85$lambda$83$lambda$82(MutableState mutableState) {
        BackupRestoreModal$lambda$23(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$85$lambda$84(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C677@34033L37:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(73871786, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous>.<anonymous> (BackupRestoreModal.kt:677)");
            }
            TextKt.Text--4IGK_g(z ? "বাতিল" : "Cancel", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit BackupRestoreModal$lambda$86(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C539@25932L219:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-180486502, i, -1, "com.example.ui.components.BackupRestoreModal.<anonymous> (BackupRestoreModal.kt:539)");
            }
            TextKt.Text--4IGK_g(z ? "ডাটা পুনরুদ্ধার নিশ্চিত করুন" : "Confirm Data Restore", (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.box-impl(TextAlign.Companion.getCenter-e0LSkKk()), 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 196608, 0, 130526);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void SnapshotItemRow(final LocalSnapshotItem localSnapshotItem, final boolean z, final Function0<Unit> function0, final Function0<Unit> function02, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(localSnapshotItem, "snapshot");
        Intrinsics.checkNotNullParameter(function0, "onRestore");
        Intrinsics.checkNotNullParameter(function02, "onDelete");
        Composer startRestartGroup = composer.startRestartGroup(-583560773);
        ComposerKt.sourceInformation(startRestartGroup, "C(SnapshotItemRow)P(3!1,2)774@37255L11,776@37352L2259,772@37173L2438:BackupRestoreModal.kt#qonjpd");
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changedInstance(localSnapshotItem) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changedInstance(function0) ? UserVerificationMethods.USER_VERIFY_HANDPRINT : UserVerificationMethods.USER_VERIFY_PATTERN;
        }
        if ((i & 3072) == 0) {
            i2 |= startRestartGroup.changedInstance(function02) ? 2048 : UserVerificationMethods.USER_VERIFY_ALL;
        }
        if ((i2 & 1171) == 1170 && startRestartGroup.getSkipping()) {
            startRestartGroup.skipToGroupEnd();
            composer2 = startRestartGroup;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-583560773, i2, -1, "com.example.ui.components.SnapshotItemRow (BackupRestoreModal.kt:771)");
            }
            composer2 = startRestartGroup;
            SurfaceKt.Surface-T9BRK9s(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(12.0f)), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(startRestartGroup, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-2075480426, true, new Function2(localSnapshotItem, function0, function02, z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda27
                public final LocalSnapshotItem f$0;
                public final Function0 f$1;
                public final Function0 f$2;
                public final boolean f$3;

                {
                    this.f$0 = localSnapshotItem;
                    this.f$1 = function0;
                    this.f$2 = function02;
                    this.f$3 = z;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.SnapshotItemRow$lambda$116(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, startRestartGroup, 54), composer2, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2(localSnapshotItem, z, function0, function02, i) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda28
                public final LocalSnapshotItem f$0;
                public final boolean f$1;
                public final Function0 f$2;
                public final Function0 f$3;
                public final int f$4;

                {
                    this.f$0 = localSnapshotItem;
                    this.f$1 = z;
                    this.f$2 = function0;
                    this.f$3 = function02;
                    this.f$4 = i;
                }

                public final Object invoke(Object obj, Object obj2) {
                    return BackupRestoreModalKt.SnapshotItemRow$lambda$117(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SnapshotItemRow$lambda$116(LocalSnapshotItem localSnapshotItem, Function0 function0, Function0 function02, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C777@37362L2243:BackupRestoreModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2075480426, i, -1, "com.example.ui.components.SnapshotItemRow.<anonymous> (BackupRestoreModal.kt:777)");
            }
            Modifier modifier = PaddingKt.padding-VpY3zN4(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(12.0f), Dp.constructor-impl(8.0f));
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Arrangement.Horizontal spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -2032337875, "C784@37639L1157,811@38810L785:BackupRestoreModal.kt#qonjpd");
            Alignment.Vertical centerVertically2 = Alignment.Companion.getCenterVertically();
            Modifier weight$default = RowScope.weight$default(rowScope, Modifier.Companion, 1.0f, false, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(composer, weight$default);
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
            Updater.set-impl(composer3, rowMeasurePolicy2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting() || !Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                composer3.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                composer3.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.set-impl(composer3, materializeModifier2, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1414291378, "C791@37942L11,788@37787L245,794@38049L39,795@38105L677:BackupRestoreModal.kt#qonjpd");
            IconKt.Icon-ww6aTOc(DescriptionKt.getDescription(Icons.INSTANCE.getDefault()), (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), composer, 432, 0);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8.0f)), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
            Modifier modifier2 = Modifier.Companion;
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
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
            Updater.set-impl(composer4, columnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer4, currentCompositionLocalMap3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer4.getInserting() || !Intrinsics.areEqual(composer4.rememberedValue(), Integer.valueOf(currentCompositeKeyHash3))) {
                composer4.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash3));
                composer4.apply(Integer.valueOf(currentCompositeKeyHash3), setCompositeKeyHash3);
            }
            Updater.set-impl(composer4, materializeModifier3, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1038463499, "C798@38241L10,799@38348L11,796@38134L257,803@38549L10,804@38618L11,801@38412L352:BackupRestoreModal.kt#qonjpd");
            TextKt.Text--4IGK_g(localSnapshotItem.getFormattedDate(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurface-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 0, 0, 65530);
            TextKt.Text--4IGK_g((localSnapshotItem.getSizeBytes() / 1024) + " KB • " + localSnapshotItem.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelSmall(), composer, 0, 3120, 55290);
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
            Alignment.Vertical centerVertically3 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier3 = Modifier.Companion;
            MeasurePolicy rowMeasurePolicy3 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically3, composer, 48);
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
            Updater.set-impl(composer5, rowMeasurePolicy3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer5, currentCompositionLocalMap4, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash4 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer5.getInserting() || !Intrinsics.areEqual(composer5.rememberedValue(), Integer.valueOf(currentCompositeKeyHash4))) {
                composer5.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash4));
                composer5.apply(Integer.valueOf(currentCompositeKeyHash4), setCompositeKeyHash4);
            }
            Updater.set-impl(composer5, materializeModifier4, ComposeUiNode.Companion.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -704785457, "C812@38912L289,812@38880L321,819@39218L363:BackupRestoreModal.kt#qonjpd");
            ButtonKt.TextButton(function0, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-283133990, true, new Function3(z) { // from class: com.example.ui.components.BackupRestoreModalKt$$ExternalSyntheticLambda25
                public final boolean f$0;

                {
                    this.f$0 = z;
                }

                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return BackupRestoreModalKt.SnapshotItemRow$lambda$116$lambda$115$lambda$114$lambda$113(this.f$0, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 510);
            IconButtonKt.IconButton(function02, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(32.0f)), false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$BackupRestoreModalKt.INSTANCE.getLambda$352360762$app(), composer, 196656, 28);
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
    public static final Unit SnapshotItemRow$lambda$116$lambda$115$lambda$114$lambda$113(boolean z, RowScope rowScope, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(rowScope, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C815@39056L10,813@38934L249:BackupRestoreModal.kt#qonjpd");
        if ((i & 17) == 16 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-283133990, i, -1, "com.example.ui.components.SnapshotItemRow.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BackupRestoreModal.kt:813)");
            }
            TextKt.Text--4IGK_g(z ? "পুনরুদ্ধার" : "Restore", (Modifier) null, ColorKt.getEmeraldPrimary(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777211, (Object) null), composer, 384, 0, 65530);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit SnapshotItemRow$lambda$117(LocalSnapshotItem localSnapshotItem, boolean z, Function0 function0, Function0 function02, int i, Composer composer, int i2) {
        SnapshotItemRow(localSnapshotItem, z, function0, function02, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
