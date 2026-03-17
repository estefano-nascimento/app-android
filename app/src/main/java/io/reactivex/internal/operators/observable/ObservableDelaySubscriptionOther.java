package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDelaySubscriptionOther<T, U> extends Observable<T> {
    final ObservableSource<? extends T> FlutterError;
    final ObservableSource<U> IsEnabledMessageCompanion;

    public ObservableDelaySubscriptionOther(ObservableSource<? extends T> observableSource, ObservableSource<U> observableSource2) {
        this.FlutterError = observableSource;
        this.IsEnabledMessageCompanion = observableSource2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        observer.onSubscribe(sequentialDisposable);
        this.IsEnabledMessageCompanion.subscribe(new DelayObserver(sequentialDisposable, observer));
    }

    final class DelayObserver implements Observer<U> {
        final SequentialDisposable ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        boolean FlutterError;

        DelayObserver(SequentialDisposable sequentialDisposable, Observer<? super T> observer) {
            this.ColorUtils = sequentialDisposable;
            this.ColorUtilsCompanion = observer;
        }

        @Override // io.reactivex.Observer
        public final void onNext(U u) {
            onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            ObservableDelaySubscriptionOther.this.FlutterError.subscribe(new OnComplete());
        }

        final class OnComplete implements Observer<T> {
            OnComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtils(DelayObserver.this.ColorUtils, disposable);
            }

            @Override // io.reactivex.Observer
            public final void onNext(T t) {
                DelayObserver.this.ColorUtilsCompanion.onNext(t);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                DelayObserver.this.ColorUtilsCompanion.onError(th);
            }

            @Override // io.reactivex.Observer
            public final void onComplete() {
                DelayObserver.this.ColorUtilsCompanion.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtils(this.ColorUtils, disposable);
        }
    }
}
