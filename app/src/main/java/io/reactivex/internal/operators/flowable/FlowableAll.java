package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableAll<T> extends AbstractFlowableWithUpstream<T, Boolean> {
    final Predicate<? super T> IsEnabledMessage;

    public FlowableAll(Flowable<T> flowable, Predicate<? super T> predicate) {
        super(flowable);
        this.IsEnabledMessage = predicate;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Boolean> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new AllSubscriber(subscriber, this.IsEnabledMessage));
    }

    static final class AllSubscriber<T> extends DeferredScalarSubscription<Boolean> implements FlowableSubscriber<T> {
        final Predicate<? super T> ColorUtils;
        boolean ColorUtilsCompanion;
        Subscription FlutterError;

        AllSubscriber(Subscriber<? super Boolean> subscriber, Predicate<? super T> predicate) {
            super(subscriber);
            this.ColorUtils = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.Messages_gKt.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                if (this.ColorUtils.test(t)) {
                    return;
                }
                this.ColorUtilsCompanion = true;
                this.FlutterError.cancel();
                ColorUtils(Boolean.FALSE);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.Messages_gKt.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            ColorUtils(Boolean.TRUE);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.FlutterError.cancel();
        }
    }
}
