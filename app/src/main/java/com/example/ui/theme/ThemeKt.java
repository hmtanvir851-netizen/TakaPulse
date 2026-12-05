package com.example.ui.theme;

import android.content.Context;
import android.os.Build;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.material3.Shapes;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Theme.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0002\b\nH\u0007¢\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"DarkColorScheme", "Landroidx/compose/material3/ColorScheme;", "LightColorScheme", "TakaPulseTheme", "", "darkTheme", "", "dynamicColor", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(ZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes3.dex */
public final class ThemeKt {
    private static final ColorScheme DarkColorScheme = ColorSchemeKt.darkColorScheme-C-Xl9yA$default(androidx.compose.ui.graphics.ColorKt.Color(4289170426L), androidx.compose.ui.graphics.ColorKt.Color(4280157002L), androidx.compose.ui.graphics.ColorKt.Color(4282060160L), androidx.compose.ui.graphics.ColorKt.Color(4294174975L), 0, ColorKt.getTakaPulseCyan(), androidx.compose.ui.graphics.ColorKt.Color(4278456883L), 0, 0, ColorKt.getGoldenAccent(), 0, 0, 0, androidx.compose.ui.graphics.ColorKt.Color(4279174182L), androidx.compose.ui.graphics.ColorKt.Color(4294308863L), androidx.compose.ui.graphics.ColorKt.Color(4279699768L), androidx.compose.ui.graphics.ColorKt.Color(4294507260L), androidx.compose.ui.graphics.ColorKt.Color(4280554064L), androidx.compose.ui.graphics.ColorKt.Color(4291081725L), 0, 0, 0, ColorKt.getCrimsonRedNegative(), ColorKt.getPureWhite(), 0, 0, androidx.compose.ui.graphics.ColorKt.Color(4283183224L), androidx.compose.ui.graphics.ColorKt.Color(4280948308L), 0, 0, 0, 0, 0, 0, 0, 0, -214426224, 15, (Object) null);
    private static final ColorScheme LightColorScheme = ColorSchemeKt.lightColorScheme-C-Xl9yA$default(ColorKt.getTakaPulseRoyalPurple(), ColorKt.getPureWhite(), ColorKt.getBalanceBlueContainer(), ColorKt.getOnBalanceBlueContainer(), 0, ColorKt.getTakaPulsePurpleTint(), ColorKt.getPureWhite(), 0, 0, ColorKt.getTakaPulseCyan(), 0, 0, 0, ColorKt.getSoftGrayBackground(), ColorKt.getDeepSlateText(), ColorKt.getPureWhite(), ColorKt.getDeepSlateText(), androidx.compose.ui.graphics.ColorKt.Color(4294176508L), ColorKt.getSlateSubText(), 0, 0, 0, ColorKt.getCrimsonRedNegative(), ColorKt.getPureWhite(), 0, 0, androidx.compose.ui.graphics.ColorKt.Color(4292266736L), ColorKt.getCardBorderGray(), 0, 0, 0, 0, 0, 0, 0, 0, -214426224, 15, (Object) null);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseTheme$lambda$0(boolean z, boolean z2, Function2 function2, int i, int i2, Composer composer, int i3) {
        TakaPulseTheme(z, z2, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TakaPulseTheme(boolean darkTheme, boolean dynamicColor, final Function2<? super Composer, ? super Integer, Unit> function2, Composer $composer, final int $changed, final int i) {
        ColorScheme colorScheme;
        final boolean darkTheme2;
        final boolean dynamicColor2;
        Intrinsics.checkNotNullParameter(function2, "content");
        Composer $composer2 = $composer.startRestartGroup(35484943);
        ComposerKt.sourceInformation($composer2, "C(TakaPulseTheme)P(1,2)68@3279L114:Theme.kt#75kw8w");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ((i & 1) == 0 && $composer2.changed(darkTheme)) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(dynamicColor) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 256 : 128;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            darkTheme2 = darkTheme;
            dynamicColor2 = dynamicColor;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "55@2841L21");
            if (($changed & 1) != 0 && !$composer2.getDefaultsInvalid()) {
                $composer2.skipToGroupEnd();
                if ((i & 1) != 0) {
                    $dirty &= -15;
                }
            } else {
                if ((i & 1) != 0) {
                    darkTheme = DarkThemeKt.isSystemInDarkTheme($composer2, 0);
                    $dirty &= -15;
                }
                if (i2 != 0) {
                    dynamicColor = false;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(35484943, $dirty, -1, "com.example.ui.theme.TakaPulseTheme (Theme.kt:58)");
            }
            if (dynamicColor && Build.VERSION.SDK_INT >= 31) {
                $composer2.startReplaceGroup(570242840);
                ComposerKt.sourceInformation($composer2, "61@3083L7");
                CompositionLocal localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                Object consume = $composer2.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                Context context = (Context) consume;
                ColorScheme dynamicDarkColorScheme = darkTheme ? DynamicTonalPaletteKt.dynamicDarkColorScheme(context) : DynamicTonalPaletteKt.dynamicLightColorScheme(context);
                $composer2.endReplaceGroup();
                colorScheme = dynamicDarkColorScheme;
            } else if (darkTheme) {
                $composer2.startReplaceGroup(-258694210);
                $composer2.endReplaceGroup();
                colorScheme = DarkColorScheme;
            } else {
                $composer2.startReplaceGroup(-258693185);
                $composer2.endReplaceGroup();
                colorScheme = LightColorScheme;
            }
            MaterialThemeKt.MaterialTheme(colorScheme, (Shapes) null, TypeKt.getTypography(), function2, $composer2, (($dirty << 3) & 7168) | 384, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            darkTheme2 = darkTheme;
            dynamicColor2 = dynamicColor;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.TakaPulseTheme$lambda$0(darkTheme2, dynamicColor2, function2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
