package com.example.data.remote;

import com.example.model.ChatMessage;
import com.example.model.ChatbotRole;
import java.util.List;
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
@DebugMetadata(c = "com.example.data.remote.GeminiService$generateChatResponse$2", f = "GeminiService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: /tmp/apk_res/resources/classes7.dex */
public final class GeminiService$generateChatResponse$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ List<ChatMessage> $conversation;
    final /* synthetic */ String $financialContext;
    final /* synthetic */ String $modelName;
    final /* synthetic */ ChatbotRole $role;
    int label;
    final /* synthetic */ GeminiService this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeminiService$generateChatResponse$2(List<ChatMessage> list, String str, GeminiService geminiService, ChatbotRole chatbotRole, String str2, Continuation<? super GeminiService$generateChatResponse$2> continuation) {
        super(2, continuation);
        this.$conversation = list;
        this.$modelName = str;
        this.this$0 = geminiService;
        this.$role = chatbotRole;
        this.$financialContext = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GeminiService$generateChatResponse$2(this.$conversation, this.$modelName, this.this$0, this.$role, this.$financialContext, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0 A[Catch: Exception -> 0x0098, TRY_LEAVE, TryCatch #0 {Exception -> 0x0098, blocks: (B:98:0x008f, B:30:0x00a0), top: B:97:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9 A[Catch: Exception -> 0x02b3, TRY_ENTER, TryCatch #1 {Exception -> 0x02b3, blocks: (B:25:0x0072, B:37:0x00a9, B:40:0x00b9, B:41:0x00cb), top: B:24:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0141 A[Catch: Exception -> 0x02b1, TryCatch #2 {Exception -> 0x02b1, blocks: (B:44:0x0115, B:45:0x013b, B:47:0x0141, B:54:0x0153, B:57:0x015e, B:61:0x01b9, B:63:0x0222, B:65:0x0228, B:67:0x0230, B:69:0x0242, B:71:0x024a, B:73:0x0253, B:75:0x025a, B:77:0x0262, B:78:0x0272, B:80:0x0279, B:85:0x0285, B:94:0x0292), top: B:43:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0222 A[Catch: Exception -> 0x02b1, TryCatch #2 {Exception -> 0x02b1, blocks: (B:44:0x0115, B:45:0x013b, B:47:0x0141, B:54:0x0153, B:57:0x015e, B:61:0x01b9, B:63:0x0222, B:65:0x0228, B:67:0x0230, B:69:0x0242, B:71:0x024a, B:73:0x0253, B:75:0x025a, B:77:0x0262, B:78:0x0272, B:80:0x0279, B:85:0x0285, B:94:0x0292), top: B:43:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0285 A[Catch: Exception -> 0x02b1, TryCatch #2 {Exception -> 0x02b1, blocks: (B:44:0x0115, B:45:0x013b, B:47:0x0141, B:54:0x0153, B:57:0x015e, B:61:0x01b9, B:63:0x0222, B:65:0x0228, B:67:0x0230, B:69:0x0242, B:71:0x024a, B:73:0x0253, B:75:0x025a, B:77:0x0262, B:78:0x0272, B:80:0x0279, B:85:0x0285, B:94:0x0292), top: B:43:0x0115 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0292 A[Catch: Exception -> 0x02b1, TRY_LEAVE, TryCatch #2 {Exception -> 0x02b1, blocks: (B:44:0x0115, B:45:0x013b, B:47:0x0141, B:54:0x0153, B:57:0x015e, B:61:0x01b9, B:63:0x0222, B:65:0x0228, B:67:0x0230, B:69:0x0242, B:71:0x024a, B:73:0x0253, B:75:0x025a, B:77:0x0262, B:78:0x0272, B:80:0x0279, B:85:0x0285, B:94:0x0292), top: B:43:0x0115 }] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v7, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.GeminiService$generateChatResponse$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
