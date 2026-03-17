package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableOnErrorReturn<T> extends AbstractObservableWithUpstream<T, T> {
    final Function<? super Throwable, ? extends T> IsEnabledMessage;

    public ObservableOnErrorReturn(ObservableSource<T> observableSource, Function<? super Throwable, ? extends T> function) {
        super(observableSource);
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new OnErrorReturnObserver(observer, this.IsEnabledMessage));
    }

    static final class OnErrorReturnObserver<T> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        final Function<? super Throwable, ? extends T> IsEnabledMessageCompanion;

        OnErrorReturnObserver(Observer<? super T> observer, Function<? super Throwable, ? extends T> function) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessageCompanion = function;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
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
            this.ColorUtilsCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            try {
                T tApply = this.IsEnabledMessageCompanion.apply(th);
                if (tApply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th);
                    this.ColorUtilsCompanion.onError(nullPointerException);
                } else {
                    this.ColorUtilsCompanion.onNext(tApply);
                    this.ColorUtilsCompanion.onComplete();
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ColorUtilsCompanion.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }
    }
}
