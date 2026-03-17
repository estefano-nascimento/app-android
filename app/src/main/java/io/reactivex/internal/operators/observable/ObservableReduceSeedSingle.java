package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableReduceSeedSingle<T, R> extends Single<R> {
    final BiFunction<R, ? super T, R> ColorUtilsCompanion;
    final R FlutterError;
    final ObservableSource<T> IsEnabledMessage;

    public ObservableReduceSeedSingle(ObservableSource<T> observableSource, R r, BiFunction<R, ? super T, R> biFunction) {
        this.IsEnabledMessage = observableSource;
        this.FlutterError = r;
        this.ColorUtilsCompanion = biFunction;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        this.IsEnabledMessage.subscribe(new ReduceSeedObserver(singleObserver, this.ColorUtilsCompanion, this.FlutterError));
    }

    static final class ReduceSeedObserver<T, R> implements Observer<T>, Disposable {
        R ColorUtils;
        Disposable FlutterError;
        final BiFunction<R, ? super T, R> IsEnabledMessage;
        final SingleObserver<? super R> IsEnabledMessageCompanion;

        ReduceSeedObserver(SingleObserver<? super R> singleObserver, BiFunction<R, ? super T, R> biFunction, R r) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.ColorUtils = r;
            this.IsEnabledMessage = biFunction;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            R r = this.ColorUtils;
            if (r != null) {
                try {
                    this.ColorUtils = (R) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(r, t), "The reducer returned a null value");
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.FlutterError.dispose();
                    onError(th);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils != null) {
                this.ColorUtils = null;
                this.IsEnabledMessageCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            R r = this.ColorUtils;
            if (r != null) {
                this.ColorUtils = null;
                this.IsEnabledMessageCompanion.onSuccess(r);
            }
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
