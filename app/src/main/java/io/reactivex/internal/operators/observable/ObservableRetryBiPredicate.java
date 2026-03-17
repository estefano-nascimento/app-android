package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRetryBiPredicate<T> extends AbstractObservableWithUpstream<T, T> {
    final BiPredicate<? super Integer, ? super Throwable> IsEnabledMessageCompanion;

    public ObservableRetryBiPredicate(Observable<T> observable, BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        super(observable);
        this.IsEnabledMessageCompanion = biPredicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.onSubscribe(sequentialDisposable);
        new RetryBiObserver(observer, this.IsEnabledMessageCompanion, sequentialDisposable, this.FlutterError).ColorUtils();
    }

    static final class RetryBiObserver<T> extends AtomicInteger implements Observer<T> {
        final Observer<? super T> ColorUtils;
        final BiPredicate<? super Integer, ? super Throwable> ColorUtilsCompanion;
        final ObservableSource<? extends T> FlutterError;
        final SequentialDisposable IsEnabledMessage;
        int IsEnabledMessageCompanion;

        RetryBiObserver(Observer<? super T> observer, BiPredicate<? super Integer, ? super Throwable> biPredicate, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.ColorUtils = observer;
            this.IsEnabledMessage = sequentialDisposable;
            this.FlutterError = observableSource;
            this.ColorUtilsCompanion = biPredicate;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtils.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            try {
                BiPredicate<? super Integer, ? super Throwable> biPredicate = this.ColorUtilsCompanion;
                int i = this.IsEnabledMessageCompanion + 1;
                this.IsEnabledMessageCompanion = i;
                if (!biPredicate.IsEnabledMessage(Integer.valueOf(i), th)) {
                    this.ColorUtils.onError(th);
                } else {
                    ColorUtils();
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ColorUtils.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }

        final void ColorUtils() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.IsEnabledMessage.isDisposed()) {
                    this.FlutterError.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessage, disposable);
        }
    }
}
