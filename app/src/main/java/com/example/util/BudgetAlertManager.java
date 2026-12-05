package com.example.util;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavHostController;
import com.example.MainActivity;
import com.example.data.repository.TakaPulseRepository;
import com.example.model.BudgetItem;
import com.example.model.Currencies;
import com.example.model.Currency;
import com.example.viewmodel.TakaPulseViewModel;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DispatchersKt;
import kotlinx.coroutines.flow.FlowCollector;

public final class BudgetAlertManager {
    public static final String CHANNEL_BUDGET_ALERTS = "taka_pulse_budget_alerts_channel";
    public static final String EXTRA_NAVIGATE_TO = "navigate_to";
    public static final String KEY_BUDGET_ALERT_ENABLED = "key_budget_alert_enabled";
    public static final int NOTIFICATION_ID_BUDGET_BASE = 20000;
    private static final int PENDING_INTENT_REQUEST_BASE = 22000;
    private static final String PREFS_NAME = "takapulse_prefs";
    private static final String PREFIX_80 = "budget_alert_80_";
    private static final String PREFIX_100 = "budget_alert_100_";
    private static final String ROUTE_BUDGETS = "budgets";
    private static final String TAG = "BudgetAlertManager";
    private static final double EPSILON = 1.0e-9d;

    private static final Object EVAL_LOCK = new Object();
    private static final Object NAV_LOCK = new Object();
    private static final Set<String> previousActiveKeys = new HashSet<>();
    private static final AtomicReference<Context> appContextRef = new AtomicReference<>(null);
    private static final AtomicReference<String> pendingRoute = new AtomicReference<>(null);
    private static WeakReference<TakaPulseViewModel> monitoredVmRef = new WeakReference<>(null);
    private static WeakReference<NavHostController> navControllerRef = new WeakReference<>(null);

    private BudgetAlertManager() {
    }

    public interface AlertStore {
        boolean getBoolean(String key, boolean defaultValue);

        void putBoolean(String key, boolean value);

        void removeKeys(String... keys);
    }

    public interface AlertNotifier {
        boolean canPostNotifications();

        void notifyBudgetAlert(BudgetAlertPayload payload);
    }

    public static final class BudgetAlertPayload {
        public final int notificationId;
        public final int requestCode;
        public final long categoryId;
        public final String categoryName;
        public final String monthYear;
        public final boolean isExceeded100;
        public final int percentage;
        public final double spentAmount;
        public final double monthlyLimit;
        public final String title;
        public final String body;

        public BudgetAlertPayload(
                int notificationId,
                int requestCode,
                long categoryId,
                String categoryName,
                String monthYear,
                boolean isExceeded100,
                int percentage,
                double spentAmount,
                double monthlyLimit,
                String title,
                String body) {
            this.notificationId = notificationId;
            this.requestCode = requestCode;
            this.categoryId = categoryId;
            this.categoryName = categoryName;
            this.monthYear = monthYear;
            this.isExceeded100 = isExceeded100;
            this.percentage = percentage;
            this.spentAmount = spentAmount;
            this.monthlyLimit = monthlyLimit;
            this.title = title;
            this.body = body;
        }
    }

    private static final class SharedPrefsAlertStore implements AlertStore {
        private final SharedPreferences prefs;

        SharedPrefsAlertStore(SharedPreferences prefs) {
            this.prefs = prefs;
        }

        @Override
        public boolean getBoolean(String key, boolean defaultValue) {
            return prefs.getBoolean(key, defaultValue);
        }

        @Override
        public void putBoolean(String key, boolean value) {
            prefs.edit().putBoolean(key, value).apply();
        }

        @Override
        public void removeKeys(String... keys) {
            if (keys == null || keys.length == 0) {
                return;
            }
            SharedPreferences.Editor editor = prefs.edit();
            for (String key : keys) {
                if (key != null) {
                    editor.remove(key);
                }
            }
            editor.apply();
        }
    }

    private static final class AndroidAlertNotifier implements AlertNotifier {
        private final Context context;

        AndroidAlertNotifier(Context context) {
            this.context = context.getApplicationContext();
        }

        @Override
        public boolean canPostNotifications() {
            return NotificationHelper.INSTANCE.hasNotificationPermission(context);
        }

