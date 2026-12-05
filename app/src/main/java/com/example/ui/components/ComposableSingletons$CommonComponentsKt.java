package com.example.ui.components;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class ComposableSingletons$CommonComponentsKt {
    public static final ComposableSingletons$CommonComponentsKt INSTANCE = new ComposableSingletons$CommonComponentsKt();
    private static Function2<Composer, Integer, Unit> lambda$830373091 = ComposableLambdaKt.composableLambdaInstance(830373091, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$CommonComponentsKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CommonComponentsKt.lambda_830373091$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_830373091$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C434@18396L11,430@18164L386:CommonComponents.kt#qonjpd");
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(830373091, i, -1, "com.example.ui.components.ComposableSingletons$CommonComponentsKt.lambda$830373091.<anonymous> (CommonComponents.kt:430)");
            }
            long sp = TextUnitKt.getSp(9);
            FontWeight bold = FontWeight.Companion.getBold();
            TextKt.Text--4IGK_g("AI", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(4.0f), Dp.constructor-impl(1.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), sp, (FontStyle) null, bold, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, composer, 199734, 0, 131024);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public final Function2<Composer, Integer, Unit> getLambda$830373091$app() {
        return lambda$830373091;
    }
}
