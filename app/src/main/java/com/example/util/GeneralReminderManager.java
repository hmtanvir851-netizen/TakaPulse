package com.example.util;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ>\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/example/util/GeneralReminderManager;", "", "<init>", "()V", "REQUEST_CODE_DAILY_9PM", "", "REQUEST_CODE_BILL_BASE", "scheduleDaily9PmReminder", "", "context", "Landroid/content/Context;", "isBangla", "", "cancelDaily9PmReminder", "scheduleBillNotice", "billId", "", "billTitle", "", "billAmount", "", "currencySymbol", "dueDateMillis", "sendTestDailyNotification", "sendTestBillNotification", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class GeneralReminderManager {
    public static final int $stable = 0;
    public static final GeneralReminderManager INSTANCE = new GeneralReminderManager();
    private static final int REQUEST_CODE_BILL_BASE = 9900;
    private static final int REQUEST_CODE_DAILY_9PM = 8801;

    private GeneralReminderManager() {
    }

    public final void cancelDaily9PmReminder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) GeneralAlarmReceiver.class);
        intent.setAction(GeneralAlarmReceiver.ACTION_DAILY_EXPENSE_REMINDER);
        alarmManager.cancel(PendingIntent.getBroadcast(context, REQUEST_CODE_DAILY_9PM, intent, 201326592));
    }

    public final void scheduleBillNotice(Context context, long billId, String billTitle, double billAmount, String currencySymbol, long dueDateMillis, boolean isBangla) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(billTitle, "billTitle");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        long j = dueDateMillis - 172800000;
        if (j <= System.currentTimeMillis()) {
            j = System.currentTimeMillis() + 60000;
        }
        Intent intent = new Intent(context, (Class<?>) GeneralAlarmReceiver.class);
        intent.setAction(GeneralAlarmReceiver.ACTION_BILL_REMINDER);
        intent.putExtra("bill_title", billTitle);
        intent.putExtra("bill_amount", billAmount);
        intent.putExtra("currency_symbol", currencySymbol);
        intent.putExtra("is_bangla", isBangla);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) ((billId % 500) + 9900), intent, 201326592);
        try {
            alarmManager.setExactAndAllowWhileIdle(0, j, broadcast);
        } catch (Exception e) {
            alarmManager.set(0, j, broadcast);
        }
    }

    public final void scheduleDaily9PmReminder(Context context, boolean isBangla) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(11, 21);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        if (calendar2.before(calendar)) {
            calendar2.add(6, 1);
        }
        Intent intent = new Intent(context, (Class<?>) GeneralAlarmReceiver.class);
        intent.setAction(GeneralAlarmReceiver.ACTION_DAILY_EXPENSE_REMINDER);
        intent.putExtra("is_bangla", isBangla);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, REQUEST_CODE_DAILY_9PM, intent, 201326592);
        try {
            alarmManager.setExactAndAllowWhileIdle(0, calendar2.getTimeInMillis(), broadcast);
        } catch (Exception e) {
            alarmManager.set(0, calendar2.getTimeInMillis(), broadcast);
        }
    }

    public final void sendTestBillNotification(Context context, boolean isBangla) {
        Intrinsics.checkNotNullParameter(context, "context");
        GeneralAlarmReceiver.INSTANCE.triggerDirectBillNotification(context, isBangla ? "ওয়াইফাই ও বিদ্যুৎ বিল" : "WiFi & Electricity", 1500.0d, "৳", isBangla);
    }

    public final void sendTestDailyNotification(Context context, boolean isBangla) {
        Intrinsics.checkNotNullParameter(context, "context");
        GeneralAlarmReceiver.INSTANCE.triggerDirectDailyNotification(context, isBangla);
    }
}
