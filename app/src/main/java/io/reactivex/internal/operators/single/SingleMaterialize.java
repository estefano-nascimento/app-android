package io.reactivex.internal.operators.single;

import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleMaterialize<T> extends Single<Notification<T>> {
    final Single<T> ColorUtils;

    public SingleMaterialize(Single<T> single) {
        this.ColorUtils = single;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Notification<T>> singleObserver) {
        this.ColorUtils.subscribe(new MaterializeSingleObserver(singleObserver));
    }
}
