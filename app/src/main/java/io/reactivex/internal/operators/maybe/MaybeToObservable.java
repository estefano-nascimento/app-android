package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import io.reactivex.internal.observers.DeferredScalarDisposable;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeToObservable<T> extends Observable<T> implements HasUpstreamMaybeSource<T> {
    final MaybeSource<T> IsEnabledMessage;

    public MaybeToObservable(MaybeSource<T> maybeSource) {
        this.IsEnabledMessage = maybeSource;
    }

    public static <T> MaybeObserver<T> IsEnabledMessageCompanion(Observer<? super T> observer) {
        return new MaybeToObservableObserver(observer);
    }

    static final class MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements MaybeObserver<T> {
        Disposable ColorUtils;

        MaybeToObservableObserver(Observer<? super T> observer) {
            super(observer);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            IsEnabledMessageCompanion(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            ColorUtilsCompanion(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.disposables.Disposable
        public final void dispose() {
            super.dispose();
            this.ColorUtils.dispose();
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessage.subscribe(new MaybeToObservableObserver(observer));
    }
}
