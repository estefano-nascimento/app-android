package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableAndThenObservable<R> extends Observable<R> {
    final CompletableSource ColorUtilsCompanion;
    final ObservableSource<? extends R> FlutterError;

    public CompletableAndThenObservable(CompletableSource completableSource, ObservableSource<? extends R> observableSource) {
        this.ColorUtilsCompanion = completableSource;
        this.FlutterError = observableSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        AndThenObservableObserver andThenObservableObserver = new AndThenObservableObserver(observer, this.FlutterError);
        observer.onSubscribe(andThenObservableObserver);
        this.ColorUtilsCompanion.subscribe(andThenObservableObserver);
    }

    static final class AndThenObservableObserver<R> extends AtomicReference<Disposable> implements Observer<R>, CompletableObserver, Disposable {
        ObservableSource<? extends R> ColorUtils;
        final Observer<? super R> ColorUtilsCompanion;

        AndThenObservableObserver(Observer<? super R> observer, ObservableSource<? extends R> observableSource) {
            this.ColorUtils = observableSource;
            this.ColorUtilsCompanion = observer;
        }

        @Override // io.reactivex.Observer
        public final void onNext(R r) {
            this.ColorUtilsCompanion.onNext(r);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            ObservableSource<? extends R> observableSource = this.ColorUtils;
            if (observableSource == null) {
                this.ColorUtilsCompanion.onComplete();
            } else {
                this.ColorUtils = null;
                observableSource.subscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this, disposable);
        }
    }
}
