package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
    final int ColorUtils;
    public volatile boolean ColorUtilsCompanion;
    public final int FlutterError;
    final InnerQueuedSubscriberSupport<T> IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    public long WakelockPlusApi;
    public volatile SimpleQueue<T> WakelockPlusApiCompanion;

    public InnerQueuedSubscriber(InnerQueuedSubscriberSupport<T> innerQueuedSubscriberSupport, int i) {
        this.IsEnabledMessage = innerQueuedSubscriberSupport;
        this.ColorUtils = i;
        this.FlutterError = i - (i >> 2);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.FlutterError(this, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(3);
                if (iColorUtilsCompanion == 1) {
                    this.IsEnabledMessageCompanion = iColorUtilsCompanion;
                    this.WakelockPlusApiCompanion = queueSubscription;
                    this.ColorUtilsCompanion = true;
                    this.IsEnabledMessage.FlutterError(this);
                    return;
                }
                if (iColorUtilsCompanion == 2) {
                    this.IsEnabledMessageCompanion = iColorUtilsCompanion;
                    this.WakelockPlusApiCompanion = queueSubscription;
                    QueueDrainHelper.ColorUtils(subscription, this.ColorUtils);
                    return;
                }
            }
            this.WakelockPlusApiCompanion = QueueDrainHelper.IsEnabledMessage(this.ColorUtils);
            QueueDrainHelper.ColorUtils(subscription, this.ColorUtils);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        if (this.IsEnabledMessageCompanion == 0) {
            this.IsEnabledMessage.ColorUtils(this, t);
        } else {
            this.IsEnabledMessage.FlutterError();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        this.IsEnabledMessage.ColorUtilsCompanion(this, th);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        this.IsEnabledMessage.FlutterError(this);
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        if (this.IsEnabledMessageCompanion != 1) {
            long j2 = this.WakelockPlusApi + j;
            if (j2 < this.FlutterError) {
                this.WakelockPlusApi = j2;
            } else {
                this.WakelockPlusApi = 0L;
                get().request(j2);
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        SubscriptionHelper.IsEnabledMessage(this);
    }
}
