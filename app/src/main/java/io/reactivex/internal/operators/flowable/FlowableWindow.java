package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableWindow<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final long ColorUtils;
    final long FlutterError;
    final int IsEnabledMessage;

    public FlowableWindow(Flowable<T> flowable, long j, long j2, int i) {
        super(flowable);
        this.FlutterError = j;
        this.ColorUtils = j2;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Flowable<T>> subscriber) {
        long j = this.ColorUtils;
        long j2 = this.FlutterError;
        if (j == j2) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowExactSubscriber(subscriber, this.FlutterError, this.IsEnabledMessage));
        } else if (j > j2) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowSkipSubscriber(subscriber, this.FlutterError, this.ColorUtils, this.IsEnabledMessage));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowOverlapSubscriber(subscriber, this.FlutterError, this.ColorUtils, this.IsEnabledMessage));
        }
    }

    static final class WindowExactSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        final AtomicBoolean ColorUtils;
        final int ColorUtilsCompanion;
        long FlutterError;
        final long IsEnabledMessage;
        final Subscriber<? super Flowable<T>> IsEnabledMessageCompanion;
        Subscription ToggleMessage;
        UnicastProcessor<T> WakelockPlusApiCompanion;

        WindowExactSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, int i) {
            super(1);
            this.IsEnabledMessageCompanion = subscriber;
            this.IsEnabledMessage = j;
            this.ColorUtils = new AtomicBoolean();
            this.ColorUtilsCompanion = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription)) {
                this.ToggleMessage = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = this.FlutterError;
            UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = this.WakelockPlusApiCompanion;
            if (j == 0) {
                getAndIncrement();
                unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this);
                this.WakelockPlusApiCompanion = unicastProcessorIsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion.onNext(unicastProcessorIsEnabledMessageCompanion);
            }
            long j2 = j + 1;
            unicastProcessorIsEnabledMessageCompanion.onNext(t);
            if (j2 != this.IsEnabledMessage) {
                this.FlutterError = j2;
                return;
            }
            this.FlutterError = 0L;
            this.WakelockPlusApiCompanion = null;
            unicastProcessorIsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            UnicastProcessor<T> unicastProcessor = this.WakelockPlusApiCompanion;
            if (unicastProcessor != null) {
                this.WakelockPlusApiCompanion = null;
                unicastProcessor.onError(th);
            }
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.WakelockPlusApiCompanion;
            if (unicastProcessor != null) {
                this.WakelockPlusApiCompanion = null;
                unicastProcessor.onComplete();
            }
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                this.ToggleMessage.request(BackpressureHelper.FlutterError(this.IsEnabledMessage, j));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtils.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (decrementAndGet() == 0) {
                this.ToggleMessage.cancel();
            }
        }
    }

    static final class WindowSkipSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        long ColorUtils;
        final AtomicBoolean ColorUtilsCompanion;
        final int FlutterError;
        final AtomicBoolean IsEnabledMessage;
        final Subscriber<? super Flowable<T>> IsEnabledMessageCompanion;
        UnicastProcessor<T> Messages_gKt;
        final long ToggleMessage;
        Subscription WakelockPlusApi;
        final long WakelockPlusApiCompanion;

        WindowSkipSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, int i) {
            super(1);
            this.IsEnabledMessageCompanion = subscriber;
            this.WakelockPlusApiCompanion = j;
            this.ToggleMessage = j2;
            this.IsEnabledMessage = new AtomicBoolean();
            this.ColorUtilsCompanion = new AtomicBoolean();
            this.FlutterError = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApi, subscription)) {
                this.WakelockPlusApi = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = this.ColorUtils;
            UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = this.Messages_gKt;
            if (j == 0) {
                getAndIncrement();
                unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.FlutterError, this);
                this.Messages_gKt = unicastProcessorIsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion.onNext(unicastProcessorIsEnabledMessageCompanion);
            }
            long j2 = j + 1;
            if (unicastProcessorIsEnabledMessageCompanion != null) {
                unicastProcessorIsEnabledMessageCompanion.onNext(t);
            }
            if (j2 == this.WakelockPlusApiCompanion) {
                this.Messages_gKt = null;
                unicastProcessorIsEnabledMessageCompanion.onComplete();
            }
            if (j2 == this.ToggleMessage) {
                this.ColorUtils = 0L;
            } else {
                this.ColorUtils = j2;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            UnicastProcessor<T> unicastProcessor = this.Messages_gKt;
            if (unicastProcessor != null) {
                this.Messages_gKt = null;
                unicastProcessor.onError(th);
            }
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            UnicastProcessor<T> unicastProcessor = this.Messages_gKt;
            if (unicastProcessor != null) {
                this.Messages_gKt = null;
                unicastProcessor.onComplete();
            }
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                if (!this.ColorUtilsCompanion.get() && this.ColorUtilsCompanion.compareAndSet(false, true)) {
                    this.WakelockPlusApi.request(BackpressureHelper.ColorUtils(BackpressureHelper.FlutterError(this.WakelockPlusApiCompanion, j), BackpressureHelper.FlutterError(this.ToggleMessage - this.WakelockPlusApiCompanion, j - 1)));
                } else {
                    this.WakelockPlusApi.request(BackpressureHelper.FlutterError(this.ToggleMessage, j));
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (decrementAndGet() == 0) {
                this.WakelockPlusApi.cancel();
            }
        }
    }

    static final class WindowOverlapSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        final AtomicLong ArtificialStackFrames;
        final int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super Flowable<T>> FlutterError;
        Throwable IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final SpscLinkedArrayQueue<UnicastProcessor<T>> Messages_gKt;
        long ToggleMessage;
        final AtomicBoolean ToggleMessageCompanion;
        final AtomicBoolean WakelockPlusApi;
        final ArrayDeque<UnicastProcessor<T>> WakelockPlusApiCodec;
        long WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda0;
        final long WakelockPlusApiCompanionExternalSyntheticLambda1;
        final long WakelockPlusApiCompanioncodec2;
        final AtomicInteger _BOUNDARY;

        WindowOverlapSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, int i) {
            super(1);
            this.FlutterError = subscriber;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
            this.WakelockPlusApiCompanioncodec2 = j2;
            this.Messages_gKt = new SpscLinkedArrayQueue<>(i);
            this.WakelockPlusApiCodec = new ArrayDeque<>();
            this.ToggleMessageCompanion = new AtomicBoolean();
            this.WakelockPlusApi = new AtomicBoolean();
            this.ArtificialStackFrames = new AtomicLong();
            this._BOUNDARY = new AtomicInteger();
            this.ColorUtils = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = subscription;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            long j = this.ToggleMessage;
            if (j == 0 && !this.ColorUtilsCompanion) {
                getAndIncrement();
                UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.ColorUtils, this);
                this.WakelockPlusApiCodec.offer(unicastProcessorIsEnabledMessageCompanion);
                this.Messages_gKt.offer(unicastProcessorIsEnabledMessageCompanion);
                ColorUtilsCompanion();
            }
            long j2 = j + 1;
            Iterator<UnicastProcessor<T>> it = this.WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            long j3 = this.WakelockPlusApiCompanion + 1;
            if (j3 == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                this.WakelockPlusApiCompanion = j3 - this.WakelockPlusApiCompanioncodec2;
                UnicastProcessor<T> unicastProcessorPoll = this.WakelockPlusApiCodec.poll();
                if (unicastProcessorPoll != null) {
                    unicastProcessorPoll.onComplete();
                }
            } else {
                this.WakelockPlusApiCompanion = j3;
            }
            if (j2 == this.WakelockPlusApiCompanioncodec2) {
                this.ToggleMessage = 0L;
            } else {
                this.ToggleMessage = j2;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            Iterator<UnicastProcessor<T>> it = this.WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.WakelockPlusApiCodec.clear();
            this.IsEnabledMessage = th;
            this.IsEnabledMessageCompanion = true;
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            Iterator<UnicastProcessor<T>> it = this.WakelockPlusApiCodec.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.WakelockPlusApiCodec.clear();
            this.IsEnabledMessageCompanion = true;
            ColorUtilsCompanion();
        }

        private void ColorUtilsCompanion() {
            if (this._BOUNDARY.getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super Flowable<T>> subscriber = this.FlutterError;
            SpscLinkedArrayQueue<UnicastProcessor<T>> spscLinkedArrayQueue = this.Messages_gKt;
            int iAddAndGet = 1;
            do {
                long j = this.ArtificialStackFrames.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.IsEnabledMessageCompanion;
                    UnicastProcessor<T> unicastProcessorPoll = spscLinkedArrayQueue.poll();
                    boolean z2 = unicastProcessorPoll == null;
                    if (!IsEnabledMessageCompanion(z, z2, subscriber, spscLinkedArrayQueue)) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(unicastProcessorPoll);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (j2 == j && IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, spscLinkedArrayQueue.isEmpty(), subscriber, spscLinkedArrayQueue)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.ArtificialStackFrames.addAndGet(-j2);
                }
                iAddAndGet = this._BOUNDARY.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        private boolean IsEnabledMessageCompanion(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            if (this.ColorUtilsCompanion) {
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th = this.IsEnabledMessage;
            if (th != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ArtificialStackFrames, j);
                if (!this.WakelockPlusApi.get() && this.WakelockPlusApi.compareAndSet(false, true)) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.request(BackpressureHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, BackpressureHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, j - 1)));
                } else {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.request(BackpressureHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, j));
                }
                ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion = true;
            if (this.ToggleMessageCompanion.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (decrementAndGet() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
            }
        }
    }
}
