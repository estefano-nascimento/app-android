package io.reactivex.schedulers;

import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Queue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes11.dex */
public final class TestScheduler extends Scheduler {
    long ColorUtilsCompanion;
    final Queue<TimedRunnable> FlutterError = new PriorityBlockingQueue(11);
    volatile long IsEnabledMessage;

    static final class TimedRunnable implements Comparable<TimedRunnable> {
        final Runnable ColorUtilsCompanion;
        final long FlutterError;
        final long IsEnabledMessage;
        final TestWorker IsEnabledMessageCompanion;

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(TimedRunnable timedRunnable) {
            TimedRunnable timedRunnable2 = timedRunnable;
            long j = this.IsEnabledMessage;
            long j2 = timedRunnable2.IsEnabledMessage;
            if (j == j2) {
                return ObjectHelper.IsEnabledMessage(this.FlutterError, timedRunnable2.FlutterError);
            }
            return ObjectHelper.IsEnabledMessage(j, j2);
        }

        TimedRunnable(TestWorker testWorker, long j, Runnable runnable, long j2) {
            this.IsEnabledMessage = j;
            this.ColorUtilsCompanion = runnable;
            this.IsEnabledMessageCompanion = testWorker;
            this.FlutterError = j2;
        }

        public final String toString() {
            return String.format("TimedRunnable(time = %d, run = %s)", Long.valueOf(this.IsEnabledMessage), this.ColorUtilsCompanion.toString());
        }
    }

    @Override // io.reactivex.Scheduler
    public final long now(TimeUnit timeUnit) {
        return timeUnit.convert(this.IsEnabledMessage, TimeUnit.NANOSECONDS);
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new TestWorker();
    }

    final class TestWorker extends Scheduler.Worker {
        volatile boolean IsEnabledMessageCompanion;

        TestWorker() {
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.IsEnabledMessageCompanion) {
                return EmptyDisposable.INSTANCE;
            }
            long j2 = TestScheduler.this.IsEnabledMessage;
            long nanos = timeUnit.toNanos(j);
            TestScheduler testScheduler = TestScheduler.this;
            long j3 = testScheduler.ColorUtilsCompanion;
            testScheduler.ColorUtilsCompanion = 1 + j3;
            TimedRunnable timedRunnable = new TimedRunnable(this, j2 + nanos, runnable, j3);
            TestScheduler.this.FlutterError.add(timedRunnable);
            return Disposables.IsEnabledMessageCompanion(new QueueRemove(timedRunnable));
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable) {
            if (this.IsEnabledMessageCompanion) {
                return EmptyDisposable.INSTANCE;
            }
            TestScheduler testScheduler = TestScheduler.this;
            long j = testScheduler.ColorUtilsCompanion;
            testScheduler.ColorUtilsCompanion = 1 + j;
            TimedRunnable timedRunnable = new TimedRunnable(this, 0L, runnable, j);
            TestScheduler.this.FlutterError.add(timedRunnable);
            return Disposables.IsEnabledMessageCompanion(new QueueRemove(timedRunnable));
        }

        @Override // io.reactivex.Scheduler.Worker
        public final long now(TimeUnit timeUnit) {
            return TestScheduler.this.now(timeUnit);
        }

        final class QueueRemove implements Runnable {
            final TimedRunnable IsEnabledMessage;

            QueueRemove(TimedRunnable timedRunnable) {
                this.IsEnabledMessage = timedRunnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                TestScheduler.this.FlutterError.remove(this.IsEnabledMessage);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion = true;
        }
    }
}
