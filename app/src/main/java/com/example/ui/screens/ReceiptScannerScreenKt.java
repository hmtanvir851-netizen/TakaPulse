package com.example.ui.screens;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ReceiptLongKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardElevation;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SelectableChipColors;
import androidx.compose.material3.SelectableChipElevation;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.content.ContextCompat;
import com.example.model.AccountItem;
import com.example.model.CategoryItem;
import com.example.model.Currency;
import com.example.model.ReceiptScanResult;
import com.example.model.ScannedReceiptItem;
import com.example.ui.components.CommonComponentsKt;
import com.example.viewmodel.TakaPulseViewModel;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ReceiptScannerScreen.kt */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aå\u0001\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010!\u001a \u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020'H\u0002¨\u0006(²\u0006\n\u0010)\u001a\u00020\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010+\u001a\u00020'X\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u0004\u0018\u00010\tX\u008a\u0084\u0002²\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011X\u008a\u0084\u0002²\u0006\u0010\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011X\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010#X\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000bX\u008a\u008e\u0002²\u0006\f\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u008a\u008e\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\u0010\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u008a\u008e\u0002"}, d2 = {"ReceiptScannerScreen", "", "viewModel", "Lcom/example/viewmodel/TakaPulseViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/TakaPulseViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ScannedReceiptReviewCard", "result", "Lcom/example/model/ReceiptScanResult;", "merchantName", "", "onMerchantChange", "Lkotlin/Function1;", "totalAmountStr", "onAmountChange", "scannedItems", "", "Lcom/example/model/ScannedReceiptItem;", "onDeleteItem", "selectedAccount", "Lcom/example/model/AccountItem;", "onSelectAccount", "accounts", "selectedCategory", "Lcom/example/model/CategoryItem;", "onSelectCategory", "categories", "currency", "Lcom/example/model/Currency;", "isBn", "", "onSave", "(Lcom/example/model/ReceiptScanResult;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/example/model/AccountItem;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/example/model/CategoryItem;Lkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/example/model/Currency;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "createSampleReceiptBitmap", "Landroid/graphics/Bitmap;", "title", "category", "total", "", "app", "isBangla", "isScanning", "totalBalance", "scanResult", "selectedBitmap"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes4.dex */
public final class ReceiptScannerScreenKt {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$97(TakaPulseViewModel takaPulseViewModel, Function0 function0, int i, Composer composer, int i2) {
        ReceiptScannerScreen(takaPulseViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$124(ReceiptScanResult receiptScanResult, String str, Function1 function1, String str2, Function1 function12, List list, Function1 function13, AccountItem accountItem, Function1 function14, List list2, CategoryItem categoryItem, Function1 function15, List list3, Currency currency, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        ScannedReceiptReviewCard(receiptScanResult, str, function1, str2, function12, list, function13, accountItem, function14, list2, categoryItem, function15, list3, currency, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02f5 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ReceiptScannerScreen(final com.example.viewmodel.TakaPulseViewModel r38, final kotlin.jvm.functions.Function0<kotlin.Unit> r39, androidx.compose.runtime.Composer r40, final int r41) {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen(com.example.viewmodel.TakaPulseViewModel, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    private static final String ReceiptScannerScreen$lambda$0(State<String> state) {
        return (String) state.getValue();
    }

    private static final Currency ReceiptScannerScreen$lambda$1(State<Currency> state) {
        return (Currency) state.getValue();
    }

    private static final boolean ReceiptScannerScreen$lambda$2(State<Boolean> state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    private static final double ReceiptScannerScreen$lambda$3(State<Double> state) {
        return ((Number) state.getValue()).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReceiptScanResult ReceiptScannerScreen$lambda$4(State<ReceiptScanResult> state) {
        return (ReceiptScanResult) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AccountItem> ReceiptScannerScreen$lambda$5(State<? extends List<AccountItem>> state) {
        return (List) state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<CategoryItem> ReceiptScannerScreen$lambda$6(State<? extends List<CategoryItem>> state) {
        return (List) state.getValue();
    }

    private static final Bitmap ReceiptScannerScreen$lambda$8(MutableState<Bitmap> mutableState) {
        return (Bitmap) ((State) mutableState).getValue();
    }

    private static final String ReceiptScannerScreen$lambda$11(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final String ReceiptScannerScreen$lambda$14(MutableState<String> mutableState) {
        return (String) ((State) mutableState).getValue();
    }

    private static final AccountItem ReceiptScannerScreen$lambda$17(MutableState<AccountItem> mutableState) {
        return (AccountItem) ((State) mutableState).getValue();
    }

    private static final CategoryItem ReceiptScannerScreen$lambda$20(MutableState<CategoryItem> mutableState) {
        return (CategoryItem) ((State) mutableState).getValue();
    }

    private static final List<ScannedReceiptItem> ReceiptScannerScreen$lambda$23(MutableState<List<ScannedReceiptItem>> mutableState) {
        return (List) ((State) mutableState).getValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$27$lambda$26(TakaPulseViewModel $viewModel, MutableState $selectedBitmap$delegate, Bitmap bitmap) {
        if (bitmap != null) {
            $selectedBitmap$delegate.setValue(bitmap);
            $viewModel.scanReceiptBitmap(bitmap);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$29$lambda$28(ManagedActivityResultLauncher $cameraLauncher, TakaPulseViewModel $viewModel, boolean $isBn, boolean isGranted) {
        if (isGranted) {
            $cameraLauncher.launch((Object) null);
        } else {
            $viewModel.showUserMessage($isBn ? "ক্যামেরা ব্যবহারের পারমিশন প্রয়োজন" : "Camera permission is required to take photos");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$35$lambda$34(TakaPulseViewModel takaPulseViewModel, Context context, MutableState mutableState, Uri uri) {
        Object obj;
        Object obj2;
        Bitmap bitmap;
        Bitmap bitmap2;
        if (uri != null) {
            try {
                Result.Companion companion = Result.Companion;
                if (Build.VERSION.SDK_INT >= 28) {
                    ImageDecoder.Source createSource = ImageDecoder.createSource(context.getContentResolver(), uri);
                    Intrinsics.checkNotNullExpressionValue(createSource, "createSource(...)");
                    bitmap2 = ImageDecoder.decodeBitmap(createSource, new ImageDecoder.OnHeaderDecodedListener() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda28
                        @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                        public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                            ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$35$lambda$34$lambda$31$lambda$30(imageDecoder, imageInfo, source);
                        }
                    });
                } else {
                    bitmap2 = MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri);
                }
                obj = Result.constructor-impl(bitmap2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            Bitmap bitmap3 = (Bitmap) obj;
            if (bitmap3 == null) {
                try {
                    Result.Companion companion3 = Result.Companion;
                    InputStream openInputStream = context.getContentResolver().openInputStream(uri);
                    if (openInputStream != null) {
                        InputStream inputStream = openInputStream;
                        try {
                            bitmap = BitmapFactory.decodeStream(inputStream);
                            CloseableKt.closeFinally(inputStream, (Throwable) null);
                        } finally {
                        }
                    } else {
                        bitmap = null;
                    }
                    obj2 = Result.constructor-impl(bitmap);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
                }
                bitmap3 = (Bitmap) (Result.isFailure-impl(obj2) ? null : obj2);
            }
            if (bitmap3 != null) {
                mutableState.setValue(bitmap3);
                takaPulseViewModel.scanReceiptBitmap(bitmap3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void ReceiptScannerScreen$lambda$35$lambda$34$lambda$31$lambda$30(ImageDecoder decoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Intrinsics.checkNotNullParameter(imageInfo, "<unused var>");
        Intrinsics.checkNotNullParameter(source, "<unused var>");
        decoder.setAllocator(1);
        decoder.setMutableRequired(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$39(boolean $isBn, final TakaPulseViewModel $viewModel, State $isBangla$delegate, State $currency$delegate, State $totalBalance$delegate, final Function0 $onNavigateBack, Composer $composer, int $changed) {
        Object obj;
        ComposerKt.sourceInformation($composer, "C201@9233L35,204@9392L195,197@8940L661:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-42319140, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous> (ReceiptScannerScreen.kt:197)");
            }
            String str = $isBn ? "রসিদ ও মেমো স্ক্যানার" : "Receipt OCR Scanner";
            String str2 = $isBn ? "এআই দিয়ে ছবি থেকে খরচ এন্ট্রি" : "AI-powered receipt extraction";
            String ReceiptScannerScreen$lambda$0 = ReceiptScannerScreen$lambda$0($isBangla$delegate);
            Currency ReceiptScannerScreen$lambda$1 = ReceiptScannerScreen$lambda$1($currency$delegate);
            double ReceiptScannerScreen$lambda$3 = ReceiptScannerScreen$lambda$3($totalBalance$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, -2013977185, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda41
                    public final Object invoke() {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$39$lambda$37$lambda$36($viewModel);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            CommonComponentsKt.TakaPulseTopBar(str, str2, ReceiptScannerScreen$lambda$0, (Function0) obj, ReceiptScannerScreen$lambda$1, null, ComposableLambdaKt.rememberComposableLambda(1518174777, true, new Function2() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda42
                public final Object invoke(Object obj2, Object obj3) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$39$lambda$38($onNavigateBack, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), null, false, Double.valueOf(ReceiptScannerScreen$lambda$3), $composer, 1572864, 416);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$39$lambda$37$lambda$36(TakaPulseViewModel $viewModel) {
        $viewModel.toggleQuickLanguage();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$39$lambda$38(Function0 $onNavigateBack, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C205@9414L155:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1518174777, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:205)");
            }
            IconButtonKt.IconButton($onNavigateBack, (Modifier) null, false, (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$ReceiptScannerScreenKt.INSTANCE.m22getLambda$1611800810$app(), $composer, 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ReceiptScannerScreen$lambda$96(final android.content.Context r37, final androidx.activity.compose.ManagedActivityResultLauncher r38, final androidx.activity.compose.ManagedActivityResultLauncher r39, final boolean r40, final androidx.activity.compose.ManagedActivityResultLauncher r41, final com.example.viewmodel.TakaPulseViewModel r42, final androidx.compose.runtime.State r43, final androidx.compose.runtime.State r44, final androidx.compose.runtime.State r45, final androidx.compose.runtime.State r46, final androidx.compose.runtime.State r47, final kotlin.jvm.functions.Function0 r48, final androidx.compose.runtime.MutableState r49, final androidx.compose.runtime.MutableState r50, final androidx.compose.runtime.MutableState r51, final androidx.compose.runtime.MutableState r52, final androidx.compose.runtime.MutableState r53, final androidx.compose.runtime.MutableState r54, androidx.compose.foundation.layout.PaddingValues r55, androidx.compose.runtime.Composer r56, int r57) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96(android.content.Context, androidx.activity.compose.ManagedActivityResultLauncher, androidx.activity.compose.ManagedActivityResultLauncher, boolean, androidx.activity.compose.ManagedActivityResultLauncher, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, androidx.compose.runtime.State, kotlin.jvm.functions.Function0, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94(final Context $context, final ManagedActivityResultLauncher $cameraLauncher, final ManagedActivityResultLauncher $cameraPermissionLauncher, final ManagedActivityResultLauncher $photoPickerLauncher, final boolean $isBn, final TakaPulseViewModel $viewModel, final MutableState $selectedBitmap$delegate, State $isScanning$delegate, final State $scanResult$delegate, final State $accounts$delegate, final State $categories$delegate, final Function0 $onNavigateBack, final MutableState $merchantName$delegate, final MutableState $totalAmountStr$delegate, final MutableState $scannedItems$delegate, final MutableState $selectedAccount$delegate, final MutableState $selectedCategory$delegate, final State $currency$delegate, LazyListScope $this$LazyColumn) {
        final State state;
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, "scanner_action_cards", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1523824635, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda17
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51($context, $cameraLauncher, $cameraPermissionLauncher, $photoPickerLauncher, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        LazyListScope.item$default($this$LazyColumn, "quick_demo_receipts", (Object) null, ComposableLambdaKt.composableLambdaInstance(2134780860, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda18
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69($viewModel, $isBn, $selectedBitmap$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 2, (Object) null);
        if (ReceiptScannerScreen$lambda$8($selectedBitmap$delegate) == null) {
            state = $isScanning$delegate;
        } else {
            state = $isScanning$delegate;
            LazyListScope.item$default($this$LazyColumn, "receipt_image_preview", (Object) null, ComposableLambdaKt.composableLambdaInstance(541766624, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda19
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$78($isBn, $viewModel, $selectedBitmap$delegate, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, (Object) null);
        }
        if (ReceiptScannerScreen$lambda$4($scanResult$delegate) != null && !ReceiptScannerScreen$lambda$2(state)) {
            LazyListScope.item$default($this$LazyColumn, "receipt_scanned_review", (Object) null, ComposableLambdaKt.composableLambdaInstance(-1401877289, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda20
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93($isBn, $scanResult$delegate, $accounts$delegate, $categories$delegate, $viewModel, $onNavigateBack, $merchantName$delegate, $totalAmountStr$delegate, $scannedItems$delegate, $selectedAccount$delegate, $selectedCategory$delegate, $currency$delegate, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0349  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51(final android.content.Context r43, final androidx.activity.compose.ManagedActivityResultLauncher r44, final androidx.activity.compose.ManagedActivityResultLauncher r45, final androidx.activity.compose.ManagedActivityResultLauncher r46, final boolean r47, androidx.compose.foundation.lazy.LazyItemScope r48, androidx.compose.runtime.Composer r49, int r50) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51(android.content.Context, androidx.activity.compose.ManagedActivityResultLauncher, androidx.activity.compose.ManagedActivityResultLauncher, androidx.activity.compose.ManagedActivityResultLauncher, boolean, androidx.compose.foundation.lazy.LazyItemScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51$lambda$50$lambda$41$lambda$40(Context $context, ManagedActivityResultLauncher $cameraLauncher, ManagedActivityResultLauncher $cameraPermissionLauncher) {
        boolean hasPermission = ContextCompat.checkSelfPermission($context, "android.permission.CAMERA") == 0;
        if (hasPermission) {
            $cameraLauncher.launch((Object) null);
        } else {
            $cameraPermissionLauncher.launch("android.permission.CAMERA");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51$lambda$50$lambda$44(boolean r57, androidx.compose.foundation.layout.ColumnScope r58, androidx.compose.runtime.Composer r59, int r60) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51$lambda$50$lambda$44(boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51$lambda$50$lambda$46$lambda$45(ManagedActivityResultLauncher $photoPickerLauncher) {
        $photoPickerLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, (ActivityResultContracts.PickVisualMedia.DefaultTab) null, 14, (Object) null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51$lambda$50$lambda$49(boolean r57, androidx.compose.foundation.layout.ColumnScope r58, androidx.compose.runtime.Composer r59, int r60) {
        /*
            Method dump skipped, instructions count: 947
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$51$lambda$50$lambda$49(boolean, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69(final TakaPulseViewModel $viewModel, final boolean $isBn, final MutableState $selectedBitmap$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C336@16303L11,336@16261L62,337@16387L11,338@16445L3605,333@16102L3948:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2134780860, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:333)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-348860626, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68($viewModel, $isBn, $selectedBitmap$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68(final com.example.viewmodel.TakaPulseViewModel r75, final boolean r76, final androidx.compose.runtime.MutableState r77, androidx.compose.foundation.layout.ColumnScope r78, androidx.compose.runtime.Composer r79, int r80) {
        /*
            Method dump skipped, instructions count: 956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68(com.example.viewmodel.TakaPulseViewModel, boolean, androidx.compose.runtime.MutableState, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65(final TakaPulseViewModel $viewModel, final MutableState $selectedBitmap$delegate, final boolean $isBn, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(683088322, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda37
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$56($viewModel, $selectedBitmap$delegate, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1226228565, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda38
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$60($viewModel, $selectedBitmap$delegate, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyRow, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(2042150794, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda39
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64($viewModel, $selectedBitmap$delegate, $isBn, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$56(final TakaPulseViewModel $viewModel, final MutableState $selectedBitmap$delegate, final boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C361@17677L325,367@18142L183,360@17615L710:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(683088322, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:360)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -682115449, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda15
                    public final Object invoke() {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$56$lambda$54$lambda$53($viewModel, $selectedBitmap$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(12), Dp.constructor-impl(6)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1688832880, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$56$lambda$55($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 817889280, 382);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$56$lambda$54$lambda$53(TakaPulseViewModel $viewModel, MutableState $selectedBitmap$delegate) {
        Bitmap sampleBitmap = createSampleReceiptBitmap("স্বপ্ন সুপারশপ (Shwapno)", "Groceries", 1450.0d);
        $selectedBitmap$delegate.setValue(sampleBitmap);
        $viewModel.scanReceiptBitmap(sampleBitmap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$56$lambda$55(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C368@18269L10,368@18180L111:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1688832880, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:368)");
            }
            TextKt.Text--4IGK_g($isBn ? "🛒 স্বপ্ন সুপারশপ মেমো" : "🛒 Shwapno Grocery", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$60(final TakaPulseViewModel $viewModel, final MutableState $selectedBitmap$delegate, final boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C374@18486L325,380@18951L183,373@18424L710:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1226228565, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:373)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -1584608464, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda43
                    public final Object invoke() {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$60$lambda$58$lambda$57($viewModel, $selectedBitmap$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(12), Dp.constructor-impl(6)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-14869511, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda44
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$60$lambda$59($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 817889280, 382);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$60$lambda$58$lambda$57(TakaPulseViewModel $viewModel, MutableState $selectedBitmap$delegate) {
        Bitmap sampleBitmap = createSampleReceiptBitmap("পপুলার ফার্মেসি ও ড্রাগস", "Healthcare", 850.0d);
        $selectedBitmap$delegate.setValue(sampleBitmap);
        $viewModel.scanReceiptBitmap(sampleBitmap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$60$lambda$59(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C381@19078L10,381@18989L111:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-14869511, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:381)");
            }
            TextKt.Text--4IGK_g($isBn ? "💊 ফার্মেসি ও ঔষধের মেমো" : "💊 Pharmacy Memo", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64(final TakaPulseViewModel $viewModel, final MutableState $selectedBitmap$delegate, final boolean $isBn, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C387@19295L330,393@19765L189,386@19233L721:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2042150794, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:386)");
            }
            ComposerKt.sourceInformationMarkerStart($composer, -293137836, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            boolean changedInstance = $composer.changedInstance($viewModel);
            Object rememberedValue = $composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function0() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda7
                    public final Object invoke() {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64$lambda$62$lambda$61($viewModel, $selectedBitmap$delegate);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ButtonKt.OutlinedButton((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.PaddingValues-YgX7TsA(Dp.constructor-impl(12), Dp.constructor-impl(6)), (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1041457448, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63($isBn, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, $composer, 54), $composer, 817889280, 382);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64$lambda$62$lambda$61(TakaPulseViewModel $viewModel, MutableState $selectedBitmap$delegate) {
        Bitmap sampleBitmap = createSampleReceiptBitmap("স্টার কাবাব ও রেস্টুরেন্ট", "Food & Dining", 1250.0d);
        $selectedBitmap$delegate.setValue(sampleBitmap);
        $viewModel.scanReceiptBitmap(sampleBitmap);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$69$lambda$68$lambda$67$lambda$66$lambda$65$lambda$64$lambda$63(boolean $isBn, RowScope $this$OutlinedButton, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation($composer, "C394@19898L10,394@19803L117:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1041457448, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:394)");
            }
            TextKt.Text--4IGK_g($isBn ? "🍽️ রেস্টুরেন্ট খাবারের বিল" : "🍽️ Restaurant Bill", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65534);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$78(final boolean $isBn, final TakaPulseViewModel $viewModel, final MutableState $selectedBitmap$delegate, final State $isScanning$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C408@20442L11,408@20400L62,409@20530L11,410@20592L3467,405@20229L3830:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(541766624, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:405)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer, CardDefaults.$stable << 12, 14), (CardElevation) null, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-815282862, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda6
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$78$lambda$77($isBn, $viewModel, $selectedBitmap$delegate, $isScanning$delegate, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer, 54), $composer, 196614, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x073a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07b0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0443 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x028f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$78$lambda$77(boolean r116, final com.example.viewmodel.TakaPulseViewModel r117, final androidx.compose.runtime.MutableState r118, androidx.compose.runtime.State r119, androidx.compose.foundation.layout.ColumnScope r120, androidx.compose.runtime.Composer r121, int r122) {
        /*
            Method dump skipped, instructions count: 2037
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$78$lambda$77(boolean, com.example.viewmodel.TakaPulseViewModel, androidx.compose.runtime.MutableState, androidx.compose.runtime.State, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$78$lambda$77$lambda$76$lambda$72$lambda$71$lambda$70(TakaPulseViewModel $viewModel, MutableState $selectedBitmap$delegate) {
        $selectedBitmap$delegate.setValue(null);
        $viewModel.clearReceiptScanResult();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93(boolean $isBn, final State $scanResult$delegate, final State $accounts$delegate, final State $categories$delegate, final TakaPulseViewModel $viewModel, final Function0 $onNavigateBack, final MutableState $merchantName$delegate, MutableState $totalAmountStr$delegate, final MutableState $scannedItems$delegate, final MutableState $selectedAccount$delegate, MutableState $selectedCategory$delegate, State $currency$delegate, LazyItemScope $this$item, Composer $composer, int $changed) {
        Object obj;
        final MutableState mutableState;
        Object obj2;
        String str;
        ReceiptScanResult receiptScanResult;
        Object obj3;
        Object obj4;
        final MutableState mutableState2;
        Intrinsics.checkNotNullParameter($this$item, "$this$item");
        ComposerKt.sourceInformation($composer, "C482@24432L21,484@24553L23,486@24670L67,488@24840L24,491@25015L25,495@25206L1162,479@24263L2127:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1401877289, $changed, -1, "com.example.ui.screens.ReceiptScannerScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:479)");
            }
            ReceiptScanResult ReceiptScannerScreen$lambda$4 = ReceiptScannerScreen$lambda$4($scanResult$delegate);
            Intrinsics.checkNotNull(ReceiptScannerScreen$lambda$4);
            String ReceiptScannerScreen$lambda$11 = ReceiptScannerScreen$lambda$11($merchantName$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1415662348, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            Object rememberedValue = $composer.rememberedValue();
            if (rememberedValue == Composer.Companion.getEmpty()) {
                obj = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda21
                    public final Object invoke(Object obj5) {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$80$lambda$79($merchantName$delegate, (String) obj5);
                    }
                };
                $composer.updateRememberedValue(obj);
            } else {
                obj = rememberedValue;
            }
            Function1 function1 = (Function1) obj;
            ComposerKt.sourceInformationMarkerEnd($composer);
            String ReceiptScannerScreen$lambda$14 = ReceiptScannerScreen$lambda$14($totalAmountStr$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1415666222, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            Object rememberedValue2 = $composer.rememberedValue();
            if (rememberedValue2 == Composer.Companion.getEmpty()) {
                mutableState = $totalAmountStr$delegate;
                obj2 = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda23
                    public final Object invoke(Object obj5) {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$82$lambda$81(mutableState, (String) obj5);
                    }
                };
                $composer.updateRememberedValue(obj2);
            } else {
                mutableState = $totalAmountStr$delegate;
                obj2 = rememberedValue2;
            }
            Function1 function12 = (Function1) obj2;
            ComposerKt.sourceInformationMarkerEnd($composer);
            List<ScannedReceiptItem> ReceiptScannerScreen$lambda$23 = ReceiptScannerScreen$lambda$23($scannedItems$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1415670010, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            Object rememberedValue3 = $composer.rememberedValue();
            if (rememberedValue3 == Composer.Companion.getEmpty()) {
                str = ReceiptScannerScreen$lambda$11;
                receiptScanResult = ReceiptScannerScreen$lambda$4;
                obj3 = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke(Object obj5) {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$85$lambda$84($scannedItems$delegate, (ScannedReceiptItem) obj5);
                    }
                };
                $composer.updateRememberedValue(obj3);
            } else {
                str = ReceiptScannerScreen$lambda$11;
                receiptScanResult = ReceiptScannerScreen$lambda$4;
                obj3 = rememberedValue3;
            }
            Function1 function13 = (Function1) obj3;
            ComposerKt.sourceInformationMarkerEnd($composer);
            AccountItem ReceiptScannerScreen$lambda$17 = ReceiptScannerScreen$lambda$17($selectedAccount$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1415675407, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            Object rememberedValue4 = $composer.rememberedValue();
            if (rememberedValue4 == Composer.Companion.getEmpty()) {
                obj4 = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj5) {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$87$lambda$86($selectedAccount$delegate, (AccountItem) obj5);
                    }
                };
                $composer.updateRememberedValue(obj4);
            } else {
                obj4 = rememberedValue4;
            }
            Function1 function14 = (Function1) obj4;
            ComposerKt.sourceInformationMarkerEnd($composer);
            List<AccountItem> ReceiptScannerScreen$lambda$5 = ReceiptScannerScreen$lambda$5($accounts$delegate);
            CategoryItem ReceiptScannerScreen$lambda$20 = ReceiptScannerScreen$lambda$20($selectedCategory$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1415681008, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            Object rememberedValue5 = $composer.rememberedValue();
            if (rememberedValue5 == Composer.Companion.getEmpty()) {
                mutableState2 = $selectedCategory$delegate;
                rememberedValue5 = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda26
                    public final Object invoke(Object obj5) {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$89$lambda$88(mutableState2, (CategoryItem) obj5);
                    }
                };
                $composer.updateRememberedValue(rememberedValue5);
            } else {
                mutableState2 = $selectedCategory$delegate;
            }
            Function1 function15 = (Function1) rememberedValue5;
            ComposerKt.sourceInformationMarkerEnd($composer);
            List<CategoryItem> ReceiptScannerScreen$lambda$6 = ReceiptScannerScreen$lambda$6($categories$delegate);
            Currency ReceiptScannerScreen$lambda$1 = ReceiptScannerScreen$lambda$1($currency$delegate);
            ComposerKt.sourceInformationMarkerStart($composer, 1415688257, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
            boolean changed = $composer.changed($scanResult$delegate) | $composer.changed($accounts$delegate) | $composer.changed($categories$delegate) | $composer.changedInstance($viewModel) | $composer.changed($onNavigateBack);
            Object rememberedValue6 = $composer.rememberedValue();
            if (changed || rememberedValue6 == Composer.Companion.getEmpty()) {
                final MutableState mutableState3 = mutableState2;
                rememberedValue6 = new Function0() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda27
                    public final Object invoke() {
                        return ReceiptScannerScreenKt.ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91($viewModel, $onNavigateBack, mutableState, $scanResult$delegate, $selectedAccount$delegate, $accounts$delegate, mutableState3, $categories$delegate, $scannedItems$delegate, $merchantName$delegate);
                    }
                };
                $composer.updateRememberedValue(rememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd($composer);
            ReceiptScanResult receiptScanResult2 = receiptScanResult;
            ScannedReceiptReviewCard(receiptScanResult2, str, function1, ReceiptScannerScreen$lambda$14, function12, ReceiptScannerScreen$lambda$23, function13, ReceiptScannerScreen$lambda$17, function14, ReceiptScannerScreen$lambda$5, ReceiptScannerScreen$lambda$20, function15, ReceiptScannerScreen$lambda$6, ReceiptScannerScreen$lambda$1, $isBn, (Function0) rememberedValue6, $composer, 102261120, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$80$lambda$79(MutableState $merchantName$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $merchantName$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$82$lambda$81(MutableState $totalAmountStr$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $totalAmountStr$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$85$lambda$84(MutableState $scannedItems$delegate, ScannedReceiptItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Iterable ReceiptScannerScreen$lambda$23 = ReceiptScannerScreen$lambda$23($scannedItems$delegate);
        Collection arrayList = new ArrayList();
        for (Object obj : ReceiptScannerScreen$lambda$23) {
            if (!Intrinsics.areEqual(((ScannedReceiptItem) obj).getId(), item.getId())) {
                arrayList.add(obj);
            }
        }
        $scannedItems$delegate.setValue((List) arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$87$lambda$86(MutableState $selectedAccount$delegate, AccountItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $selectedAccount$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$89$lambda$88(MutableState $selectedCategory$delegate, CategoryItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $selectedCategory$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ReceiptScannerScreen$lambda$96$lambda$95$lambda$94$lambda$93$lambda$92$lambda$91(TakaPulseViewModel $viewModel, Function0 $onNavigateBack, MutableState $totalAmountStr$delegate, State $scanResult$delegate, MutableState $selectedAccount$delegate, State $accounts$delegate, MutableState $selectedCategory$delegate, State $categories$delegate, MutableState $scannedItems$delegate, MutableState $merchantName$delegate) {
        double amt;
        String name;
        String name2;
        Double doubleOrNull = StringsKt.toDoubleOrNull(ReceiptScannerScreen$lambda$14($totalAmountStr$delegate));
        if (doubleOrNull != null) {
            amt = doubleOrNull.doubleValue();
        } else {
            ReceiptScanResult ReceiptScannerScreen$lambda$4 = ReceiptScannerScreen$lambda$4($scanResult$delegate);
            Intrinsics.checkNotNull(ReceiptScannerScreen$lambda$4);
            amt = ReceiptScannerScreen$lambda$4.getTotalAmount();
        }
        AccountItem ReceiptScannerScreen$lambda$17 = ReceiptScannerScreen$lambda$17($selectedAccount$delegate);
        long accId = (ReceiptScannerScreen$lambda$17 == null && (ReceiptScannerScreen$lambda$17 = (AccountItem) CollectionsKt.firstOrNull(ReceiptScannerScreen$lambda$5($accounts$delegate))) == null) ? 1L : ReceiptScannerScreen$lambda$17.getId();
        AccountItem ReceiptScannerScreen$lambda$172 = ReceiptScannerScreen$lambda$17($selectedAccount$delegate);
        if (ReceiptScannerScreen$lambda$172 == null || (name = ReceiptScannerScreen$lambda$172.getName()) == null) {
            AccountItem accountItem = (AccountItem) CollectionsKt.firstOrNull(ReceiptScannerScreen$lambda$5($accounts$delegate));
            name = accountItem != null ? accountItem.getName() : "Cash";
        }
        String accName = name;
        CategoryItem ReceiptScannerScreen$lambda$20 = ReceiptScannerScreen$lambda$20($selectedCategory$delegate);
        long catId = (ReceiptScannerScreen$lambda$20 == null && (ReceiptScannerScreen$lambda$20 = (CategoryItem) CollectionsKt.firstOrNull(ReceiptScannerScreen$lambda$6($categories$delegate))) == null) ? 1L : ReceiptScannerScreen$lambda$20.getId();
        CategoryItem ReceiptScannerScreen$lambda$202 = ReceiptScannerScreen$lambda$20($selectedCategory$delegate);
        if (ReceiptScannerScreen$lambda$202 == null || (name2 = ReceiptScannerScreen$lambda$202.getName()) == null) {
            CategoryItem categoryItem = (CategoryItem) CollectionsKt.firstOrNull(ReceiptScannerScreen$lambda$6($categories$delegate));
            name2 = categoryItem != null ? categoryItem.getName() : "Groceries";
        }
        String catName = name2;
        ReceiptScanResult ReceiptScannerScreen$lambda$42 = ReceiptScannerScreen$lambda$4($scanResult$delegate);
        Intrinsics.checkNotNull(ReceiptScannerScreen$lambda$42);
        ReceiptScanResult copy$default = ReceiptScanResult.copy$default(ReceiptScannerScreen$lambda$42, (String) null, (String) null, ReceiptScannerScreen$lambda$23($scannedItems$delegate), 0.0d, 0.0d, (String) null, (String) null, (String) null, false, (String) null, 1019, (Object) null);
        String ReceiptScannerScreen$lambda$11 = ReceiptScannerScreen$lambda$11($merchantName$delegate);
        if (StringsKt.isBlank(ReceiptScannerScreen$lambda$11)) {
            ReceiptScanResult ReceiptScannerScreen$lambda$43 = ReceiptScannerScreen$lambda$4($scanResult$delegate);
            Intrinsics.checkNotNull(ReceiptScannerScreen$lambda$43);
            ReceiptScannerScreen$lambda$11 = ReceiptScannerScreen$lambda$43.getMerchantName();
        }
        $viewModel.saveScannedReceiptTransaction(copy$default, accId, accName, catId, catName, ReceiptScannerScreen$lambda$11, Double.valueOf(amt));
        $onNavigateBack.invoke();
        return Unit.INSTANCE;
    }

    public static final void ScannedReceiptReviewCard(final ReceiptScanResult result, final String merchantName, final Function1<? super String, Unit> function1, final String totalAmountStr, final Function1<? super String, Unit> function12, final List<ScannedReceiptItem> list, final Function1<? super ScannedReceiptItem, Unit> function13, final AccountItem selectedAccount, final Function1<? super AccountItem, Unit> function14, final List<AccountItem> list2, final CategoryItem selectedCategory, final Function1<? super CategoryItem, Unit> function15, final List<CategoryItem> list3, final Currency currency, final boolean isBn, final Function0<Unit> function0, Composer $composer, final int $changed, final int $changed1) {
        int i;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(merchantName, "merchantName");
        Intrinsics.checkNotNullParameter(function1, "onMerchantChange");
        Intrinsics.checkNotNullParameter(totalAmountStr, "totalAmountStr");
        Intrinsics.checkNotNullParameter(function12, "onAmountChange");
        Intrinsics.checkNotNullParameter(list, "scannedItems");
        Intrinsics.checkNotNullParameter(function13, "onDeleteItem");
        Intrinsics.checkNotNullParameter(function14, "onSelectAccount");
        Intrinsics.checkNotNullParameter(list2, "accounts");
        Intrinsics.checkNotNullParameter(function15, "onSelectCategory");
        Intrinsics.checkNotNullParameter(list3, "categories");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(function0, "onSave");
        Composer $composer3 = $composer.startRestartGroup(-1885583241);
        ComposerKt.sourceInformation($composer3, "C(ScannedReceiptReviewCard)P(11,4,7,15,5,12,6,13,9!1,14,10)542@27209L11,542@27167L62,543@27281L11,544@27355L38,545@27400L7891,539@27044L8247:ReceiptScannerScreen.kt#2thlc2");
        int $dirty = $changed;
        int $dirty1 = $changed1;
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(merchantName) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changed(totalAmountStr) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer3.changedInstance(function12) ? 16384 : 8192;
        }
        if (($changed & 196608) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 131072 : 65536;
        }
        if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function13) ? 1048576 : 524288;
        }
        if (($changed & 12582912) == 0) {
            i = 196608;
            $dirty |= $composer3.changedInstance(selectedAccount) ? 8388608 : 4194304;
        } else {
            i = 196608;
        }
        if (($changed & 100663296) == 0) {
            $dirty |= $composer3.changedInstance(function14) ? 67108864 : 33554432;
        }
        if (($changed & 805306368) == 0) {
            $dirty |= $composer3.changedInstance(list2) ? 536870912 : 268435456;
        }
        if (($changed1 & 6) == 0) {
            $dirty1 |= $composer3.changedInstance(selectedCategory) ? 4 : 2;
        }
        if (($changed1 & 48) == 0) {
            $dirty1 |= $composer3.changedInstance(function15) ? 32 : 16;
        }
        if (($changed1 & 384) == 0) {
            $dirty1 |= $composer3.changedInstance(list3) ? 256 : 128;
        }
        if (($changed1 & 3072) == 0) {
            $dirty1 |= $composer3.changedInstance(currency) ? 2048 : 1024;
        }
        if (($changed1 & 24576) == 0) {
            $dirty1 |= $composer3.changed(isBn) ? 16384 : 8192;
        }
        if (($changed1 & i) == 0) {
            $dirty1 |= $composer3.changedInstance(function0) ? 131072 : 65536;
        }
        int $dirty12 = $dirty1;
        if (($dirty & 306783377) == 306783376 && (74899 & $dirty12) == 74898 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1885583241, $dirty, $dirty12, "com.example.ui.screens.ScannedReceiptReviewCard (ReceiptScannerScreen.kt:538)");
            }
            CardKt.Card(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl(16)), CardDefaults.INSTANCE.cardColors-ro_MJ88(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getSurface-0d7_KjU(), 0L, 0L, 0L, $composer3, CardDefaults.$stable << 12, 14), CardDefaults.INSTANCE.cardElevation-aqJV_2Y(Dp.constructor-impl(2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, $composer3, (CardDefaults.$stable << 18) | 6, 62), BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl(1), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOutline-0d7_KjU(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null)), ComposableLambdaKt.rememberComposableLambda(-127135675, true, new Function3() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda9
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ReceiptScannerScreenKt.ScannedReceiptReviewCard$lambda$123(merchantName, function1, totalAmountStr, function12, list, function0, isBn, currency, list3, selectedCategory, function15, list2, selectedAccount, function14, function13, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, $composer3, 54), $composer3, 196614, 0);
            $composer2 = $composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = $composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$$ExternalSyntheticLambda10
                public final Object invoke(Object obj, Object obj2) {
                    return ReceiptScannerScreenKt.ScannedReceiptReviewCard$lambda$124(result, merchantName, function1, totalAmountStr, function12, list, function13, selectedAccount, function14, list2, selectedCategory, function15, list3, currency, isBn, function0, $changed, $changed1, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0b06  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0a36 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0996  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0755 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x04c5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x037d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x046a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0576  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x06fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0833  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x08f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0a26  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0a88  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ScannedReceiptReviewCard$lambda$123(java.lang.String r112, kotlin.jvm.functions.Function1 r113, java.lang.String r114, kotlin.jvm.functions.Function1 r115, final java.util.List r116, kotlin.jvm.functions.Function0 r117, final boolean r118, final com.example.model.Currency r119, final java.util.List r120, final com.example.model.CategoryItem r121, final kotlin.jvm.functions.Function1 r122, final java.util.List r123, final com.example.model.AccountItem r124, final kotlin.jvm.functions.Function1 r125, final kotlin.jvm.functions.Function1 r126, androidx.compose.foundation.layout.ColumnScope r127, androidx.compose.runtime.Composer r128, int r129) {
        /*
            Method dump skipped, instructions count: 2959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ScannedReceiptReviewCard$lambda$123(java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, kotlin.jvm.functions.Function1, java.util.List, kotlin.jvm.functions.Function0, boolean, com.example.model.Currency, java.util.List, com.example.model.CategoryItem, kotlin.jvm.functions.Function1, java.util.List, com.example.model.AccountItem, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$101(boolean $isBn, Composer $composer, int $changed) {
        ComposerKt.sourceInformation($composer, "C585@29046L70:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1927494731, $changed, -1, "com.example.ui.screens.ScannedReceiptReviewCard.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:585)");
            }
            TextKt.Text--4IGK_g($isBn ? "দোকান বা মেমোর শিরোনাম" : "Store / Merchant Title", (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$102(boolean $isBn, Currency $currency, Composer $composer, int $changed) {
        StringBuilder sb;
        String str;
        ComposerKt.sourceInformation($composer, "C594@29394L87:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1490053918, $changed, -1, "com.example.ui.screens.ScannedReceiptReviewCard.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:594)");
            }
            String symbol = $currency.getSymbol();
            if ($isBn) {
                sb = new StringBuilder();
                str = "মোট খরচ (";
            } else {
                sb = new StringBuilder();
                str = "Total Amount (";
            }
            TextKt.Text--4IGK_g(sb.append(str).append(symbol).append(")").toString(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$107$lambda$106$lambda$105(final List $categories, final CategoryItem $selectedCategory, final Function1 $onSelectCategory, final boolean $isBn, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$107$lambda$106$lambda$105$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m34invoke((CategoryItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m34invoke(CategoryItem categoryItem) {
                return null;
            }
        };
        $this$LazyRow.items($categories.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$107$lambda$106$lambda$105$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($categories.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$107$lambda$106$lambda$105$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                final CategoryItem categoryItem = (CategoryItem) $categories.get(it);
                $composer.startReplaceGroup(-1444377369);
                ComposerKt.sourceInformation($composer, "C*611@30246L25,612@30309L44,609@30125L254:ReceiptScannerScreen.kt#2thlc2");
                boolean z = false;
                if ($selectedCategory != null && $selectedCategory.getId() == categoryItem.getId()) {
                    z = true;
                }
                ComposerKt.sourceInformationMarkerStart($composer, -1709157161, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
                boolean changed = $composer.changed($onSelectCategory) | $composer.changedInstance(categoryItem);
                Object rememberedValue = $composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function12 = $onSelectCategory;
                    obj = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$1$1$4$1$1$1$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m36invoke();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m36invoke() {
                            function12.invoke(categoryItem);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                final boolean z2 = $isBn;
                ChipKt.FilterChip(z, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1771094293, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$1$1$4$1$1$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C612@30311L40:ReceiptScannerScreen.kt#2thlc2");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1771094293, $changed2, -1, "com.example.ui.screens.ScannedReceiptReviewCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:612)");
                            }
                            boolean z3 = z2;
                            CategoryItem categoryItem2 = categoryItem;
                            TextKt.Text--4IGK_g(z3 ? categoryItem2.getNameBn() : categoryItem2.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$112$lambda$111$lambda$110(final List $accounts, final AccountItem $selectedAccount, final Function1 $onSelectAccount, LazyListScope $this$LazyRow) {
        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$112$lambda$111$lambda$110$$inlined$items$default$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return m35invoke((AccountItem) p1);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final Void m35invoke(AccountItem accountItem) {
                return null;
            }
        };
        $this$LazyRow.items($accounts.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$112$lambda$111$lambda$110$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke(((Number) p1).intValue());
            }

            public final Object invoke(int index) {
                return function1.invoke($accounts.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$112$lambda$111$lambda$110$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3, Object p4) {
                invoke((LazyItemScope) p1, ((Number) p2).intValue(), (Composer) p3, ((Number) p4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object obj;
                ComposerKt.sourceInformation($composer, "C152@7074L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 6) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 48) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 147) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                int i = $dirty & 14;
                final AccountItem accountItem = (AccountItem) $accounts.get(it);
                $composer.startReplaceGroup(965514403);
                ComposerKt.sourceInformation($composer, "C*629@31017L24,630@31079L18,627@30897L226:ReceiptScannerScreen.kt#2thlc2");
                boolean z = false;
                if ($selectedAccount != null && $selectedAccount.getId() == accountItem.getId()) {
                    z = true;
                }
                ComposerKt.sourceInformationMarkerStart($composer, -1908513386, "CC(remember):ReceiptScannerScreen.kt#9igjgp");
                boolean changed = $composer.changed($onSelectAccount) | $composer.changedInstance(accountItem);
                Object rememberedValue = $composer.rememberedValue();
                if (changed || rememberedValue == Composer.Companion.getEmpty()) {
                    final Function1 function12 = $onSelectAccount;
                    obj = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$1$1$5$1$1$1$1$1
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m37invoke();
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m37invoke() {
                            function12.invoke(accountItem);
                        }
                    };
                    $composer.updateRememberedValue(obj);
                } else {
                    obj = rememberedValue;
                }
                ComposerKt.sourceInformationMarkerEnd($composer);
                ChipKt.FilterChip(z, (Function0) obj, ComposableLambdaKt.rememberComposableLambda(-1626252911, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.ReceiptScannerScreenKt$ScannedReceiptReviewCard$1$1$5$1$1$1$2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C630@31081L14:ReceiptScannerScreen.kt#2thlc2");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1626252911, $changed2, -1, "com.example.ui.screens.ScannedReceiptReviewCard.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:630)");
                            }
                            TextKt.Text--4IGK_g(accountItem.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer2, 0, 0, 131070);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), (Modifier) null, false, (Function2) null, (Function2) null, (Shape) null, (SelectableChipColors) null, (SelectableChipElevation) null, (BorderStroke) null, (MutableInteractionSource) null, $composer, 384, 0, 4088);
                $composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05c7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x05dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$120(boolean r111, java.util.List r112, com.example.model.Currency r113, final kotlin.jvm.functions.Function1 r114, androidx.compose.foundation.layout.ColumnScope r115, androidx.compose.runtime.Composer r116, int r117) {
        /*
            Method dump skipped, instructions count: 1874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.ReceiptScannerScreenKt.ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$120(boolean, java.util.List, com.example.model.Currency, kotlin.jvm.functions.Function1, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$120$lambda$119$lambda$118$lambda$117$lambda$116$lambda$115$lambda$114(Function1 $onDeleteItem, ScannedReceiptItem $item) {
        $onDeleteItem.invoke($item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final Unit ScannedReceiptReviewCard$lambda$123$lambda$122$lambda$121(boolean $isBn, RowScope $this$Button, Composer $composer, int $changed) {
        Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
        ComposerKt.sourceInformation($composer, "C708@34921L58,709@34996L39,710@35052L209:ReceiptScannerScreen.kt#2thlc2");
        if (($changed & 17) == 16 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-131373025, $changed, -1, "com.example.ui.screens.ScannedReceiptReviewCard.<anonymous>.<anonymous>.<anonymous> (ReceiptScannerScreen.kt:708)");
            }
            IconKt.Icon-ww6aTOc(ReceiptLongKt.getReceiptLong(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, $composer, 48, 12);
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            TextKt.Text--4IGK_g($isBn ? "লেনদেন হিসেবে সংরক্ষণ করুন" : "Save Expense Transaction", (Modifier) null, 0L, TextUnitKt.getSp(16), (FontStyle) null, FontWeight.Companion.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 199680, 0, 131030);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Bitmap createSampleReceiptBitmap(String title, String category, double total) {
        Bitmap bitmap = Bitmap.createBitmap(600, 400, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-1);
        Paint paint = new Paint();
        paint.setColor(-16777216);
        paint.setTextSize(28.0f);
        paint.setAntiAlias(true);
        canvas.drawText("=== CASH MEMO / RECEIPT ===", 100.0f, 60.0f, paint);
        canvas.drawText("Shop: " + title, 50.0f, 120.0f, paint);
        canvas.drawText("Category: " + category, 50.0f, 160.0f, paint);
        canvas.drawText("Item 1: Groceries Pack (1x) - 750", 50.0f, 210.0f, paint);
        canvas.drawText("Item 2: Household Goods - 500", 50.0f, 250.0f, paint);
        canvas.drawText("VAT / TAX: 0.00", 50.0f, 290.0f, paint);
        paint.setFakeBoldText(true);
        paint.setTextSize(34.0f);
        canvas.drawText("TOTAL: BDT " + total, 50.0f, 350.0f, paint);
        return bitmap;
    }
}
