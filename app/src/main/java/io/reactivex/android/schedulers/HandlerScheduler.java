package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Message;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
final class HandlerScheduler extends Scheduler {
    private final Handler ColorUtilsCompanion;
    private final boolean IsEnabledMessage = false;

    HandlerScheduler(Handler handler) {
        this.ColorUtilsCompanion = handler;
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(this.ColorUtilsCompanion, RxJavaPlugins.ColorUtilsCompanion(runnable));
        Message messageObtain = Message.obtain(this.ColorUtilsCompanion, scheduledRunnable);
        if (this.IsEnabledMessage) {
            messageObtain.setAsynchronous(true);
        }
        this.ColorUtilsCompanion.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return scheduledRunnable;
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new HandlerWorker(this.ColorUtilsCompanion, this.IsEnabledMessage);
    }

    static final class HandlerWorker extends Scheduler.Worker {
        private final Handler ColorUtilsCompanion;
        private final boolean IsEnabledMessage;
        private volatile boolean IsEnabledMessageCompanion;

        HandlerWorker(Handler handler, boolean z) {
            this.ColorUtilsCompanion = handler;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.IsEnabledMessageCompanion) {
                return Disposables.ColorUtilsCompanion();
            }
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(this.ColorUtilsCompanion, RxJavaPlugins.ColorUtilsCompanion(runnable));
            Message messageObtain = Message.obtain(this.ColorUtilsCompanion, scheduledRunnable);
            messageObtain.obj = this;
            if (this.IsEnabledMessage) {
                messageObtain.setAsynchronous(true);
            }
            this.ColorUtilsCompanion.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.IsEnabledMessageCompanion) {
                return scheduledRunnable;
            }
            this.ColorUtilsCompanion.removeCallbacks(scheduledRunnable);
            return Disposables.ColorUtilsCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion.removeCallbacksAndMessages(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class ScheduledRunnable implements Runnable, Disposable {
        private final Handler ColorUtils;
        private final Runnable IsEnabledMessage;
        private volatile boolean IsEnabledMessageCompanion;

        ScheduledRunnable(Handler handler, Runnable runnable) {
            this.ColorUtils = handler;
            this.IsEnabledMessage = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.IsEnabledMessage.run();
            } catch (Throwable th) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.removeCallbacks(this);
            this.IsEnabledMessageCompanion = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
