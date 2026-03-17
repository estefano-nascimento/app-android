package com.jakewharton.retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
final class ResultObservable<T> extends Observable<Result<T>> {
    private final Observable<Response<T>> ColorUtilsCompanion;

    ResultObservable(Observable<Response<T>> observable) {
        this.ColorUtilsCompanion = observable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Result<T>> observer) {
        this.ColorUtilsCompanion.subscribe(new ResultObserver(observer));
    }

    static class ResultObserver<R> implements Observer<Response<R>> {
        private final Observer<? super Result<R>> IsEnabledMessage;

        @Override // io.reactivex.Observer
        public /* synthetic */ void onNext(Object obj) {
            this.IsEnabledMessage.onNext(Result.FlutterError((Response) obj));
        }

        ResultObserver(Observer<? super Result<R>> observer) {
            this.IsEnabledMessage = observer;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            this.IsEnabledMessage.onSubscribe(disposable);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            try {
                this.IsEnabledMessage.onNext(Result.ColorUtilsCompanion(th));
                this.IsEnabledMessage.onComplete();
            } catch (Throwable th2) {
                try {
                    this.IsEnabledMessage.onError(th2);
                } catch (Throwable th3) {
                    Exceptions.ColorUtils(th3);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th2, th3));
                }
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            this.IsEnabledMessage.onComplete();
        }
    }
}
