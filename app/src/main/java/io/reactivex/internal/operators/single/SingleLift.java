package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOperator;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleLift<T, R> extends Single<R> {
    final SingleSource<T> ColorUtilsCompanion;
    final SingleOperator<? extends R, ? super T> FlutterError;

    public SingleLift(SingleSource<T> singleSource, SingleOperator<? extends R, ? super T> singleOperator) {
        this.ColorUtilsCompanion = singleSource;
        this.FlutterError = singleOperator;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super R> singleObserver) {
        try {
            this.ColorUtilsCompanion.subscribe((SingleObserver) ObjectHelper.ColorUtils(this.FlutterError.apply(singleObserver), "The onLift returned a null SingleObserver"));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.FlutterError(th, singleObserver);
        }
    }
}
