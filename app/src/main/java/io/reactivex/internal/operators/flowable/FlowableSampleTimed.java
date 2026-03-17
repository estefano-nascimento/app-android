package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSampleTimed<T> extends AbstractFlowableWithUpstream<T, T> {
    final Scheduler ColorUtils;
    final boolean ColorUtilsCompanion;
    final TimeUnit FlutterError;
    final long IsEnabledMessage;

    public FlowableSampleTimed(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(flowable);
        this.IsEnabledMessage = j;
        this.FlutterError = timeUnit;
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SampleTimedEmitLast(serializedSubscriber, this.IsEnabledMessage, this.FlutterError, this.ColorUtils));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SampleTimedNoLast(serializedSubscriber, this.IsEnabledMessage, this.FlutterError, this.ColorUtils));
        }
    }

    static abstract class SampleTimedSubscriber<T> extends AtomicReference<T> implements FlowableSubscriber<T>, Subscription, Runnable {
        final Subscriber<? super T> ColorUtilsCompanion;
        final long IsEnabledMessage;
        final Scheduler IsEnabledMessageCompanion;
        final TimeUnit ToggleMessage;
        Subscription WakelockPlusApi;
        final AtomicLong ColorUtils = new AtomicLong();
        final SequentialDisposable WakelockPlusApiCompanion = new SequentialDisposable();

        abstract void ColorUtilsCompanion();

        SampleTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.ColorUtilsCompanion = subscriber;
            this.IsEnabledMessage = j;
            this.ToggleMessage = timeUnit;
            this.IsEnabledMessageCompanion = scheduler;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApi, subscription)) {
                this.WakelockPlusApi = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                SequentialDisposable sequentialDisposable = this.WakelockPlusApiCompanion;
                Scheduler scheduler = this.IsEnabledMessageCompanion;
                long j = this.IsEnabledMessage;
                DisposableHelper.ColorUtilsCompanion(sequentialDisposable, scheduler.schedulePeriodicallyDirect(this, j, j, this.ToggleMessage));
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            lazySet(t);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ColorUtils, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
            this.WakelockPlusApi.cancel();
        }

        final void ColorUtils() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                if (this.ColorUtils.get() != 0) {
                    this.ColorUtilsCompanion.onNext(andSet);
                    BackpressureHelper.IsEnabledMessageCompanion(this.ColorUtils, 1L);
                } else {
                    cancel();
                    this.ColorUtilsCompanion.onError(new MissingBackpressureException("Couldn't emit value due to lack of requests!"));
                }
            }
        }
    }

    static final class SampleTimedNoLast<T> extends SampleTimedSubscriber<T> {
        SampleTimedNoLast(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, j, timeUnit, scheduler);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        final void ColorUtilsCompanion() {
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // java.lang.Runnable
        public final void run() {
            ColorUtils();
        }
    }

    static final class SampleTimedEmitLast<T> extends SampleTimedSubscriber<T> {
        final AtomicInteger FlutterError;

        SampleTimedEmitLast(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, j, timeUnit, scheduler);
            this.FlutterError = new AtomicInteger(1);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSampleTimed.SampleTimedSubscriber
        final void ColorUtilsCompanion() {
            ColorUtils();
            if (this.FlutterError.decrementAndGet() == 0) {
                this.ColorUtilsCompanion.onComplete();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.FlutterError.incrementAndGet() == 2) {
                ColorUtils();
                if (this.FlutterError.decrementAndGet() == 0) {
                    this.ColorUtilsCompanion.onComplete();
                }
            }
        }
    }
}
