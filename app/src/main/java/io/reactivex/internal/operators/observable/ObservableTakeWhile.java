package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTakeWhile<T> extends AbstractObservableWithUpstream<T, T> {
    final Predicate<? super T> ColorUtils;

    public ObservableTakeWhile(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        super(observableSource);
        this.ColorUtils = predicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new TakeWhileObserver(observer, this.ColorUtils));
    }

    static final class TakeWhileObserver<T> implements Observer<T>, Disposable {
        boolean ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        Disposable FlutterError;
        final Predicate<? super T> IsEnabledMessage;

        TakeWhileObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessage = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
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

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            try {
                if (!this.IsEnabledMessage.test(t)) {
                    this.ColorUtils = true;
                    this.FlutterError.dispose();
                    this.ColorUtilsCompanion.onComplete();
                    return;
                }
                this.ColorUtilsCompanion.onNext(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.ColorUtilsCompanion.onComplete();
        }
    }
}
