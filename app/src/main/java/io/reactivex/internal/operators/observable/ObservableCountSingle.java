package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableCountSingle<T> extends Single<Long> implements FuseToObservable<Long> {
    final ObservableSource<T> FlutterError;

    public ObservableCountSingle(ObservableSource<T> observableSource) {
        this.FlutterError = observableSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Long> singleObserver) {
        this.FlutterError.subscribe(new CountObserver(singleObserver));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<Long> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableCount(this.FlutterError));
    }

    static final class CountObserver implements Observer<Object>, Disposable {
        Disposable ColorUtils;
        final SingleObserver<? super Long> FlutterError;
        long IsEnabledMessageCompanion;

        CountObserver(SingleObserver<? super Long> singleObserver) {
            this.FlutterError = singleObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
            this.ColorUtils = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.FlutterError.onSuccess(Long.valueOf(this.IsEnabledMessageCompanion));
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
            this.IsEnabledMessageCompanion++;
        }
    }
}
