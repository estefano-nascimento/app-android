package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultTaskExecutor extends TaskExecutor {
    private volatile Handler FlutterError;
    private final Object ColorUtils = new Object();
    private final ExecutorService IsEnabledMessageCompanion = Executors.newFixedThreadPool(4, new ThreadFactory() { // from class: androidx.arch.core.executor.DefaultTaskExecutor.1
        private final AtomicInteger ColorUtils = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            StringBuilder sb = new StringBuilder("arch_disk_io_");
            sb.append(this.ColorUtils.getAndIncrement());
            thread.setName(sb.toString());
            return thread;
        }
    });

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void IsEnabledMessageCompanion(Runnable runnable) {
        this.IsEnabledMessageCompanion.execute(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void ColorUtilsCompanion(Runnable runnable) {
        if (this.FlutterError == null) {
            synchronized (this.ColorUtils) {
                if (this.FlutterError == null) {
                    this.FlutterError = IsEnabledMessageCompanion(Looper.getMainLooper());
                }
            }
        }
        this.FlutterError.post(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final boolean IsEnabledMessage() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private static Handler IsEnabledMessageCompanion(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Api28Impl.ColorUtilsCompanion(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        public static Handler ColorUtilsCompanion(Looper looper) {
            return Handler.createAsync(looper);
        }
    }
}
