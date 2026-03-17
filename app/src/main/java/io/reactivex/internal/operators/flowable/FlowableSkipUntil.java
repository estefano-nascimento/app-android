package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSkipUntil<T, U> extends AbstractFlowableWithUpstream<T, T> {
    final Publisher<U> ColorUtils;

    public FlowableSkipUntil(Flowable<T> flowable, Publisher<U> publisher) {
        super(flowable);
        this.ColorUtils = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SkipUntilMainSubscriber skipUntilMainSubscriber = new SkipUntilMainSubscriber(subscriber);
        subscriber.onSubscribe(skipUntilMainSubscriber);
        this.ColorUtils.subscribe(skipUntilMainSubscriber.ColorUtilsCompanion);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) skipUntilMainSubscriber);
    }

    static final class SkipUntilMainSubscriber<T> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {
        volatile boolean ColorUtils;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final AtomicReference<Subscription> Messages_gKt = new AtomicReference<>();
        final AtomicLong IsEnabledMessage = new AtomicLong();
        final SkipUntilMainSubscriber<T>.OtherSubscriber ColorUtilsCompanion = new OtherSubscriber();
        final AtomicThrowable FlutterError = new AtomicThrowable();

        SkipUntilMainSubscriber(Subscriber<? super T> subscriber) {
            this.IsEnabledMessageCompanion = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, this.IsEnabledMessage, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t)) {
                return;
            }
            this.Messages_gKt.get().request(1L);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (!this.ColorUtils) {
                return false;
            }
            HalfSerializer.ColorUtilsCompanion(this.IsEnabledMessageCompanion, t, this, this.FlutterError);
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            HalfSerializer.ColorUtilsCompanion((Subscriber<?>) this.IsEnabledMessageCompanion, th, (AtomicInteger) this, this.FlutterError);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            HalfSerializer.ColorUtils(this.IsEnabledMessageCompanion, this, this.FlutterError);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.Messages_gKt, this.IsEnabledMessage, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.Messages_gKt);
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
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
                SkipUntilMainSubscriber.this.ColorUtils = true;
                get().cancel();
            }

            @Override // org.reactivestreams.Subscriber
            public final void onError(Throwable th) {
                SubscriptionHelper.IsEnabledMessage(SkipUntilMainSubscriber.this.Messages_gKt);
                Subscriber<? super T> subscriber = SkipUntilMainSubscriber.this.IsEnabledMessageCompanion;
                SkipUntilMainSubscriber skipUntilMainSubscriber = SkipUntilMainSubscriber.this;
                HalfSerializer.ColorUtilsCompanion((Subscriber<?>) subscriber, th, (AtomicInteger) skipUntilMainSubscriber, skipUntilMainSubscriber.FlutterError);
            }

            @Override // org.reactivestreams.Subscriber
            public final void onComplete() {
                SkipUntilMainSubscriber.this.ColorUtils = true;
            }
        }
    }
}
