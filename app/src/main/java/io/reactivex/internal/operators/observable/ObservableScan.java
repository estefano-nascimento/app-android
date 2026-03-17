package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableScan<T> extends AbstractObservableWithUpstream<T, T> {
    final BiFunction<T, T, T> ColorUtils;

    public ObservableScan(ObservableSource<T> observableSource, BiFunction<T, T, T> biFunction) {
        super(observableSource);
        this.ColorUtils = biFunction;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new ScanObserver(observer, this.ColorUtils));
    }

    static final class ScanObserver<T> implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtils;
        final BiFunction<T, T, T> ColorUtilsCompanion;
        Disposable FlutterError;
        boolean IsEnabledMessage;
        T IsEnabledMessageCompanion;

        ScanObserver(Observer<? super T> observer, BiFunction<T, T, T> biFunction) {
            this.ColorUtils = observer;
            this.ColorUtilsCompanion = biFunction;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.ColorUtils.onSubscribe(this);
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

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            Observer<? super T> observer = this.ColorUtils;
            T t2 = this.IsEnabledMessageCompanion;
            if (t2 == null) {
                this.IsEnabledMessageCompanion = t;
                observer.onNext(t);
                return;
            }
            try {
                ?? r4 = (T) ObjectHelper.ColorUtils((Object) this.ColorUtilsCompanion.apply(t2, t), "The value returned by the accumulator is null");
                this.IsEnabledMessageCompanion = r4;
                observer.onNext(r4);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils.onComplete();
        }
    }
}
