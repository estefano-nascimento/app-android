package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableElementAtMaybe<T> extends Maybe<T> implements FuseToObservable<T> {
    final long ColorUtilsCompanion;
    final ObservableSource<T> FlutterError;

    public ObservableElementAtMaybe(ObservableSource<T> observableSource, long j) {
        this.FlutterError = observableSource;
        this.ColorUtilsCompanion = j;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.FlutterError.subscribe(new ElementAtObserver(maybeObserver, this.ColorUtilsCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<T> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableElementAt(this.FlutterError, this.ColorUtilsCompanion, null, false));
    }

    static final class ElementAtObserver<T> implements Observer<T>, Disposable {
        final MaybeObserver<? super T> ColorUtils;
        boolean ColorUtilsCompanion;
        long FlutterError;
        Disposable IsEnabledMessage;
        final long IsEnabledMessageCompanion;

        ElementAtObserver(MaybeObserver<? super T> maybeObserver, long j) {
            this.ColorUtils = maybeObserver;
            this.IsEnabledMessageCompanion = j;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtils.onSubscribe(this);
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
            if (this.ColorUtilsCompanion) {
                return;
            }
            long j = this.FlutterError;
            if (j != this.IsEnabledMessageCompanion) {
                this.FlutterError = j + 1;
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessage.dispose();
            this.ColorUtils.onSuccess(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.ColorUtils.onComplete();
        }
    }
}
