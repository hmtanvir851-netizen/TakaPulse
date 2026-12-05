package com.example.viewmodel;

import android.content.Context;
import com.example.util.BackupManager;
import java.io.File;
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
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$saveLocalSnapshot$1", f = "TakaPulseViewModel.kt", i = {}, l = {1300}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$saveLocalSnapshot$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final Function2<Boolean, String, Unit> $onResult;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseViewModel$saveLocalSnapshot$1(TakaPulseViewModel takaPulseViewModel, Context context, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super TakaPulseViewModel$saveLocalSnapshot$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$context = context;
        this.$onResult = function2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$saveLocalSnapshot$1(this.this$0, this.$context, this.$onResult, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String name;
        StringBuilder sb;
        String str;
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
            File saveLocalSnapshot = BackupManager.INSTANCE.saveLocalSnapshot(this.$context, (String) obj);
            this.this$0.prefs.recordBackupSuccess("In-App Snapshot");
            this.this$0.loadLocalSnapshots(this.$context);
            if (Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn")) {
                name = saveLocalSnapshot.getName();
                sb = new StringBuilder();
                str = "ইন-অ্যাপ স্ন্যাপশট ব্যাকআপ তৈরি হয়েছে: ";
            } else {
                name = saveLocalSnapshot.getName();
                sb = new StringBuilder();
                str = "In-app backup snapshot created: ";
            }
            String sb2 = sb.append(str).append(name).toString();
            mutableStateFlow = this.this$0._userMessage;
            mutableStateFlow.setValue(sb2);
            this.$onResult.invoke(Boxing.boxBoolean(true), sb2);
        } catch (Exception e) {
            e.printStackTrace();
            Function2<Boolean, String, Unit> function2 = this.$onResult;
            Boolean boxBoolean = Boxing.boxBoolean(false);
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Failed to save local snapshot";
            }
            function2.invoke(boxBoolean, localizedMessage);
        }
        return Unit.INSTANCE;
    }
}
