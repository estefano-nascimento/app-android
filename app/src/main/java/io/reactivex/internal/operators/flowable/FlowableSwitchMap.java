package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSwitchMap<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final boolean ColorUtils;
    final Function<? super T, ? extends Publisher<? extends R>> ColorUtilsCompanion;
    final int FlutterError;

    public FlowableSwitchMap(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
        super(flowable);
        this.ColorUtilsCompanion = function;
        this.FlutterError = i;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        if (FlowableScalarXMap.ColorUtils(this.IsEnabledMessageCompanion, subscriber, this.ColorUtilsCompanion)) {
            return;
        }
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SwitchMapSubscriber(subscriber, this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils));
    }

    static final class SwitchMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        static final SwitchMapInnerSubscriber<Object, Object> IsEnabledMessageCompanion;
        final boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final int FlutterError;
        final Subscriber<? super R> Messages_gKt;
        volatile boolean ToggleMessage;
        final Function<? super T, ? extends Publisher<? extends R>> ToggleMessageCompanion;
        volatile long WakelockPlusApiCompanionExternalSyntheticLambda1;
        Subscription WakelockPlusApiCompanioncodec2;
        final AtomicReference<SwitchMapInnerSubscriber<T, R>> IsEnabledMessage = new AtomicReference<>();
        final AtomicLong WakelockPlusApi = new AtomicLong();
        final AtomicThrowable WakelockPlusApiCompanion = new AtomicThrowable();

        static {
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber = new SwitchMapInnerSubscriber<>(null, -1L, 1);
            IsEnabledMessageCompanion = switchMapInnerSubscriber;
            SubscriptionHelper.IsEnabledMessage(switchMapInnerSubscriber);
        }

        SwitchMapSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
            this.Messages_gKt = subscriber;
            this.ToggleMessageCompanion = function;
            this.FlutterError = i;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2, subscription)) {
                this.WakelockPlusApiCompanioncodec2 = subscription;
                this.Messages_gKt.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber;
            if (this.ToggleMessage) {
                return;
            }
            long j = this.WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j;
            SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber2 = this.IsEnabledMessage.get();
            if (switchMapInnerSubscriber2 != null) {
                SubscriptionHelper.IsEnabledMessage(switchMapInnerSubscriber2);
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.ToggleMessageCompanion.apply(t), "The publisher returned is null");
                SwitchMapInnerSubscriber switchMapInnerSubscriber3 = new SwitchMapInnerSubscriber(this, j, this.FlutterError);
                do {
                    switchMapInnerSubscriber = this.IsEnabledMessage.get();
                    if (switchMapInnerSubscriber == IsEnabledMessageCompanion) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, switchMapInnerSubscriber, switchMapInnerSubscriber3));
                publisher.subscribe(switchMapInnerSubscriber3);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCompanioncodec2.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApi, j);
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 == 0) {
                    this.WakelockPlusApiCompanioncodec2.request(Long.MAX_VALUE);
                } else {
                    IsEnabledMessage();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCompanioncodec2.cancel();
            FlutterError();
        }

        private void FlutterError() {
            SwitchMapInnerSubscriber<T, R> andSet;
            SwitchMapInnerSubscriber<T, R> switchMapInnerSubscriber = this.IsEnabledMessage.get();
            SwitchMapInnerSubscriber<Object, Object> switchMapInnerSubscriber2 = IsEnabledMessageCompanion;
            if (switchMapInnerSubscriber == switchMapInnerSubscriber2 || (andSet = this.IsEnabledMessage.getAndSet((SwitchMapInnerSubscriber<T, R>) switchMapInnerSubscriber2)) == switchMapInnerSubscriber2 || andSet == null) {
                return;
            }
            SubscriptionHelper.IsEnabledMessage(andSet);
        }

        /* JADX WARN: Code restructure failed: missing block: B:114:0x000c, code lost:
        
            continue;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x010f, code lost:
        
            r14 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x011d, code lost:
        
            if (r12 == 0) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:0x0121, code lost:
        
            if (r17.ColorUtilsCompanion != false) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x012a, code lost:
        
            if (r8 == Long.MAX_VALUE) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:87:0x012c, code lost:
        
            r17.WakelockPlusApi.addAndGet(-r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0132, code lost:
        
            r6.get().request(r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:89:0x013b, code lost:
        
            if (r14 != false) goto L114;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessage() {
            /*
                Method dump skipped, instruction units count: 325
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableSwitchMap.SwitchMapSubscriber.IsEnabledMessage():void");
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (!this.ToggleMessage && ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                if (!this.ColorUtils) {
                    FlutterError();
                }
                this.ToggleMessage = true;
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    static final class SwitchMapInnerSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R> {
        final int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        int FlutterError;
        final SwitchMapSubscriber<T, R> IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        volatile SimpleQueue<R> WakelockPlusApiCompanion;

        SwitchMapInnerSubscriber(SwitchMapSubscriber<T, R> switchMapSubscriber, long j, int i) {
            this.IsEnabledMessage = switchMapSubscriber;
            this.IsEnabledMessageCompanion = j;
            this.ColorUtils = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.FlutterError = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanion = queueSubscription;
                        this.ColorUtilsCompanion = true;
                        this.IsEnabledMessage.IsEnabledMessage();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.FlutterError = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanion = queueSubscription;
                        subscription.request(this.ColorUtils);
                        return;
                    }
                }
                this.WakelockPlusApiCompanion = new SpscArrayQueue(this.ColorUtils);
                subscription.request(this.ColorUtils);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(R r) {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.IsEnabledMessage;
            if (this.IsEnabledMessageCompanion == switchMapSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                if (this.FlutterError == 0 && !this.WakelockPlusApiCompanion.offer(r)) {
                    onError(new MissingBackpressureException("Queue full?!"));
                } else {
                    switchMapSubscriber.IsEnabledMessage();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.IsEnabledMessage;
            if (this.IsEnabledMessageCompanion == switchMapSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1 && ExceptionHelper.IsEnabledMessageCompanion(switchMapSubscriber.WakelockPlusApiCompanion, th)) {
                if (!switchMapSubscriber.ColorUtils) {
                    switchMapSubscriber.WakelockPlusApiCompanioncodec2.cancel();
                }
                this.ColorUtilsCompanion = true;
                switchMapSubscriber.IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            SwitchMapSubscriber<T, R> switchMapSubscriber = this.IsEnabledMessage;
            if (this.IsEnabledMessageCompanion == switchMapSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                this.ColorUtilsCompanion = true;
                switchMapSubscriber.IsEnabledMessage();
            }
        }
    }
}
