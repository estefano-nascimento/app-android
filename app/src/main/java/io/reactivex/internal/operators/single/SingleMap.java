package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleMap<T, R> extends Single<R> {
    final Function<? super T, ? extends R> FlutterError;
    final SingleSource<? extends T> IsEnabledMessage;

    public SingleMap(SingleSource<? extends T> singleSource, Function<? super T, ? extends R> function) {
        this.IsEnabledMessage = singleSource;
        this.FlutterError = function;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        this.IsEnabledMessage.subscribe(new MapSingleObserver(singleObserver, this.FlutterError));
    }

    static final class MapSingleObserver<T, R> implements SingleObserver<T> {
        final Function<? super T, ? extends R> ColorUtilsCompanion;
        final SingleObserver<? super R> IsEnabledMessageCompanion;

        MapSingleObserver(SingleObserver<? super R> singleObserver, Function<? super T, ? extends R> function) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                this.IsEnabledMessageCompanion.onSuccess(ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }
    }
}
