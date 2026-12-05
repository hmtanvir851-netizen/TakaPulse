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
public final class ComposableSingletons$PdfStatementModalKt {
    public static final ComposableSingletons$PdfStatementModalKt INSTANCE = new ComposableSingletons$PdfStatementModalKt();

    /* renamed from: lambda$-2125161909, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2lambda$2125161909 = ComposableLambdaKt.composableLambdaInstance(-2125161909, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$PdfStatementModalKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PdfStatementModalKt.lambda__2125161909$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__2125161909$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C305@13408L69:PdfStatementModal.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2125161909, i, -1, "com.example.ui.components.ComposableSingletons$PdfStatementModalKt.lambda$-2125161909.<anonymous> (PdfStatementModal.kt:305)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Close", (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: getLambda$-2125161909$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m81getLambda$2125161909$app() {
        return f2lambda$2125161909;
    }
}
