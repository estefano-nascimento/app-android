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
public final class ObservableAnySingle<T> extends Single<Boolean> implements FuseToObservable<Boolean> {
    final ObservableSource<T> ColorUtils;
    final Predicate<? super T> ColorUtilsCompanion;

    public ObservableAnySingle(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        this.ColorUtils = observableSource;
        this.ColorUtilsCompanion = predicate;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.ColorUtils.subscribe(new AnyObserver(singleObserver, this.ColorUtilsCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<Boolean> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableAny(this.ColorUtils, this.ColorUtilsCompanion));
    }

    static final class AnyObserver<T> implements Observer<T>, Disposable {
        final Predicate<? super T> ColorUtils;
        final SingleObserver<? super Boolean> ColorUtilsCompanion;
        Disposable IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        AnyObserver(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.ColorUtilsCompanion = singleObserver;
            this.ColorUtils = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            try {
                if (this.ColorUtils.test(t)) {
                    this.IsEnabledMessageCompanion = true;
                    this.IsEnabledMessage.dispose();
                    this.ColorUtilsCompanion.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessageCompanion = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion.onSuccess(Boolean.FALSE);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.isDisposed();
        }
    }
}
