package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableOnErrorNext<T> extends AbstractObservableWithUpstream<T, T> {
    final boolean ColorUtils;
    final Function<? super Throwable, ? extends ObservableSource<? extends T>> IsEnabledMessage;

    public ObservableOnErrorNext(ObservableSource<T> observableSource, Function<? super Throwable, ? extends ObservableSource<? extends T>> function, boolean z) {
        super(observableSource);
        this.IsEnabledMessage = function;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        OnErrorNextObserver onErrorNextObserver = new OnErrorNextObserver(observer, this.IsEnabledMessage, this.ColorUtils);
        observer.onSubscribe(onErrorNextObserver.ColorUtilsCompanion);
        this.FlutterError.subscribe(onErrorNextObserver);
    }

    static final class OnErrorNextObserver<T> implements Observer<T> {
        boolean ColorUtils;
        final SequentialDisposable ColorUtilsCompanion = new SequentialDisposable();
        final boolean FlutterError;
        final Observer<? super T> IsEnabledMessage;
        final Function<? super Throwable, ? extends ObservableSource<? extends T>> IsEnabledMessageCompanion;
        boolean ToggleMessageCompanion;

        OnErrorNextObserver(Observer<? super T> observer, Function<? super Throwable, ? extends ObservableSource<? extends T>> function, boolean z) {
            this.IsEnabledMessage = observer;
            this.IsEnabledMessageCompanion = function;
            this.FlutterError = z;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            this.IsEnabledMessage.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ToggleMessageCompanion) {
                if (this.ColorUtils) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                } else {
                    this.IsEnabledMessage.onError(th);
                    return;
                }
            }
            this.ToggleMessageCompanion = true;
            if (this.FlutterError && !(th instanceof Exception)) {
                this.IsEnabledMessage.onError(th);
                return;
            }
            try {
                ObservableSource<? extends T> observableSourceApply = this.IsEnabledMessageCompanion.apply(th);
                if (observableSourceApply == null) {
                    NullPointerException nullPointerException = new NullPointerException("Observable is null");
                    nullPointerException.initCause(th);
                    this.IsEnabledMessage.onError(nullPointerException);
                    return;
                }
                observableSourceApply.subscribe(this);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.ToggleMessageCompanion = true;
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, disposable);
        }
    }
}
