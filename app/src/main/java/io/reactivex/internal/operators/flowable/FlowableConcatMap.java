package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatMap<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final int ColorUtils;
    final ErrorMode ColorUtilsCompanion;
    final Function<? super T, ? extends Publisher<? extends R>> IsEnabledMessage;

    interface ConcatMapSupport<T> {
        void ColorUtils();

        void IsEnabledMessageCompanion(T t);

        void IsEnabledMessageCompanion(Throwable th);
    }

    public FlowableConcatMap(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends R>> function, int i, ErrorMode errorMode) {
        super(flowable);
        this.IsEnabledMessage = function;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = errorMode;
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.FlowableConcatMap$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[ErrorMode.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[ErrorMode.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[ErrorMode.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static <T, R> Subscriber<T> IsEnabledMessage(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, ErrorMode errorMode) {
        int i2 = AnonymousClass1.ColorUtilsCompanion[errorMode.ordinal()];
        if (i2 == 1) {
            return new ConcatMapDelayed(subscriber, function, i, false);
        }
        if (i2 == 2) {
            return new ConcatMapDelayed(subscriber, function, i, true);
        }
        return new ConcatMapImmediate(subscriber, function, i);
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        if (FlowableScalarXMap.ColorUtils(this.IsEnabledMessageCompanion, subscriber, this.IsEnabledMessage)) {
            return;
        }
        this.IsEnabledMessageCompanion.subscribe(IsEnabledMessage(subscriber, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion));
    }

    static abstract class BaseConcatMapSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, ConcatMapSupport<R>, Subscription {
        int ArtificialStackFrames;
        volatile boolean ColorUtils;
        int ColorUtilsCompanion;
        volatile boolean FlutterError;
        volatile boolean IsEnabledMessageCompanion;
        final int Messages_gKt;
        SimpleQueue<T> ToggleMessage;
        final int ToggleMessageCompanion;
        final Function<? super T, ? extends Publisher<? extends R>> WakelockPlusApi;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda0;
        final ConcatMapInner<R> WakelockPlusApiCompanion = new ConcatMapInner<>(this);
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();

        abstract void FlutterError();

        abstract void IsEnabledMessage();

        BaseConcatMapSubscriber(Function<? super T, ? extends Publisher<? extends R>> function, int i) {
            this.WakelockPlusApi = function;
            this.Messages_gKt = i;
            this.ToggleMessageCompanion = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.ArtificialStackFrames = iColorUtilsCompanion;
                        this.ToggleMessage = queueSubscription;
                        this.ColorUtils = true;
                        FlutterError();
                        IsEnabledMessage();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ArtificialStackFrames = iColorUtilsCompanion;
                        this.ToggleMessage = queueSubscription;
                        FlutterError();
                        subscription.request(this.Messages_gKt);
                        return;
                    }
                }
                this.ToggleMessage = new SpscArrayQueue(this.Messages_gKt);
                FlutterError();
                subscription.request(this.Messages_gKt);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ArtificialStackFrames != 2 && !this.ToggleMessage.offer(t)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                onError(new IllegalStateException("Queue full?!"));
            } else {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils = true;
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        public final void ColorUtils() {
            this.IsEnabledMessageCompanion = false;
            IsEnabledMessage();
        }
    }

    static final class ConcatMapImmediate<T, R> extends BaseConcatMapSubscriber<T, R> {
        final Subscriber<? super R> WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicInteger WakelockPlusApiCompanioncodec2;

        ConcatMapImmediate(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i) {
            super(function, i);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = subscriber;
            this.WakelockPlusApiCompanioncodec2 = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        final void FlutterError() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.onSubscribe(this);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                this.WakelockPlusApiCompanion.cancel();
                if (getAndIncrement() == 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        public final void IsEnabledMessageCompanion(R r) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.onNext(r);
                if (compareAndSet(1, 0)) {
                    return;
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        public final void IsEnabledMessageCompanion(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                if (getAndIncrement() == 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.WakelockPlusApiCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.WakelockPlusApiCompanion.cancel();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        final void IsEnabledMessage() {
            if (this.WakelockPlusApiCompanioncodec2.getAndIncrement() == 0) {
                while (!this.FlutterError) {
                    if (!this.IsEnabledMessageCompanion) {
                        boolean z = this.ColorUtils;
                        try {
                            T tPoll = this.ToggleMessage.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                this.WakelockPlusApiCompanionExternalSyntheticLambda1.onComplete();
                                return;
                            }
                            if (!z2) {
                                try {
                                    Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(tPoll), "The mapper returned a null Publisher");
                                    if (this.ArtificialStackFrames != 1) {
                                        int i = this.ColorUtilsCompanion + 1;
                                        if (i == this.ToggleMessageCompanion) {
                                            this.ColorUtilsCompanion = 0;
                                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.request(i);
                                        } else {
                                            this.ColorUtilsCompanion = i;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            Object objCall = ((Callable) publisher).call();
                                            if (objCall == null) {
                                                continue;
                                            } else if (this.WakelockPlusApiCompanion.IsEnabledMessageCompanion()) {
                                                if (get() == 0 && compareAndSet(0, 1)) {
                                                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.onNext(objCall);
                                                    if (!compareAndSet(1, 0)) {
                                                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                                        return;
                                                    }
                                                }
                                            } else {
                                                this.IsEnabledMessageCompanion = true;
                                                this.WakelockPlusApiCompanion.ColorUtils(new WeakScalarSubscription(objCall, this.WakelockPlusApiCompanion));
                                            }
                                        } catch (Throwable th) {
                                            Exceptions.ColorUtils(th);
                                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                                            ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th);
                                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                            return;
                                        }
                                    } else {
                                        this.IsEnabledMessageCompanion = true;
                                        publisher.subscribe(this.WakelockPlusApiCompanion);
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.ColorUtils(th2);
                                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                                    ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th2);
                                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.ColorUtils(th3);
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                            ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th3);
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                            return;
                        }
                    }
                    if (this.WakelockPlusApiCompanioncodec2.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    static final class WeakScalarSubscription<T> implements Subscription {
        boolean ColorUtils;
        final Subscriber<? super T> FlutterError;
        final T IsEnabledMessage;

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
        }

        WeakScalarSubscription(T t, Subscriber<? super T> subscriber) {
            this.IsEnabledMessage = t;
            this.FlutterError = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (j <= 0 || this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            Subscriber<? super T> subscriber = this.FlutterError;
            subscriber.onNext(this.IsEnabledMessage);
            subscriber.onComplete();
        }
    }

    static final class ConcatMapDelayed<T, R> extends BaseConcatMapSubscriber<T, R> {
        final boolean WakelockPlusApiCodec;
        final Subscriber<? super R> WakelockPlusApiCompanioncodec2;

        ConcatMapDelayed(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function, int i, boolean z) {
            super(function, i);
            this.WakelockPlusApiCompanioncodec2 = subscriber;
            this.WakelockPlusApiCodec = z;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        final void FlutterError() {
            this.WakelockPlusApiCompanioncodec2.onSubscribe(this);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                this.ColorUtils = true;
                IsEnabledMessage();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        public final void IsEnabledMessageCompanion(R r) {
            this.WakelockPlusApiCompanioncodec2.onNext(r);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.ConcatMapSupport
        public final void IsEnabledMessageCompanion(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                if (!this.WakelockPlusApiCodec) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                    this.ColorUtils = true;
                }
                this.IsEnabledMessageCompanion = false;
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.WakelockPlusApiCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.WakelockPlusApiCompanion.cancel();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableConcatMap.BaseConcatMapSubscriber
        final void IsEnabledMessage() {
            Object objCall;
            if (getAndIncrement() == 0) {
                while (!this.FlutterError) {
                    if (!this.IsEnabledMessageCompanion) {
                        boolean z = this.ColorUtils;
                        if (z && !this.WakelockPlusApiCodec && this.IsEnabledMessage.get() != null) {
                            this.WakelockPlusApiCompanioncodec2.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                            return;
                        }
                        try {
                            T tPoll = this.ToggleMessage.poll();
                            boolean z2 = tPoll == null;
                            if (z && z2) {
                                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessage);
                                if (thColorUtils != null) {
                                    this.WakelockPlusApiCompanioncodec2.onError(thColorUtils);
                                    return;
                                } else {
                                    this.WakelockPlusApiCompanioncodec2.onComplete();
                                    return;
                                }
                            }
                            if (!z2) {
                                try {
                                    Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(tPoll), "The mapper returned a null Publisher");
                                    if (this.ArtificialStackFrames != 1) {
                                        int i = this.ColorUtilsCompanion + 1;
                                        if (i == this.ToggleMessageCompanion) {
                                            this.ColorUtilsCompanion = 0;
                                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.request(i);
                                        } else {
                                            this.ColorUtilsCompanion = i;
                                        }
                                    }
                                    if (publisher instanceof Callable) {
                                        try {
                                            objCall = ((Callable) publisher).call();
                                        } catch (Throwable th) {
                                            Exceptions.ColorUtils(th);
                                            ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th);
                                            if (!this.WakelockPlusApiCodec) {
                                                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                                                this.WakelockPlusApiCompanioncodec2.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                                return;
                                            }
                                            objCall = null;
                                        }
                                        if (objCall == null) {
                                            continue;
                                        } else if (this.WakelockPlusApiCompanion.IsEnabledMessageCompanion()) {
                                            this.WakelockPlusApiCompanioncodec2.onNext(objCall);
                                        } else {
                                            this.IsEnabledMessageCompanion = true;
                                            this.WakelockPlusApiCompanion.ColorUtils(new WeakScalarSubscription(objCall, this.WakelockPlusApiCompanion));
                                        }
                                    } else {
                                        this.IsEnabledMessageCompanion = true;
                                        publisher.subscribe(this.WakelockPlusApiCompanion);
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.ColorUtils(th2);
                                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                                    ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th2);
                                    this.WakelockPlusApiCompanioncodec2.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.ColorUtils(th3);
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                            ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th3);
                            this.WakelockPlusApiCompanioncodec2.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }
    }

    static final class ConcatMapInner<R> extends SubscriptionArbiter implements FlowableSubscriber<R> {
        long FlutterError;
        final ConcatMapSupport<R> IsEnabledMessageCompanion;

        ConcatMapInner(ConcatMapSupport<R> concatMapSupport) {
            super(false);
            this.IsEnabledMessageCompanion = concatMapSupport;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(R r) {
            this.FlutterError++;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(r);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            long j = this.FlutterError;
            if (j != 0) {
                this.FlutterError = 0L;
                ColorUtils(j);
            }
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            long j = this.FlutterError;
            if (j != 0) {
                this.FlutterError = 0L;
                ColorUtils(j);
            }
            this.IsEnabledMessageCompanion.ColorUtils();
        }
    }
}
