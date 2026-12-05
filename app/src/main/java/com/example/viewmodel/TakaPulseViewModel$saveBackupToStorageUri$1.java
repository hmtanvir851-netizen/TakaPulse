package com.example.viewmodel;

import android.content.Context;
import android.net.Uri;
import com.example.util.BackupManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$saveBackupToStorageUri$1", f = "TakaPulseViewModel.kt", i = {}, l = {1254}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$saveBackupToStorageUri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final Function2<Boolean, String, Unit> $onResult;
    final Uri $uri;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseViewModel$saveBackupToStorageUri$1(TakaPulseViewModel takaPulseViewModel, Context context, Uri uri, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super TakaPulseViewModel$saveBackupToStorageUri$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$context = context;
        this.$uri = uri;
        this.$onResult = function2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$saveBackupToStorageUri$1(this.this$0, this.$context, this.$uri, this.$onResult, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        Function2<Boolean, String, Unit> function2;
        Boolean boxBoolean;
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
            boolean writeJsonToUri = BackupManager.INSTANCE.writeJsonToUri(this.$context, this.$uri, (String) obj);
            TakaPulseViewModel takaPulseViewModel = this.this$0;
            if (writeJsonToUri) {
                takaPulseViewModel.prefs.recordBackupSuccess("Local Storage / Google Drive");
                str = Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "ডাটা ব্যাকআপ সফলভাবে সংরক্ষিত হয়েছে!" : "Backup saved to storage successfully!";
                mutableStateFlow = this.this$0._userMessage;
                mutableStateFlow.setValue(str);
                function2 = this.$onResult;
                boxBoolean = Boxing.boxBoolean(true);
            } else {
                str = Intrinsics.areEqual(takaPulseViewModel.getCurrentLanguageCode().getValue(), "bn") ? "ব্যাকআপ ফাইল সংরক্ষণ ব্যর্থ হয়েছে" : "Failed to write backup file";
                function2 = this.$onResult;
                boxBoolean = Boxing.boxBoolean(false);
            }
            function2.invoke(boxBoolean, str);
        } catch (Exception e) {
            e.printStackTrace();
            Function2<Boolean, String, Unit> function22 = this.$onResult;
            Boolean boxBoolean2 = Boxing.boxBoolean(false);
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Backup failed";
            }
            function22.invoke(boxBoolean2, localizedMessage);
        }
        return Unit.INSTANCE;
    }
}
