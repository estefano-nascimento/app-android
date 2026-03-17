package io.reactivex.internal.schedulers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ComputationScheduler extends Scheduler implements SchedulerMultiWorkerSupport {
    static final RxThreadFactory ColorUtils;
    static final int ColorUtilsCompanion;
    static final PoolWorker FlutterError;
    static final FixedSchedulerPool IsEnabledMessage;
    final AtomicReference<FixedSchedulerPool> IsEnabledMessageCompanion;
    final ThreadFactory ToggleMessage;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        int iIntValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (iIntValue > 0 && iIntValue <= iAvailableProcessors) {
            iAvailableProcessors = iIntValue;
        }
        ColorUtilsCompanion = iAvailableProcessors;
        PoolWorker poolWorker = new PoolWorker(new RxThreadFactory("RxComputationShutdown"));
        FlutterError = poolWorker;
        poolWorker.dispose();
        RxThreadFactory rxThreadFactory = new RxThreadFactory("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        ColorUtils = rxThreadFactory;
        FixedSchedulerPool fixedSchedulerPool = new FixedSchedulerPool(0, rxThreadFactory);
        IsEnabledMessage = fixedSchedulerPool;
        for (PoolWorker poolWorker2 : fixedSchedulerPool.IsEnabledMessage) {
            poolWorker2.dispose();
        }
    }

    static final class FixedSchedulerPool implements SchedulerMultiWorkerSupport {
        final int ColorUtils;
        final PoolWorker[] IsEnabledMessage;
        long IsEnabledMessageCompanion;

        FixedSchedulerPool(int i, ThreadFactory threadFactory) {
            this.ColorUtils = i;
            this.IsEnabledMessage = new PoolWorker[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.IsEnabledMessage[i2] = new PoolWorker(threadFactory);
            }
        }

        public final PoolWorker IsEnabledMessageCompanion() {
            int i = this.ColorUtils;
            if (i == 0) {
                return ComputationScheduler.FlutterError;
            }
            PoolWorker[] poolWorkerArr = this.IsEnabledMessage;
            long j = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = 1 + j;
            return poolWorkerArr[(int) (j % ((long) i))];
        }

        @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
        public final void ColorUtilsCompanion(int i, SchedulerMultiWorkerSupport.WorkerCallback workerCallback) {
            int i2 = this.ColorUtils;
            if (i2 == 0) {
                for (int i3 = 0; i3 < i; i3++) {
                    workerCallback.ColorUtilsCompanion(i3, ComputationScheduler.FlutterError);
                }
                return;
            }
            int i4 = ((int) this.IsEnabledMessageCompanion) % i2;
            for (int i5 = 0; i5 < i; i5++) {
                workerCallback.ColorUtilsCompanion(i5, new EventLoopWorker(this.IsEnabledMessage[i4]));
                i4++;
                if (i4 == i2) {
                    i4 = 0;
                }
            }
            this.IsEnabledMessageCompanion = i4;
        }
    }

    public ComputationScheduler() {
        this(ColorUtils);
    }

    private ComputationScheduler(ThreadFactory threadFactory) {
        this.ToggleMessage = threadFactory;
        this.IsEnabledMessageCompanion = new AtomicReference<>(IsEnabledMessage);
        start();
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new EventLoopWorker(this.IsEnabledMessageCompanion.get().IsEnabledMessageCompanion());
    }

    @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport
    public final void ColorUtilsCompanion(int i, SchedulerMultiWorkerSupport.WorkerCallback workerCallback) {
        ObjectHelper.IsEnabledMessageCompanion(i, "number > 0 required");
        this.IsEnabledMessageCompanion.get().ColorUtilsCompanion(i, workerCallback);
    }

    @Override // io.reactivex.Scheduler
    public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.IsEnabledMessageCompanion.get().IsEnabledMessageCompanion().ColorUtilsCompanion(runnable, j, timeUnit);
    }

    @Override // io.reactivex.Scheduler
    public final Disposable schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.IsEnabledMessageCompanion.get().IsEnabledMessageCompanion().IsEnabledMessage(runnable, j, j2, timeUnit);
    }

    @Override // io.reactivex.Scheduler
    public final void start() {
        FixedSchedulerPool fixedSchedulerPool = new FixedSchedulerPool(ColorUtilsCompanion, this.ToggleMessage);
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, IsEnabledMessage, fixedSchedulerPool)) {
            return;
        }
        for (PoolWorker poolWorker : fixedSchedulerPool.IsEnabledMessage) {
            poolWorker.dispose();
        }
    }

    @Override // io.reactivex.Scheduler
    public final void shutdown() {
        FixedSchedulerPool fixedSchedulerPool;
        FixedSchedulerPool fixedSchedulerPool2;
        do {
            fixedSchedulerPool = this.IsEnabledMessageCompanion.get();
            fixedSchedulerPool2 = IsEnabledMessage;
            if (fixedSchedulerPool == fixedSchedulerPool2) {
                return;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, fixedSchedulerPool, fixedSchedulerPool2));
        for (PoolWorker poolWorker : fixedSchedulerPool.IsEnabledMessage) {
            poolWorker.dispose();
        }
    }

    static final class EventLoopWorker extends Scheduler.Worker {
        private final ListCompositeDisposable ColorUtils;
        private final PoolWorker ColorUtilsCompanion;
        private final CompositeDisposable FlutterError;
        private final ListCompositeDisposable IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;

        EventLoopWorker(PoolWorker poolWorker) {
            this.ColorUtilsCompanion = poolWorker;
            ListCompositeDisposable listCompositeDisposable = new ListCompositeDisposable();
            this.ColorUtils = listCompositeDisposable;
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            this.FlutterError = compositeDisposable;
            ListCompositeDisposable listCompositeDisposable2 = new ListCompositeDisposable();
            this.IsEnabledMessage = listCompositeDisposable2;
            listCompositeDisposable2.ColorUtilsCompanion(listCompositeDisposable);
            listCompositeDisposable2.ColorUtilsCompanion(compositeDisposable);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable) {
            if (this.IsEnabledMessageCompanion) {
                return EmptyDisposable.INSTANCE;
            }
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(runnable, 0L, TimeUnit.MILLISECONDS, this.ColorUtils);
        }

        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.IsEnabledMessageCompanion) {
                return EmptyDisposable.INSTANCE;
            }
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(runnable, j, timeUnit, this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }
    }

    static final class PoolWorker extends NewThreadWorker {
        PoolWorker(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }
}
