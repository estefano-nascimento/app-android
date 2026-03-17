package com.jakewharton.retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes5.dex */
final class CallObservable<T> extends Observable<Response<T>> {
    private final Call<T> IsEnabledMessageCompanion;

    CallObservable(Call<T> call) {
        this.IsEnabledMessageCompanion = call;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Response<T>> observer) {
        boolean z;
        Call<T> callIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        observer.onSubscribe(new CallDisposable(callIsEnabledMessage));
        try {
            Response<T> responseIsEnabledMessageCompanion = callIsEnabledMessage.IsEnabledMessageCompanion();
            if (!callIsEnabledMessage.ColorUtilsCompanion()) {
                observer.onNext(responseIsEnabledMessageCompanion);
            }
            if (callIsEnabledMessage.ColorUtilsCompanion()) {
                return;
            }
            try {
                observer.onComplete();
            } catch (Throwable th) {
                th = th;
                z = true;
                Exceptions.ColorUtils(th);
                if (z) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                }
                if (callIsEnabledMessage.ColorUtilsCompanion()) {
                    return;
                }
                try {
                    observer.onError(th);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    static final class CallDisposable implements Disposable {
        private final Call<?> ColorUtilsCompanion;

        CallDisposable(Call<?> call) {
            this.ColorUtilsCompanion = call;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.FlutterError();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.ColorUtilsCompanion();
        }
    }
}
