package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRange extends Observable<Integer> {
    private final int FlutterError;
    private final long IsEnabledMessage;

    public ObservableRange(int i, int i2) {
        this.FlutterError = i;
        this.IsEnabledMessage = ((long) i) + ((long) i2);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Integer> observer) {
        RangeDisposable rangeDisposable = new RangeDisposable(observer, this.FlutterError, this.IsEnabledMessage);
        observer.onSubscribe(rangeDisposable);
        if (rangeDisposable.FlutterError) {
            return;
        }
        Observer<? super Integer> observer2 = rangeDisposable.IsEnabledMessage;
        long j = rangeDisposable.IsEnabledMessageCompanion;
        for (long j2 = rangeDisposable.ColorUtilsCompanion; j2 != j && rangeDisposable.get() == 0; j2++) {
            observer2.onNext(Integer.valueOf((int) j2));
        }
        if (rangeDisposable.get() == 0) {
            rangeDisposable.lazySet(1);
            observer2.onComplete();
        }
    }

    static final class RangeDisposable extends BasicIntQueueDisposable<Integer> {
        long ColorUtilsCompanion;
        boolean FlutterError;
        final Observer<? super Integer> IsEnabledMessage;
        final long IsEnabledMessageCompanion;

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final /* synthetic */ Object poll() throws Exception {
            long j = this.ColorUtilsCompanion;
            if (j != this.IsEnabledMessageCompanion) {
                this.ColorUtilsCompanion = 1 + j;
                return Integer.valueOf((int) j);
            }
            lazySet(1);
            return null;
        }

        RangeDisposable(Observer<? super Integer> observer, long j, long j2) {
            this.IsEnabledMessage = observer;
            this.ColorUtilsCompanion = j;
            this.IsEnabledMessageCompanion = j2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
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
            this.FlutterError = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtilsCompanion == this.IsEnabledMessageCompanion;
        }
    }
}
