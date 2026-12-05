package com.example.util;

import android.R;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.example.MainActivity;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J.\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f¨\u0006\u0014"}, d2 = {"Lcom/example/util/GeneralAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "showDailyExpenseNotification", "isBangla", "", "showBillReminderNotification", "billTitle", "", "amount", "", "currencySymbol", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class GeneralAlarmReceiver extends BroadcastReceiver {
    public static final String ACTION_BILL_REMINDER = "com.example.action.BILL_REMINDER";
    public static final String ACTION_DAILY_EXPENSE_REMINDER = "com.example.action.DAILY_EXPENSE_REMINDER";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ.\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/example/util/GeneralAlarmReceiver$Companion;", "", "<init>", "()V", "ACTION_DAILY_EXPENSE_REMINDER", "", "ACTION_BILL_REMINDER", "triggerDirectDailyNotification", "", "context", "Landroid/content/Context;", "isBangla", "", "triggerDirectBillNotification", "billTitle", "amount", "", "currencySymbol", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: /tmp/apk_res/resources/classes10.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void triggerDirectBillNotification(Context context, String billTitle, double amount, String currencySymbol, boolean isBangla) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(billTitle, "billTitle");
            Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
            new GeneralAlarmReceiver().showBillReminderNotification(context, billTitle, amount, currencySymbol, isBangla);
        }

        public final void triggerDirectDailyNotification(Context context, boolean isBangla) {
            Intrinsics.checkNotNullParameter(context, "context");
            new GeneralAlarmReceiver().showDailyExpenseNotification(context, isBangla);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDailyExpenseNotification(Context context, boolean isBangla) {
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("taka_pulse_daily_expense_channel", isBangla ? "দৈনিক হিসাব লেখার রিমাইন্ডার" : "Daily Expense Reminder", 4);
            notificationChannel.setDescription(isBangla ? "প্রতিদিন রাত ৯টায় খরচ ও আয়ের হিসাব লিখে রাখার জন্য স্মরণ করিয়ে দেওয়া" : "Nightly 9 PM reminder to record today's income & expenses");
            notificationChannel.enableVibration(true);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("navigate_to", "home");
        PendingIntent activity = PendingIntent.getActivity(context, 2001, intent, 201326592);
        String str = isBangla ? "📒 TakaPulse হিসাবের খাতা" : "📒 TakaPulse Daily Reminder";
        String str2 = isBangla ? "আজকের দিনের খরচগুলো কি নোট করেছেন? হিসাব রাখুন নিশ্চিন্ত থাকুন!" : "Did you log today's expenses? Stay relaxed with clear accounts!";
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(context, "taka_pulse_daily_expense_channel").setSmallIcon(R.drawable.ic_menu_edit).setContentTitle(str).setContentText(str2).setStyle(new NotificationCompat.BigTextStyle().bigText(str2)).setPriority(1).setAutoCancel(true).setContentIntent(activity);
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        notificationManager.notify(AuthApiStatusCodes.AUTH_API_ACCESS_FORBIDDEN, contentIntent.build());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("is_bangla", true);
        if (Intrinsics.areEqual(action, ACTION_DAILY_EXPENSE_REMINDER)) {
            showDailyExpenseNotification(context, booleanExtra);
            GeneralReminderManager.INSTANCE.scheduleDaily9PmReminder(context, booleanExtra);
            return;
        }
        if (Intrinsics.areEqual(action, ACTION_BILL_REMINDER)) {
            String stringExtra = intent.getStringExtra("bill_title");
            if (stringExtra == null) {
                stringExtra = booleanExtra ? "বিদ্যুৎ / ওয়াইফাই বিল" : "Utility / Subscription Bill";
            }
            String str = stringExtra;
            double doubleExtra = intent.getDoubleExtra("bill_amount", 0.0d);
            String stringExtra2 = intent.getStringExtra("currency_symbol");
            if (stringExtra2 == null) {
                stringExtra2 = "৳";
            }
            showBillReminderNotification(context, str, doubleExtra, stringExtra2, booleanExtra);
        }
    }

    public final void showBillReminderNotification(Context context, String billTitle, double amount, String currencySymbol, boolean isBangla) {
        String str;
        StringBuilder append;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(billTitle, "billTitle");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("taka_pulse_bill_reminders_channel", isBangla ? "বিল পরিশোধের সতর্কবার্তা" : "Bill Due Date Reminders", 4);
            notificationChannel.setDescription(isBangla ? "বাসা ভাড়া, কারেন্ট বিল, ওয়াইফাই বিলের ২ দিন আগে নোটিফিকেশন" : "Alerts 2 days before recurring bills and subscription deadlines");
            notificationChannel.enableVibration(true);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.setFlags(335544320);
        intent.putExtra("navigate_to", "recurring");
        PendingIntent activity = PendingIntent.getActivity(context, 2002, intent, 201326592);
        if (amount > 0.0d) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%,.0f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            str = currencySymbol + " " + format;
        } else {
            str = "";
        }
        String str3 = isBangla ? "⚡ বিল পরিশোধের অ্যালার্ট (২ দিন বাকি)" : "⚡ Bill Due Reminder (2 Days Left)";
        int length = str.length();
        if (isBangla) {
            if (length > 0) {
                append = new StringBuilder().append("আপনার \"").append(billTitle).append("\" বিলের ").append(str);
                str2 = " টাকা পরিশোধের তারিখ আসন্ন! শেষ তারিখের আগেই পরিশোধ সম্পন্ন করুন।";
            } else {
                append = new StringBuilder().append("আপনার \"").append(billTitle);
                str2 = "\" বিল পরিশোধের নির্ধারিত তারিখ আসন্ন! সময়মতো বিল পরিশোধ করুন।";
            }
        } else if (length > 0) {
            append = new StringBuilder().append("Your \"").append(billTitle).append("\" of ").append(str);
            str2 = " is due in 2 days. Clear before the due date.";
        } else {
            append = new StringBuilder().append("Your \"").append(billTitle);
            str2 = "\" is due in 2 days. Pay on time to avoid disruption.";
        }
        String sb = append.append(str2).toString();
        NotificationCompat.Builder contentIntent = new NotificationCompat.Builder(context, "taka_pulse_bill_reminders_channel").setSmallIcon(R.drawable.ic_dialog_alert).setContentTitle(str3).setContentText(sb).setStyle(new NotificationCompat.BigTextStyle().bigText(sb)).setPriority(1).setAutoCancel(true).setContentIntent(activity);
        Intrinsics.checkNotNullExpressionValue(contentIntent, "setContentIntent(...)");
        notificationManager.notify((int) ((System.currentTimeMillis() % 10000) + 4000), contentIntent.build());
    }
}
