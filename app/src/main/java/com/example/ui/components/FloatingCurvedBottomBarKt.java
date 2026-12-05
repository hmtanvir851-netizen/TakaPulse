package com.example.ui.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.example.ui.navigation.Screen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingCurvedBottomBar.kt */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001a?\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\u0010\f\u001a3\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0003¢\u0006\u0002\u0010\u0012¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002"}, d2 = {"FloatingCurvedBottomBar", "", "navController", "Landroidx/navigation/NavController;", "currentRoute", "", "isBn", "", "onAddClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "(Landroidx/navigation/NavController;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "CurvedNavItem", "screen", "Lcom/example/ui/navigation/Screen;", "isSelected", "onClick", "(Lcom/example/ui/navigation/Screen;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "iconColor", "Landroidx/compose/ui/graphics/Color;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes8.dex */
public final class FloatingCurvedBottomBarKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit CurvedNavItem$lambda$29(Screen screen, boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        CurvedNavItem(screen, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$25(NavController navController, String str, boolean z, Function0 function0, Modifier modifier, int i, int i2, Composer composer, int i3) {
        FloatingCurvedBottomBar(navController, str, z, function0, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x06b6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05ea A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x04ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FloatingCurvedBottomBar(final androidx.navigation.NavController r79, final java.lang.String r80, final boolean r81, final kotlin.jvm.functions.Function0<kotlin.Unit> r82, androidx.compose.ui.Modifier r83, androidx.compose.runtime.Composer r84, final int r85, final int r86) {
        /*
            Method dump skipped, instructions count: 1749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.FloatingCurvedBottomBarKt.FloatingCurvedBottomBar(androidx.navigation.NavController, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0457 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit FloatingCurvedBottomBar$lambda$24$lambda$20(final java.lang.String r73, boolean r74, final androidx.navigation.NavController r75, androidx.compose.runtime.Composer r76, int r77) {
        /*
            Method dump skipped, instructions count: 1426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20(java.lang.String, boolean, androidx.navigation.NavController, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$4$lambda$3(String $currentRoute, final NavController $navController) {
        if (!Intrinsics.areEqual($currentRoute, Screen.Home.INSTANCE.getRoute())) {
            $navController.navigate(Screen.Home.INSTANCE.getRoute(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$4$lambda$3$lambda$2($navController, (NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$4$lambda$3$lambda$2(NavController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$4$lambda$3$lambda$2$lambda$1((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$4$lambda$3$lambda$2$lambda$1(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$8$lambda$7(String $currentRoute, final NavController $navController) {
        if (!Intrinsics.areEqual($currentRoute, Screen.Wallets.INSTANCE.getRoute())) {
            $navController.navigate(Screen.Wallets.INSTANCE.getRoute(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$8$lambda$7$lambda$6($navController, (NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$8$lambda$7$lambda$6(NavController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$13$lambda$12(String $currentRoute, final NavController $navController) {
        if (!Intrinsics.areEqual($currentRoute, Screen.Debts.INSTANCE.getRoute())) {
            $navController.navigate(Screen.Debts.INSTANCE.getRoute(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj) {
                    return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$13$lambda$12$lambda$11($navController, (NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$13$lambda$12$lambda$11(NavController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$13$lambda$12$lambda$11$lambda$10((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$13$lambda$12$lambda$11$lambda$10(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16(String $currentRoute, final NavController $navController) {
        if (!Intrinsics.areEqual($currentRoute, Screen.Settings.INSTANCE.getRoute())) {
            $navController.navigate(Screen.Settings.INSTANCE.getRoute(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj) {
                    return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15($navController, (NavOptionsBuilder) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(NavController $navController, NavOptionsBuilder $this$navigate) {
        Intrinsics.checkNotNullParameter($this$navigate, "$this$navigate");
        $this$navigate.popUpTo(NavGraph.Companion.findStartDestination($navController.getGraph()).getId(), new Function1() { // from class: com.example.ui.components.FloatingCurvedBottomBarKt$$ExternalSyntheticLambda9
            public final Object invoke(Object obj) {
                return FloatingCurvedBottomBarKt.FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14((PopUpToBuilder) obj);
            }
        });
        $this$navigate.setLaunchSingleTop(true);
        $this$navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit FloatingCurvedBottomBar$lambda$24$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15$lambda$14(PopUpToBuilder $this$popUpTo) {
        Intrinsics.checkNotNullParameter($this$popUpTo, "$this$popUpTo");
        $this$popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0232  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void CurvedNavItem(final com.example.ui.navigation.Screen r54, final boolean r55, final boolean r56, final kotlin.jvm.functions.Function0<kotlin.Unit> r57, androidx.compose.runtime.Composer r58, final int r59) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.components.FloatingCurvedBottomBarKt.CurvedNavItem(com.example.ui.navigation.Screen, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final long CurvedNavItem$lambda$26(State<Color> state) {
        return ((Color) state.getValue()).unbox-impl();
    }
}
