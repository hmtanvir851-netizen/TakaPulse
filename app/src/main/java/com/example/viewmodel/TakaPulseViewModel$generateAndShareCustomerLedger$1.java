package com.example.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.example.model.Currency;
import com.example.model.DebtItem;
import com.example.util.PdfReportGenerator;
import kotlin.Metadata;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$generateAndShareCustomerLedger$1", f = "TakaPulseViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$generateAndShareCustomerLedger$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Context $context;
    final DebtItem $debt;
    final Function1<Intent, Unit> $onReady;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TakaPulseViewModel$generateAndShareCustomerLedger$1(Context context, DebtItem debtItem, TakaPulseViewModel takaPulseViewModel, Function1<? super Intent, Unit> function1, Continuation<? super TakaPulseViewModel$generateAndShareCustomerLedger$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$debt = debtItem;
        this.this$0 = takaPulseViewModel;
        this.$onReady = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$generateAndShareCustomerLedger$1(this.$context, this.$debt, this.this$0, this.$onReady, continuation);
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
                    this.$onReady.invoke(PdfReportGenerator.INSTANCE.createShareCustomerLedgerIntent(this.$context, (Uri) PdfReportGenerator.INSTANCE.generateCustomerDebtLedgerPdf(this.$context, this.$debt, (String) this.this$0.getUserName().getValue(), (String) this.this$0.getUserEmail().getValue(), ((Currency) this.this$0.getCurrentCurrency().getValue()).getSymbol()).component1(), this.$debt.getPersonName()));
                } catch (Exception e) {
                    e.printStackTrace();
                    mutableStateFlow = this.this$0._userMessage;
                    mutableStateFlow.setValue(Intrinsics.areEqual(this.this$0.getCurrentLanguageCode().getValue(), "bn") ? "পিডিএফ তৈরি ব্যর্থ হয়েছে" : "Failed to generate PDF ledger");
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
