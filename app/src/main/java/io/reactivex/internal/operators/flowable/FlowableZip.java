package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableZip<T, R> extends Flowable<R> {
    final Iterable<? extends Publisher<? extends T>> ColorUtils;
    final Publisher<? extends T>[] ColorUtilsCompanion;
    final boolean FlutterError;
    final Function<? super Object[], ? extends R> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public FlowableZip(Publisher<? extends T>[] publisherArr, Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.ColorUtilsCompanion = publisherArr;
        this.ColorUtils = iterable;
        this.IsEnabledMessage = function;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.ColorUtilsCompanion;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            length = 0;
            for (Publisher<? extends T> publisher : this.ColorUtils) {
                if (length == publisherArr.length) {
                    Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                    System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                    publisherArr = publisherArr2;
                }
                publisherArr[length] = publisher;
                length++;
            }
        } else {
            length = publisherArr.length;
        }
        int i = length;
        if (i == 0) {
            EmptySubscription.IsEnabledMessage(subscriber);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(subscriber, this.IsEnabledMessage, i, this.IsEnabledMessageCompanion, this.FlutterError);
        subscriber.onSubscribe(zipCoordinator);
        ZipSubscriber<T, R>[] zipSubscriberArr = zipCoordinator.Messages_gKt;
        for (int i2 = 0; i2 < i && !zipCoordinator.IsEnabledMessageCompanion; i2++) {
            if (!zipCoordinator.ColorUtils && zipCoordinator.ColorUtilsCompanion.get() != null) {
                return;
            }
            publisherArr[i2].subscribe(zipSubscriberArr[i2]);
        }
    }

    static final class ZipCoordinator<T, R> extends AtomicInteger implements Subscription {
        final boolean ColorUtils;
        final AtomicThrowable ColorUtilsCompanion;
        final Subscriber<? super R> FlutterError;
        final Object[] IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final ZipSubscriber<T, R>[] Messages_gKt;
        final Function<? super Object[], ? extends R> WakelockPlusApi;
        final AtomicLong WakelockPlusApiCompanion;

        ZipCoordinator(Subscriber<? super R> subscriber, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.FlutterError = subscriber;
            this.WakelockPlusApi = function;
            this.ColorUtils = z;
            ZipSubscriber<T, R>[] zipSubscriberArr = new ZipSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                zipSubscriberArr[i3] = new ZipSubscriber<>(this, i2);
            }
            this.IsEnabledMessage = new Object[i];
            this.Messages_gKt = zipSubscriberArr;
            this.WakelockPlusApiCompanion = new AtomicLong();
            this.ColorUtilsCompanion = new AtomicThrowable();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j);
                ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            for (ZipSubscriber<T, R> zipSubscriber : this.Messages_gKt) {
                zipSubscriber.cancel();
            }
        }

        final void ColorUtilsCompanion() {
            boolean z;
            T tPoll;
            boolean z2;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.FlutterError;
            ZipSubscriber<T, R>[] zipSubscriberArr = this.Messages_gKt;
            int length = zipSubscriberArr.length;
            Object[] objArr = this.IsEnabledMessage;
            int iAddAndGet = 1;
            do {
                long j = this.WakelockPlusApiCompanion.get();
                long j2 = 0;
                while (j != j2) {
                    if (this.IsEnabledMessageCompanion) {
                        return;
                    }
                    if (!this.ColorUtils && this.ColorUtilsCompanion.get() != null) {
                        for (ZipSubscriber<T, R> zipSubscriber : this.Messages_gKt) {
                            zipSubscriber.cancel();
                        }
                        subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    }
                    boolean z3 = false;
                    for (int i = 0; i < length; i++) {
                        ZipSubscriber<T, R> zipSubscriber2 = zipSubscriberArr[i];
                        if (objArr[i] == null) {
                            try {
                                z = zipSubscriber2.ColorUtilsCompanion;
                                SimpleQueue<T> simpleQueue = zipSubscriber2.ToggleMessage;
                                tPoll = simpleQueue != null ? simpleQueue.poll() : null;
                                z2 = tPoll == null;
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th);
                                if (!this.ColorUtils) {
                                    for (ZipSubscriber<T, R> zipSubscriber3 : this.Messages_gKt) {
                                        zipSubscriber3.cancel();
                                    }
                                    subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                                    return;
                                }
                            }
                            if (z && z2) {
                                for (ZipSubscriber<T, R> zipSubscriber4 : this.Messages_gKt) {
                                    zipSubscriber4.cancel();
                                }
                                if (this.ColorUtilsCompanion.get() != null) {
                                    subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                                    return;
                                } else {
                                    subscriber.onComplete();
                                    return;
                                }
                            }
                            if (z2) {
                                z3 = true;
                            } else {
                                objArr[i] = tPoll;
                            }
                        }
                    }
                    if (z3) {
                        break;
                    }
                    try {
                        subscriber.onNext((Object) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(objArr.clone()), "The zipper returned a null value"));
                        j2++;
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        for (ZipSubscriber<T, R> zipSubscriber5 : this.Messages_gKt) {
                            zipSubscriber5.cancel();
                        }
                        ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th2);
                        subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    }
                }
                if (j == j2) {
                    if (this.IsEnabledMessageCompanion) {
                        return;
                    }
                    if (!this.ColorUtils && this.ColorUtilsCompanion.get() != null) {
                        for (ZipSubscriber<T, R> zipSubscriber6 : this.Messages_gKt) {
                            zipSubscriber6.cancel();
                        }
                        subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        ZipSubscriber<T, R> zipSubscriber7 = zipSubscriberArr[i2];
                        if (objArr[i2] == null) {
                            try {
                                boolean z4 = zipSubscriber7.ColorUtilsCompanion;
                                SimpleQueue<T> simpleQueue2 = zipSubscriber7.ToggleMessage;
                                T tPoll2 = simpleQueue2 != null ? simpleQueue2.poll() : null;
                                boolean z5 = tPoll2 == null;
                                if (z4 && z5) {
                                    for (ZipSubscriber<T, R> zipSubscriber8 : this.Messages_gKt) {
                                        zipSubscriber8.cancel();
                                    }
                                    if (this.ColorUtilsCompanion.get() != null) {
                                        subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                                        return;
                                    } else {
                                        subscriber.onComplete();
                                        return;
                                    }
                                }
                                if (!z5) {
                                    objArr[i2] = tPoll2;
                                }
                            } catch (Throwable th3) {
                                Exceptions.ColorUtils(th3);
                                ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th3);
                                if (!this.ColorUtils) {
                                    for (ZipSubscriber<T, R> zipSubscriber9 : this.Messages_gKt) {
                                        zipSubscriber9.cancel();
                                    }
                                    subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                                    return;
                                }
                            }
                        }
                    }
                }
                if (j2 != 0) {
                    for (ZipSubscriber<T, R> zipSubscriber10 : zipSubscriberArr) {
                        zipSubscriber10.request(j2);
                    }
                    if (j != Long.MAX_VALUE) {
                        this.WakelockPlusApiCompanion.addAndGet(-j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        final void ColorUtilsCompanion(ZipSubscriber<T, R> zipSubscriber, Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th)) {
                zipSubscriber.ColorUtilsCompanion = true;
                ColorUtilsCompanion();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    static final class ZipSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
        final ZipCoordinator<T, R> ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final int FlutterError;
        long IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        SimpleQueue<T> ToggleMessage;
        int WakelockPlusApi;

        ZipSubscriber(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.ColorUtils = zipCoordinator;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApi = iColorUtilsCompanion;
                        this.ToggleMessage = queueSubscription;
                        this.ColorUtilsCompanion = true;
                        this.ColorUtils.ColorUtilsCompanion();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApi = iColorUtilsCompanion;
                        this.ToggleMessage = queueSubscription;
                        subscription.request(this.IsEnabledMessageCompanion);
                        return;
                    }
                }
                this.ToggleMessage = new SpscArrayQueue(this.IsEnabledMessageCompanion);
                subscription.request(this.IsEnabledMessageCompanion);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApi != 2) {
                this.ToggleMessage.offer(t);
            }
            this.ColorUtils.ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtils.ColorUtilsCompanion(this, th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion = true;
            this.ColorUtils.ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (this.WakelockPlusApi != 1) {
                long j2 = this.IsEnabledMessage + j;
                if (j2 < this.FlutterError) {
                    this.IsEnabledMessage = j2;
                } else {
                    this.IsEnabledMessage = 0L;
                    get().request(j2);
                }
            }
        }
    }
}
