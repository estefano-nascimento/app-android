package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

/* JADX INFO: loaded from: classes11.dex */
final class CallExecuteObservable<T> extends Observable<Response<T>> {
    private final Call<T> FlutterError;

    CallExecuteObservable(Call<T> call) {
        this.FlutterError = call;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Response<T>> observer) {
        boolean z;
        Call<T> callIsEnabledMessage = this.FlutterError.IsEnabledMessage();
        CallDisposable callDisposable = new CallDisposable(callIsEnabledMessage);
        observer.onSubscribe(callDisposable);
        if (callDisposable.isDisposed()) {
            return;
        }
        try {
            Response<T> responseIsEnabledMessageCompanion = callIsEnabledMessage.IsEnabledMessageCompanion();
            if (!callDisposable.isDisposed()) {
                observer.onNext(responseIsEnabledMessageCompanion);
            }
            if (callDisposable.isDisposed()) {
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
                if (callDisposable.isDisposed()) {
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
        private volatile boolean IsEnabledMessage;

        CallDisposable(Call<?> call) {
            this.ColorUtilsCompanion = call;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage = true;
            this.ColorUtilsCompanion.FlutterError();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }
}
