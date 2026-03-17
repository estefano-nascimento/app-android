package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.mixed.MaterializeSingleObserver;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeMaterialize<T> extends Single<Notification<T>> {
    final Maybe<T> IsEnabledMessage;

    public MaybeMaterialize(Maybe<T> maybe) {
        this.IsEnabledMessage = maybe;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Notification<T>> singleObserver) {
        this.IsEnabledMessage.subscribe(new MaterializeSingleObserver(singleObserver));
    }
}
