package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraXExecutors {
    private CameraXExecutors() {
    }

    public static ScheduledExecutorService ColorUtilsCompanion() {
        return MainThreadExecutor.IsEnabledMessageCompanion();
    }

    public static Executor IsEnabledMessageCompanion() {
        return IoExecutor.IsEnabledMessageCompanion();
    }

    public static Executor FlutterError() {
        return DirectExecutor.ColorUtils();
    }

    public static Executor IsEnabledMessageCompanion(Executor executor) {
        return new SequentialExecutor(executor);
    }

    public static ScheduledExecutorService IsEnabledMessageCompanion(Handler handler) {
        return new HandlerScheduledExecutorService(handler);
    }

    public static Executor ColorUtils() {
        return HighPriorityExecutor.ColorUtils();
    }
}
