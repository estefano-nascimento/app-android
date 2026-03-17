package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSkip<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtilsCompanion;

    public FlowableSkip(Flowable<T> flowable, long j) {
        super(flowable);
        this.ColorUtilsCompanion = j;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SkipSubscriber(subscriber, this.ColorUtilsCompanion));
    }

    static final class SkipSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        long ColorUtilsCompanion;
        final Subscriber<? super T> IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        SkipSubscriber(Subscriber<? super T> subscriber, long j) {
            this.IsEnabledMessage = subscriber;
            this.ColorUtilsCompanion = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                long j = this.ColorUtilsCompanion;
                this.IsEnabledMessageCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = this.ColorUtilsCompanion;
            if (j != 0) {
                this.ColorUtilsCompanion = j - 1;
            } else {
                this.IsEnabledMessage.onNext(t);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.IsEnabledMessageCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion.cancel();
        }
    }
}
