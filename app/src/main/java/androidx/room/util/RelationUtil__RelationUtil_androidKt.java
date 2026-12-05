package androidx.room.util;

import androidx.collection.ArrayMap;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RelationUtil.android.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001at\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u00042\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006j\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0004`\u00072\u0006\u0010\b\u001a\u00020\t2.\u0010\n\u001a*\u0012 \u0012\u001e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\u0006j\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u0004`\u0007\u0012\u0004\u0012\u00020\u00010\u000bH\u0007\u001aT\u0010\f\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\u0004\b\u0001\u0010\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\r2\u0006\u0010\b\u001a\u00020\t2\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00040\r\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¨\u0006\u000e"}, d2 = {"recursiveFetchHashMap", "", "K", "", "V", "map", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "isRelationCollection", "", "fetchBlock", "Lkotlin/Function1;", "recursiveFetchArrayMap", "Landroidx/collection/ArrayMap;", "room-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = 48, xs = "androidx/room/util/RelationUtil")
/* loaded from: /tmp/apk_res/resources/classes10.dex */
final /* synthetic */ class RelationUtil__RelationUtil_androidKt {
    public static final <K, V> void recursiveFetchHashMap(HashMap<K, V> hashMap, boolean isRelationCollection, Function1<? super HashMap<K, V>, Unit> function1) {
        Intrinsics.checkNotNullParameter(hashMap, "map");
        Intrinsics.checkNotNullParameter(function1, "fetchBlock");
        HashMap tmpMap = new HashMap(999);
        int count = 0;
        for (K k : hashMap.keySet()) {
            Intrinsics.checkNotNullExpressionValue(k, "next(...)");
            if (isRelationCollection) {
                tmpMap.put(k, hashMap.get(k));
            } else {
                tmpMap.put(k, null);
            }
            count++;
            if (count == 999) {
                function1.invoke(tmpMap);
                if (!isRelationCollection) {
                    hashMap.putAll(tmpMap);
                }
                tmpMap.clear();
                count = 0;
            }
        }
        if (count > 0) {
            function1.invoke(tmpMap);
            if (!isRelationCollection) {
                hashMap.putAll(tmpMap);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> void recursiveFetchArrayMap(ArrayMap<K, V> arrayMap, boolean isRelationCollection, Function1<? super ArrayMap<K, V>, Unit> function1) {
        Intrinsics.checkNotNullParameter(arrayMap, "map");
        Intrinsics.checkNotNullParameter(function1, "fetchBlock");
        Map arrayMap2 = new ArrayMap(999);
        int count = 0;
        int mapIndex = 0;
        int limit = arrayMap.size();
        while (mapIndex < limit) {
            if (isRelationCollection) {
                arrayMap2.put(arrayMap.keyAt(mapIndex), arrayMap.valueAt(mapIndex));
            } else {
                arrayMap2.put(arrayMap.keyAt(mapIndex), null);
            }
            mapIndex++;
            count++;
            if (count == 999) {
                function1.invoke(arrayMap2);
                if (!isRelationCollection) {
                    arrayMap.putAll(arrayMap2);
                }
                arrayMap2.clear();
                count = 0;
            }
        }
        if (count > 0) {
            function1.invoke(arrayMap2);
            if (!isRelationCollection) {
                arrayMap.putAll(arrayMap2);
            }
        }
    }
}
