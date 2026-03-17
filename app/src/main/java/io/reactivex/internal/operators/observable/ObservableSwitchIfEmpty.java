package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSwitchIfEmpty<T> extends AbstractObservableWithUpstream<T, T> {
    final ObservableSource<? extends T> IsEnabledMessage;

    public ObservableSwitchIfEmpty(ObservableSource<T> observableSource, ObservableSource<? extends T> observableSource2) {
        super(observableSource);
        this.IsEnabledMessage = observableSource2;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        SwitchIfEmptyObserver switchIfEmptyObserver = new SwitchIfEmptyObserver(observer, this.IsEnabledMessage);
        observer.onSubscribe(switchIfEmptyObserver.FlutterError);
        this.FlutterError.subscribe(switchIfEmptyObserver);
    }

    static final class SwitchIfEmptyObserver<T> implements Observer<T> {
        final ObservableSource<? extends T> ColorUtilsCompanion;
        final Observer<? super T> IsEnabledMessageCompanion;
        boolean IsEnabledMessage = true;
        final SequentialDisposable FlutterError = new SequentialDisposable();

        SwitchIfEmptyObserver(Observer<? super T> observer, ObservableSource<? extends T> observableSource) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtilsCompanion = observableSource;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                this.IsEnabledMessage = false;
            }
            this.IsEnabledMessageCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                this.IsEnabledMessage = false;
                this.ColorUtilsCompanion.subscribe(this);
            } else {
                this.IsEnabledMessageCompanion.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtils(this.FlutterError, disposable);
        }
    }
}
