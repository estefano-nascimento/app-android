package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTakeUntil<T, U> extends AbstractFlowableWithUpstream<T, T> {
    final Publisher<? extends U> FlutterError;

    public FlowableTakeUntil(Flowable<T> flowable, Publisher<? extends U> publisher) {
        super(flowable);
        this.FlutterError = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        TakeUntilMainSubscriber takeUntilMainSubscriber = new TakeUntilMainSubscriber(subscriber);
        subscriber.onSubscribe(takeUntilMainSubscriber);
        this.FlutterError.subscribe(takeUntilMainSubscriber.IsEnabledMessage);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) takeUntilMainSubscriber);
    }

    static final class TakeUntilMainSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super T> ColorUtilsCompanion;
        final AtomicLong ColorUtils = new AtomicLong();
        final AtomicReference<Subscription> FlutterError = new AtomicReference<>();
        final TakeUntilMainSubscriber<T>.OtherSubscriber IsEnabledMessage = new OtherSubscriber();
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();

        TakeUntilMainSubscriber(Subscriber<? super T> subscriber) {
            this.ColorUtilsCompanion = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.FlutterError, this.ColorUtils, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            HalfSerializer.ColorUtilsCompanion(this.ColorUtilsCompanion, t, this, this.IsEnabledMessageCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
            HalfSerializer.ColorUtilsCompanion((Subscriber<?>) this.ColorUtilsCompanion, th, (AtomicInteger) this, this.IsEnabledMessageCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
            HalfSerializer.ColorUtils(this.ColorUtilsCompanion, this, this.IsEnabledMessageCompanion);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.FlutterError, this.ColorUtils, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
        }

        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            public final void onSubscribe(Subscription subscription) {
                SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            public final void onNext(Object obj) {
                SubscriptionHelper.IsEnabledMessage(this);
                onComplete();
            }

            @Override // org.reactivestreams.Subscriber
            public final void onError(Throwable th) {
                SubscriptionHelper.IsEnabledMessage(TakeUntilMainSubscriber.this.FlutterError);
                Subscriber<? super T> subscriber = TakeUntilMainSubscriber.this.ColorUtilsCompanion;
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                HalfSerializer.ColorUtilsCompanion((Subscriber<?>) subscriber, th, (AtomicInteger) takeUntilMainSubscriber, takeUntilMainSubscriber.IsEnabledMessageCompanion);
            }

            @Override // org.reactivestreams.Subscriber
            public final void onComplete() {
                SubscriptionHelper.IsEnabledMessage(TakeUntilMainSubscriber.this.FlutterError);
                Subscriber<? super T> subscriber = TakeUntilMainSubscriber.this.ColorUtilsCompanion;
                TakeUntilMainSubscriber takeUntilMainSubscriber = TakeUntilMainSubscriber.this;
                HalfSerializer.ColorUtils(subscriber, takeUntilMainSubscriber, takeUntilMainSubscriber.IsEnabledMessageCompanion);
            }
        }
    }
}
