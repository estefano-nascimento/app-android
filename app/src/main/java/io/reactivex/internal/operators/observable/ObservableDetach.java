package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EmptyComponent;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableDetach<T> extends AbstractObservableWithUpstream<T, T> {
    public ObservableDetach(ObservableSource<T> observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new DetachObserver(observer));
    }

    static final class DetachObserver<T> implements Observer<T>, Disposable {
        Observer<? super T> ColorUtilsCompanion;
        Disposable FlutterError;

        DetachObserver(Observer<? super T> observer) {
            this.ColorUtilsCompanion = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Disposable disposable = this.FlutterError;
            this.FlutterError = EmptyComponent.INSTANCE;
            this.ColorUtilsCompanion = EmptyComponent.IsEnabledMessageCompanion();
            disposable.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtilsCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            Observer<? super T> observer = this.ColorUtilsCompanion;
            this.FlutterError = EmptyComponent.INSTANCE;
            this.ColorUtilsCompanion = EmptyComponent.IsEnabledMessageCompanion();
            observer.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            Observer<? super T> observer = this.ColorUtilsCompanion;
            this.FlutterError = EmptyComponent.INSTANCE;
            this.ColorUtilsCompanion = EmptyComponent.IsEnabledMessageCompanion();
            observer.onComplete();
        }
    }
}
