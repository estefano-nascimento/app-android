package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableScanSeed<T, R> extends AbstractObservableWithUpstream<T, R> {
    final BiFunction<R, ? super T, R> ColorUtilsCompanion;
    final Callable<R> IsEnabledMessageCompanion;

    public ObservableScanSeed(ObservableSource<T> observableSource, Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        super(observableSource);
        this.ColorUtilsCompanion = biFunction;
        this.IsEnabledMessageCompanion = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        try {
            this.FlutterError.subscribe(new ScanSeedObserver(observer, this.ColorUtilsCompanion, ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The seed supplied is null")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class ScanSeedObserver<T, R> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        boolean ColorUtilsCompanion;
        R FlutterError;
        final Observer<? super R> IsEnabledMessage;
        final BiFunction<R, ? super T, R> IsEnabledMessageCompanion;

        ScanSeedObserver(Observer<? super R> observer, BiFunction<R, ? super T, R> biFunction, R r) {
            this.IsEnabledMessage = observer;
            this.IsEnabledMessageCompanion = biFunction;
            this.FlutterError = r;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessage.onSubscribe(this);
                this.IsEnabledMessage.onNext(this.FlutterError);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                R r = (R) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(this.FlutterError, t), "The accumulator returned a null value");
                this.FlutterError = r;
                this.IsEnabledMessage.onNext(r);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessage.onComplete();
        }
    }
}
