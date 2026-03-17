package io.reactivex.internal.subscriptions;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class AsyncSubscription extends AtomicLong implements Subscription, Disposable {
    final AtomicReference<Disposable> ColorUtilsCompanion = new AtomicReference<>();
    final AtomicReference<Subscription> IsEnabledMessage = new AtomicReference<>();

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        SubscriptionHelper.ColorUtilsCompanion(this.IsEnabledMessage, this, j);
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
        DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.IsEnabledMessage.get() == SubscriptionHelper.CANCELLED;
    }
}
