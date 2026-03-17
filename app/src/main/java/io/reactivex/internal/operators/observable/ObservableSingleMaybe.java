package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableSingleMaybe<T> extends Maybe<T> {
    final ObservableSource<T> IsEnabledMessageCompanion;

    public ObservableSingleMaybe(ObservableSource<T> observableSource) {
        this.IsEnabledMessageCompanion = observableSource;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessageCompanion.subscribe(new SingleElementObserver(maybeObserver));
    }

    static final class SingleElementObserver<T> implements Observer<T>, Disposable {
        boolean ColorUtils;
        Disposable ColorUtilsCompanion;
        final MaybeObserver<? super T> IsEnabledMessage;
        T IsEnabledMessageCompanion;

        SingleElementObserver(MaybeObserver<? super T> maybeObserver) {
            this.IsEnabledMessage = maybeObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            if (this.IsEnabledMessageCompanion == null) {
                this.IsEnabledMessageCompanion = t;
                return;
            }
            this.ColorUtils = true;
            this.ColorUtilsCompanion.dispose();
            this.IsEnabledMessage.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            T t = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            if (t == null) {
                this.IsEnabledMessage.onComplete();
            } else {
                this.IsEnabledMessage.onSuccess(t);
            }
        }
    }
}
