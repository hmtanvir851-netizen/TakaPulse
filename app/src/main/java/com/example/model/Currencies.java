package com.example.model;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/example/model/Currencies;", "", "<init>", "()V", "ALL", "", "Lcom/example/model/Currency;", "getALL", "()Ljava/util/List;", "DEFAULT", "getDEFAULT", "()Lcom/example/model/Currency;", "findByCode", "code", "", "format", "amount", "", "currency", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class Currencies {
    public static final Currencies INSTANCE = new Currencies();
    private static final List<Currency> ALL = CollectionsKt.listOf(new Currency[]{new Currency("BDT", "৳", "Bangladeshi Taka", "বাংলাদেশি টাকা", "🇧🇩"), new Currency("USD", "$", "US Dollar", "মার্কিন ডলার", "🇺🇸"), new Currency("SAR", "﷼", "Saudi Riyal", "সৌদি রিয়াল", "🇸🇦"), new Currency("AED", "د.إ", "UAE Dirham", "ইউএই দিরহাম", "🇦🇪"), new Currency("INR", "₹", "Indian Rupee", "ভারতীয় রুপি", "🇮🇳"), new Currency("EUR", "€", "Euro", "ইউরো", "🇪🇺"), new Currency("GBP", "£", "British Pound", "ব্রিটিশ পাউন্ড", "🇬🇧"), new Currency("MYR", "RM", "Malaysian Ringgit", "মালয়েশিয়ান রিঙ্গিত", "🇲🇾"), new Currency("QAR", "﷼", "Qatari Riyal", "কাতারি রিয়াল", "🇶🇦"), new Currency("KWD", "د.ك", "Kuwaiti Dinar", "কুয়েতি দিনার", "🇰🇼"), new Currency("OMR", "﷼", "Omani Rial", "ওমানি রিয়াল", "🇴🇲"), new Currency("BHD", "BD", "Bahraini Dinar", "বাহরাইনি দিনার", "🇧🇭"), new Currency("SGD", "S$", "Singapore Dollar", "সিঙ্গাপুর ডলার", "🇸🇬"), new Currency("CAD", "CA$", "Canadian Dollar", "কানাডিয়ান ডলার", "🇨🇦"), new Currency("AUD", "AU$", "Australian Dollar", "অস্ট্রেলিয়ান ডলার", "🇦🇺"), new Currency("JPY", "¥", "Japanese Yen", "জাপানি ইয়েন", "🇯🇵"), new Currency("CNY", "¥", "Chinese Yuan", "চীনা ইউয়ান", "🇨🇳"), new Currency("KRW", "₩", "South Korean Won", "দক্ষিণ কোরিয়ান ওন", "🇰🇷"), new Currency("TRY", "₺", "Turkish Lira", "তুর্কি লিরা", "🇹🇷"), new Currency("RUB", "₽", "Russian Ruble", "রুশ রুবল", "🇷🇺"), new Currency("IDR", "Rp", "Indonesian Rupiah", "ইন্দোনেশিয়ান রূপিয়া", "🇮🇩"), new Currency("PKR", "Rs", "Pakistani Rupee", "পাকিস্তানি রুপি", "🇵🇰"), new Currency("NPR", "रू", "Nepalese Rupee", "নেপালি রুপি", "🇳🇵"), new Currency("LKR", "Rs", "Sri Lankan Rupee", "শ্রীলঙ্কান রুপি", "🇱🇰"), new Currency("THB", "฿", "Thai Baht", "থাই বাট", "🇹🇭"), new Currency("VND", "₫", "Vietnamese Dong", "ভিয়েতনামী ডং", "🇻🇳"), new Currency("PHP", "₱", "Philippine Peso", "ফিলিপাইন পেসো", "🇵🇭"), new Currency("BRL", "R$", "Brazilian Real", "ব্রাজিলিয়ান রিয়েল", "🇧🇷"), new Currency("ZAR", "R", "South African Rand", "দক্ষিণ আফ্রিকান র্যান্ড", "🇿🇦"), new Currency("NGN", "₦", "Nigerian Naira", "নাইজেরিয়ান নায়রা", "🇳🇬"), new Currency("EGP", "E£", "Egyptian Pound", "মিশরীয় পাউন্ড", "🇪🇬"), new Currency("CHF", "CHF", "Swiss Franc", "সুইস ফ্রাঙ্ক", "🇨🇭")});
    private static final Currency DEFAULT = (Currency) CollectionsKt.first(ALL);
    public static final int $stable = 8;

    private Currencies() {
    }

    public final Currency findByCode(String code) {
        Object obj;
        Intrinsics.checkNotNullParameter(code, "code");
        Iterator<T> it = ALL.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (StringsKt.equals(((Currency) obj).getCode(), code, true)) {
                break;
            }
        }
        Currency currency = (Currency) obj;
        return currency == null ? DEFAULT : currency;
    }

    public final String format(double amount, Currency currency) {
        String format;
        Intrinsics.checkNotNullParameter(currency, "currency");
        if (amount % 1.0d == 0.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            format = String.format("%,.0f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            format = String.format("%,.2f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
        }
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        return currency.getSymbol() + " " + format;
    }

    public final List<Currency> getALL() {
        return ALL;
    }

    public final Currency getDEFAULT() {
        return DEFAULT;
    }
}
