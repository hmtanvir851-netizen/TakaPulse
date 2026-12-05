package com.example.data.remote;

import android.graphics.Bitmap;
import com.example.BuildConfig;
import com.example.model.AiParsedTransaction;
import com.example.model.ChatMessage;
import com.example.model.ChatbotRole;
import com.example.model.FinancialTip;
import com.example.model.ReceiptScanResult;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;

/* compiled from: GeminiService.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u000f\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0010JV\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u00170\r2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u001bJ,\u0010\u001c\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0002JH\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0018\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u00170\r2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002J:\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0006\u0010\u0019\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\"JN\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,J8\u0010-\u001a\u00020\u000b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\r2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u000b2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u000bH\u0086@¢\u0006\u0002\u00104J\u0018\u00105\u001a\u00020\u000b2\u0006\u00106\u001a\u00020\u000b2\u0006\u00100\u001a\u000201H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/example/data/remote/GeminiService;", "", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "jsonMediaType", "Lokhttp3/MediaType;", "parseNaturalLanguageTransaction", "Lcom/example/model/AiParsedTransaction;", "input", "", "availableCategories", "", "availableAccounts", "currentCurrencySymbol", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateFinancialTips", "Lcom/example/model/FinancialTip;", "monthlyIncome", "", "monthlyExpense", "topCategories", "Lkotlin/Pair;", "budgetsSummary", "currencySymbol", "languageCode", "(DDLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fallbackParse", "getFallbackTips", "scanReceiptImage", "Lcom/example/model/ReceiptScanResult;", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateMonthlyAuditAdvice", "monthName", "income", "expense", "netSavings", "savingsRate", "", "isBangla", "", "(Ljava/lang/String;DDDILjava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateChatResponse", "conversation", "Lcom/example/model/ChatMessage;", "role", "Lcom/example/model/ChatbotRole;", "modelName", "financialContext", "(Ljava/util/List;Lcom/example/model/ChatbotRole;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateFallbackChatResponse", "userQuery", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes7.dex */
public final class GeminiService {
    public static final int $stable = 8;
    private final OkHttpClient client = new OkHttpClient.Builder().connectTimeout(60, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS).writeTimeout(60, TimeUnit.SECONDS).build();
    private final MediaType jsonMediaType = MediaType.Companion.get("application/json; charset=utf-8");

