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

/* compiled from: RecurringBillsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$RecurringBillsScreenKt {
    public static final ComposableSingletons$RecurringBillsScreenKt INSTANCE = new ComposableSingletons$RecurringBillsScreenKt();

    /* renamed from: lambda$-674019745, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f11lambda$674019745 = ComposableLambdaKt.composableLambdaInstance(-674019745, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$RecurringBillsScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RecurringBillsScreenKt.lambda__674019745$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1023945321, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f10lambda$1023945321 = ComposableLambdaKt.composableLambdaInstance(-1023945321, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$RecurringBillsScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RecurringBillsScreenKt.lambda__1023945321$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1609534913 = ComposableLambdaKt.composableLambdaInstance(1609534913, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$RecurringBillsScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$RecurringBillsScreenKt.lambda_1609534913$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1023945321$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m23getLambda$1023945321$app() {
        return f10lambda$1023945321;
    }

    /* renamed from: getLambda$-674019745$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m24getLambda$674019745$app() {
        return f11lambda$674019745;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1609534913$app() {
        return lambda$1609534913;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__674019745$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C56@2285L84:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-674019745, $changed, -1, "com.example.ui.screens.ComposableSingletons$RecurringBillsScreenKt.lambda$-674019745.<anonymous> (RecurringBillsScreen.kt:56)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1023945321$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C70@2884L80:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1023945321, $changed, -1, "com.example.ui.screens.ComposableSingletons$RecurringBillsScreenKt.lambda$-1023945321.<anonymous> (RecurringBillsScreen.kt:70)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Recurring Bill", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1609534913$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C148@7418L113:RecurringBillsScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1609534913, $changed, -1, "com.example.ui.screens.ComposableSingletons$RecurringBillsScreenKt.lambda$1609534913.<anonymous> (RecurringBillsScreen.kt:148)");
            }
            IconKt.Icon-ww6aTOc(DeleteKt.getDelete(Icons.INSTANCE.getDefault()), "Delete", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), ColorKt.getSlateMutedText(), $composer, 3504, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
