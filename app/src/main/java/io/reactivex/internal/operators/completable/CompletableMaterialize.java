package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableMaterialize<T> extends Single<Notification<T>> {
    final Completable ColorUtils;

    public CompletableMaterialize(Completable completable) {
        this.ColorUtils = completable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Notification<T>> singleObserver) {
        this.ColorUtils.subscribe(new MaterializeSingleObserver(singleObserver));
    }
}
