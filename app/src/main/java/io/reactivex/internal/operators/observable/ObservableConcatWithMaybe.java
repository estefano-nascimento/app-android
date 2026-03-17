package io.reactivex.internal.operators.observable;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableConcatWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {
    final MaybeSource<? extends T> ColorUtils;

    public ObservableConcatWithMaybe(Observable<T> observable, MaybeSource<? extends T> maybeSource) {
        super(observable);
        this.ColorUtils = maybeSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new ConcatWithObserver(observer, this.ColorUtils));
    }

    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, MaybeObserver<T>, Disposable {
        final Observer<? super T> ColorUtilsCompanion;
        boolean FlutterError;
        MaybeSource<? extends T> IsEnabledMessage;

        ConcatWithObserver(Observer<? super T> observer, MaybeSource<? extends T> maybeSource) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessage = maybeSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (!DisposableHelper.IsEnabledMessage(this, disposable) || this.FlutterError) {
                return;
            }
            this.ColorUtilsCompanion.onSubscribe(this);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ColorUtilsCompanion.onNext(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion.onNext(t);
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                this.ColorUtilsCompanion.onComplete();
                return;
            }
            this.FlutterError = true;
            DisposableHelper.ColorUtilsCompanion(this, null);
            MaybeSource<? extends T> maybeSource = this.IsEnabledMessage;
            this.IsEnabledMessage = null;
            maybeSource.subscribe(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }
}
