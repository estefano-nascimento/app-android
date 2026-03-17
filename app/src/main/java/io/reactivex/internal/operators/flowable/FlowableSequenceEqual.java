package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSequenceEqual<T> extends Flowable<Boolean> {
    final Publisher<? extends T> ColorUtils;
    final int FlutterError;
    final Publisher<? extends T> IsEnabledMessage;
    final BiPredicate<? super T, ? super T> IsEnabledMessageCompanion;

    interface EqualCoordinatorHelper {
        void IsEnabledMessage();

        void IsEnabledMessage(Throwable th);
    }

    public FlowableSequenceEqual(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.ColorUtils = publisher;
        this.IsEnabledMessage = publisher2;
        this.IsEnabledMessageCompanion = biPredicate;
        this.FlutterError = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Boolean> subscriber) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(subscriber, this.FlutterError, this.IsEnabledMessageCompanion);
        subscriber.onSubscribe(equalCoordinator);
        Publisher<? extends T> publisher = this.ColorUtils;
        Publisher<? extends T> publisher2 = this.IsEnabledMessage;
        publisher.subscribe(equalCoordinator.ColorUtilsCompanion);
        publisher2.subscribe(equalCoordinator.ColorUtils);
    }

    static final class EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements EqualCoordinatorHelper {
        final EqualSubscriber<T> ColorUtils;
        final EqualSubscriber<T> ColorUtilsCompanion;
        T FlutterError;
        final BiPredicate<? super T, ? super T> IsEnabledMessage;
        final AtomicThrowable IsEnabledMessageCompanion;
        final AtomicInteger ToggleMessage;
        T WakelockPlusApi;

        EqualCoordinator(Subscriber<? super Boolean> subscriber, int i, BiPredicate<? super T, ? super T> biPredicate) {
            super(subscriber);
            this.IsEnabledMessage = biPredicate;
            this.ToggleMessage = new AtomicInteger();
            this.ColorUtilsCompanion = new EqualSubscriber<>(this, i);
            this.ColorUtils = new EqualSubscriber<>(this, i);
            this.IsEnabledMessageCompanion = new AtomicThrowable();
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
            if (this.ToggleMessage.getAndIncrement() == 0) {
                SimpleQueue<T> simpleQueue = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
                if (simpleQueue != null) {
                    simpleQueue.clear();
                }
                SimpleQueue<T> simpleQueue2 = this.ColorUtils.WakelockPlusApiCompanion;
                if (simpleQueue2 != null) {
                    simpleQueue2.clear();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        public final void IsEnabledMessage() {
            if (this.ToggleMessage.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                SimpleQueue<T> simpleQueue = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
                SimpleQueue<T> simpleQueue2 = this.ColorUtils.WakelockPlusApiCompanion;
                if (simpleQueue != null && simpleQueue2 != null) {
                    while (get() != 4) {
                        if (this.IsEnabledMessageCompanion.get() != null) {
                            IsEnabledMessageCompanion();
                            this.Messages_gKt.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                            return;
                        }
                        boolean z = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
                        T tPoll = this.FlutterError;
                        if (tPoll == null) {
                            try {
                                tPoll = simpleQueue.poll();
                                this.FlutterError = tPoll;
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                IsEnabledMessageCompanion();
                                ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th);
                                this.Messages_gKt.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                                return;
                            }
                        }
                        boolean z2 = tPoll == null;
                        boolean z3 = this.ColorUtils.IsEnabledMessageCompanion;
                        T tPoll2 = this.WakelockPlusApi;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = simpleQueue2.poll();
                                this.WakelockPlusApi = tPoll2;
                            } catch (Throwable th2) {
                                Exceptions.ColorUtils(th2);
                                IsEnabledMessageCompanion();
                                ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th2);
                                this.Messages_gKt.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                                return;
                            }
                        }
                        boolean z4 = tPoll2 == null;
                        if (z && z3 && z2 && z4) {
                            ColorUtils(Boolean.TRUE);
                            return;
                        }
                        if (z && z3 && z2 != z4) {
                            IsEnabledMessageCompanion();
                            ColorUtils(Boolean.FALSE);
                            return;
                        }
                        if (!z2 && !z4) {
                            try {
                                if (!this.IsEnabledMessage.IsEnabledMessage(tPoll, tPoll2)) {
                                    IsEnabledMessageCompanion();
                                    ColorUtils(Boolean.FALSE);
                                    return;
                                } else {
                                    this.FlutterError = null;
                                    this.WakelockPlusApi = null;
                                    this.ColorUtilsCompanion.ColorUtils();
                                    this.ColorUtils.ColorUtils();
                                }
                            } catch (Throwable th3) {
                                Exceptions.ColorUtils(th3);
                                IsEnabledMessageCompanion();
                                ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th3);
                                this.Messages_gKt.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                                return;
                            }
                        }
                    }
                    SimpleQueue<T> simpleQueue3 = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
                    if (simpleQueue3 != null) {
                        simpleQueue3.clear();
                    }
                    SimpleQueue<T> simpleQueue4 = this.ColorUtils.WakelockPlusApiCompanion;
                    if (simpleQueue4 != null) {
                        simpleQueue4.clear();
                        return;
                    }
                    return;
                }
                if (get() == 4) {
                    SimpleQueue<T> simpleQueue5 = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
                    if (simpleQueue5 != null) {
                        simpleQueue5.clear();
                    }
                    SimpleQueue<T> simpleQueue6 = this.ColorUtils.WakelockPlusApiCompanion;
                    if (simpleQueue6 != null) {
                        simpleQueue6.clear();
                        return;
                    }
                    return;
                }
                if (this.IsEnabledMessageCompanion.get() != null) {
                    IsEnabledMessageCompanion();
                    this.Messages_gKt.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                    return;
                }
                iAddAndGet = this.ToggleMessage.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        private void IsEnabledMessageCompanion() {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            SimpleQueue<T> simpleQueue = this.ColorUtilsCompanion.WakelockPlusApiCompanion;
            if (simpleQueue != null) {
                simpleQueue.clear();
            }
            SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
            SimpleQueue<T> simpleQueue2 = this.ColorUtils.WakelockPlusApiCompanion;
            if (simpleQueue2 != null) {
                simpleQueue2.clear();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        public final void IsEnabledMessage(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th)) {
                IsEnabledMessage();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    static final class EqualSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        final int ColorUtils;
        final int ColorUtilsCompanion;
        long FlutterError;
        final EqualCoordinatorHelper IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        int ToggleMessage;
        volatile SimpleQueue<T> WakelockPlusApiCompanion;

        EqualSubscriber(EqualCoordinatorHelper equalCoordinatorHelper, int i) {
            this.IsEnabledMessage = equalCoordinatorHelper;
            this.ColorUtils = i - (i >> 2);
            this.ColorUtilsCompanion = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.ToggleMessage = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanion = queueSubscription;
                        this.IsEnabledMessageCompanion = true;
                        this.IsEnabledMessage.IsEnabledMessage();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ToggleMessage = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanion = queueSubscription;
                        subscription.request(this.ColorUtilsCompanion);
                        return;
                    }
                }
                this.WakelockPlusApiCompanion = new SpscArrayQueue(this.ColorUtilsCompanion);
                subscription.request(this.ColorUtilsCompanion);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ToggleMessage == 0 && !this.WakelockPlusApiCompanion.offer(t)) {
                onError(new MissingBackpressureException());
            } else {
                this.IsEnabledMessage.IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.IsEnabledMessage(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.IsEnabledMessage();
        }

        public final void ColorUtils() {
            if (this.ToggleMessage != 1) {
                long j = this.FlutterError + 1;
                if (j < this.ColorUtils) {
                    this.FlutterError = j;
                } else {
                    this.FlutterError = 0L;
                    get().request(j);
                }
            }
        }
    }
}
