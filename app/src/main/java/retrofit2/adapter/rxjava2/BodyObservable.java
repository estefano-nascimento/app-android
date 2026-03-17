package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

/* JADX INFO: loaded from: classes11.dex */
final class BodyObservable<T> extends Observable<T> {
    private final Observable<Response<T>> ColorUtils;

    BodyObservable(Observable<Response<T>> observable) {
        this.ColorUtils = observable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.ColorUtils.subscribe(new BodyObserver(observer));
    }

    static class BodyObserver<R> implements Observer<Response<R>> {
        private boolean ColorUtilsCompanion;
        private final Observer<? super R> IsEnabledMessage;

        @Override // io.reactivex.Observer
        public /* synthetic */ void onNext(Object obj) {
            Response response = (Response) obj;
            if (response.rawResponse.isSuccessful()) {
                this.IsEnabledMessage.onNext(response.body);
                return;
            }
            this.ColorUtilsCompanion = true;
            HttpException httpException = new HttpException(response);
            try {
                this.IsEnabledMessage.onError(httpException);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(httpException, th));
            }
        }

        BodyObserver(Observer<? super R> observer) {
            this.IsEnabledMessage = observer;
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            this.IsEnabledMessage.onSubscribe(disposable);
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (!this.ColorUtilsCompanion) {
                this.IsEnabledMessage.onError(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            RxJavaPlugins.IsEnabledMessageCompanion(assertionError);
        }
    }
}
