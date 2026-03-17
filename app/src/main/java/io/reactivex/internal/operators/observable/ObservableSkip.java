package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableSkip<T> extends AbstractObservableWithUpstream<T, T> {
    final long IsEnabledMessage;

    public ObservableSkip(ObservableSource<T> observableSource, long j) {
        super(observableSource);
        this.IsEnabledMessage = j;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new SkipObserver(observer, this.IsEnabledMessage));
    }

    static final class SkipObserver<T> implements Observer<T>, Disposable {
        Disposable ColorUtils;
        long ColorUtilsCompanion;
        final Observer<? super T> IsEnabledMessage;

        SkipObserver(Observer<? super T> observer, long j) {
            this.IsEnabledMessage = observer;
            this.ColorUtilsCompanion = j;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            long j = this.ColorUtilsCompanion;
            if (j != 0) {
                this.ColorUtilsCompanion = j - 1;
            } else {
                this.IsEnabledMessage.onNext(t);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }
    }
}
