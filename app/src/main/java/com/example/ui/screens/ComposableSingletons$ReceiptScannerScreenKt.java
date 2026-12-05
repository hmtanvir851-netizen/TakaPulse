package com.example.ui.screens;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.ClearKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: ReceiptScannerScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$ReceiptScannerScreenKt {
    public static final ComposableSingletons$ReceiptScannerScreenKt INSTANCE = new ComposableSingletons$ReceiptScannerScreenKt();

    /* renamed from: lambda$-1611800810, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f9lambda$1611800810 = ComposableLambdaKt.composableLambdaInstance(-1611800810, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$ReceiptScannerScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ReceiptScannerScreenKt.lambda__1611800810$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$774118537 = ComposableLambdaKt.composableLambdaInstance(774118537, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$ReceiptScannerScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ReceiptScannerScreenKt.lambda_774118537$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$322865911 = ComposableLambdaKt.composableLambdaInstance(322865911, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$ReceiptScannerScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$ReceiptScannerScreenKt.lambda_322865911$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1611800810$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m22getLambda$1611800810$app() {
        return f9lambda$1611800810;
    }

    public final Function2<Composer, Integer, Unit> getLambda$322865911$app() {
        return lambda$322865911;
    }

    public final Function2<Composer, Integer, Unit> getLambda$774118537$app() {
        return lambda$774118537;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1611800810$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C206@9477L70:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1611800810, $changed, -1, "com.example.ui.screens.ComposableSingletons$ReceiptScannerScreenKt.lambda$-1611800810.<anonymous> (ReceiptScannerScreen.kt:206)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_774118537$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C431@21746L55:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(774118537, $changed, -1, "com.example.ui.screens.ComposableSingletons$ReceiptScannerScreenKt.lambda$774118537.<anonymous> (ReceiptScannerScreen.kt:431)");
            }
            IconKt.Icon-ww6aTOc(ClearKt.getClear(Icons.INSTANCE.getDefault()), "Clear", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_322865911$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C688@34268L11,685@34056L348:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(322865911, $changed, -1, "com.example.ui.screens.ComposableSingletons$ReceiptScannerScreenKt.lambda$322865911.<anonymous> (ReceiptScannerScreen.kt:685)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Remove", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), $composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
