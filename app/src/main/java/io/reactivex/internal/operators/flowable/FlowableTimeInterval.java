package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.schedulers.Timed;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableTimeInterval<T> extends AbstractFlowableWithUpstream<T, Timed<T>> {
    final Scheduler ColorUtils;
    final TimeUnit ColorUtilsCompanion;

    public FlowableTimeInterval(Flowable<T> flowable, TimeUnit timeUnit, Scheduler scheduler) {
        super(flowable);
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = timeUnit;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Timed<T>> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new TimeIntervalSubscriber(subscriber, this.ColorUtilsCompanion, this.ColorUtils));
    }

    static final class TimeIntervalSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        long ColorUtils;
        Subscription ColorUtilsCompanion;
        final Scheduler FlutterError;
        final TimeUnit IsEnabledMessage;
        final Subscriber<? super Timed<T>> IsEnabledMessageCompanion;

        TimeIntervalSubscriber(Subscriber<? super Timed<T>> subscriber, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessageCompanion = subscriber;
            this.FlutterError = scheduler;
            this.IsEnabledMessage = timeUnit;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtils = this.FlutterError.now(this.IsEnabledMessage);
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long jNow = this.FlutterError.now(this.IsEnabledMessage);
            long j = this.ColorUtils;
            this.ColorUtils = jNow;
            this.IsEnabledMessageCompanion.onNext(new Timed(t, jNow - j, this.IsEnabledMessage));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
        }
    }
}
