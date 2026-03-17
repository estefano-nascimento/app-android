package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableCollect<T, U> extends AbstractFlowableWithUpstream<T, U> {
    final BiConsumer<? super U, ? super T> FlutterError;
    final Callable<? extends U> IsEnabledMessage;

    public FlowableCollect(Flowable<T> flowable, Callable<? extends U> callable, BiConsumer<? super U, ? super T> biConsumer) {
        super(flowable);
        this.IsEnabledMessage = callable;
        this.FlutterError = biConsumer;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        try {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new CollectSubscriber(subscriber, ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "The initial value supplied is null"), this.FlutterError));
        } catch (Throwable th) {
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static final class CollectSubscriber<T, U> extends DeferredScalarSubscription<U> implements FlowableSubscriber<T> {
        final BiConsumer<? super U, ? super T> ColorUtils;
        boolean FlutterError;
        Subscription IsEnabledMessage;
        final U IsEnabledMessageCompanion;

        CollectSubscriber(Subscriber<? super U> subscriber, U u, BiConsumer<? super U, ? super T> biConsumer) {
            super(subscriber);
            this.ColorUtils = biConsumer;
            this.IsEnabledMessageCompanion = u;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessage, subscription)) {
                this.IsEnabledMessage = subscription;
                this.Messages_gKt.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            try {
                this.ColorUtils.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.Messages_gKt.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            ColorUtils(this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.IsEnabledMessage.cancel();
        }
    }
}
