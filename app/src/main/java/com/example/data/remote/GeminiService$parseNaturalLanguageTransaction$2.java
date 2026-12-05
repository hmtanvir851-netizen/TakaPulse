package com.example.data.remote;

import android.util.Log;
import com.example.BuildConfig;
import com.example.model.AiParsedTransaction;
import com.example.model.TransactionType;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/example/model/AiParsedTransaction;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.example.data.remote.GeminiService$parseNaturalLanguageTransaction$2", f = "GeminiService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes7.dex */
final class GeminiService$parseNaturalLanguageTransaction$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super AiParsedTransaction>, Object> {
    final /* synthetic */ List<String> $availableAccounts;
    final /* synthetic */ List<String> $availableCategories;
    final /* synthetic */ String $input;
    int label;
    final /* synthetic */ GeminiService this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiService$parseNaturalLanguageTransaction$2(String str, List<String> list, List<String> list2, GeminiService geminiService, Continuation<? super GeminiService$parseNaturalLanguageTransaction$2> continuation) {
        super(2, continuation);
        this.$input = str;
        this.$availableCategories = list;
        this.$availableAccounts = list2;
        this.this$0 = geminiService;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeminiService$parseNaturalLanguageTransaction$2(this.$input, this.$availableCategories, this.$availableAccounts, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super AiParsedTransaction> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Object invokeSuspend(Object $result) {
        AiParsedTransaction fallbackParse;
        MediaType mediaType;
        OkHttpClient okHttpClient;
        String body;
        String text;
        TransactionType transType;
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
                        String prompt = StringsKt.trimIndent("\n                    You are an intelligent financial assistant for an expense manager app 'TakaPulse'.\n                    Extract transaction details from the user's natural language input (Bangla, Banglish, English, Hindi, Arabic, etc.).\n                    \n                    User input: \"" + this.$input + "\"\n                    \n                    Available Categories: " + CollectionsKt.joinToString$default(this.$availableCategories, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "\n                    Available Accounts: " + CollectionsKt.joinToString$default(this.$availableAccounts, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + "\n                    \n                    Return strictly a JSON object with:\n                    {\n                      \"amount\": double,\n                      \"type\": \"EXPENSE\" or \"INCOME\" or \"TRANSFER\",\n                      \"categoryName\": \"most matching category name from available categories or best fit\",\n                      \"accountName\": \"most matching account name from available accounts (e.g. bKash, Cash, Bank, Nagad, Rocket) or default Cash\",\n                      \"title\": \"short concise description of the expense/income in English or Bangla\",\n                      \"note\": \"optional additional details\"\n                    }\n                ");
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
                        jSONObject4.put("temperature", 0.1d);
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
                                body = "";
                            }
                            JSONObject rootJson = new JSONObject(body);
                            JSONArray candidates = rootJson.optJSONArray("candidates");
                            if (candidates == null || (optJSONObject = candidates.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("content")) == null || (optJSONArray = optJSONObject2.optJSONArray("parts")) == null || (optJSONObject3 = optJSONArray.optJSONObject(0)) == null) {
                                text = null;
                            } else {
                                text = optJSONObject3.optString("text");
                            }
                            String str = text;
                            if (!(str == null || StringsKt.isBlank(str))) {
                                JSONObject parsed = new JSONObject(StringsKt.trim(text).toString());
                                double amount = parsed.optDouble("amount", 0.0d);
                                String typeStr = parsed.optString("type", "EXPENSE");
                                String str2 = (String) CollectionsKt.firstOrNull(this.$availableCategories);
                                if (str2 == null) {
                                    str2 = "Groceries";
                                }
                                String cat = parsed.optString("categoryName", str2);
                                String str3 = (String) CollectionsKt.firstOrNull(this.$availableAccounts);
                                if (str3 == null) {
                                    str3 = "Cash (ক্যাশ)";
                                }
                                String acc = parsed.optString("accountName", str3);
                                String title = parsed.optString("title", StringsKt.take(this.$input, 30));
                                String note = parsed.optString("note", "");
                                Intrinsics.checkNotNull(typeStr);
                                String upperCase = typeStr.toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                if (Intrinsics.areEqual(upperCase, "INCOME")) {
                                    transType = TransactionType.INCOME;
                                } else {
                                    transType = Intrinsics.areEqual(upperCase, "TRANSFER") ? TransactionType.TRANSFER : TransactionType.EXPENSE;
                                }
                                Intrinsics.checkNotNull(cat);
                                Intrinsics.checkNotNull(acc);
                                Intrinsics.checkNotNull(title);
                                Intrinsics.checkNotNull(note);
                                return new AiParsedTransaction(amount, transType, cat, acc, title, note, this.$input);
                            }
                        }
                    } catch (Exception e) {
                        Boxing.boxInt(Log.e("GeminiService", "Error calling Gemini API: " + e.getMessage(), e));
                    }
                }
                fallbackParse = this.this$0.fallbackParse(this.$input, this.$availableCategories, this.$availableAccounts);
                return fallbackParse;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
