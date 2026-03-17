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
public final class ObservableInterval extends Observable<Long> {
    final Scheduler ColorUtilsCompanion;
    final TimeUnit FlutterError;
    final long IsEnabledMessage;
    final long IsEnabledMessageCompanion;

    public ObservableInterval(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        this.IsEnabledMessage = j;
        this.IsEnabledMessageCompanion = j2;
        this.FlutterError = timeUnit;
        this.ColorUtilsCompanion = scheduler;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Long> observer) {
        IntervalObserver intervalObserver = new IntervalObserver(observer);
        observer.onSubscribe(intervalObserver);
        Scheduler scheduler = this.ColorUtilsCompanion;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker workerCreateWorker = scheduler.createWorker();
            DisposableHelper.IsEnabledMessage(intervalObserver, workerCreateWorker);
            workerCreateWorker.schedulePeriodically(intervalObserver, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError);
            return;
        }
        DisposableHelper.IsEnabledMessage(intervalObserver, scheduler.schedulePeriodicallyDirect(intervalObserver, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError));
    }

    static final class IntervalObserver extends AtomicReference<Disposable> implements Disposable, Runnable {
        final Observer<? super Long> ColorUtilsCompanion;
        long IsEnabledMessage;

        IntervalObserver(Observer<? super Long> observer) {
            this.ColorUtilsCompanion = observer;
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
            if (get() != DisposableHelper.DISPOSED) {
                Observer<? super Long> observer = this.ColorUtilsCompanion;
                long j = this.IsEnabledMessage;
                this.IsEnabledMessage = 1 + j;
                observer.onNext(Long.valueOf(j));
            }
        }
    }
}
