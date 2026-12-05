package com.example.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AccountBalanceKt;
import androidx.compose.material.icons.filled.AccountBalanceWalletKt;
import androidx.compose.material.icons.filled.CategoryKt;
import androidx.compose.material.icons.filled.CreditCardKt;
import androidx.compose.material.icons.filled.DirectionsBusKt;
import androidx.compose.material.icons.filled.LaptopKt;
import androidx.compose.material.icons.filled.MedicalServicesKt;
import androidx.compose.material.icons.filled.MovieKt;
import androidx.compose.material.icons.filled.PaymentsKt;
import androidx.compose.material.icons.filled.ReceiptLongKt;
import androidx.compose.material.icons.filled.RedeemKt;
import androidx.compose.material.icons.filled.RestaurantKt;
import androidx.compose.material.icons.filled.SchoolKt;
import androidx.compose.material.icons.filled.ShoppingBagKt;
import androidx.compose.material.icons.filled.ShoppingCartKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.TopAppBarScrollBehavior;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.example.BuildConfig;
import com.example.model.AccountItem;
import com.example.model.AccountType;
import com.example.model.Currency;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import com.example.ui.theme.ColorKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: CommonComponents.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0095\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0015\b\u0002\u0010\u000b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\f2\u0015\b\u0002\u0010\r\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0002\u0010\u0012\u001a7\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001a\u001a7\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\u001e\u001a9\u0010\u001f\u001a\u00020\u00012\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\"0!2\u0006\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010#\u001a-\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u000f2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010&\u001a\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*\u001a\u000e\u0010+\u001a\u00020(2\u0006\u0010,\u001a\u00020\u0003\u001a?\u0010-\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u000f2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u0001002\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u00101\u001a\u00020\u000fH\u0007¢\u0006\u0002\u00102\u001aG\u00103\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\u000f2\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001002\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u00104\u001a\u00020\u000f2\b\b\u0002\u00101\u001a\u00020\u000fH\u0007¢\u0006\u0002\u00105¨\u00066²\u0006\n\u00107\u001a\u000208X\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020:X\u008a\u0084\u0002²\u0006\n\u0010;\u001a\u00020<X\u008a\u0084\u0002²\u0006\n\u0010=\u001a\u00020<X\u008a\u0084\u0002"}, d2 = {"TakaPulseTopBar", "", "title", "", "subtitle", "currentLanguageCode", "onToggleLanguage", "Lkotlin/Function0;", "currentCurrency", "Lcom/example/model/Currency;", "onCurrencyClick", "navigationIcon", "Landroidx/compose/runtime/Composable;", "actions", "showBrandLogo", "", "totalBalance", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lcom/example/model/Currency;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLjava/lang/Double;Landroidx/compose/runtime/Composer;II)V", "AccountCard", "account", "Lcom/example/model/AccountItem;", "currency", "modifier", "Landroidx/compose/ui/Modifier;", "onClick", "(Lcom/example/model/AccountItem;Lcom/example/model/Currency;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TransactionRowItem", "item", "Lcom/example/model/TransactionItem;", "(Lcom/example/model/TransactionItem;Lcom/example/model/Currency;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PieChartCustom", "categorySlices", "", "Lkotlin/Pair;", "(Ljava/util/List;Lcom/example/model/Currency;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "PulsingMicButton", "isListening", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "getAccountIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "type", "Lcom/example/model/AccountType;", "getCategoryIcon", "name", "TakaPulseSwitch", "checked", "onCheckedChange", "Lkotlin/Function1;", "enabled", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "TakaPulseSwitchWithLabel", "isBangla", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/Composer;II)V", "app", "scale", "", "thumbOffset", "Landroidx/compose/ui/unit/Dp;", "trackColor", "Landroidx/compose/ui/graphics/Color;", "borderColor"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes8.dex */
public final class CommonComponentsKt {

    /* compiled from: CommonComponents.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes8.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[AccountType.values().length];
            try {
                iArr[AccountType.BKASH.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AccountType.NAGAD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[AccountType.ROCKET.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[AccountType.CASH.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[AccountType.CARD.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[AccountType.UPAY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[AccountType.BANK.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[AccountType.OTHER.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TransactionType.values().length];
            try {
                iArr2[TransactionType.EXPENSE.ordinal()] = 1;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[TransactionType.INCOME.ordinal()] = 2;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[TransactionType.TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError e11) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit AccountCard$lambda$23(AccountItem accountItem, Currency currency, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        AccountCard(accountItem, currency, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PieChartCustom$lambda$35(List list, Currency currency, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PieChartCustom(list, currency, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PieChartCustom$lambda$49(List list, Currency currency, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PieChartCustom(list, currency, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PulsingMicButton$lambda$54(boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        PulsingMicButton(z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseSwitch$lambda$63(boolean z, Function1 function1, Modifier modifier, boolean z2, int i, int i2, Composer composer, int i3) {
        TakaPulseSwitch(z, function1, modifier, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseSwitchWithLabel$lambda$70(boolean z, Function1 function1, Modifier modifier, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        TakaPulseSwitchWithLabel(z, function1, modifier, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseTopBar$lambda$14(String str, String str2, String str3, Function0 function0, Currency currency, Function0 function02, Function2 function2, Function2 function22, boolean z, Double d, int i, int i2, Composer composer, int i3) {
        TakaPulseTopBar(str, str2, str3, function0, currency, function02, function2, function22, z, d, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TransactionRowItem$lambda$33(TransactionItem transactionItem, Currency currency, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        TransactionRowItem(transactionItem, currency, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TakaPulseTopBar(final String title, String subtitle, final String currentLanguageCode, final Function0<Unit> function0, final Currency currentCurrency, Function0<Unit> function02, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function22, boolean showBrandLogo, Double totalBalance, Composer $composer, final int $changed, final int i) {
        final String subtitle2;
        Function0 onCurrencyClick;
        Function2 function23;
        int i2;
        final Function2 navigationIcon;
        Function2 actions;
        final boolean showBrandLogo2;
        Double totalBalance2;
        Composer $composer2;
        final Function2 navigationIcon2;
        int $dirty;
        final Function0 onCurrencyClick2;
        final Double totalBalance3;
        final boolean showBrandLogo3;
        final String subtitle3;
        final Function2 actions2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(currentLanguageCode, "currentLanguageCode");
        Intrinsics.checkNotNullParameter(function0, "onToggleLanguage");
        Intrinsics.checkNotNullParameter(currentCurrency, "currentCurrency");
        Composer $composer3 = $composer.startRestartGroup(-576913583);
        ComposerKt.sourceInformation($composer3, "C(TakaPulseTopBar)P(8,7,2,5,1,4,3)144@6407L2770,201@9204L48,204@9272L2456,261@11825L11,260@11765L89,143@6380L5480:CommonComponents.kt#qonjpd");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer3.changed(title) ? 4 : 2;
        }
        int i3 = i & 2;
        if (i3 != 0) {
            $dirty2 |= 48;
            subtitle2 = subtitle;
        } else if (($changed & 48) == 0) {
            subtitle2 = subtitle;
            $dirty2 |= $composer3.changed(subtitle2) ? 32 : 16;
        } else {
            subtitle2 = subtitle;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer3.changed(currentLanguageCode) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer3.changedInstance(function0) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer3.changedInstance(currentCurrency) ? 16384 : 8192;
        }
        int i4 = i & 32;
        if (i4 != 0) {
            $dirty2 |= 196608;
            onCurrencyClick = function02;
        } else if ((196608 & $changed) == 0) {
            onCurrencyClick = function02;
            $dirty2 |= $composer3.changedInstance(onCurrencyClick) ? 131072 : 65536;
        } else {
            onCurrencyClick = function02;
        }
        int i5 = i & 64;
        if (i5 != 0) {
            $dirty2 |= 1572864;
            function23 = function2;
        } else if ((1572864 & $changed) == 0) {
            function23 = function2;
            $dirty2 |= $composer3.changedInstance(function23) ? 1048576 : 524288;
        } else {
            function23 = function2;
        }
        int i6 = i & 128;
        if (i6 != 0) {
            $dirty2 |= 12582912;
        } else if (($changed & 12582912) == 0) {
            $dirty2 |= $composer3.changedInstance(function22) ? 8388608 : 4194304;
        }
        int i7 = i & 256;
        if (i7 != 0) {
            $dirty2 |= 100663296;
            i2 = i7;
        } else if (($changed & 100663296) == 0) {
            i2 = i7;
            $dirty2 |= $composer3.changed(showBrandLogo) ? 67108864 : 33554432;
        } else {
            i2 = i7;
        }
        if (($dirty2 & 38347923) == 38347922 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            showBrandLogo3 = showBrandLogo;
            $composer2 = $composer3;
            $dirty = $dirty2;
            subtitle3 = subtitle2;
            onCurrencyClick2 = onCurrencyClick;
            navigationIcon2 = function23;
            actions2 = function22;
            totalBalance3 = totalBalance;
        } else {
            if (i3 != 0) {
                subtitle2 = null;
            }
            if (i4 != 0) {
                onCurrencyClick = null;
            }
            if (i5 == 0) {
                navigationIcon = function23;
            } else {
                navigationIcon = null;
            }
            if (i6 == 0) {
                actions = function22;
            } else {
                actions = null;
            }
            if (i2 == 0) {
                showBrandLogo2 = showBrandLogo;
            } else {
                showBrandLogo2 = false;
            }
            if ((i & 512) == 0) {
                totalBalance2 = totalBalance;
            } else {
                totalBalance2 = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-576913583, $dirty2, -1, "com.example.ui.components.TakaPulseTopBar (CommonComponents.kt:142)");
            }
            final Function2 actions3 = actions;
            final Function0 onCurrencyClick3 = onCurrencyClick;
            $composer2 = $composer3;
            AppBarKt.TopAppBar-GHTll3U(ComposableLambdaKt.rememberComposableLambda(1506837269, true, new Function2() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda22
                public final Object invoke(Object obj, Object obj2) {
                    return CommonComponentsKt.TakaPulseTopBar$lambda$3(showBrandLogo2, navigationIcon, title, subtitle2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-460967657, true, new Function2() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda23
                public final Object invoke(Object obj, Object obj2) {
                    return CommonComponentsKt.TakaPulseTopBar$lambda$4(navigationIcon, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, $composer3, 54), ComposableLambdaKt.rememberComposableLambda(153836480, true, new Function3() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CommonComponentsKt.TakaPulseTopBar$lambda$13(function0, onCurrencyClick3, actions3, currentLanguageCode, currentCurrency, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), 0.0f, (WindowInsets) null, TopAppBarDefaults.INSTANCE.topAppBarColors-zjMxDiM(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, 0L, $composer3, TopAppBarDefaults.$stable << 15, 30), (TopAppBarScrollBehavior) null, $composer2, 3462, 178);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            boolean z = showBrandLogo2;
            navigationIcon2 = navigationIcon;
            $dirty = $dirty2;
            onCurrencyClick2 = onCurrencyClick;
            totalBalance3 = totalBalance2;
            showBrandLogo3 = z;
            subtitle3 = subtitle2;
            actions2 = actions3;
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return CommonComponentsKt.TakaPulseTopBar$lambda$14(title, subtitle3, currentLanguageCode, function0, currentCurrency, onCurrencyClick2, navigationIcon2, actions2, showBrandLogo3, totalBalance3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:33:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseTopBar$lambda$3(boolean r116, kotlin.jvm.functions.Function2 r117, java.lang.String r118, java.lang.String r119, androidx.compose.runtime.Composer r120, int r121) {
        /*
            Method dump skipped, instructions count: 1691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TakaPulseTopBar$lambda$3(boolean, kotlin.jvm.functions.Function2, java.lang.String, java.lang.String, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseTopBar$lambda$4(Function2 $navigationIcon, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C:CommonComponents.kt#qonjpd");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-460967657, $changed, -1, "com.example.ui.components.TakaPulseTopBar.<anonymous> (CommonComponents.kt:202)");
            }
            if ($navigationIcon == null) {
                $composer.startReplaceGroup(-1676994366);
            } else {
                $composer.startReplaceGroup(-608285921);
                ComposerKt.sourceInformation($composer, "202@9234L8");
                $navigationIcon.invoke($composer, 0);
            }
            $composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseTopBar$lambda$13(final Function0 $onToggleLanguage, final Function0 $onCurrencyClick, Function2 $actions, final String $currentLanguageCode, final Currency $currentCurrency, RowScope $this$TopAppBar, Composer $composer, int $changed) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter($this$TopAppBar, "$this$TopAppBar");
        ComposerKt.sourceInformation($composer, "C208@9442L11,211@9599L22,212@9636L779,206@9344L1071:CommonComponents.kt#qonjpd");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(153836480, $changed, -1, "com.example.ui.components.TakaPulseTopBar.<anonymous> (CommonComponents.kt:206)");
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16));
            long j = Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimaryContainer-0d7_KjU(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null);
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(6), 0.0f, 11, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer, 1807979702, "CC(remember):CommonComponents.kt#9igjgp");
            boolean changed = $composer.changed($onToggleLanguage);
            Object rememberedValue = $composer.rememberedValue();
            if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return CommonComponentsKt.TakaPulseTopBar$lambda$13$lambda$6$lambda$5($onToggleLanguage);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            SurfaceKt.Surface-T9BRK9s(ClickableKt.clickable-XHw0xAI$default(modifier, false, (String) null, (Role) null, (Function0) obj, 7, (Object) null), shape, j, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(-56541499, true, new Function2() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda4
                public final Object invoke(Object obj3, Object obj4) {
                    return CommonComponentsKt.TakaPulseTopBar$lambda$13$lambda$8($currentLanguageCode, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 12582912, 120);
            if ($onCurrencyClick != null) {
                $composer.startReplaceGroup(213714291);
                ComposerKt.sourceInformation($composer, "234@10612L11,237@10760L21,238@10800L873,232@10506L1167");
                Shape shape2 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16));
                long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU();
                Modifier modifier2 = PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.constructor-impl(8), 0.0f, 11, (Object) null);
                ComposerKt.sourceInformationMarkerStart($composer, 1808016853, "CC(remember):CommonComponents.kt#9igjgp");
                boolean changed2 = $composer.changed($onCurrencyClick);
                Object rememberedValue2 = $composer.rememberedValue();
                if (changed2 || rememberedValue2 == Composer.Companion.getEmpty()) {
                    obj2 = new Function0() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda5
                        public final Object invoke() {
                            return CommonComponentsKt.TakaPulseTopBar$lambda$13$lambda$10$lambda$9($onCurrencyClick);
                        }
                    };
                    $composer.updateRememberedValue(obj2);
                } else {
                    obj2 = rememberedValue2;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                SurfaceKt.Surface-T9BRK9s(ClickableKt.clickable-XHw0xAI$default(modifier2, false, (String) null, (Role) null, (Function0) obj2, 7, (Object) null), shape2, j2, 0L, 0.0f, 0.0f, (BorderStroke) null, ComposableLambdaKt.rememberComposableLambda(275458506, true, new Function2() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda6
                    public final Object invoke(Object obj3, Object obj4) {
                        return CommonComponentsKt.TakaPulseTopBar$lambda$13$lambda$12($currentCurrency, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, $composer, 54), $composer, 12582912, 120);
            } else {
                $composer.startReplaceGroup(203272034);
            }
            $composer.endReplaceGroup();
            if ($actions == null) {
                $composer.startReplaceGroup(214889593);
                $composer.endReplaceGroup();
            } else {
                $composer.startReplaceGroup(1808047240);
                ComposerKt.sourceInformation($composer, "258@11710L8");
                $actions.invoke($composer, 0);
                $composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseTopBar$lambda$13$lambda$6$lambda$5(Function0 $onToggleLanguage) {
        $onToggleLanguage.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseTopBar$lambda$13$lambda$8(java.lang.String r84, androidx.compose.runtime.Composer r85, int r86) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TakaPulseTopBar$lambda$13$lambda$8(java.lang.String, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseTopBar$lambda$13$lambda$10$lambda$9(Function0 $onCurrencyClick) {
        $onCurrencyClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseTopBar$lambda$13$lambda$12(com.example.model.Currency r82, androidx.compose.runtime.Composer r83, int r84) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TakaPulseTopBar$lambda$13$lambda$12(com.example.model.Currency, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public static final void AccountCard(final AccountItem account, final Currency currency, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0 function02;
        Modifier modifier3;
        Function0 onClick;
        long brandColor;
        Function0 onClick2;
        Object obj;
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Composer $composer2 = $composer.startRestartGroup(-125485999);
        ComposerKt.sourceInformation($composer2, "C(AccountCard)271@12004L2,287@12513L11,286@12458L84,289@12594L11,290@12668L38,294@12797L2205,283@12352L2650:CommonComponents.kt#qonjpd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(account) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(currency) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty |= 3072;
            function02 = function0;
        } else if (($changed & 3072) == 0) {
            function02 = function0;
            $dirty |= $composer2.changedInstance(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
            onClick2 = function02;
        } else {
            if (i2 != 0) {
                modifier3 = (Modifier) Modifier.Companion;
            } else {
                modifier3 = modifier2;
            }
            if (i3 == 0) {
                onClick = function02;
            } else {
                ComposerKt.sourceInformationMarkerStart($composer2, -332956269, "CC(remember):CommonComponents.kt#9igjgp");
                Object rememberedValue = $composer2.rememberedValue();
                if (rememberedValue == Composer.Companion.getEmpty()) {
                    obj = new Function0() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda16
                        public final Object invoke() {
                            Unit unit;
                            unit = Unit.INSTANCE;
                            return unit;
                        }
                    };
                    $composer2.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                Function0 onClick3 = (Function0) obj;
                ComposerKt.sourceInformationMarkerEnd($composer2);
                onClick = onClick3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-125485999, $dirty, -1, "com.example.ui.components.AccountCard (CommonComponents.kt:272)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[account.getType().ordinal()]) {
                case BuildConfig.VERSION_CODE /* 1 */:
                    $composer2.startReplaceGroup(-332953734);
                    $composer2.endReplaceGroup();
                    brandColor = ColorKt.getBkashPink();
                    break;
                case 2:
                    $composer2.startReplaceGroup(-332952484);
                    $composer2.endReplaceGroup();
                    brandColor = ColorKt.getNagadOrange();
                    break;
                case 3:
                    $composer2.startReplaceGroup(-332951139);
                    $composer2.endReplaceGroup();
                    brandColor = ColorKt.getRocketPurple();
                    break;
                case 4:
                    $composer2.startReplaceGroup(-332949830);
                    $composer2.endReplaceGroup();
                    brandColor = ColorKt.getCashGreen();
                    break;
                case 5:
                    $composer2.startReplaceGroup(-332948615);
                    $composer2.endReplaceGroup();
                    brandColor = ColorKt.getCardNavy();
                    break;
                case 6:
                    $composer2.startReplaceGroup(-332947429);
                    $composer2.endReplaceGroup();
                    brandColor = ColorKt.getUpayYellow();
                    break;
                default:
                    $composer2.startReplaceGroup(-332945736);
                    ComposerKt.sourceInformation($composer2, "280@12321L11");
                    brandColor = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary-0d7_KjU();
                    $composer2.endReplaceGroup();
                    break;
            }
            Shape shape = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16));
            final long brandColor2 = brandColor;
            CardColors cardColors = CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer2, CardDefaults.$stable << 12, 14);
            BorderStroke borderStroke = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null));
            CardElevation cardElevation = CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(0), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer2, (CardDefaults.$stable << 18) | 6, 62);
            $composer2 = $composer2;
            onClick2 = onClick;
            CardKt.Card(onClick2, SizeKt.height-3ABfNKs(SizeKt.width-3ABfNKs(modifier3, Dp.constructor-impl(160)), Dp.constructor-impl(115)), false, shape, cardColors, cardElevation, borderStroke, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-2077738490, true, new Function3() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda17
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return CommonComponentsKt.AccountCard$lambda$22(brandColor2, account, currency, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer2, 54), $composer2, (($dirty >> 9) & 14) | 100663296, 132);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            final Modifier modifier4 = modifier3;
            final Function0 onClick4 = onClick2;
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.CommonComponentsKt$$ExternalSyntheticLambda18
                public final Object invoke(Object obj2, Object obj3) {
                    return CommonComponentsKt.AccountCard$lambda$23(account, currency, modifier4, onClick4, $changed, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x06ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x037a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit AccountCard$lambda$22(long r106, com.example.model.AccountItem r108, com.example.model.Currency r109, androidx.compose.foundation.layout.ColumnScope r110, androidx.compose.runtime.Composer r111, int r112) {
        /*
            Method dump skipped, instructions count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.AccountCard$lambda$22(long, com.example.model.AccountItem, com.example.model.Currency, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x015e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0247  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TransactionRowItem(final com.example.model.TransactionItem r36, final com.example.model.Currency r37, androidx.compose.ui.Modifier r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.Composer r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TransactionRowItem(com.example.model.TransactionItem, com.example.model.Currency, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x04ed  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0797  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0948  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x05dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0503 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x037d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TransactionRowItem$lambda$32(java.lang.String r137, com.example.model.TransactionItem r138, com.example.model.Currency r139, long r140, boolean r142, java.lang.String r143, androidx.compose.foundation.layout.ColumnScope r144, androidx.compose.runtime.Composer r145, int r146) {
        /*
            Method dump skipped, instructions count: 2382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TransactionRowItem$lambda$32(java.lang.String, com.example.model.TransactionItem, com.example.model.Currency, long, boolean, java.lang.String, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0827  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x086c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0ae3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0aef  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0ca8  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0ced  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0d03 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0af5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0ed5  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0882 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x067d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0599 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0622  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x062e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PieChartCustom(final java.util.List<kotlin.Pair<java.lang.String, java.lang.Double>> r173, final com.example.model.Currency r174, androidx.compose.ui.Modifier r175, androidx.compose.runtime.Composer r176, final int r177, final int r178) {
        /*
            Method dump skipped, instructions count: 3823
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.PieChartCustom(java.util.List, com.example.model.Currency, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PieChartCustom$lambda$48$lambda$42$lambda$40$lambda$39(List $categorySlices, float $total, List $colors, DrawScope $this$Canvas) {
        DrawScope drawScope = $this$Canvas;
        Intrinsics.checkNotNullParameter(drawScope, "$this$Canvas");
        DrawStyle stroke = new Stroke(drawScope.toPx-0680j_4(Dp.constructor-impl(34)), 0.0f, StrokeCap.Companion.getButt-KaPHkGw(), 0, (PathEffect) null, 26, (DefaultConstructorMarker) null);
        int i = 0;
        float startAngle = -90.0f;
        for (Object obj : $categorySlices) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float doubleValue = (((float) ((Number) ((Pair) obj).getSecond()).doubleValue()) / $total) * 360.0f;
            DrawScope.drawArc-yD3GUKo$default(drawScope, ((Color) $colors.get(i % $colors.size())).unbox-impl(), startAngle, doubleValue, false, 0L, 0L, 0.0f, stroke, (ColorFilter) null, 0, 880, (Object) null);
            startAngle += doubleValue;
            drawScope = $this$Canvas;
            i = i2;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PulsingMicButton(final boolean r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.ui.Modifier r38, androidx.compose.runtime.Composer r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.PulsingMicButton(boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final float PulsingMicButton$lambda$50(State<Float> state) {
        return ((Number) state.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PulsingMicButton$lambda$52$lambda$51(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    public static final ImageVector getAccountIcon(AccountType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return AccountBalanceWalletKt.getAccountBalanceWallet(Icons.INSTANCE.getDefault());
            case 2:
                return AccountBalanceWalletKt.getAccountBalanceWallet(Icons.INSTANCE.getDefault());
            case 3:
                return AccountBalanceWalletKt.getAccountBalanceWallet(Icons.INSTANCE.getDefault());
            case 4:
                return PaymentsKt.getPayments(Icons.INSTANCE.getDefault());
            case 5:
                return CreditCardKt.getCreditCard(Icons.INSTANCE.getDefault());
            case 6:
                return AccountBalanceWalletKt.getAccountBalanceWallet(Icons.INSTANCE.getDefault());
            case 7:
                return AccountBalanceKt.getAccountBalance(Icons.INSTANCE.getDefault());
            case 8:
                return AccountBalanceWalletKt.getAccountBalanceWallet(Icons.INSTANCE.getDefault());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final ImageVector getCategoryIcon(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String lower = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lower, "toLowerCase(...)");
        if (StringsKt.contains$default(lower, "food", false, 2, (Object) null) || StringsKt.contains$default(lower, "খাবার", false, 2, (Object) null) || StringsKt.contains$default(lower, "dining", false, 2, (Object) null)) {
            return RestaurantKt.getRestaurant(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "grocer", false, 2, (Object) null) || StringsKt.contains$default(lower, "বাজার", false, 2, (Object) null) || StringsKt.contains$default(lower, "cart", false, 2, (Object) null)) {
            return ShoppingCartKt.getShoppingCart(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "transport", false, 2, (Object) null) || StringsKt.contains$default(lower, "যাতায়াত", false, 2, (Object) null) || StringsKt.contains$default(lower, "bus", false, 2, (Object) null)) {
            return DirectionsBusKt.getDirectionsBus(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "bill", false, 2, (Object) null) || StringsKt.contains$default(lower, "বিল", false, 2, (Object) null) || StringsKt.contains$default(lower, "utility", false, 2, (Object) null)) {
            return ReceiptLongKt.getReceiptLong(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "shop", false, 2, (Object) null) || StringsKt.contains$default(lower, "কেনাকাটা", false, 2, (Object) null)) {
            return ShoppingBagKt.getShoppingBag(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "movie", false, 2, (Object) null) || StringsKt.contains$default(lower, "entertainment", false, 2, (Object) null) || StringsKt.contains$default(lower, "বিনোদন", false, 2, (Object) null)) {
            return MovieKt.getMovie(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "health", false, 2, (Object) null) || StringsKt.contains$default(lower, "চিকিৎসা", false, 2, (Object) null) || StringsKt.contains$default(lower, "medical", false, 2, (Object) null)) {
            return MedicalServicesKt.getMedicalServices(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "school", false, 2, (Object) null) || StringsKt.contains$default(lower, "education", false, 2, (Object) null) || StringsKt.contains$default(lower, "পড়াশোনা", false, 2, (Object) null)) {
            return SchoolKt.getSchool(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "salary", false, 2, (Object) null) || StringsKt.contains$default(lower, "বেতন", false, 2, (Object) null)) {
            return AccountBalanceKt.getAccountBalance(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "free", false, 2, (Object) null) || StringsKt.contains$default(lower, "laptop", false, 2, (Object) null)) {
            return LaptopKt.getLaptop(Icons.INSTANCE.getDefault());
        }
        if (StringsKt.contains$default(lower, "gift", false, 2, (Object) null) || StringsKt.contains$default(lower, "উপহার", false, 2, (Object) null)) {
            return RedeemKt.getRedeem(Icons.INSTANCE.getDefault());
        }
        return CategoryKt.getCategory(Icons.INSTANCE.getDefault());
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05c5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x053c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TakaPulseSwitch(final boolean r70, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r71, androidx.compose.ui.Modifier r72, boolean r73, androidx.compose.runtime.Composer r74, final int r75, final int r76) {
        /*
            Method dump skipped, instructions count: 1507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TakaPulseSwitch(boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final float TakaPulseSwitch$lambda$55(State<Dp> state) {
        return ((Dp) state.getValue()).unbox-impl();
    }

    private static final long TakaPulseSwitch$lambda$56(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    private static final long TakaPulseSwitch$lambda$57(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseSwitch$lambda$60$lambda$59(Function1 $onCheckedChange, boolean $checked) {
        if ($onCheckedChange != null) {
            $onCheckedChange.invoke(Boolean.valueOf(!$checked));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TakaPulseSwitchWithLabel(final boolean r46, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r47, androidx.compose.ui.Modifier r48, boolean r49, boolean r50, androidx.compose.runtime.Composer r51, final int r52, final int r53) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TakaPulseSwitchWithLabel(boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit TakaPulseSwitchWithLabel$lambda$66$lambda$65(Function1 $onCheckedChange, boolean $checked) {
        $onCheckedChange.invoke(Boolean.valueOf(!$checked));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit TakaPulseSwitchWithLabel$lambda$69$lambda$68(boolean r84, boolean r85, androidx.compose.runtime.Composer r86, int r87) {
        /*
            Method dump skipped, instructions count: 678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.CommonComponentsKt.TakaPulseSwitchWithLabel$lambda$69$lambda$68(boolean, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }
}
