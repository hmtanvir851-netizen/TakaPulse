package com.example.model;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/example/model/Languages;", "", "<init>", "()V", "ALL", "", "Lcom/example/model/AppLanguage;", "getALL", "()Ljava/util/List;", "DEFAULT", "getDEFAULT", "()Lcom/example/model/AppLanguage;", "findByCode", "code", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class Languages {
    public static final Languages INSTANCE = new Languages();
    private static final List<AppLanguage> ALL = CollectionsKt.listOf(new AppLanguage[]{new AppLanguage("bn", "Bangla", "বাংলা", "🇧🇩"), new AppLanguage("en", "English", "English", "🇺🇸"), new AppLanguage("ar", "Arabic", "العربية", "🇸🇦"), new AppLanguage("hi", "Hindi", "हिन्दी", "🇮🇳"), new AppLanguage("es", "Spanish", "Español", "🇪🇸"), new AppLanguage("fr", "French", "Français", "🇫🇷"), new AppLanguage("de", "German", "Deutsch", "🇩🇪"), new AppLanguage("zh", "Chinese", "中文", "🇨🇳"), new AppLanguage("ja", "Japanese", "日本語", "🇯🇵"), new AppLanguage("pt", "Portuguese", "Português", "🇧🇷"), new AppLanguage("ur", "Urdu", "اردو", "🇵🇰"), new AppLanguage("tr", "Turkish", "Türkçe", "🇹🇷"), new AppLanguage("ru", "Russian", "Русский", "🇷🇺"), new AppLanguage("id", "Indonesian", "Bahasa Indonesia", "🇮🇩"), new AppLanguage("it", "Italian", "Italiano", "🇮🇹")});
    private static final AppLanguage DEFAULT = (AppLanguage) CollectionsKt.first(ALL);
    public static final int $stable = 8;

    private Languages() {
    }

    public final AppLanguage findByCode(String code) {
        Object obj;
        Intrinsics.checkNotNullParameter(code, "code");
        Iterator<T> it = ALL.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.equals(((AppLanguage) obj).getCode(), code, true)) {
                break;
            }
        }
        AppLanguage appLanguage = (AppLanguage) obj;
        return appLanguage == null ? DEFAULT : appLanguage;
    }

    public final List<AppLanguage> getALL() {
        return ALL;
    }

    public final AppLanguage getDEFAULT() {
        return DEFAULT;
    }
}
