package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleDoOnEvent<T> extends Single<T> {
    final SingleSource<T> FlutterError;
    final BiConsumer<? super T, ? super Throwable> IsEnabledMessage;

    public SingleDoOnEvent(SingleSource<T> singleSource, BiConsumer<? super T, ? super Throwable> biConsumer) {
        this.FlutterError = singleSource;
        this.IsEnabledMessage = biConsumer;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.FlutterError.subscribe(new DoOnEvent(singleObserver));
    }

    final class DoOnEvent implements SingleObserver<T> {
        private final SingleObserver<? super T> IsEnabledMessageCompanion;

        DoOnEvent(SingleObserver<? super T> singleObserver) {
            this.IsEnabledMessageCompanion = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                SingleDoOnEvent.this.IsEnabledMessage.IsEnabledMessageCompanion(t, null);
                this.IsEnabledMessageCompanion.onSuccess(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            try {
                SingleDoOnEvent.this.IsEnabledMessage.IsEnabledMessageCompanion(null, th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.IsEnabledMessageCompanion.onError(th);
        }
    }
}
