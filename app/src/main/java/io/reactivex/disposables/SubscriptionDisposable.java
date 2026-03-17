package io.reactivex.disposables;

import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
final class SubscriptionDisposable extends ReferenceDisposable<Subscription> {
    @Override // io.reactivex.disposables.ReferenceDisposable
    protected final /* synthetic */ void IsEnabledMessage(Subscription subscription) {
        subscription.cancel();
    }
}
