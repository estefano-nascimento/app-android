package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableWindowBoundarySupplier<T, B> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final int ColorUtils;
    final Callable<? extends Publisher<B>> FlutterError;

    public FlowableWindowBoundarySupplier(Flowable<T> flowable, Callable<? extends Publisher<B>> callable, int i) {
        super(flowable);
        this.FlutterError = callable;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Flowable<T>> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowBoundaryMainSubscriber(subscriber, this.ColorUtils, this.FlutterError));
    }

    static final class WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        final int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super Flowable<T>> Messages_gKt;
        long ToggleMessageCompanion;
        Subscription WakelockPlusApiCodec;
        final Callable<? extends Publisher<B>> WakelockPlusApiCompanion;
        UnicastProcessor<T> WakelockPlusApiCompanionExternalSyntheticLambda1;
        static final WindowBoundaryInnerSubscriber<Object, Object> IsEnabledMessageCompanion = new WindowBoundaryInnerSubscriber<>(null);
        static final Object FlutterError = new Object();
        final AtomicReference<WindowBoundaryInnerSubscriber<T, B>> IsEnabledMessage = new AtomicReference<>();
        final AtomicInteger WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicInteger(1);
        final MpscLinkedQueue<Object> ToggleMessage = new MpscLinkedQueue<>();
        final AtomicThrowable WakelockPlusApi = new AtomicThrowable();
        final AtomicBoolean WakelockPlusApiCompanioncodec2 = new AtomicBoolean();
        final AtomicLong ArtificialStackFrames = new AtomicLong();

        WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, int i, Callable<? extends Publisher<B>> callable) {
            this.Messages_gKt = subscriber;
            this.ColorUtils = i;
            this.WakelockPlusApiCompanion = callable;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCodec, subscription)) {
                this.WakelockPlusApiCodec = subscription;
                this.Messages_gKt.onSubscribe(this);
                this.ToggleMessage.offer(FlutterError);
                ColorUtils();
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ToggleMessage.offer(t);
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            ColorUtilsCompanion();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, th)) {
                this.ColorUtilsCompanion = true;
                ColorUtils();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            ColorUtilsCompanion();
            this.ColorUtilsCompanion = true;
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.WakelockPlusApiCompanioncodec2.compareAndSet(false, true)) {
                ColorUtilsCompanion();
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.decrementAndGet() == 0) {
                    this.WakelockPlusApiCodec.cancel();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.ArtificialStackFrames, j);
        }

        private void ColorUtilsCompanion() {
            AtomicReference<WindowBoundaryInnerSubscriber<T, B>> atomicReference = this.IsEnabledMessage;
            WindowBoundaryInnerSubscriber<Object, Object> windowBoundaryInnerSubscriber = IsEnabledMessageCompanion;
            WindowBoundaryInnerSubscriber<T, B> andSet = atomicReference.getAndSet((WindowBoundaryInnerSubscriber<T, B>) windowBoundaryInnerSubscriber);
            if (andSet == null || andSet == windowBoundaryInnerSubscriber) {
                return;
            }
            andSet.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.decrementAndGet() == 0) {
                this.WakelockPlusApiCodec.cancel();
            }
        }

        final void ColorUtils() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super Flowable<T>> subscriber = this.Messages_gKt;
            MpscLinkedQueue<Object> mpscLinkedQueue = this.ToggleMessage;
            AtomicThrowable atomicThrowable = this.WakelockPlusApi;
            long j = this.ToggleMessageCompanion;
            int iAddAndGet = 1;
            while (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() != 0) {
                UnicastProcessor<T> unicastProcessor = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                boolean z = this.ColorUtilsCompanion;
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
                    this.ToggleMessageCompanion = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (objPoll != FlutterError) {
                    unicastProcessor.onNext((T) objPoll);
                } else {
                    if (unicastProcessor != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        unicastProcessor.onComplete();
                    }
                    if (!this.WakelockPlusApiCompanioncodec2.get()) {
                        if (j != this.ArtificialStackFrames.get()) {
                            UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.ColorUtils, this);
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = unicastProcessorIsEnabledMessageCompanion;
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.getAndIncrement();
                            try {
                                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.call(), "The other Callable returned a null Publisher");
                                WindowBoundaryInnerSubscriber windowBoundaryInnerSubscriber = new WindowBoundaryInnerSubscriber(this);
                                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, null, windowBoundaryInnerSubscriber)) {
                                    publisher.subscribe(windowBoundaryInnerSubscriber);
                                    j++;
                                    subscriber.onNext(unicastProcessorIsEnabledMessageCompanion);
                                }
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th);
                                this.ColorUtilsCompanion = true;
                            }
                        } else {
                            this.WakelockPlusApiCodec.cancel();
                            ColorUtilsCompanion();
                            ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                            this.ColorUtilsCompanion = true;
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
        final WindowBoundaryMainSubscriber<T, B> IsEnabledMessageCompanion;

        WindowBoundaryInnerSubscriber(WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber) {
            this.IsEnabledMessageCompanion = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(B b) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            dispose();
            WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber = this.IsEnabledMessageCompanion;
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(windowBoundaryMainSubscriber.IsEnabledMessage, this, null);
            windowBoundaryMainSubscriber.ToggleMessage.offer(WindowBoundaryMainSubscriber.FlutterError);
            windowBoundaryMainSubscriber.ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtilsCompanion = true;
            WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber = this.IsEnabledMessageCompanion;
            windowBoundaryMainSubscriber.WakelockPlusApiCodec.cancel();
            if (ExceptionHelper.IsEnabledMessageCompanion(windowBoundaryMainSubscriber.WakelockPlusApi, th)) {
                windowBoundaryMainSubscriber.ColorUtilsCompanion = true;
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
            WindowBoundaryMainSubscriber<T, B> windowBoundaryMainSubscriber = this.IsEnabledMessageCompanion;
            windowBoundaryMainSubscriber.WakelockPlusApiCodec.cancel();
            windowBoundaryMainSubscriber.ColorUtilsCompanion = true;
            windowBoundaryMainSubscriber.ColorUtils();
        }
    }
}
