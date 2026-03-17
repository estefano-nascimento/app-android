package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableToSingle<T> extends Single<T> {
    final CompletableSource ColorUtils;
    final Callable<? extends T> ColorUtilsCompanion;
    final T IsEnabledMessage;

    public CompletableToSingle(CompletableSource completableSource, Callable<? extends T> callable, T t) {
        this.ColorUtils = completableSource;
        this.IsEnabledMessage = t;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtils.subscribe(new ToSingle(singleObserver));
    }

    final class ToSingle implements CompletableObserver {
        private final SingleObserver<? super T> IsEnabledMessage;

        ToSingle(SingleObserver<? super T> singleObserver) {
            this.IsEnabledMessage = singleObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            T tCall;
            if (CompletableToSingle.this.ColorUtilsCompanion != null) {
                try {
                    tCall = CompletableToSingle.this.ColorUtilsCompanion.call();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.IsEnabledMessage.onError(th);
                    return;
                }
            } else {
                tCall = CompletableToSingle.this.IsEnabledMessage;
            }
            if (tCall == null) {
                this.IsEnabledMessage.onError(new NullPointerException("The value supplied is null"));
            } else {
                this.IsEnabledMessage.onSuccess(tCall);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessage.onSubscribe(disposable);
        }
    }
}
