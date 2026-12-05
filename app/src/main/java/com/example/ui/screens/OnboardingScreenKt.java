package com.example.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowForwardKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingScreen.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\u001a\\\u0010\u0000\u001a\u00020\u00012M\u0010\u0002\u001aI\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010\t\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"OnboardingScreen", "", "onComplete", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "languageCode", "currencyCode", "pin", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "app", "selectedLanguage", "selectedCurrency", "enablePinLock", ""}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class OnboardingScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$44(Function3 function3, int i, Composer composer, int i2) {
        OnboardingScreen(function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x07e3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x059e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x048b A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void OnboardingScreen(kotlin.jvm.functions.Function3<? super java.lang.String, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r141, androidx.compose.runtime.Composer r142, final int r143) {
        /*
            Method dump skipped, instructions count: 2277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.OnboardingScreenKt.OnboardingScreen(kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    private static final String OnboardingScreen$lambda$1(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String OnboardingScreen$lambda$4(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String OnboardingScreen$lambda$7(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final boolean OnboardingScreen$lambda$10(MutableState<Boolean> mutableState) {
        return ((Boolean) ((State) mutableState).getValue()).booleanValue();
    }

    private static final void OnboardingScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:105:0x09e3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0ae9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0af5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0b2e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0c08  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0c14  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0c4b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0cf6  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0df0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0ed6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0eae  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0d77  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0c61  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0c1a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0b44  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0afb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0890 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x06b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x066a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x040f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x05af A[EDGE_INSN: B:69:0x05af->B:70:0x05af BREAK  A[LOOP:0: B:49:0x0496->B:63:0x0577], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0658  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x069d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x074a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0928  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit OnboardingScreen$lambda$43$lambda$42$lambda$37(final boolean r123, final androidx.compose.runtime.MutableState r124, final androidx.compose.runtime.MutableState r125, androidx.compose.runtime.MutableState r126, final androidx.compose.runtime.MutableState r127, androidx.compose.foundation.layout.ColumnScope r128, androidx.compose.runtime.Composer r129, int r130) {
        /*
            Method dump skipped, instructions count: 3804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.OnboardingScreenKt.OnboardingScreen$lambda$43$lambda$42$lambda$37(boolean, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$20$lambda$19$lambda$16$lambda$15(String $code, MutableState $selectedLanguage$delegate) {
        $selectedLanguage$delegate.setValue($code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x019d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$20$lambda$19$lambda$18(boolean r51, java.lang.String r52, androidx.compose.runtime.Composer r53, int r54) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.OnboardingScreenKt.OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$20$lambda$19$lambda$18(boolean, java.lang.String, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$27$lambda$26$lambda$23$lambda$22(String $code, MutableState $selectedCurrency$delegate) {
        $selectedCurrency$delegate.setValue($code);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0140  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$27$lambda$26$lambda$25(boolean r49, java.lang.String r50, androidx.compose.runtime.Composer r51, int r52) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.OnboardingScreenKt.OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$27$lambda$26$lambda$25(boolean, java.lang.String, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$31$lambda$30$lambda$29(MutableState $enablePinLock$delegate, boolean it) {
        OnboardingScreen$lambda$11($enablePinLock$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$34$lambda$33(MutableState $pin$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() <= 4) {
            String str = it;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i < str.length()) {
                    if (!Character.isDigit(str.charAt(i))) {
                        break;
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
            if (z) {
                $pin$delegate.setValue(it);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$37$lambda$36$lambda$35(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C264@12201L48:OnboardingScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1869437954, $changed, -1, "com.example.ui.screens.OnboardingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:264)");
            }
            TextKt.Text--4IGK_g($isBn ? "৪ ডিজিট পিন" : "4-digit PIN", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$39$lambda$38(Function3 $onComplete, MutableState $enablePinLock$delegate, MutableState $pin$delegate, MutableState $selectedLanguage$delegate, MutableState $selectedCurrency$delegate) {
        String finalPin = (OnboardingScreen$lambda$10($enablePinLock$delegate) && OnboardingScreen$lambda$7($pin$delegate).length() == 4) ? OnboardingScreen$lambda$7($pin$delegate) : null;
        $onComplete.invoke(OnboardingScreen$lambda$1($selectedLanguage$delegate), OnboardingScreen$lambda$4($selectedCurrency$delegate), finalPin);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit OnboardingScreen$lambda$43$lambda$42$lambda$41(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Function0 function0;
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C288@13222L441:OnboardingScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-125578287, $changed, -1, "com.example.ui.screens.OnboardingScreen.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:288)");
            }
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier = Modifier.Companion;
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap currentCompositionLocalMap = $composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier($composer, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i = ((((384 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer composer = Updater.constructor-impl($composer);
            Updater.set-impl(composer, rowMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                composer.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                composer.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.set-impl(composer, materializeModifier, ComposeUiNode.Companion.getSetModifier());
            int i2 = (i >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            RowScope rowScope = RowScopeInstance.INSTANCE;
            int i3 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 543325305, "C289@13296L195,294@13512L39,295@13572L73:OnboardingScreen.kt#2thlc2");
            TextKt.Text--4IGK_g($isBn ? "শুরু করুন" : "Get Started", (Modifier) null, 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131030);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            IconKt.Icon-ww6aTOc(ArrowForwardKt.getArrowForward(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
