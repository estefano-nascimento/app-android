package io.reactivex.internal.operators.flowable;

import defpackage.ColorUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableGroupJoin;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {
    final BiFunction<? super TLeft, ? super TRight, ? extends R> ColorUtils;
    final Function<? super TRight, ? extends Publisher<TRightEnd>> ColorUtilsCompanion;
    final Publisher<? extends TRight> FlutterError;
    final Function<? super TLeft, ? extends Publisher<TLeftEnd>> IsEnabledMessage;

    public FlowableJoin(Flowable<TLeft> flowable, Publisher<? extends TRight> publisher, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
        super(flowable);
        this.FlutterError = publisher;
        this.IsEnabledMessage = function;
        this.ColorUtilsCompanion = function2;
        this.ColorUtils = biFunction;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        JoinSubscription joinSubscription = new JoinSubscription(subscriber, this.IsEnabledMessage, this.ColorUtilsCompanion, this.ColorUtils);
        subscriber.onSubscribe(joinSubscription);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, true);
        joinSubscription.WakelockPlusApiCompanion.ColorUtilsCompanion(leftRightSubscriber);
        FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber2 = new FlowableGroupJoin.LeftRightSubscriber(joinSubscription, false);
        joinSubscription.WakelockPlusApiCompanion.ColorUtilsCompanion(leftRightSubscriber2);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) leftRightSubscriber);
        this.FlutterError.subscribe(leftRightSubscriber2);
    }

    static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, FlowableGroupJoin.JoinSupport {
        volatile boolean ToggleMessage;
        final Function<? super TLeft, ? extends Publisher<TLeftEnd>> ToggleMessageCompanion;
        final Subscriber<? super R> WakelockPlusApi;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        final BiFunction<? super TLeft, ? super TRight, ? extends R> WakelockPlusApiCompanioncodec2;
        int _BOUNDARY;
        final Function<? super TRight, ? extends Publisher<TRightEnd>> _CREATION;
        static final Integer ColorUtils = 1;
        static final Integer IsEnabledMessage = 2;
        static final Integer FlutterError = 3;
        static final Integer IsEnabledMessageCompanion = 4;
        final AtomicLong WakelockPlusApiCompanionExternalSyntheticLambda1 = new AtomicLong();
        final CompositeDisposable WakelockPlusApiCompanion = new CompositeDisposable();
        final SpscLinkedArrayQueue<Object> ArtificialStackFrames = new SpscLinkedArrayQueue<>(Flowable.bufferSize());
        final Map<Integer, TLeft> WakelockPlusApiCodec = new LinkedHashMap();
        final Map<Integer, TRight> CoroutineDebuggingKt = new LinkedHashMap();
        final AtomicReference<Throwable> Messages_gKt = new AtomicReference<>();
        final AtomicInteger ColorUtilsCompanion = new AtomicInteger(2);

        JoinSubscription(Subscriber<? super R> subscriber, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super TRight, ? extends R> biFunction) {
            this.WakelockPlusApi = subscriber;
            this.ToggleMessageCompanion = function;
            this._CREATION = function2;
            this.WakelockPlusApiCompanioncodec2 = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            this.WakelockPlusApiCompanion.dispose();
            if (getAndIncrement() == 0) {
                this.ArtificialStackFrames.clear();
            }
        }

        private void IsEnabledMessageCompanion(Subscriber<?> subscriber) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.Messages_gKt);
            this.WakelockPlusApiCodec.clear();
            this.CoroutineDebuggingKt.clear();
            subscriber.onError(thColorUtils);
        }

        private void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ArtificialStackFrames;
            Subscriber<? super R> subscriber = this.WakelockPlusApi;
            boolean z = true;
            int iAddAndGet = 1;
            while (!this.ToggleMessage) {
                if (this.Messages_gKt.get() != null) {
                    spscLinkedArrayQueue.clear();
                    this.WakelockPlusApiCompanion.dispose();
                    IsEnabledMessageCompanion(subscriber);
                    return;
                }
                boolean z2 = this.ColorUtilsCompanion.get() == 0 ? z : false;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z3 = num == null ? z : false;
                if (z2 && z3) {
                    this.WakelockPlusApiCodec.clear();
                    this.CoroutineDebuggingKt.clear();
                    this.WakelockPlusApiCompanion.dispose();
                    subscriber.onComplete();
                    return;
                }
                if (!z3) {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == ColorUtils) {
                        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i + 1;
                        this.WakelockPlusApiCodec.put(Integer.valueOf(i), (TLeft) objPoll);
                        try {
                            Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.ToggleMessageCompanion.apply(objPoll), "The leftEnd returned a null Publisher");
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber = new FlowableGroupJoin.LeftRightEndSubscriber(this, z, i);
                            this.WakelockPlusApiCompanion.ColorUtilsCompanion(leftRightEndSubscriber);
                            publisher.subscribe(leftRightEndSubscriber);
                            if (this.Messages_gKt.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.WakelockPlusApiCompanion.dispose();
                                IsEnabledMessageCompanion(subscriber);
                                return;
                            }
                            long j = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get();
                            Iterator<TRight> it = this.CoroutineDebuggingKt.values().iterator();
                            long j2 = 0;
                            while (it.hasNext()) {
                                try {
                                    ColorUtils colorUtils = (Object) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2.apply(objPoll, it.next()), "The resultSelector returned a null value");
                                    if (j2 != j) {
                                        subscriber.onNext(colorUtils);
                                        j2++;
                                    } else {
                                        ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        spscLinkedArrayQueue.clear();
                                        this.WakelockPlusApiCompanion.dispose();
                                        IsEnabledMessageCompanion(subscriber);
                                        return;
                                    }
                                } catch (Throwable th) {
                                    Exceptions.ColorUtils(th);
                                    ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th);
                                    spscLinkedArrayQueue.clear();
                                    this.WakelockPlusApiCompanion.dispose();
                                    IsEnabledMessageCompanion(subscriber);
                                    return;
                                }
                            }
                            if (j2 != 0) {
                                BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, j2);
                            }
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th2);
                            spscLinkedArrayQueue.clear();
                            this.WakelockPlusApiCompanion.dispose();
                            IsEnabledMessageCompanion(subscriber);
                            return;
                        }
                    } else if (num == IsEnabledMessage) {
                        int i2 = this._BOUNDARY;
                        this._BOUNDARY = i2 + 1;
                        this.CoroutineDebuggingKt.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            Publisher publisher2 = (Publisher) ObjectHelper.ColorUtils(this._CREATION.apply(objPoll), "The rightEnd returned a null Publisher");
                            FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber2 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, i2);
                            this.WakelockPlusApiCompanion.ColorUtilsCompanion(leftRightEndSubscriber2);
                            publisher2.subscribe(leftRightEndSubscriber2);
                            if (this.Messages_gKt.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.WakelockPlusApiCompanion.dispose();
                                IsEnabledMessageCompanion(subscriber);
                                return;
                            }
                            long j3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get();
                            Iterator<TLeft> it2 = this.WakelockPlusApiCodec.values().iterator();
                            long j4 = 0;
                            while (it2.hasNext()) {
                                try {
                                    ColorUtils colorUtils2 = (Object) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2.apply(it2.next(), objPoll), "The resultSelector returned a null value");
                                    if (j4 != j3) {
                                        subscriber.onNext(colorUtils2);
                                        j4++;
                                    } else {
                                        ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, new MissingBackpressureException("Could not emit value due to lack of requests"));
                                        spscLinkedArrayQueue.clear();
                                        this.WakelockPlusApiCompanion.dispose();
                                        IsEnabledMessageCompanion(subscriber);
                                        return;
                                    }
                                } catch (Throwable th3) {
                                    Exceptions.ColorUtils(th3);
                                    ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th3);
                                    spscLinkedArrayQueue.clear();
                                    this.WakelockPlusApiCompanion.dispose();
                                    IsEnabledMessageCompanion(subscriber);
                                    return;
                                }
                            }
                            if (j4 != 0) {
                                BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, j4);
                            }
                        } catch (Throwable th4) {
                            Exceptions.ColorUtils(th4);
                            ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th4);
                            spscLinkedArrayQueue.clear();
                            this.WakelockPlusApiCompanion.dispose();
                            IsEnabledMessageCompanion(subscriber);
                            return;
                        }
                    } else if (num == FlutterError) {
                        FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber3 = (FlowableGroupJoin.LeftRightEndSubscriber) objPoll;
                        this.WakelockPlusApiCodec.remove(Integer.valueOf(leftRightEndSubscriber3.IsEnabledMessageCompanion));
                        if (this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(leftRightEndSubscriber3)) {
                            leftRightEndSubscriber3.dispose();
                        }
                    } else if (num == IsEnabledMessageCompanion) {
                        FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber4 = (FlowableGroupJoin.LeftRightEndSubscriber) objPoll;
                        this.CoroutineDebuggingKt.remove(Integer.valueOf(leftRightEndSubscriber4.IsEnabledMessageCompanion));
                        if (this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(leftRightEndSubscriber4)) {
                            leftRightEndSubscriber4.dispose();
                        }
                    }
                    z = true;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            spscLinkedArrayQueue.clear();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void ColorUtils(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                this.ColorUtilsCompanion.decrementAndGet();
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void ColorUtils(FlowableGroupJoin.LeftRightSubscriber leftRightSubscriber) {
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(leftRightSubscriber);
            this.ColorUtilsCompanion.decrementAndGet();
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void FlutterError(boolean z, Object obj) {
            synchronized (this) {
                this.ArtificialStackFrames.IsEnabledMessage(z ? ColorUtils : IsEnabledMessage, obj);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void ColorUtils(boolean z, FlowableGroupJoin.LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.ArtificialStackFrames.IsEnabledMessage(z ? FlutterError : IsEnabledMessageCompanion, leftRightEndSubscriber);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void IsEnabledMessageCompanion(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
