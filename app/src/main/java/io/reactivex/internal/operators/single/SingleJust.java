package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposables;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleJust<T> extends Single<T> {
    final T IsEnabledMessage;

    public SingleJust(T t) {
        this.IsEnabledMessage = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        singleObserver.onSubscribe(Disposables.ColorUtilsCompanion());
        singleObserver.onSuccess(this.IsEnabledMessage);
    }
}
