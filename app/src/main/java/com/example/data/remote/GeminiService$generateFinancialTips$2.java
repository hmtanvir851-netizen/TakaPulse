package com.example.data.remote;

import android.util.Log;
import com.example.BuildConfig;
import com.example.model.FinancialTip;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: GeminiService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/example/model/FinancialTip;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.remote.GeminiService$generateFinancialTips$2", f = "GeminiService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes7.dex */
final class GeminiService$generateFinancialTips$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends FinancialTip>>, Object> {
    final /* synthetic */ String $budgetsSummary;
    final /* synthetic */ String $currencySymbol;
    final /* synthetic */ String $languageCode;
    final /* synthetic */ double $monthlyExpense;
    final /* synthetic */ double $monthlyIncome;
    final /* synthetic */ List<Pair<String, Double>> $topCategories;
    int label;
    final /* synthetic */ GeminiService this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiService$generateFinancialTips$2(String str, double d, double d2, List<Pair<String, Double>> list, String str2, String str3, GeminiService geminiService, Continuation<? super GeminiService$generateFinancialTips$2> continuation) {
        super(2, continuation);
        this.$currencySymbol = str;
        this.$monthlyIncome = d;
        this.$monthlyExpense = d2;
        this.$topCategories = list;
        this.$budgetsSummary = str2;
        this.$languageCode = str3;
        this.this$0 = geminiService;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeminiService$generateFinancialTips$2(this.$currencySymbol, this.$monthlyIncome, this.$monthlyExpense, this.$topCategories, this.$budgetsSummary, this.$languageCode, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<FinancialTip>> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Object invokeSuspend(Object $result) {
        List fallbackTips;
        MediaType mediaType;
        OkHttpClient okHttpClient;
        String body;
        String text;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!StringsKt.isBlank(BuildConfig.GEMINI_API_KEY) && !Intrinsics.areEqual(BuildConfig.GEMINI_API_KEY, "MY_GEMINI_API_KEY")) {
                    try {
                        String str = this.$currencySymbol;
                        double d = this.$monthlyIncome;
                        String str2 = this.$currencySymbol;
                        double d2 = this.$monthlyExpense;
                        List<Pair<String, Double>> list = this.$topCategories;
                        final String str3 = this.$currencySymbol;
                        String str4 = "";
                        String str5 = "optString(...)";
                        String prompt = StringsKt.trimIndent("\n                    You are a personalized AI Financial Coach in TakaPulse.\n                    Analyze this user's monthly finance snapshot:\n                    - Monthly Income: " + str + " " + d + "\n                    - Monthly Expense: " + str2 + " " + d2 + "\n                    - Top Spending Categories: " + CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.example.data.remote.GeminiService$generateFinancialTips$2$$ExternalSyntheticLambda0
                            public final Object invoke(Object obj) {
                                return GeminiService$generateFinancialTips$2.invokeSuspend$lambda$0(str3, (Pair) obj);
                            }
                        }, 31, (Object) null) + "\n                    - Budgets Status: " + this.$budgetsSummary + "\n                    - Output Language: " + (Intrinsics.areEqual(this.$languageCode, "bn") ? "Bangla" : "English") + "\n\n                    Provide 3 to 4 highly actionable, personalized money-saving and budgeting tips.\n                    Return strictly a JSON array of objects:\n                    [\n                      {\n                        \"title\": \"short catchy tip headline\",\n                        \"description\": \"actionable advice explaining how they can save money this month\",\n                        \"category\": \"Food / Shopping / Bills / Savings / etc.\",\n                        \"savingsPotential\": \"e.g. ৳১,৫০০ বা 10-15%\"\n                      }\n                    ]\n                ");
                        JSONObject jSONObject = new JSONObject();
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject2 = new JSONObject();
                        JSONArray jSONArray2 = new JSONArray();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("text", prompt);
                        jSONArray2.put(jSONObject3);
                        Unit unit = Unit.INSTANCE;
                        jSONObject2.put("parts", jSONArray2);
                        jSONArray.put(jSONObject2);
                        jSONObject.put("contents", jSONArray);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("temperature", 0.4d);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("responseMimeType", "application/json");
                        jSONObject4.put("responseFormat", jSONObject5);
                        jSONObject.put("generationConfig", jSONObject4);
                        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key=" + BuildConfig.GEMINI_API_KEY;
                        Request.Builder url2 = new Request.Builder().url(url);
                        RequestBody.Companion companion = RequestBody.Companion;
                        String jSONObject6 = jSONObject.toString();
                        Intrinsics.checkNotNullExpressionValue(jSONObject6, "toString(...)");
                        mediaType = this.this$0.jsonMediaType;
                        Request request = url2.post(companion.create(jSONObject6, mediaType)).build();
                        okHttpClient = this.this$0.client;
                        Response response = okHttpClient.newCall(request).execute();
                        if (response.isSuccessful()) {
                            ResponseBody body2 = response.body();
                            if (body2 == null || (body = body2.string()) == null) {
                                body = str4;
                            }
                            JSONObject rootJson = new JSONObject(body);
                            JSONArray candidates = rootJson.optJSONArray("candidates");
                            if (candidates == null || (optJSONObject = candidates.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("content")) == null || (optJSONArray = optJSONObject2.optJSONArray("parts")) == null || (optJSONObject3 = optJSONArray.optJSONObject(0)) == null) {
                                text = null;
                            } else {
                                text = optJSONObject3.optString("text");
                            }
                            String str6 = text;
                            if (!(str6 == null || StringsKt.isBlank(str6))) {
                                JSONArray array = new JSONArray(StringsKt.trim(text).toString());
                                List tipsList = new ArrayList();
                                int i = 0;
                                int length = array.length();
                                while (i < length) {
                                    JSONObject obj = array.getJSONObject(i);
                                    String prompt2 = prompt;
                                    String text2 = text;
                                    String optString = obj.optString("title", "Smart Tip");
                                    String str7 = str5;
                                    Intrinsics.checkNotNullExpressionValue(optString, str7);
                                    JSONArray array2 = array;
                                    String url3 = url;
                                    String url4 = str4;
                                    String optString2 = obj.optString("description", url4);
                                    Intrinsics.checkNotNullExpressionValue(optString2, str7);
                                    Request request2 = request;
                                    Response response2 = response;
                                    String optString3 = obj.optString("category", "General");
                                    Intrinsics.checkNotNullExpressionValue(optString3, str7);
                                    String optString4 = obj.optString("savingsPotential", url4);
                                    Intrinsics.checkNotNullExpressionValue(optString4, str7);
                                    tipsList.add(new FinancialTip(optString, optString2, optString3, optString4));
                                    i++;
                                    request = request2;
                                    array = array2;
                                    prompt = prompt2;
                                    response = response2;
                                    str5 = str7;
                                    str4 = url4;
                                    text = text2;
                                    url = url3;
                                }
                                if (!tipsList.isEmpty()) {
                                    return tipsList;
                                }
                            }
                        }
                    } catch (Exception e) {
                        Boxing.boxInt(Log.e("GeminiService", "Error generating tips: " + e.getMessage(), e));
                    }
                }
                fallbackTips = this.this$0.getFallbackTips(this.$monthlyIncome, this.$monthlyExpense, this.$topCategories, this.$currencySymbol, this.$languageCode);
                return fallbackTips;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final CharSequence invokeSuspend$lambda$0(String $currencySymbol, Pair it) {
        return it.getFirst() + ": " + $currencySymbol + " " + it.getSecond();
    }
}
