package com.example.ui.components;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.MutableState;
import com.example.util.BackupDataBundle;
import com.example.util.BackupManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.components.BackupRestoreModalKt$BackupRestoreModal$openDocLauncher$1$1$1", f = "BackupRestoreModal.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class BackupRestoreModalKt$BackupRestoreModal$openDocLauncher$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final boolean $isBn;
    final MutableState<Boolean> $isError$delegate;
    final MutableState<Boolean> $isProcessing$delegate;
    final MutableState<BackupDataBundle> $pendingRestoreBundle$delegate;
    final MutableState<Boolean> $showRestoreConfirmDialog$delegate;
    final MutableState<String> $statusMessage$delegate;
    final Uri $uri;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupRestoreModalKt$BackupRestoreModal$openDocLauncher$1$1$1(Context context, Uri uri, boolean z, MutableState<Boolean> mutableState, MutableState<BackupDataBundle> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4, MutableState<String> mutableState5, Continuation<? super BackupRestoreModalKt$BackupRestoreModal$openDocLauncher$1$1$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$isBn = z;
        this.$isProcessing$delegate = mutableState;
        this.$pendingRestoreBundle$delegate = mutableState2;
        this.$showRestoreConfirmDialog$delegate = mutableState3;
        this.$isError$delegate = mutableState4;
        this.$statusMessage$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BackupRestoreModalKt$BackupRestoreModal$openDocLauncher$1$1$1(this.$context, this.$uri, this.$isBn, this.$isProcessing$delegate, this.$pendingRestoreBundle$delegate, this.$showRestoreConfirmDialog$delegate, this.$isError$delegate, this.$statusMessage$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String localizedMessage;
        StringBuilder sb;
        String str;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    Object m86parseBackupJsonIoAF18A = BackupManager.INSTANCE.m86parseBackupJsonIoAF18A(BackupManager.INSTANCE.readJsonFromUri(this.$context, this.$uri));
                    BackupRestoreModalKt.BackupRestoreModal$lambda$11(this.$isProcessing$delegate, false);
                    MutableState<BackupDataBundle> mutableState = this.$pendingRestoreBundle$delegate;
                    MutableState<Boolean> mutableState2 = this.$showRestoreConfirmDialog$delegate;
                    if (Result.isSuccess-impl(m86parseBackupJsonIoAF18A)) {
                        mutableState.setValue((BackupDataBundle) m86parseBackupJsonIoAF18A);
                        BackupRestoreModalKt.BackupRestoreModal$lambda$23(mutableState2, true);
                    }
                    boolean z = this.$isBn;
                    MutableState<Boolean> mutableState3 = this.$isError$delegate;
                    MutableState<String> mutableState4 = this.$statusMessage$delegate;
                    Throwable th = Result.exceptionOrNull-impl(m86parseBackupJsonIoAF18A);
                    if (th != null) {
                        BackupRestoreModalKt.BackupRestoreModal$lambda$17(mutableState3, true);
                        if (z) {
                            localizedMessage = th.getLocalizedMessage();
                            sb = new StringBuilder();
                            str = "ফাইলটি বৈধ TakaPulse ব্যাকআপ নয়: ";
                        } else {
                            localizedMessage = th.getLocalizedMessage();
                            sb = new StringBuilder();
                            str = "Invalid backup file: ";
                        }
                        mutableState4.setValue(sb.append(str).append(localizedMessage).toString());
                    }
                } catch (Exception e) {
                    BackupRestoreModalKt.BackupRestoreModal$lambda$11(this.$isProcessing$delegate, false);
                    BackupRestoreModalKt.BackupRestoreModal$lambda$17(this.$isError$delegate, true);
                    this.$statusMessage$delegate.setValue(this.$isBn ? "ফাইল রিড করতে ব্যর্থ হয়েছে" : "Failed to read backup file");
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
