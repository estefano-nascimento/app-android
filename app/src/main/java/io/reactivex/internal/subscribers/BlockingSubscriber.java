package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
    public static final Object IsEnabledMessage = new Object();
    final Queue<Object> ColorUtilsCompanion;

    public BlockingSubscriber(Queue<Object> queue) {
        this.ColorUtilsCompanion = queue;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.FlutterError(this, subscription)) {
            this.ColorUtilsCompanion.offer(NotificationLite.IsEnabledMessageCompanion((Subscription) this));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        this.ColorUtilsCompanion.offer(NotificationLite.IsEnabledMessageCompanion(t));
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        this.ColorUtilsCompanion.offer(NotificationLite.IsEnabledMessageCompanion(th));
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        this.ColorUtilsCompanion.offer(NotificationLite.ColorUtils());
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        get().request(j);
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (SubscriptionHelper.IsEnabledMessage(this)) {
            this.ColorUtilsCompanion.offer(IsEnabledMessage);
        }
    }
}
