package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableReduceSeedSingle;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableReduceWithSingle<T, R> extends Single<R> {
    final BiFunction<R, ? super T, R> ColorUtilsCompanion;
    final Callable<R> FlutterError;
    final ObservableSource<T> IsEnabledMessageCompanion;

    public ObservableReduceWithSingle(ObservableSource<T> observableSource, Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        this.IsEnabledMessageCompanion = observableSource;
        this.FlutterError = callable;
        this.ColorUtilsCompanion = biFunction;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        try {
            this.IsEnabledMessageCompanion.subscribe(new ObservableReduceSeedSingle.ReduceSeedObserver(singleObserver, this.ColorUtilsCompanion, ObjectHelper.ColorUtils(this.FlutterError.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }
}
