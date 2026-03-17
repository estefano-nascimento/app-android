package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDoOnLifecycle<T> extends AbstractFlowableWithUpstream<T, T> {
    private final Action ColorUtils;
    private final Consumer<? super Subscription> ColorUtilsCompanion;
    private final LongConsumer IsEnabledMessage;

    public FlowableDoOnLifecycle(Flowable<T> flowable, Consumer<? super Subscription> consumer, LongConsumer longConsumer, Action action) {
        super(flowable);
        this.ColorUtilsCompanion = consumer;
        this.IsEnabledMessage = longConsumer;
        this.ColorUtils = action;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SubscriptionLambdaSubscriber(subscriber, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class SubscriptionLambdaSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        final Consumer<? super Subscription> ColorUtils;
        final LongConsumer ColorUtilsCompanion;
        final Action FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        SubscriptionLambdaSubscriber(Subscriber<? super T> subscriber, Consumer<? super Subscription> consumer, LongConsumer longConsumer, Action action) {
            this.IsEnabledMessage = subscriber;
            this.ColorUtils = consumer;
            this.FlutterError = action;
            this.ColorUtilsCompanion = longConsumer;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            try {
                this.ColorUtils.accept(subscription);
                if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                    this.IsEnabledMessageCompanion = subscription;
                    this.IsEnabledMessage.onSubscribe(this);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                subscription.cancel();
                this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
                EmptySubscription.ColorUtils(th, this.IsEnabledMessage);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion != SubscriptionHelper.CANCELLED) {
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion != SubscriptionHelper.CANCELLED) {
                this.IsEnabledMessage.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.IsEnabledMessageCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            Subscription subscription = this.IsEnabledMessageCompanion;
            if (subscription != SubscriptionHelper.CANCELLED) {
                this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
                subscription.cancel();
            }
        }
    }
}
