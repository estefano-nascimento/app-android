package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableIntervalRange extends Observable<Long> {
    final long ColorUtils;
    final long ColorUtilsCompanion;
    final long FlutterError;
    final long IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;
    final TimeUnit ToggleMessageCompanion;

    public ObservableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        this.FlutterError = j3;
        this.ColorUtilsCompanion = j4;
        this.ToggleMessageCompanion = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = j;
        this.ColorUtils = j2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Long> observer) {
        IntervalRangeObserver intervalRangeObserver = new IntervalRangeObserver(observer, this.IsEnabledMessage, this.ColorUtils);
        observer.onSubscribe(intervalRangeObserver);
        Scheduler scheduler = this.IsEnabledMessageCompanion;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker workerCreateWorker = scheduler.createWorker();
            DisposableHelper.IsEnabledMessage(intervalRangeObserver, workerCreateWorker);
            workerCreateWorker.schedulePeriodically(intervalRangeObserver, this.FlutterError, this.ColorUtilsCompanion, this.ToggleMessageCompanion);
            return;
        }
        DisposableHelper.IsEnabledMessage(intervalRangeObserver, scheduler.schedulePeriodicallyDirect(intervalRangeObserver, this.FlutterError, this.ColorUtilsCompanion, this.ToggleMessageCompanion));
    }

    static final class IntervalRangeObserver extends AtomicReference<Disposable> implements Disposable, Runnable {
        final Observer<? super Long> ColorUtilsCompanion;
        final long FlutterError;
        long IsEnabledMessageCompanion;

        IntervalRangeObserver(Observer<? super Long> observer, long j, long j2) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessageCompanion = j;
            this.FlutterError = j2;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (isDisposed()) {
                return;
            }
            long j = this.IsEnabledMessageCompanion;
            this.ColorUtilsCompanion.onNext(Long.valueOf(j));
            if (j != this.FlutterError) {
                this.IsEnabledMessageCompanion = j + 1;
            } else {
                DisposableHelper.IsEnabledMessage(this);
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }
}
