package com.example.util;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/example/util/CsvExportConfig;", "", "title", "", "dateRangeText", "currencyCode", "includeHeaderNotes", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getDateRangeText", "getCurrencyCode", "getIncludeHeaderNotes", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final /* data */ class CsvExportConfig {
    public static final int $stable = 0;
    private final String currencyCode;
    private final String dateRangeText;
    private final boolean includeHeaderNotes;
    private final String title;

    public CsvExportConfig() {
        this(null, null, null, false, 15, null);
    }

    public CsvExportConfig(String str, String str2, String str3, boolean z) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "dateRangeText");
        Intrinsics.checkNotNullParameter(str3, "currencyCode");
        this.title = str;
        this.dateRangeText = str2;
        this.currencyCode = str3;
        this.includeHeaderNotes = z;
    }

    public /* synthetic */ CsvExportConfig(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "TakaPulse_Transactions" : str, (i & 2) != 0 ? "All Time" : str2, (i & 4) != 0 ? "BDT" : str3, (i & 8) != 0 ? true : z);
    }

    public static /* synthetic */ CsvExportConfig copy$default(CsvExportConfig csvExportConfig, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = csvExportConfig.title;
        }
        if ((i & 2) != 0) {
            str2 = csvExportConfig.dateRangeText;
        }
        if ((i & 4) != 0) {
            str3 = csvExportConfig.currencyCode;
        }
        if ((i & 8) != 0) {
            z = csvExportConfig.includeHeaderNotes;
        }
        return csvExportConfig.copy(str, str2, str3, z);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDateRangeText() {
        return this.dateRangeText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIncludeHeaderNotes() {
        return this.includeHeaderNotes;
    }

    public final CsvExportConfig copy(String title, String dateRangeText, String currencyCode, boolean includeHeaderNotes) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(dateRangeText, "dateRangeText");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        return new CsvExportConfig(title, dateRangeText, currencyCode, includeHeaderNotes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CsvExportConfig)) {
            return false;
        }
        CsvExportConfig csvExportConfig = (CsvExportConfig) other;
        return Intrinsics.areEqual(this.title, csvExportConfig.title) && Intrinsics.areEqual(this.dateRangeText, csvExportConfig.dateRangeText) && Intrinsics.areEqual(this.currencyCode, csvExportConfig.currencyCode) && this.includeHeaderNotes == csvExportConfig.includeHeaderNotes;
    }

    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    public final String getDateRangeText() {
        return this.dateRangeText;
    }

    public final boolean getIncludeHeaderNotes() {
        return this.includeHeaderNotes;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.dateRangeText.hashCode()) * 31) + this.currencyCode.hashCode()) * 31) + Boolean.hashCode(this.includeHeaderNotes);
    }

    public String toString() {
        return "CsvExportConfig(title=" + this.title + ", dateRangeText=" + this.dateRangeText + ", currencyCode=" + this.currencyCode + ", includeHeaderNotes=" + this.includeHeaderNotes + ")";
    }
}
