package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class TrampolineScheduler extends Scheduler {
    private static final TrampolineScheduler ColorUtilsCompanion = new TrampolineScheduler();

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new TrampolineWorker();
    }

    TrampolineScheduler() {
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable) {
        RxJavaPlugins.ColorUtilsCompanion(runnable).run();
        return EmptyDisposable.INSTANCE;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            RxJavaPlugins.ColorUtilsCompanion(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            RxJavaPlugins.IsEnabledMessageCompanion(e);
        }
        return EmptyDisposable.INSTANCE;
    }

    static final class TrampolineWorker extends Scheduler.Worker implements Disposable {
        volatile boolean ColorUtilsCompanion;
        final PriorityBlockingQueue<TimedRunnable> IsEnabledMessageCompanion = new PriorityBlockingQueue<>();
        private final AtomicInteger IsEnabledMessage = new AtomicInteger();
        final AtomicInteger ColorUtils = new AtomicInteger();

        TrampolineWorker() {
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable) {
            return FlutterError(runnable, now(TimeUnit.MILLISECONDS));
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            long jNow = now(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return FlutterError(new SleepingRunnable(runnable, this, jNow), jNow);
        }

        private Disposable FlutterError(Runnable runnable, long j) {
            if (this.ColorUtilsCompanion) {
                return EmptyDisposable.INSTANCE;
            }
            TimedRunnable timedRunnable = new TimedRunnable(runnable, Long.valueOf(j), this.ColorUtils.incrementAndGet());
            this.IsEnabledMessageCompanion.add(timedRunnable);
            if (this.IsEnabledMessage.getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.ColorUtilsCompanion) {
                    TimedRunnable timedRunnablePoll = this.IsEnabledMessageCompanion.poll();
                    if (timedRunnablePoll != null) {
                        if (!timedRunnablePoll.IsEnabledMessage) {
                            timedRunnablePoll.IsEnabledMessageCompanion.run();
                        }
                    } else {
                        iAddAndGet = this.IsEnabledMessage.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return EmptyDisposable.INSTANCE;
                        }
                    }
                }
                this.IsEnabledMessageCompanion.clear();
                return EmptyDisposable.INSTANCE;
            }
            return Disposables.IsEnabledMessageCompanion(new AppendToQueueTask(timedRunnable));
        }

        final class AppendToQueueTask implements Runnable {
            final TimedRunnable IsEnabledMessage;

            AppendToQueueTask(TimedRunnable timedRunnable) {
                this.IsEnabledMessage = timedRunnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.IsEnabledMessage.IsEnabledMessage = true;
                TrampolineWorker.this.IsEnabledMessageCompanion.remove(this.IsEnabledMessage);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
        }
    }

    static final class TimedRunnable implements Comparable<TimedRunnable> {
        final long ColorUtilsCompanion;
        final int FlutterError;
        volatile boolean IsEnabledMessage;
        final Runnable IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(TimedRunnable timedRunnable) {
            TimedRunnable timedRunnable2 = timedRunnable;
            int iIsEnabledMessage = ObjectHelper.IsEnabledMessage(this.ColorUtilsCompanion, timedRunnable2.ColorUtilsCompanion);
            return iIsEnabledMessage == 0 ? ObjectHelper.ColorUtils(this.FlutterError, timedRunnable2.FlutterError) : iIsEnabledMessage;
        }

        TimedRunnable(Runnable runnable, Long l, int i) {
            this.IsEnabledMessageCompanion = runnable;
            this.ColorUtilsCompanion = l.longValue();
            this.FlutterError = i;
        }
    }

    static final class SleepingRunnable implements Runnable {
        private final Runnable ColorUtils;
        private final TrampolineWorker IsEnabledMessage;
        private final long IsEnabledMessageCompanion;

        SleepingRunnable(Runnable runnable, TrampolineWorker trampolineWorker, long j) {
            this.ColorUtils = runnable;
            this.IsEnabledMessage = trampolineWorker;
            this.IsEnabledMessageCompanion = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.IsEnabledMessage.ColorUtilsCompanion) {
                return;
            }
            long jNow = this.IsEnabledMessage.now(TimeUnit.MILLISECONDS);
            long j = this.IsEnabledMessageCompanion;
            if (j > jNow) {
                try {
                    Thread.sleep(j - jNow);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    RxJavaPlugins.IsEnabledMessageCompanion(e);
                    return;
                }
            }
            if (this.IsEnabledMessage.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtils.run();
        }
    }

    public static TrampolineScheduler IsEnabledMessage() {
        return ColorUtilsCompanion;
    }
}
