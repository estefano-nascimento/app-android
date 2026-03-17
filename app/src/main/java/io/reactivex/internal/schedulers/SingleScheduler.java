package io.reactivex.internal.schedulers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleScheduler extends Scheduler {
    static final ScheduledExecutorService ColorUtils;
    static final RxThreadFactory IsEnabledMessageCompanion;
    final ThreadFactory FlutterError;
    final AtomicReference<ScheduledExecutorService> IsEnabledMessage;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        ColorUtils = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        IsEnabledMessageCompanion = new RxThreadFactory("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public SingleScheduler() {
        this(IsEnabledMessageCompanion);
    }

    private SingleScheduler(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.IsEnabledMessage = atomicReference;
        this.FlutterError = threadFactory;
        atomicReference.lazySet(SchedulerPoolFactory.IsEnabledMessage(threadFactory));
    }

    @Override // io.reactivex.Scheduler
    public final void start() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceIsEnabledMessage = null;
        do {
            scheduledExecutorService = this.IsEnabledMessage.get();
            if (scheduledExecutorService != ColorUtils) {
                if (scheduledExecutorServiceIsEnabledMessage != null) {
                    scheduledExecutorServiceIsEnabledMessage.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceIsEnabledMessage == null) {
                scheduledExecutorServiceIsEnabledMessage = SchedulerPoolFactory.IsEnabledMessage(this.FlutterError);
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, scheduledExecutorService, scheduledExecutorServiceIsEnabledMessage));
    }

    @Override // io.reactivex.Scheduler
    public final void shutdown() {
        ScheduledExecutorService andSet;
        ScheduledExecutorService scheduledExecutorService = this.IsEnabledMessage.get();
        ScheduledExecutorService scheduledExecutorService2 = ColorUtils;
        if (scheduledExecutorService == scheduledExecutorService2 || (andSet = this.IsEnabledMessage.getAndSet(scheduledExecutorService2)) == scheduledExecutorService2) {
            return;
        }
        andSet.shutdownNow();
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new ScheduledWorker(this.IsEnabledMessage.get());
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.ColorUtilsCompanion(runnable));
        try {
            if (j <= 0) {
                futureSchedule = this.IsEnabledMessage.get().submit(scheduledDirectTask);
            } else {
                futureSchedule = this.IsEnabledMessage.get().schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.IsEnabledMessage(futureSchedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.IsEnabledMessageCompanion(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    public final Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        Runnable runnableColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(runnable);
        if (j2 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.IsEnabledMessage.get();
            InstantPeriodicTask instantPeriodicTask = new InstantPeriodicTask(runnableColorUtilsCompanion, scheduledExecutorService);
            try {
                if (j <= 0) {
                    futureSchedule = scheduledExecutorService.submit(instantPeriodicTask);
                } else {
                    futureSchedule = scheduledExecutorService.schedule(instantPeriodicTask, j, timeUnit);
                }
                instantPeriodicTask.IsEnabledMessageCompanion(futureSchedule);
                return instantPeriodicTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.IsEnabledMessageCompanion(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableColorUtilsCompanion);
        try {
            scheduledDirectPeriodicTask.IsEnabledMessage(this.IsEnabledMessage.get().scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            RxJavaPlugins.IsEnabledMessageCompanion(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    static final class ScheduledWorker extends Scheduler.Worker {
        volatile boolean ColorUtilsCompanion;
        final ScheduledExecutorService FlutterError;
        final CompositeDisposable IsEnabledMessage = new CompositeDisposable();

        ScheduledWorker(ScheduledExecutorService scheduledExecutorService) {
            this.FlutterError = scheduledExecutorService;
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> futureSchedule;
            if (this.ColorUtilsCompanion) {
                return EmptyDisposable.INSTANCE;
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.ColorUtilsCompanion(runnable), this.IsEnabledMessage);
            this.IsEnabledMessage.ColorUtilsCompanion(scheduledRunnable);
            try {
                if (j <= 0) {
                    futureSchedule = this.FlutterError.submit((Callable) scheduledRunnable);
                } else {
                    futureSchedule = this.FlutterError.schedule((Callable) scheduledRunnable, j, timeUnit);
                }
                scheduledRunnable.ColorUtils(futureSchedule);
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                dispose();
                RxJavaPlugins.IsEnabledMessageCompanion(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
