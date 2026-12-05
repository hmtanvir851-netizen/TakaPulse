package com.example.util;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.example.BuildConfig;
import com.example.R;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationHelper.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\nJ\u001e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/example/util/NotificationHelper;", "", "<init>", "()V", "TAG", "", "CHANNEL_DAILY_EXPENSE", "CHANNEL_BILL_REMINDER", "CHANNEL_DEBT_REMINDER", "NOTIFICATION_ID_DAILY", "", "NOTIFICATION_ID_BILL_BASE", "NOTIFICATION_ID_DEBT_BASE", "createNotificationChannels", "", "context", "Landroid/content/Context;", "hasNotificationPermission", "", "getSmallIcon", "showNotificationSafely", "notificationId", "notification", "Landroid/app/Notification;", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes5.dex */
public final class NotificationHelper {
    public static final int $stable = 0;
    public static final String CHANNEL_BILL_REMINDER = "taka_pulse_bill_reminders_channel";
    public static final String CHANNEL_DAILY_EXPENSE = "taka_pulse_daily_expense_channel";
    public static final String CHANNEL_DEBT_REMINDER = "debt_reminders_channel";
    public static final NotificationHelper INSTANCE = new NotificationHelper();
    public static final int NOTIFICATION_ID_BILL_BASE = 4000;
    public static final int NOTIFICATION_ID_DAILY = 3001;
    public static final int NOTIFICATION_ID_DEBT_BASE = 5000;
    private static final String TAG = "NotificationHelper";

    private NotificationHelper() {
    }

    public final void createNotificationChannels(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            Object systemService = context.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager == null) {
                return;
            }
            Uri defaultSound = RingtoneManager.getDefaultUri(2);
            NotificationChannel dailyChannel = new NotificationChannel(CHANNEL_DAILY_EXPENSE, "দৈনিক হিসাব লেখার রিমাইন্ডার (Daily Reminder)", 4);
            dailyChannel.setDescription("প্রতিদিন রাত ৯টায় খরচ ও আয়ের হিসাব লিখে রাখার জন্য স্মরণ করিয়ে দেওয়া");
            dailyChannel.enableVibration(true);
            dailyChannel.setVibrationPattern(new long[]{0, 250, 150, 250});
            dailyChannel.setShowBadge(true);
            dailyChannel.setSound(defaultSound, null);
            NotificationChannel billChannel = new NotificationChannel(CHANNEL_BILL_REMINDER, "বিল পরিশোধের অ্যালার্ট (Bill Due Reminders)", 4);
            billChannel.setDescription("বিদ্যুৎ, ওয়াইফাই, বাসা ভাড়ার শেষ তারিখের ২ দিন আগের নোটিফিকেশন");
            billChannel.enableVibration(true);
            billChannel.setVibrationPattern(new long[]{0, 300, 200, 300});
            billChannel.setShowBadge(true);
            billChannel.setSound(defaultSound, null);
            NotificationChannel debtChannel = new NotificationChannel(CHANNEL_DEBT_REMINDER, "দেনা ও পাওনা রিমাইন্ডার (Debt & Loan Reminders)", 4);
            debtChannel.setDescription("ঋণ ও ধারদেনার পরিশোধের সময়সীমা সম্পর্কিত নোটিফিকেশন");
            debtChannel.enableVibration(true);
            debtChannel.setVibrationPattern(new long[]{0, 350, 200, 350});
            debtChannel.setShowBadge(true);
            debtChannel.setSound(defaultSound, null);
            notificationManager.createNotificationChannels(CollectionsKt.listOf(new NotificationChannel[]{dailyChannel, billChannel, debtChannel}));
            Log.d(TAG, "Notification channels successfully created/verified");
        } catch (Exception e) {
            Log.e(TAG, "Failed creating notification channels: " + e.getMessage(), e);
        }
    }

    public final boolean hasNotificationPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean osEnabled = NotificationManagerCompat.from(context).areNotificationsEnabled();
        if (osEnabled) {
            return Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") == 0;
        }
        return false;
    }

    public final int getSmallIcon() {
        return R.mipmap.ic_launcher;
    }

    public final void showNotificationSafely(Context context, int notificationId, Notification notification) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            createNotificationChannels(context);
            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(context);
            Intrinsics.checkNotNullExpressionValue(notificationManager, "from(...)");
            if (hasNotificationPermission(context)) {
                notificationManager.notify(notificationId, notification);
                Log.d(TAG, "Notification #" + notificationId + " displayed successfully");
            } else {
                Log.w(TAG, "Cannot display notification #" + notificationId + ": permission not granted or disabled");
            }
        } catch (SecurityException e) {
            Log.w(TAG, "SecurityException while notifying #" + notificationId + ": " + e.getMessage());
        } catch (Exception e2) {
            Log.e(TAG, "Error displaying notification #" + notificationId + ": " + e2.getMessage(), e2);
        }
    }
}
