package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableRetryPredicate<T> extends AbstractObservableWithUpstream<T, T> {
    final long ColorUtils;
    final Predicate<? super Throwable> IsEnabledMessageCompanion;

    public ObservableRetryPredicate(Observable<T> observable, long j, Predicate<? super Throwable> predicate) {
        super(observable);
        this.IsEnabledMessageCompanion = predicate;
        this.ColorUtils = j;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.onSubscribe(sequentialDisposable);
        new RepeatObserver(observer, this.ColorUtils, this.IsEnabledMessageCompanion, sequentialDisposable, this.FlutterError).FlutterError();
    }

    static final class RepeatObserver<T> extends AtomicInteger implements Observer<T> {
        final SequentialDisposable ColorUtils;
        final Predicate<? super Throwable> ColorUtilsCompanion;
        final ObservableSource<? extends T> FlutterError;
        final Observer<? super T> IsEnabledMessage;
        long IsEnabledMessageCompanion;

        RepeatObserver(Observer<? super T> observer, long j, Predicate<? super Throwable> predicate, SequentialDisposable sequentialDisposable, ObservableSource<? extends T> observableSource) {
            this.IsEnabledMessage = observer;
            this.ColorUtils = sequentialDisposable;
            this.FlutterError = observableSource;
            this.ColorUtilsCompanion = predicate;
            this.IsEnabledMessageCompanion = j;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessage.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            long j = this.IsEnabledMessageCompanion;
            if (j != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion = j - 1;
            }
            if (j == 0) {
                this.IsEnabledMessage.onError(th);
                return;
            }
            try {
                if (!this.ColorUtilsCompanion.test(th)) {
                    this.IsEnabledMessage.onError(th);
                } else {
                    FlutterError();
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        final void FlutterError() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.ColorUtils.isDisposed()) {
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
            DisposableHelper.ColorUtilsCompanion(this.ColorUtils, disposable);
        }
    }
}
