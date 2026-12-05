package com.example.viewmodel;

import android.content.Context;
import android.net.Uri;
import com.example.util.PdfReportFilter;
import java.io.File;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$generatePdfReport$1", f = "TakaPulseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class TakaPulseViewModel$generatePdfReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final PdfReportFilter $filter;
    final Function1<Result<? extends Pair<? extends Uri, ? extends File>>, Unit> $onResult;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$generatePdfReport$1(TakaPulseViewModel takaPulseViewModel, Context context, PdfReportFilter pdfReportFilter, Function1<? super Result<? extends Pair<? extends Uri, ? extends File>>, Unit> function1, Continuation<? super TakaPulseViewModel$generatePdfReport$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$context = context;
        this.$filter = pdfReportFilter;
        this.$onResult = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$generatePdfReport$1(this.this$0, this.$context, this.$filter, this.$onResult, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0082, code lost:
    
        if (r7 != r9.longValue()) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0071 A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:8:0x0013, B:9:0x002c, B:11:0x0032, B:13:0x0041, B:16:0x006b, B:18:0x0071, B:21:0x0084, B:25:0x0096, B:27:0x009c, B:35:0x00ad, B:42:0x007c, B:45:0x0051, B:47:0x0057, B:52:0x00b2), top: B:7:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c A[Catch: Exception -> 0x00e9, TryCatch #0 {Exception -> 0x00e9, blocks: (B:8:0x0013, B:9:0x002c, B:11:0x0032, B:13:0x0041, B:16:0x006b, B:18:0x0071, B:21:0x0084, B:25:0x0096, B:27:0x009c, B:35:0x00ad, B:42:0x007c, B:45:0x0051, B:47:0x0057, B:52:0x00b2), top: B:7:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x002c A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.viewmodel.TakaPulseViewModel$generatePdfReport$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
