package com.example.util;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¨\u0006\f"}, d2 = {"Lcom/example/util/SafeActivityLauncher;", "", "<init>", "()V", "launchSafely", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "fallbackMessage", "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes10.dex */
public final class SafeActivityLauncher {
    public static final int $stable = 0;
    public static final SafeActivityLauncher INSTANCE = new SafeActivityLauncher();

    private SafeActivityLauncher() {
    }

    public static /* synthetic */ boolean launchSafely$default(SafeActivityLauncher safeActivityLauncher, Context context, Intent intent, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return safeActivityLauncher.launchSafely(context, intent, str);
    }

    public final boolean launchSafely(Context context, Intent intent, String fallbackMessage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            Log.e("SafeActivityLauncher", "Failed to launch intent safely: " + e.getMessage(), e);
            if (fallbackMessage == null) {
                fallbackMessage = "অনুরোধটি সম্পন্ন করার জন্য ফোনে উপযুক্ত কোনো অ্যাপ পাওয়া যায়নি।";
            }
            try {
                Toast.makeText(context, fallbackMessage, 0).show();
            } catch (Throwable th) {
                Log.e("SafeActivityLauncher", "Failed to show toast: " + th.getMessage());
            }
            return false;
        }
    }
}
