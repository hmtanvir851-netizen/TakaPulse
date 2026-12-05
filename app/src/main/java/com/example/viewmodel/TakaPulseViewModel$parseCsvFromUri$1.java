package com.example.viewmodel;

import android.content.Context;
import android.net.Uri;
import com.example.util.CsvImportPreview;
import com.example.util.CsvManager;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$parseCsvFromUri$1", f = "TakaPulseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$parseCsvFromUri$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final Function1<Result<CsvImportPreview>, Unit> $onResult;
    final Uri $uri;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$parseCsvFromUri$1(Context context, Uri uri, Function1<? super Result<CsvImportPreview>, Unit> function1, Continuation<? super TakaPulseViewModel$parseCsvFromUri$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$uri = uri;
        this.$onResult = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$parseCsvFromUri$1(this.$context, this.$uri, this.$onResult, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                try {
                    CsvImportPreview parseTransactionsCsv = CsvManager.INSTANCE.parseTransactionsCsv(CsvManager.INSTANCE.readCsvFromUri(this.$context, this.$uri));
                    Function1<Result<CsvImportPreview>, Unit> function1 = this.$onResult;
                    Result.Companion companion = Result.Companion;
                    function1.invoke(Result.box-impl(Result.constructor-impl(parseTransactionsCsv)));
                } catch (Exception e) {
                    e.printStackTrace();
                    Function1<Result<CsvImportPreview>, Unit> function12 = this.$onResult;
                    Result.Companion companion2 = Result.Companion;
                    function12.invoke(Result.box-impl(Result.constructor-impl(ResultKt.createFailure(e))));
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
