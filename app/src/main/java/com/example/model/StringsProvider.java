package com.example.model;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/example/model/StringsProvider;", "", "<init>", "()V", "get", "", "key", "langCode", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class StringsProvider {
    public static final int $stable = 0;
    public static final StringsProvider INSTANCE = new StringsProvider();

    private StringsProvider() {
    }

    public final String get(String key, String langCode) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(langCode, "langCode");
        boolean areEqual = Intrinsics.areEqual(langCode, "bn");
        switch (key.hashCode()) {
            case -2104817901:
                return !key.equals("no_transactions") ? key : areEqual ? "কোনো লেনদেন পাওয়া যায়নি" : "No transactions yet";
            case -2014106306:
                return !key.equals("onboarding_welcome") ? key : areEqual ? "TakaPulse এ স্বাগতম!" : "Welcome to TakaPulse!";
            case -1964990948:
                return !key.equals("onboarding_sub") ? key : areEqual ? "আপনার ব্যক্তিগত এআই চালিত মানি ম্যানেজার ও খরচ ট্র্যাকার" : "Your AI-powered personal money manager & expense tracker";
            case -1820671848:
                return !key.equals("get_started") ? key : areEqual ? "শুরু করুন" : "Get Started";
            case -1693017210:
                return !key.equals("analytics") ? key : areEqual ? "অ্যানালিটিক্স" : "Analytics";
            case -1613589672:
                return !key.equals("language") ? key : areEqual ? "ভাষা" : "Language";
            case -1548283250:
                return !key.equals("tagline") ? key : areEqual ? "স্মার্ট এআই মানি ম্যানেজার" : "Smart AI Money Manager";
            case -1525028117:
                return !key.equals("ai_prompt_hint") ? key : areEqual ? "বলুন বা লিখুন: \"আজকে ৫০০ টাকার গ্রোসারি কিনলাম বিকাশ থেকে\"" : "Speak or type: \"Bought $50 groceries using bKash\"";
            case -1413853096:
                return !key.equals("amount") ? key : areEqual ? "পরিমাণ" : "Amount";
            case -1392308383:
                return !key.equals("ai_parsed_title") ? key : areEqual ? "স্মার্ট এন্ট্রি প্রিভিউ" : "Smart Entry Preview";
            case -1378177211:
                return !key.equals("budget") ? key : areEqual ? "বাজেট" : "Budget";
            case -1367724422:
                return !key.equals("cancel") ? key : areEqual ? "বাতিল" : "Cancel";
            case -1349596172:
                return !key.equals("budget_spent") ? key : areEqual ? "খরচ হয়েছে" : "Spent";
            case -1335458389:
                return !key.equals("delete") ? key : areEqual ? "মুছে ফেলুন" : "Delete";
            case -1309357992:
                return !key.equals("expense") ? key : areEqual ? "ব্যয়" : "Expense";
            case -1308754280:
                return !key.equals("from_account") ? key : areEqual ? "যে অ্যাকাউন্ট থেকে" : "From Account";
            case -1184259671:
                return !key.equals("income") ? key : areEqual ? "আয়" : "Income";
            case -1177318867:
                return !key.equals("account") ? key : areEqual ? "অ্যাকাউন্ট" : "Account";
            case -1079036020:
                return !key.equals("debt_tracker") ? key : areEqual ? "দেনা-পাওনা খাতা" : "Debt & Loan Khata";
            case -1029010926:
                return !key.equals("ai_insights") ? key : areEqual ? "মাসিক সঞ্চয় ও খরচ কমানোর টিপস" : "Personalized Savings Tips";
            case -939164385:
                return !key.equals("to_receive") ? key : areEqual ? "পাওনা (I Lent)" : "To Receive (Lent)";
            case -906336856:
                return !key.equals("search") ? key : areEqual ? "অনুসন্ধান করুন..." : "Search...";
            case -905768629:
                return !key.equals("settle") ? key : areEqual ? "পরিশোধ" : "Settle";
            case -868534044:
                return !key.equals("to_pay") ? key : areEqual ? "দেনা (I Borrowed)" : "To Pay (Borrowed)";
            case -863911872:
                return !key.equals("add_transaction") ? key : areEqual ? "নতুন লেনদেন" : "Add Transaction";
            case -857687122:
                return !key.equals("enter_pin") ? key : areEqual ? "পিন লিখুন" : "Enter PIN";
            case -510996598:
                return !key.equals("ai_processing") ? key : areEqual ? "এআই তথ্য বিশ্লেষণ করছে..." : "AI is analyzing...";
            case -434863723:
                return !key.equals("pin_lock") ? key : areEqual ? "৪-ডিজিট পিন লক" : "4-Digit PIN Lock";
            case -198384225:
                return !key.equals("this_month") ? key : areEqual ? "চলতি মাস" : "This Month";
            case -129383044:
                return !key.equals("budget_remaining") ? key : areEqual ? "অবশিষ্ট আছে" : "Remaining";
            case -124295289:
                return !key.equals("ai_assistant") ? key : areEqual ? "এআই অ্যাসিস্ট্যান্ট" : "AI Assistant";
            case 96673:
                return !key.equals("all") ? key : areEqual ? "সকল" : "All";
            case 3076014:
                return !key.equals("date") ? key : areEqual ? "তারিখ" : HttpHeaders.DATE;
            case 3387378:
                return !key.equals("note") ? key : areEqual ? "নোট (ঐচ্ছিক)" : "Note (Optional)";
            case 3522941:
                return !key.equals("save") ? key : areEqual ? "সংরক্ষণ করুন" : "Save";
            case 50511102:
                return !key.equals("category") ? key : areEqual ? "ক্যাটাগরি" : "Category";
            case 110371416:
                return !key.equals("title") ? key : areEqual ? "বিবরণ / শিরোনাম" : "Title / Description";
            case 226179534:
                return !key.equals("budgets") ? key : areEqual ? "বাজেট ও অ্যালার্ট" : "Budgets & Alerts";
            case 344731298:
                return !key.equals("confirm_add") ? key : areEqual ? "নিশ্চিত করুন ও যোগ করুন" : "Confirm & Add";
            case 575402001:
                return !key.equals("currency") ? key : areEqual ? "মুদ্রা / কারেন্সি" : "Currency";
            case 949122880:
                return !key.equals("security") ? key : areEqual ? "সিকিউরিটি ও পিন লক" : "Security & PIN Lock";
            case 1013063605:
                return !key.equals("budget_warning_80") ? key : areEqual ? "সতর্কতা! বাজেটের ৮০% খরচ হয়ে গেছে" : "Warning! 80% of budget reached";
            case 1066080441:
                return !key.equals("recent_transactions") ? key : areEqual ? "সাম্প্রতিক লেনদেন" : "Recent Transactions";
            case 1096193129:
                return !key.equals("to_account") ? key : areEqual ? "যে অ্যাকাউন্টে" : "To Account";
            case 1118841754:
                return !key.equals("wallets") ? key : areEqual ? "অ্যাকাউন্ট ও ওয়ালেট" : "Accounts & Wallets";
            case 1167648233:
                return !key.equals("app_name") ? key : areEqual ? "টাকা পালস" : "TakaPulse";
            case 1196165383:
                return !key.equals("view_all") ? key : areEqual ? "সব দেখুন" : "View All";
            case 1209889215:
                return !key.equals("budget_exceeded_100") ? key : areEqual ? "সতর্কবার্তা! বাজেটের সীমা ছাড়িয়ে গেছে" : "Alert! Budget limit exceeded";
            case 1280882667:
                return !key.equals("transfer") ? key : areEqual ? "ট্রান্সফার" : "Transfer";
            case 1434631203:
                return !key.equals("settings") ? key : areEqual ? "সেটিংস" : "Settings";
            case 1522128228:
                return !key.equals("ai_listening") ? key : areEqual ? "শুনছি... কথা বলুন" : "Listening... Please speak";
            case 1558549715:
                return !key.equals("setup_pin") ? key : areEqual ? "নতুন ৪-ডিজিট পিন সেট করুন" : "Set New 4-Digit PIN";
            case 1723011243:
                return !key.equals("biometric_unlock") ? key : areEqual ? "বায়োমেট্রিক / ফিঙ্গারপ্রিন্ট" : "Biometric / Fingerprint";
            case 1744115650:
                return !key.equals("generate_tips") ? key : areEqual ? "এআই টিপস তৈরি করুন" : "Generate AI Advice";
            case 1928444697:
                return !key.equals("due_date") ? key : areEqual ? "পরিশোধের তারিখ" : "Due Date";
            case 1980853473:
                return !key.equals("total_balance") ? key : areEqual ? "মোট ব্যালেন্স" : "Total Balance";
            case 1985943673:
                return !key.equals("settled") ? key : areEqual ? "পরিশোধিত" : "Settled";
            default:
                return key;
        }
    }
}
