package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableRetryPredicate<T> extends AbstractFlowableWithUpstream<T, T> {
    final Predicate<? super Throwable> ColorUtilsCompanion;
    final long FlutterError;

    public FlowableRetryPredicate(Flowable<T> flowable, long j, Predicate<? super Throwable> predicate) {
        super(flowable);
        this.ColorUtilsCompanion = predicate;
        this.FlutterError = j;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.onSubscribe(subscriptionArbiter);
        new RetrySubscriber(subscriber, this.FlutterError, this.ColorUtilsCompanion, subscriptionArbiter, this.IsEnabledMessageCompanion).IsEnabledMessage();
    }

    static final class RetrySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {
        final Predicate<? super Throwable> ColorUtils;
        long ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        long IsEnabledMessage;
        final SubscriptionArbiter IsEnabledMessageCompanion;
        final Publisher<? extends T> ToggleMessageCompanion;

        RetrySubscriber(Subscriber<? super T> subscriber, long j, Predicate<? super Throwable> predicate, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.FlutterError = subscriber;
            this.IsEnabledMessageCompanion = subscriptionArbiter;
            this.ToggleMessageCompanion = publisher;
            this.ColorUtils = predicate;
            this.ColorUtilsCompanion = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.IsEnabledMessageCompanion.ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage++;
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            long j = this.ColorUtilsCompanion;
            if (j != Long.MAX_VALUE) {
                this.ColorUtilsCompanion = j - 1;
            }
            if (j == 0) {
                this.FlutterError.onError(th);
                return;
            }
            try {
                if (!this.ColorUtils.test(th)) {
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
                while (!this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    long j = this.IsEnabledMessage;
                    if (j != 0) {
                        this.IsEnabledMessage = 0L;
                        this.IsEnabledMessageCompanion.ColorUtils(j);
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
