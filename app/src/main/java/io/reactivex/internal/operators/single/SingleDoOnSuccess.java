package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleDoOnSuccess<T> extends Single<T> {
    final Consumer<? super T> FlutterError;
    final SingleSource<T> IsEnabledMessageCompanion;

    public SingleDoOnSuccess(SingleSource<T> singleSource, Consumer<? super T> consumer) {
        this.IsEnabledMessageCompanion = singleSource;
        this.FlutterError = consumer;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessageCompanion.subscribe(new DoOnSuccess(singleObserver));
    }

    final class DoOnSuccess implements SingleObserver<T> {
        final SingleObserver<? super T> IsEnabledMessageCompanion;

        DoOnSuccess(SingleObserver<? super T> singleObserver) {
            this.IsEnabledMessageCompanion = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                SingleDoOnSuccess.this.FlutterError.accept(t);
                this.IsEnabledMessageCompanion.onSuccess(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }
    }
}
