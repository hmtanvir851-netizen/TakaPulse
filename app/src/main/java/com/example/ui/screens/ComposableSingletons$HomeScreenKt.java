package com.example.ui.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ComposableSingletons$HomeScreenKt {
    public static final ComposableSingletons$HomeScreenKt INSTANCE = new ComposableSingletons$HomeScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$55686035 = ComposableLambdaKt.composableLambdaInstance(55686035, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda0
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda_55686035$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1278607542, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f6lambda$1278607542 = ComposableLambdaKt.composableLambdaInstance(-1278607542, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda1
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda__1278607542$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$1994079768 = ComposableLambdaKt.composableLambdaInstance(1994079768, false, new Function3() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda2
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return ComposableSingletons$HomeScreenKt.lambda_1994079768$lambda$2((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
        }
    });

    /* renamed from: lambda$-945318225, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f8lambda$945318225 = ComposableLambdaKt.composableLambdaInstance(-945318225, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda3
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda__945318225$lambda$3((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: lambda$-1949741805, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f7lambda$1949741805 = ComposableLambdaKt.composableLambdaInstance(-1949741805, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$HomeScreenKt$$ExternalSyntheticLambda4
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$HomeScreenKt.lambda__1949741805$lambda$4((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* renamed from: getLambda$-1278607542$app, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m19getLambda$1278607542$app() {
        return f6lambda$1278607542;
    }

    /* renamed from: getLambda$-1949741805$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m20getLambda$1949741805$app() {
        return f7lambda$1949741805;
    }

    /* renamed from: getLambda$-945318225$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m21getLambda$945318225$app() {
        return f8lambda$945318225;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$1994079768$app() {
        return lambda$1994079768;
    }

    public final Function2<Composer, Integer, Unit> getLambda$55686035$app() {
        return lambda$55686035;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_55686035$lambda$0(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C197@9127L188:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(55686035, $changed, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$55686035.<anonymous> (HomeScreen.kt:197)");
            }
            IconKt.Icon-ww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), "Add Transaction", SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(28)), 0L, $composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1278607542$lambda$1(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C323@16129L41:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1278607542, $changed, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$-1278607542.<anonymous> (HomeScreen.kt:323)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(40)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda_1994079768$lambda$2(LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C415@20599L41:HomeScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1994079768, $changed, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$1994079768.<anonymous> (HomeScreen.kt:415)");
            }
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(70)), $composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__945318225$lambda$3(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C854@41798L10,858@42067L11,852@41673L556:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-945318225, $changed, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$-945318225.<anonymous> (HomeScreen.kt:852)");
            }
            TextKt.Text--4IGK_g("AI 3.8", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(4), Dp.constructor-impl(1)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(8.5d), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer, 54, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit lambda__1949741805$lambda$4(Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C1404@64785L10,1408@65020L11,1402@64676L490:HomeScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1949741805, $changed, -1, "com.example.ui.screens.ComposableSingletons$HomeScreenKt.lambda$-1949741805.<anonymous> (HomeScreen.kt:1402)");
            }
            TextKt.Text--4IGK_g("AI 3.8", PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(5), Dp.constructor-impl(1)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), FontWeight.Companion.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777209, (Object) null), $composer, 54, 0, 65528);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
