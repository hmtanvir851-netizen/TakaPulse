package com.example.auth;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;

import androidx.compose.runtime.MutableState;
import androidx.core.content.ContextCompat;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.NoCredentialException;

import com.example.R;
import com.example.viewmodel.TakaPulseViewModel;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseAuthWebException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.auth.OAuthProvider;

import java.lang.ref.WeakReference;
import java.util.Locale;
import java.util.concurrent.Executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final class GoogleAuthHelper {
    private static final String TAG = "GoogleAuthHelper";
    private static final String PREFS_NAME = "takapulse_prefs";
    private static final String KEY_USER_NAME = "key_user_name";
    private static final String KEY_USER_EMAIL = "key_user_email";
    private static final String KEY_USER_PHOTO_URI = "key_user_photo_uri";

    private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    private static volatile WeakReference<TakaPulseViewModel> activeViewModelRef = new WeakReference<>(null);
    private static volatile String lastSyncedUid = null;
    private static volatile boolean pendingAuthChecked = false;

    private GoogleAuthHelper() {}

    public static void setActiveViewModel(TakaPulseViewModel viewModel) {
        if (viewModel == null) return;
        activeViewModelRef = new WeakReference<>(viewModel);
        syncUserToViewModel(viewModel);
    }

    public static void syncUserToViewModel(TakaPulseViewModel viewModel) {
        if (viewModel == null) return;
        try {
            checkPendingAuthOnSync(viewModel);

            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            if (user == null) return;

            String uid = user.getUid();
            String userEmail = user.getEmail() != null ? user.getEmail().trim() : "";
            String currentEmail = null;
            try {
                if (viewModel.getUserEmail() != null) {
                    currentEmail = viewModel.getUserEmail().getValue();
                }
            } catch (Throwable ignored) {}
            String trimmedCurrentEmail = currentEmail != null ? currentEmail.trim() : "";

            boolean uidChanged = (lastSyncedUid == null || !lastSyncedUid.equals(uid));
            boolean emailMissing = trimmedCurrentEmail.isEmpty();
            boolean emailMismatch = !userEmail.isEmpty() && !userEmail.equalsIgnoreCase(trimmedCurrentEmail);

            if (uidChanged || emailMissing || emailMismatch) {
                boolean wasColdSync = (lastSyncedUid == null);
                applyFirebaseUserToViewModel(viewModel, user);
                if (wasColdSync) {
                    viewModel.clearUserMessage();
                }
                lastSyncedUid = uid;
            }
        } catch (Throwable t) {
            Log.w(TAG, "Failed to sync Firebase user to ViewModel", t);
        }
    }

    private static void checkPendingAuthOnSync(final TakaPulseViewModel viewModel) {
        if (pendingAuthChecked) return;
        pendingAuthChecked = true;
        try {
            Task<AuthResult> pendingTask = FirebaseAuth.getInstance().getPendingAuthResult();
            if (pendingTask != null) {
                pendingTask.addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                    @Override
                    public void onSuccess(AuthResult authResult) {
                        FirebaseUser user = authResult != null ? authResult.getUser() : null;
                        if (user == null) {
                            user = FirebaseAuth.getInstance().getCurrentUser();
                        }
                        if (user != null) {
                            applyFirebaseUserToViewModel(viewModel, user);
                            viewModel.clearUserMessage();
                            lastSyncedUid = user.getUid();
                        }
                    }
                });
            }
        } catch (Throwable t) {
            Log.w(TAG, "Pending auth check failed", t);
        }
    }

    public static boolean isSignedIn() {
        try {
            return FirebaseAuth.getInstance().getCurrentUser() != null;
        } catch (Throwable t) {
            return false;
        }
    }

    public static String getConnectedEmail() {
        try {
            FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
            if (user != null && user.getEmail() != null) {
                return user.getEmail();
            }
        } catch (Throwable ignored) {}
        return "";
    }

    public static int getAuthTick(MutableState<Integer> tickState) {
        if (tickState != null && tickState.getValue() != null) {
            return tickState.getValue().intValue();
        }
        return 0;
    }

    public static String getStatusText(boolean isBn, MutableState<Integer> tickState) {
        getAuthTick(tickState);
        if (isSignedIn()) {
            String email = getConnectedEmail();
            if (email != null && !email.isEmpty()) {
                return isBn ? ("✓ Google অ্যাকাউন্ট সংযুক্ত (" + email + ")") : ("✓ Connected: " + email);
            }
            return isBn ? "✓ Google অ্যাকাউন্ট সংযুক্ত" : "✓ Connected with Google";
        }
        return isBn ? "Google অ্যাকাউন্ট সাইন-ইন করা নেই" : "Not signed in with Google";
    }

    public static String getSignInButtonText(boolean isBn, MutableState<Boolean> loadingState, MutableState<Integer> tickState) {
        getAuthTick(tickState);
        boolean loading = loadingState != null && Boolean.TRUE.equals(loadingState.getValue());
        if (loading) {
            return isBn ? "সাইন-ইন হচ্ছে..." : "Signing in...";
        }
        if (isSignedIn()) {
            return isBn ? "অ্যাকাউন্ট পরিবর্তন" : "Switch Account";
        }
        return isBn ? "Google দিয়ে সাইন-ইন করুন" : "Sign in with Google";
    }

    public static String getSignOutButtonText(boolean isBn) {
        return isBn ? "সাইন-আউট" : "Sign Out";
    }

    public static String getAuthScreenButtonText(boolean isBn, MutableState<Boolean> loadingState) {
        boolean loading = loadingState != null && Boolean.TRUE.equals(loadingState.getValue());
        if (loading) {
            return isBn ? "Google সাইন-ইন হচ্ছে..." : "Signing in with Google...";
        }
        return isBn ? "Google দিয়ে চালিয়ে যান" : "Continue with Google";
    }

    public static boolean isNotLoading(MutableState<Boolean> loadingState) {
        return loadingState == null || !Boolean.TRUE.equals(loadingState.getValue());
    }

    public static Function0<Unit> createAuthScreenClick(
            final Context context,
            final boolean isBn,
            final Function0<Unit> onAuthSuccess,
            final MutableState<Boolean> loadingState) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                signInFromAuthScreen(context, isBn, onAuthSuccess, loadingState);
                return Unit.INSTANCE;
            }
        };
    }

    public static Function0<Unit> createSettingsSignInClick(
            final Context context,
            final boolean isBn,
            final MutableState<Boolean> loadingState,
            final MutableState<Integer> authTickState) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                signInFromSettings(context, activeViewModelRef.get(), isBn, loadingState, authTickState);
                return Unit.INSTANCE;
            }
        };
    }

    public static Function0<Unit> createSettingsSignOutClick(
            final Context context,
            final boolean isBn,
            final MutableState<Boolean> loadingState,
            final MutableState<Integer> authTickState) {
        return new Function0<Unit>() {
            @Override
            public Unit invoke() {
                signOutFromSettings(context, activeViewModelRef.get(), isBn, loadingState, authTickState);
                return Unit.INSTANCE;
            }
        };
    }

    public static void signInFromAuthScreen(
            final Context context,
            final boolean isBn,
            final Function0<Unit> onAuthSuccess,
            final MutableState<Boolean> loadingState) {
        if (context == null) return;
        if (loadingState != null && Boolean.TRUE.equals(loadingState.getValue())) {
            return;
        }
        setBooleanState(loadingState, true);

        startGoogleSignInChain(context, isBn, isSignedIn(), new AuthCallback() {
            @Override
            public void onSuccess(final FirebaseUser user) {
                MAIN_HANDLER.post(new Runnable() {
                    @Override
                    public void run() {
                        setBooleanState(loadingState, false);
                        saveUserToPrefsAndVm(context, user, null);
                        String displayName = resolveDisplayName(user);
                        String msg = isBn
                                ? ("স্বাগতম, " + displayName + "! Google সাইন-ইন সফল হয়েছে।")
                                : ("Welcome, " + displayName + "! Signed in with Google.");
                        showFeedback(context, null, msg);
                        if (onAuthSuccess != null) {
                            onAuthSuccess.invoke();
                        }
                    }
                });
            }

            @Override
            public void onCancelled() {
                MAIN_HANDLER.post(new Runnable() {
                    @Override
                    public void run() {
                        setBooleanState(loadingState, false);
                        String msg = isBn ? "Google সাইন-ইন বাতিল করা হয়েছে" : "Google sign-in cancelled";
                        Toast.makeText(context.getApplicationContext(), msg, Toast.LENGTH_SHORT).show();
                    }
                });
            }

            @Override
            public void onFailure(final String errorMessage) {
                MAIN_HANDLER.post(new Runnable() {
                    @Override
                    public void run() {
                        setBooleanState(loadingState, false);
                        showFeedback(context, null, errorMessage);
                        showFailureDialogIfPossible(context, isBn, errorMessage);
                    }
                });
            }
        });
    }

    public static void signInFromSettings(
            final Context context,
            final TakaPulseViewModel viewModel,
            final boolean isBn,
            final MutableState<Boolean> loadingState,
            final MutableState<Integer> authTickState) {
        if (context == null) return;
        final TakaPulseViewModel resolvedVm = viewModel != null ? viewModel : activeViewModelRef.get();
        if (resolvedVm != null) {
            activeViewModelRef = new WeakReference<>(resolvedVm);
        }
        if (loadingState != null && Boolean.TRUE.equals(loadingState.getValue())) {
            return;
        }
        setBooleanState(loadingState, true);

        startGoogleSignInChain(context, isBn, isSignedIn(), new AuthCallback() {
            @Override
            public void onSuccess(final FirebaseUser user) {
                MAIN_HANDLER.post(new Runnable() {
                    @Override
                    public void run() {
                        setBooleanState(loadingState, false);
                        saveUserToPrefsAndVm(context, user, resolvedVm);
                        bumpIntState(authTickState);
                        String displayName = resolveDisplayName(user);
                        String msg = isBn
                                ? ("Google অ্যাকাউন্ট সংযুক্ত: " + displayName)
                                : ("Signed in as " + displayName);
                        showFeedback(context, resolvedVm, msg);
                    }
                });
            }

            @Override
            public void onCancelled() {
                MAIN_HANDLER.post(new Runnable() {
                    @Override
                    public void run() {
                        setBooleanState(loadingState, false);
                        String msg = isBn ? "সাইন-ইন বাতিল করা হয়েছে" : "Sign-in cancelled";
                        showFeedback(context, resolvedVm, msg);
                    }
                });
            }

            @Override
            public void onFailure(final String errorMessage) {
                MAIN_HANDLER.post(new Runnable() {
                    @Override
                    public void run() {
                        setBooleanState(loadingState, false);
                        showFeedback(context, resolvedVm, errorMessage);
                    }
                });
            }
        });
    }

    public static void signOutFromSettings(
            final Context context,
            final TakaPulseViewModel viewModel,
            final boolean isBn,
            final MutableState<Boolean> loadingState,
            final MutableState<Integer> authTickState) {
        if (context == null) return;
        final TakaPulseViewModel resolvedVm = viewModel != null ? viewModel : activeViewModelRef.get();
        if (loadingState != null && Boolean.TRUE.equals(loadingState.getValue())) {
            return;
        }
        setBooleanState(loadingState, true);

        try {
            FirebaseAuth.getInstance().signOut();
            lastSyncedUid = null;
        } catch (Throwable t) {
            Log.e(TAG, "Firebase signOut error", t);
        }

        try {
            GoogleSignIn.getClient(context, GoogleSignInOptions.DEFAULT_SIGN_IN).signOut();
        } catch (Throwable ignored) {}

        try {
            CredentialManager cm = CredentialManager.create(context);
            Executor executor = ContextCompat.getMainExecutor(context);
            cm.clearCredentialStateAsync(
                    new ClearCredentialStateRequest(),
                    null,
                    executor,
                    new CredentialManagerCallback<Void, ClearCredentialException>() {
                        @Override
                        public void onResult(Void result) {
                            finishSignOut(context, resolvedVm, isBn, loadingState, authTickState);
                        }

                        @Override
                        public void onError(ClearCredentialException e) {
                            Log.w(TAG, "clearCredentialState error: " + e.getMessage());
                            finishSignOut(context, resolvedVm, isBn, loadingState, authTickState);
                        }
                    });
        } catch (Throwable t) {
            Log.w(TAG, "clearCredentialState threw", t);
            finishSignOut(context, resolvedVm, isBn, loadingState, authTickState);
        }
    }

    private static void finishSignOut(
            final Context context,
            final TakaPulseViewModel viewModel,
            final boolean isBn,
            final MutableState<Boolean> loadingState,
            final MutableState<Integer> authTickState) {
        MAIN_HANDLER.post(new Runnable() {
            @Override
            public void run() {
                setBooleanState(loadingState, false);
                String guestName = isBn ? "টাকাপালস ইউজার" : "TakaPulse User";
                SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
                prefs.edit()
                        .putString(KEY_USER_NAME, guestName)
                        .putString(KEY_USER_EMAIL, "")
                        .remove(KEY_USER_PHOTO_URI)
                        .apply();
                TakaPulseViewModel vm = viewModel != null ? viewModel : activeViewModelRef.get();
                if (vm != null) {
                    String phone = safeFlowVal(vm.getUserPhone(), "+880 1700-000000");
                    String emoji = safeFlowVal(vm.getUserAvatarEmoji(), "\uD83D\uDC64");
                    vm.updateUserProfile(guestName, "", phone, null, emoji);
                }
                bumpIntState(authTickState);
                String msg = isBn ? "Google অ্যাকাউন্ট থেকে সাইন-আউট হয়েছে" : "Signed out from Google account";
                showFeedback(context, vm, msg);
            }
        });
    }

    private interface AuthCallback {
        void onSuccess(FirebaseUser user);
        void onCancelled();
        void onFailure(String errorMessage);
    }

    private static void startGoogleSignInChain(
            final Context context,
            final boolean isBn,
            final boolean clearBeforeSignIn,
            final AuthCallback callback) {
        try {
            Task<AuthResult> pendingTask = FirebaseAuth.getInstance().getPendingAuthResult();
            if (pendingTask != null) {
                pendingTask
                        .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                FirebaseUser user = authResult != null ? authResult.getUser() : null;
                                if (user == null) {
                                    user = FirebaseAuth.getInstance().getCurrentUser();
                                }
                                if (user != null) {
                                    callback.onSuccess(user);
                                } else {
                                    proceedAfterPendingCheck(context, isBn, clearBeforeSignIn, callback);
                                }
                            }
                        })
                        .addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(Exception e) {
                                Log.w(TAG, "Pending auth result failed, starting fresh flow", e);
                                proceedAfterPendingCheck(context, isBn, clearBeforeSignIn, callback);
                            }
                        });
                return;
            }
        } catch (Throwable t) {
            Log.w(TAG, "Error checking pendingAuthResult", t);
        }
        proceedAfterPendingCheck(context, isBn, clearBeforeSignIn, callback);
    }

    private static void proceedAfterPendingCheck(
            final Context context,
            final boolean isBn,
            final boolean clearBeforeSignIn,
            final AuthCallback callback) {
        if (!clearBeforeSignIn) {
            performGoogleSignIn(context, isBn, true, callback);
            return;
        }
        try {
            CredentialManager cm = CredentialManager.create(context);
            Executor executor = ContextCompat.getMainExecutor(context);
            cm.clearCredentialStateAsync(
                    new ClearCredentialStateRequest(),
                    null,
                    executor,
                    new CredentialManagerCallback<Void, ClearCredentialException>() {
                        @Override
                        public void onResult(Void result) {
                            performGoogleSignIn(context, isBn, true, callback);
                        }

                        @Override
                        public void onError(ClearCredentialException e) {
                            performGoogleSignIn(context, isBn, true, callback);
                        }
                    });
        } catch (Throwable t) {
            performGoogleSignIn(context, isBn, true, callback);
        }
    }

    private static void performGoogleSignIn(
            final Context context,
            final boolean isBn,
            final boolean useSignInWithGooglePrimary,
            final AuthCallback callback) {
        final Activity activity = findActivity(context);
        final Context credContext = activity != null ? activity : context;
        try {
            final String serverClientId = credContext.getString(R.string.default_web_client_id);
            if (serverClientId == null || serverClientId.trim().isEmpty()) {
                callback.onFailure(isBn
                        ? "Firebase Web Client ID পাওয়া যায়নি।"
                        : "Missing Firebase Web Client ID.");
                return;
            }

            if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
                callback.onFailure(isBn
                        ? "অ্যাক্টিভিটি সচল না থাকায় Google সাইন-ইন শুরু করা যায়নি।"
                        : "Cannot start Google Sign-In without an active screen.");
                return;
            }

            final GetCredentialRequest request;
            if (useSignInWithGooglePrimary) {
                GetSignInWithGoogleOption option = new GetSignInWithGoogleOption.Builder(serverClientId).build();
                request = new GetCredentialRequest.Builder()
                        .addCredentialOption(option)
                        .build();
            } else {
                GetGoogleIdOption option = new GetGoogleIdOption.Builder()
                        .setFilterByAuthorizedAccounts(false)
                        .setServerClientId(serverClientId)
                        .setAutoSelectEnabled(false)
                        .build();
                request = new GetCredentialRequest.Builder()
                        .addCredentialOption(option)
                        .build();
            }

            CredentialManager credentialManager = CredentialManager.create(credContext);
            Executor executor = ContextCompat.getMainExecutor(credContext);

            credentialManager.getCredentialAsync(
                    credContext,
                    request,
                    null,
                    executor,
                    new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                        @Override
                        public void onResult(GetCredentialResponse response) {
                            handleCredentialResponse(credContext, isBn, response, callback);
                        }

                        @Override
                        public void onError(GetCredentialException e) {
                            Log.w(TAG, "CredentialManager error (primary=" + useSignInWithGooglePrimary + "): "
                                    + e.getType() + " - " + e.getErrorMessage(), e);
                            if (isCredentialCancellation(e)) {
                                callback.onCancelled();
                                return;
                            }
                            if (useSignInWithGooglePrimary) {
                                performGoogleSignIn(credContext, isBn, false, callback);
                                return;
                            }
                            // Fall back to Firebase Web/CustomTab OAuth flow so devices/emulators
                            // without a pre-logged-in system Google account or Credential Manager
                            // provider can still complete Google Sign-In cleanly.
                            startFirebaseOAuthGoogleSignIn(activity, isBn, e, callback);
                        }
                    });
        } catch (Throwable t) {
            Log.e(TAG, "CredentialManager threw synchronously, falling back to OAuth", t);
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                startFirebaseOAuthGoogleSignIn(activity, isBn, null, callback);
            } else {
                callback.onFailure(isBn
                        ? ("সাইন-ইন শুরু করতে সমস্যা হয়েছে: " + safeMsg(t))
                        : ("Could not start Google Sign-In: " + safeMsg(t)));
            }
        }
    }

    private static boolean isCredentialCancellation(GetCredentialException e) {
        if (e == null) return false;
        if (e instanceof GetCredentialCancellationException) return true;
        String type = e.getType();
        if ("android.credentials.GetCredentialException.TYPE_CANCELED".equals(type)) return true;
        return type != null && type.toLowerCase(Locale.US).contains("canceled");
    }

    private static void startFirebaseOAuthGoogleSignIn(
            final Activity activity,
            final boolean isBn,
            final GetCredentialException priorCredentialError,
            final AuthCallback callback) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            callback.onFailure(priorCredentialError != null
                    ? formatCredentialError(isBn, priorCredentialError)
                    : (isBn ? "Google সাইন-ইন শুরু করা যায়নি।" : "Could not start Google Sign-In."));
            return;
        }

        try {
            OAuthProvider.Builder providerBuilder = OAuthProvider.newBuilder("google.com");
            providerBuilder.addCustomParameter("prompt", "select_account");

            FirebaseAuth.getInstance()
                    .startActivityForSignInWithProvider(activity, providerBuilder.build())
                    .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                        @Override
                        public void onSuccess(AuthResult authResult) {
                            FirebaseUser user = authResult != null ? authResult.getUser() : null;
                            if (user == null) {
                                user = FirebaseAuth.getInstance().getCurrentUser();
                            }
                            if (user != null) {
                                callback.onSuccess(user);
                            } else {
                                callback.onFailure(isBn
                                        ? "Firebase ব্যবহারকারীর তথ্য পাওয়া যায়নি।"
                                        : "Firebase user unavailable after sign-in.");
                            }
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(Exception e) {
                            Log.e(TAG, "OAuthProvider Google sign-in failed", e);
                            if (isOAuthCancellation(e)) {
                                callback.onCancelled();
                                return;
                            }
                            callback.onFailure(formatOAuthError(isBn, e, priorCredentialError));
                        }
                    });
        } catch (Throwable t) {
            Log.e(TAG, "Failed to launch OAuthProvider Google sign-in", t);
            callback.onFailure(formatOAuthError(isBn, t, priorCredentialError));
        }
    }

    private static boolean isOAuthCancellation(Throwable t) {
        if (t == null) return false;
        if (t instanceof FirebaseAuthWebException) {
            String code = ((FirebaseAuthWebException) t).getErrorCode();
            if ("ERROR_WEB_CONTEXT_CANCELED".equals(code)) {
                return true;
            }
        }
        String msg = t.getMessage();
        if (msg != null) {
            String lower = msg.toLowerCase(Locale.US);
            return lower.contains("canceled") || lower.contains("cancelled");
        }
        return false;
    }

    private static String formatOAuthError(
            boolean isBn,
            Throwable oauthError,
            GetCredentialException priorCredentialError) {
        if (oauthError instanceof ActivityNotFoundException) {
            if (priorCredentialError instanceof NoCredentialException) {
                return formatCredentialError(isBn, priorCredentialError);
            }
            return isBn
                    ? "Google সাইন-ইনের জন্য ব্রাউজার বা Google Play Services পাওয়া যায়নি।"
                    : "No browser or Google Play Services found to complete sign-in.";
        }
        if (oauthError instanceof FirebaseAuthException) {
            String code = ((FirebaseAuthException) oauthError).getErrorCode();
            if ("ERROR_OPERATION_NOT_ALLOWED".equals(code)) {
                return isBn
                        ? "Firebase কনসোলে Google Sign-In চালু নেই।"
                        : "Google Sign-In is not enabled in Firebase Authentication.";
            }
        }
        String msg = safeMsg(oauthError);
        String lower = msg.toLowerCase(Locale.US);
        if (lower.contains("network") || lower.contains("timeout") || lower.contains("unable to resolve host")) {
            return isBn
                    ? "ইন্টারনেট সংযোগ পাওয়া যায়নি। নেটওয়ার্ক পরীক্ষা করে আবার চেষ্টা করুন।"
                    : "No internet connection. Please check your network and try again.";
        }
        return isBn
                ? ("Google সাইন-ইন ব্যর্থ হয়েছে: " + msg)
                : ("Google Sign-In failed: " + msg);
    }

    private static void handleCredentialResponse(
            final Context context,
            final boolean isBn,
            GetCredentialResponse response,
            final AuthCallback callback) {
        try {
            Credential credential = response != null ? response.getCredential() : null;
            if (credential instanceof CustomCredential) {
                String type = credential.getType();
                if (GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL.equals(type)
                        || GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_SIWG_CREDENTIAL.equals(type)) {
                    GoogleIdTokenCredential googleCred = GoogleIdTokenCredential.createFrom(credential.getData());
                    String idToken = googleCred.getIdToken();
                    if (idToken == null || idToken.trim().isEmpty()) {
                        callback.onFailure(isBn
                                ? "Google ID টোকেন খালি পাওয়া গেছে।"
                                : "Google ID token was empty.");
                        return;
                    }
                    AuthCredential firebaseCred = GoogleAuthProvider.getCredential(idToken, null);
                    FirebaseAuth.getInstance()
                            .signInWithCredential(firebaseCred)
                            .addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                                @Override
                                public void onSuccess(AuthResult authResult) {
                                    FirebaseUser user = authResult != null ? authResult.getUser() : null;
                                    if (user == null) {
                                        user = FirebaseAuth.getInstance().getCurrentUser();
                                    }
                                    if (user != null) {
                                        callback.onSuccess(user);
                                    } else {
                                        callback.onFailure(isBn
                                                ? "Firebase ব্যবহারকারীর তথ্য পাওয়া যায়নি।"
                                                : "Firebase user unavailable after sign-in.");
                                    }
                                }
                            })
                            .addOnFailureListener(new OnFailureListener() {
                                @Override
                                public void onFailure(Exception e) {
                                    Log.e(TAG, "Firebase signInWithCredential failed", e);
                                    callback.onFailure(isBn
                                            ? ("Firebase সাইন-ইন ব্যর্থ হয়েছে: " + safeMsg(e))
                                            : ("Firebase sign-in failed: " + safeMsg(e)));
                                }
                            });
                    return;
                }
            }
            callback.onFailure(isBn
                    ? "অপ্রত্যাশিত ক্রেডেনশিয়াল ধরন পাওয়া গেছে।"
                    : "Unexpected credential type returned.");
        } catch (Throwable t) {
            Log.e(TAG, "Failed to parse GoogleIdTokenCredential", t);
            callback.onFailure(isBn
                    ? ("Google ক্রেডেনশিয়াল প্রসেস করা যায়নি: " + safeMsg(t))
                    : ("Failed to parse Google credential: " + safeMsg(t)));
        }
    }

    private static void saveUserToPrefsAndVm(Context context, FirebaseUser user, TakaPulseViewModel explicitVm) {
        if (user == null) return;
        String displayName = resolveDisplayName(user);
        String email = user.getEmail() != null ? user.getEmail() : "";
        Uri photo = user.getPhotoUrl();
        String photoUri = photo != null ? photo.toString() : null;
        lastSyncedUid = user.getUid();

        try {
            SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit()
                    .putString(KEY_USER_NAME, displayName)
                    .putString(KEY_USER_EMAIL, email);
            if (photoUri != null) {
                editor.putString(KEY_USER_PHOTO_URI, photoUri);
            } else {
                editor.remove(KEY_USER_PHOTO_URI);
            }
            editor.apply();
        } catch (Throwable t) {
            Log.w(TAG, "Failed writing prefs", t);
        }

        TakaPulseViewModel vm = explicitVm != null ? explicitVm : activeViewModelRef.get();
        if (vm != null) {
            applyFirebaseUserToViewModel(vm, user);
        }
    }

    private static void applyFirebaseUserToViewModel(TakaPulseViewModel vm, FirebaseUser user) {
        String displayName = resolveDisplayName(user);
        String email = user.getEmail() != null ? user.getEmail() : "";
        Uri photo = user.getPhotoUrl();
        String photoUri = photo != null ? photo.toString() : null;
        String phone = safeFlowVal(vm.getUserPhone(), "+880 1700-000000");
        String emoji = safeFlowVal(vm.getUserAvatarEmoji(), "\uD83D\uDC64");
        vm.updateUserProfile(displayName, email, phone, photoUri, emoji);
    }

    private static String resolveDisplayName(FirebaseUser user) {
        String name = user.getDisplayName();
        if (name != null && !name.trim().isEmpty()) {
            return name.trim();
        }
        String email = user.getEmail();
        if (email != null && email.contains("@")) {
            return email.substring(0, email.indexOf('@'));
        }
        return "Google User";
    }

    private static String safeFlowVal(kotlinx.coroutines.flow.StateFlow<String> flow, String fallback) {
        try {
            if (flow != null) {
                String val = flow.getValue();
                if (val != null) return val;
            }
        } catch (Throwable ignored) {}
        return fallback;
    }

    private static void showFeedback(Context context, TakaPulseViewModel viewModel, String msg) {
        if (msg == null || msg.isEmpty()) return;
        TakaPulseViewModel vm = viewModel != null ? viewModel : activeViewModelRef.get();
        if (vm != null) {
            try {
                vm.showUserMessage(msg);
            } catch (Throwable ignored) {}
        }
        Toast.makeText(context.getApplicationContext(), msg, Toast.LENGTH_LONG).show();
    }

    private static void showFailureDialogIfPossible(Context context, boolean isBn, String errorMessage) {
        if (errorMessage == null || errorMessage.trim().isEmpty()) return;
        try {
            Activity activity = findActivity(context);
            if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
                new AlertDialog.Builder(activity)
                        .setTitle(isBn ? "Google সাইন-ইন সমস্যা" : "Google Sign-In Issue")
                        .setMessage(errorMessage)
                        .setPositiveButton(isBn ? "ঠিক আছে" : "OK", null)
                        .show();
            }
        } catch (Throwable t) {
            Log.w(TAG, "Could not show failure dialog", t);
        }
    }

    private static String formatCredentialError(boolean isBn, GetCredentialException e) {
        if (e instanceof NoCredentialException) {
            return isBn
                    ? "ডিভাইসে কোনো Google অ্যাকাউন্ট লগইন নেই। ফোনের Settings > Google থেকে অ্যাকাউন্ট যোগ করুন।"
                    : "No Google account available on this device. Please add a Google account in Settings.";
        }
        String detail = e.getErrorMessage() != null ? e.getErrorMessage().toString() : safeMsg(e);
        if (detail != null && (detail.contains("28444") || detail.contains("DEVELOPER_ERROR") || detail.contains("SHA"))) {
            return isBn
                    ? "Google সাইন-ইন কনফিগারেশন ত্রুটি (SHA-1/Play Services)।"
                    : "Google Sign-In configuration error (" + detail + ").";
        }
        return isBn
                ? ("Google সাইন-ইন ব্যর্থ হয়েছে: " + detail)
                : ("Google Sign-In failed: " + detail);
    }

    private static Activity findActivity(Context context) {
        Context cur = context;
        int guard = 0;
        while (cur instanceof ContextWrapper && guard++ < 15) {
            if (cur instanceof Activity) {
                return (Activity) cur;
            }
            cur = ((ContextWrapper) cur).getBaseContext();
        }
        return null;
    }

    private static void setBooleanState(MutableState<Boolean> state, boolean value) {
        if (state != null) {
            state.setValue(Boolean.valueOf(value));
        }
    }

    private static void bumpIntState(MutableState<Integer> state) {
        if (state != null) {
            Integer cur = state.getValue();
            int next = (cur != null ? cur.intValue() : 0) + 1;
            state.setValue(Integer.valueOf(next));
        }
    }

    private static String safeMsg(Throwable t) {
        if (t == null) return "Unknown error";
        String m = t.getLocalizedMessage();
        if (m == null || m.trim().isEmpty()) m = t.getMessage();
        if (m == null || m.trim().isEmpty()) m = t.getClass().getSimpleName();
        return m;
    }
}
