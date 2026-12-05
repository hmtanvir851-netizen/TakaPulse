package com.example.util;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.example.BuildConfig;
import com.example.model.AccountItem;
import com.example.model.CategoryItem;
import com.example.model.DebtItem;
import com.example.model.DebtType;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: PdfReportGenerator.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012JP\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020'H\u0002J\u0018\u0010(\u001a\u00020!2\u0006\u0010)\u001a\u00020!2\u0006\u0010*\u001a\u00020\u0005H\u0002J\u001e\u0010+\u001a\u00020,2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\fJ\u0016\u0010/\u001a\u0002002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000bJ\u001e\u00101\u001a\u0002002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000b2\u0006\u00102\u001a\u00020!J:\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020!2\u0006\u00107\u001a\u00020!2\u0006\u00108\u001a\u00020!JP\u00109\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0002J\u001e\u0010:\u001a\u0002002\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/example/util/PdfReportGenerator;", "", "<init>", "()V", "PAGE_WIDTH", "", "PAGE_HEIGHT", "MARGIN", "", "generatePdfReport", "Lkotlin/Pair;", "Landroid/net/Uri;", "Ljava/io/File;", "context", "Landroid/content/Context;", "filter", "Lcom/example/util/PdfReportFilter;", "transactions", "", "Lcom/example/model/TransactionItem;", "accounts", "Lcom/example/model/AccountItem;", "categories", "Lcom/example/model/CategoryItem;", "drawKpiBox", "", "canvas", "Landroid/graphics/Canvas;", "x", "y", "w", "h", "title", "", "value", "accentColor", "bgColor", "formatMoney", "amount", "", "truncateString", "str", "maxLength", "writePdfToUri", "", "uri", "pdfFile", "createViewPdfIntent", "Landroid/content/Intent;", "createSharePdfIntent", "fileName", "generateCustomerDebtLedgerPdf", "debt", "Lcom/example/model/DebtItem;", "userName", "userEmail", "currencySymbol", "drawSummaryCard", "createShareCustomerLedgerIntent", "personName", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes5.dex */
public final class PdfReportGenerator {
    public static final int $stable = 0;
    public static final PdfReportGenerator INSTANCE = new PdfReportGenerator();
    private static final int PAGE_WIDTH = 595;
    private static final int PAGE_HEIGHT = 842;
    private static final float MARGIN = 36.0f;

