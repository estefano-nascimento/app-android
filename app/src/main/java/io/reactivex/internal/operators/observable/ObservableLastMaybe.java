package io.reactivex.internal.operators.observable;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableLastMaybe<T> extends Maybe<T> {
    final ObservableSource<T> IsEnabledMessage;

    public ObservableLastMaybe(ObservableSource<T> observableSource) {
        this.IsEnabledMessage = observableSource;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new LastObserver(maybeObserver));
    }

    static final class LastObserver<T> implements Observer<T>, Disposable {
        T ColorUtils;
        Disposable ColorUtilsCompanion;
        final MaybeObserver<? super T> IsEnabledMessage;

        LastObserver(MaybeObserver<? super T> maybeObserver) {
            this.IsEnabledMessage = maybeObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.dispose();
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion == DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
            this.ColorUtils = null;
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
            T t = this.ColorUtils;
            if (t != null) {
                this.ColorUtils = null;
                this.IsEnabledMessage.onSuccess(t);
            } else {
                this.IsEnabledMessage.onComplete();
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtils = t;
        }
    }
}
