package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableRetryBiPredicate<T> extends AbstractFlowableWithUpstream<T, T> {
    final BiPredicate<? super Integer, ? super Throwable> IsEnabledMessage;

    public FlowableRetryBiPredicate(Flowable<T> flowable, BiPredicate<? super Integer, ? super Throwable> biPredicate) {
        super(flowable);
        this.IsEnabledMessage = biPredicate;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.onSubscribe(subscriptionArbiter);
        new RetryBiSubscriber(subscriber, this.IsEnabledMessage, subscriptionArbiter, this.IsEnabledMessageCompanion).IsEnabledMessage();
    }

    static final class RetryBiSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {
        long ColorUtils;
        final SubscriptionArbiter ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        final BiPredicate<? super Integer, ? super Throwable> IsEnabledMessage;
        int IsEnabledMessageCompanion;
        final Publisher<? extends T> ToggleMessageCompanion;

        RetryBiSubscriber(Subscriber<? super T> subscriber, BiPredicate<? super Integer, ? super Throwable> biPredicate, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.FlutterError = subscriber;
            this.ColorUtilsCompanion = subscriptionArbiter;
            this.ToggleMessageCompanion = publisher;
            this.IsEnabledMessage = biPredicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.ColorUtilsCompanion.ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtils++;
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            try {
                BiPredicate<? super Integer, ? super Throwable> biPredicate = this.IsEnabledMessage;
                int i = this.IsEnabledMessageCompanion + 1;
                this.IsEnabledMessageCompanion = i;
                if (!biPredicate.IsEnabledMessage(Integer.valueOf(i), th)) {
                    this.FlutterError.onError(th);
                } else {
                    IsEnabledMessage();
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.FlutterError.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.onComplete();
        }

        final void IsEnabledMessage() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    long j = this.ColorUtils;
                    if (j != 0) {
                        this.ColorUtils = 0L;
                        this.ColorUtilsCompanion.ColorUtils(j);
                    }
                    this.ToggleMessageCompanion.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }
}
