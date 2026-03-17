package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableWithLatestFromMany<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Iterable<? extends Publisher<?>> ColorUtilsCompanion;
    final Publisher<?>[] FlutterError;
    final Function<? super Object[], R> IsEnabledMessage;

    public FlowableWithLatestFromMany(Flowable<T> flowable, Publisher<?>[] publisherArr, Function<? super Object[], R> function) {
        super(flowable);
        this.FlutterError = publisherArr;
        this.ColorUtilsCompanion = null;
        this.IsEnabledMessage = function;
    }

    public FlowableWithLatestFromMany(Flowable<T> flowable, Iterable<? extends Publisher<?>> iterable, Function<? super Object[], R> function) {
        super(flowable);
        this.FlutterError = null;
        this.ColorUtilsCompanion = iterable;
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        int length;
        Publisher<?>[] publisherArr = this.FlutterError;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                length = 0;
                for (Publisher<?> publisher : this.ColorUtilsCompanion) {
                    if (length == publisherArr.length) {
                        publisherArr = (Publisher[]) Arrays.copyOf(publisherArr, (length >> 1) + length);
                    }
                    publisherArr[length] = publisher;
                    length++;
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptySubscription.ColorUtils(th, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            new FlowableMap(this.IsEnabledMessageCompanion, new SingletonArrayFunc()).subscribeActual(subscriber);
            return;
        }
        WithLatestFromSubscriber withLatestFromSubscriber = new WithLatestFromSubscriber(subscriber, this.IsEnabledMessage, length);
        subscriber.onSubscribe(withLatestFromSubscriber);
        WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = withLatestFromSubscriber.Messages_gKt;
        AtomicReference<Subscription> atomicReference = withLatestFromSubscriber.WakelockPlusApi;
        for (int i = 0; i < length && atomicReference.get() != SubscriptionHelper.CANCELLED; i++) {
            publisherArr[i].subscribe(withLatestInnerSubscriberArr[i]);
        }
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) withLatestFromSubscriber);
    }

    static final class WithLatestFromSubscriber<T, R> extends AtomicInteger implements ConditionalSubscriber<T>, Subscription {
        final Function<? super Object[], R> ColorUtils;
        final AtomicThrowable ColorUtilsCompanion;
        final Subscriber<? super R> FlutterError;
        final AtomicLong IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final WithLatestInnerSubscriber[] Messages_gKt;
        final AtomicReferenceArray<Object> ToggleMessageCompanion;
        final AtomicReference<Subscription> WakelockPlusApi;

        WithLatestFromSubscriber(Subscriber<? super R> subscriber, Function<? super Object[], R> function, int i) {
            this.FlutterError = subscriber;
            this.ColorUtils = function;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = new WithLatestInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                withLatestInnerSubscriberArr[i2] = new WithLatestInnerSubscriber(this, i2);
            }
            this.Messages_gKt = withLatestInnerSubscriberArr;
            this.ToggleMessageCompanion = new AtomicReferenceArray<>(i);
            this.WakelockPlusApi = new AtomicReference<>();
            this.IsEnabledMessage = new AtomicLong();
            this.ColorUtilsCompanion = new AtomicThrowable();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, this.IsEnabledMessage, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t) || this.IsEnabledMessageCompanion) {
                return;
            }
            this.WakelockPlusApi.get().request(1L);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.IsEnabledMessageCompanion) {
                return false;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.ToggleMessageCompanion;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            objArr[0] = t;
            int i = 0;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return false;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                HalfSerializer.ColorUtilsCompanion(this.FlutterError, ObjectHelper.ColorUtils(this.ColorUtils.apply(objArr), "The combiner returned a null value"), this, this.ColorUtilsCompanion);
                return true;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessageCompanion = true;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.Messages_gKt;
            for (int i = 0; i < withLatestInnerSubscriberArr.length; i++) {
                if (i != -1) {
                    SubscriptionHelper.IsEnabledMessage(withLatestInnerSubscriberArr[i]);
                }
            }
            HalfSerializer.ColorUtilsCompanion((Subscriber<?>) this.FlutterError, th, (AtomicInteger) this, this.ColorUtilsCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = this.Messages_gKt;
            for (int i = 0; i < withLatestInnerSubscriberArr.length; i++) {
                if (i != -1) {
                    SubscriptionHelper.IsEnabledMessage(withLatestInnerSubscriberArr[i]);
                }
            }
            HalfSerializer.ColorUtils(this.FlutterError, this, this.ColorUtilsCompanion);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.WakelockPlusApi, this.IsEnabledMessage, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApi);
            for (WithLatestInnerSubscriber withLatestInnerSubscriber : this.Messages_gKt) {
                SubscriptionHelper.IsEnabledMessage(withLatestInnerSubscriber);
            }
        }
    }

    static final class WithLatestInnerSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object> {
        boolean ColorUtils;
        final WithLatestFromSubscriber<?, ?> ColorUtilsCompanion;
        final int IsEnabledMessage;

        WithLatestInnerSubscriber(WithLatestFromSubscriber<?, ?> withLatestFromSubscriber, int i) {
            this.ColorUtilsCompanion = withLatestFromSubscriber;
            this.IsEnabledMessage = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (!this.ColorUtils) {
                this.ColorUtils = true;
            }
            WithLatestFromSubscriber<?, ?> withLatestFromSubscriber = this.ColorUtilsCompanion;
            withLatestFromSubscriber.ToggleMessageCompanion.set(this.IsEnabledMessage, obj);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            WithLatestFromSubscriber<?, ?> withLatestFromSubscriber = this.ColorUtilsCompanion;
            int i = this.IsEnabledMessage;
            withLatestFromSubscriber.IsEnabledMessageCompanion = true;
            SubscriptionHelper.IsEnabledMessage(withLatestFromSubscriber.WakelockPlusApi);
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = withLatestFromSubscriber.Messages_gKt;
            for (int i2 = 0; i2 < withLatestInnerSubscriberArr.length; i2++) {
                if (i2 != i) {
                    SubscriptionHelper.IsEnabledMessage(withLatestInnerSubscriberArr[i2]);
                }
            }
            HalfSerializer.ColorUtilsCompanion((Subscriber<?>) withLatestFromSubscriber.FlutterError, th, (AtomicInteger) withLatestFromSubscriber, withLatestFromSubscriber.ColorUtilsCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            WithLatestFromSubscriber<?, ?> withLatestFromSubscriber = this.ColorUtilsCompanion;
            int i = this.IsEnabledMessage;
            if (this.ColorUtils) {
                return;
            }
            withLatestFromSubscriber.IsEnabledMessageCompanion = true;
            SubscriptionHelper.IsEnabledMessage(withLatestFromSubscriber.WakelockPlusApi);
            WithLatestInnerSubscriber[] withLatestInnerSubscriberArr = withLatestFromSubscriber.Messages_gKt;
            for (int i2 = 0; i2 < withLatestInnerSubscriberArr.length; i2++) {
                if (i2 != i) {
                    SubscriptionHelper.IsEnabledMessage(withLatestInnerSubscriberArr[i2]);
                }
            }
            HalfSerializer.ColorUtils(withLatestFromSubscriber.FlutterError, withLatestFromSubscriber, withLatestFromSubscriber.ColorUtilsCompanion);
        }
    }

    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // io.reactivex.functions.Function
        public final R apply(T t) throws Exception {
            return (R) ObjectHelper.ColorUtils(FlowableWithLatestFromMany.this.IsEnabledMessage.apply(new Object[]{t}), "The combiner returned a null value");
        }
    }
}