    /* compiled from: GeminiService.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes7.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatbotRole.values().length];
            try {
                iArr[ChatbotRole.FINANCIAL_ADVISOR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[ChatbotRole.WEALTH_STRATEGIST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[ChatbotRole.BUDGET_COACH.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[ChatbotRole.DEBT_DESTROYER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Object parseNaturalLanguageTransaction(String input, List<String> list, List<String> list2, String currentCurrencySymbol, Continuation<? super AiParsedTransaction> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GeminiService$parseNaturalLanguageTransaction$2(input, list, list2, this, null), continuation);
    }

    public final Object generateFinancialTips(double monthlyIncome, double monthlyExpense, List<Pair<String, Double>> list, String budgetsSummary, String currencySymbol, String languageCode, Continuation<? super List<FinancialTip>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GeminiService$generateFinancialTips$2(currencySymbol, monthlyIncome, monthlyExpense, list, budgetsSummary, languageCode, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:135:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0890  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0671 A[LOOP:2: B:165:0x0630->B:173:0x0671, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0676 A[EDGE_INSN: B:174:0x0676->B:175:0x0676 BREAK  A[LOOP:2: B:165:0x0630->B:173:0x0671], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06c5 A[LOOP:3: B:181:0x0684->B:189:0x06c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06ca A[EDGE_INSN: B:190:0x06ca->B:191:0x06ca BREAK  A[LOOP:3: B:181:0x0684->B:189:0x06c5], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0719 A[LOOP:4: B:197:0x06d8->B:205:0x0719, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x071e A[EDGE_INSN: B:206:0x071e->B:207:0x071e BREAK  A[LOOP:4: B:197:0x06d8->B:205:0x0719], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x076d A[LOOP:5: B:213:0x072c->B:221:0x076d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0772 A[EDGE_INSN: B:222:0x0772->B:223:0x0772 BREAK  A[LOOP:5: B:213:0x072c->B:221:0x076d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x07c3 A[LOOP:6: B:229:0x0782->B:237:0x07c3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x07c8 A[EDGE_INSN: B:238:0x07c8->B:239:0x07c8 BREAK  A[LOOP:6: B:229:0x0782->B:237:0x07c3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0817 A[LOOP:7: B:246:0x07d6->B:254:0x0817, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x081c A[EDGE_INSN: B:255:0x081c->B:256:0x081c BREAK  A[LOOP:7: B:246:0x07d6->B:254:0x0817], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0837  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0872 A[LOOP:8: B:262:0x0831->B:270:0x0872, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0877 A[EDGE_INSN: B:271:0x0877->B:272:0x0877 BREAK  A[LOOP:8: B:262:0x0831->B:270:0x0872], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0875 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x042a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03d3 A[LOOP:9: B:289:0x0397->B:297:0x03d3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03da A[EDGE_INSN: B:298:0x03da->B:299:0x03da BREAK  A[LOOP:9: B:289:0x0397->B:297:0x03d3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0380 A[LOOP:10: B:310:0x0344->B:318:0x0380, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0387 A[EDGE_INSN: B:319:0x0387->B:320:0x0387 BREAK  A[LOOP:10: B:310:0x0344->B:318:0x0380], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x032d A[LOOP:11: B:333:0x02f1->B:341:0x032d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0334 A[EDGE_INSN: B:342:0x0334->B:343:0x0334 BREAK  A[LOOP:11: B:333:0x02f1->B:341:0x032d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x02d9 A[LOOP:12: B:349:0x0298->B:357:0x02d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:358:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:368:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0427 A[LOOP:1: B:50:0x03eb->B:58:0x0427, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x042c A[EDGE_INSN: B:59:0x042c->B:60:0x042c BREAK  A[LOOP:1: B:50:0x03eb->B:58:0x0427], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0460  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.example.model.AiParsedTransaction fallbackParse(java.lang.String r36, java.util.List<java.lang.String> r37, java.util.List<java.lang.String> r38) {
        /*
            Method dump skipped, instructions count: 2327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.GeminiService.fallbackParse(java.lang.String, java.util.List, java.util.List):com.example.model.AiParsedTransaction");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FinancialTip> getFallbackTips(double monthlyIncome, double monthlyExpense, List<Pair<String, Double>> topCategories, String currencySymbol, String languageCode) {
        boolean isBn = Intrinsics.areEqual(languageCode, "bn");
        if (monthlyIncome > 0.0d) {
        }
        if (isBn) {
            return CollectionsKt.listOf(new FinancialTip[]{new FinancialTip("৫০/৩০/২০ বাজেটিং নীতি অনুসরণ করুন", "আপনার আয়ের ৫০% জরুরি প্রয়োজনে (খাবার, বিল), ৩০% শখে এবং অন্তত ২০% সঞ্চয় বা দেনা পরিশোধে বরাদ্দ রাখুন।", "Budgeting", "২০% সঞ্চয়"), new FinancialTip("মোবাইল ওয়ালেটে ক্যাশব্যাক ও অটো-ট্র্যাক", "বিকাশ, নগদ ও রকেট দিয়ে বিল দেওয়ার সময় ক্যাশব্যাক ও অফারগুলো কাজে লাগান এবং অপ্রয়োজনীয় ছোট ছোট খরচ নিয়ন্ত্রণ করুন।", "Digital Wallet", "৳৫০০ - ১,০০০"), new FinancialTip("খাবারের খরচ ও আউটডোর ডাইনিং অপ্টিমাইজ", "সাপ্তাহিক মিল প্ল্যানিং করুন এবং অপ্রয়োজনীয় ফুড ডেলিভারি কমিয়ে বাসায় রান্নার পরিমাণ বাড়ান।", "Food & Dining", "১৫% খরচ হ্রাস"), new FinancialTip("জরুরি ফান্ড তৈরি করুন", "হঠাৎ জরুরি চিকিৎসার জন্য অন্তত ৩-৬ মাসের জীবনযাত্রার খরচের সমপরিমাণ টাকা আলাদা সেভিংস অ্যাকাউন্টে রাখুন।", "Emergency Fund", "আর্থিক সুরক্ষা")});
        }
        return CollectionsKt.listOf(new FinancialTip[]{new FinancialTip("Follow the 50/30/20 Budgeting Rule", "Allocate 50% of your income to needs (groceries, bills), 30% to wants, and save at least 20% consistently.", "Budgeting", "20% Monthly Savings"), new FinancialTip("Optimize Food & Dining Delivery", "Pre-plan weekly grocery runs to minimize impulsive food delivery orders and dining out expenses.", "Dining", "$50 - $100 / mo"), new FinancialTip("Audit Recurring Subscriptions & Bills", "Review your utility and digital subscription bills regularly to eliminate unused premium services.", "Utilities", "10-15% reduction"), new FinancialTip("Build an Emergency Cushion", "Store at least 3 months of essential living expenses in a separate liquid bank account or wallet.", "Emergency Fund", "Financial Security")});
    }

    public final Object scanReceiptImage(Bitmap bitmap, List<String> list, List<String> list2, String currencySymbol, Continuation<? super ReceiptScanResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GeminiService$scanReceiptImage$2(bitmap, list, list2, currencySymbol, this, null), continuation);
    }

    public final Object generateMonthlyAuditAdvice(String monthName, double income, double expense, double netSavings, int savingsRate, String topCategories, String currencySymbol, boolean isBangla, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GeminiService$generateMonthlyAuditAdvice$2(monthName, currencySymbol, income, expense, netSavings, savingsRate, topCategories, isBangla, this, null), continuation);
    }

    public static /* synthetic */ Object generateChatResponse$default(GeminiService geminiService, List list, ChatbotRole chatbotRole, String str, String str2, Continuation continuation, int i, Object obj) {
        String str3;
        if ((i & 8) == 0) {
            str3 = str2;
        } else {
            str3 = null;
        }
        return geminiService.generateChatResponse(list, chatbotRole, str, str3, continuation);
    }

