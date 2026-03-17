package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableTimeoutTimed;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTimeout<T, U, V> extends AbstractFlowableWithUpstream<T, T> {
    final Function<? super T, ? extends Publisher<V>> ColorUtils;
    final Publisher<? extends T> FlutterError;
    final Publisher<U> IsEnabledMessage;

    interface TimeoutSelectorSupport extends FlowableTimeoutTimed.TimeoutSupport {
        void ColorUtils(long j, Throwable th);
    }

    public FlowableTimeout(Flowable<T> flowable, Publisher<U> publisher, Function<? super T, ? extends Publisher<V>> function, Publisher<? extends T> publisher2) {
        super(flowable);
        this.IsEnabledMessage = publisher;
        this.ColorUtils = function;
        this.FlutterError = publisher2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (this.FlutterError == null) {
            TimeoutSubscriber timeoutSubscriber = new TimeoutSubscriber(subscriber, this.ColorUtils);
            subscriber.onSubscribe(timeoutSubscriber);
            Publisher<U> publisher = this.IsEnabledMessage;
            if (publisher != null) {
                TimeoutConsumer timeoutConsumer = new TimeoutConsumer(0L, timeoutSubscriber);
                if (DisposableHelper.ColorUtilsCompanion(timeoutSubscriber.IsEnabledMessageCompanion, timeoutConsumer)) {
                    publisher.subscribe(timeoutConsumer);
                }
            }
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) timeoutSubscriber);
            return;
        }
        TimeoutFallbackSubscriber timeoutFallbackSubscriber = new TimeoutFallbackSubscriber(subscriber, this.ColorUtils, this.FlutterError);
        subscriber.onSubscribe(timeoutFallbackSubscriber);
        Publisher<U> publisher2 = this.IsEnabledMessage;
        if (publisher2 != null) {
            TimeoutConsumer timeoutConsumer2 = new TimeoutConsumer(0L, timeoutFallbackSubscriber);
            if (DisposableHelper.ColorUtilsCompanion(timeoutFallbackSubscriber.ToggleMessageCompanion, timeoutConsumer2)) {
                publisher2.subscribe(timeoutConsumer2);
            }
        }
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) timeoutFallbackSubscriber);
    }

    static final class TimeoutSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription, TimeoutSelectorSupport {
        final Subscriber<? super T> ColorUtilsCompanion;
        final Function<? super T, ? extends Publisher<?>> FlutterError;
        final SequentialDisposable IsEnabledMessageCompanion = new SequentialDisposable();
        final AtomicReference<Subscription> ColorUtils = new AtomicReference<>();
        final AtomicLong IsEnabledMessage = new AtomicLong();

        TimeoutSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends Publisher<?>> function) {
            this.ColorUtilsCompanion = subscriber;
            this.FlutterError = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.ColorUtils, this.IsEnabledMessage, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = get();
            if (j != Long.MAX_VALUE) {
                long j2 = 1 + j;
                if (compareAndSet(j, j2)) {
                    Disposable disposable = this.IsEnabledMessageCompanion.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.ColorUtilsCompanion.onNext(t);
                    try {
                        Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.FlutterError.apply(t), "The itemTimeoutIndicator returned a null Publisher.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, timeoutConsumer)) {
                            publisher.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.ColorUtils.get().cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.ColorUtilsCompanion.onError(th);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion.dispose();
                this.ColorUtilsCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.IsEnabledMessageCompanion.dispose();
                this.ColorUtilsCompanion.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        public final void IsEnabledMessage(long j) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
                this.ColorUtilsCompanion.onError(new TimeoutException());
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeout.TimeoutSelectorSupport
        public final void ColorUtils(long j, Throwable th) {
            if (compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
                this.ColorUtilsCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
            this.IsEnabledMessageCompanion.dispose();
        }
    }

    static final class TimeoutFallbackSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T>, TimeoutSelectorSupport {
        long ColorUtils;
        Publisher<? extends T> ColorUtilsCompanion;
        final AtomicLong FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        final Function<? super T, ? extends Publisher<?>> IsEnabledMessageCompanion;
        final AtomicReference<Subscription> ToggleMessage;
        final SequentialDisposable ToggleMessageCompanion;

        TimeoutFallbackSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends Publisher<?>> function, Publisher<? extends T> publisher) {
            super(true);
            this.IsEnabledMessage = subscriber;
            this.IsEnabledMessageCompanion = function;
            this.ToggleMessageCompanion = new SequentialDisposable();
            this.ToggleMessage = new AtomicReference<>();
            this.ColorUtilsCompanion = publisher;
            this.FlutterError = new AtomicLong();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.ToggleMessage, subscription)) {
                ColorUtils(subscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            long j = this.FlutterError.get();
            if (j != Long.MAX_VALUE) {
                long j2 = j + 1;
                if (this.FlutterError.compareAndSet(j, j2)) {
                    Disposable disposable = this.ToggleMessageCompanion.get();
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.ColorUtils++;
                    this.IsEnabledMessage.onNext(t);
                    try {
                        Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(t), "The itemTimeoutIndicator returned a null Publisher.");
                        TimeoutConsumer timeoutConsumer = new TimeoutConsumer(j2, this);
                        if (DisposableHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, timeoutConsumer)) {
                            publisher.subscribe(timeoutConsumer);
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.ToggleMessage.get().cancel();
                        this.FlutterError.getAndSet(Long.MAX_VALUE);
                        this.IsEnabledMessage.onError(th);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.ToggleMessageCompanion.dispose();
                this.IsEnabledMessage.onError(th);
                this.ToggleMessageCompanion.dispose();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                this.ToggleMessageCompanion.dispose();
                this.IsEnabledMessage.onComplete();
                this.ToggleMessageCompanion.dispose();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeoutTimed.TimeoutSupport
        public final void IsEnabledMessage(long j) {
            if (this.FlutterError.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.IsEnabledMessage(this.ToggleMessage);
                Publisher<? extends T> publisher = this.ColorUtilsCompanion;
                this.ColorUtilsCompanion = null;
                long j2 = this.ColorUtils;
                if (j2 != 0) {
                    ColorUtils(j2);
                }
                publisher.subscribe(new FlowableTimeoutTimed.FallbackSubscriber(this.IsEnabledMessage, this));
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableTimeout.TimeoutSelectorSupport
        public final void ColorUtils(long j, Throwable th) {
            if (this.FlutterError.compareAndSet(j, Long.MAX_VALUE)) {
                SubscriptionHelper.IsEnabledMessage(this.ToggleMessage);
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.subscriptions.SubscriptionArbiter, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.ToggleMessageCompanion.dispose();
        }
    }

    static final class TimeoutConsumer extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
        final long ColorUtils;
        final TimeoutSelectorSupport FlutterError;

        TimeoutConsumer(long j, TimeoutSelectorSupport timeoutSelectorSupport) {
            this.ColorUtils = j;
            this.FlutterError = timeoutSelectorSupport;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            Subscription subscription = (Subscription) get();
            if (subscription != SubscriptionHelper.CANCELLED) {
                subscription.cancel();
                lazySet(SubscriptionHelper.CANCELLED);
                this.FlutterError.IsEnabledMessage(this.ColorUtils);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.FlutterError.ColorUtils(this.ColorUtils, th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.FlutterError.IsEnabledMessage(this.ColorUtils);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }
    }
}
