package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableTakeLast<T> extends AbstractFlowableWithUpstream<T, T> {
    final int ColorUtils;

    public FlowableTakeLast(Flowable<T> flowable, int i) {
        super(flowable);
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new TakeLastSubscriber(subscriber, this.ColorUtils));
    }

    static final class TakeLastSubscriber<T> extends ArrayDeque<T> implements FlowableSubscriber<T>, Subscription {
        volatile boolean ColorUtils;
        volatile boolean FlutterError;
        final int IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        Subscription Messages_gKt;
        final AtomicLong ColorUtilsCompanion = new AtomicLong();
        final AtomicInteger ToggleMessageCompanion = new AtomicInteger();

        TakeLastSubscriber(Subscriber<? super T> subscriber, int i) {
            this.IsEnabledMessageCompanion = subscriber;
            this.IsEnabledMessage = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
                this.Messages_gKt = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage == size()) {
                poll();
            }
            offer(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError = true;
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ColorUtilsCompanion, j);
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils = true;
            this.Messages_gKt.cancel();
        }

        private void IsEnabledMessage() {
            if (this.ToggleMessageCompanion.getAndIncrement() == 0) {
                Subscriber<? super T> subscriber = this.IsEnabledMessageCompanion;
                long jAddAndGet = this.ColorUtilsCompanion.get();
                while (!this.ColorUtils) {
                    if (this.FlutterError) {
                        long j = 0;
                        while (j != jAddAndGet) {
                            if (this.ColorUtils) {
                                return;
                            }
                            T tPoll = poll();
                            if (tPoll == null) {
                                subscriber.onComplete();
                                return;
                            } else {
                                subscriber.onNext(tPoll);
                                j++;
                            }
                        }
                        if (j != 0 && jAddAndGet != Long.MAX_VALUE) {
                            jAddAndGet = this.ColorUtilsCompanion.addAndGet(-j);
                        }
                    }
                    if (this.ToggleMessageCompanion.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }
}
