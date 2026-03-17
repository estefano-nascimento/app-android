package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BooleanSupplier;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableBuffer<T, C extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, C> {
    final int ColorUtilsCompanion;
    final Callable<C> FlutterError;
    final int IsEnabledMessage;

    public FlowableBuffer(Flowable<T> flowable, int i, int i2, Callable<C> callable) {
        super(flowable);
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = i2;
        this.FlutterError = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super C> subscriber) {
        int i = this.ColorUtilsCompanion;
        int i2 = this.IsEnabledMessage;
        if (i == i2) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new PublisherBufferExactSubscriber(subscriber, this.ColorUtilsCompanion, this.FlutterError));
        } else if (i2 > i) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new PublisherBufferSkipSubscriber(subscriber, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new PublisherBufferOverlappingSubscriber(subscriber, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError));
        }
    }

    static final class PublisherBufferExactSubscriber<T, C extends Collection<? super T>> implements FlowableSubscriber<T>, Subscription {
        boolean ColorUtils;
        final Subscriber<? super C> ColorUtilsCompanion;
        int FlutterError;
        C IsEnabledMessage;
        final Callable<C> IsEnabledMessageCompanion;
        final int ToggleMessage;
        Subscription WakelockPlusApi;

        PublisherBufferExactSubscriber(Subscriber<? super C> subscriber, int i, Callable<C> callable) {
            this.ColorUtilsCompanion = subscriber;
            this.ToggleMessage = i;
            this.IsEnabledMessageCompanion = callable;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                this.WakelockPlusApi.request(BackpressureHelper.FlutterError(j, this.ToggleMessage));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApi.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApi, subscription)) {
                this.WakelockPlusApi = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            C c = this.IsEnabledMessage;
            if (c == null) {
                try {
                    c = (C) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The bufferSupplier returned a null buffer");
                    this.IsEnabledMessage = c;
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            c.add(t);
            int i = this.FlutterError + 1;
            if (i != this.ToggleMessage) {
                this.FlutterError = i;
                return;
            }
            this.FlutterError = 0;
            this.IsEnabledMessage = null;
            this.ColorUtilsCompanion.onNext(c);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            C c = this.IsEnabledMessage;
            if (c != null && !c.isEmpty()) {
                this.ColorUtilsCompanion.onNext(c);
            }
            this.ColorUtilsCompanion.onComplete();
        }
    }

    static final class PublisherBufferSkipSubscriber<T, C extends Collection<? super T>> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        boolean ColorUtils;
        int ColorUtilsCompanion;
        C FlutterError;
        final Callable<C> IsEnabledMessage;
        final Subscriber<? super C> IsEnabledMessageCompanion;
        final int Messages_gKt;
        final int ToggleMessage;
        Subscription ToggleMessageCompanion;

        PublisherBufferSkipSubscriber(Subscriber<? super C> subscriber, int i, int i2, Callable<C> callable) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ToggleMessage = i;
            this.Messages_gKt = i2;
            this.IsEnabledMessage = callable;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.ToggleMessageCompanion.request(BackpressureHelper.ColorUtils(BackpressureHelper.FlutterError(j, this.ToggleMessage), BackpressureHelper.FlutterError(this.Messages_gKt - this.ToggleMessage, j - 1)));
                    return;
                }
                this.ToggleMessageCompanion.request(BackpressureHelper.FlutterError(this.Messages_gKt, j));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ToggleMessageCompanion.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
                this.ToggleMessageCompanion = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            C c = this.FlutterError;
            int i = this.ColorUtilsCompanion;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    c = (C) ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "The bufferSupplier returned a null buffer");
                    this.FlutterError = c;
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            if (c != null) {
                c.add(t);
                if (c.size() == this.ToggleMessage) {
                    this.FlutterError = null;
                    this.IsEnabledMessageCompanion.onNext(c);
                }
            }
            if (i2 == this.Messages_gKt) {
                i2 = 0;
            }
            this.ColorUtilsCompanion = i2;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            this.FlutterError = null;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            C c = this.FlutterError;
            this.FlutterError = null;
            if (c != null) {
                this.IsEnabledMessageCompanion.onNext(c);
            }
            this.IsEnabledMessageCompanion.onComplete();
        }
    }

    static final class PublisherBufferOverlappingSubscriber<T, C extends Collection<? super T>> extends AtomicLong implements FlowableSubscriber<T>, Subscription, BooleanSupplier {
        volatile boolean ColorUtils;
        boolean FlutterError;
        final Subscriber<? super C> IsEnabledMessage;
        final Callable<C> IsEnabledMessageCompanion;
        final int ToggleMessage;
        final int ToggleMessageCompanion;
        long WakelockPlusApi;
        Subscription WakelockPlusApiCodec;
        int WakelockPlusApiCompanion;
        final AtomicBoolean Messages_gKt = new AtomicBoolean();
        final ArrayDeque<C> ColorUtilsCompanion = new ArrayDeque<>();

        PublisherBufferOverlappingSubscriber(Subscriber<? super C> subscriber, int i, int i2, Callable<C> callable) {
            this.IsEnabledMessage = subscriber;
            this.ToggleMessage = i;
            this.ToggleMessageCompanion = i2;
            this.IsEnabledMessageCompanion = callable;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (!SubscriptionHelper.IsEnabledMessageCompanion(j) || QueueDrainHelper.ColorUtilsCompanion(j, this.IsEnabledMessage, this.ColorUtilsCompanion, this, this)) {
                return;
            }
            if (!this.Messages_gKt.get() && this.Messages_gKt.compareAndSet(false, true)) {
                this.WakelockPlusApiCodec.request(BackpressureHelper.ColorUtils(this.ToggleMessage, BackpressureHelper.FlutterError(this.ToggleMessageCompanion, j - 1)));
            } else {
                this.WakelockPlusApiCodec.request(BackpressureHelper.FlutterError(this.ToggleMessageCompanion, j));
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils = true;
            this.WakelockPlusApiCodec.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCodec, subscription)) {
                this.WakelockPlusApiCodec = subscription;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            ArrayDeque<C> arrayDeque = this.ColorUtilsCompanion;
            int i = this.WakelockPlusApiCompanion;
            int i2 = i + 1;
            if (i == 0) {
                try {
                    arrayDeque.offer((C) ((Collection) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The bufferSupplier returned a null buffer")));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            C cPeek = arrayDeque.peek();
            if (cPeek != null && cPeek.size() + 1 == this.ToggleMessage) {
                arrayDeque.poll();
                cPeek.add(t);
                this.WakelockPlusApi++;
                this.IsEnabledMessage.onNext(cPeek);
            }
            Iterator<C> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().add(t);
            }
            if (i2 == this.ToggleMessageCompanion) {
                i2 = 0;
            }
            this.WakelockPlusApiCompanion = i2;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = true;
            this.ColorUtilsCompanion.clear();
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            long j = this.WakelockPlusApi;
            if (j != 0) {
                BackpressureHelper.IsEnabledMessageCompanion(this, j);
            }
            QueueDrainHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion, this, this);
        }

        @Override // io.reactivex.functions.BooleanSupplier
        public final boolean ColorUtils() {
            return this.ColorUtils;
        }
    }
}
