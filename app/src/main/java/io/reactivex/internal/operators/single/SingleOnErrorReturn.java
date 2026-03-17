package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleOnErrorReturn<T> extends Single<T> {
    final T ColorUtils;
    final SingleSource<? extends T> FlutterError;
    final Function<? super Throwable, ? extends T> IsEnabledMessageCompanion;

    public SingleOnErrorReturn(SingleSource<? extends T> singleSource, Function<? super Throwable, ? extends T> function, T t) {
        this.FlutterError = singleSource;
        this.IsEnabledMessageCompanion = function;
        this.ColorUtils = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.FlutterError.subscribe(new OnErrorReturn(singleObserver));
    }

    final class OnErrorReturn implements SingleObserver<T> {
        private final SingleObserver<? super T> ColorUtilsCompanion;

        OnErrorReturn(SingleObserver<? super T> singleObserver) {
            this.ColorUtilsCompanion = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            T tApply;
            if (SingleOnErrorReturn.this.IsEnabledMessageCompanion != null) {
                try {
                    tApply = SingleOnErrorReturn.this.IsEnabledMessageCompanion.apply(th);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    this.ColorUtilsCompanion.onError(new CompositeException(th, th2));
                    return;
                }
            } else {
                tApply = SingleOnErrorReturn.this.ColorUtils;
            }
            if (tApply == null) {
                NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                nullPointerException.initCause(th);
                this.ColorUtilsCompanion.onError(nullPointerException);
                return;
            }
            this.ColorUtilsCompanion.onSuccess(tApply);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.ColorUtilsCompanion.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion.onSuccess(t);
        }
    }
}
