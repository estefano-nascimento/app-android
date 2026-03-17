package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableThrottleLatest<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;
    final TimeUnit ColorUtilsCompanion;
    final Scheduler FlutterError;
    final boolean IsEnabledMessage;

    public FlowableThrottleLatest(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        super(flowable);
        this.ColorUtils = j;
        this.ColorUtilsCompanion = timeUnit;
        this.FlutterError = scheduler;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ThrottleLatestSubscriber(subscriber, this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError.createWorker(), this.IsEnabledMessage));
    }

    static final class ThrottleLatestSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        Subscription ArtificialStackFrames;
        volatile boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        long FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;
        volatile boolean ToggleMessageCompanion;
        final long WakelockPlusApi;
        boolean WakelockPlusApiCodec;
        Throwable WakelockPlusApiCompanion;
        final TimeUnit WakelockPlusApiCompanionExternalSyntheticLambda0;
        final Scheduler.Worker WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicReference<T> ToggleMessage = new AtomicReference<>();
        final AtomicLong Messages_gKt = new AtomicLong();

        ThrottleLatestSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker, boolean z) {
            this.IsEnabledMessage = subscriber;
            this.WakelockPlusApi = j;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timeUnit;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = worker;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ArtificialStackFrames, subscription)) {
                this.ArtificialStackFrames = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ToggleMessage.set(t);
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.WakelockPlusApiCompanion = th;
            this.ColorUtilsCompanion = true;
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion = true;
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.Messages_gKt, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils = true;
            this.ArtificialStackFrames.cancel();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            if (getAndIncrement() == 0) {
                this.ToggleMessage.lazySet(null);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ToggleMessageCompanion = true;
            ColorUtils();
        }

        private void ColorUtils() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.ToggleMessage;
            AtomicLong atomicLong = this.Messages_gKt;
            Subscriber<? super T> subscriber = this.IsEnabledMessage;
            int iAddAndGet = 1;
            while (!this.ColorUtils) {
                boolean z = this.ColorUtilsCompanion;
                if (z && this.WakelockPlusApiCompanion != null) {
                    atomicReference.lazySet(null);
                    subscriber.onError(this.WakelockPlusApiCompanion);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                    return;
                }
                boolean z2 = atomicReference.get() == null;
                if (z) {
                    if (!z2 && this.IsEnabledMessageCompanion) {
                        T andSet = atomicReference.getAndSet(null);
                        long j = this.FlutterError;
                        if (j != atomicLong.get()) {
                            this.FlutterError = j + 1;
                            subscriber.onNext(andSet);
                            subscriber.onComplete();
                        } else {
                            subscriber.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                        }
                    } else {
                        atomicReference.lazySet(null);
                        subscriber.onComplete();
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                    return;
                }
                if (z2) {
                    if (this.ToggleMessageCompanion) {
                        this.WakelockPlusApiCodec = false;
                        this.ToggleMessageCompanion = false;
                    }
                } else if (!this.WakelockPlusApiCodec || this.ToggleMessageCompanion) {
                    T andSet2 = atomicReference.getAndSet(null);
                    long j2 = this.FlutterError;
                    if (j2 != atomicLong.get()) {
                        subscriber.onNext(andSet2);
                        this.FlutterError = j2 + 1;
                        this.ToggleMessageCompanion = false;
                        this.WakelockPlusApiCodec = true;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.schedule(this, this.WakelockPlusApi, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    } else {
                        this.ArtificialStackFrames.cancel();
                        subscriber.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                        return;
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }
    }
}
