package com.example.data.local;

import android.content.Context;
import android.content.SharedPreferences;
import com.example.model.Currencies;
import com.example.model.Currency;
import com.example.model.Languages;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 p2\u00020\u0001:\u0001pB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0013J\u000e\u0010F\u001a\u00020D2\u0006\u0010G\u001a\u00020\nJ\u000e\u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020@J\u000e\u0010J\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0013J\u000e\u0010K\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0013J\u000e\u0010L\u001a\u00020D2\u0006\u0010M\u001a\u00020\nJ0\u0010N\u001a\u00020D2\u0006\u0010O\u001a\u00020\n2\u0006\u0010P\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\n2\b\u0010R\u001a\u0004\u0018\u00010\n2\u0006\u0010S\u001a\u00020\nJ\u000e\u0010T\u001a\u00020D2\u0006\u0010U\u001a\u00020\nJ\u000e\u0010V\u001a\u00020D2\u0006\u0010U\u001a\u00020\nJ\u000e\u0010W\u001a\u00020D2\u0006\u0010X\u001a\u00020\u0013J\u000e\u0010Y\u001a\u00020D2\u0006\u0010Z\u001a\u00020\nJ\u0006\u0010[\u001a\u00020\nJ\u000e\u0010\\\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0013J\u000e\u0010]\u001a\u00020D2\u0006\u0010E\u001a\u00020\u0013J\u000e\u0010^\u001a\u00020D2\u0006\u0010_\u001a\u00020\nJ\u000e\u0010f\u001a\u00020D2\u0006\u0010g\u001a\u00020\nJ\u000e\u0010h\u001a\u00020D2\u0006\u0010i\u001a\u00020\nJ\u0006\u0010j\u001a\u00020\nJ\u000e\u0010k\u001a\u00020D2\u0006\u0010l\u001a\u00020\nJ\u0006\u0010m\u001a\u00020DJ\u0006\u0010n\u001a\u00020oR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000eR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u000eR\u001b\u0010\"\u001a\u000f\u0012\u000b\u0012\t\u0018\u00010\n¢\u0006\u0002\b#0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000eR\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000eR\u0014\u0010-\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u000eR\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u000eR\u0014\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000eR\u0014\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000eR\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00130\f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u000eR\u0014\u0010<\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000eR\u0014\u0010?\u001a\b\u0012\u0004\u0012\u00020@0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\f¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u000eR\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010a\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\u000eR\u0014\u0010c\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010d\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\be\u0010\u000e¨\u0006q"}, d2 = {"Lcom/example/data/local/PreferencesManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "_languageCode", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "languageCode", "Lkotlinx/coroutines/flow/StateFlow;", "getLanguageCode", "()Lkotlinx/coroutines/flow/StateFlow;", "_currencyCode", "currencyCode", "getCurrencyCode", "_isOnboarded", "", "isOnboarded", "_isPinEnabled", "isPinEnabled", "_isBiometricEnabled", "isBiometricEnabled", "_userName", "userName", "getUserName", "_userEmail", "userEmail", "getUserEmail", "_userPhone", "userPhone", "getUserPhone", "_userPhotoUri", "Lkotlin/jvm/internal/EnhancedNullability;", "userPhotoUri", "getUserPhotoUri", "_userAvatarEmoji", "userAvatarEmoji", "getUserAvatarEmoji", "_lastBackupTime", "", "lastBackupTime", "getLastBackupTime", "_lastBackupType", "lastBackupType", "getLastBackupType", "_themeMode", "themeMode", "getThemeMode", "_dailyReminderEnabled", "dailyReminderEnabled", "getDailyReminderEnabled", "_billReminderEnabled", "billReminderEnabled", "getBillReminderEnabled", "_autoBackupEnabled", "autoBackupEnabled", "getAutoBackupEnabled", "_autoBackupFrequency", "autoBackupFrequency", "getAutoBackupFrequency", "_overallMonthlyBudget", "", "overallMonthlyBudget", "getOverallMonthlyBudget", "setAutoBackupEnabled", "", "enabled", "setAutoBackupFrequency", "frequency", "setOverallMonthlyBudget", "budget", "setDailyReminderEnabled", "setBillReminderEnabled", "recordBackupSuccess", "type", "updateProfile", "name", Scopes.EMAIL, "phone", "photoUri", "avatarEmoji", "setLanguage", "code", "setCurrency", "setOnboarded", "onboarded", "setPin", "pin", "getPin", "setPinEnabled", "setBiometricEnabled", "setThemeMode", "mode", "_chatRole", "chatRole", "getChatRole", "_chatModel", "chatModel", "getChatModel", "setChatRole", "roleId", "setChatModel", "modelId", "getChatMessagesJson", "saveChatMessagesJson", "json", "clearChatMessages", "getSelectedCurrency", "Lcom/example/model/Currency;", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class PreferencesManager {
    private static final String KEY_AUTO_BACKUP_ENABLED = "key_auto_backup_enabled";
    private static final String KEY_AUTO_BACKUP_FREQUENCY = "key_auto_backup_frequency";
    private static final String KEY_BILL_REMINDER_ENABLED = "key_bill_reminder_enabled";
    private static final String KEY_BIOMETRIC_ENABLED = "key_biometric_enabled";
    private static final String KEY_CHAT_MESSAGES = "key_chat_messages";
    private static final String KEY_CHAT_MODEL = "key_chat_model";
    private static final String KEY_CHAT_ROLE = "key_chat_role";
    private static final String KEY_CURRENCY = "key_currency";
    private static final String KEY_DAILY_REMINDER_ENABLED = "key_daily_reminder_enabled";
    private static final String KEY_LANGUAGE = "key_language";
    private static final String KEY_LAST_BACKUP_TIME = "key_last_backup_time";
    private static final String KEY_LAST_BACKUP_TYPE = "key_last_backup_type";
    private static final String KEY_ONBOARDED = "key_onboarded";
    private static final String KEY_OVERALL_MONTHLY_BUDGET = "key_overall_monthly_budget";
    private static final String KEY_PIN_CODE = "key_pin_code";
    private static final String KEY_PIN_ENABLED = "key_pin_enabled";
    private static final String KEY_THEME_MODE = "key_theme_mode";
    private static final String KEY_USER_AVATAR_EMOJI = "key_user_avatar_emoji";
    private static final String KEY_USER_EMAIL = "key_user_email";
    private static final String KEY_USER_NAME = "key_user_name";
    private static final String KEY_USER_PHONE = "key_user_phone";
    private static final String KEY_USER_PHOTO_URI = "key_user_photo_uri";
    private final MutableStateFlow<Boolean> _autoBackupEnabled;
    private final MutableStateFlow<String> _autoBackupFrequency;
    private final MutableStateFlow<Boolean> _billReminderEnabled;
    private final MutableStateFlow<String> _chatModel;
    private final MutableStateFlow<String> _chatRole;
    private final MutableStateFlow<String> _currencyCode;
    private final MutableStateFlow<Boolean> _dailyReminderEnabled;
    private final MutableStateFlow<Boolean> _isBiometricEnabled;
    private final MutableStateFlow<Boolean> _isOnboarded;
    private final MutableStateFlow<Boolean> _isPinEnabled;
    private final MutableStateFlow<String> _languageCode;
    private final MutableStateFlow<Long> _lastBackupTime;
    private final MutableStateFlow<String> _lastBackupType;
    private final MutableStateFlow<Double> _overallMonthlyBudget;
    private final MutableStateFlow<String> _themeMode;
    private final MutableStateFlow<String> _userAvatarEmoji;
    private final MutableStateFlow<String> _userEmail;
    private final MutableStateFlow<String> _userName;
    private final MutableStateFlow<String> _userPhone;
    private final MutableStateFlow<String> _userPhotoUri;
    private final StateFlow<Boolean> autoBackupEnabled;
    private final StateFlow<String> autoBackupFrequency;
    private final StateFlow<Boolean> billReminderEnabled;
    private final StateFlow<String> chatModel;
    private final StateFlow<String> chatRole;
    private final StateFlow<String> currencyCode;
    private final StateFlow<Boolean> dailyReminderEnabled;
    private final StateFlow<Boolean> isBiometricEnabled;
    private final StateFlow<Boolean> isOnboarded;
    private final StateFlow<Boolean> isPinEnabled;
    private final StateFlow<String> languageCode;
    private final StateFlow<Long> lastBackupTime;
    private final StateFlow<String> lastBackupType;
    private final StateFlow<Double> overallMonthlyBudget;
    private final SharedPreferences prefs;
    private final StateFlow<String> themeMode;
    private final StateFlow<String> userAvatarEmoji;
    private final StateFlow<String> userEmail;
    private final StateFlow<String> userName;
    private final StateFlow<String> userPhone;
    private final StateFlow<String> userPhotoUri;
    public static final int $stable = 8;

    public PreferencesManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("takapulse_prefs", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        String string = this.prefs.getString(KEY_LANGUAGE, Languages.INSTANCE.getDEFAULT().getCode());
        this._languageCode = StateFlowKt.MutableStateFlow(string == null ? Languages.INSTANCE.getDEFAULT().getCode() : string);
        this.languageCode = FlowKt.asStateFlow(this._languageCode);
        String string2 = this.prefs.getString(KEY_CURRENCY, Currencies.INSTANCE.getDEFAULT().getCode());
        this._currencyCode = StateFlowKt.MutableStateFlow(string2 == null ? Currencies.INSTANCE.getDEFAULT().getCode() : string2);
        this.currencyCode = FlowKt.asStateFlow(this._currencyCode);
        this._isOnboarded = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_ONBOARDED, false)));
        this.isOnboarded = FlowKt.asStateFlow(this._isOnboarded);
        this._isPinEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_PIN_ENABLED, false)));
        this.isPinEnabled = FlowKt.asStateFlow(this._isPinEnabled);
        this._isBiometricEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_BIOMETRIC_ENABLED, false)));
        this.isBiometricEnabled = FlowKt.asStateFlow(this._isBiometricEnabled);
        String string3 = this.prefs.getString(KEY_USER_NAME, "Tanvir Ahmed");
        this._userName = StateFlowKt.MutableStateFlow(string3 != null ? string3 : "Tanvir Ahmed");
        this.userName = FlowKt.asStateFlow(this._userName);
        String string4 = this.prefs.getString(KEY_USER_EMAIL, "hmtanvir851@gmail.com");
        this._userEmail = StateFlowKt.MutableStateFlow(string4 != null ? string4 : "hmtanvir851@gmail.com");
        this.userEmail = FlowKt.asStateFlow(this._userEmail);
        String string5 = this.prefs.getString(KEY_USER_PHONE, "+880 1700-000000");
        this._userPhone = StateFlowKt.MutableStateFlow(string5 != null ? string5 : "+880 1700-000000");
        this.userPhone = FlowKt.asStateFlow(this._userPhone);
        this._userPhotoUri = StateFlowKt.MutableStateFlow(this.prefs.getString(KEY_USER_PHOTO_URI, null));
        this.userPhotoUri = FlowKt.asStateFlow(this._userPhotoUri);
        String string6 = this.prefs.getString(KEY_USER_AVATAR_EMOJI, "👤");
        this._userAvatarEmoji = StateFlowKt.MutableStateFlow(string6 != null ? string6 : "👤");
        this.userAvatarEmoji = FlowKt.asStateFlow(this._userAvatarEmoji);
        this._lastBackupTime = StateFlowKt.MutableStateFlow(Long.valueOf(this.prefs.getLong(KEY_LAST_BACKUP_TIME, 0L)));
        this.lastBackupTime = FlowKt.asStateFlow(this._lastBackupTime);
        String string7 = this.prefs.getString(KEY_LAST_BACKUP_TYPE, "");
        this._lastBackupType = StateFlowKt.MutableStateFlow(string7 != null ? string7 : "");
        this.lastBackupType = FlowKt.asStateFlow(this._lastBackupType);
        String string8 = this.prefs.getString(KEY_THEME_MODE, AppThemeMode.SYSTEM.getCode());
        this._themeMode = StateFlowKt.MutableStateFlow(string8 == null ? AppThemeMode.SYSTEM.getCode() : string8);
        this.themeMode = FlowKt.asStateFlow(this._themeMode);
        this._dailyReminderEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_DAILY_REMINDER_ENABLED, true)));
        this.dailyReminderEnabled = FlowKt.asStateFlow(this._dailyReminderEnabled);
        this._billReminderEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_BILL_REMINDER_ENABLED, true)));
        this.billReminderEnabled = FlowKt.asStateFlow(this._billReminderEnabled);
        this._autoBackupEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_AUTO_BACKUP_ENABLED, true)));
        this.autoBackupEnabled = FlowKt.asStateFlow(this._autoBackupEnabled);
        String string9 = this.prefs.getString(KEY_AUTO_BACKUP_FREQUENCY, "daily");
        this._autoBackupFrequency = StateFlowKt.MutableStateFlow(string9 != null ? string9 : "daily");
        this.autoBackupFrequency = FlowKt.asStateFlow(this._autoBackupFrequency);
        this._overallMonthlyBudget = StateFlowKt.MutableStateFlow(Double.valueOf(this.prefs.getFloat(KEY_OVERALL_MONTHLY_BUDGET, 0.0f)));
        this.overallMonthlyBudget = FlowKt.asStateFlow(this._overallMonthlyBudget);
        String string10 = this.prefs.getString(KEY_CHAT_ROLE, "advisor");
        this._chatRole = StateFlowKt.MutableStateFlow(string10 != null ? string10 : "advisor");
        this.chatRole = FlowKt.asStateFlow(this._chatRole);
        String string11 = this.prefs.getString(KEY_CHAT_MODEL, "models/gemini-3.8-flash");
        this._chatModel = StateFlowKt.MutableStateFlow(string11 != null ? string11 : "models/gemini-3.8-flash");
        this.chatModel = FlowKt.asStateFlow(this._chatModel);
    }

    public final void clearChatMessages() {
        this.prefs.edit().remove(KEY_CHAT_MESSAGES).apply();
    }

    public final StateFlow<Boolean> getAutoBackupEnabled() {
        return this.autoBackupEnabled;
    }

    public final StateFlow<String> getAutoBackupFrequency() {
        return this.autoBackupFrequency;
    }

    public final StateFlow<Boolean> getBillReminderEnabled() {
        return this.billReminderEnabled;
    }

    public final String getChatMessagesJson() {
        String string = this.prefs.getString(KEY_CHAT_MESSAGES, "[]");
        return string == null ? "[]" : string;
    }

    public final StateFlow<String> getChatModel() {
        return this.chatModel;
    }

    public final StateFlow<String> getChatRole() {
        return this.chatRole;
    }

    public final StateFlow<String> getCurrencyCode() {
        return this.currencyCode;
    }

    public final StateFlow<Boolean> getDailyReminderEnabled() {
        return this.dailyReminderEnabled;
    }

    public final StateFlow<String> getLanguageCode() {
        return this.languageCode;
    }

    public final StateFlow<Long> getLastBackupTime() {
        return this.lastBackupTime;
    }

    public final StateFlow<String> getLastBackupType() {
        return this.lastBackupType;
    }

    public final StateFlow<Double> getOverallMonthlyBudget() {
        return this.overallMonthlyBudget;
    }

    public final String getPin() {
        String string = this.prefs.getString(KEY_PIN_CODE, "");
        return string == null ? "" : string;
    }

    public final Currency getSelectedCurrency() {
        return Currencies.INSTANCE.findByCode((String) this._currencyCode.getValue());
    }

    public final StateFlow<String> getThemeMode() {
        return this.themeMode;
    }

    public final StateFlow<String> getUserAvatarEmoji() {
        return this.userAvatarEmoji;
    }

    public final StateFlow<String> getUserEmail() {
        return this.userEmail;
    }

    public final StateFlow<String> getUserName() {
        return this.userName;
    }

    public final StateFlow<String> getUserPhone() {
        return this.userPhone;
    }

    public final StateFlow<String> getUserPhotoUri() {
        return this.userPhotoUri;
    }

    public final StateFlow<Boolean> isBiometricEnabled() {
        return this.isBiometricEnabled;
    }

    public final StateFlow<Boolean> isOnboarded() {
        return this.isOnboarded;
    }

    public final StateFlow<Boolean> isPinEnabled() {
        return this.isPinEnabled;
    }

    public final void recordBackupSuccess(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        long currentTimeMillis = System.currentTimeMillis();
        this.prefs.edit().putLong(KEY_LAST_BACKUP_TIME, currentTimeMillis).putString(KEY_LAST_BACKUP_TYPE, type).apply();
        this._lastBackupTime.setValue(Long.valueOf(currentTimeMillis));
        this._lastBackupType.setValue(type);
    }

    public final void saveChatMessagesJson(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.prefs.edit().putString(KEY_CHAT_MESSAGES, json).apply();
    }

    public final void setAutoBackupEnabled(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_AUTO_BACKUP_ENABLED, enabled).apply();
        this._autoBackupEnabled.setValue(Boolean.valueOf(enabled));
    }

    public final void setAutoBackupFrequency(String frequency) {
        Intrinsics.checkNotNullParameter(frequency, "frequency");
        this.prefs.edit().putString(KEY_AUTO_BACKUP_FREQUENCY, frequency).apply();
        this._autoBackupFrequency.setValue(frequency);
    }

    public final void setBillReminderEnabled(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_BILL_REMINDER_ENABLED, enabled).apply();
        this._billReminderEnabled.setValue(Boolean.valueOf(enabled));
    }

    public final void setBiometricEnabled(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_BIOMETRIC_ENABLED, enabled).apply();
        this._isBiometricEnabled.setValue(Boolean.valueOf(enabled));
    }

    public final void setChatModel(String modelId) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        this.prefs.edit().putString(KEY_CHAT_MODEL, modelId).apply();
        this._chatModel.setValue(modelId);
    }

    public final void setChatRole(String roleId) {
        Intrinsics.checkNotNullParameter(roleId, "roleId");
        this.prefs.edit().putString(KEY_CHAT_ROLE, roleId).apply();
        this._chatRole.setValue(roleId);
    }

    public final void setCurrency(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.prefs.edit().putString(KEY_CURRENCY, code).apply();
        this._currencyCode.setValue(code);
    }

    public final void setDailyReminderEnabled(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_DAILY_REMINDER_ENABLED, enabled).apply();
        this._dailyReminderEnabled.setValue(Boolean.valueOf(enabled));
    }

    public final void setLanguage(String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.prefs.edit().putString(KEY_LANGUAGE, code).apply();
        this._languageCode.setValue(code);
    }

    public final void setOnboarded(boolean onboarded) {
        this.prefs.edit().putBoolean(KEY_ONBOARDED, onboarded).apply();
        this._isOnboarded.setValue(Boolean.valueOf(onboarded));
    }

    public final void setOverallMonthlyBudget(double budget) {
        this.prefs.edit().putFloat(KEY_OVERALL_MONTHLY_BUDGET, (float) budget).apply();
        this._overallMonthlyBudget.setValue(Double.valueOf(budget));
    }

    public final void setPin(String pin) {
        Intrinsics.checkNotNullParameter(pin, "pin");
        this.prefs.edit().putString(KEY_PIN_CODE, pin).apply();
        if (pin.length() > 0) {
            setPinEnabled(true);
        }
    }

    public final void setPinEnabled(boolean enabled) {
        this.prefs.edit().putBoolean(KEY_PIN_ENABLED, enabled).apply();
        this._isPinEnabled.setValue(Boolean.valueOf(enabled));
    }

    public final void setThemeMode(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.prefs.edit().putString(KEY_THEME_MODE, mode).apply();
        this._themeMode.setValue(mode);
    }

    public final void updateProfile(String name, String email, String phone, String photoUri, String avatarEmoji) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, Scopes.EMAIL);
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(avatarEmoji, "avatarEmoji");
        this.prefs.edit().putString(KEY_USER_NAME, name).putString(KEY_USER_EMAIL, email).putString(KEY_USER_PHONE, phone).putString(KEY_USER_PHOTO_URI, photoUri).putString(KEY_USER_AVATAR_EMOJI, avatarEmoji).apply();
        this._userName.setValue(name);
        this._userEmail.setValue(email);
        this._userPhone.setValue(phone);
        this._userPhotoUri.setValue(photoUri);
        this._userAvatarEmoji.setValue(avatarEmoji);
    }
}
