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

/* compiled from: BudgetsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$BudgetsScreenKt {
    public static final ComposableSingletons$BudgetsScreenKt INSTANCE = new ComposableSingletons$BudgetsScreenKt();

    /* renamed from: lambda$-246733387, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f3lambda$246733387 = ComposableLambdaKt.composableLambdaInstance(-246733387, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$BudgetsScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BudgetsScreenKt.lambda__246733387$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1185036013 = ComposableLambdaKt.composableLambdaInstance(1185036013, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$BudgetsScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BudgetsScreenKt.lambda_1185036013$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1097053196 = ComposableLambdaKt.composableLambdaInstance(1097053196, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$BudgetsScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$BudgetsScreenKt.lambda_1097053196$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-246733387$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m16getLambda$246733387$app() {
        return f3lambda$246733387;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1097053196$app() {
        return lambda$1097053196;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1185036013$app() {
        return lambda$1185036013;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__246733387$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C55@2193L84:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-246733387, $changed, -1, "com.example.ui.screens.ComposableSingletons$BudgetsScreenKt.lambda$-246733387.<anonymous> (BudgetsScreen.kt:55)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1185036013$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C69@2789L72:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1185036013, $changed, -1, "com.example.ui.screens.ComposableSingletons$BudgetsScreenKt.lambda$1185036013.<anonymous> (BudgetsScreen.kt:69)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Budget", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1097053196$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C209@8558L127:BudgetsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1097053196, $changed, -1, "com.example.ui.screens.ComposableSingletons$BudgetsScreenKt.lambda$1097053196.<anonymous> (BudgetsScreen.kt:209)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.getSlateMutedText(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
