package io.reactivex.internal.subscribers;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BasicFuseableConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, QueueSubscription<R> {
    protected boolean ColorUtils;
    protected final ConditionalSubscriber<? super R> Messages_gKt;
    protected Subscription ToggleMessage;
    protected QueueSubscription<T> WakelockPlusApi;
    protected int WakelockPlusApiCompanion;

    public BasicFuseableConditionalSubscriber(ConditionalSubscriber<? super R> conditionalSubscriber) {
        this.Messages_gKt = conditionalSubscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription)) {
            this.ToggleMessage = subscription;
            if (subscription instanceof QueueSubscription) {
                this.WakelockPlusApi = (QueueSubscription) subscription;
            }
            this.Messages_gKt.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.ColorUtils) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        } else {
            this.ColorUtils = true;
            this.Messages_gKt.onError(th);
        }
    }

    protected final void FlutterError(Throwable th) {
        Exceptions.ColorUtils(th);
        this.ToggleMessage.cancel();
        onError(th);
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        this.Messages_gKt.onComplete();
    }

    protected final int IsEnabledMessage(int i) {
        QueueSubscription<T> queueSubscription = this.WakelockPlusApi;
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
        this.ToggleMessage.request(j);
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        this.ToggleMessage.cancel();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return this.WakelockPlusApi.isEmpty();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
        this.WakelockPlusApi.clear();
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
