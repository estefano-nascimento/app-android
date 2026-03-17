package io.reactivex.internal.operators.observable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableIgnoreElementsCompletable<T> extends Completable implements FuseToObservable<T> {
    final ObservableSource<T> ColorUtils;

    public ObservableIgnoreElementsCompletable(ObservableSource<T> observableSource) {
        this.ColorUtils = observableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtils.subscribe(new IgnoreObservable(completableObserver));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<T> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableIgnoreElements(this.ColorUtils));
    }

    static final class IgnoreObservable<T> implements Observer<T>, Disposable {
        Disposable FlutterError;
        final CompletableObserver IsEnabledMessageCompanion;

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
        }

        IgnoreObservable(CompletableObserver completableObserver) {
            this.IsEnabledMessageCompanion = completableObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError = disposable;
            this.IsEnabledMessageCompanion.onSubscribe(this);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }
    }
}
