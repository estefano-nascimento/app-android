package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BasicFuseableSubscriber<T, R> implements FlowableSubscriber<T>, QueueSubscription<R> {
    protected Subscription Messages_gKt;
    protected final Subscriber<? super R> ToggleMessage;
    protected QueueSubscription<T> ToggleMessageCompanion;
    protected boolean WakelockPlusApi;
    protected int WakelockPlusApiCompanion;

    public BasicFuseableSubscriber(Subscriber<? super R> subscriber) {
        this.ToggleMessage = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
            this.Messages_gKt = subscription;
            if (subscription instanceof QueueSubscription) {
                this.ToggleMessageCompanion = (QueueSubscription) subscription;
            }
            this.ToggleMessage.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.WakelockPlusApi) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        } else {
            this.WakelockPlusApi = true;
            this.ToggleMessage.onError(th);
        }
    }

    protected final void IsEnabledMessage(Throwable th) {
        Exceptions.ColorUtils(th);
        this.Messages_gKt.cancel();
        onError(th);
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.WakelockPlusApi) {
            return;
        }
        this.WakelockPlusApi = true;
        this.ToggleMessage.onComplete();
    }

    protected final int IsEnabledMessageCompanion(int i) {
        QueueSubscription<T> queueSubscription = this.ToggleMessageCompanion;
        if (queueSubscription == null || (i & 4) != 0) {
            return 0;
        }
        int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(i);
        if (iColorUtilsCompanion != 0) {
            this.WakelockPlusApiCompanion = iColorUtilsCompanion;
        }
        return iColorUtilsCompanion;
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
        this.Messages_gKt.request(j);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.Messages_gKt.cancel();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.ToggleMessageCompanion.isEmpty();
    }

    public void clear() {
        this.ToggleMessageCompanion.clear();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
