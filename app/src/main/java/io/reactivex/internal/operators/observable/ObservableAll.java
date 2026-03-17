package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableAll<T> extends AbstractObservableWithUpstream<T, Boolean> {
    final Predicate<? super T> ColorUtils;

    public ObservableAll(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        super(observableSource);
        this.ColorUtils = predicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Boolean> observer) {
        this.FlutterError.subscribe(new AllObserver(observer, this.ColorUtils));
    }

    static final class AllObserver<T> implements Observer<T>, Disposable {
        final Predicate<? super T> ColorUtils;
        boolean ColorUtilsCompanion;
        final Observer<? super Boolean> FlutterError;
        Disposable IsEnabledMessageCompanion;

        AllObserver(Observer<? super Boolean> observer, Predicate<? super T> predicate) {
            this.FlutterError = observer;
            this.ColorUtils = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                if (this.ColorUtils.test(t)) {
                    return;
                }
                this.ColorUtilsCompanion = true;
                this.IsEnabledMessageCompanion.dispose();
                this.FlutterError.onNext(Boolean.FALSE);
                this.FlutterError.onComplete();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.FlutterError.onNext(Boolean.TRUE);
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }
    }
}
