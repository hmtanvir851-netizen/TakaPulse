package com.example.ui.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.ShareKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiMonthlyReportScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$AiMonthlyReportScreenKt {
    public static final ComposableSingletons$AiMonthlyReportScreenKt INSTANCE = new ComposableSingletons$AiMonthlyReportScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1666357878 = ComposableLambdaKt.composableLambdaInstance(1666357878, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$AiMonthlyReportScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiMonthlyReportScreenKt.lambda_1666357878$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$397687799 = ComposableLambdaKt.composableLambdaInstance(397687799, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$AiMonthlyReportScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiMonthlyReportScreenKt.lambda_397687799$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1464954322, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f2lambda$1464954322 = ComposableLambdaKt.composableLambdaInstance(-1464954322, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$AiMonthlyReportScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiMonthlyReportScreenKt.lambda__1464954322$lambda$2((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1464954322$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m15getLambda$1464954322$app() {
        return f2lambda$1464954322;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1666357878$app() {
        return lambda$1666357878;
    }

    public final Function2<Composer, Integer, Unit> getLambda$397687799$app() {
        return lambda$397687799;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1666357878$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C381@17171L166:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1666357878, $changed, -1, "com.example.ui.screens.ComposableSingletons$AiMonthlyReportScreenKt.lambda$1666357878.<anonymous> (AiMonthlyReportScreen.kt:381)");
            }
            IconKt.Icon-ww6aTOc(ArrowBackKt.getArrowBack(Icons.AutoMirrored.Filled.INSTANCE), "Back", (Modifier) null, 0L, $composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_397687799$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C392@17669L11,389@17493L221:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(397687799, $changed, -1, "com.example.ui.screens.ComposableSingletons$AiMonthlyReportScreenKt.lambda$397687799.<anonymous> (AiMonthlyReportScreen.kt:389)");
            }
            IconKt.Icon-ww6aTOc(ShareKt.getShare(Icons.INSTANCE.getDefault()), "Share", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1464954322$lambda$2(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C399@18005L11,396@17825L225:AiMonthlyReportScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1464954322, $changed, -1, "com.example.ui.screens.ComposableSingletons$AiMonthlyReportScreenKt.lambda$-1464954322.<anonymous> (AiMonthlyReportScreen.kt:396)");
            }
            IconKt.Icon-ww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), "Refresh", (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), $composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
