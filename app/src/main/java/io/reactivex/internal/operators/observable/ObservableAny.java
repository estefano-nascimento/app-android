package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableAny<T> extends AbstractObservableWithUpstream<T, Boolean> {
    final Predicate<? super T> ColorUtils;

    public ObservableAny(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        super(observableSource);
        this.ColorUtils = predicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Boolean> observer) {
        this.FlutterError.subscribe(new AnyObserver(observer, this.ColorUtils));
    }

    static final class AnyObserver<T> implements Observer<T>, Disposable {
        final Observer<? super Boolean> ColorUtils;
        Disposable ColorUtilsCompanion;
        boolean FlutterError;
        final Predicate<? super T> IsEnabledMessage;

        AnyObserver(Observer<? super Boolean> observer, Predicate<? super T> predicate) {
            this.ColorUtils = observer;
            this.IsEnabledMessage = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            try {
                if (this.IsEnabledMessage.test(t)) {
                    this.FlutterError = true;
                    this.ColorUtilsCompanion.dispose();
                    this.ColorUtils.onNext(Boolean.TRUE);
                    this.ColorUtils.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.ColorUtils.onNext(Boolean.FALSE);
            this.ColorUtils.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }
    }
}
