package com.example.util;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0010J\u0016\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ6\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¨\u0006\u0015"}, d2 = {"Lcom/example/util/DebtReminderManager;", "", "<init>", "()V", "scheduleDebtReminder", "", "context", "Landroid/content/Context;", "debtId", "", "personName", "", "amount", "", "currencySymbol", "isBangla", "", "reminderTimeMillis", "isLent", "cancelDebtReminder", "triggerTestNotification", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class DebtReminderManager {
    public static final int $stable = 0;
    public static final DebtReminderManager INSTANCE = new DebtReminderManager();

    private DebtReminderManager() {
    }

    public final void cancelDebtReminder(Context context, long debtId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) debtId, new Intent(context, (Class<?>) DebtAlarmReceiver.class), 603979776);
        if (broadcast != null) {
            alarmManager.cancel(broadcast);
            broadcast.cancel();
            Log.d("DebtReminderManager", "Cancelled reminder for debt " + debtId);
        }
    }

    public final void scheduleDebtReminder(Context context, long debtId, String personName, double amount, String currencySymbol, boolean isBangla, long reminderTimeMillis, boolean isLent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(personName, "personName");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        Object systemService = context.getSystemService("alarm");
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) DebtAlarmReceiver.class);
        intent.putExtra("debt_id", debtId);
        intent.putExtra("person_name", personName);
        intent.putExtra("amount", amount);
        intent.putExtra("currency_symbol", currencySymbol);
        intent.putExtra("is_bangla", isBangla);
        intent.putExtra("is_lent", isLent);
        try {
            alarmManager.setAndAllowWhileIdle(0, reminderTimeMillis, PendingIntent.getBroadcast(context, (int) debtId, intent, 201326592));
            Log.d("DebtReminderManager", "Scheduled reminder for debt " + debtId + " at " + reminderTimeMillis);
        } catch (Exception e) {
            Log.e("DebtReminderManager", "Failed to schedule alarm safely: " + e.getMessage());
        }
    }

    public final void triggerTestNotification(Context context, String personName, double amount, String currencySymbol, boolean isBangla, boolean isLent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(personName, "personName");
        Intrinsics.checkNotNullParameter(currencySymbol, "currencySymbol");
        Intent intent = new Intent(context, (Class<?>) DebtAlarmReceiver.class);
        intent.putExtra("debt_id", System.currentTimeMillis() % 10000);
        intent.putExtra("person_name", personName);
        intent.putExtra("amount", amount);
        intent.putExtra("currency_symbol", currencySymbol);
        intent.putExtra("is_bangla", isBangla);
        intent.putExtra("is_lent", isLent);
        context.sendBroadcast(intent);
    }
}
