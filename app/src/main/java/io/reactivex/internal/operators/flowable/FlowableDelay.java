package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDelay<T> extends AbstractFlowableWithUpstream<T, T> {
    final Scheduler ColorUtils;
    final long ColorUtilsCompanion;
    final boolean FlutterError;
    final TimeUnit IsEnabledMessage;

    public FlowableDelay(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(flowable);
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessage = timeUnit;
        this.ColorUtils = scheduler;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DelaySubscriber(!this.FlutterError ? new SerializedSubscriber(subscriber) : subscriber, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils.createWorker(), this.FlutterError));
    }

    static final class DelaySubscriber<T> implements FlowableSubscriber<T>, Subscription {
        final long ColorUtils;
        final boolean ColorUtilsCompanion;
        Subscription FlutterError;
        final TimeUnit IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final Scheduler.Worker WakelockPlusApi;

        DelaySubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ColorUtils = j;
            this.IsEnabledMessage = timeUnit;
            this.WakelockPlusApi = worker;
            this.ColorUtilsCompanion = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.WakelockPlusApi.schedule(new OnNext(t), this.ColorUtils, this.IsEnabledMessage);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.WakelockPlusApi.schedule(new OnError(th), this.ColorUtilsCompanion ? this.ColorUtils : 0L, this.IsEnabledMessage);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.WakelockPlusApi.schedule(new OnComplete(), this.ColorUtils, this.IsEnabledMessage);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.FlutterError.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError.cancel();
            this.WakelockPlusApi.dispose();
        }

        final class OnNext implements Runnable {
            private final T FlutterError;

            OnNext(T t) {
                this.FlutterError = t;
            }

            @Override // java.lang.Runnable
            public final void run() {
                DelaySubscriber.this.IsEnabledMessageCompanion.onNext(this.FlutterError);
            }
        }

        final class OnError implements Runnable {
            private final Throwable ColorUtils;

            OnError(Throwable th) {
                this.ColorUtils = th;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    DelaySubscriber.this.IsEnabledMessageCompanion.onError(this.ColorUtils);
                } finally {
                    DelaySubscriber.this.WakelockPlusApi.dispose();
                }
            }
        }

        final class OnComplete implements Runnable {
            OnComplete() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    DelaySubscriber.this.IsEnabledMessageCompanion.onComplete();
                } finally {
                    DelaySubscriber.this.WakelockPlusApi.dispose();
                }
            }
        }
    }
}
