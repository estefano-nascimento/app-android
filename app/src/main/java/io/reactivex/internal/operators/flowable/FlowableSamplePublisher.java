package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSamplePublisher<T> extends Flowable<T> {
    final boolean ColorUtils;
    final Publisher<T> IsEnabledMessage;
    final Publisher<?> IsEnabledMessageCompanion;

    public FlowableSamplePublisher(Publisher<T> publisher, Publisher<?> publisher2, boolean z) {
        this.IsEnabledMessage = publisher;
        this.IsEnabledMessageCompanion = publisher2;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.ColorUtils) {
            this.IsEnabledMessage.subscribe(new SampleMainEmitLast(serializedSubscriber, this.IsEnabledMessageCompanion));
        } else {
            this.IsEnabledMessage.subscribe(new SampleMainNoLast(serializedSubscriber, this.IsEnabledMessageCompanion));
        }
    }

    static abstract class SamplePublisherSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super T> FlutterError;
        Subscription ToggleMessage;
        final Publisher<?> WakelockPlusApiCompanion;
        final AtomicLong ToggleMessageCompanion = new AtomicLong();
        final AtomicReference<Subscription> Messages_gKt = new AtomicReference<>();

        abstract void FlutterError();

        abstract void IsEnabledMessage();

        SamplePublisherSubscriber(Subscriber<? super T> subscriber, Publisher<?> publisher) {
            this.FlutterError = subscriber;
            this.WakelockPlusApiCompanion = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription)) {
                this.ToggleMessage = subscription;
                this.FlutterError.onSubscribe(this);
                if (this.Messages_gKt.get() == null) {
                    this.WakelockPlusApiCompanion.subscribe(new SamplerSubscriber(this));
                    subscription.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            SubscriptionHelper.IsEnabledMessage(this.Messages_gKt);
            this.FlutterError.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            SubscriptionHelper.IsEnabledMessage(this.Messages_gKt);
            FlutterError();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.Messages_gKt);
            this.ToggleMessage.cancel();
        }

        final void IsEnabledMessageCompanion() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.ToggleMessageCompanion.get() != 0) {
                    this.FlutterError.onNext(andSet);
                    BackpressureHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, 1L);
                } else {
                    cancel();
                    this.FlutterError.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }
    }

    static final class SamplerSubscriber<T> implements FlowableSubscriber<Object> {
        final SamplePublisherSubscriber<T> ColorUtilsCompanion;

        SamplerSubscriber(SamplePublisherSubscriber<T> samplePublisherSubscriber) {
            this.ColorUtilsCompanion = samplePublisherSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion.Messages_gKt, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            this.ColorUtilsCompanion.IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            SamplePublisherSubscriber<T> samplePublisherSubscriber = this.ColorUtilsCompanion;
            samplePublisherSubscriber.ToggleMessage.cancel();
            samplePublisherSubscriber.FlutterError.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            SamplePublisherSubscriber<T> samplePublisherSubscriber = this.ColorUtilsCompanion;
            samplePublisherSubscriber.ToggleMessage.cancel();
            samplePublisherSubscriber.FlutterError();
        }
    }

    static final class SampleMainNoLast<T> extends SamplePublisherSubscriber<T> {
        SampleMainNoLast(Subscriber<? super T> subscriber, Publisher<?> publisher) {
            super(subscriber, publisher);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        final void FlutterError() {
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        final void IsEnabledMessage() {
            IsEnabledMessageCompanion();
        }
    }

    public static final class SampleMainEmitLast<T> extends SamplePublisherSubscriber<T> {
        public static int ColorUtilsCompanion;
        public static int IsEnabledMessageCompanion;
        volatile boolean ColorUtils;
        final AtomicInteger IsEnabledMessage;

        SampleMainEmitLast(Subscriber<? super T> subscriber, Publisher<?> publisher) {
            super(subscriber, publisher);
            this.IsEnabledMessage = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        final void FlutterError() {
            this.ColorUtils = true;
            if (this.IsEnabledMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
                this.FlutterError.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSamplePublisher.SamplePublisherSubscriber
        final void IsEnabledMessage() {
            if (this.IsEnabledMessage.getAndIncrement() == 0) {
                do {
                    boolean z = this.ColorUtils;
                    IsEnabledMessageCompanion();
                    if (z) {
                        this.FlutterError.onComplete();
                        return;
                    }
                } while (this.IsEnabledMessage.decrementAndGet() != 0);
            }
        }

        public static int ColorUtilsCompanion() {
            int i = ColorUtilsCompanion;
            int i2 = i % 9486976;
            ColorUtilsCompanion = i + 1;
            if (i2 != 0) {
                return IsEnabledMessageCompanion;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            IsEnabledMessageCompanion = iMaxMemory;
            return iMaxMemory;
        }
    }
}
