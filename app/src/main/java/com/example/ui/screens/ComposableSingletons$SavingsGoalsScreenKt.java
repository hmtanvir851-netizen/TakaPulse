package com.example.ui.screens;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.DeleteKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: SavingsGoalsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$SavingsGoalsScreenKt {
    public static final ComposableSingletons$SavingsGoalsScreenKt INSTANCE = new ComposableSingletons$SavingsGoalsScreenKt();

    /* renamed from: lambda$-2043444385, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f12lambda$2043444385 = ComposableLambdaKt.composableLambdaInstance(-2043444385, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$SavingsGoalsScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$SavingsGoalsScreenKt.lambda__2043444385$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$481324695 = ComposableLambdaKt.composableLambdaInstance(481324695, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$SavingsGoalsScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$SavingsGoalsScreenKt.lambda_481324695$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1457406507 = ComposableLambdaKt.composableLambdaInstance(1457406507, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$SavingsGoalsScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$SavingsGoalsScreenKt.lambda_1457406507$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-2043444385$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m25getLambda$2043444385$app() {
        return f12lambda$2043444385;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1457406507$app() {
        return lambda$1457406507;
    }

    public final Function2<Composer, Integer, Unit> getLambda$481324695$app() {
        return lambda$481324695;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__2043444385$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C53@2091L84:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2043444385, $changed, -1, "com.example.ui.screens.ComposableSingletons$SavingsGoalsScreenKt.lambda$-2043444385.<anonymous> (SavingsGoalsScreen.kt:53)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_481324695$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C67@2693L70:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(481324695, $changed, -1, "com.example.ui.screens.ComposableSingletons$SavingsGoalsScreenKt.lambda$481324695.<anonymous> (SavingsGoalsScreen.kt:67)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Goal", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1457406507$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C137@6373L113:SavingsGoalsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1457406507, $changed, -1, "com.example.ui.screens.ComposableSingletons$SavingsGoalsScreenKt.lambda$1457406507.<anonymous> (SavingsGoalsScreen.kt:137)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.getSlateMutedText(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
