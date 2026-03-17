package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableTakeLastTimed<T> extends AbstractFlowableWithUpstream<T, T> {
    final Scheduler ColorUtils;
    final int ColorUtilsCompanion;
    final boolean FlutterError;
    final long IsEnabledMessage;
    final TimeUnit ToggleMessageCompanion;
    final long WakelockPlusApiCompanion;

    public FlowableTakeLastTimed(Flowable<T> flowable, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
        super(flowable);
        this.IsEnabledMessage = j;
        this.WakelockPlusApiCompanion = j2;
        this.ToggleMessageCompanion = timeUnit;
        this.ColorUtils = scheduler;
        this.ColorUtilsCompanion = i;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new TakeLastTimedSubscriber(subscriber, this.IsEnabledMessage, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError));
    }

    static final class TakeLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        Subscription ArtificialStackFrames;
        volatile boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        final boolean IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        final Scheduler Messages_gKt;
        final SpscLinkedArrayQueue<Object> ToggleMessage;
        final AtomicLong ToggleMessageCompanion = new AtomicLong();
        Throwable WakelockPlusApi;
        final TimeUnit WakelockPlusApiCodec;
        final long WakelockPlusApiCompanion;

        TakeLastTimedSubscriber(Subscriber<? super T> subscriber, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.FlutterError = subscriber;
            this.IsEnabledMessageCompanion = j;
            this.WakelockPlusApiCompanion = j2;
            this.WakelockPlusApiCodec = timeUnit;
            this.Messages_gKt = scheduler;
            this.ToggleMessage = new SpscLinkedArrayQueue<>(i);
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ArtificialStackFrames, subscription)) {
                this.ArtificialStackFrames = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ToggleMessage;
            long jNow = this.Messages_gKt.now(this.WakelockPlusApiCodec);
            spscLinkedArrayQueue.IsEnabledMessage(Long.valueOf(jNow), t);
            IsEnabledMessageCompanion(jNow, spscLinkedArrayQueue);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                IsEnabledMessageCompanion(this.Messages_gKt.now(this.WakelockPlusApiCodec), this.ToggleMessage);
            }
            this.WakelockPlusApi = th;
            this.ColorUtilsCompanion = true;
            FlutterError();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            IsEnabledMessageCompanion(this.Messages_gKt.now(this.WakelockPlusApiCodec), this.ToggleMessage);
            this.ColorUtilsCompanion = true;
            FlutterError();
        }

        private void IsEnabledMessageCompanion(long j, SpscLinkedArrayQueue<Object> spscLinkedArrayQueue) {
            long j2 = this.WakelockPlusApiCompanion;
            long j3 = this.IsEnabledMessageCompanion;
            boolean z = j3 == Long.MAX_VALUE;
            while (!spscLinkedArrayQueue.isEmpty()) {
                if (((Long) spscLinkedArrayQueue.IsEnabledMessageCompanion()).longValue() >= j - j2 && (z || (spscLinkedArrayQueue.ColorUtilsCompanion() >> 1) <= j3)) {
                    return;
                }
                spscLinkedArrayQueue.poll();
                spscLinkedArrayQueue.poll();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, j);
                FlutterError();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.ArtificialStackFrames.cancel();
            if (getAndIncrement() == 0) {
                this.ToggleMessage.clear();
            }
        }

        private void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = this.FlutterError;
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ToggleMessage;
            boolean z = this.IsEnabledMessage;
            int iAddAndGet = 1;
            do {
                if (this.ColorUtilsCompanion) {
                    if (IsEnabledMessageCompanion(spscLinkedArrayQueue.isEmpty(), subscriber, z)) {
                        return;
                    }
                    long j = this.ToggleMessageCompanion.get();
                    long j2 = 0;
                    while (true) {
                        if (IsEnabledMessageCompanion(spscLinkedArrayQueue.IsEnabledMessageCompanion() == null, subscriber, z)) {
                            return;
                        }
                        if (j != j2) {
                            spscLinkedArrayQueue.poll();
                            subscriber.onNext(spscLinkedArrayQueue.poll());
                            j2++;
                        } else if (j2 != 0) {
                            BackpressureHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, j2);
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        private boolean IsEnabledMessageCompanion(boolean z, Subscriber<? super T> subscriber, boolean z2) {
            if (this.ColorUtils) {
                this.ToggleMessage.clear();
                return true;
            }
            if (z2) {
                if (!z) {
                    return false;
                }
                Throwable th = this.WakelockPlusApi;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.WakelockPlusApi;
            if (th2 != null) {
                this.ToggleMessage.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }
    }
}
