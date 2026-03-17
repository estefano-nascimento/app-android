package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableDelaySubscriptionOther<T, U> extends Flowable<T> {
    final Publisher<? extends T> ColorUtils;
    final Publisher<U> ColorUtilsCompanion;

    public FlowableDelaySubscriptionOther(Publisher<? extends T> publisher, Publisher<U> publisher2) {
        this.ColorUtils = publisher;
        this.ColorUtilsCompanion = publisher2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        MainSubscriber mainSubscriber = new MainSubscriber(subscriber, this.ColorUtils);
        subscriber.onSubscribe(mainSubscriber);
        this.ColorUtilsCompanion.subscribe(mainSubscriber.IsEnabledMessage);
    }

    static final class MainSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {
        final Publisher<? extends T> ColorUtils;
        final Subscriber<? super T> FlutterError;
        final MainSubscriber<T>.OtherSubscriber IsEnabledMessage = new OtherSubscriber();
        final AtomicReference<Subscription> IsEnabledMessageCompanion = new AtomicReference<>();

        MainSubscriber(Subscriber<? super T> subscriber, Publisher<? extends T> publisher) {
            this.FlutterError = subscriber;
            this.ColorUtils = publisher;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                SubscriptionHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessage);
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this, subscription);
        }

        final class OtherSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
            OtherSubscriber() {
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            public final void onSubscribe(Subscription subscription) {
                if (SubscriptionHelper.FlutterError(this, subscription)) {
                    subscription.request(Long.MAX_VALUE);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public final void onNext(Object obj) {
                Subscription subscription = get();
                if (subscription != SubscriptionHelper.CANCELLED) {
                    lazySet(SubscriptionHelper.CANCELLED);
                    subscription.cancel();
                    MainSubscriber mainSubscriber = MainSubscriber.this;
                    mainSubscriber.ColorUtils.subscribe(mainSubscriber);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public final void onError(Throwable th) {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber.this.FlutterError.onError(th);
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public final void onComplete() {
                if (get() != SubscriptionHelper.CANCELLED) {
                    MainSubscriber mainSubscriber = MainSubscriber.this;
                    mainSubscriber.ColorUtils.subscribe(mainSubscriber);
                }
            }
        }
    }
}
