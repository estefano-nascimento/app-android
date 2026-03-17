package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableRepeatUntil<T> extends AbstractFlowableWithUpstream<T, T> {
    final BooleanSupplier IsEnabledMessage;

    public FlowableRepeatUntil(Flowable<T> flowable, BooleanSupplier booleanSupplier) {
        super(flowable);
        this.IsEnabledMessage = booleanSupplier;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.onSubscribe(subscriptionArbiter);
        new RepeatSubscriber(subscriber, this.IsEnabledMessage, subscriptionArbiter, this.IsEnabledMessageCompanion).FlutterError();
    }

    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {
        final BooleanSupplier ColorUtils;
        final SubscriptionArbiter ColorUtilsCompanion;
        final Publisher<? extends T> FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        long IsEnabledMessageCompanion;

        RepeatSubscriber(Subscriber<? super T> subscriber, BooleanSupplier booleanSupplier, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.IsEnabledMessage = subscriber;
            this.ColorUtilsCompanion = subscriptionArbiter;
            this.FlutterError = publisher;
            this.ColorUtils = booleanSupplier;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.ColorUtilsCompanion.ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion++;
            this.IsEnabledMessage.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            try {
                if (this.ColorUtils.ColorUtils()) {
                    this.IsEnabledMessage.onComplete();
                } else {
                    FlutterError();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.onError(th);
            }
        }

        final void FlutterError() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    long j = this.IsEnabledMessageCompanion;
                    if (j != 0) {
                        this.IsEnabledMessageCompanion = 0L;
                        this.ColorUtilsCompanion.ColorUtils(j);
                    }
                    this.FlutterError.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }
}
