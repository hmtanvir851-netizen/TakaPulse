package com.example.data.remote;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GeminiService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.remote.GeminiService$generateMonthlyAuditAdvice$2", f = "GeminiService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes7.dex */
public final class GeminiService$generateMonthlyAuditAdvice$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $currencySymbol;
    final /* synthetic */ double $expense;
    final /* synthetic */ double $income;
    final /* synthetic */ boolean $isBangla;
    final /* synthetic */ String $monthName;
    final /* synthetic */ double $netSavings;
    final /* synthetic */ int $savingsRate;
    final /* synthetic */ String $topCategories;
    int label;
    final /* synthetic */ GeminiService this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiService$generateMonthlyAuditAdvice$2(String str, String str2, double d, double d2, double d3, int i, String str3, boolean z, GeminiService geminiService, Continuation<? super GeminiService$generateMonthlyAuditAdvice$2> continuation) {
        super(2, continuation);
        this.$monthName = str;
        this.$currencySymbol = str2;
        this.$income = d;
        this.$expense = d2;
        this.$netSavings = d3;
        this.$savingsRate = i;
        this.$topCategories = str3;
        this.$isBangla = z;
        this.this$0 = geminiService;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeminiService$generateMonthlyAuditAdvice$2(this.$monthName, this.$currencySymbol, this.$income, this.$expense, this.$netSavings, this.$savingsRate, this.$topCategories, this.$isBangla, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0234  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.GeminiService$generateMonthlyAuditAdvice$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
