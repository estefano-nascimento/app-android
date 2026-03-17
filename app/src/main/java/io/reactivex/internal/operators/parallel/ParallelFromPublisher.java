package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelFromPublisher<T> extends ParallelFlowable<T> {
    final int ColorUtilsCompanion;
    final int IsEnabledMessage;
    final Publisher<? extends T> IsEnabledMessageCompanion;

    public ParallelFromPublisher(Publisher<? extends T> publisher, int i, int i2) {
        this.IsEnabledMessageCompanion = publisher;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super T>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            this.IsEnabledMessageCompanion.subscribe(new ParallelDispatcher(subscriberArr, this.IsEnabledMessage));
        }
    }

    static final class ParallelDispatcher<T> extends AtomicInteger implements FlowableSubscriber<T> {
        Subscription ArtificialStackFrames;
        volatile boolean ColorUtils;
        final long[] ColorUtilsCompanion;
        volatile boolean FlutterError;
        Throwable IsEnabledMessage;
        int IsEnabledMessageCompanion;
        final int Messages_gKt;
        int ToggleMessage;
        final AtomicLongArray ToggleMessageCompanion;
        SimpleQueue<T> WakelockPlusApi;
        int WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        final AtomicInteger WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicInteger();
        final Subscriber<? super T>[] WakelockPlusApiCompanionExternalSyntheticLambda1;

        ParallelDispatcher(Subscriber<? super T>[] subscriberArr, int i) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = subscriberArr;
            this.Messages_gKt = i;
            this.WakelockPlusApiCompanion = i - (i >> 2);
            int length = subscriberArr.length;
            int i2 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i2 + 1);
            this.ToggleMessageCompanion = atomicLongArray;
            atomicLongArray.lazySet(i2, length);
            this.ColorUtilsCompanion = new long[length];
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ArtificialStackFrames, subscription)) {
                this.ArtificialStackFrames = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApiCodec = iColorUtilsCompanion;
                        this.WakelockPlusApi = queueSubscription;
                        this.ColorUtils = true;
                        ColorUtils();
                        ColorUtilsCompanion();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApiCodec = iColorUtilsCompanion;
                        this.WakelockPlusApi = queueSubscription;
                        ColorUtils();
                        subscription.request(this.Messages_gKt);
                        return;
                    }
                }
                this.WakelockPlusApi = new SpscArrayQueue(this.Messages_gKt);
                ColorUtils();
                subscription.request(this.Messages_gKt);
            }
        }

        private void ColorUtils() {
            Subscriber<? super T>[] subscriberArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int length = subscriberArr.length;
            int i = 0;
            while (i < length && !this.FlutterError) {
                int i2 = i + 1;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.lazySet(i2);
                subscriberArr[i].onSubscribe(new RailSubscription(i, length));
                i = i2;
            }
        }

        final class RailSubscription implements Subscription {
            final int ColorUtilsCompanion;
            final int IsEnabledMessageCompanion;

            RailSubscription(int i, int i2) {
                this.IsEnabledMessageCompanion = i;
                this.ColorUtilsCompanion = i2;
            }

            @Override // org.reactivestreams.Subscription
            public final void request(long j) {
                long j2;
                if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                    AtomicLongArray atomicLongArray = ParallelDispatcher.this.ToggleMessageCompanion;
                    do {
                        j2 = atomicLongArray.get(this.IsEnabledMessageCompanion);
                        if (j2 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.IsEnabledMessageCompanion, j2, BackpressureHelper.ColorUtils(j2, j)));
                    if (ParallelDispatcher.this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() == this.ColorUtilsCompanion) {
                        ParallelDispatcher.this.ColorUtilsCompanion();
                    }
                }
            }

            @Override // org.reactivestreams.Subscription
            public final void cancel() {
                if (ParallelDispatcher.this.ToggleMessageCompanion.compareAndSet(this.IsEnabledMessageCompanion + this.ColorUtilsCompanion, 0L, 1L)) {
                    ParallelDispatcher parallelDispatcher = ParallelDispatcher.this;
                    int i = this.ColorUtilsCompanion;
                    if (parallelDispatcher.ToggleMessageCompanion.decrementAndGet(i + i) == 0) {
                        parallelDispatcher.FlutterError = true;
                        parallelDispatcher.ArtificialStackFrames.cancel();
                        if (parallelDispatcher.getAndIncrement() == 0) {
                            parallelDispatcher.WakelockPlusApi.clear();
                        }
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApiCodec == 0 && !this.WakelockPlusApi.offer(t)) {
                this.ArtificialStackFrames.cancel();
                onError(new MissingBackpressureException("Queue is full?"));
            } else {
                ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage = th;
            this.ColorUtils = true;
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils = true;
            ColorUtilsCompanion();
        }

        /* JADX WARN: Removed duplicated region for block: B:223:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x014d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void ColorUtilsCompanion() {
            /*
                Method dump skipped, instruction units count: 344
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelFromPublisher.ParallelDispatcher.ColorUtilsCompanion():void");
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
