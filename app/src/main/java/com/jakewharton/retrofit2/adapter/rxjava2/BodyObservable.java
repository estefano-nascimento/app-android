package com.jakewharton.retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
final class BodyObservable<T> extends Observable<T> {
    private final Observable<Response<T>> ColorUtilsCompanion;

    BodyObservable(Observable<Response<T>> observable) {
        this.ColorUtilsCompanion = observable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.ColorUtilsCompanion.subscribe(new BodyObserver(observer));
    }

    static class BodyObserver<R> implements Observer<Response<R>> {
        private boolean ColorUtilsCompanion;
        private final Observer<? super R> IsEnabledMessageCompanion;

        @Override // io.reactivex.Observer
        public /* synthetic */ void onNext(Object obj) {
            Response response = (Response) obj;
            if (response.rawResponse.isSuccessful()) {
                this.IsEnabledMessageCompanion.onNext(response.body);
                return;
            }
            this.ColorUtilsCompanion = true;
            HttpException httpException = new HttpException(response);
            try {
                this.IsEnabledMessageCompanion.onError(httpException);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(httpException, th));
            }
        }

        BodyObserver(Observer<? super R> observer) {
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion.onSubscribe(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.ColorUtilsCompanion) {
                this.IsEnabledMessageCompanion.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.IsEnabledMessageCompanion(assertionError);
        }
    }
}
