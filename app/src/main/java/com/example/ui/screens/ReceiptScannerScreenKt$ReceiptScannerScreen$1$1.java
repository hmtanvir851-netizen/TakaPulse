package com.example.ui.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.example.model.AccountItem;
import com.example.model.CategoryItem;
import com.example.model.ReceiptScanResult;
import com.example.model.ScannedReceiptItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ReceiptScannerScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.ui.screens.ReceiptScannerScreenKt$ReceiptScannerScreen$1$1", f = "ReceiptScannerScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ReceiptScannerScreenKt$ReceiptScannerScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<List<AccountItem>> $accounts$delegate;
    final /* synthetic */ State<List<CategoryItem>> $categories$delegate;
    final /* synthetic */ MutableState<String> $merchantName$delegate;
    final /* synthetic */ State<ReceiptScanResult> $scanResult$delegate;
    final /* synthetic */ MutableState<List<ScannedReceiptItem>> $scannedItems$delegate;
    final /* synthetic */ MutableState<AccountItem> $selectedAccount$delegate;
    final /* synthetic */ MutableState<CategoryItem> $selectedCategory$delegate;
    final /* synthetic */ MutableState<String> $totalAmountStr$delegate;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReceiptScannerScreenKt$ReceiptScannerScreen$1$1(State<ReceiptScanResult> state, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<List<ScannedReceiptItem>> mutableState3, State<? extends List<CategoryItem>> state2, MutableState<CategoryItem> mutableState4, State<? extends List<AccountItem>> state3, MutableState<AccountItem> mutableState5, Continuation<? super ReceiptScannerScreenKt$ReceiptScannerScreen$1$1> continuation) {
        super(2, continuation);
        this.$scanResult$delegate = state;
        this.$merchantName$delegate = mutableState;
        this.$totalAmountStr$delegate = mutableState2;
        this.$scannedItems$delegate = mutableState3;
        this.$categories$delegate = state2;
        this.$selectedCategory$delegate = mutableState4;
        this.$accounts$delegate = state3;
        this.$selectedAccount$delegate = mutableState5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReceiptScannerScreenKt$ReceiptScannerScreen$1$1(this.$scanResult$delegate, this.$merchantName$delegate, this.$totalAmountStr$delegate, this.$scannedItems$delegate, this.$categories$delegate, this.$selectedCategory$delegate, this.$accounts$delegate, this.$selectedAccount$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object $result) {
        ReceiptScanResult ReceiptScannerScreen$lambda$4;
        List ReceiptScannerScreen$lambda$6;
        Object obj;
        Object obj2;
        List ReceiptScannerScreen$lambda$5;
        List ReceiptScannerScreen$lambda$52;
        List ReceiptScannerScreen$lambda$62;
        Object obj3;
        List ReceiptScannerScreen$lambda$63;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ReceiptScannerScreen$lambda$4 = ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$4(this.$scanResult$delegate);
                if (ReceiptScannerScreen$lambda$4 != null) {
                    MutableState<String> mutableState = this.$merchantName$delegate;
                    MutableState<String> mutableState2 = this.$totalAmountStr$delegate;
                    MutableState<List<ScannedReceiptItem>> mutableState3 = this.$scannedItems$delegate;
                    State<List<CategoryItem>> state = this.$categories$delegate;
                    MutableState<CategoryItem> mutableState4 = this.$selectedCategory$delegate;
                    State<List<AccountItem>> state2 = this.$accounts$delegate;
                    MutableState<AccountItem> mutableState5 = this.$selectedAccount$delegate;
                    mutableState.setValue(ReceiptScannerScreen$lambda$4.getMerchantName());
                    mutableState2.setValue(String.valueOf((int) ReceiptScannerScreen$lambda$4.getTotalAmount()));
                    mutableState3.setValue(ReceiptScannerScreen$lambda$4.getItems());
                    ReceiptScannerScreen$lambda$6 = ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$6(state);
                    Iterator it = ReceiptScannerScreen$lambda$6.iterator();
                    while (true) {
                        obj = null;
                        if (it.hasNext()) {
                            obj2 = it.next();
                            if (StringsKt.equals(((CategoryItem) obj2).getName(), ReceiptScannerScreen$lambda$4.getSuggestedCategory(), true)) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    CategoryItem categoryItem = (CategoryItem) obj2;
                    if (categoryItem == null) {
                        ReceiptScannerScreen$lambda$62 = ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$6(state);
                        Iterator it2 = ReceiptScannerScreen$lambda$62.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj3 = it2.next();
                                CategoryItem categoryItem2 = (CategoryItem) obj3;
                                if (StringsKt.contains(categoryItem2.getName(), "grocer", true) || StringsKt.contains(categoryItem2.getName(), "food", true)) {
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        categoryItem = (CategoryItem) obj3;
                        if (categoryItem == null) {
                            ReceiptScannerScreen$lambda$63 = ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$6(state);
                            categoryItem = (CategoryItem) CollectionsKt.firstOrNull(ReceiptScannerScreen$lambda$63);
                        }
                    }
                    mutableState4.setValue(categoryItem);
                    ReceiptScannerScreen$lambda$5 = ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$5(state2);
                    Iterator it3 = ReceiptScannerScreen$lambda$5.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            if (StringsKt.contains(((AccountItem) next).getName(), "cash", true)) {
                                obj = next;
                            }
                        }
                    }
                    AccountItem accountItem = (AccountItem) obj;
                    if (accountItem == null) {
                        ReceiptScannerScreen$lambda$52 = ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$5(state2);
                        accountItem = (AccountItem) CollectionsKt.firstOrNull(ReceiptScannerScreen$lambda$52);
                    }
                    mutableState5.setValue(accountItem);
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
