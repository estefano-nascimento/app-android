package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
final class MainThreadExecutor {
    private static volatile ScheduledExecutorService IsEnabledMessage;

    private MainThreadExecutor() {
    }

    static ScheduledExecutorService IsEnabledMessageCompanion() {
        if (IsEnabledMessage != null) {
            return IsEnabledMessage;
        }
        synchronized (MainThreadExecutor.class) {
            if (IsEnabledMessage == null) {
                IsEnabledMessage = new HandlerScheduledExecutorService(new Handler(Looper.getMainLooper()));
            }
        }
        return IsEnabledMessage;
    }
}
