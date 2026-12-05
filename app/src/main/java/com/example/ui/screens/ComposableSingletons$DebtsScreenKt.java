package com.example.ui.screens;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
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

/* compiled from: DebtsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$DebtsScreenKt {
    public static final ComposableSingletons$DebtsScreenKt INSTANCE = new ComposableSingletons$DebtsScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1782256509 = ComposableLambdaKt.composableLambdaInstance(1782256509, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$DebtsScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$DebtsScreenKt.lambda_1782256509$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1717476719, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f5lambda$1717476719 = ComposableLambdaKt.composableLambdaInstance(-1717476719, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$DebtsScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$DebtsScreenKt.lambda__1717476719$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1717476719$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m18getLambda$1717476719$app() {
        return f5lambda$1717476719;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1782256509$app() {
        return lambda$1782256509;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1782256509$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C64@2706L76:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1782256509, $changed, -1, "com.example.ui.screens.ComposableSingletons$DebtsScreenKt.lambda$1782256509.<anonymous> (DebtsScreen.kt:64)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Debt Entry", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1717476719$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C382@17050L127:DebtsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1717476719, $changed, -1, "com.example.ui.screens.ComposableSingletons$DebtsScreenKt.lambda$-1717476719.<anonymous> (DebtsScreen.kt:382)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.getSlateMutedText(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
