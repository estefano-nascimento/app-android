package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableRepeat<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;

    public FlowableRepeat(Flowable<T> flowable, long j) {
        super(flowable);
        this.ColorUtils = j;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SubscriptionArbiter subscriptionArbiter = new SubscriptionArbiter(false);
        subscriber.onSubscribe(subscriptionArbiter);
        long j = this.ColorUtils;
        new RepeatSubscriber(subscriber, j != Long.MAX_VALUE ? j - 1 : Long.MAX_VALUE, subscriptionArbiter, this.IsEnabledMessageCompanion).ColorUtils();
    }

    static final class RepeatSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T> {
        final Publisher<? extends T> ColorUtils;
        final SubscriptionArbiter ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        long IsEnabledMessage;
        long IsEnabledMessageCompanion;

        RepeatSubscriber(Subscriber<? super T> subscriber, long j, SubscriptionArbiter subscriptionArbiter, Publisher<? extends T> publisher) {
            this.FlutterError = subscriber;
            this.ColorUtilsCompanion = subscriptionArbiter;
            this.ColorUtils = publisher;
            this.IsEnabledMessageCompanion = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.ColorUtilsCompanion.ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage++;
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            long j = this.IsEnabledMessageCompanion;
            if (j != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion = j - 1;
            }
            if (j != 0) {
                ColorUtils();
            } else {
                this.FlutterError.onComplete();
            }
        }

        final void ColorUtils() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.ColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    long j = this.IsEnabledMessage;
                    if (j != 0) {
                        this.IsEnabledMessage = 0L;
                        this.ColorUtilsCompanion.ColorUtils(j);
                    }
                    this.ColorUtils.subscribe(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }
    }
}
