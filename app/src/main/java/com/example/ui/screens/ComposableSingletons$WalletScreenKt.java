package com.example.ui.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: WalletScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$WalletScreenKt {
    public static final ComposableSingletons$WalletScreenKt INSTANCE = new ComposableSingletons$WalletScreenKt();

    /* renamed from: lambda$-513446685, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f14lambda$513446685 = ComposableLambdaKt.composableLambdaInstance(-513446685, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$WalletScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$WalletScreenKt.lambda__513446685$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-513446685$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m27getLambda$513446685$app() {
        return f14lambda$513446685;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__513446685$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C59@2392L72:WalletScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-513446685, $changed, -1, "com.example.ui.screens.ComposableSingletons$WalletScreenKt.lambda$-513446685.<anonymous> (WalletScreen.kt:59)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Wallet", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
