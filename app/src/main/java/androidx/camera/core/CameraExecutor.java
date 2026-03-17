package androidx.camera.core;

import androidx.camera.core.impl.CameraFactory;
import androidx.core.util.Preconditions;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
class CameraExecutor implements Executor {
    private static final ThreadFactory FlutterError = new ThreadFactory() { // from class: androidx.camera.core.CameraExecutor.1
        private final AtomicInteger ColorUtilsCompanion = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.ColorUtilsCompanion.getAndIncrement())));
            return thread;
        }
    };
    final Object IsEnabledMessage = new Object();
    ThreadPoolExecutor ColorUtilsCompanion = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), FlutterError);

    CameraExecutor() {
    }

    final void IsEnabledMessage(CameraFactory cameraFactory) {
        ThreadPoolExecutor threadPoolExecutor;
        Preconditions.IsEnabledMessage(cameraFactory);
        synchronized (this.IsEnabledMessage) {
            if (this.ColorUtilsCompanion.isShutdown()) {
                this.ColorUtilsCompanion = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), FlutterError);
            }
            threadPoolExecutor = this.ColorUtilsCompanion;
        }
        int iMax = Math.max(1, cameraFactory.IsEnabledMessage().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        Preconditions.IsEnabledMessage(runnable);
        synchronized (this.IsEnabledMessage) {
            this.ColorUtilsCompanion.execute(runnable);
        }
    }
}
