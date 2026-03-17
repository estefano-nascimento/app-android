package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableSingleSingle<T> extends Single<T> {
    final ObservableSource<? extends T> IsEnabledMessage;
    final T IsEnabledMessageCompanion;

    public ObservableSingleSingle(ObservableSource<? extends T> observableSource, T t) {
        this.IsEnabledMessage = observableSource;
        this.IsEnabledMessageCompanion = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessage.subscribe(new SingleElementObserver(singleObserver, this.IsEnabledMessageCompanion));
    }

    static final class SingleElementObserver<T> implements Observer<T>, Disposable {
        final T ColorUtils;
        T ColorUtilsCompanion;
        final SingleObserver<? super T> FlutterError;
        boolean IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        SingleElementObserver(SingleObserver<? super T> singleObserver, T t) {
            this.FlutterError = singleObserver;
            this.ColorUtils = t;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = t;
                return;
            }
            this.IsEnabledMessage = true;
            this.IsEnabledMessageCompanion.dispose();
            this.FlutterError.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            T t = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = null;
            if (t == null) {
                t = this.ColorUtils;
            }
            if (t != null) {
                this.FlutterError.onSuccess(t);
            } else {
                this.FlutterError.onError(new NoSuchElementException());
            }
        }
    }
}
