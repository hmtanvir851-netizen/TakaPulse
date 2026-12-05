package com.example.ui.components;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class ComposableSingletons$NagadTransactionReceiptDialogKt {
    public static final ComposableSingletons$NagadTransactionReceiptDialogKt INSTANCE = new ComposableSingletons$NagadTransactionReceiptDialogKt();
    private static Function2<Composer, Integer, Unit> lambda$568791128 = ComposableLambdaKt.composableLambdaInstance(568791128, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$NagadTransactionReceiptDialogKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$NagadTransactionReceiptDialogKt.lambda_568791128$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_568791128$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C204@9247L213:NagadTransactionReceiptDialog.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(568791128, i, -1, "com.example.ui.components.ComposableSingletons$NagadTransactionReceiptDialogKt.lambda$568791128.<anonymous> (NagadTransactionReceiptDialog.kt:204)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close", (Modifier) null, ColorKt.getPureWhite(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> getLambda$568791128$app() {
        return lambda$568791128;
    }
}
