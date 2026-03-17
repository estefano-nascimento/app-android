package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTake<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;

    public FlowableTake(Flowable<T> flowable, long j) {
        super(flowable);
        this.ColorUtils = j;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new TakeSubscriber(subscriber, this.ColorUtils));
    }

    static final class TakeSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {
        final long ColorUtils;
        boolean ColorUtilsCompanion;
        Subscription FlutterError;
        long IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;

        TakeSubscriber(Subscriber<? super T> subscriber, long j) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ColorUtils = j;
            this.IsEnabledMessage = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                if (this.ColorUtils == 0) {
                    subscription.cancel();
                    this.ColorUtilsCompanion = true;
                    EmptySubscription.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    return;
                }
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            long j = this.IsEnabledMessage;
            long j2 = j - 1;
            this.IsEnabledMessage = j2;
            if (j > 0) {
                boolean z = j2 == 0;
                this.IsEnabledMessageCompanion.onNext(t);
                if (z) {
                    this.FlutterError.cancel();
                    onComplete();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (!this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = true;
                this.FlutterError.cancel();
                this.IsEnabledMessageCompanion.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                if (!get() && compareAndSet(false, true) && j >= this.ColorUtils) {
                    this.FlutterError.request(Long.MAX_VALUE);
                } else {
                    this.FlutterError.request(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError.cancel();
        }
    }
}
