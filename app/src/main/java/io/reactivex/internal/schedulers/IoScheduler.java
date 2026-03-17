package io.reactivex.internal.schedulers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class IoScheduler extends Scheduler {
    static final ThreadWorker ColorUtils;
    static final RxThreadFactory ColorUtilsCompanion;
    static final CachedWorkerPool FlutterError;
    static final RxThreadFactory IsEnabledMessage;
    private static final TimeUnit ToggleMessageCompanion = TimeUnit.SECONDS;
    private static final long WakelockPlusApi = Long.getLong("rx2.io-keep-alive-time", 60).longValue();
    final AtomicReference<CachedWorkerPool> IsEnabledMessageCompanion;
    final ThreadFactory Messages_gKt;

    static {
        ThreadWorker threadWorker = new ThreadWorker(new RxThreadFactory("RxCachedThreadSchedulerShutdown"));
        ColorUtils = threadWorker;
        threadWorker.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxCachedThreadScheduler", iMax);
        ColorUtilsCompanion = rxThreadFactory;
        IsEnabledMessage = new RxThreadFactory("RxCachedWorkerPoolEvictor", iMax);
        CachedWorkerPool cachedWorkerPool = new CachedWorkerPool(0L, null, rxThreadFactory);
        FlutterError = cachedWorkerPool;
        cachedWorkerPool.FlutterError();
    }

    static final class CachedWorkerPool implements Runnable {
        final CompositeDisposable ColorUtils;
        final long ColorUtilsCompanion;
        private final ScheduledExecutorService FlutterError;
        final ThreadFactory IsEnabledMessage;
        final ConcurrentLinkedQueue<ThreadWorker> IsEnabledMessageCompanion;
        private final Future<?> ToggleMessage;

        CachedWorkerPool(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.ColorUtilsCompanion = nanos;
            this.IsEnabledMessageCompanion = new ConcurrentLinkedQueue<>();
            this.ColorUtils = new CompositeDisposable();
            this.IsEnabledMessage = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, IoScheduler.IsEnabledMessage);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.FlutterError = scheduledExecutorServiceNewScheduledThreadPool;
            this.ToggleMessage = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.IsEnabledMessageCompanion.isEmpty()) {
                return;
            }
            long jNanoTime = System.nanoTime();
            for (ThreadWorker threadWorker : this.IsEnabledMessageCompanion) {
                if (threadWorker.ColorUtilsCompanion > jNanoTime) {
                    return;
                }
                if (this.IsEnabledMessageCompanion.remove(threadWorker) && this.ColorUtils.IsEnabledMessageCompanion(threadWorker)) {
                    threadWorker.dispose();
                }
            }
        }

        static long IsEnabledMessageCompanion() {
            return System.nanoTime();
        }

        final void FlutterError() {
            this.ColorUtils.dispose();
            Future<?> future = this.ToggleMessage;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.FlutterError;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    public IoScheduler() {
        this(ColorUtilsCompanion);
    }

    private IoScheduler(ThreadFactory threadFactory) {
        this.Messages_gKt = threadFactory;
        this.IsEnabledMessageCompanion = new AtomicReference<>(FlutterError);
        start();
    }

    @Override // io.reactivex.Scheduler
    public final void start() {
        CachedWorkerPool cachedWorkerPool = new CachedWorkerPool(WakelockPlusApi, ToggleMessageCompanion, this.Messages_gKt);
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, FlutterError, cachedWorkerPool)) {
            return;
        }
        cachedWorkerPool.FlutterError();
    }

    @Override // io.reactivex.Scheduler
    public final void shutdown() {
        CachedWorkerPool cachedWorkerPool;
        CachedWorkerPool cachedWorkerPool2;
        do {
            cachedWorkerPool = this.IsEnabledMessageCompanion.get();
            cachedWorkerPool2 = FlutterError;
            if (cachedWorkerPool == cachedWorkerPool2) {
                return;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, cachedWorkerPool, cachedWorkerPool2));
        cachedWorkerPool.FlutterError();
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new EventLoopWorker(this.IsEnabledMessageCompanion.get());
    }

    static final class EventLoopWorker extends Scheduler.Worker {
        private final CachedWorkerPool FlutterError;
        private final ThreadWorker IsEnabledMessageCompanion;
        final AtomicBoolean IsEnabledMessage = new AtomicBoolean();
        private final CompositeDisposable ColorUtilsCompanion = new CompositeDisposable();

        EventLoopWorker(CachedWorkerPool cachedWorkerPool) {
            ThreadWorker threadWorker;
            ThreadWorker threadWorker2;
            this.FlutterError = cachedWorkerPool;
            if (cachedWorkerPool.ColorUtils.isDisposed()) {
                threadWorker2 = IoScheduler.ColorUtils;
            } else {
                while (true) {
                    if (!cachedWorkerPool.IsEnabledMessageCompanion.isEmpty()) {
                        threadWorker = cachedWorkerPool.IsEnabledMessageCompanion.poll();
                        if (threadWorker != null) {
                            break;
                        }
                    } else {
                        threadWorker = new ThreadWorker(cachedWorkerPool.IsEnabledMessage);
                        cachedWorkerPool.ColorUtils.ColorUtilsCompanion(threadWorker);
                        break;
                    }
                }
                threadWorker2 = threadWorker;
            }
            this.IsEnabledMessageCompanion = threadWorker2;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessage.compareAndSet(false, true)) {
                this.ColorUtilsCompanion.dispose();
                CachedWorkerPool cachedWorkerPool = this.FlutterError;
                ThreadWorker threadWorker = this.IsEnabledMessageCompanion;
                threadWorker.ColorUtilsCompanion = CachedWorkerPool.IsEnabledMessageCompanion() + cachedWorkerPool.ColorUtilsCompanion;
                cachedWorkerPool.IsEnabledMessageCompanion.offer(threadWorker);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.get();
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.ColorUtilsCompanion.isDisposed()) {
                return EmptyDisposable.INSTANCE;
            }
            return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(runnable, j, timeUnit, this.ColorUtilsCompanion);
        }
    }

    static final class ThreadWorker extends NewThreadWorker {
        long ColorUtilsCompanion;

        ThreadWorker(ThreadFactory threadFactory) {
            super(threadFactory);
            this.ColorUtilsCompanion = 0L;
        }
    }
}
