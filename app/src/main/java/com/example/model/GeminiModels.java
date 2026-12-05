package com.example.model;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/example/model/GeminiModels;", "", "<init>", "()V", "ALL", "", "Lcom/example/model/GeminiModelOption;", "getALL", "()Ljava/util/List;", "DEFAULT", "getDEFAULT", "()Lcom/example/model/GeminiModelOption;", "findByModelId", "modelId", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class GeminiModels {
    public static final GeminiModels INSTANCE = new GeminiModels();
    private static final List<GeminiModelOption> ALL = CollectionsKt.listOf(new GeminiModelOption[]{new GeminiModelOption("models/gemini-2.5-flash", "Gemini 3.8 Flash", "Balanced, versatile & high quality (Default)", "ভারসাম্যপূর্ণ ও উচ্চমানের বিশ্লেষণ (ডিফল্ট)", "Balanced"), new GeminiModelOption("models/gemini-1.5-flash", "Gemini 3.5 Flash", "General budgeting, daily advice & summaries", "দৈনন্দিন সাধারণ বাজেট ও আর্থিক পরামর্শ", "General"), new GeminiModelOption("models/gemini-2.5-pro", "Gemini 3.1 Pro", "Complex tasks, deep reasoning & strategy", "জটিল পরিকল্পনা ও গভীর আর্থিক বিশ্লেষণ", "Complex Pro"), new GeminiModelOption("models/gemini-2.0-flash", "Gemini 3.1 Flash-Lite", "Ultra-fast response for quick questions & math", "দ্রুততম রেসপন্স ও চটজলদি প্রশ্নোত্তর", "Fast")});
    private static final GeminiModelOption DEFAULT = ALL.get(0);
    public static final int $stable = 8;

    private GeminiModels() {
    }

    public final GeminiModelOption findByModelId(String modelId) {
        Object obj;
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        Iterator<T> it = ALL.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            GeminiModelOption geminiModelOption = (GeminiModelOption) obj;
            if (Intrinsics.areEqual(geminiModelOption.getModelId(), modelId) || Intrinsics.areEqual(StringsKt.removePrefix(geminiModelOption.getModelId(), "models/"), StringsKt.removePrefix(modelId, "models/"))) {
                break;
            }
        }
        GeminiModelOption geminiModelOption2 = (GeminiModelOption) obj;
        return geminiModelOption2 == null ? DEFAULT : geminiModelOption2;
    }

    public final List<GeminiModelOption> getALL() {
        return ALL;
    }

    public final GeminiModelOption getDEFAULT() {
        return DEFAULT;
    }
}
