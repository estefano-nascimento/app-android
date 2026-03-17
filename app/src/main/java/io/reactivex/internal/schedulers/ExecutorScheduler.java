package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ExecutorScheduler extends Scheduler {
    static final Scheduler ColorUtils = Schedulers.ColorUtils();
    final Executor ColorUtilsCompanion;
    final boolean FlutterError;

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new ExecutorWorker(this.ColorUtilsCompanion, this.FlutterError);
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable) {
        Runnable runnableColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(runnable);
        try {
            if (this.ColorUtilsCompanion instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableColorUtilsCompanion);
                scheduledDirectTask.IsEnabledMessage(((ExecutorService) this.ColorUtilsCompanion).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.FlutterError) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnableColorUtilsCompanion, null);
                this.ColorUtilsCompanion.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnableColorUtilsCompanion);
            this.ColorUtilsCompanion.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e) {
            RxJavaPlugins.IsEnabledMessageCompanion(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(runnable);
        if (this.ColorUtilsCompanion instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableColorUtilsCompanion);
                scheduledDirectTask.IsEnabledMessage(((ScheduledExecutorService) this.ColorUtilsCompanion).schedule(scheduledDirectTask, j, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.IsEnabledMessageCompanion(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        DelayedRunnable delayedRunnable = new DelayedRunnable(runnableColorUtilsCompanion);
        DisposableHelper.ColorUtilsCompanion(delayedRunnable.IsEnabledMessage, ColorUtils.scheduleDirect(new DelayedDispose(delayedRunnable), j, timeUnit));
        return delayedRunnable;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (this.ColorUtilsCompanion instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(RxJavaPlugins.ColorUtilsCompanion(runnable));
                scheduledDirectPeriodicTask.IsEnabledMessage(((ScheduledExecutorService) this.ColorUtilsCompanion).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
                return scheduledDirectPeriodicTask;
            } catch (RejectedExecutionException e) {
                RxJavaPlugins.IsEnabledMessageCompanion(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        return super.schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
    }

    public static final class ExecutorWorker extends Scheduler.Worker implements Runnable {
        final Executor ColorUtils;
        volatile boolean IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;
        final AtomicInteger ToggleMessageCompanion = new AtomicInteger();
        final CompositeDisposable FlutterError = new CompositeDisposable();
        final MpscLinkedQueue<Runnable> ColorUtilsCompanion = new MpscLinkedQueue<>();

        public ExecutorWorker(Executor executor, boolean z) {
            this.ColorUtils = executor;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable) {
            Disposable booleanRunnable;
            if (this.IsEnabledMessage) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableColorUtilsCompanion = RxJavaPlugins.ColorUtilsCompanion(runnable);
            if (this.IsEnabledMessageCompanion) {
                booleanRunnable = new InterruptibleRunnable(runnableColorUtilsCompanion, this.FlutterError);
                this.FlutterError.ColorUtilsCompanion(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnableColorUtilsCompanion);
            }
            this.ColorUtilsCompanion.offer(booleanRunnable);
            if (this.ToggleMessageCompanion.getAndIncrement() == 0) {
                try {
                    this.ColorUtils.execute(this);
                } catch (RejectedExecutionException e) {
                    this.IsEnabledMessage = true;
                    this.ColorUtilsCompanion.clear();
                    RxJavaPlugins.IsEnabledMessageCompanion(e);
                    return EmptyDisposable.INSTANCE;
                }
            }
            return booleanRunnable;
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return schedule(runnable);
            }
            if (this.IsEnabledMessage) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new SequentialDispose(sequentialDisposable2, RxJavaPlugins.ColorUtilsCompanion(runnable)), this.FlutterError);
            this.FlutterError.ColorUtilsCompanion(scheduledRunnable);
            Executor executor = this.ColorUtils;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.ColorUtils(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.IsEnabledMessage = true;
                    RxJavaPlugins.IsEnabledMessageCompanion(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.ColorUtils(new DisposeOnCancel(ExecutorScheduler.ColorUtils.scheduleDirect(scheduledRunnable, j, timeUnit)));
            }
            DisposableHelper.ColorUtilsCompanion(sequentialDisposable, scheduledRunnable);
            return sequentialDisposable2;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.FlutterError.dispose();
            if (this.ToggleMessageCompanion.getAndIncrement() == 0) {
                this.ColorUtilsCompanion.clear();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.ColorUtilsCompanion;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                do {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll != null) {
                        runnablePoll.run();
                    } else if (this.IsEnabledMessage) {
                        mpscLinkedQueue.clear();
                        return;
                    } else {
                        iAddAndGet = this.ToggleMessageCompanion.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.IsEnabledMessage);
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.clear();
        }

        static final class BooleanRunnable extends AtomicBoolean implements Runnable, Disposable {
            final Runnable IsEnabledMessage;

            BooleanRunnable(Runnable runnable) {
                this.IsEnabledMessage = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get()) {
                    return;
                }
                try {
                    this.IsEnabledMessage.run();
                } finally {
                    lazySet(true);
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                lazySet(true);
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return get();
            }
        }

        final class SequentialDispose implements Runnable {
            private final Runnable ColorUtils;
            private final SequentialDisposable ColorUtilsCompanion;

            SequentialDispose(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.ColorUtilsCompanion = sequentialDisposable;
                this.ColorUtils = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DisposableHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, ExecutorWorker.this.schedule(this.ColorUtils));
            }
        }

        static final class InterruptibleRunnable extends AtomicInteger implements Runnable, Disposable {
            final Runnable ColorUtils;
            volatile Thread IsEnabledMessage;
            final DisposableContainer IsEnabledMessageCompanion;

            InterruptibleRunnable(Runnable runnable, DisposableContainer disposableContainer) {
                this.ColorUtils = runnable;
                this.IsEnabledMessageCompanion = disposableContainer;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get() == 0) {
                    this.IsEnabledMessage = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.IsEnabledMessage = null;
                        return;
                    }
                    try {
                        this.ColorUtils.run();
                        this.IsEnabledMessage = null;
                        if (compareAndSet(1, 2)) {
                            DisposableContainer disposableContainer = this.IsEnabledMessageCompanion;
                            if (disposableContainer != null) {
                                disposableContainer.IsEnabledMessageCompanion(this);
                                return;
                            }
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        this.IsEnabledMessage = null;
                        if (compareAndSet(1, 2)) {
                            DisposableContainer disposableContainer2 = this.IsEnabledMessageCompanion;
                            if (disposableContainer2 != null) {
                                disposableContainer2.IsEnabledMessageCompanion(this);
                            }
                        } else {
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                        }
                        throw th;
                    }
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            DisposableContainer disposableContainer = this.IsEnabledMessageCompanion;
                            if (disposableContainer != null) {
                                disposableContainer.IsEnabledMessageCompanion(this);
                                return;
                            }
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.IsEnabledMessage;
                        if (thread != null) {
                            thread.interrupt();
                            this.IsEnabledMessage = null;
                        }
                        set(4);
                        DisposableContainer disposableContainer2 = this.IsEnabledMessageCompanion;
                        if (disposableContainer2 != null) {
                            disposableContainer2.IsEnabledMessageCompanion(this);
                            return;
                        }
                        return;
                    }
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return get() >= 2;
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }

    static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, Disposable, SchedulerRunnableIntrospection {
        final SequentialDisposable IsEnabledMessage;
        final SequentialDisposable IsEnabledMessageCompanion;

        DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.IsEnabledMessage = new SequentialDisposable();
            this.IsEnabledMessageCompanion = new SequentialDisposable();
        }

        @Override // java.lang.Runnable
        public final void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    runnable.run();
                } finally {
                    lazySet(null);
                    this.IsEnabledMessage.lazySet(DisposableHelper.DISPOSED);
                    this.IsEnabledMessageCompanion.lazySet(DisposableHelper.DISPOSED);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (getAndSet(null) != null) {
                this.IsEnabledMessage.dispose();
                this.IsEnabledMessageCompanion.dispose();
            }
        }
    }

    final class DelayedDispose implements Runnable {
        private final DelayedRunnable ColorUtils;

        DelayedDispose(DelayedRunnable delayedRunnable) {
            this.ColorUtils = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtils.IsEnabledMessageCompanion, ExecutorScheduler.this.scheduleDirect(this.ColorUtils));
        }
    }
}
