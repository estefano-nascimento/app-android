package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatMapEager<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Function<? super T, ? extends Publisher<? extends R>> ColorUtils;
    final int ColorUtilsCompanion;
    final ErrorMode FlutterError;
    final int IsEnabledMessage;

    public FlowableConcatMapEager(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
        super(flowable);
        this.ColorUtils = function;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = errorMode;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ConcatMapEagerDelayErrorSubscriber(subscriber, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError));
    }

    static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, InnerQueuedSubscriberSupport<R> {
        final SpscLinkedArrayQueue<InnerQueuedSubscriber<R>> ArtificialStackFrames;
        volatile InnerQueuedSubscriber<R> ColorUtils;
        final Subscriber<? super R> ColorUtilsCompanion;
        final ErrorMode FlutterError;
        volatile boolean IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final int Messages_gKt;
        final int ToggleMessageCompanion;
        final Function<? super T, ? extends Publisher<? extends R>> WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicThrowable WakelockPlusApi = new AtomicThrowable();
        final AtomicLong ToggleMessage = new AtomicLong();

        ConcatMapEagerDelayErrorSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
            this.ColorUtilsCompanion = subscriber;
            this.WakelockPlusApiCompanion = function;
            this.ToggleMessageCompanion = i;
            this.Messages_gKt = i2;
            this.FlutterError = errorMode;
            this.ArtificialStackFrames = new SpscLinkedArrayQueue<>(Math.min(i2, i));
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                int i = this.ToggleMessageCompanion;
                subscription.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : i);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            try {
                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.apply(t), "The mapper returned a null Publisher");
                InnerQueuedSubscriber<R> innerQueuedSubscriber = new InnerQueuedSubscriber<>(this, this.Messages_gKt);
                if (this.IsEnabledMessage) {
                    return;
                }
                this.ArtificialStackFrames.offer(innerQueuedSubscriber);
                publisher.subscribe(innerQueuedSubscriber);
                if (this.IsEnabledMessage) {
                    innerQueuedSubscriber.cancel();
                    if (getAndIncrement() == 0) {
                        do {
                            ColorUtilsCompanion();
                        } while (decrementAndGet() != 0);
                    }
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            FlutterError();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
            if (getAndIncrement() == 0) {
                do {
                    ColorUtilsCompanion();
                } while (decrementAndGet() != 0);
            }
        }

        private void ColorUtilsCompanion() {
            InnerQueuedSubscriber<R> innerQueuedSubscriber = this.ColorUtils;
            this.ColorUtils = null;
            if (innerQueuedSubscriber != null) {
                innerQueuedSubscriber.cancel();
            }
            while (true) {
                InnerQueuedSubscriber<R> innerQueuedSubscriberPoll = this.ArtificialStackFrames.poll();
                if (innerQueuedSubscriberPoll == null) {
                    return;
                } else {
                    innerQueuedSubscriberPoll.cancel();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessage, j);
                FlutterError();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:76:0x0120  */
        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void FlutterError() {
            /*
                Method dump skipped, instruction units count: 331
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber.FlutterError():void");
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public final void FlutterError(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
            innerQueuedSubscriber.ColorUtilsCompanion = true;
            FlutterError();
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public final void ColorUtilsCompanion(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) {
            if (!ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, th)) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            innerQueuedSubscriber.ColorUtilsCompanion = true;
            if (this.FlutterError != ErrorMode.END) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport
        public final void ColorUtils(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) {
            if (innerQueuedSubscriber.WakelockPlusApiCompanion.offer(r)) {
                FlutterError();
            } else {
                innerQueuedSubscriber.cancel();
                ColorUtilsCompanion(innerQueuedSubscriber, new MissingBackpressureException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, th)) {
                this.IsEnabledMessageCompanion = true;
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
