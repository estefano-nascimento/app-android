package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableWithLatestFrom<T, U, R> extends AbstractFlowableWithUpstream<T, R> {
    final BiFunction<? super T, ? super U, ? extends R> ColorUtils;
    final Publisher<? extends U> IsEnabledMessage;

    public FlowableWithLatestFrom(Flowable<T> flowable, BiFunction<? super T, ? super U, ? extends R> biFunction, Publisher<? extends U> publisher) {
        super(flowable);
        this.ColorUtils = biFunction;
        this.IsEnabledMessage = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(serializedSubscriber, this.ColorUtils);
        serializedSubscriber.onSubscribe(withLatestFromSubscriber);
        this.IsEnabledMessage.subscribe(new FlowableWithLatestSubscriber(withLatestFromSubscriber));
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) withLatestFromSubscriber);
    }

    static final class WithLatestFromSubscriber<T, U, R> extends AtomicReference<U> implements ConditionalSubscriber<T>, Subscription {
        final Subscriber<? super R> ColorUtilsCompanion;
        final BiFunction<? super T, ? super U, ? extends R> IsEnabledMessageCompanion;
        final AtomicReference<Subscription> FlutterError = new AtomicReference<>();
        final AtomicLong ColorUtils = new AtomicLong();
        final AtomicReference<Subscription> IsEnabledMessage = new AtomicReference<>();

        WithLatestFromSubscriber(Subscriber<? super R> subscriber, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.ColorUtilsCompanion = subscriber;
            this.IsEnabledMessageCompanion = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.FlutterError, this.ColorUtils, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t)) {
                return;
            }
            this.FlutterError.get().request(1L);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            U u = get();
            if (u == null) {
                return false;
            }
            try {
                this.ColorUtilsCompanion.onNext(ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(t, u), "The combiner returned a null value"));
                return true;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                this.ColorUtilsCompanion.onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
            this.ColorUtilsCompanion.onComplete();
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
    }

    final class FlowableWithLatestSubscriber implements FlowableSubscriber<U> {
        private final WithLatestFromSubscriber<T, U, R> IsEnabledMessage;

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        FlowableWithLatestSubscriber(WithLatestFromSubscriber<T, U, R> withLatestFromSubscriber) {
            this.IsEnabledMessage = withLatestFromSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.IsEnabledMessage.IsEnabledMessage, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(U u) {
            this.IsEnabledMessage.lazySet(u);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            WithLatestFromSubscriber<T, U, R> withLatestFromSubscriber = this.IsEnabledMessage;
            SubscriptionHelper.IsEnabledMessage(withLatestFromSubscriber.FlutterError);
            withLatestFromSubscriber.ColorUtilsCompanion.onError(th);
        }
    }
}
