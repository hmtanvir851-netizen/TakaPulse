package com.example.ui.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.SwapVertKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: CurrencyConverterScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$CurrencyConverterScreenKt {
    public static final ComposableSingletons$CurrencyConverterScreenKt INSTANCE = new ComposableSingletons$CurrencyConverterScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$80252787 = ComposableLambdaKt.composableLambdaInstance(80252787, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$CurrencyConverterScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CurrencyConverterScreenKt.lambda_80252787$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1386737532, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f4lambda$1386737532 = ComposableLambdaKt.composableLambdaInstance(-1386737532, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$CurrencyConverterScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$CurrencyConverterScreenKt.lambda__1386737532$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1386737532$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m17getLambda$1386737532$app() {
        return f4lambda$1386737532;
    }

    public final Function2<Composer, Integer, Unit> getLambda$80252787$app() {
        return lambda$80252787;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_80252787$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C71@2748L84:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(80252787, $changed, -1, "com.example.ui.screens.ComposableSingletons$CurrencyConverterScreenKt.lambda$80252787.<anonymous> (CurrencyConverterScreen.kt:71)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1386737532$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C139@5758L86:CurrencyConverterScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1386737532, $changed, -1, "com.example.ui.screens.ComposableSingletons$CurrencyConverterScreenKt.lambda$-1386737532.<anonymous> (CurrencyConverterScreen.kt:139)");
            }
            IconKt.Icon-ww6aTOc(SwapVertKt.getSwapVert(Icons.INSTANCE.getDefault()), "Swap", (Modifier) null, ColorKt.getTakaPulseRoyalPurple(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
