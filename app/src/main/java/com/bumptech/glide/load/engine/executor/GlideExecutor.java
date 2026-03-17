package com.bumptech.glide.load.engine.executor;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
public final class GlideExecutor implements ExecutorService {
    private static volatile int IsEnabledMessage;
    private static final long IsEnabledMessageCompanion = TimeUnit.SECONDS.toMillis(10);
    private final ExecutorService FlutterError;

    public static GlideExecutor FlutterError() {
        return new GlideExecutor(new ThreadPoolExecutor(0, Integer.MAX_VALUE, IsEnabledMessageCompanion, TimeUnit.MILLISECONDS, new SynchronousQueue(), new DefaultThreadFactory("source-unlimited", UncaughtThrowableStrategy.ColorUtilsCompanion, false)));
    }

    GlideExecutor(ExecutorService executorService) {
        this.FlutterError = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.FlutterError.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        return this.FlutterError.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.FlutterError.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.FlutterError.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.FlutterError.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.FlutterError.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t) {
        return this.FlutterError.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        return this.FlutterError.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        this.FlutterError.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        return this.FlutterError.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return this.FlutterError.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return this.FlutterError.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.FlutterError.awaitTermination(j, timeUnit);
    }

    public final String toString() {
        return this.FlutterError.toString();
    }

    public interface UncaughtThrowableStrategy {
        public static final UncaughtThrowableStrategy ColorUtils = new UncaughtThrowableStrategy() { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy.1
            @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
            public final void ColorUtils(Throwable th) {
            }
        };
        public static final UncaughtThrowableStrategy ColorUtilsCompanion;
        public static final UncaughtThrowableStrategy IsEnabledMessage;
        public static final UncaughtThrowableStrategy IsEnabledMessageCompanion;

        void ColorUtils(Throwable th);

        static {
            UncaughtThrowableStrategy uncaughtThrowableStrategy = new UncaughtThrowableStrategy() { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy.2
                @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
                public final void ColorUtils(Throwable th) {
                }
            };
            IsEnabledMessage = uncaughtThrowableStrategy;
            IsEnabledMessageCompanion = new UncaughtThrowableStrategy() { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy.3
                @Override // com.bumptech.glide.load.engine.executor.GlideExecutor.UncaughtThrowableStrategy
                public final void ColorUtils(Throwable th) {
                    throw new RuntimeException("Request threw uncaught throwable", th);
                }
            };
            ColorUtilsCompanion = uncaughtThrowableStrategy;
        }
    }

    static final class DefaultThreadFactory implements ThreadFactory {
        private final String ColorUtils;
        final boolean ColorUtilsCompanion;
        private int IsEnabledMessage;
        final UncaughtThrowableStrategy IsEnabledMessageCompanion;

        DefaultThreadFactory(String str, UncaughtThrowableStrategy uncaughtThrowableStrategy, boolean z) {
            this.ColorUtils = str;
            this.IsEnabledMessageCompanion = uncaughtThrowableStrategy;
            this.ColorUtilsCompanion = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread;
            synchronized (this) {
                StringBuilder sb = new StringBuilder("glide-");
                sb.append(this.ColorUtils);
                sb.append("-thread-");
                sb.append(this.IsEnabledMessage);
                thread = new Thread(runnable, sb.toString()) { // from class: com.bumptech.glide.load.engine.executor.GlideExecutor.DefaultThreadFactory.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(9);
                        if (DefaultThreadFactory.this.ColorUtilsCompanion) {
                            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                        }
                        try {
                            super.run();
                        } catch (Throwable th) {
                            DefaultThreadFactory.this.IsEnabledMessageCompanion.ColorUtils(th);
                        }
                    }
                };
                this.IsEnabledMessage++;
            }
            return thread;
        }
    }

    public static final class Builder {
        private final boolean ColorUtils;
        private long ColorUtilsCompanion;
        int FlutterError;
        int IsEnabledMessage;
        String IsEnabledMessageCompanion;
        private UncaughtThrowableStrategy WakelockPlusApiCompanion = UncaughtThrowableStrategy.ColorUtilsCompanion;

        Builder(boolean z) {
            this.ColorUtils = z;
        }

        public final GlideExecutor IsEnabledMessageCompanion() {
            if (TextUtils.isEmpty(this.IsEnabledMessageCompanion)) {
                StringBuilder sb = new StringBuilder("Name must be non-null and non-empty, but given: ");
                sb.append(this.IsEnabledMessageCompanion);
                throw new IllegalArgumentException(sb.toString());
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.IsEnabledMessage, this.FlutterError, this.ColorUtilsCompanion, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new DefaultThreadFactory(this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion, this.ColorUtils));
            if (this.ColorUtilsCompanion != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new GlideExecutor(threadPoolExecutor);
        }
    }

    public static GlideExecutor IsEnabledMessage() {
        if (IsEnabledMessage == 0) {
            IsEnabledMessage = Math.min(4, RuntimeCompat.FlutterError());
        }
        int i = IsEnabledMessage >= 4 ? 2 : 1;
        Builder builder = new Builder(true);
        builder.IsEnabledMessage = i;
        builder.FlutterError = i;
        builder.IsEnabledMessageCompanion = "animation";
        return builder.IsEnabledMessageCompanion();
    }

    public static GlideExecutor ColorUtils() {
        Builder builder = new Builder(true);
        builder.IsEnabledMessage = 1;
        builder.FlutterError = 1;
        builder.IsEnabledMessageCompanion = "disk-cache";
        return builder.IsEnabledMessageCompanion();
    }

    public static GlideExecutor IsEnabledMessageCompanion() {
        Builder builder = new Builder(false);
        if (IsEnabledMessage == 0) {
            IsEnabledMessage = Math.min(4, RuntimeCompat.FlutterError());
        }
        int i = IsEnabledMessage;
        builder.IsEnabledMessage = i;
        builder.FlutterError = i;
        builder.IsEnabledMessageCompanion = "source";
        return builder.IsEnabledMessageCompanion();
    }
}
