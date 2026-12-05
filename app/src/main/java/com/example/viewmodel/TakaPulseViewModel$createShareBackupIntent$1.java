package com.example.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.example.util.BackupManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$createShareBackupIntent$1", f = "TakaPulseViewModel.kt", i = {}, l = {1276}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$createShareBackupIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final Function1<Intent, Unit> $onReady;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseViewModel$createShareBackupIntent$1(TakaPulseViewModel takaPulseViewModel, Context context, Function1<? super Intent, Unit> function1, Continuation<? super TakaPulseViewModel$createShareBackupIntent$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$context = context;
        this.$onReady = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$createShareBackupIntent$1(this.this$0, this.$context, this.$onReady, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.this$0.generateBackupJsonString((Continuation) this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Pair<Uri, File> prepareShareFile = BackupManager.INSTANCE.prepareShareFile(this.$context, (String) obj);
            Uri uri = (Uri) prepareShareFile.component1();
            File file = (File) prepareShareFile.component2();
            this.this$0.prefs.recordBackupSuccess("Google Drive / Shared");
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/json");
            intent.putExtra("android.intent.extra.STREAM", uri);
            intent.putExtra("android.intent.extra.SUBJECT", "TakaPulse Financial Data Backup - " + file.getName());
            intent.putExtra("android.intent.extra.TEXT", "Here is the complete TakaPulse financial data backup JSON file (" + file.getName() + "). Open or import this in TakaPulse to restore all records.");
            intent.addFlags(1);
            Intent createChooser = Intent.createChooser(intent, "Save to Google Drive / Share Backup");
            Function1<Intent, Unit> function1 = this.$onReady;
            Intrinsics.checkNotNull(createChooser);
            function1.invoke(createChooser);
        } catch (Exception e) {
            e.printStackTrace();
            boolean areEqual = Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn");
            mutableStateFlow = this.this$0._userMessage;
            mutableStateFlow.setValue(areEqual ? "ব্যাকআপ ফাইল তৈরি ব্যর্থ হয়েছে" : "Failed to generate backup share file");
        }
        return Unit.INSTANCE;
    }
}
