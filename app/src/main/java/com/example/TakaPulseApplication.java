package com.example;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Process;
import android.util.Log;
import coil.ImageLoader;
import coil.ImageLoaderFactory;
import coil.disk.DiskCache;
import coil.memory.MemoryCache;
import coil.request.CachePolicy;
import com.example.util.NotificationHelper;
import java.io.File;
import java.lang.Thread;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: TakaPulseApplication.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u00012\u00020\u0002:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0002¨\u0006\u000b"}, d2 = {"Lcom/example/TakaPulseApplication;", "Landroid/app/Application;", "Lcoil/ImageLoaderFactory;", "<init>", "()V", "onCreate", "", "newImageLoader", "Lcoil/ImageLoader;", "setupGlobalCrashHandler", "Companion", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes8.dex */
public final class TakaPulseApplication extends Application implements ImageLoaderFactory {
    public static final String EXTRA_CRASH_MESSAGE = "extra_crash_message";
    public static final String EXTRA_CRASH_RECOVERED = "extra_crash_recovered";
    private static final String KEY_CRASH_COUNT = "crash_count";
    private static final String KEY_LAST_CRASH_TIME = "last_crash_timestamp";
    private static final long MIN_RESTART_INTERVAL_MS = 4000;
    private static final String PREFS_CRASH = "taka_pulse_crash_prefs";
    public static final int $stable = 8;

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        setupGlobalCrashHandler();
        NotificationHelper.INSTANCE.createNotificationChannels(this);
    }

    public ImageLoader newImageLoader() {
        return new ImageLoader.Builder(this).memoryCache(new Function0() { // from class: com.example.TakaPulseApplication$$ExternalSyntheticLambda1
            public final Object invoke() {
                MemoryCache build;
                build = new MemoryCache.Builder(TakaPulseApplication.this).maxSizePercent(0.2d).build();
                return build;
            }
        }).diskCache(new Function0() { // from class: com.example.TakaPulseApplication$$ExternalSyntheticLambda2
            public final Object invoke() {
                DiskCache build;
                build = new DiskCache.Builder().directory(new File(TakaPulseApplication.this.getCacheDir(), "image_cache")).maxSizeBytes(41943040L).build();
                return build;
            }
        }).memoryCachePolicy(CachePolicy.ENABLED).diskCachePolicy(CachePolicy.ENABLED).crossfade(true).respectCacheHeaders(false).build();
    }

    private final void setupGlobalCrashHandler() {
        final Thread.UncaughtExceptionHandler defaultHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.example.TakaPulseApplication$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                TakaPulseApplication.setupGlobalCrashHandler$lambda$3(TakaPulseApplication.this, defaultHandler, thread, th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void setupGlobalCrashHandler$lambda$3(TakaPulseApplication this$0, Thread.UncaughtExceptionHandler $defaultHandler, Thread thread, Throwable throwable) {
        try {
            try {
                Log.e("TakaPulseCrashHandler", "Uncaught exception on " + thread.getName() + ": " + throwable.getMessage(), throwable);
                SharedPreferences prefs = this$0.getSharedPreferences(PREFS_CRASH, 0);
                long lastCrashTime = prefs.getLong(KEY_LAST_CRASH_TIME, 0L);
                long now = System.currentTimeMillis();
                int crashCount = prefs.getInt(KEY_CRASH_COUNT, 0);
                if (now - lastCrashTime >= MIN_RESTART_INTERVAL_MS) {
                    SharedPreferences.Editor putInt = prefs.edit().putLong(KEY_LAST_CRASH_TIME, now).putInt(KEY_CRASH_COUNT, crashCount + 1);
                    String localizedMessage = throwable.getLocalizedMessage();
                    String str = "Unknown error";
                    if (localizedMessage == null) {
                        localizedMessage = "Unknown error";
                    }
                    putInt.putString("last_error_message", localizedMessage).apply();
                    Intent restartIntent = new Intent(this$0.getApplicationContext(), (Class<?>) MainActivity.class);
                    restartIntent.addFlags(268468224);
                    restartIntent.putExtra(EXTRA_CRASH_RECOVERED, true);
                    String localizedMessage2 = throwable.getLocalizedMessage();
                    if (localizedMessage2 != null) {
                        str = localizedMessage2;
                    }
                    restartIntent.putExtra(EXTRA_CRASH_MESSAGE, str);
                    this$0.startActivity(restartIntent);
                    Process.killProcess(Process.myPid());
                    System.exit(10);
                } else {
                    Log.w("TakaPulseCrashHandler", "Crash loop detected, delegating to OS handler.");
                    if ($defaultHandler != null) {
                        $defaultHandler.uncaughtException(thread, throwable);
                    }
                }
            } catch (Exception e) {
                e = e;
                Log.e("TakaPulseCrashHandler", "Error in crash handler: " + e.getMessage(), e);
                if ($defaultHandler != null) {
                    $defaultHandler.uncaughtException(thread, throwable);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
