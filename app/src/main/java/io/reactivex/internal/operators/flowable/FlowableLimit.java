package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableLimit<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;

    public FlowableLimit(Flowable<T> flowable, long j) {
        super(flowable);
        this.ColorUtils = j;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new LimitSubscriber(subscriber, this.ColorUtils));
    }

    static final class LimitSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {
        long ColorUtils;
        Subscription FlutterError;
        final Subscriber<? super T> IsEnabledMessageCompanion;

        LimitSubscriber(Subscriber<? super T> subscriber, long j) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ColorUtils = j;
            lazySet(j);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                if (this.ColorUtils == 0) {
                    subscription.cancel();
                    EmptySubscription.IsEnabledMessage(this.IsEnabledMessageCompanion);
                } else {
                    this.FlutterError = subscription;
                    this.IsEnabledMessageCompanion.onSubscribe(this);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = this.ColorUtils;
            if (j > 0) {
                long j2 = j - 1;
                this.ColorUtils = j2;
                this.IsEnabledMessageCompanion.onNext(t);
                if (j2 == 0) {
                    this.FlutterError.cancel();
                    this.IsEnabledMessageCompanion.onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils > 0) {
                this.ColorUtils = 0L;
                this.IsEnabledMessageCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils > 0) {
                this.ColorUtils = 0L;
                this.IsEnabledMessageCompanion.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            long j2;
            long j3;
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                do {
                    j2 = get();
                    if (j2 == 0) {
                        return;
                    } else {
                        j3 = j2 <= j ? j2 : j;
                    }
                } while (!compareAndSet(j2, j2 - j3));
                this.FlutterError.request(j3);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError.cancel();
        }
    }
}
