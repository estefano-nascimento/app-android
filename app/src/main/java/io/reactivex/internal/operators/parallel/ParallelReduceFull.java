package io.reactivex.internal.operators.parallel;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelReduceFull<T> extends Flowable<T> {
    final BiFunction<T, T, T> ColorUtilsCompanion;
    final ParallelFlowable<? extends T> IsEnabledMessage;

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        ParallelReduceFullMainSubscriber parallelReduceFullMainSubscriber = new ParallelReduceFullMainSubscriber(subscriber, this.IsEnabledMessage.FlutterError(), this.ColorUtilsCompanion);
        subscriber.onSubscribe(parallelReduceFullMainSubscriber);
        this.IsEnabledMessage.FlutterError(parallelReduceFullMainSubscriber.ColorUtilsCompanion);
    }

    static final class ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
        final AtomicReference<SlotPair<T>> ColorUtils;
        final ParallelReduceFullInnerSubscriber<T>[] ColorUtilsCompanion;
        final BiFunction<T, T, T> FlutterError;
        final AtomicReference<Throwable> IsEnabledMessage;
        final AtomicInteger IsEnabledMessageCompanion;

        ParallelReduceFullMainSubscriber(Subscriber<? super T> subscriber, int i, BiFunction<T, T, T> biFunction) {
            super(subscriber);
            this.ColorUtils = new AtomicReference<>();
            this.IsEnabledMessageCompanion = new AtomicInteger();
            this.IsEnabledMessage = new AtomicReference<>();
            ParallelReduceFullInnerSubscriber<T>[] parallelReduceFullInnerSubscriberArr = new ParallelReduceFullInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                parallelReduceFullInnerSubscriberArr[i2] = new ParallelReduceFullInnerSubscriber<>(this, biFunction);
            }
            this.ColorUtilsCompanion = parallelReduceFullInnerSubscriberArr;
            this.FlutterError = biFunction;
            this.IsEnabledMessageCompanion.lazySet(i);
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            for (ParallelReduceFullInnerSubscriber<T> parallelReduceFullInnerSubscriber : this.ColorUtilsCompanion) {
                SubscriptionHelper.IsEnabledMessage(parallelReduceFullInnerSubscriber);
            }
        }

        final void ColorUtilsCompanion(Throwable th) {
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, null, th)) {
                cancel();
                this.Messages_gKt.onError(th);
            } else if (th != this.IsEnabledMessage.get()) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        final void FlutterError(T t) {
            int i;
            if (t != null) {
                while (true) {
                    SlotPair<T> slotPair = this.ColorUtils.get();
                    if (slotPair == null) {
                        slotPair = new SlotPair<>();
                        if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, null, slotPair)) {
                            continue;
                        }
                    }
                    while (true) {
                        i = slotPair.get();
                        if (i >= 2) {
                            i = -1;
                            break;
                        } else if (slotPair.compareAndSet(i, i + 1)) {
                            break;
                        }
                    }
                    if (i < 0) {
                        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, slotPair, null);
                    } else {
                        if (i == 0) {
                            slotPair.IsEnabledMessage = t;
                        } else {
                            slotPair.FlutterError = t;
                        }
                        if (slotPair.ColorUtilsCompanion.incrementAndGet() == 2) {
                            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtils, slotPair, null);
                        } else {
                            slotPair = null;
                        }
                        if (slotPair == null) {
                            break;
                        }
                        try {
                            t = (T) ObjectHelper.ColorUtils((Object) this.FlutterError.apply(slotPair.IsEnabledMessage, slotPair.FlutterError), "The reducer returned a null value");
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            ColorUtilsCompanion(th);
                            return;
                        }
                    }
                }
            }
            if (this.IsEnabledMessageCompanion.decrementAndGet() == 0) {
                SlotPair<T> slotPair2 = this.ColorUtils.get();
                this.ColorUtils.lazySet(null);
                if (slotPair2 != null) {
                    ColorUtils(slotPair2.IsEnabledMessage);
                } else {
                    this.Messages_gKt.onComplete();
                }
            }
        }
    }

    static final class ParallelReduceFullInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        T ColorUtils;
        final BiFunction<T, T, T> ColorUtilsCompanion;
        final ParallelReduceFullMainSubscriber<T> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ParallelReduceFullInnerSubscriber(ParallelReduceFullMainSubscriber<T> parallelReduceFullMainSubscriber, BiFunction<T, T, T> biFunction) {
            this.IsEnabledMessage = parallelReduceFullMainSubscriber;
            this.ColorUtilsCompanion = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            T t2 = this.ColorUtils;
            if (t2 == null) {
                this.ColorUtils = t;
                return;
            }
            try {
                this.ColorUtils = (T) ObjectHelper.ColorUtils((Object) this.ColorUtilsCompanion.apply(t2, t), "The reducer returned a null value");
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                get().cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessageCompanion = true;
                this.IsEnabledMessage.ColorUtilsCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.FlutterError(this.ColorUtils);
        }
    }

    static final class SlotPair<T> extends AtomicInteger {
        final AtomicInteger ColorUtilsCompanion = new AtomicInteger();
        T FlutterError;
        T IsEnabledMessage;

        SlotPair() {
        }
    }
}
