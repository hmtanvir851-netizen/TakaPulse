package com.example.util;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.example.model.TransactionItem;
import com.example.model.TransactionType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\r\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tJ\u001f\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u0006\u0010\u0019\u001a\u00020\tH\u0002J\"\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001b2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tJ\u001e\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\tJ\u0016\u0010$\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/example/util/CsvManager;", "", "<init>", "()V", "dateTimeFormat", "Ljava/text/SimpleDateFormat;", "dateFormat", "displayDateFormat", "exportTransactionsToCsv", "", "transactions", "", "Lcom/example/model/TransactionItem;", "currencyCode", "parseTransactionsCsv", "Lcom/example/util/CsvImportPreview;", "csvContent", "parseFlexibleDateTime", "", "dateStr", "timeStr", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;", "escapeCsv", "value", "parseCsvLine", "line", "prepareShareCsvFile", "Lkotlin/Pair;", "Landroid/net/Uri;", "Ljava/io/File;", "context", "Landroid/content/Context;", "csvString", "writeCsvToUri", "", "uri", "readCsvFromUri", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class CsvManager {
    public static final CsvManager INSTANCE = new CsvManager();
    private static final SimpleDateFormat dateTimeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    private static final SimpleDateFormat displayDateFormat = new SimpleDateFormat("dd MMM, yyyy", Locale.getDefault());
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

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

    private CsvManager() {
    }

    private final String escapeCsv(String value) {
        String str = value;
        if (!StringsKt.contains$default(str, ",", false, 2, (Object) null) && !StringsKt.contains$default(str, "\"", false, 2, (Object) null) && !StringsKt.contains$default(str, "\n", false, 2, (Object) null) && !StringsKt.contains$default(str, "\r", false, 2, (Object) null)) {
            return value;
        }
        return "\"" + StringsKt.replace$default(value, "\"", "\"\"", false, 4, (Object) null) + "\"";
    }

    public static /* synthetic */ String exportTransactionsToCsv$default(CsvManager csvManager, List list, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "BDT";
        }
        return csvManager.exportTransactionsToCsv(list, str);
    }

    private final List<String> parseCsvLine(String line) {
        int i;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        boolean z = false;
        while (i2 < line.length()) {
            char charAt = line.charAt(i2);
            if (charAt == '\"') {
                if (z && (i = i2 + 1) < line.length() && line.charAt(i) == '\"') {
                    sb.append('\"');
                    i2 = i;
                } else {
                    z = !z;
                }
            } else if (charAt != ',' || z) {
                sb.append(charAt);
            } else {
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                arrayList.add(sb2);
                sb.setLength(0);
            }
            i2++;
        }
        String sb3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        arrayList.add(sb3);
        return arrayList;
    }

    private final Long parseFlexibleDateTime(String dateStr, String timeStr) {
        Date parse;
        Date parse2;
        List listOf = CollectionsKt.listOf(new SimpleDateFormat[]{new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US), new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US), new SimpleDateFormat("yyyy-MM-dd", Locale.US), new SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.US), new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.US), new SimpleDateFormat("dd/MM/yyyy", Locale.US), new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.US), new SimpleDateFormat("dd-MM-yyyy", Locale.US), new SimpleDateFormat("MM/dd/yyyy", Locale.US), new SimpleDateFormat("yyyy/MM/dd", Locale.US)});
        String obj = StringsKt.trim(dateStr + " " + timeStr).toString();
        Iterator it = listOf.iterator();
        while (it.hasNext()) {
            try {
                parse2 = ((SimpleDateFormat) it.next()).parse(obj);
            } catch (Exception e) {
            }
            if (parse2 != null) {
                return Long.valueOf(parse2.getTime());
            }
            continue;
        }
        Iterator it2 = listOf.iterator();
        while (it2.hasNext()) {
            try {
                parse = ((SimpleDateFormat) it2.next()).parse(dateStr);
            } catch (Exception e2) {
            }
            if (parse != null) {
                return Long.valueOf(parse.getTime());
            }
            continue;
        }
        return null;
    }

    public final String exportTransactionsToCsv(List<TransactionItem> transactions, String currencyCode) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        StringBuilder sb = new StringBuilder();
        sb.append("ID,Date,Time,Title,Type,Amount,Currency,Category,Account,To_Account,Note,Is_AI\n");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
        for (TransactionItem transactionItem : transactions) {
            Date date = new Date(transactionItem.getTimestamp());
            String format = dateFormat.format(date);
            String format2 = simpleDateFormat.format(date);
            sb.append(INSTANCE.escapeCsv(String.valueOf(transactionItem.getId()))).append(",");
            CsvManager csvManager = INSTANCE;
            Intrinsics.checkNotNull(format);
            sb.append(csvManager.escapeCsv(format)).append(",");
            CsvManager csvManager2 = INSTANCE;
            Intrinsics.checkNotNull(format2);
            sb.append(csvManager2.escapeCsv(format2)).append(",");
            sb.append(INSTANCE.escapeCsv(transactionItem.getTitle())).append(",");
            sb.append(INSTANCE.escapeCsv(transactionItem.getType().name())).append(",");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format3 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(transactionItem.getAmount())}, 1));
            Intrinsics.checkNotNullExpressionValue(format3, "format(...)");
            sb.append(format3).append(",");
            sb.append(INSTANCE.escapeCsv(currencyCode)).append(",");
            sb.append(INSTANCE.escapeCsv(transactionItem.getCategoryName())).append(",");
            sb.append(INSTANCE.escapeCsv(transactionItem.getAccountName())).append(",");
            CsvManager csvManager3 = INSTANCE;
            String toAccountName = transactionItem.getToAccountName();
            if (toAccountName == null) {
                toAccountName = "";
            }
            sb.append(csvManager3.escapeCsv(toAccountName)).append(",");
            sb.append(INSTANCE.escapeCsv(transactionItem.getNote())).append(",");
            sb.append(INSTANCE.escapeCsv(transactionItem.isAiGenerated() ? "TRUE" : "FALSE"));
            sb.append("\n");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(16:144|145|(4:147|148|149|(19:151|152|153|154|155|156|157|158|(3:176|177|(1:179)(28:180|(3:259|260|(36:262|263|264|265|266|267|268|269|270|(22:279|(1:281)(1:282)|(2:255|(1:257)(1:258))(1:188)|189|(1:254)(1:195)|196|(1:253)(2:202|203)|204|205|(4:209|(1:217)(1:213)|214|(1:216))|218|(1:249)(2:222|223)|224|225|226|227|228|229|230|(1:232)|233|234)|283|(1:184)|255|(0)(0)|189|(1:191)|254|196|(1:198)|253|204|205|(6:207|209|(1:211)|217|214|(0))|218|(1:220)|249|224|225|226|227|228|229|230|(0)|233|234))|182|(0)|255|(0)(0)|189|(0)|254|196|(0)|253|204|205|(0)|218|(0)|249|224|225|226|227|228|229|230|(0)|233|234))|160|161|162|163|164|165|166|167|168|169))(1:312)|308|158|(0)|160|161|162|163|164|165|166|167|168|169) */
    /* JADX WARN: Can't wrap try/catch for region: R(28:180|(3:259|260|(36:262|263|264|265|266|267|268|269|270|(22:279|(1:281)(1:282)|(2:255|(1:257)(1:258))(1:188)|189|(1:254)(1:195)|196|(1:253)(2:202|203)|204|205|(4:209|(1:217)(1:213)|214|(1:216))|218|(1:249)(2:222|223)|224|225|226|227|228|229|230|(1:232)|233|234)|283|(1:184)|255|(0)(0)|189|(1:191)|254|196|(1:198)|253|204|205|(6:207|209|(1:211)|217|214|(0))|218|(1:220)|249|224|225|226|227|228|229|230|(0)|233|234))|182|(0)|255|(0)(0)|189|(0)|254|196|(0)|253|204|205|(0)|218|(0)|249|224|225|226|227|228|229|230|(0)|233|234) */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0614, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0616, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x05c7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x05dc, code lost:
    
        r32 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x05c9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x05ca, code lost:
    
        r9 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x05cd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x05ce, code lost:
    
        r11 = r28;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:234:0x059b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x03dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0486 A[Catch: Exception -> 0x0462, TryCatch #12 {Exception -> 0x0462, blocks: (B:270:0x0422, B:272:0x0428, B:274:0x0435, B:276:0x0442, B:279:0x0450, B:281:0x045c, B:184:0x0486, B:186:0x048c, B:188:0x0498, B:191:0x04b6, B:193:0x04bc, B:195:0x04c8, B:198:0x04df, B:200:0x04e5, B:202:0x04f1, B:207:0x050c, B:209:0x0512, B:211:0x0524, B:213:0x052a, B:214:0x053d, B:216:0x0543, B:220:0x054b, B:222:0x0551, B:282:0x045f, B:283:0x0464), top: B:269:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04b6 A[Catch: Exception -> 0x0462, TRY_ENTER, TryCatch #12 {Exception -> 0x0462, blocks: (B:270:0x0422, B:272:0x0428, B:274:0x0435, B:276:0x0442, B:279:0x0450, B:281:0x045c, B:184:0x0486, B:186:0x048c, B:188:0x0498, B:191:0x04b6, B:193:0x04bc, B:195:0x04c8, B:198:0x04df, B:200:0x04e5, B:202:0x04f1, B:207:0x050c, B:209:0x0512, B:211:0x0524, B:213:0x052a, B:214:0x053d, B:216:0x0543, B:220:0x054b, B:222:0x0551, B:282:0x045f, B:283:0x0464), top: B:269:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04df A[Catch: Exception -> 0x0462, TRY_ENTER, TryCatch #12 {Exception -> 0x0462, blocks: (B:270:0x0422, B:272:0x0428, B:274:0x0435, B:276:0x0442, B:279:0x0450, B:281:0x045c, B:184:0x0486, B:186:0x048c, B:188:0x0498, B:191:0x04b6, B:193:0x04bc, B:195:0x04c8, B:198:0x04df, B:200:0x04e5, B:202:0x04f1, B:207:0x050c, B:209:0x0512, B:211:0x0524, B:213:0x052a, B:214:0x053d, B:216:0x0543, B:220:0x054b, B:222:0x0551, B:282:0x045f, B:283:0x0464), top: B:269:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x050c A[Catch: Exception -> 0x0462, TRY_ENTER, TryCatch #12 {Exception -> 0x0462, blocks: (B:270:0x0422, B:272:0x0428, B:274:0x0435, B:276:0x0442, B:279:0x0450, B:281:0x045c, B:184:0x0486, B:186:0x048c, B:188:0x0498, B:191:0x04b6, B:193:0x04bc, B:195:0x04c8, B:198:0x04df, B:200:0x04e5, B:202:0x04f1, B:207:0x050c, B:209:0x0512, B:211:0x0524, B:213:0x052a, B:214:0x053d, B:216:0x0543, B:220:0x054b, B:222:0x0551, B:282:0x045f, B:283:0x0464), top: B:269:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0543 A[Catch: Exception -> 0x0462, TryCatch #12 {Exception -> 0x0462, blocks: (B:270:0x0422, B:272:0x0428, B:274:0x0435, B:276:0x0442, B:279:0x0450, B:281:0x045c, B:184:0x0486, B:186:0x048c, B:188:0x0498, B:191:0x04b6, B:193:0x04bc, B:195:0x04c8, B:198:0x04df, B:200:0x04e5, B:202:0x04f1, B:207:0x050c, B:209:0x0512, B:211:0x0524, B:213:0x052a, B:214:0x053d, B:216:0x0543, B:220:0x054b, B:222:0x0551, B:282:0x045f, B:283:0x0464), top: B:269:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x054b A[Catch: Exception -> 0x0462, TryCatch #12 {Exception -> 0x0462, blocks: (B:270:0x0422, B:272:0x0428, B:274:0x0435, B:276:0x0442, B:279:0x0450, B:281:0x045c, B:184:0x0486, B:186:0x048c, B:188:0x0498, B:191:0x04b6, B:193:0x04bc, B:195:0x04c8, B:198:0x04df, B:200:0x04e5, B:202:0x04f1, B:207:0x050c, B:209:0x0512, B:211:0x0524, B:213:0x052a, B:214:0x053d, B:216:0x0543, B:220:0x054b, B:222:0x0551, B:282:0x045f, B:283:0x0464), top: B:269:0x0422 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0590 A[Catch: Exception -> 0x05c7, TryCatch #10 {Exception -> 0x05c7, blocks: (B:230:0x058b, B:232:0x0590, B:233:0x0593, B:234:0x059b, B:235:0x059e, B:236:0x05c3, B:237:0x05c6, B:240:0x05a1, B:242:0x05a4, B:243:0x05ab), top: B:229:0x058b }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x059e A[Catch: Exception -> 0x05c7, TryCatch #10 {Exception -> 0x05c7, blocks: (B:230:0x058b, B:232:0x0590, B:233:0x0593, B:234:0x059b, B:235:0x059e, B:236:0x05c3, B:237:0x05c6, B:240:0x05a1, B:242:0x05a4, B:243:0x05ab), top: B:229:0x058b }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05a1 A[Catch: Exception -> 0x05c7, PHI: r24 r26
      0x05a1: PHI (r24v5 double) = (r24v1 double), (r24v4 double), (r24v1 double) binds: [B:234:0x059b, B:243:0x05ab, B:242:0x05a4] A[DONT_GENERATE, DONT_INLINE]
      0x05a1: PHI (r26v5 double) = (r26v1 double), (r26v1 double), (r26v4 double) binds: [B:234:0x059b, B:243:0x05ab, B:242:0x05a4] A[DONT_GENERATE, DONT_INLINE], TryCatch #10 {Exception -> 0x05c7, blocks: (B:230:0x058b, B:232:0x0590, B:233:0x0593, B:234:0x059b, B:235:0x059e, B:236:0x05c3, B:237:0x05c6, B:240:0x05a1, B:242:0x05a4, B:243:0x05ab), top: B:229:0x058b }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x05a4 A[Catch: Exception -> 0x05c7, TryCatch #10 {Exception -> 0x05c7, blocks: (B:230:0x058b, B:232:0x0590, B:233:0x0593, B:234:0x059b, B:235:0x059e, B:236:0x05c3, B:237:0x05c6, B:240:0x05a1, B:242:0x05a4, B:243:0x05ab), top: B:229:0x058b }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05ab A[Catch: Exception -> 0x05c7, TryCatch #10 {Exception -> 0x05c7, blocks: (B:230:0x058b, B:232:0x0590, B:233:0x0593, B:234:0x059b, B:235:0x059e, B:236:0x05c3, B:237:0x05c6, B:240:0x05a1, B:242:0x05a4, B:243:0x05ab), top: B:229:0x058b }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x036b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.util.CsvImportPreview parseTransactionsCsv(java.lang.String r54) {
        /*
            Method dump skipped, instructions count: 1680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.util.CsvManager.parseTransactionsCsv(java.lang.String):com.example.util.CsvImportPreview");
    }

    public final Pair<Uri, File> prepareShareCsvFile(Context context, String csvString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(csvString, "csvString");
        File file = new File(context.getCacheDir(), "exports");
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "TakaPulse_Transactions_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()) + ".csv");
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            FileOutputStream fileOutputStream2 = fileOutputStream;
            byte[] bytes = csvString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream2.write(bytes);
            fileOutputStream2.flush();
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, (Throwable) null);
            return new Pair<>(FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file2), file2);
        } finally {
        }
    }

    public final String readCsvFromUri(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            throw new IllegalStateException("Cannot open input stream for URI: " + uri);
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(openInputStream, Charsets.UTF_8));
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, (Throwable) null);
            return readText;
        } finally {
        }
    }

    public final boolean writeCsvToUri(Context context, Uri uri, String csvString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(csvString, "csvString");
        try {
            OutputStream openOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            if (openOutputStream != null) {
                OutputStream outputStream = openOutputStream;
                try {
                    OutputStream outputStream2 = outputStream;
                    byte[] bytes = csvString.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream2.write(bytes);
                    outputStream2.flush();
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(outputStream, (Throwable) null);
                } finally {
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
