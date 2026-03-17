package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRangeLong extends Observable<Long> {
    private final long FlutterError;
    private final long IsEnabledMessage;

    public ObservableRangeLong(long j, long j2) {
        this.IsEnabledMessage = j;
        this.FlutterError = j2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Long> observer) {
        long j = this.IsEnabledMessage;
        RangeDisposable rangeDisposable = new RangeDisposable(observer, j, j + this.FlutterError);
        observer.onSubscribe(rangeDisposable);
        if (rangeDisposable.IsEnabledMessageCompanion) {
            return;
        }
        Observer<? super Long> observer2 = rangeDisposable.IsEnabledMessage;
        long j2 = rangeDisposable.ColorUtils;
        for (long j3 = rangeDisposable.ColorUtilsCompanion; j3 != j2 && rangeDisposable.get() == 0; j3++) {
            observer2.onNext(Long.valueOf(j3));
        }
        if (rangeDisposable.get() == 0) {
            rangeDisposable.lazySet(1);
            observer2.onComplete();
        }
    }

    static final class RangeDisposable extends BasicIntQueueDisposable<Long> {
        final long ColorUtils;
        long ColorUtilsCompanion;
        final Observer<? super Long> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final /* synthetic */ Object poll() throws Exception {
            long j = this.ColorUtilsCompanion;
            if (j != this.ColorUtils) {
                this.ColorUtilsCompanion = 1 + j;
                return Long.valueOf(j);
            }
            lazySet(1);
            return null;
        }

        RangeDisposable(Observer<? super Long> observer, long j, long j2) {
            this.IsEnabledMessage = observer;
            this.ColorUtilsCompanion = j;
            this.ColorUtils = j2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtilsCompanion = this.ColorUtils;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            set(1);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() != 0;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.IsEnabledMessageCompanion = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtilsCompanion == this.ColorUtils;
        }
    }
}
