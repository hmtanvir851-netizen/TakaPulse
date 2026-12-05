package com.example.viewmodel;

import com.example.data.repository.TakaPulseRepository;
import com.example.util.CsvImportPreview;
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
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$importParsedCsv$1", f = "TakaPulseViewModel.kt", i = {}, l = {1435}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$importParsedCsv$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Function2<Boolean, String, Unit> $onResult;
    final CsvImportPreview $preview;
    final boolean $updateBalances;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseViewModel$importParsedCsv$1(TakaPulseViewModel takaPulseViewModel, CsvImportPreview csvImportPreview, boolean z, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super TakaPulseViewModel$importParsedCsv$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$preview = csvImportPreview;
        this.$updateBalances = z;
        this.$onResult = function2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$importParsedCsv$1(this.this$0, this.$preview, this.$updateBalances, this.$onResult, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        TakaPulseRepository takaPulseRepository;
        StringBuilder append;
        String str;
        MutableStateFlow mutableStateFlow;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    takaPulseRepository = this.this$0.repository;
                    this.label = 1;
                    obj = takaPulseRepository.importCsvTransactions(this.$preview.getValidTransactions(), this.$updateBalances, (Continuation) this);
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
            int intValue = ((Number) obj).intValue();
            if (Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn")) {
                append = new StringBuilder().append(intValue);
                str = " টি লেনদেন সফলভাবে CSV থেকে ইমপোর্ট করা হয়েছে!";
            } else {
                append = new StringBuilder().append("Successfully imported ").append(intValue);
                str = " transactions from CSV!";
            }
            String sb = append.append(str).toString();
            mutableStateFlow = this.this$0._userMessage;
            mutableStateFlow.setValue(sb);
            this.$onResult.invoke(Boxing.boxBoolean(true), sb);
        } catch (Exception e) {
            e.printStackTrace();
            Function2<Boolean, String, Unit> function2 = this.$onResult;
            Boolean boxBoolean = Boxing.boxBoolean(false);
            String localizedMessage = e.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "CSV Import failed";
            }
            function2.invoke(boxBoolean, localizedMessage);
        }
        return Unit.INSTANCE;
    }
}
