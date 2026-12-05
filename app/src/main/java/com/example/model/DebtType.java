package com.example.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/model/DebtType;", "", "<init>", "(Ljava/lang/String;I)V", "LENT_TO_RECEIVE", "BORROWED_TO_PAY", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public enum DebtType {
    LENT_TO_RECEIVE,
    BORROWED_TO_PAY;

    private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    public static EnumEntries<DebtType> getEntries() {
        return $ENTRIES;
    }
}
