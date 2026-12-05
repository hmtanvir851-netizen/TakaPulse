package com.example.data.remote;

import android.graphics.Bitmap;
import com.example.model.ReceiptScanResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GeminiService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/example/model/ReceiptScanResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.remote.GeminiService$scanReceiptImage$2", f = "GeminiService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes7.dex */
final class GeminiService$scanReceiptImage$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReceiptScanResult>, Object> {
    final /* synthetic */ List<String> $availableAccounts;
    final /* synthetic */ List<String> $availableCategories;
    final /* synthetic */ Bitmap $bitmap;
    final /* synthetic */ String $currencySymbol;
    int label;
    final /* synthetic */ GeminiService this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiService$scanReceiptImage$2(Bitmap bitmap, List<String> list, List<String> list2, String str, GeminiService geminiService, Continuation<? super GeminiService$scanReceiptImage$2> continuation) {
        super(2, continuation);
        this.$bitmap = bitmap;
        this.$availableCategories = list;
        this.$availableAccounts = list2;
        this.$currencySymbol = str;
        this.this$0 = geminiService;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeminiService$scanReceiptImage$2(this.$bitmap, this.$availableCategories, this.$availableAccounts, this.$currencySymbol, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ReceiptScanResult> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x024b, code lost:
    
        if (r10 == null) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02a0 A[Catch: Exception -> 0x03db, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x03db, blocks: (B:35:0x01cd, B:37:0x0241, B:40:0x0253, B:53:0x028d, B:59:0x02a0), top: B:34:0x01cd }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0470  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r55) {
        /*
            Method dump skipped, instructions count: 1186
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.GeminiService$scanReceiptImage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
