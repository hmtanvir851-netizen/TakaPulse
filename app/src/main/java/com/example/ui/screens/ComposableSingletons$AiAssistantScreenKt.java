package com.example.ui.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material.icons.filled.SendKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import com.example.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: AiAssistantScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$AiAssistantScreenKt {
    public static final ComposableSingletons$AiAssistantScreenKt INSTANCE = new ComposableSingletons$AiAssistantScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1064756618 = ComposableLambdaKt.composableLambdaInstance(1064756618, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda_1064756618$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1704002183, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f1lambda$1704002183 = ComposableLambdaKt.composableLambdaInstance(-1704002183, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$AiAssistantScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$AiAssistantScreenKt.lambda__1704002183$lambda$1((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1704002183$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m14getLambda$1704002183$app() {
        return f1lambda$1704002183;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1064756618$app() {
        return lambda$1064756618;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1064756618$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C144@6399L78:AiAssistantScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1064756618, $changed, -1, "com.example.ui.screens.ComposableSingletons$AiAssistantScreenKt.lambda$1064756618.<anonymous> (AiAssistantScreen.kt:144)");
            }
            IconKt.Icon-ww6aTOc(CloseKt.getClose(Icons.INSTANCE.getDefault()), "Dismiss", (Modifier) null, ColorKt.getSlateSubText(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1704002183$lambda$1(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C262@11994L87:AiAssistantScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1704002183, $changed, -1, "com.example.ui.screens.ComposableSingletons$AiAssistantScreenKt.lambda$-1704002183.<anonymous> (AiAssistantScreen.kt:262)");
            }
            IconKt.Icon-ww6aTOc(SendKt.getSend(Icons.INSTANCE.getDefault()), "Send", (Modifier) null, Color.Companion.getWhite-0d7_KjU(), $composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
