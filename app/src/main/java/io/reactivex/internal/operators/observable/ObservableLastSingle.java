package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableLastSingle<T> extends Single<T> {
    final ObservableSource<T> ColorUtilsCompanion;
    final T FlutterError;

    public ObservableLastSingle(ObservableSource<T> observableSource, T t) {
        this.ColorUtilsCompanion = observableSource;
        this.FlutterError = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtilsCompanion.subscribe(new LastObserver(singleObserver, this.FlutterError));
    }

    static final class LastObserver<T> implements Observer<T>, Disposable {
        final SingleObserver<? super T> ColorUtils;
        final T ColorUtilsCompanion;
        Disposable FlutterError;
        T IsEnabledMessageCompanion;

        LastObserver(SingleObserver<? super T> singleObserver, T t) {
            this.ColorUtils = singleObserver;
            this.ColorUtilsCompanion = t;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.dispose();
            this.FlutterError = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion = null;
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = DisposableHelper.DISPOSED;
            T t = this.IsEnabledMessageCompanion;
            if (t != null) {
                this.IsEnabledMessageCompanion = null;
                this.ColorUtils.onSuccess(t);
                return;
            }
            T t2 = this.ColorUtilsCompanion;
            if (t2 != null) {
                this.ColorUtils.onSuccess(t2);
            } else {
                this.ColorUtils.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion = t;
        }
    }
}
