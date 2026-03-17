package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTakeLastOne<T> extends AbstractObservableWithUpstream<T, T> {
    public ObservableTakeLastOne(ObservableSource<T> observableSource) {
        super(observableSource);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new TakeLastOneObserver(observer));
    }

    static final class TakeLastOneObserver<T> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        T ColorUtilsCompanion;
        final Observer<? super T> IsEnabledMessageCompanion;

        TakeLastOneObserver(Observer<? super T> observer) {
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = null;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            T t = this.ColorUtilsCompanion;
            if (t != null) {
                this.ColorUtilsCompanion = null;
                this.IsEnabledMessageCompanion.onNext(t);
            }
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = null;
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtilsCompanion = t;
        }
    }
}
