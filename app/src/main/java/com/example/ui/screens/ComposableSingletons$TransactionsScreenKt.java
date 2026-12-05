package com.example.ui.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: TransactionsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$TransactionsScreenKt {
    public static final ComposableSingletons$TransactionsScreenKt INSTANCE = new ComposableSingletons$TransactionsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$948895426 = ComposableLambdaKt.composableLambdaInstance(948895426, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$TransactionsScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TransactionsScreenKt.lambda_948895426$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1026874837, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f13lambda$1026874837 = ComposableLambdaKt.composableLambdaInstance(-1026874837, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$TransactionsScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TransactionsScreenKt.lambda__1026874837$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$810934259 = ComposableLambdaKt.composableLambdaInstance(810934259, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$TransactionsScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TransactionsScreenKt.lambda_810934259$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1175384538 = ComposableLambdaKt.composableLambdaInstance(1175384538, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$TransactionsScreenKt$$ExternalSyntheticLambda3
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$TransactionsScreenKt.lambda_1175384538$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1026874837$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m26getLambda$1026874837$app() {
        return f13lambda$1026874837;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1175384538$app() {
        return lambda$1175384538;
    }

    public final Function2<Composer, Integer, Unit> getLambda$810934259$app() {
        return lambda$810934259;
    }

    public final Function2<Composer, Integer, Unit> getLambda$948895426$app() {
        return lambda$948895426;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_948895426$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C85@3606L103:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(948895426, $changed, -1, "com.example.ui.screens.ComposableSingletons$TransactionsScreenKt.lambda$948895426.<anonymous> (TransactionsScreen.kt:85)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), "Export CSV", (Modifier) null, ColorKt.getTakaPulseRoyalPurple(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1026874837$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C99@4226L77:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1026874837, $changed, -1, "com.example.ui.screens.ComposableSingletons$TransactionsScreenKt.lambda$-1026874837.<anonymous> (TransactionsScreen.kt:99)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Transaction", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_810934259$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C115@4844L74:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(810934259, $changed, -1, "com.example.ui.screens.ComposableSingletons$TransactionsScreenKt.lambda$810934259.<anonymous> (TransactionsScreen.kt:115)");
            }
            IconKt.Icon-ww6aTOc(SearchKt.getSearch(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, ColorKt.getSlateSubText(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1175384538$lambda$3(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C119@5104L55:TransactionsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1175384538, $changed, -1, "com.example.ui.screens.ComposableSingletons$TransactionsScreenKt.lambda$1175384538.<anonymous> (TransactionsScreen.kt:119)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Clear", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
