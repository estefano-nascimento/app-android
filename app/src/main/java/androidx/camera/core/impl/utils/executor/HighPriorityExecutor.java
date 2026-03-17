package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
final class HighPriorityExecutor implements Executor {
    private static volatile Executor FlutterError;
    private final ExecutorService IsEnabledMessage = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: androidx.camera.core.impl.utils.executor.HighPriorityExecutor.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    });

    HighPriorityExecutor() {
    }

    static Executor ColorUtils() {
        if (FlutterError != null) {
            return FlutterError;
        }
        synchronized (HighPriorityExecutor.class) {
            if (FlutterError == null) {
                FlutterError = new HighPriorityExecutor();
            }
        }
        return FlutterError;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.IsEnabledMessage.execute(runnable);
    }
}
