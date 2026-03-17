package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTimer extends Observable<Long> {
    final long ColorUtils;
    final TimeUnit ColorUtilsCompanion;
    final Scheduler IsEnabledMessageCompanion;

    public ObservableTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.ColorUtils = j;
        this.ColorUtilsCompanion = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Long> observer) {
        TimerObserver timerObserver = new TimerObserver(observer);
        observer.onSubscribe(timerObserver);
        DisposableHelper.IsEnabledMessageCompanion(timerObserver, this.IsEnabledMessageCompanion.scheduleDirect(timerObserver, this.ColorUtils, this.ColorUtilsCompanion));
    }

    static final class TimerObserver extends AtomicReference<Disposable> implements Disposable, Runnable {
        final Observer<? super Long> IsEnabledMessageCompanion;

        TimerObserver(Observer<? super Long> observer) {
            this.IsEnabledMessageCompanion = observer;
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
            this.IsEnabledMessageCompanion.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
