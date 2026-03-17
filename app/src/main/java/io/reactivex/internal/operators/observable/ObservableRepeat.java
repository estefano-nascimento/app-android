package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRepeat<T> extends AbstractObservableWithUpstream<T, T> {
    final long ColorUtilsCompanion;

    public ObservableRepeat(Observable<T> observable, long j) {
        super(observable);
        this.ColorUtilsCompanion = j;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.onSubscribe(sequentialDisposable);
        long j = this.ColorUtilsCompanion;
        new RepeatObserver(observer, j != Long.MAX_VALUE ? j - 1 : Long.MAX_VALUE, sequentialDisposable, this.FlutterError).IsEnabledMessageCompanion();
    }

    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T> {
        long ColorUtils;
        final SequentialDisposable FlutterError;
        final Observer<? super T> IsEnabledMessage;
        final ObservableSource<? extends T> IsEnabledMessageCompanion;

        RepeatObserver(Observer<? super T> observer, long j, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.IsEnabledMessage = observer;
            this.FlutterError = sequentialDisposable;
            this.IsEnabledMessageCompanion = observableSource;
            this.ColorUtils = j;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessage.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            long j = this.ColorUtils;
            if (j != Long.MAX_VALUE) {
                this.ColorUtils = j - 1;
            }
            if (j != 0) {
                IsEnabledMessageCompanion();
            } else {
                this.IsEnabledMessage.onComplete();
            }
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.FlutterError.isDisposed()) {
                    this.IsEnabledMessageCompanion.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.FlutterError, disposable);
        }
    }
}
