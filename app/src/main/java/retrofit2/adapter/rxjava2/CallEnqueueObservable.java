package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: loaded from: classes11.dex */
final class CallEnqueueObservable<T> extends Observable<Response<T>> {
    private final Call<T> IsEnabledMessageCompanion;

    CallEnqueueObservable(Call<T> call) {
        this.IsEnabledMessageCompanion = call;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Response<T>> observer) {
        Call<T> callIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        CallCallback callCallback = new CallCallback(callIsEnabledMessage, observer);
        observer.onSubscribe(callCallback);
        if (callCallback.isDisposed()) {
            return;
        }
        callIsEnabledMessage.ColorUtils(callCallback);
    }

    static final class CallCallback<T> implements Disposable, Callback<T> {
        private final Call<?> ColorUtils;
        private final Observer<? super Response<T>> FlutterError;
        private volatile boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion = false;

        CallCallback(Call<?> call, Observer<? super Response<T>> observer) {
            this.ColorUtils = call;
            this.FlutterError = observer;
        }

        @Override // retrofit2.Callback
        public final void onResponse(Call<T> call, Response<T> response) {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                this.FlutterError.onNext(response);
                if (this.IsEnabledMessage) {
                    return;
                }
                this.IsEnabledMessageCompanion = true;
                this.FlutterError.onComplete();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                if (this.IsEnabledMessageCompanion) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                }
                if (this.IsEnabledMessage) {
                    return;
                }
                try {
                    this.FlutterError.onError(th);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
                }
            }
        }

        @Override // retrofit2.Callback
        public final void onFailure(Call<T> call, Throwable th) {
            if (call.ColorUtilsCompanion()) {
                return;
            }
            try {
                this.FlutterError.onError(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage = true;
            this.ColorUtils.FlutterError();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }
}
