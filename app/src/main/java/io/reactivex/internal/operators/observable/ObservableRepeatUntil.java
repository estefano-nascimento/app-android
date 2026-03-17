package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRepeatUntil<T> extends AbstractObservableWithUpstream<T, T> {
    final BooleanSupplier IsEnabledMessageCompanion;

    public ObservableRepeatUntil(Observable<T> observable, BooleanSupplier booleanSupplier) {
        super(observable);
        this.IsEnabledMessageCompanion = booleanSupplier;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.onSubscribe(sequentialDisposable);
        new RepeatUntilObserver(observer, this.IsEnabledMessageCompanion, sequentialDisposable, this.FlutterError).ColorUtilsCompanion();
    }

    static final class RepeatUntilObserver<T> extends AtomicInteger implements Observer<T> {
        final Observer<? super T> ColorUtils;
        final BooleanSupplier ColorUtilsCompanion;
        final SequentialDisposable FlutterError;
        final ObservableSource<? extends T> IsEnabledMessageCompanion;

        RepeatUntilObserver(Observer<? super T> observer, BooleanSupplier booleanSupplier, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.ColorUtils = observer;
            this.FlutterError = sequentialDisposable;
            this.IsEnabledMessageCompanion = observableSource;
            this.ColorUtilsCompanion = booleanSupplier;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtils.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            try {
                if (this.ColorUtilsCompanion.ColorUtils()) {
                    this.ColorUtils.onComplete();
                } else {
                    ColorUtilsCompanion();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.onError(th);
            }
        }

        final void ColorUtilsCompanion() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                do {
                    this.IsEnabledMessageCompanion.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                } while (iAddAndGet != 0);
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.FlutterError, disposable);
        }
    }
}
