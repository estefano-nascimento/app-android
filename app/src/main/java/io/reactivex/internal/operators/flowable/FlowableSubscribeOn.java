package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSubscribeOn<T> extends AbstractFlowableWithUpstream<T, T> {
    final boolean ColorUtilsCompanion;
    final Scheduler IsEnabledMessage;

    public FlowableSubscribeOn(Flowable<T> flowable, Scheduler scheduler, boolean z) {
        super(flowable);
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        Scheduler.Worker workerCreateWorker = this.IsEnabledMessage.createWorker();
        SubscribeOnSubscriber subscribeOnSubscriber = new SubscribeOnSubscriber(subscriber, workerCreateWorker, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
        subscriber.onSubscribe(subscribeOnSubscriber);
        workerCreateWorker.schedule(subscribeOnSubscriber);
    }

    static final class SubscribeOnSubscriber<T> extends AtomicReference<Thread> implements FlowableSubscriber<T>, Subscription, Runnable {
        final boolean ColorUtils;
        final Subscriber<? super T> IsEnabledMessage;
        Publisher<T> IsEnabledMessageCompanion;
        final Scheduler.Worker ToggleMessageCompanion;
        final AtomicReference<Subscription> FlutterError = new AtomicReference<>();
        final AtomicLong ColorUtilsCompanion = new AtomicLong();

        SubscribeOnSubscriber(Subscriber<? super T> subscriber, Scheduler.Worker worker, Publisher<T> publisher, boolean z) {
            this.IsEnabledMessage = subscriber;
            this.ToggleMessageCompanion = worker;
            this.IsEnabledMessageCompanion = publisher;
            this.ColorUtils = !z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            lazySet(Thread.currentThread());
            Publisher<T> publisher = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            publisher.subscribe(this);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.FlutterError, subscription)) {
                long andSet = this.ColorUtilsCompanion.getAndSet(0L);
                if (andSet != 0) {
                    FlutterError(andSet, subscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
            this.ToggleMessageCompanion.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
            this.ToggleMessageCompanion.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                Subscription subscription = this.FlutterError.get();
                if (subscription != null) {
                    FlutterError(j, subscription);
                    return;
                }
                BackpressureHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, j);
                Subscription subscription2 = this.FlutterError.get();
                if (subscription2 != null) {
                    long andSet = this.ColorUtilsCompanion.getAndSet(0L);
                    if (andSet != 0) {
                        FlutterError(andSet, subscription2);
                    }
                }
            }
        }

        private void FlutterError(long j, Subscription subscription) {
            if (this.ColorUtils || Thread.currentThread() == get()) {
                subscription.request(j);
            } else {
                this.ToggleMessageCompanion.schedule(new Request(subscription, j));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            this.ToggleMessageCompanion.dispose();
        }

        static final class Request implements Runnable {
            final long FlutterError;
            final Subscription IsEnabledMessage;

            Request(Subscription subscription, long j) {
                this.IsEnabledMessage = subscription;
                this.FlutterError = j;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.IsEnabledMessage.request(this.FlutterError);
            }
        }
    }
}
