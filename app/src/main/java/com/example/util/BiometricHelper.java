package com.example.util;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.example.BuildConfig;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: BiometricHelper.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007JL\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0017JT\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0017¨\u0006\u001b"}, d2 = {"Lcom/example/util/BiometricHelper;", "", "<init>", "()V", "isSystemLockAvailable", "", "context", "Landroid/content/Context;", "checkBiometricStatus", "Lcom/example/util/BiometricHelper$BiometricStatus;", "isBiometricAvailable", "openBiometricEnrollSettings", "", "showSystemLockPrompt", "activity", "Landroidx/fragment/app/FragmentActivity;", "title", "", "subtitle", "description", "onSuccess", "Lkotlin/Function0;", "onError", "Lkotlin/Function1;", "showBiometricPrompt", "negativeButtonText", "BiometricStatus", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes5.dex */
public final class BiometricHelper {
    public static final int $stable = 0;
    public static final BiometricHelper INSTANCE = new BiometricHelper();

    /* compiled from: BiometricHelper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/example/util/BiometricHelper$BiometricStatus;", "", "<init>", "(Ljava/lang/String;I)V", "AVAILABLE", "NONE_ENROLLED", "NO_HARDWARE", "HARDWARE_UNAVAILABLE", "SECURITY_UPDATE_REQUIRED", "UNSUPPORTED", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes5.dex */
    public enum BiometricStatus {
        AVAILABLE,
        NONE_ENROLLED,
        NO_HARDWARE,
        HARDWARE_UNAVAILABLE,
        SECURITY_UPDATE_REQUIRED,
        UNSUPPORTED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<BiometricStatus> getEntries() {
            return $ENTRIES;
        }
    }

    private BiometricHelper() {
    }

