package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleFromUnsafeSource<T> extends Single<T> {
    final SingleSource<T> FlutterError;

    public SingleFromUnsafeSource(SingleSource<T> singleSource) {
        this.FlutterError = singleSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.FlutterError.subscribe(singleObserver);
    }
}
