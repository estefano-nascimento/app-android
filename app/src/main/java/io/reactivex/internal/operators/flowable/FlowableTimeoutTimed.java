package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTimeoutTimed<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final TimeUnit FlutterError;
    final Publisher<? extends T> IsEnabledMessage;

    interface TimeoutSupport {
        void IsEnabledMessage(long j);
    }

    public FlowableTimeoutTimed(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, Publisher<? extends T> publisher) {
        super(flowable);
        this.ColorUtils = j;
        this.FlutterError = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (this.IsEnabledMessage == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(subscriber, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion.createWorker());
            subscriber.onSubscribe(timeoutSubscriber);
            timeoutSubscriber.IsEnabledMessageCompanion(0L);
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(subscriber, this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion.createWorker(), this.IsEnabledMessage);
        subscriber.onSubscribe(timeoutFallbackSubscriber);
        timeoutFallbackSubscriber.FlutterError(0L);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) timeoutFallbackSubscriber);
    }

    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSupport {
        final TimeUnit ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        final long IsEnabledMessage;
        final Scheduler.Worker WakelockPlusApiCompanion;
        final SequentialDisposable IsEnabledMessageCompanion = new SequentialDisposable();
        final AtomicReference<Subscription> ToggleMessageCompanion = new AtomicReference<>();
        final AtomicLong ColorUtils = new AtomicLong();

        TimeoutSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.FlutterError = subscriber;
            this.IsEnabledMessage = j;
            this.ColorUtilsCompanion = timeUnit;
            this.WakelockPlusApiCompanion = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, this.ColorUtils, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    this.IsEnabledMessageCompanion.get().dispose();
                    this.FlutterError.onNext(t);
                    IsEnabledMessageCompanion(j2);
                }
            }
        }

        final void IsEnabledMessageCompanion(long j) {
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion.schedule(new TimeoutTask(j, this), this.IsEnabledMessage, this.ColorUtilsCompanion));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion.dispose();
                this.FlutterError.onError(th);
                this.WakelockPlusApiCompanion.dispose();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion.dispose();
                this.FlutterError.onComplete();
                this.WakelockPlusApiCompanion.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        public final void IsEnabledMessage(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                this.FlutterError.onError(new TimeoutException(ExceptionHelper.ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion)));
                this.WakelockPlusApiCompanion.dispose();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, this.ColorUtils, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            this.WakelockPlusApiCompanion.dispose();
        }
    }

    static final class TimeoutTask implements Runnable {
        final long ColorUtils;
        final TimeoutSupport IsEnabledMessage;

        TimeoutTask(long j, TimeoutSupport timeoutSupport) {
            this.ColorUtils = j;
            this.IsEnabledMessage = timeoutSupport;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessage.IsEnabledMessage(this.ColorUtils);
        }
    }

    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSupport {
        Publisher<? extends T> ColorUtils;
        long ColorUtilsCompanion;
        final AtomicLong FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        final SequentialDisposable IsEnabledMessageCompanion;
        final Scheduler.Worker Messages_gKt;
        final AtomicReference<Subscription> ToggleMessageCompanion;
        final TimeUnit WakelockPlusApi;
        final long WakelockPlusApiCompanion;

        TimeoutFallbackSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker, Publisher<? extends T> publisher) {
            super(true);
            this.IsEnabledMessage = subscriber;
            this.WakelockPlusApiCompanion = j;
            this.WakelockPlusApi = timeUnit;
            this.Messages_gKt = worker;
            this.ColorUtils = publisher;
            this.IsEnabledMessageCompanion = new SequentialDisposable();
            this.ToggleMessageCompanion = new AtomicReference<>();
            this.FlutterError = new AtomicLong();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.ToggleMessageCompanion, subscription)) {
                ColorUtils(subscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = this.FlutterError.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.FlutterError.compareAndSet(j, j2)) {
                    this.IsEnabledMessageCompanion.get().dispose();
                    this.ColorUtilsCompanion++;
                    this.IsEnabledMessage.onNext(t);
                    FlutterError(j2);
                }
            }
        }

        final void FlutterError(long j) {
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.Messages_gKt.schedule(new TimeoutTask(j, this), this.WakelockPlusApiCompanion, this.WakelockPlusApi));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion.dispose();
                this.IsEnabledMessage.onError(th);
                this.Messages_gKt.dispose();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion.dispose();
                this.IsEnabledMessage.onComplete();
                this.Messages_gKt.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        public final void IsEnabledMessage(long j) {
            if (this.FlutterError.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                long j2 = this.ColorUtilsCompanion;
                if (j2 != 0) {
                    ColorUtils(j2);
                }
                Publisher<? extends T> publisher = this.ColorUtils;
                this.ColorUtils = null;
                publisher.subscribe(new FallbackSubscriber(this.IsEnabledMessage, this));
                this.Messages_gKt.dispose();
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.Messages_gKt.dispose();
        }
    }

    static final class FallbackSubscriber<T> implements FlowableSubscriber<T> {
        final Subscriber<? super T> ColorUtils;
        final SubscriptionArbiter ColorUtilsCompanion;

        FallbackSubscriber(Subscriber<? super T> subscriber, SubscriptionArbiter subscriptionArbiter) {
            this.ColorUtils = subscriber;
            this.ColorUtilsCompanion = subscriptionArbiter;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.ColorUtilsCompanion.ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtils.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }
    }
}
