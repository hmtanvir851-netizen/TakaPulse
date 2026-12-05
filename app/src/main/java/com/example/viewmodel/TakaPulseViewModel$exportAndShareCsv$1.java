package com.example.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.example.model.TransactionItem;
import com.example.util.CsvManager;
import java.io.File;
import java.util.List;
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
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$exportAndShareCsv$1", f = "TakaPulseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$exportAndShareCsv$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final Function1<Intent, Unit> $onReady;
    final List<TransactionItem> $txList;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseViewModel$exportAndShareCsv$1(TakaPulseViewModel takaPulseViewModel, List<TransactionItem> list, Context context, Function1<? super Intent, Unit> function1, Continuation<? super TakaPulseViewModel$exportAndShareCsv$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$txList = list;
        this.$context = context;
        this.$onReady = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$exportAndShareCsv$1(this.this$0, this.$txList, this.$context, this.$onReady, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    Pair<Uri, File> prepareShareCsvFile = CsvManager.INSTANCE.prepareShareCsvFile(this.$context, this.this$0.generateCsvString(this.$txList));
                    Uri uri = (Uri) prepareShareCsvFile.component1();
                    Intent intent = new Intent("android.intent.action.SEND");
                    List<TransactionItem> list = this.$txList;
                    TakaPulseViewModel takaPulseViewModel = this.this$0;
                    intent.setType("text/csv");
                    intent.putExtra("android.intent.extra.STREAM", uri);
                    intent.putExtra("android.intent.extra.SUBJECT", "TakaPulse Transactions CSV");
                    intent.putExtra("android.intent.extra.TEXT", "Exported " + (list != null ? list.size() : ((List) takaPulseViewModel.getTransactions().getValue()).size()) + " transactions from TakaPulse.");
                    intent.addFlags(1);
                    Intent createChooser = Intent.createChooser(intent, "Share Transactions CSV");
                    createChooser.addFlags(268435456);
                    Function1<Intent, Unit> function1 = this.$onReady;
                    Intrinsics.checkNotNull(createChooser);
                    function1.invoke(createChooser);
                } catch (Exception e) {
                    e.printStackTrace();
                    mutableStateFlow = this.this$0._userMessage;
                    mutableStateFlow.setValue("CSV Export Failed: " + e.getLocalizedMessage());
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
