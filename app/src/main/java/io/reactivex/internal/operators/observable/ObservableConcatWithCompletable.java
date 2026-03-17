package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableConcatWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {
    final CompletableSource IsEnabledMessage;

    public ObservableConcatWithCompletable(Observable<T> observable, CompletableSource completableSource) {
        super(observable);
        this.IsEnabledMessage = completableSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new ConcatWithObserver(observer, this.IsEnabledMessage));
    }

    static final class ConcatWithObserver<T> extends AtomicReference<Disposable> implements Observer<T>, CompletableObserver, Disposable {
        boolean ColorUtils;
        CompletableSource ColorUtilsCompanion;
        final Observer<? super T> FlutterError;

        ConcatWithObserver(Observer<? super T> observer, CompletableSource completableSource) {
            this.FlutterError = observer;
            this.ColorUtilsCompanion = completableSource;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (!DisposableHelper.IsEnabledMessage(this, disposable) || this.ColorUtils) {
                return;
            }
            this.FlutterError.onSubscribe(this);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.ColorUtils) {
                this.FlutterError.onComplete();
                return;
            }
            this.ColorUtils = true;
            DisposableHelper.ColorUtilsCompanion(this, null);
            CompletableSource completableSource = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = null;
            completableSource.subscribe(this);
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
