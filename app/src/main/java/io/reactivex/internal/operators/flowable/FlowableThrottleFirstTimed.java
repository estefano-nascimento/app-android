package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableThrottleFirstTimed<T> extends AbstractFlowableWithUpstream<T, T> {
    final Scheduler ColorUtils;
    final long FlutterError;
    final TimeUnit IsEnabledMessage;

    public FlowableThrottleFirstTimed(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(flowable);
        this.FlutterError = j;
        this.IsEnabledMessage = timeUnit;
        this.ColorUtils = scheduler;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DebounceTimedSubscriber(new SerializedSubscriber(subscriber), this.FlutterError, this.IsEnabledMessage, this.ColorUtils.createWorker()));
    }

    static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, Runnable {
        volatile boolean ColorUtils;
        boolean ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        final long IsEnabledMessage;
        final SequentialDisposable IsEnabledMessageCompanion = new SequentialDisposable();
        final Scheduler.Worker Messages_gKt;
        final TimeUnit ToggleMessage;
        Subscription WakelockPlusApiCompanion;

        DebounceTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.FlutterError = subscriber;
            this.IsEnabledMessage = j;
            this.ToggleMessage = timeUnit;
            this.Messages_gKt = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanion, subscription)) {
                this.WakelockPlusApiCompanion = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion || this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            if (get() != 0) {
                this.FlutterError.onNext(t);
                BackpressureHelper.IsEnabledMessageCompanion(this, 1L);
                Disposable disposable = this.IsEnabledMessageCompanion.get();
                if (disposable != null) {
                    disposable.dispose();
                }
                DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.Messages_gKt.schedule(this, this.IsEnabledMessage, this.ToggleMessage));
                return;
            }
            this.ColorUtilsCompanion = true;
            cancel();
            this.FlutterError.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtilsCompanion = true;
            this.FlutterError.onError(th);
            this.Messages_gKt.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.FlutterError.onComplete();
            this.Messages_gKt.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApiCompanion.cancel();
            this.Messages_gKt.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils = false;
        }
    }
}
