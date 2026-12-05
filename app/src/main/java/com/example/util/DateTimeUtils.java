package com.example.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000*\u0004\u0005\b\u000b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0014J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0014J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0015J\u0006\u0010\u001b\u001a\u00020\u001cR\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/example/util/DateTimeUtils;", "", "<init>", "()V", "txDateTimeFormatter", "com/example/util/DateTimeUtils$txDateTimeFormatter$1", "Lcom/example/util/DateTimeUtils$txDateTimeFormatter$1;", "dateFormatter", "com/example/util/DateTimeUtils$dateFormatter$1", "Lcom/example/util/DateTimeUtils$dateFormatter$1;", "timeFormatter", "com/example/util/DateTimeUtils$timeFormatter$1", "Lcom/example/util/DateTimeUtils$timeFormatter$1;", "monthYearFormatter", "com/example/util/DateTimeUtils$monthYearFormatter$1", "Lcom/example/util/DateTimeUtils$monthYearFormatter$1;", "MAX_CACHE_SIZE", "", "txDateCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "formatTransactionDateTime", "timestamp", "formatDate", "formatTime", "getCurrentMonthYear", "clearCache", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class DateTimeUtils {
    private static final int MAX_CACHE_SIZE = 128;
    public static final DateTimeUtils INSTANCE = new DateTimeUtils();
    private static final DateTimeUtils$txDateTimeFormatter$1 txDateTimeFormatter = new ThreadLocal<SimpleDateFormat>() { // from class: com.example.util.DateTimeUtils$txDateTimeFormatter$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault());
        }
    };
    private static final DateTimeUtils$dateFormatter$1 dateFormatter = new ThreadLocal<SimpleDateFormat>() { // from class: com.example.util.DateTimeUtils$dateFormatter$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("dd MMM, yyyy", Locale.US);
        }
    };
    private static final DateTimeUtils$timeFormatter$1 timeFormatter = new ThreadLocal<SimpleDateFormat>() { // from class: com.example.util.DateTimeUtils$timeFormatter$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("hh:mm a", Locale.getDefault());
        }
    };
    private static final DateTimeUtils$monthYearFormatter$1 monthYearFormatter = new ThreadLocal<SimpleDateFormat>() { // from class: com.example.util.DateTimeUtils$monthYearFormatter$1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy-MM", Locale.US);
        }
    };
    private static final ConcurrentHashMap<Long, String> txDateCache = new ConcurrentHashMap<>(128);
    public static final int $stable = 8;

    private DateTimeUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final String formatTransactionDateTime$lambda$0(Long l) {
        String format;
        Intrinsics.checkNotNullParameter(l, "ts");
        if (txDateCache.size() > 128) {
            txDateCache.clear();
        }
        SimpleDateFormat simpleDateFormat = txDateTimeFormatter.get();
        return (simpleDateFormat == null || (format = simpleDateFormat.format(new Date(l.longValue()))) == null) ? new Date(l.longValue()).toString() : format;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final String formatTransactionDateTime$lambda$1(Function1 function1, Object obj) {
        return (String) function1.invoke(obj);
    }

    public final void clearCache() {
        txDateCache.clear();
    }

    public final String formatDate(long timestamp) {
        String format;
        SimpleDateFormat simpleDateFormat = dateFormatter.get();
        if (simpleDateFormat != null && (format = simpleDateFormat.format(new Date(timestamp))) != null) {
            return format;
        }
        String date = new Date(timestamp).toString();
        Intrinsics.checkNotNullExpressionValue(date, "toString(...)");
        return date;
    }

    public final String formatTime(long timestamp) {
        String format;
        SimpleDateFormat simpleDateFormat = timeFormatter.get();
        if (simpleDateFormat != null && (format = simpleDateFormat.format(new Date(timestamp))) != null) {
            return format;
        }
        String date = new Date(timestamp).toString();
        Intrinsics.checkNotNullExpressionValue(date, "toString(...)");
        return date;
    }

    public final String formatTransactionDateTime(long timestamp) {
        ConcurrentHashMap<Long, String> concurrentHashMap = txDateCache;
        Long valueOf = Long.valueOf(timestamp);
        final Function1 function1 = new Function1() { // from class: com.example.util.DateTimeUtils$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return DateTimeUtils.formatTransactionDateTime$lambda$0((Long) obj);
            }
        };
        String computeIfAbsent = concurrentHashMap.computeIfAbsent(valueOf, new Function(function1) { // from class: com.example.util.DateTimeUtils$$ExternalSyntheticLambda1
            public final Function1 f$0;

            {
                this.f$0 = function1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return DateTimeUtils.formatTransactionDateTime$lambda$1(this.f$0, obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(computeIfAbsent, "computeIfAbsent(...)");
        return computeIfAbsent;
    }

    public final String getCurrentMonthYear() {
        String format;
        SimpleDateFormat simpleDateFormat = monthYearFormatter.get();
        return (simpleDateFormat == null || (format = simpleDateFormat.format(new Date())) == null) ? "2026-10" : format;
    }
}
