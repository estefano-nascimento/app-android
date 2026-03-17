package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableWindowBoundary<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final Publisher<B> ColorUtilsCompanion;
    final int IsEnabledMessage;

    public FlowableWindowBoundary(Flowable<T> flowable, Publisher<B> publisher, int i) {
        super(flowable);
        this.ColorUtilsCompanion = publisher;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Flowable<T>> subscriber) {
        WindowBoundaryMainSubscriber windowBoundaryMainSubscriber = new WindowBoundaryMainSubscriber(subscriber, this.IsEnabledMessage);
        subscriber.onSubscribe(windowBoundaryMainSubscriber);
        windowBoundaryMainSubscriber.WakelockPlusApiCompanion.offer(WindowBoundaryMainSubscriber.ColorUtilsCompanion);
        windowBoundaryMainSubscriber.ColorUtils();
        this.ColorUtilsCompanion.subscribe(windowBoundaryMainSubscriber.FlutterError);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) windowBoundaryMainSubscriber);
    }

    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        static final Object ColorUtilsCompanion = new Object();
        final int ColorUtils;
        volatile boolean IsEnabledMessage;
        final Subscriber<? super Flowable<T>> IsEnabledMessageCompanion;
        long ToggleMessage;
        UnicastProcessor<T> WakelockPlusApiCompanionExternalSyntheticLambda1;
        final WindowBoundaryInnerSubscriber<T, B> FlutterError = new WindowBoundaryInnerSubscriber<>(this);
        final AtomicReference<Subscription> WakelockPlusApiCodec = new AtomicReference<>();
        final AtomicInteger WakelockPlusApiCompanioncodec2 = new AtomicInteger(1);
        final MpscLinkedQueue<Object> WakelockPlusApiCompanion = new MpscLinkedQueue<>();
        final AtomicThrowable Messages_gKt = new AtomicThrowable();
        final AtomicBoolean WakelockPlusApi = new AtomicBoolean();
        final AtomicLong ToggleMessageCompanion = new AtomicLong();

        WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, int i) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ColorUtils = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this.WakelockPlusApiCodec, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.WakelockPlusApiCompanion.offer(t);
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.dispose();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                this.IsEnabledMessage = true;
                ColorUtils();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.dispose();
            this.IsEnabledMessage = true;
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.WakelockPlusApi.compareAndSet(false, true)) {
                this.FlutterError.dispose();
                if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                    SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, j);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
            }
        }

        final void ColorUtils() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super Flowable<T>> subscriber = this.IsEnabledMessageCompanion;
            MpscLinkedQueue<Object> mpscLinkedQueue = this.WakelockPlusApiCompanion;
            AtomicThrowable atomicThrowable = this.Messages_gKt;
            long j = this.ToggleMessage;
            int iAddAndGet = 1;
            while (this.WakelockPlusApiCompanioncodec2.get() != 0) {
                UnicastProcessor<T> unicastProcessor = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                boolean z = this.IsEnabledMessage;
                if (z && atomicThrowable.get() != null) {
                    mpscLinkedQueue.clear();
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (unicastProcessor != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        unicastProcessor.onError(thColorUtils);
                    }
                    subscriber.onError(thColorUtils);
                    return;
                }
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    Throwable thColorUtils2 = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (thColorUtils2 == null) {
                        if (unicastProcessor != null) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                            unicastProcessor.onComplete();
                        }
                        subscriber.onComplete();
                        return;
                    }
                    if (unicastProcessor != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        unicastProcessor.onError(thColorUtils2);
                    }
                    subscriber.onError(thColorUtils2);
                    return;
                }
                if (z2) {
                    this.ToggleMessage = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != ColorUtilsCompanion) {
                    unicastProcessor.onNext((T) objPoll);
                } else {
                    if (unicastProcessor != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        unicastProcessor.onComplete();
                    }
                    if (!this.WakelockPlusApi.get()) {
                        UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.ColorUtils, this);
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = unicastProcessorIsEnabledMessageCompanion;
                        this.WakelockPlusApiCompanioncodec2.getAndIncrement();
                        if (j != this.ToggleMessageCompanion.get()) {
                            j++;
                            subscriber.onNext(unicastProcessorIsEnabledMessageCompanion);
                        } else {
                            SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
                            this.FlutterError.dispose();
                            ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                            this.IsEnabledMessage = true;
                        }
                    }
                }
            }
            mpscLinkedQueue.clear();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
        }
    }

    static final class WindowBoundaryInnerSubscriber<T, B> extends DisposableSubscriber<B> {
        boolean ColorUtilsCompanion;
        final WindowBoundaryMainSubscriber<T, B> IsEnabledMessage;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.IsEnabledMessage = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(B b) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber = this.IsEnabledMessage;
            windowBoundaryMainSubscriber.WakelockPlusApiCompanion.offer(WindowBoundaryMainSubscriber.ColorUtilsCompanion);
            windowBoundaryMainSubscriber.ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtilsCompanion = true;
            WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber = this.IsEnabledMessage;
            SubscriptionHelper.IsEnabledMessage(windowBoundaryMainSubscriber.WakelockPlusApiCodec);
            if (ExceptionHelper.IsEnabledMessageCompanion(windowBoundaryMainSubscriber.Messages_gKt, th)) {
                windowBoundaryMainSubscriber.IsEnabledMessage = true;
                windowBoundaryMainSubscriber.ColorUtils();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber = this.IsEnabledMessage;
            SubscriptionHelper.IsEnabledMessage(windowBoundaryMainSubscriber.WakelockPlusApiCodec);
            windowBoundaryMainSubscriber.IsEnabledMessage = true;
            windowBoundaryMainSubscriber.ColorUtils();
        }
    }
}
