package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableDetach<T> extends AbstractFlowableWithUpstream<T, T> {
    public FlowableDetach(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DetachSubscriber(subscriber));
    }

    static final class DetachSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        Subscription ColorUtils;
        Subscriber<? super T> FlutterError;

        DetachSubscriber(Subscriber<? super T> subscriber) {
            this.FlutterError = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtils.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            Subscription subscription = this.ColorUtils;
            this.ColorUtils = EmptyComponent.INSTANCE;
            this.FlutterError = EmptyComponent.IsEnabledMessage();
            subscription.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            Subscriber<? super T> subscriber = this.FlutterError;
            this.ColorUtils = EmptyComponent.INSTANCE;
            this.FlutterError = EmptyComponent.IsEnabledMessage();
            subscriber.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            Subscriber<? super T> subscriber = this.FlutterError;
            this.ColorUtils = EmptyComponent.INSTANCE;
            this.FlutterError = EmptyComponent.IsEnabledMessage();
            subscriber.onComplete();
        }
    }
}
