package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableTakeUntilPredicate<T> extends AbstractObservableWithUpstream<T, T> {
    final Predicate<? super T> IsEnabledMessageCompanion;

    public ObservableTakeUntilPredicate(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        super(observableSource);
        this.IsEnabledMessageCompanion = predicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new TakeUntilPredicateObserver(observer, this.IsEnabledMessageCompanion));
    }

    static final class TakeUntilPredicateObserver<T> implements Observer<T>, Disposable {
        boolean ColorUtils;
        final Predicate<? super T> ColorUtilsCompanion;
        final Observer<? super T> FlutterError;
        Disposable IsEnabledMessage;

        TakeUntilPredicateObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            this.FlutterError = observer;
            this.ColorUtilsCompanion = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            this.FlutterError.onNext(t);
            try {
                if (this.ColorUtilsCompanion.test(t)) {
                    this.ColorUtils = true;
                    this.IsEnabledMessage.dispose();
                    this.FlutterError.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (!this.ColorUtils) {
                this.ColorUtils = true;
                this.FlutterError.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.FlutterError.onComplete();
        }
    }
}
