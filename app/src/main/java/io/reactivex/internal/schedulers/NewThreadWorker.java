package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class NewThreadWorker extends Scheduler.Worker implements Disposable {
    public final ScheduledExecutorService FlutterError;
    public volatile boolean IsEnabledMessageCompanion;

    public NewThreadWorker(ThreadFactory threadFactory) {
        this.FlutterError = SchedulerPoolFactory.IsEnabledMessage(threadFactory);
    }

    @Override // io.reactivex.Scheduler.Worker
    public Disposable schedule(Runnable runnable) {
        return schedule(runnable, 0L, null);
    }

    @Override // io.reactivex.Scheduler.Worker
    public Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.IsEnabledMessageCompanion) {
            return EmptyDisposable.INSTANCE;
        }
        return IsEnabledMessageCompanion(runnable, j, timeUnit, null);
    }

    public final Disposable ColorUtilsCompanion(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(RxJavaPlugins.ColorUtilsCompanion(runnable));
        try {
            if (j <= 0) {
                futureSchedule = this.FlutterError.submit(scheduledDirectTask);
            } else {
                futureSchedule = this.FlutterError.schedule(scheduledDirectTask, j, timeUnit);
            }
            scheduledDirectTask.IsEnabledMessage(futureSchedule);
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.IsEnabledMessageCompanion(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public final Disposable IsEnabledMessage(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        Runnable runnableColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(runnable);
        if (j2 <= 0) {
            InstantPeriodicTask instantPeriodicTask = new InstantPeriodicTask(runnableColorUtilsCompanion, this.FlutterError);
            try {
                if (j <= 0) {
                    futureSchedule = this.FlutterError.submit(instantPeriodicTask);
                } else {
                    futureSchedule = this.FlutterError.schedule(instantPeriodicTask, j, timeUnit);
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
            scheduledDirectPeriodicTask.IsEnabledMessage(this.FlutterError.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            RxJavaPlugins.IsEnabledMessageCompanion(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public final ScheduledRunnable IsEnabledMessageCompanion(Runnable runnable, long j, TimeUnit timeUnit, DisposableContainer disposableContainer) {
        Future<?> futureSchedule;
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(RxJavaPlugins.ColorUtilsCompanion(runnable), disposableContainer);
        if (disposableContainer != null && !disposableContainer.ColorUtilsCompanion(scheduledRunnable)) {
            return scheduledRunnable;
        }
        try {
            if (j <= 0) {
                futureSchedule = this.FlutterError.submit((Callable) scheduledRunnable);
            } else {
                futureSchedule = this.FlutterError.schedule((Callable) scheduledRunnable, j, timeUnit);
            }
            scheduledRunnable.ColorUtils(futureSchedule);
        } catch (RejectedExecutionException e) {
            if (disposableContainer != null) {
                disposableContainer.IsEnabledMessage(scheduledRunnable);
            }
            RxJavaPlugins.IsEnabledMessageCompanion(e);
        }
        return scheduledRunnable;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.IsEnabledMessageCompanion) {
            return;
        }
        this.IsEnabledMessageCompanion = true;
        this.FlutterError.shutdownNow();
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.IsEnabledMessageCompanion;
    }
}
