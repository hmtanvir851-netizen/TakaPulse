package com.example.ui.components;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class ComposableSingletons$CsvImportExportModalKt {
    public static final ComposableSingletons$CsvImportExportModalKt INSTANCE = new ComposableSingletons$CsvImportExportModalKt();
    private static Function2<Composer, Integer, Unit> lambda$199844215 = ComposableLambdaKt.composableLambdaInstance(199844215, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$CsvImportExportModalKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CsvImportExportModalKt.lambda_199844215$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_199844215$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C220@10104L69:CsvImportExportModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(199844215, i, -1, "com.example.ui.components.ComposableSingletons$CsvImportExportModalKt.lambda$199844215.<anonymous> (CsvImportExportModal.kt:220)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close", (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> getLambda$199844215$app() {
        return lambda$199844215;
    }
}
