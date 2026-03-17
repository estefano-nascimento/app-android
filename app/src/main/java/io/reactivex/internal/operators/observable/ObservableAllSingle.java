package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableAllSingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {
    final Predicate<? super T> FlutterError;
    final ObservableSource<T> IsEnabledMessage;

    public ObservableAllSingle(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        this.IsEnabledMessage = observableSource;
        this.FlutterError = predicate;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.IsEnabledMessage.subscribe(new AllObserver(singleObserver, this.FlutterError));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<Boolean> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableAll(this.IsEnabledMessage, this.FlutterError));
    }

    static final class AllObserver<T> implements Observer<T>, Disposable {
        final SingleObserver<? super Boolean> ColorUtils;
        Disposable FlutterError;
        boolean IsEnabledMessage;
        final Predicate<? super T> IsEnabledMessageCompanion;

        AllObserver(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.ColorUtils = singleObserver;
            this.IsEnabledMessageCompanion = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                if (this.IsEnabledMessageCompanion.test(t)) {
                    return;
                }
                this.IsEnabledMessage = true;
                this.FlutterError.dispose();
                this.ColorUtils.onSuccess(Boolean.FALSE);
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
            this.ColorUtils.onSuccess(Boolean.TRUE);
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
