package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.FlowableProcessor;
import io.reactivex.processors.SerializedProcessor;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableRepeatWhen<T> extends AbstractFlowableWithUpstream<T, T> {
    final Function<? super Flowable<Object>, ? extends Publisher<?>> ColorUtils;

    public FlowableRepeatWhen(Flowable<T> flowable, Function<? super Flowable<Object>, ? extends Publisher<?>> function) {
        super(flowable);
        this.ColorUtils = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        SerializedProcessor serializedProcessor = new SerializedProcessor(UnicastProcessor.IsEnabledMessageCompanion(8));
        try {
            Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.ColorUtils.apply(serializedProcessor), "handler returned a null Publisher");
            WhenReceiver whenReceiver = new WhenReceiver(this.IsEnabledMessageCompanion);
            RepeatWhenSubscriber repeatWhenSubscriber = new RepeatWhenSubscriber(serializedSubscriber, serializedProcessor, whenReceiver);
            whenReceiver.FlutterError = repeatWhenSubscriber;
            subscriber.onSubscribe(repeatWhenSubscriber);
            publisher.subscribe(whenReceiver);
            whenReceiver.onNext(0);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static final class WhenReceiver<T, U> extends AtomicInteger implements FlowableSubscriber<Object>, Subscription {
        final Publisher<T> ColorUtilsCompanion;
        WhenSourceSubscriber<T, U> FlutterError;
        final AtomicReference<Subscription> IsEnabledMessage = new AtomicReference<>();
        final AtomicLong IsEnabledMessageCompanion = new AtomicLong();

        WhenReceiver(Publisher<T> publisher) {
            this.ColorUtilsCompanion = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (getAndIncrement() == 0) {
                while (this.IsEnabledMessage.get() != SubscriptionHelper.CANCELLED) {
                    this.ColorUtilsCompanion.subscribe(this.FlutterError);
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.cancel();
            this.FlutterError.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.cancel();
            this.FlutterError.IsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
        }
    }

    static abstract class WhenSourceSubscriber<T, U> extends SubscriptionArbiter implements FlowableSubscriber<T> {
        private long ColorUtils;
        protected final FlowableProcessor<U> FlutterError;
        protected final Subscription IsEnabledMessage;
        protected final Subscriber<? super T> IsEnabledMessageCompanion;

        WhenSourceSubscriber(Subscriber<? super T> subscriber, FlowableProcessor<U> flowableProcessor, Subscription subscription) {
            super(false);
            this.IsEnabledMessageCompanion = subscriber;
            this.FlutterError = flowableProcessor;
            this.IsEnabledMessage = subscription;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtils++;
            this.IsEnabledMessageCompanion.onNext(t);
        }

        protected final void FlutterError(U u) {
            ColorUtils(EmptySubscription.INSTANCE);
            long j = this.ColorUtils;
            if (j != 0) {
                this.ColorUtils = 0L;
                ColorUtils(j);
            }
            this.IsEnabledMessage.request(1L);
            this.FlutterError.onNext(u);
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.IsEnabledMessage.cancel();
        }
    }

    static final class RepeatWhenSubscriber<T> extends WhenSourceSubscriber<T, Object> {
        RepeatWhenSubscriber(Subscriber<? super T> subscriber, FlowableProcessor<Object> flowableProcessor, Subscription subscription) {
            super(subscriber, flowableProcessor, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.cancel();
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            FlutterError(0);
        }
    }
}
