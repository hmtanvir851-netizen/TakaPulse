package com.example.ui.screens;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PinLockScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aj\u0010\u0000\u001a\u00020\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\n\u0010\u000b\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u008a\u008e\u0002"}, d2 = {"PinLockScreen", "", "errorMessage", "", "isBiometricEnabled", "", "isPinEnabled", "onPinEntered", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "enteredPin", "onBiometricUnlock", "Lkotlin/Function0;", "isBangla", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)V", "app", "localError"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class PinLockScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PinLockScreen$lambda$22(String str, boolean z, boolean z2, Function1 function1, Function0 function0, boolean z3, int i, int i2, Composer composer, int i3) {
        PinLockScreen(str, z, z2, function1, function0, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x062e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x06f2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0829  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0994  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0aa4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0ae3  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0bbc  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0d0c  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0fb9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0af9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0ab4  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x09f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0884 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0644 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0501 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x05f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PinLockScreen(java.lang.String r143, boolean r144, boolean r145, final kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.Boolean> r146, kotlin.jvm.functions.Function0<kotlin.Unit> r147, boolean r148, androidx.compose.runtime.Composer r149, final int r150, final int r151) {
        /*
            Method dump skipped, instructions count: 4057
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.PinLockScreenKt.PinLockScreen(java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    private static final String PinLockScreen$lambda$3(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String PinLockScreen$lambda$6(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit PinLockScreen$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$13$lambda$12(String $key, boolean $isBiometricEnabled, Function0 $onBiometricUnlock, Function1 $onPinEntered, boolean $isBangla, MutableState $enteredPin$delegate, MutableState $localError$delegate) {
        if (Intrinsics.areEqual($key, "bio")) {
            if ($isBiometricEnabled) {
                $onBiometricUnlock.invoke();
            }
        } else if (Intrinsics.areEqual($key, "back")) {
            if (PinLockScreen$lambda$3($enteredPin$delegate).length() > 0) {
                $enteredPin$delegate.setValue(StringsKt.dropLast(PinLockScreen$lambda$3($enteredPin$delegate), 1));
                $localError$delegate.setValue(null);
            }
        } else if (PinLockScreen$lambda$3($enteredPin$delegate).length() < 4) {
            String newPin = PinLockScreen$lambda$3($enteredPin$delegate) + $key;
            $enteredPin$delegate.setValue(newPin);
            $localError$delegate.setValue(null);
            if (newPin.length() == 4) {
                boolean success = ((Boolean) $onPinEntered.invoke(newPin)).booleanValue();
                if (!success) {
                    $localError$delegate.setValue($isBangla ? "ভুল পিন, আবার চেষ্টা করুন" : "Incorrect PIN, try again");
                    $enteredPin$delegate.setValue("");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00d8, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11.rememberedValue(), java.lang.Integer.valueOf(r29)) == false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit PinLockScreen$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(java.lang.String r48, boolean r49, androidx.compose.runtime.Composer r50, int r51) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.PinLockScreenKt.PinLockScreen$lambda$21$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16$lambda$15(java.lang.String, boolean, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }
}
