package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableFromObservable<T> extends Completable {
    final ObservableSource<T> IsEnabledMessageCompanion;

    public CompletableFromObservable(ObservableSource<T> observableSource) {
        this.IsEnabledMessageCompanion = observableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessageCompanion.subscribe(new CompletableFromObservableObserver(completableObserver));
    }

    static final class CompletableFromObservableObserver<T> implements Observer<T> {
        final CompletableObserver FlutterError;

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
        }

        CompletableFromObservableObserver(CompletableObserver completableObserver) {
            this.FlutterError = completableObserver;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError.onSubscribe(disposable);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError.onComplete();
        }
    }
}
