package com.example.ui.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/example/ui/components/StatementPeriod;", "", "labelEn", "", "labelBn", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabelEn", "()Ljava/lang/String;", "getLabelBn", "THIS_MONTH", "LAST_MONTH", "LAST_30_DAYS", "LAST_90_DAYS", "THIS_YEAR", "ALL_TIME", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public enum StatementPeriod {
    THIS_MONTH("This Month", "চলতি মাস"),
    LAST_MONTH("Last Month", "গত মাস"),
    LAST_30_DAYS("Last 30 Days", "গত ৩০ দিন"),
    LAST_90_DAYS("Last 90 Days", "গত ৩ মাস"),
    THIS_YEAR("This Year", "চলতি বছর"),
    ALL_TIME("All Time", "সর্বকালের হিসাব");

    private final String labelBn;
    private final String labelEn;
    private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    StatementPeriod(String str, String str2) {
        this.labelEn = str;
        this.labelBn = str2;
    }

    public static EnumEntries<StatementPeriod> getEntries() {
        return $ENTRIES;
    }

    public final String getLabelBn() {
        return this.labelBn;
    }

    public final String getLabelEn() {
        return this.labelEn;
    }
}
