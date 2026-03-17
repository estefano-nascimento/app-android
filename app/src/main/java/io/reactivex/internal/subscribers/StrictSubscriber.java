package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public class StrictSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
    volatile boolean ColorUtils;
    final Subscriber<? super T> ColorUtilsCompanion;
    final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();
    final AtomicLong IsEnabledMessage = new AtomicLong();
    final AtomicReference<Subscription> ToggleMessageCompanion = new AtomicReference<>();
    final AtomicBoolean FlutterError = new AtomicBoolean();

    public StrictSubscriber(Subscriber<? super T> subscriber) {
        this.ColorUtilsCompanion = subscriber;
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        if (j <= 0) {
            cancel();
            StringBuilder sb = new StringBuilder("§3.9 violated: positive request amount required but it was ");
            sb.append(j);
            onError(new IllegalArgumentException(sb.toString()));
            return;
        }
        SubscriptionHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, this.IsEnabledMessage, j);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (this.ColorUtils) {
            return;
        }
        SubscriptionHelper.IsEnabledMessage(this.ToggleMessageCompanion);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (this.FlutterError.compareAndSet(false, true)) {
            this.ColorUtilsCompanion.onSubscribe(this);
            SubscriptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.IsEnabledMessage, subscription);
        } else {
            subscription.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, t, this, this.IsEnabledMessageCompanion);
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.ColorUtils = true;
        HalfSerializer.ColorUtilsCompanion((Subscriber<?>) this.ColorUtilsCompanion, th, (AtomicInteger) this, this.IsEnabledMessageCompanion);
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.ColorUtils = true;
        HalfSerializer.ColorUtils(this.ColorUtilsCompanion, this, this.IsEnabledMessageCompanion);
    }
}
