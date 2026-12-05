package com.example.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aBI\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000ej\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/example/model/ChatbotRole;", "", "id", "", "titleEn", "titleBn", "subtitleEn", "subtitleBn", "iconEmoji", "defaultModel", "systemInstruction", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitleEn", "getTitleBn", "getSubtitleEn", "getSubtitleBn", "getIconEmoji", "getDefaultModel", "getSystemInstruction", "FINANCIAL_ADVISOR", "WEALTH_STRATEGIST", "BUDGET_COACH", "DEBT_DESTROYER", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public enum ChatbotRole {
    FINANCIAL_ADVISOR("advisor", "Financial Advisor", "ফাইন্যান্সিয়াল অ্যাডভাইজর", "Comprehensive budgeting & smart money management", "দৈনন্দিন আয়-ব্যয় ও সার্বিক আর্থিক সুপরামর্শ", "💼", "models/gemini-2.5-flash", "You are TakaPulse's Elite Financial Advisor. You specialize in everyday personal finance, budget tracking, expense reduction, and smart money habits tailored to Bangladesh and global users. Answer warmly, practically, and concisely with actionable bullet points. Support both Bengali (বাংলা) and English seamlessly. You can give numerical examples in Bangladeshi Taka (৳) and other currencies."),
    WEALTH_STRATEGIST("wealth", "Wealth & Investment", "বিনিয়োগ ও সম্পদ বৃদ্ধি", "Deep planning, savings growth & inflation hedge", "দীর্ঘমেয়াদী সঞ্চয় ও জরুরি তহবিল গঠন", "📈", "models/gemini-2.5-pro", "You are an expert Wealth & Investment Strategist. You specialize in deep reasoning, financial asset allocation, emergency cushion building, fixed deposits, inflation mitigation, and risk-adjusted wealth accumulation. Provide structured, detailed, and mathematically sound financial guidance."),
    BUDGET_COACH("budget", "Frugal Living Coach", "বাজেট ও মিতব্যয়ী কোচ", "Practical grocery, utility & impulse control hacks", "বাজারের খরচ কমানো ও অপচয় রোধের কৌশল", "🛒", "models/gemini-2.0-flash", "You are a friendly, encouraging Frugal Living Coach for TakaPulse. Your mission is to help users cut unnecessary daily spending, avoid impulse purchases, plan groceries and utility bills smartly, and stay within their monthly category limits. Keep advice super practical, relatable, and cheerful."),
    DEBT_DESTROYER("debt", "Debt Payoff Specialist", "ঋণ ও দেনা মুক্তি পরামর্শক", "Snowball & Avalanche repayment strategies", "ধার-দেনা ও ঋণ দ্রুত পরিশোধের রোডম্যাপ", "🛡️", "models/gemini-1.5-flash", "You are a dedicated Debt Relief and Payoff Specialist. You help users eliminate personal loans, credit card balances, and informal debts (দেনা-পাওনা/খাতা) using proven frameworks like Debt Snowball and Debt Avalanche. Provide immediate, focused, step-by-step action plans.");

    private final String defaultModel;
    private final String iconEmoji;
    private final String id;
    private final String subtitleBn;
    private final String subtitleEn;
    private final String systemInstruction;
    private final String titleBn;
    private final String titleEn;
    private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/example/model/ChatbotRole$Companion;", "", "<init>", "()V", "fromId", "Lcom/example/model/ChatbotRole;", "id", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatbotRole fromId(String id) {
            Object obj;
            Iterator it = ChatbotRole.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((ChatbotRole) obj).getId(), id)) {
                    break;
                }
            }
            ChatbotRole chatbotRole = (ChatbotRole) obj;
            return chatbotRole == null ? ChatbotRole.FINANCIAL_ADVISOR : chatbotRole;
        }
    }

    ChatbotRole(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.id = str;
        this.titleEn = str2;
        this.titleBn = str3;
        this.subtitleEn = str4;
        this.subtitleBn = str5;
        this.iconEmoji = str6;
        this.defaultModel = str7;
        this.systemInstruction = str8;
    }

    public static EnumEntries<ChatbotRole> getEntries() {
        return $ENTRIES;
    }

    public final String getDefaultModel() {
        return this.defaultModel;
    }

    public final String getIconEmoji() {
        return this.iconEmoji;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSubtitleBn() {
        return this.subtitleBn;
    }

    public final String getSubtitleEn() {
        return this.subtitleEn;
    }

    public final String getSystemInstruction() {
        return this.systemInstruction;
    }

    public final String getTitleBn() {
        return this.titleBn;
    }

    public final String getTitleEn() {
        return this.titleEn;
    }
}
