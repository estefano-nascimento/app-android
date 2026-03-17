package androidx.camera.core.impl.utils.executor;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
final class IoExecutor implements Executor {
    private static volatile Executor ColorUtilsCompanion;
    private final ExecutorService ColorUtils = Executors.newFixedThreadPool(2, new ThreadFactory() { // from class: androidx.camera.core.impl.utils.executor.IoExecutor.1
        private final AtomicInteger ColorUtils = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.ColorUtils.getAndIncrement())));
            return thread;
        }
    });

    IoExecutor() {
    }

    static Executor IsEnabledMessageCompanion() {
        if (ColorUtilsCompanion != null) {
            return ColorUtilsCompanion;
        }
        synchronized (IoExecutor.class) {
            if (ColorUtilsCompanion == null) {
                ColorUtilsCompanion = new IoExecutor();
            }
        }
        return ColorUtilsCompanion;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.ColorUtils.execute(runnable);
    }
}
