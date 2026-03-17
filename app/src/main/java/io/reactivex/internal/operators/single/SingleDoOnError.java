package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleDoOnError<T> extends Single<T> {
    final Consumer<? super Throwable> ColorUtilsCompanion;
    final SingleSource<T> IsEnabledMessage;

    public SingleDoOnError(SingleSource<T> singleSource, Consumer<? super Throwable> consumer) {
        this.IsEnabledMessage = singleSource;
        this.ColorUtilsCompanion = consumer;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessage.subscribe(new DoOnError(singleObserver));
    }

    final class DoOnError implements SingleObserver<T> {
        private final SingleObserver<? super T> IsEnabledMessage;

        DoOnError(SingleObserver<? super T> singleObserver) {
            this.IsEnabledMessage = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessage.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            try {
                SingleDoOnError.this.ColorUtilsCompanion.accept(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.IsEnabledMessage.onError(th);
        }
    }
}