    public final boolean isSystemLockAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("keyguard");
        KeyguardManager keyguardManager = systemService instanceof KeyguardManager ? (KeyguardManager) systemService : null;
        boolean isDeviceSecure = keyguardManager != null && keyguardManager.isDeviceSecure();
        BiometricManager biometricManager = BiometricManager.from(context);
        Intrinsics.checkNotNullExpressionValue(biometricManager, "from(...)");
        boolean canAuth = biometricManager.canAuthenticate(32783) == 0;
        return isDeviceSecure || canAuth;
    }

    public final BiometricStatus checkBiometricStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BiometricManager biometricManager = BiometricManager.from(context);
        Intrinsics.checkNotNullExpressionValue(biometricManager, "from(...)");
        switch (biometricManager.canAuthenticate(255)) {
            case 0:
                return BiometricStatus.AVAILABLE;
            case BuildConfig.VERSION_CODE /* 1 */:
                return BiometricStatus.HARDWARE_UNAVAILABLE;
            case 11:
                return BiometricStatus.NONE_ENROLLED;
            case 12:
                return BiometricStatus.NO_HARDWARE;
            case 15:
                return BiometricStatus.SECURITY_UPDATE_REQUIRED;
            default:
                return BiometricStatus.UNSUPPORTED;
        }
    }

    public final boolean isBiometricAvailable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return checkBiometricStatus(context) == BiometricStatus.AVAILABLE;
    }

    public final void openBiometricEnrollSettings(Context context) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 30) {
            intent = new Intent("android.settings.BIOMETRIC_ENROLL");
            intent.putExtra("android.provider.extra.BIOMETRIC_AUTHENTICATORS_ALLOWED", 32783);
        } else {
            intent = new Intent("android.settings.SECURITY_SETTINGS");
        }
        try {
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            try {
                Intent fallbackIntent = new Intent("android.settings.SECURITY_SETTINGS");
                fallbackIntent.addFlags(268435456);
                context.startActivity(fallbackIntent);
            } catch (Exception e2) {
            }
        }
    }

    public static /* synthetic */ void showSystemLockPrompt$default(BiometricHelper biometricHelper, FragmentActivity fragmentActivity, String str, String str2, String str3, Function0 function0, Function1 function1, int i, Object obj) {
        String str4;
        if ((i & 8) == 0) {
            str4 = str3;
        } else {
            str4 = null;
        }
        biometricHelper.showSystemLockPrompt(fragmentActivity, str, str2, str4, function0, function1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b8, code lost:
    
        r6.setDescription(r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0063 A[Catch: Exception -> 0x0079, TryCatch #1 {Exception -> 0x0079, blocks: (B:3:0x002f, B:5:0x0057, B:10:0x0063, B:11:0x0069), top: B:2:0x002f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showSystemLockPrompt(androidx.fragment.app.FragmentActivity r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, final kotlin.jvm.functions.Function0<kotlin.Unit> r13, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r14) {
        /*
            r8 = this;
            java.lang.String r0 = "setConfirmationRequired(...)"
            java.lang.String r1 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            java.lang.String r1 = "title"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            java.lang.String r1 = "subtitle"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            java.lang.String r1 = "onSuccess"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            java.lang.String r1 = "onError"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            r1 = r9
            android.content.Context r1 = (android.content.Context) r1
            java.util.concurrent.Executor r1 = androidx.core.content.ContextCompat.getMainExecutor(r1)
            java.lang.String r2 = "getMainExecutor(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            com.example.util.BiometricHelper$showSystemLockPrompt$callback$1 r2 = new com.example.util.BiometricHelper$showSystemLockPrompt$callback$1
            r2.<init>()
            r3 = 1
            r4 = 0
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r5 = new androidx.biometric.BiometricPrompt$PromptInfo$Builder     // Catch: java.lang.Exception -> L79
            r5.<init>()     // Catch: java.lang.Exception -> L79
            r6 = r10
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L79
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r5 = r5.setTitle(r6)     // Catch: java.lang.Exception -> L79
            r6 = r11
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L79
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r5 = r5.setSubtitle(r6)     // Catch: java.lang.Exception -> L79
            r6 = 32783(0x800f, float:4.5939E-41)
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r5 = r5.setAllowedAuthenticators(r6)     // Catch: java.lang.Exception -> L79
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r5 = r5.setConfirmationRequired(r4)     // Catch: java.lang.Exception -> L79
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Exception -> L79
            r6 = r12
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L79
            if (r6 == 0) goto L60
            boolean r6 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L79
            if (r6 == 0) goto L5e
            goto L60
        L5e:
            r6 = r4
            goto L61
        L60:
            r6 = r3
        L61:
            if (r6 != 0) goto L69
            r6 = r12
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6     // Catch: java.lang.Exception -> L79
            r5.setDescription(r6)     // Catch: java.lang.Exception -> L79
        L69:
            androidx.biometric.BiometricPrompt r6 = new androidx.biometric.BiometricPrompt     // Catch: java.lang.Exception -> L79
            r7 = r2
            androidx.biometric.BiometricPrompt$AuthenticationCallback r7 = (androidx.biometric.BiometricPrompt.AuthenticationCallback) r7     // Catch: java.lang.Exception -> L79
            r6.<init>(r9, r1, r7)     // Catch: java.lang.Exception -> L79
            androidx.biometric.BiometricPrompt$PromptInfo r7 = r5.build()     // Catch: java.lang.Exception -> L79
            r6.authenticate(r7)     // Catch: java.lang.Exception -> L79
            goto Lda
        L79:
            r5 = move-exception
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r6 = new androidx.biometric.BiometricPrompt$PromptInfo$Builder     // Catch: java.lang.Exception -> Lce
            r6.<init>()     // Catch: java.lang.Exception -> Lce
            r7 = r10
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Exception -> Lce
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r6 = r6.setTitle(r7)     // Catch: java.lang.Exception -> Lce
            r7 = r11
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Exception -> Lce
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r6 = r6.setSubtitle(r7)     // Catch: java.lang.Exception -> Lce
            r7 = 255(0xff, float:3.57E-43)
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r6 = r6.setAllowedAuthenticators(r7)     // Catch: java.lang.Exception -> Lce
            r7 = 17039360(0x1040000, float:2.424457E-38)
            java.lang.String r7 = r9.getString(r7)     // Catch: java.lang.Exception -> Lce
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7     // Catch: java.lang.Exception -> Lce
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r6 = r6.setNegativeButtonText(r7)     // Catch: java.lang.Exception -> Lce
            androidx.biometric.BiometricPrompt$PromptInfo$Builder r6 = r6.setConfirmationRequired(r4)     // Catch: java.lang.Exception -> Lce
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> Lce
            r0 = r12
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> Lce
            if (r0 == 0) goto Lb6
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Exception -> Lce
            if (r0 == 0) goto Lb5
            goto Lb6
        Lb5:
            r3 = r4
        Lb6:
            if (r3 != 0) goto Lbe
            r0 = r12
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> Lce
            r6.setDescription(r0)     // Catch: java.lang.Exception -> Lce
        Lbe:
            androidx.biometric.BiometricPrompt r0 = new androidx.biometric.BiometricPrompt     // Catch: java.lang.Exception -> Lce
            r3 = r2
            androidx.biometric.BiometricPrompt$AuthenticationCallback r3 = (androidx.biometric.BiometricPrompt.AuthenticationCallback) r3     // Catch: java.lang.Exception -> Lce
            r0.<init>(r9, r1, r3)     // Catch: java.lang.Exception -> Lce
            androidx.biometric.BiometricPrompt$PromptInfo r3 = r6.build()     // Catch: java.lang.Exception -> Lce
            r0.authenticate(r3)     // Catch: java.lang.Exception -> Lce
            goto Lda
        Lce:
            r0 = move-exception
            java.lang.String r3 = r0.getLocalizedMessage()
            if (r3 != 0) goto Ld7
            java.lang.String r3 = "সিস্টেম লক শুরু করা যায়নি"
        Ld7:
            r14.invoke(r3)
        Lda:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.util.BiometricHelper.showSystemLockPrompt(androidx.fragment.app.FragmentActivity, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1):void");
    }

    public static /* synthetic */ void showBiometricPrompt$default(BiometricHelper biometricHelper, FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, Function0 function0, Function1 function1, int i, Object obj) {
        String str5;
        if ((i & 16) == 0) {
            str5 = str4;
        } else {
            str5 = null;
        }
        biometricHelper.showBiometricPrompt(fragmentActivity, str, str2, str3, str5, function0, function1);
    }

    public final void showBiometricPrompt(FragmentActivity activity, String title, String subtitle, String negativeButtonText, String description, final Function0<Unit> onSuccess, final Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(negativeButtonText, "negativeButtonText");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Executor executor = ContextCompat.getMainExecutor((Context) activity);
        Intrinsics.checkNotNullExpressionValue(executor, "getMainExecutor(...)");
        BiometricPrompt.AuthenticationCallback authenticationCallback = new BiometricPrompt.AuthenticationCallback() { // from class: com.example.util.BiometricHelper$showBiometricPrompt$callback$1
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onAuthenticationSucceeded(result);
                onSuccess.invoke();
            }

            public void onAuthenticationError(int errorCode, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(errorCode, errString);
                if (errorCode != 10 && errorCode != 13 && errorCode != 5) {
                    onError.invoke(errString.toString());
                }
            }

            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                onError.invoke("আঙুলের ছাপ বা ফেস মেলেনি! আবার চেষ্টা করুন।");
            }
        };
        BiometricPrompt.PromptInfo.Builder promptBuilder = new BiometricPrompt.PromptInfo.Builder().setTitle(title).setSubtitle(subtitle).setAllowedAuthenticators(255).setNegativeButtonText(negativeButtonText).setConfirmationRequired(false);
        Intrinsics.checkNotNullExpressionValue(promptBuilder, "setConfirmationRequired(...)");
        String str = description;
        if (!(str == null || StringsKt.isBlank(str))) {
            promptBuilder.setDescription(description);
        }
        BiometricPrompt biometricPrompt = new BiometricPrompt(activity, executor, authenticationCallback);
        biometricPrompt.authenticate(promptBuilder.build());
    }
}
