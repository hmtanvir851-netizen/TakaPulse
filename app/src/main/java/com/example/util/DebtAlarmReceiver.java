package com.example.util;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.example.BuildConfig;
import com.example.MainActivity;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: DebtAlarmReceiver.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J@\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¨\u0006\u0015"}, d2 = {"Lcom/example/util/DebtAlarmReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "showNotification", "debtId", "", "personName", "", "amount", "", "currencySymbol", "isBangla", "", "isLent", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes5.dex */
public final class DebtAlarmReceiver extends BroadcastReceiver {
    public static final int $stable = 8;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        long debtId = intent.getLongExtra("debt_id", 0L);
        String stringExtra = intent.getStringExtra("person_name");
        if (stringExtra == null) {
            stringExtra = "Friend";
        }
        String personName = stringExtra;
        double amount = intent.getDoubleExtra("amount", 0.0d);
        String stringExtra2 = intent.getStringExtra("currency_symbol");
        if (stringExtra2 == null) {
            stringExtra2 = "৳";
        }
        String currencySymbol = stringExtra2;
        boolean isBangla = intent.getBooleanExtra("is_bangla", true);
        boolean isLent = intent.getBooleanExtra("is_lent", true);
        showNotification(context, debtId, personName, amount, currencySymbol, isBangla, isLent);
    }

    private final void showNotification(Context context, long debtId, String personName, double amount, String currencySymbol, boolean isBangla, boolean isLent) {
        String title;
        String message;
        Intent openAppIntent = new Intent(context, (Class<?>) MainActivity.class);
        openAppIntent.setFlags(335544320);
        openAppIntent.putExtra("navigate_to", "debts");
        PendingIntent pendingIntent = PendingIntent.getActivity(context, (int) debtId, openAppIntent, 67108864 | 134217728);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String format = String.format(Locale.US, "%,.0f", Arrays.copyOf(new Object[]{Double.valueOf(amount)}, 1));
        Intrinsics.checkNotNullExpressionValue(format, "format(...)");
        String formattedAmount = currencySymbol + " " + format;
        if (isBangla) {
            title = isLent ? "⚠️ পাওনা টাকা তাগাদা রিমাইন্ডার" : "⏰ ঋণ পরিশোধের সময়সীমা সতর্কবার্তা";
        } else {
            title = isLent ? "⚠️ Money Lent Reminder (Collect)" : "⏰ Debt Repayment Due Warning";
        }
        if (isBangla) {
            if (isLent) {
                message = personName + " এর কাছ থেকে " + formattedAmount + " পাওনা আদায়ের সময় হয়েছে।";
            } else {
                message = personName + " কে " + formattedAmount + " ঋণ পরিশোধের শেষ সময় নিকটবর্তী।";
            }
        } else if (isLent) {
            message = "Time to collect " + formattedAmount + " from " + personName + ".";
        } else {
            message = "Deadline to repay " + formattedAmount + " to " + personName + " is due.";
        }
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, NotificationHelper.CHANNEL_DEBT_REMINDER).setSmallIcon(NotificationHelper.INSTANCE.getSmallIcon()).setContentTitle(title).setContentText(message).setStyle(new NotificationCompat.BigTextStyle().bigText(message)).setPriority(1).setDefaults(-1).setAutoCancel(true).setContentIntent(pendingIntent);
        Intrinsics.checkNotNullExpressionValue(builder, "setContentIntent(...)");
        int notificationId = (int) (5000 + (debtId % 1000));
        NotificationHelper notificationHelper = NotificationHelper.INSTANCE;
        Notification build = builder.build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        notificationHelper.showNotificationSafely(context, notificationId, build);
    }
}
