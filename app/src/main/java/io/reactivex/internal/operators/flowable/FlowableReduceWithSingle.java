package io.reactivex.internal.operators.flowable;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableReduceSeedSingle;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableReduceWithSingle<T, R> extends Single<R> {
    final Publisher<T> ColorUtilsCompanion;
    final Callable<R> FlutterError;
    final BiFunction<R, ? super T, R> IsEnabledMessage;

    public FlowableReduceWithSingle(Publisher<T> publisher, Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        this.ColorUtilsCompanion = publisher;
        this.FlutterError = callable;
        this.IsEnabledMessage = biFunction;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        try {
            this.ColorUtilsCompanion.subscribe(new FlowableReduceSeedSingle.ReduceSeedObserver(singleObserver, this.IsEnabledMessage, ObjectHelper.ColorUtils(this.FlutterError.call(), "The seedSupplier returned a null value")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }
}