        @Override
        public void notifyBudgetAlert(BudgetAlertPayload payload) {
            createBudgetAlertChannel(context);

            Intent tapIntent = new Intent(context, MainActivity.class);
            tapIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            tapIntent.putExtra(EXTRA_NAVIGATE_TO, ROUTE_BUDGETS);

            PendingIntent pendingIntent = PendingIntent.getActivity(
                    context,
                    payload.requestCode,
                    tapIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_BUDGET_ALERTS)
                    .setSmallIcon(NotificationHelper.INSTANCE.getSmallIcon())
                    .setContentTitle(payload.title)
                    .setContentText(payload.body)
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(payload.body))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setAutoCancel(true)
                    .setContentIntent(pendingIntent);

            NotificationHelper.INSTANCE.showNotificationSafely(
                    context,
                    payload.notificationId,
                    builder.build());
        }
    }

    private static final class BudgetCollector implements FlowCollector<List<BudgetItem>> {
        private final TakaPulseViewModel viewModel;
        private final Context appContext;

        BudgetCollector(TakaPulseViewModel viewModel, Context appContext) {
            this.viewModel = viewModel;
            this.appContext = appContext;
        }

        @Override
        public Object emit(List<BudgetItem> budgets, Continuation<? super Unit> continuation) {
            try {
                String langCode = "en";
                try {
                    Object langObj = viewModel.getCurrentLanguageCode().getValue();
                    if (langObj instanceof String && !((String) langObj).trim().isEmpty()) {
                        langCode = (String) langObj;
                    }
                } catch (Throwable ignored) {
                }

                String currencySymbol = Currencies.INSTANCE.getDEFAULT().getSymbol();
                try {
                    Object currObj = viewModel.getCurrentCurrency().getValue();
                    if (currObj instanceof Currency) {
                        String sym = ((Currency) currObj).getSymbol();
                        if (sym != null && !sym.trim().isEmpty()) {
                            currencySymbol = sym;
                        }
                    }
                } catch (Throwable ignored) {
                }

                evaluateBudgets(appContext, budgets, langCode, currencySymbol);
            } catch (Throwable t) {
                Log.e(TAG, "Error processing budget emission: " + t.getMessage(), t);
            }
            return Unit.INSTANCE;
        }
    }

    private static final class MonitorBudgetsLambda extends SuspendLambda
            implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final TakaPulseViewModel viewModel;
        final Context appContext;
        int label;

        MonitorBudgetsLambda(
                TakaPulseViewModel viewModel,
                Context appContext,
                Continuation<?> continuation) {
            super(2, continuation);
            this.viewModel = viewModel;
            this.appContext = appContext;
        }

        @Override
        @SuppressWarnings("unchecked")
        public Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return (Continuation<Unit>) (Continuation<?>) new MonitorBudgetsLambda(this.viewModel, this.appContext, continuation);
        }

        @Override
        public Object invoke(CoroutineScope scope, Continuation<? super Unit> continuation) {
            MonitorBudgetsLambda copy = new MonitorBudgetsLambda(this.viewModel, this.appContext, continuation);
            return copy.invokeSuspend(Unit.INSTANCE);
        }

        @Override
        public Object invokeSuspend(Object obj) {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        TakaPulseRepository repository = TakaPulseViewModel.access$getRepository$p(this.viewModel);
                        this.label = 1;
                        Object result = repository.getBudgetsWithSpent().collect(
                                new BudgetCollector(this.viewModel, this.appContext),
                                this);
                        if (result == coroutineSuspended) {
                            return coroutineSuspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException ce) {
                throw ce;
            } catch (Throwable t) {
                Log.e(TAG, "Budget monitoring stopped with error: " + t.getMessage(), t);
            }
            return Unit.INSTANCE;
        }
    }

    public static void createBudgetAlertChannel(Context context) {
        if (context == null) {
            return;
        }
        Context appCtx = context.getApplicationContext();
        if (appCtx == null) {
            appCtx = context;
        }
        appContextRef.compareAndSet(null, appCtx);

        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        try {
            Object systemService = appCtx.getSystemService("notification");
            if (!(systemService instanceof NotificationManager)) {
                return;
            }
            NotificationManager notificationManager = (NotificationManager) systemService;
            Uri defaultSound = RingtoneManager.getDefaultUri(2);
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_BUDGET_ALERTS,
                    "বাজেট অ্যালার্ট (Budget Alerts)",
                    4);
            channel.setDescription("ক্যাটাগরি বাজেটের ৮০% ও ১০০% পূর্ণ হলে সতর্কবার্তা (Alerts when category spending reaches 80% or 100%)");
            channel.enableVibration(true);
            channel.setVibrationPattern(new long[]{0L, 250L, 150L, 300L});
            channel.setShowBadge(true);
            channel.setSound(defaultSound, null);
            notificationManager.createNotificationChannel(channel);
        } catch (Throwable t) {
            Log.e(TAG, "Failed creating budget alert channel: " + t.getMessage(), t);
        }
    }

    public static void startMonitoring(TakaPulseViewModel viewModel, Application application) {
        if (viewModel == null || application == null) {
            return;
        }
        Context appContext = application.getApplicationContext();
        if (appContext == null) {
            appContext = application;
        }
        appContextRef.set(appContext);
        createBudgetAlertChannel(appContext);

        synchronized (EVAL_LOCK) {
            if (monitoredVmRef.get() == viewModel) {
                return;
            }
            monitoredVmRef = new WeakReference<>(viewModel);
        }

        try {
            CoroutineScope scope = ViewModelKt.getViewModelScope(viewModel);
            MonitorBudgetsLambda block = new MonitorBudgetsLambda(viewModel, appContext, null);
            BuildersKt.launch$default(
                    scope,
                    DispatchersKt.getIO(Dispatchers.INSTANCE),
                    null,
                    block,
                    2,
                    null);
            Log.d(TAG, "Started continuous budget threshold monitoring");
        } catch (Throwable t) {
            Log.e(TAG, "Failed to start budget monitoring: " + t.getMessage(), t);
        }
    }

    public static void clearAlertsForBudget(BudgetItem budget) {
        Context ctx = appContextRef.get();
        if (ctx == null || budget == null) {
            return;
        }
        clearAlertsForBudget(ctx, budget);
    }

    public static void clearAlertsForBudget(Context context, BudgetItem budget) {
        if (context == null || budget == null) {
            return;
        }
        String monthYear = resolveMonthYear(budget.getMonthYear());
        String keySuffix = budget.getCategoryId() + "_" + monthYear;
        synchronized (EVAL_LOCK) {
            previousActiveKeys.remove(keySuffix);
            SharedPreferences prefs = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
            new SharedPrefsAlertStore(prefs).removeKeys(PREFIX_80 + keySuffix, PREFIX_100 + keySuffix);
        }
    }

    public static void evaluateBudgets(
            Context context,
            List<BudgetItem> budgets,
            String langCode,
            String currencySymbol) {
        if (context == null || budgets == null) {
            return;
        }
        Context appCtx = context.getApplicationContext();
        if (appCtx == null) {
            appCtx = context;
        }
        appContextRef.compareAndSet(null, appCtx);
        SharedPreferences prefs = appCtx.getSharedPreferences(PREFS_NAME, 0);
        evaluateBudgets(
                budgets,
                langCode,
                currencySymbol,
                new SharedPrefsAlertStore(prefs),
                new AndroidAlertNotifier(appCtx));
    }

    public static void evaluateBudgets(
            List<BudgetItem> budgets,
            String langCode,
            String currencySymbol,
            AlertStore store,
            AlertNotifier notifier) {
        if (budgets == null || store == null || notifier == null) {
            return;
        }

        String safeLang = (langCode != null && "bn".equalsIgnoreCase(langCode.trim())) ? "bn" : "en";
        String safeSymbol = (currencySymbol != null && !currencySymbol.trim().isEmpty())
                ? currencySymbol.trim()
                : "৳";

        synchronized (EVAL_LOCK) {
            Set<String> currentActiveKeys = new HashSet<>();
            for (BudgetItem item : budgets) {
                if (item != null) {
                    String monthYear = resolveMonthYear(item.getMonthYear());
                    currentActiveKeys.add(item.getCategoryId() + "_" + monthYear);
                }
            }

            Iterator<String> prevIt = previousActiveKeys.iterator();
            while (prevIt.hasNext()) {
                String prevKey = prevIt.next();
                if (!currentActiveKeys.contains(prevKey)) {
                    store.removeKeys(PREFIX_80 + prevKey, PREFIX_100 + prevKey);
                }
            }
            previousActiveKeys.clear();
            previousActiveKeys.addAll(currentActiveKeys);

            if (!store.getBoolean(KEY_BUDGET_ALERT_ENABLED, true)) {
                return;
            }

            boolean canPost = notifier.canPostNotifications();

            for (BudgetItem item : budgets) {
                if (item == null) {
                    continue;
                }
                double limit = item.getMonthlyLimit();
                double spent = item.getSpentAmount();
                if (limit <= 0.0d
                        || Double.isNaN(limit)
                        || Double.isInfinite(limit)
                        || Double.isNaN(spent)
                        || Double.isInfinite(spent)) {
                    continue;
                }

                String monthYear = resolveMonthYear(item.getMonthYear());
                String keySuffix = item.getCategoryId() + "_" + monthYear;
                String key80 = PREFIX_80 + keySuffix;
                String key100 = PREFIX_100 + keySuffix;

                boolean already80 = store.getBoolean(key80, false);
                boolean already100 = store.getBoolean(key100, false);

                boolean reached100 = (spent + EPSILON) >= limit;
                boolean reached80 = (spent + EPSILON) >= (limit * 0.8d);

                if (!reached80 && already80) {
                    store.removeKeys(key80);
                    already80 = false;
                }
                if (!reached100 && already100) {
                    store.removeKeys(key100);
                    already100 = false;
                }

                if (reached100 && !already100) {
                    if (canPost) {
                        BudgetAlertPayload payload = buildPayload(
                                item,
                                monthYear,
                                true,
                                spent,
                                limit,
                                safeLang,
                                safeSymbol);
                        notifier.notifyBudgetAlert(payload);
                        store.putBoolean(key80, true);
                        store.putBoolean(key100, true);
                    }
                } else if (!reached100 && reached80 && !already80) {
                    if (canPost) {
                        BudgetAlertPayload payload = buildPayload(
                                item,
                                monthYear,
                                false,
                                spent,
                                limit,
                                safeLang,
                                safeSymbol);
                        notifier.notifyBudgetAlert(payload);
                        store.putBoolean(key80, true);
                    }
                }
            }
        }
    }

    public static int computeNotificationId(long categoryId, boolean isExceeded100) {
        long safeCat = categoryId == Long.MIN_VALUE ? 0L : Math.abs(categoryId);
        int offset = (int) ((safeCat % 50000L) * 2L);
        return NOTIFICATION_ID_BUDGET_BASE + offset + (isExceeded100 ? 1 : 0);
    }

    static BudgetAlertPayload buildPayload(
            BudgetItem item,
            String monthYear,
            boolean isExceeded100,
            double spent,
            double limit,
            String langCode,
            String currencySymbol) {
        boolean isBangla = "bn".equals(langCode);
        String rawName = item.getCategoryName();
        String categoryName = (rawName != null && !rawName.trim().isEmpty())
                ? rawName.trim()
                : (isBangla ? "ক্যাটাগরি" : "Category");

        int pct = (int) Math.round((spent / limit) * 100.0d);
        if (isExceeded100 && pct < 100) {
            pct = 100;
        } else if (!isExceeded100 && pct < 80) {
            pct = 80;
        }

        String spentStr = formatMoney(currencySymbol, spent);
        String limitStr = formatMoney(currencySymbol, limit);
        String title;
        String body;

        if (isExceeded100) {
            double excess = Math.max(0.0d, spent - limit);
            String excessStr = formatMoney(currencySymbol, excess);
            if (isBangla) {
                title = "🚨 বাজেট সীমা অতিক্রম: " + categoryName;
                if (excess > 0.01d) {
                    body = categoryName + " ক্যাটাগরিতে আপনার " + limitStr + " বাজেটের "
                            + pct + "% (" + spentStr + ") খরচ হয়ে গেছে। অতিরিক্ত খরচ: "
                            + excessStr + "।";
                } else {
                    body = categoryName + " ক্যাটাগরিতে আপনার " + limitStr
                            + " বাজেটের ১০০% (" + spentStr + ") পূর্ণ হয়েছে।";
                }
            } else {
                title = "🚨 Budget Exceeded: " + categoryName;
                if (excess > 0.01d) {
                    body = "You've spent " + spentStr + " of your " + limitStr
                            + " " + categoryName + " budget (" + pct + "%). Exceeded by "
                            + excessStr + ".";
                } else {
                    body = "You've reached 100% of your " + limitStr + " budget for "
                            + categoryName + " (" + spentStr + " spent).";
                }
            }
        } else {
            double remaining = Math.max(0.0d, limit - spent);
            String remainingStr = formatMoney(currencySymbol, remaining);
            if (isBangla) {
                title = "⚠️ বাজেট সতর্কবার্তা (" + pct + "%): " + categoryName;
                body = categoryName + " ক্যাটাগরিতে আপনার বাজেটের " + pct + "% ("
                        + spentStr + " / " + limitStr + ") খরচ হয়েছে। অবশিষ্ট: "
                        + remainingStr + "।";
            } else {
                title = "⚠️ Budget Warning (" + pct + "%): " + categoryName;
                body = "You've used " + pct + "% (" + spentStr + " / " + limitStr
                        + ") of your " + categoryName + " budget. Remaining: "
                        + remainingStr + ".";
            }
        }

        int notificationId = computeNotificationId(item.getCategoryId(), isExceeded100);
        int requestCode = PENDING_INTENT_REQUEST_BASE + (notificationId - NOTIFICATION_ID_BUDGET_BASE);
        return new BudgetAlertPayload(
                notificationId,
                requestCode,
                item.getCategoryId(),
                categoryName,
                monthYear,
                isExceeded100,
                pct,
                spent,
                limit,
                title,
                body);
    }

    private static String formatMoney(String symbol, double amount) {
        double safeAmount = Double.isNaN(amount) || Double.isInfinite(amount) ? 0.0d : amount;
        boolean isWhole = Math.abs(safeAmount - Math.rint(safeAmount)) < 0.005d;
        String pattern = isWhole ? "%,.0f" : "%,.2f";
        String formatted = String.format(Locale.US, pattern, Arrays.copyOf(new Object[]{Double.valueOf(safeAmount)}, 1));
        return symbol + " " + formatted;
    }

    private static String resolveMonthYear(String rawMonthYear) {
        if (rawMonthYear != null && !rawMonthYear.trim().isEmpty()) {
            return rawMonthYear.trim();
        }
        try {
            String current = DateTimeUtils.INSTANCE.getCurrentMonthYear();
            if (current != null && !current.trim().isEmpty()) {
                return current.trim();
            }
        } catch (Throwable ignored) {
        }
        return "current";
    }

    public static void onIntentReceived(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            String route = intent.getStringExtra(EXTRA_NAVIGATE_TO);
            if (route == null) {
                return;
            }
            String trimmed = route.trim();
            if (!isAllowedRoute(trimmed)) {
                return;
            }
            intent.removeExtra(EXTRA_NAVIGATE_TO);
            pendingRoute.set(trimmed);
            dispatchPendingNavigation();
        } catch (Throwable t) {
            Log.e(TAG, "Error handling notification navigation intent: " + t.getMessage(), t);
        }
    }

    public static void onNavControllerAvailable(NavHostController navController) {
        if (navController == null) {
            return;
        }
        synchronized (NAV_LOCK) {
            if (navControllerRef.get() != navController) {
                navControllerRef = new WeakReference<>(navController);
            }
        }
        if (pendingRoute.get() != null) {
            dispatchPendingNavigation();
        }
    }

    private static void dispatchPendingNavigation() {
        if (pendingRoute.get() == null) {
            return;
        }
        final NavHostController nav;
        synchronized (NAV_LOCK) {
            nav = navControllerRef.get();
        }
        if (nav == null) {
            return;
        }
        try {
            new Handler(Looper.getMainLooper()).post(new Runnable() {
                @Override
                public void run() {
                    String target = pendingRoute.getAndSet(null);
                    if (target == null) {
                        return;
                    }
                    try {
                        NavDestination current = nav.getCurrentDestination();
                        if (current == null) {
                            pendingRoute.compareAndSet(null, target);
                            return;
                        }
                        if (!target.equals(current.getRoute())) {
                            NavController.navigate$default(nav, target, null, null, 6, null);
                        }
                    } catch (Throwable t) {
                        Log.w(TAG, "Deferred navigation failed for route=" + target + ": " + t.getMessage());
                    }
                }
            });
        } catch (Throwable t) {
            Log.e(TAG, "Failed posting navigation callback: " + t.getMessage(), t);
        }
    }

    private static boolean isAllowedRoute(String route) {
        return ROUTE_BUDGETS.equals(route)
                || "recurring".equals(route)
                || "debts".equals(route)
                || "home".equals(route)
                || "analytics".equals(route)
                || "settings".equals(route)
                || "wallets".equals(route);
    }
}
