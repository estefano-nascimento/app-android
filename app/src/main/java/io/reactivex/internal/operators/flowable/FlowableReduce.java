package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableReduce<T> extends AbstractFlowableWithUpstream<T, T> {
    final BiFunction<T, T, T> ColorUtilsCompanion;

    public FlowableReduce(Flowable<T> flowable, BiFunction<T, T, T> biFunction) {
        super(flowable);
        this.ColorUtilsCompanion = biFunction;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ReduceSubscriber(subscriber, this.ColorUtilsCompanion));
    }

    static final class ReduceSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {
        Subscription ColorUtils;
        final BiFunction<T, T, T> IsEnabledMessage;

        ReduceSubscriber(Subscriber<? super T> subscriber, BiFunction<T, T, T> biFunction) {
            super(subscriber);
            this.IsEnabledMessage = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.Messages_gKt.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils == SubscriptionHelper.CANCELLED) {
                return;
            }
            T t2 = this.ArtificialStackFrames;
            if (t2 == null) {
                this.ArtificialStackFrames = t;
                return;
            }
            try {
                this.ArtificialStackFrames = (T) ObjectHelper.ColorUtils((Object) this.IsEnabledMessage.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils == SubscriptionHelper.CANCELLED) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                this.Messages_gKt.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils == SubscriptionHelper.CANCELLED) {
                return;
            }
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            T t = this.ArtificialStackFrames;
            if (t != null) {
                ColorUtils(t);
            } else {
                this.Messages_gKt.onComplete();
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.ColorUtils.cancel();
            this.ColorUtils = SubscriptionHelper.CANCELLED;
        }
    }
}
