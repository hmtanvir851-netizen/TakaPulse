package com.example.viewmodel;

import android.graphics.Bitmap;
import com.example.model.AccountItem;
import com.example.model.CategoryItem;
import com.example.model.Currency;
import com.example.model.ReceiptScanResult;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.viewmodel.TakaPulseViewModel$scanReceiptBitmap$1", f = "TakaPulseViewModel.kt", i = {0, 0, 0}, l = {797}, m = "invokeSuspend", n = {"catNames", "accNames", "symbol"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final class TakaPulseViewModel$scanReceiptBitmap$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final Bitmap $bitmap;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final TakaPulseViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TakaPulseViewModel$scanReceiptBitmap$1(TakaPulseViewModel takaPulseViewModel, Bitmap bitmap, Continuation<? super TakaPulseViewModel$scanReceiptBitmap$1> continuation) {
        super(2, continuation);
        this.this$0 = takaPulseViewModel;
        this.$bitmap = bitmap;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TakaPulseViewModel$scanReceiptBitmap$1(this.this$0, this.$bitmap, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._isScanningReceipt;
                mutableStateFlow.setValue(Boxing.boxBoolean(true));
                mutableStateFlow2 = this.this$0._receiptScanResult;
                mutableStateFlow2.setValue((Object) null);
                Iterable iterable = (Iterable) this.this$0.getCategories().getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((CategoryItem) it.next()).getName());
                }
                ArrayList arrayList2 = arrayList;
                Iterable iterable2 = (Iterable) this.this$0.getAccounts().getValue();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((AccountItem) it2.next()).getName());
                }
                ArrayList arrayList4 = arrayList3;
                String symbol = ((Currency) this.this$0.getCurrentCurrency().getValue()).getSymbol();
                this.L$0 = SpillingKt.nullOutSpilledVariable(arrayList2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList4);
                this.L$2 = SpillingKt.nullOutSpilledVariable(symbol);
                this.label = 1;
                obj = this.this$0.getGeminiService().scanReceiptImage(this.$bitmap, arrayList2, arrayList4, symbol, (Continuation) this);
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
        mutableStateFlow3 = this.this$0._receiptScanResult;
        mutableStateFlow3.setValue((ReceiptScanResult) obj);
        mutableStateFlow4 = this.this$0._isScanningReceipt;
        mutableStateFlow4.setValue(Boxing.boxBoolean(false));
        return Unit.INSTANCE;
    }
}