    /* compiled from: PdfReportGenerator.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes5.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TransactionType.values().length];
            try {
                iArr[TransactionType.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[TransactionType.EXPENSE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[TransactionType.TRANSFER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PdfReportGenerator() {
    }

    public final Pair<Uri, File> generatePdfReport(Context context, PdfReportFilter filter, List<TransactionItem> transactions, List<AccountItem> accounts, List<CategoryItem> categories) {
        List sortedTransactions;
        int itemsPerPageFirst;
        int ceil;
        PdfDocument pdfDocument;
        String str;
        double netBalance;
        Paint textPaint;
        Paint textPaint2;
        int totalTxCount;
        String generatedAtStr;
        double totalExpense;
        SimpleDateFormat dateDisplayFormat;
        PdfDocument.Page page;
        Paint linePaint;
        int itemsPerPageSubsequent;
        List sortedTransactions2;
        double totalIncome;
        Canvas canvas;
        float y;
        int currentTxIndex;
        int maxItems;
        float y2;
        String accDisplay;
        Pair pair;
        String str2;
        float y3;
        int netColor;
        double netBalance2;
        Object obj;
        PdfReportGenerator pdfReportGenerator = this;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        Intrinsics.checkNotNullParameter(categories, "categories");
        File file = new File(context.getCacheDir(), "exports");
        if (!file.exists()) {
            file.mkdirs();
        }
        File exportDir = file;
        String dateSuffix = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        String fileName = "TakaPulse_Statement_" + dateSuffix + ".pdf";
        File pdfFile = new File(exportDir, fileName);
        PdfDocument pdfDocument2 = new PdfDocument();
        List<TransactionItem> list = transactions;
        Collection arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            Iterable iterable = list;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            File exportDir2 = exportDir;
            String dateSuffix2 = dateSuffix;
            if (((TransactionItem) next).getType() == TransactionType.INCOME) {
                arrayList.add(next);
            }
            list = iterable;
            exportDir = exportDir2;
            dateSuffix = dateSuffix2;
        }
        int i = 1;
        Iterator it2 = ((List) arrayList).iterator();
        double totalIncome2 = 0.0d;
        while (it2.hasNext()) {
            totalIncome2 += ((TransactionItem) it2.next()).getAmount();
        }
        List<TransactionItem> list2 = transactions;
        Collection arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            Iterable iterable2 = list2;
            String fileName2 = fileName;
            File pdfFile2 = pdfFile;
            if (((TransactionItem) obj2).getType() == TransactionType.EXPENSE) {
                arrayList2.add(obj2);
            }
            list2 = iterable2;
            fileName = fileName2;
            pdfFile = pdfFile2;
        }
        File pdfFile3 = pdfFile;
        Iterator it3 = ((List) arrayList2).iterator();
        double totalExpense2 = 0.0d;
        while (it3.hasNext()) {
            totalExpense2 += ((TransactionItem) it3.next()).getAmount();
        }
        double netBalance3 = totalIncome2 - totalExpense2;
        List<TransactionItem> list3 = transactions;
        Collection arrayList3 = new ArrayList();
        for (Object obj3 : list3) {
            Iterable iterable3 = list3;
            double totalExpense3 = totalExpense2;
            if (((TransactionItem) obj3).getType() == TransactionType.EXPENSE) {
                arrayList3.add(obj3);
            }
            list3 = iterable3;
            totalExpense2 = totalExpense3;
        }
        double totalExpense4 = totalExpense2;
        Iterable iterable4 = (List) arrayList3;
        int i2 = 0;
        Map linkedHashMap = new LinkedHashMap();
        for (Object obj4 : iterable4) {
            Iterable iterable5 = iterable4;
            String categoryName = ((TransactionItem) obj4).getCategoryName();
            Map map = linkedHashMap;
            int i3 = i2;
            Object obj5 = map.get(categoryName);
            if (obj5 == null) {
                obj = new ArrayList();
                netBalance2 = netBalance3;
                map.put(categoryName, obj);
            } else {
                netBalance2 = netBalance3;
                obj = obj5;
            }
            ((List) obj).add(obj4);
            iterable4 = iterable5;
            linkedHashMap = map;
            i2 = i3;
            netBalance3 = netBalance2;
        }
        Map map2 = linkedHashMap;
        double netBalance4 = netBalance3;
        int i4 = 0;
        Map linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(map2.size()));
        Map map3 = map2;
        for (Object obj6 : map3.entrySet()) {
            int i5 = i4;
            Object key = ((Map.Entry) obj6).getKey();
            Iterator it4 = ((Iterable) ((Map.Entry) obj6).getValue()).iterator();
            double d = 0.0d;
            while (it4.hasNext()) {
                d += ((TransactionItem) it4.next()).getAmount();
            }
            linkedHashMap2.put(key, Double.valueOf(d));
            map3 = map3;
            i4 = i5;
        }
        Iterable expenseByCategory = CollectionsKt.take(CollectionsKt.sortedWith(MapsKt.toList(linkedHashMap2), new Comparator() { // from class: com.example.util.PdfReportGenerator$generatePdfReport$$inlined$sortedByDescending$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Double) ((Pair) t2).getSecond(), (Double) ((Pair) t).getSecond());
            }
        }), 5);
        List sortedWith = CollectionsKt.sortedWith(transactions, new Comparator() { // from class: com.example.util.PdfReportGenerator$generatePdfReport$$inlined$sortedByDescending$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((TransactionItem) t2).getTimestamp()), Long.valueOf(((TransactionItem) t).getTimestamp()));
            }
        });
        int itemsPerPageSubsequent2 = 22;
        int totalTxCount2 = sortedWith.size();
        if (totalTxCount2 <= 14) {
            sortedTransactions = sortedWith;
            itemsPerPageFirst = 14;
            ceil = 1;
        } else {
            sortedTransactions = sortedWith;
            itemsPerPageFirst = 14;
            ceil = ((int) Math.ceil((totalTxCount2 - 14) / 22)) + 1;
        }
        int totalPages = ceil;
        SimpleDateFormat dateDisplayFormat2 = new SimpleDateFormat("dd MMM, yyyy", Locale.getDefault());
        new SimpleDateFormat("hh:mm a", Locale.getDefault());
        String generatedAtStr2 = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(new Date());
        int currentTxIndex2 = 0;
        int netBg = 1;
        if (1 <= totalPages) {
            while (true) {
                int currentTxIndex3 = currentTxIndex2;
                int totalPages2 = totalPages;
                SimpleDateFormat dateDisplayFormat3 = dateDisplayFormat2;
                PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, netBg).create();
                PdfDocument.Page page2 = pdfDocument2.startPage(pageInfo);
                Canvas canvas2 = page2.getCanvas();
                int i6 = i;
                Paint textPaint3 = new Paint(i6);
                Paint linePaint2 = new Paint(i6);
                Paint bgPaint = new Paint(i6);
                float y4 = MARGIN;
                PdfDocument pdfDocument3 = pdfDocument2;
                bgPaint.setColor(Color.rgb(79, 70, 229));
                canvas2.drawRect(0.0f, 0.0f, PAGE_WIDTH, 12.0f, bgPaint);
                float f = 8.0f;
                if (netBg == 1) {
                    int itemsPerPageSubsequent3 = itemsPerPageSubsequent2;
                    totalTxCount = totalTxCount2;
                    bgPaint.setColor(Color.rgb(79, 70, 229));
                    RectF headerRect = new RectF(MARGIN, y4, PAGE_WIDTH - MARGIN, y4 + 68.0f);
                    canvas2.drawRoundRect(headerRect, 10.0f, 10.0f, bgPaint);
                    textPaint3.setColor(Color.rgb(255, 255, 255));
                    textPaint3.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint3.setTextSize(17.0f);
                    canvas2.drawText("TakaPulse Financial Statement", MARGIN + 14.0f, 26.0f + y4, textPaint3);
                    textPaint3.setColor(Color.rgb(224, 231, 255));
                    textPaint3.setTypeface(Typeface.DEFAULT);
                    textPaint3.setTextSize(9.5f);
                    canvas2.drawText("Smart Personal Money Management & Ledger", MARGIN + 14.0f, 42.0f + y4, textPaint3);
                    canvas2.drawText("Account: " + filter.getAccountName() + "  |  Period: " + filter.getPeriodName(), MARGIN + 14.0f, y4 + 56.0f, textPaint3);
                    textPaint3.setTextAlign(Paint.Align.RIGHT);
                    textPaint3.setColor(Color.rgb(255, 255, 255));
                    textPaint3.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint3.setTextSize(11.0f);
                    canvas2.drawText(filter.getUserName(), (PAGE_WIDTH - MARGIN) - 14.0f, y4 + 26.0f, textPaint3);
                    textPaint3.setColor(Color.rgb(224, 231, 255));
                    textPaint3.setTypeface(Typeface.DEFAULT);
                    textPaint3.setTextSize(8.5f);
                    if (!StringsKt.isBlank(filter.getUserEmail())) {
                        canvas2.drawText(filter.getUserEmail(), (PAGE_WIDTH - MARGIN) - 14.0f, y4 + 40.0f, textPaint3);
                    }
                    canvas2.drawText("Generated: " + generatedAtStr2, (PAGE_WIDTH - MARGIN) - 14.0f, y4 + 54.0f, textPaint3);
                    textPaint3.setTextAlign(Paint.Align.LEFT);
                    float y5 = y4 + 76.0f;
                    float boxWidth = ((PAGE_WIDTH - (MARGIN * 2.0f)) - 16.0f) / 3.0f;
                    float boxHeight = 44.0f;
                    Intrinsics.checkNotNull(canvas2);
                    float f2 = MARGIN;
                    String str3 = "+" + filter.getCurrencySymbol() + pdfReportGenerator.formatMoney(totalIncome2);
                    int rgb = Color.rgb(16, 185, 129);
                    int pageIndex = Color.rgb(236, 253, 245);
                    float boxWidth2 = boxWidth;
                    str = "+";
                    netBalance = netBalance4;
                    textPaint = textPaint3;
                    textPaint2 = bgPaint;
                    generatedAtStr = generatedAtStr2;
                    dateDisplayFormat = dateDisplayFormat3;
                    itemsPerPageSubsequent = itemsPerPageSubsequent3;
                    page = page2;
                    linePaint = linePaint2;
                    int pageIndex2 = netBg;
                    pdfReportGenerator = this;
                    double d2 = totalIncome2;
                    double totalExpense5 = totalExpense4;
                    canvas = canvas2;
                    totalIncome = d2;
                    sortedTransactions2 = sortedTransactions;
                    pdfReportGenerator.drawKpiBox(canvas, f2, y5, boxWidth2, 44.0f, "TOTAL INFLOW", str3, rgb, pageIndex);
                    totalExpense = totalExpense5;
                    pdfReportGenerator.drawKpiBox(canvas, MARGIN + boxWidth2 + 8.0f, y5, boxWidth2, 44.0f, "TOTAL OUTFLOW", "-" + filter.getCurrencySymbol() + pdfReportGenerator.formatMoney(totalExpense5), Color.rgb(239, 68, 68), Color.rgb(254, 242, 242));
                    int netColor2 = netBalance >= 0.0d ? Color.rgb(79, 70, 229) : Color.rgb(239, 68, 68);
                    int netBg2 = netBalance >= 0.0d ? Color.rgb(238, 242, 255) : Color.rgb(254, 242, 242);
                    pdfReportGenerator.drawKpiBox(canvas, MARGIN + (boxWidth2 * 2.0f) + 16.0f, y5, boxWidth2, 44.0f, "NET SAVINGS / BALANCE", (netBalance >= 0.0d ? str : "") + filter.getCurrencySymbol() + pdfReportGenerator.formatMoney(netBalance), netColor2, netBg2);
                    float y6 = 12.0f + 44.0f + y5;
                    if (((Collection) expenseByCategory).isEmpty() || totalExpense <= 0.0d) {
                        y3 = y6;
                    } else {
                        textPaint.setColor(Color.rgb(15, 23, 42));
                        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                        textPaint.setTextSize(9.5f);
                        canvas.drawText("TOP EXPENSE CATEGORIES:", MARGIN, y6 + 8.0f, textPaint);
                        float catX = MARGIN + 140.0f;
                        Iterable<Pair> iterable6 = expenseByCategory;
                        int i7 = 0;
                        for (Pair pair2 : iterable6) {
                            float y7 = y6;
                            String str4 = (String) pair2.component1();
                            double doubleValue = ((Number) pair2.component2()).doubleValue() / totalExpense;
                            Iterable iterable7 = iterable6;
                            float boxWidth3 = boxWidth2;
                            int i8 = (int) (doubleValue * 100.0d);
                            float boxHeight2 = boxHeight;
                            int i9 = i7;
                            textPaint2.setColor(Color.rgb(241, 245, 249));
                            float measureText = textPaint.measureText(str4 + " " + i8 + "%") + 12.0f;
                            if (catX + measureText < PAGE_WIDTH - MARGIN) {
                                netColor = netColor2;
                                canvas.drawRoundRect(new RectF(catX, y7 - 2.0f, catX + measureText, y7 + 12.0f), 4.0f, 4.0f, textPaint2);
                                textPaint.setColor(Color.rgb(71, 85, 105));
                                textPaint.setTypeface(Typeface.DEFAULT);
                                textPaint.setTextSize(f);
                                canvas.drawText(str4 + " " + i8 + "%", 6.0f + catX, y7 + 8.0f, textPaint);
                                catX += measureText + 6.0f;
                            } else {
                                netColor = netColor2;
                            }
                            boxWidth2 = boxWidth3;
                            iterable6 = iterable7;
                            y6 = y7;
                            boxHeight = boxHeight2;
                            i7 = i9;
                            netColor2 = netColor;
                            f = 8.0f;
                        }
                        y3 = y6 + 18.0f;
                    }
                    y = y3 + 4.0f;
                    totalPages = totalPages2;
                    netBg = pageIndex2;
                } else {
                    str = "+";
                    netBalance = netBalance4;
                    textPaint = textPaint3;
                    textPaint2 = bgPaint;
                    totalTxCount = totalTxCount2;
                    generatedAtStr = generatedAtStr2;
                    totalExpense = totalExpense4;
                    dateDisplayFormat = dateDisplayFormat3;
                    page = page2;
                    linePaint = linePaint2;
                    itemsPerPageSubsequent = itemsPerPageSubsequent2;
                    sortedTransactions2 = sortedTransactions;
                    totalIncome = totalIncome2;
                    canvas = canvas2;
                    textPaint.setColor(Color.rgb(79, 70, 229));
                    textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint.setTextSize(10.0f);
                    canvas.drawText("TakaPulse Statement (" + filter.getPeriodName() + ")", MARGIN, y4 + 14.0f, textPaint);
                    textPaint.setTextAlign(Paint.Align.RIGHT);
                    textPaint.setColor(Color.rgb(148, 163, 184));
                    textPaint.setTypeface(Typeface.DEFAULT);
                    textPaint.setTextSize(8.5f);
                    totalPages = totalPages2;
                    canvas.drawText("Page " + netBg + " of " + totalPages, PAGE_WIDTH - MARGIN, y4 + 14.0f, textPaint);
                    textPaint.setTextAlign(Paint.Align.LEFT);
                    y = y4 + 24.0f;
                }
                float tableTop = y;
                textPaint2.setColor(Color.rgb(241, 245, 249));
                canvas.drawRoundRect(new RectF(MARGIN, tableTop, PAGE_WIDTH - MARGIN, tableTop + 20.0f), 4.0f, 4.0f, textPaint2);
                textPaint.setColor(Color.rgb(15, 23, 42));
                textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                textPaint.setTextSize(8.5f);
                float colDate = MARGIN + 8.0f;
                float colTitle = MARGIN + 76.0f;
                float colCategory = MARGIN + 230.0f;
                float colAccount = MARGIN + 330.0f;
                float colType = MARGIN + 415.0f;
                float y8 = y;
                float colAmount = (PAGE_WIDTH - MARGIN) - 8.0f;
                float rowHeight = tableTop + 13.0f;
                canvas.drawText("DATE", colDate, rowHeight, textPaint);
                canvas.drawText("DESCRIPTION", colTitle, tableTop + 13.0f, textPaint);
                canvas.drawText("CATEGORY", colCategory, tableTop + 13.0f, textPaint);
                canvas.drawText("ACCOUNT", colAccount, tableTop + 13.0f, textPaint);
                canvas.drawText("TYPE", colType, tableTop + 13.0f, textPaint);
                textPaint.setTextAlign(Paint.Align.RIGHT);
                double netBalance5 = netBalance;
                canvas.drawText("AMOUNT (" + filter.getCurrencyCode() + ")", colAmount, tableTop + 13.0f, textPaint);
                textPaint.setTextAlign(Paint.Align.LEFT);
                float y9 = y8 + 20.0f + 2.0f;
                int maxItems2 = netBg == 1 ? itemsPerPageFirst : itemsPerPageSubsequent;
                int itemsDrawn = 0;
                float y10 = y9;
                int typeColor = currentTxIndex3;
                while (typeColor < sortedTransactions2.size() && itemsDrawn < maxItems2) {
                    List sortedTransactions3 = sortedTransactions2;
                    TransactionItem tx = (TransactionItem) sortedTransactions3.get(typeColor);
                    boolean isEven = itemsDrawn % 2 == 0;
                    if (isEven) {
                        Canvas canvas3 = canvas;
                        currentTxIndex = typeColor;
                        maxItems = maxItems2;
                        textPaint2.setColor(Color.rgb(248, 250, 252));
                        canvas3.drawRect(MARGIN, y10, PAGE_WIDTH - MARGIN, y10 + 20.0f, textPaint2);
                        canvas = canvas3;
                        y2 = y10;
                    } else {
                        currentTxIndex = typeColor;
                        maxItems = maxItems2;
                        y2 = y10;
                    }
                    Paint bgPaint2 = textPaint2;
                    Canvas canvas4 = canvas;
                    Paint linePaint3 = linePaint;
                    linePaint3.setColor(Color.rgb(226, 232, 240));
                    linePaint3.setStrokeWidth(0.5f);
                    canvas4.drawLine(MARGIN, y2 + 20.0f, PAGE_WIDTH - MARGIN, y2 + 20.0f, linePaint3);
                    canvas = canvas4;
                    float y11 = y2;
                    int itemsDrawn2 = itemsDrawn;
                    textPaint.setColor(Color.rgb(100, 116, 139));
                    textPaint.setTypeface(Typeface.DEFAULT);
                    textPaint.setTextSize(8.0f);
                    SimpleDateFormat dateDisplayFormat4 = dateDisplayFormat;
                    String dStr = dateDisplayFormat4.format(new Date(tx.getTimestamp()));
                    canvas.drawText(dStr, colDate, y11 + 13.0f, textPaint);
                    float colDate2 = colDate;
                    textPaint.setColor(Color.rgb(15, 23, 42));
                    textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint.setTextSize(8.5f);
                    String titleTruncated = pdfReportGenerator.truncateString(tx.getTitle(), 26);
                    canvas.drawText(titleTruncated, colTitle, y11 + 13.0f, textPaint);
                    textPaint.setColor(Color.rgb(100, 116, 139));
                    textPaint.setTypeface(Typeface.DEFAULT);
                    textPaint.setTextSize(8.0f);
                    canvas.drawText(pdfReportGenerator.truncateString(tx.getCategoryName(), 18), colCategory, y11 + 13.0f, textPaint);
                    String toAcc = tx.getToAccountName();
                    if (tx.getType() != TransactionType.TRANSFER || toAcc == null) {
                        String titleTruncated2 = tx.getAccountName();
                        accDisplay = pdfReportGenerator.truncateString(titleTruncated2, 16);
                    } else {
                        accDisplay = pdfReportGenerator.truncateString(tx.getAccountName(), 8) + "->" + pdfReportGenerator.truncateString(toAcc, 8);
                    }
                    canvas.drawText(accDisplay, colAccount, y11 + 13.0f, textPaint);
                    switch (WhenMappings.$EnumSwitchMapping$0[tx.getType().ordinal()]) {
                        case BuildConfig.VERSION_CODE /* 1 */:
                            pair = new Pair(Integer.valueOf(Color.rgb(16, 185, 129)), "Income");
                            break;
                        case 2:
                            pair = new Pair(Integer.valueOf(Color.rgb(239, 68, 68)), "Expense");
                            break;
                        case 3:
                            pair = new Pair(Integer.valueOf(Color.rgb(99, 102, 241)), "Transfer");
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    int typeColor2 = ((Number) pair.component1()).intValue();
                    String typeText = (String) pair.component2();
                    textPaint.setColor(typeColor2);
                    textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint.setTextSize(7.5f);
                    canvas.drawText(typeText, colType, y11 + 13.0f, textPaint);
                    textPaint.setTextAlign(Paint.Align.RIGHT);
                    textPaint.setColor(typeColor2);
                    textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint.setTextSize(8.5f);
                    switch (WhenMappings.$EnumSwitchMapping$0[tx.getType().ordinal()]) {
                        case BuildConfig.VERSION_CODE /* 1 */:
                            str2 = str;
                            break;
                        case 2:
                            str2 = "-";
                            break;
                        case 3:
                            str2 = "⇄ ";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    String prefix = str2;
                    String amtStr = prefix + filter.getCurrencySymbol() + pdfReportGenerator.formatMoney(tx.getAmount());
                    canvas.drawText(amtStr, colAmount, y11 + 13.0f, textPaint);
                    textPaint.setTextAlign(Paint.Align.LEFT);
                    float y12 = y11 + 20.0f;
                    dateDisplayFormat = dateDisplayFormat4;
                    itemsDrawn = itemsDrawn2 + 1;
                    colAccount = colAccount;
                    pdfReportGenerator = this;
                    linePaint = linePaint3;
                    y10 = y12;
                    typeColor = currentTxIndex + 1;
                    sortedTransactions2 = sortedTransactions3;
                    colDate = colDate2;
                    maxItems2 = maxItems;
                    textPaint2 = bgPaint2;
                }
                List sortedTransactions4 = sortedTransactions2;
                SimpleDateFormat dateDisplayFormat5 = dateDisplayFormat;
                Paint bgPaint3 = linePaint;
                int currentTxIndex4 = typeColor;
                float footerY = (PAGE_HEIGHT - MARGIN) + 10.0f;
                bgPaint3.setColor(Color.rgb(210, 215, 220));
                bgPaint3.setStrokeWidth(0.8f);
                canvas.drawLine(MARGIN, footerY - 14.0f, PAGE_WIDTH - MARGIN, footerY - 14.0f, bgPaint3);
                textPaint.setColor(Color.rgb(120, 125, 130));
                textPaint.setTypeface(Typeface.DEFAULT);
                textPaint.setTextSize(7.5f);
                canvas.drawText("TakaPulse AI Financial Manager • 100% Secure & Private Offline Ledger", MARGIN, footerY, textPaint);
                textPaint.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText("Page " + netBg + " of " + totalPages, PAGE_WIDTH - MARGIN, footerY, textPaint);
                textPaint.setTextAlign(Paint.Align.LEFT);
                pdfDocument = pdfDocument3;
                pdfDocument.finishPage(page);
                if (netBg != totalPages) {
                    netBg++;
                    pdfReportGenerator = this;
                    pdfDocument2 = pdfDocument;
                    dateDisplayFormat2 = dateDisplayFormat5;
                    totalIncome2 = totalIncome;
                    currentTxIndex2 = currentTxIndex4;
                    itemsPerPageSubsequent2 = itemsPerPageSubsequent;
                    generatedAtStr2 = generatedAtStr;
                    sortedTransactions = sortedTransactions4;
                    totalTxCount2 = totalTxCount;
                    netBalance4 = netBalance5;
                    totalExpense4 = totalExpense;
                    i = 1;
                }
            }
        } else {
            pdfDocument = pdfDocument2;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(pdfFile3);
        try {
            pdfDocument.writeTo(fileOutputStream);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            pdfDocument.close();
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", pdfFile3);
            return new Pair<>(uri, pdfFile3);
        } finally {
        }
    }

    private final void drawKpiBox(Canvas canvas, float x, float y, float w, float h, String title, String value, int accentColor, int bgColor) {
        Paint bgPaint = new Paint(1);
        bgPaint.setColor(bgColor);
        Paint textPaint = new Paint(1);
        RectF rect = new RectF(x, y, x + w, y + h);
        canvas.drawRoundRect(rect, 6.0f, 6.0f, bgPaint);
        Paint barPaint = new Paint(1);
        barPaint.setColor(accentColor);
        canvas.drawRoundRect(new RectF(x, y, 4.0f + x, y + h), 2.0f, 2.0f, barPaint);
        textPaint.setColor(Color.rgb(90, 95, 100));
        textPaint.setTypeface(Typeface.DEFAULT);
        textPaint.setTextSize(7.0f);
        canvas.drawText(title, x + 10.0f, 14.0f + y, textPaint);
        textPaint.setColor(accentColor);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setTextSize(10.0f);
        canvas.drawText(value, 10.0f + x, 32.0f + y, textPaint);
    }

    private final String formatMoney(double amount) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return format;
    }

    private final String truncateString(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        }
        String substring = str.substring(0, maxLength - 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring + "…";
    }

    public final boolean writePdfToUri(Context context, Uri uri, File pdfFile) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(pdfFile, "pdfFile");
        try {
            OutputStream openOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            if (openOutputStream != null) {
                FileInputStream fileInputStream = openOutputStream;
                try {
                    OutputStream outputStream = fileInputStream;
                    fileInputStream = new FileInputStream(pdfFile);
                    try {
                        ByteStreamsKt.copyTo$default(fileInputStream, outputStream, 0, 2, (Object) null);
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                        outputStream.flush();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileInputStream, (Throwable) null);
                    } finally {
                    }
                } finally {
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final Intent createViewPdfIntent(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/pdf");
        intent.addFlags(1);
        return intent;
    }

    public final Intent createSharePdfIntent(Context context, Uri uri, String fileName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intent sendIntent = new Intent("android.intent.action.SEND");
        sendIntent.setType("application/pdf");
        sendIntent.putExtra("android.intent.extra.STREAM", uri);
        sendIntent.putExtra("android.intent.extra.SUBJECT", "TakaPulse Financial Statement - " + fileName);
        sendIntent.putExtra("android.intent.extra.TEXT", "Here is my financial statement and transaction report generated from TakaPulse.");
        sendIntent.addFlags(1);
        Intent createChooser = Intent.createChooser(sendIntent, "Share Financial Statement PDF");
        Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
        return createChooser;
    }

    public final Pair<Uri, File> generateCustomerDebtLedgerPdf(Context context, DebtItem debt, String userName, String userEmail, String currencySymbol) {
        int i;
        int i2;
        int i3;
        double remainingAmount;
        Canvas canvas;
        Paint rowPaint;
        float curY;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(debt, "debt");
        Intrinsics.checkNotNullParameter(userName, "userName");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        File file = new File(context.getCacheDir(), "exports");
        if (!file.exists()) {
            file.mkdirs();
        }
        String safePersonName = new Regex("[^a-zA-Z0-9_]").replace(debt.getPersonName(), "_");
        String dateSuffix = new SimpleDateFormat("yyyyMMdd_HHmm", Locale.US).format(new Date());
        String fileName = "Ledger_" + safePersonName + "_" + dateSuffix + ".pdf";
        File pdfFile = new File(file, fileName);
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, 1).create();
        PdfDocument.Page page = pdfDocument.startPage(pageInfo);
        Canvas canvas2 = page.getCanvas();
        Paint paint = new Paint(1);
        Paint textPaint = new Paint(1);
        paint.setColor(Color.rgb(15, 23, 42));
        canvas2.drawRect(0.0f, 0.0f, PAGE_WIDTH, 95.0f, paint);
        paint.setColor(debt.getType() == DebtType.LENT_TO_RECEIVE ? Color.rgb(13, 148, 136) : Color.rgb(99, 102, 241));
        canvas2.drawRect(0.0f, 0.0f, PAGE_WIDTH, 6.0f, paint);
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setTextSize(20.0f);
        canvas2.drawText("TAKAPULSE CUSTOMER LEDGER", MARGIN, 38.0f, textPaint);
        textPaint.setTextSize(10.0f);
        textPaint.setColor(Color.rgb(148, 163, 184));
        textPaint.setTypeface(Typeface.DEFAULT);
        canvas2.drawText("Official Statement of Account & Debt Settlement", MARGIN, 52.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        textPaint.setTextSize(11.0f);
        textPaint.setColor(-1);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        String issuerName = !StringsKt.isBlank(userName) ? userName : "Account Holder";
        canvas2.drawText(issuerName, PAGE_WIDTH - MARGIN, 34.0f, textPaint);
        textPaint.setTextSize(9.0f);
        textPaint.setTypeface(Typeface.DEFAULT);
        textPaint.setColor(Color.rgb(203, 213, 225));
        if (!StringsKt.isBlank(userEmail)) {
            canvas2.drawText(userEmail, PAGE_WIDTH - MARGIN, 48.0f, textPaint);
        }
        String genDateStr = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.US).format(new Date());
        canvas2.drawText("Generated: " + genDateStr, PAGE_WIDTH - MARGIN, 62.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.rgb(248, 250, 252));
        canvas2.drawRoundRect(new RectF(MARGIN, 115.0f, PAGE_WIDTH - MARGIN, 115.0f + 70.0f), 10.0f, 10.0f, paint2);
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.rgb(226, 232, 240));
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(1.0f);
        canvas2.drawRoundRect(new RectF(MARGIN, 115.0f, PAGE_WIDTH - MARGIN, 115.0f + 70.0f), 10.0f, 10.0f, paint3);
        textPaint.setColor(Color.rgb(100, 116, 139));
        textPaint.setTextSize(9.0f);
        textPaint.setTypeface(Typeface.DEFAULT);
        canvas2.drawText("CUSTOMER / PARTY NAME", MARGIN + 16.0f, 115.0f + 22.0f, textPaint);
        textPaint.setColor(Color.rgb(15, 23, 42));
        textPaint.setTextSize(15.0f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        canvas2.drawText(debt.getPersonName(), MARGIN + 16.0f, 42.0f + 115.0f, textPaint);
        if (!StringsKt.isBlank(debt.getPhone())) {
            textPaint.setColor(Color.rgb(71, 85, 105));
            textPaint.setTextSize(10.0f);
            textPaint.setTypeface(Typeface.DEFAULT);
            canvas2.drawText("Phone: " + debt.getPhone(), MARGIN + 16.0f, 58.0f + 115.0f, textPaint);
        }
        String statusText = debt.isSettled() ? "STATUS: FULLY SETTLED ✓" : "STATUS: ACTIVE PENDING DUE";
        int statusBgColor = debt.isSettled() ? Color.rgb(220, 252, 231) : Color.rgb(254, 226, 226);
        if (debt.isSettled()) {
            i = 101;
            i2 = 52;
            i3 = 22;
        } else {
            i = 28;
            i2 = 28;
            i3 = 185;
        }
        int statusTextColor = Color.rgb(i3, i, i2);
        Paint badgePaint = new Paint(1);
        badgePaint.setColor(statusBgColor);
        float badgeX = ((PAGE_WIDTH - MARGIN) - 170.0f) - 16.0f;
        float badgeY = 115.0f + 16.0f;
        canvas2.drawRoundRect(new RectF(badgeX, badgeY, badgeX + 170.0f, badgeY + 22.0f), 6.0f, 6.0f, badgePaint);
        Paint paint4 = new Paint(1);
        paint4.setColor(statusTextColor);
        paint4.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        paint4.setTextSize(8.5f);
        paint4.setTextAlign(Paint.Align.CENTER);
        canvas2.drawText(statusText, badgeX + (170.0f / 2.0f), badgeY + 14.0f, paint4);
        String typeText = debt.getType() == DebtType.LENT_TO_RECEIVE ? "TYPE: LENT MONEY (RECEIVABLE)" : "TYPE: BORROWED MONEY (PAYABLE)";
        textPaint.setColor(Color.rgb(100, 116, 139));
        textPaint.setTextSize(9.0f);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        canvas2.drawText(typeText, (PAGE_WIDTH - MARGIN) - 16.0f, 115.0f + 56.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.LEFT);
        float curY2 = 115.0f + 88.0f;
        float cardW = ((PAGE_WIDTH - (MARGIN * 2.0f)) - 16.0f) / 3.0f;
        double totalAmount = debt.getAmount();
        double paidAmount = Math.max(0.0d, debt.getAmount() - debt.getRemainingAmount());
        double remainingAmount2 = debt.getRemainingAmount();
        Intrinsics.checkNotNull(canvas2);
        drawSummaryCard(canvas2, MARGIN, curY2, cardW, 54.0f, "ORIGINAL PRINCIPAL", currencySymbol + " " + formatMoney(totalAmount), Color.rgb(30, 41, 59), Color.rgb(241, 245, 249));
        drawSummaryCard(canvas2, MARGIN + cardW + 8.0f, curY2, cardW, 54.0f, "TOTAL PAID", currencySymbol + " " + formatMoney(paidAmount), Color.rgb(13, 148, 136), Color.rgb(240, 253, 250));
        drawSummaryCard(canvas2, MARGIN + (cardW * 2.0f) + 16.0f, curY2, cardW, 54.0f, "CURRENT REMAINING DUE", currencySymbol + " " + formatMoney(remainingAmount2), remainingAmount2 > 0.0d ? Color.rgb(225, 29, 72) : Color.rgb(13, 148, 136), remainingAmount2 > 0.0d ? Color.rgb(255, 241, 242) : Color.rgb(240, 253, 250));
        float curY3 = 76.0f + curY2;
        textPaint.setColor(Color.rgb(30, 41, 59));
        textPaint.setTextSize(13.0f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        canvas2.drawText("LEDGER TRANSACTIONS & RECONCILIATION", MARGIN, curY3, textPaint);
        float curY4 = curY3 + 12.0f;
        Paint tableHeaderPaint = new Paint(1);
        tableHeaderPaint.setColor(Color.rgb(241, 245, 249));
        canvas2.drawRoundRect(new RectF(MARGIN, curY4, PAGE_WIDTH - MARGIN, 24.0f + curY4), 4.0f, 4.0f, tableHeaderPaint);
        textPaint.setColor(Color.rgb(71, 85, 105));
        textPaint.setTextSize(9.0f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        canvas2.drawText("PARTICULARS / DESCRIPTION", MARGIN + 10.0f, curY4 + 16.0f, textPaint);
        canvas2.drawText("DATE", MARGIN + 230.0f, curY4 + 16.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        canvas2.drawText("AMOUNT", MARGIN + 370.0f, curY4 + 16.0f, textPaint);
        canvas2.drawText("BALANCE DUE", (PAGE_WIDTH - MARGIN) - 10.0f, curY4 + 16.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.LEFT);
        float curY5 = curY4 + 28.0f;
        SimpleDateFormat sdfDate = new SimpleDateFormat("dd MMM, yyyy", Locale.US);
        Paint paint5 = new Paint(1);
        paint5.setColor(Color.rgb(226, 232, 240));
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeWidth(0.5f);
        textPaint.setColor(Color.rgb(15, 23, 42));
        textPaint.setTypeface(Typeface.DEFAULT);
        textPaint.setTextSize(9.5f);
        canvas2.drawText("Opening Balance / Initial Amount", MARGIN + 10.0f, curY5 + 14.0f, textPaint);
        String createdDate = sdfDate.format(new Date(debt.getTimestamp()));
        canvas2.drawText(createdDate, MARGIN + 230.0f, curY5 + 14.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        canvas2.drawText(currencySymbol + " " + formatMoney(totalAmount), MARGIN + 370.0f, curY5 + 14.0f, textPaint);
        canvas2.drawText(currencySymbol + " " + formatMoney(totalAmount), (PAGE_WIDTH - MARGIN) - 10.0f, curY5 + 14.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.LEFT);
        canvas2.drawLine(MARGIN, curY5 + 22.0f, PAGE_WIDTH - MARGIN, curY5 + 22.0f, paint5);
        float curY6 = curY5 + 26.0f;
        if (paidAmount > 0.0d) {
            textPaint.setColor(Color.rgb(13, 148, 136));
            canvas2.drawText("Settlement Payment(s) Received", MARGIN + 10.0f, curY6 + 14.0f, textPaint);
            canvas2.drawText(sdfDate.format(new Date()), MARGIN + 230.0f, curY6 + 14.0f, textPaint);
            textPaint.setTextAlign(Paint.Align.RIGHT);
            canvas2.drawText("- " + currencySymbol + " " + formatMoney(paidAmount), MARGIN + 370.0f, curY6 + 14.0f, textPaint);
            remainingAmount = remainingAmount2;
            canvas2.drawText(currencySymbol + " " + formatMoney(remainingAmount), (PAGE_WIDTH - MARGIN) - 10.0f, curY6 + 14.0f, textPaint);
            textPaint.setTextAlign(Paint.Align.LEFT);
            canvas2.drawLine(MARGIN, curY6 + 22.0f, PAGE_WIDTH - MARGIN, curY6 + 22.0f, paint5);
            curY6 += 26.0f;
        } else {
            remainingAmount = remainingAmount2;
        }
        Long due = debt.getDueDate();
        if (due != null) {
            float curY7 = curY6;
            textPaint.setColor(Color.rgb(100, 116, 139));
            canvas2.drawText("Target Settlement Due Date", MARGIN + 10.0f, curY7 + 14.0f, textPaint);
            canvas2.drawText(sdfDate.format(new Date(due.longValue())), MARGIN + 230.0f, curY7 + 14.0f, textPaint);
            textPaint.setTextAlign(Paint.Align.RIGHT);
            canvas2.drawText("—", MARGIN + 370.0f, curY7 + 14.0f, textPaint);
            canvas2.drawText(currencySymbol + " " + formatMoney(remainingAmount), (PAGE_WIDTH - MARGIN) - 10.0f, curY7 + 14.0f, textPaint);
            textPaint.setTextAlign(Paint.Align.LEFT);
            canvas = canvas2;
            canvas.drawLine(MARGIN, curY7 + 22.0f, PAGE_WIDTH - MARGIN, curY7 + 22.0f, paint5);
            rowPaint = paint5;
            curY = curY7 + 26.0f;
        } else {
            canvas = canvas2;
            rowPaint = paint5;
            curY = curY6;
        }
        Paint paint6 = new Paint(1);
        paint6.setColor(Color.rgb(248, 250, 252));
        canvas.drawRect(MARGIN, curY, PAGE_WIDTH - MARGIN, curY + 26.0f, paint6);
        Canvas canvas3 = canvas;
        textPaint.setColor(Color.rgb(15, 23, 42));
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        textPaint.setTextSize(10.0f);
        canvas3.drawText("NET OUTSTANDING BALANCE", MARGIN + 10.0f, curY + 17.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.RIGHT);
        textPaint.setColor(remainingAmount > 0.0d ? Color.rgb(225, 29, 72) : Color.rgb(13, 148, 136));
        canvas3.drawText(currencySymbol + " " + formatMoney(remainingAmount), (PAGE_WIDTH - MARGIN) - 10.0f, curY + 17.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.LEFT);
        float curY8 = curY + 46.0f;
        Paint paint7 = new Paint(1);
        paint7.setColor(Color.rgb(250, 250, 250));
        canvas3.drawRoundRect(new RectF(MARGIN, curY8, PAGE_WIDTH - MARGIN, curY8 + 54.0f), 8.0f, 8.0f, paint7);
        canvas3.drawRoundRect(new RectF(MARGIN, curY8, PAGE_WIDTH - MARGIN, curY8 + 54.0f), 8.0f, 8.0f, paint3);
        textPaint.setColor(Color.rgb(100, 116, 139));
        textPaint.setTextSize(8.5f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        canvas3.drawText("REMARKS / NOTES", MARGIN + 12.0f, 18.0f + curY8, textPaint);
        textPaint.setColor(Color.rgb(51, 65, 85));
        textPaint.setTextSize(9.5f);
        textPaint.setTypeface(Typeface.DEFAULT);
        String notesContent = !StringsKt.isBlank(debt.getNotes()) ? debt.getNotes() : "No additional remarks. Accounts verified up to date.";
        canvas3.drawText(truncateString(notesContent, 90), MARGIN + 12.0f, 36.0f + curY8, textPaint);
        float sigY = PAGE_HEIGHT - 120.0f;
        canvas3.drawLine(MARGIN + 20.0f, sigY, MARGIN + 180.0f, sigY, paint3);
        textPaint.setColor(Color.rgb(100, 116, 139));
        textPaint.setTextSize(9.0f);
        textPaint.setTextAlign(Paint.Align.CENTER);
        canvas3.drawText("Customer / Borrower Signature", MARGIN + 100.0f, sigY + 16.0f, textPaint);
        canvas3.drawLine((PAGE_WIDTH - MARGIN) - 180.0f, sigY, (PAGE_WIDTH - MARGIN) - 20.0f, sigY, paint3);
        canvas3.drawText("Authorized Signatory (" + issuerName + ")", (PAGE_WIDTH - MARGIN) - 100.0f, sigY + 16.0f, textPaint);
        textPaint.setTextAlign(Paint.Align.LEFT);
        paint.setColor(Color.rgb(241, 245, 249));
        canvas3.drawRect(0.0f, PAGE_HEIGHT - 32.0f, PAGE_WIDTH, PAGE_HEIGHT, paint);
        textPaint.setColor(Color.rgb(148, 163, 184));
        textPaint.setTextSize(8.0f);
        textPaint.setTypeface(Typeface.DEFAULT);
        canvas3.drawText("Generated by TakaPulse Smart Ledger System • Confidential & Legally Binding Record", MARGIN, PAGE_HEIGHT - 14.0f, textPaint);
        pdfDocument.finishPage(page);
        FileOutputStream fileOutputStream = new FileOutputStream(pdfFile);
        try {
            pdfDocument.writeTo(fileOutputStream);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            pdfDocument.close();
            Uri uri = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", pdfFile);
            return new Pair<>(uri, pdfFile);
        } finally {
        }
    }

    private final void drawSummaryCard(Canvas canvas, float x, float y, float w, float h, String title, String value, int accentColor, int bgColor) {
        Paint bgPaint = new Paint(1);
        bgPaint.setColor(bgColor);
        Paint borderPaint = new Paint(1);
        borderPaint.setColor(Color.rgb(226, 232, 240));
        borderPaint.setStyle(Paint.Style.STROKE);
        borderPaint.setStrokeWidth(1.0f);
        Paint textPaint = new Paint(1);
        canvas.drawRoundRect(new RectF(x, y, x + w, y + h), 8.0f, 8.0f, bgPaint);
        canvas.drawRoundRect(new RectF(x, y, x + w, y + h), 8.0f, 8.0f, borderPaint);
        Paint accentPaint = new Paint(1);
        accentPaint.setColor(accentColor);
        canvas.drawRoundRect(new RectF(x, y, x + w, 3.0f + y), 4.0f, 4.0f, accentPaint);
        textPaint.setColor(Color.rgb(100, 116, 139));
        textPaint.setTextSize(7.5f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        canvas.drawText(title, x + 10.0f, 20.0f + y, textPaint);
        textPaint.setColor(accentColor);
        textPaint.setTextSize(11.5f);
        textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
        canvas.drawText(value, 10.0f + x, 40.0f + y, textPaint);
    }

    public final Intent createShareCustomerLedgerIntent(Context context, Uri uri, String personName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(personName, "personName");
        Intent sendIntent = new Intent("android.intent.action.SEND");
        sendIntent.setType("application/pdf");
        sendIntent.putExtra("android.intent.extra.STREAM", uri);
        sendIntent.putExtra("android.intent.extra.SUBJECT", "Customer Ledger Statement - " + personName);
        sendIntent.putExtra("android.intent.extra.TEXT", "আসসালামু আলাইকুম, এখানে আপনার অফিসিয়াল লেনদেন লেজার ও হিসাবের বিবরণী PDF সংযুক্ত করা হলো। — TakaPulse");
        sendIntent.addFlags(1);
        Intent createChooser = Intent.createChooser(sendIntent, "Share Customer Ledger PDF");
        Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
        return createChooser;
    }
}