    public final Object generateChatResponse(List<ChatMessage> list, ChatbotRole role, String modelName, String financialContext, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new GeminiService$generateChatResponse$2(list, modelName, this, role, financialContext, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String generateFallbackChatResponse(String userQuery, ChatbotRole role) {
        boolean isBn;
        CharSequence charSequence;
        String q = userQuery.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(q, "toLowerCase(...)");
        String str = userQuery;
        int i = 0;
        while (true) {
            isBn = true;
            if (i < str.length()) {
                char charAt = str.charAt(i);
                if (((2432 > charAt || charAt >= 2560) ? (char) 0 : (char) 1) != 0) {
                    charSequence = 1;
                    break;
                }
                i++;
            } else {
                charSequence = null;
                break;
            }
        }
        if (charSequence == null && !StringsKt.contains$default(q, "taka", false, 2, (Object) null) && !StringsKt.contains$default(q, "tk", false, 2, (Object) null) && !StringsKt.contains$default(q, "kivabe", false, 2, (Object) null)) {
            isBn = false;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
            case BuildConfig.VERSION_CODE /* 1 */:
                if (isBn) {
                    if (StringsKt.contains$default(q, "সঞ্চয়", false, 2, (Object) null) || StringsKt.contains$default(q, "save", false, 2, (Object) null) || StringsKt.contains$default(q, "টাকা", false, 2, (Object) null)) {
                        return "💰 **স্মার্ট সঞ্চয়ের সেরা কৌশল:**\n\n১. **৫০/৩০/২০ নিয়ম:** আয়ের ৫০% মৌলিক প্রয়োজনে, ৩০% সাধারণ শখে এবং ২০% সঞ্চয়ে রাখুন।\n২. **বেতন পেলেই আগে সঞ্চয়:** খরচ করার পর যা বাকি থাকে তা নয়, বরং আয়ের সাথে সাথেই সঞ্চয়ের টাকা আলাদা একাউন্টে সরিয়ে রাখুন।\n৩. **বিকাশ/নগদ অটো-ট্র্যাকিং:** মোবাইল ওয়ালেটে ক্যাশ-ইন করার সাথে সাথেই বাজেট ঠিক করে রাখুন যেন অযথা ক্ষুদ্র খরচ না হয়।";
                    }
                    if (StringsKt.contains$default(q, "বিশ্লেষণ", false, 2, (Object) null) || StringsKt.contains$default(q, "খরচ", false, 2, (Object) null) || StringsKt.contains$default(q, "বাজেট", false, 2, (Object) null)) {
                        return "📊 **আপনার মাসিক আয়-ব্যয় পর্যালোচনা:**\n\n• আপনার নিয়মিত ব্যয়ের ৬০% এর বেশি যদি খাদ্য ও কেনাকাটায় যায়, তবে সেখানে ১০-১৫% ছাঁটাই করার দারুণ সুযোগ রয়েছে।\n• TakaPulse-এর 'বাজেট' সেকশনে নির্দিষ্ট ক্যাটাগরিতে সিলিং সেট করুন।\n• প্রতিদিন রাতের বেলায় ৫ মিনিটে সারাদিনের ক্যাশ ও ওয়ালেট খরচগুলো লিখে ফেলার অভ্যাস করুন।";
                    }
                    return "আমি আপনার **TakaPulse ফাইন্যান্সিয়াল অ্যাডভাইজর**! 💼\n\nআপনার আয়-ব্যয় নিয়ন্ত্রণ, বাজেট প্ল্যানিং, সেভিংস গোল পূরণ কিংবা যেকোনো আর্থিক সিদ্ধান্ত নিয়ে আমাকে প্রশ্ন করতে পারেন। আমি আপনাকে বাস্তবসম্মত ও কার্যকরী পরামর্শ দিতে প্রস্তুত।";
                }
                if (StringsKt.contains$default(q, "save", false, 2, (Object) null) || StringsKt.contains$default(q, "invest", false, 2, (Object) null) || StringsKt.contains$default(q, "budget", false, 2, (Object) null)) {
                    return "💰 **Top Practical Savings Rules:**\n\n1. **Pay Yourself First:** Automate moving at least 20% of your earnings to a dedicated savings or emergency bucket on payday.\n2. **The 48-Hour Rule:** Wait 48 hours before purchasing non-essential items to curb impulse spending.\n3. **Audit Recurring Costs:** Regularly review digital subscriptions, utility bills, and food deliveries.";
                }
                return "Hello! I am your **TakaPulse Financial Advisor** 💼.\n\nFeel free to ask me anything regarding your monthly cashflow, smart budget limits, expense reduction hacks, or emergency fund setup!";
            case 2:
                if (isBn) {
                    return "📈 **বিনিয়োগ ও সম্পদ বৃদ্ধির মূল দিকনির্দেশনা:**\n\n১. **জরুরি আপদকালীন তহবিল (Emergency Fund):** যেকোনো ঝুঁকিপূর্ণ বিনিয়োগের আগে অন্তত ৩ থেকে ৬ মাসের পারিবারিক খরচের টাকা নিরাপদ ব্যাংকে বা সঞ্চয়পত্রে রাখুন।\n২. **মুদ্রাস্ফীতি প্রতিরোধ:** শুধু অলস ক্যাশ না রেখে ডিপিএস (DPS), সরকারি সঞ্চয়পত্র বা বিশ্বস্ত মিউচুয়াল ফান্ডে সুপরিকল্পিতভাবে টাকা খাটান।\n৩. **চক্রবৃদ্ধি মুনাফা (Compound Interest):** অল্প বয়সে নিয়মিত অল্প টাকা জমালেও দীর্ঘমেয়াদে বিশাল অঙ্কের সম্পদ গড়ে ওঠে।";
                }
                return "📈 **Wealth & Investment Architecture:**\n\n1. **Emergency Reserve:** Maintain 3–6 months of essential living expenses in liquid, high-yield accounts before speculative investing.\n2. **Inflation Hedging:** Diversify across dividend index funds, term deposits, and real assets to preserve purchasing power.\n3. **Power of Compounding:** Consistent monthly additions outperform sporadic lump sums due to dollar-cost averaging.";
            case 3:
                if (isBn) {
                    return "🛒 **দৈনন্দিন খরচ কমানোর মিতব্যয়ী টিপস:**\n\n• **কাঁচাবাজারের প্ল্যানিং:** সপ্তাহে একবার তালিকা করে পাইকারি বা বড় বাজারে যান। প্রতিদিনের খুচরা বাজারে খরচ ২০% বেশি হয়।\n• **বাইরের খাবারের লাগাম:** বাইরের ফাস্টফুড বা রেস্তোরাঁ খরচে মাসে একটি নির্দিষ্ট বাজেট বেঁধে দিন।\n• **বিদ্যুৎ ও ইউটিলিটি বিল:** এসি ও গিজার পরিমিত ব্যবহার করে প্রতি মাসে অন্তত ৫০০-১০০০ টাকা সহজে বাঁচানো সম্ভব।";
                }
                return "🛒 **Frugal Living Hacks:**\n\n• **Meal Prepping:** Plan your weekly groceries in advance to avoid overpriced daily corner store trips.\n• **Cap Dining Out:** Set a strict monthly dining budget inside TakaPulse to prevent weekend spending leaks.\n• **Smart Utilities:** Unplug idle electronics and optimize air conditioning settings to reduce monthly bills.";
            case 4:
                if (isBn) {
                    return "🛡️ **দেনা ও ঋণ দ্রুত পরিশোধের কার্যকরী রোডম্যাপ:**\n\n১. **স্নোবল মেথড (Snowball Method):** আপনার সব দেনা ছোট থেকে বড় ক্রমানুসারে সাজান। সবচেয়ে ছোট ঋণটি অতিরিক্ত টাকা দিয়ে দ্রুত শোধ করুন—এতে দ্রুত আত্মবিশ্বাস বাড়বে!\n২. **নতুন ধার বন্ধ করুন:** পুরোনো দেনা পরিশোধ না হওয়া পর্যন্ত কোনো নতুন কিস্তি বা ঋণ নেওয়া থেকে বিরত থাকুন।\n৩. **TakaPulse দেনা-পাওনা খাতা:** কাদের থেকে টাকা পান তাদের সাথে নিয়মিত তাগাদা দিন যাতে সেই টাকা দিয়ে নিজের ঋণ শোধ করা সহজ হয়।";
                }
                return "🛡️ **Debt Freedom Roadmap:**\n\n1. **Debt Snowball Strategy:** List all debts from smallest to largest balance. Aggressively pay off the smallest one first for psychological momentum.\n2. **Freeze New Credit:** Cease taking on new loans or installment plans until existing debt burdens are cleared.\n3. **Track Every Repayment:** Keep records updated in TakaPulse's Debts module to see your net debt dwindle each month.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
