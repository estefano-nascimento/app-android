package io.reactivex.internal.operators.flowable;

import defpackage.ColorUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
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
public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {
    final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> ColorUtils;
    final Function<? super TLeft, ? extends Publisher<TLeftEnd>> ColorUtilsCompanion;
    final Publisher<? extends TRight> FlutterError;
    final Function<? super TRight, ? extends Publisher<TRightEnd>> IsEnabledMessage;

    interface JoinSupport {
        void ColorUtils(LeftRightSubscriber leftRightSubscriber);

        void ColorUtils(Throwable th);

        void ColorUtils(boolean z, LeftRightEndSubscriber leftRightEndSubscriber);

        void FlutterError(boolean z, Object obj);

        void IsEnabledMessageCompanion(Throwable th);
    }

    public FlowableGroupJoin(Flowable<TLeft> flowable, Publisher<? extends TRight> publisher, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> biFunction) {
        super(flowable);
        this.FlutterError = publisher;
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessage = function2;
        this.ColorUtils = biFunction;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        GroupJoinSubscription groupJoinSubscription = new GroupJoinSubscription(subscriber, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils);
        subscriber.onSubscribe(groupJoinSubscription);
        LeftRightSubscriber leftRightSubscriber = new LeftRightSubscriber(groupJoinSubscription, true);
        groupJoinSubscription.WakelockPlusApi.ColorUtilsCompanion(leftRightSubscriber);
        LeftRightSubscriber leftRightSubscriber2 = new LeftRightSubscriber(groupJoinSubscription, false);
        groupJoinSubscription.WakelockPlusApi.ColorUtilsCompanion(leftRightSubscriber2);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) leftRightSubscriber);
        this.FlutterError.subscribe(leftRightSubscriber2);
    }

    static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, JoinSupport {
        int ICustomTabsCallback;
        final Function<? super TLeft, ? extends Publisher<TLeftEnd>> Messages_gKt;
        volatile boolean ToggleMessage;
        final Subscriber<? super R> ToggleMessageCompanion;
        final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> WakelockPlusApiCodec;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        final Function<? super TRight, ? extends Publisher<TRightEnd>> _BOUNDARY;
        static final Integer ColorUtilsCompanion = 1;
        static final Integer ColorUtils = 2;
        static final Integer IsEnabledMessage = 3;
        static final Integer IsEnabledMessageCompanion = 4;
        final AtomicLong WakelockPlusApiCompanioncodec2 = new AtomicLong();
        final CompositeDisposable WakelockPlusApi = new CompositeDisposable();
        final SpscLinkedArrayQueue<Object> WakelockPlusApiCompanionExternalSyntheticLambda1 = new SpscLinkedArrayQueue<>(Flowable.bufferSize());
        final Map<Integer, UnicastProcessor<TRight>> ArtificialStackFrames = new LinkedHashMap();
        final Map<Integer, TRight> ICustomTabsCallbackDefault = new LinkedHashMap();
        final AtomicReference<Throwable> WakelockPlusApiCompanion = new AtomicReference<>();
        final AtomicInteger FlutterError = new AtomicInteger(2);

        GroupJoinSubscription(Subscriber<? super R> subscriber, Function<? super TLeft, ? extends Publisher<TLeftEnd>> function, Function<? super TRight, ? extends Publisher<TRightEnd>> function2, BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> biFunction) {
            this.ToggleMessageCompanion = subscriber;
            this.Messages_gKt = function;
            this._BOUNDARY = function2;
            this.WakelockPlusApiCodec = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            this.WakelockPlusApi.dispose();
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
            }
        }

        private void IsEnabledMessage(Subscriber<?> subscriber) {
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.WakelockPlusApiCompanion);
            Iterator<UnicastProcessor<TRight>> it = this.ArtificialStackFrames.values().iterator();
            while (it.hasNext()) {
                it.next().onError(thColorUtils);
            }
            this.ArtificialStackFrames.clear();
            this.ICustomTabsCallbackDefault.clear();
            subscriber.onError(thColorUtils);
        }

        private void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Subscriber<? super R> subscriber = this.ToggleMessageCompanion;
            int iAddAndGet = 1;
            while (!this.ToggleMessage) {
                if (this.WakelockPlusApiCompanion.get() != null) {
                    spscLinkedArrayQueue.clear();
                    this.WakelockPlusApi.dispose();
                    IsEnabledMessage(subscriber);
                    return;
                }
                boolean z = this.FlutterError.get() == 0;
                Integer num = (Integer) spscLinkedArrayQueue.poll();
                boolean z2 = num == null;
                if (z && z2) {
                    Iterator<UnicastProcessor<TRight>> it = this.ArtificialStackFrames.values().iterator();
                    while (it.hasNext()) {
                        it.next().onComplete();
                    }
                    this.ArtificialStackFrames.clear();
                    this.ICustomTabsCallbackDefault.clear();
                    this.WakelockPlusApi.dispose();
                    subscriber.onComplete();
                    return;
                }
                if (!z2) {
                    Object objPoll = spscLinkedArrayQueue.poll();
                    if (num == ColorUtilsCompanion) {
                        UnicastProcessor unicastProcessorColorUtils = UnicastProcessor.ColorUtils();
                        int i = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i + 1;
                        this.ArtificialStackFrames.put(Integer.valueOf(i), (UnicastProcessor<TRight>) unicastProcessorColorUtils);
                        try {
                            Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.Messages_gKt.apply(objPoll), "The leftEnd returned a null Publisher");
                            LeftRightEndSubscriber leftRightEndSubscriber = new LeftRightEndSubscriber(this, true, i);
                            this.WakelockPlusApi.ColorUtilsCompanion(leftRightEndSubscriber);
                            publisher.subscribe(leftRightEndSubscriber);
                            if (this.WakelockPlusApiCompanion.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.WakelockPlusApi.dispose();
                                IsEnabledMessage(subscriber);
                                return;
                            }
                            try {
                                ColorUtils colorUtils = (Object) ObjectHelper.ColorUtils(this.WakelockPlusApiCodec.apply(objPoll, unicastProcessorColorUtils), "The resultSelector returned a null value");
                                if (this.WakelockPlusApiCompanioncodec2.get() != 0) {
                                    subscriber.onNext(colorUtils);
                                    BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, 1L);
                                    Iterator<TRight> it2 = this.ICustomTabsCallbackDefault.values().iterator();
                                    while (it2.hasNext()) {
                                        unicastProcessorColorUtils.onNext(it2.next());
                                    }
                                } else {
                                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Could not emit value due to lack of requests");
                                    Exceptions.ColorUtils(missingBackpressureException);
                                    ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, missingBackpressureException);
                                    spscLinkedArrayQueue.clear();
                                    this.WakelockPlusApi.dispose();
                                    IsEnabledMessage(subscriber);
                                    return;
                                }
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th);
                                spscLinkedArrayQueue.clear();
                                this.WakelockPlusApi.dispose();
                                IsEnabledMessage(subscriber);
                                return;
                            }
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th2);
                            spscLinkedArrayQueue.clear();
                            this.WakelockPlusApi.dispose();
                            IsEnabledMessage(subscriber);
                            return;
                        }
                    } else if (num == ColorUtils) {
                        int i2 = this.ICustomTabsCallback;
                        this.ICustomTabsCallback = i2 + 1;
                        this.ICustomTabsCallbackDefault.put(Integer.valueOf(i2), (TRight) objPoll);
                        try {
                            Publisher publisher2 = (Publisher) ObjectHelper.ColorUtils(this._BOUNDARY.apply(objPoll), "The rightEnd returned a null Publisher");
                            LeftRightEndSubscriber leftRightEndSubscriber2 = new LeftRightEndSubscriber(this, false, i2);
                            this.WakelockPlusApi.ColorUtilsCompanion(leftRightEndSubscriber2);
                            publisher2.subscribe(leftRightEndSubscriber2);
                            if (this.WakelockPlusApiCompanion.get() != null) {
                                spscLinkedArrayQueue.clear();
                                this.WakelockPlusApi.dispose();
                                IsEnabledMessage(subscriber);
                                return;
                            } else {
                                Iterator<UnicastProcessor<TRight>> it3 = this.ArtificialStackFrames.values().iterator();
                                while (it3.hasNext()) {
                                    it3.next().onNext(objPoll);
                                }
                            }
                        } catch (Throwable th3) {
                            Exceptions.ColorUtils(th3);
                            ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th3);
                            spscLinkedArrayQueue.clear();
                            this.WakelockPlusApi.dispose();
                            IsEnabledMessage(subscriber);
                            return;
                        }
                    } else if (num == IsEnabledMessage) {
                        LeftRightEndSubscriber leftRightEndSubscriber3 = (LeftRightEndSubscriber) objPoll;
                        UnicastProcessor<TRight> unicastProcessorRemove = this.ArtificialStackFrames.remove(Integer.valueOf(leftRightEndSubscriber3.IsEnabledMessageCompanion));
                        if (this.WakelockPlusApi.IsEnabledMessageCompanion(leftRightEndSubscriber3)) {
                            leftRightEndSubscriber3.dispose();
                        }
                        if (unicastProcessorRemove != null) {
                            unicastProcessorRemove.onComplete();
                        }
                    } else if (num == IsEnabledMessageCompanion) {
                        LeftRightEndSubscriber leftRightEndSubscriber4 = (LeftRightEndSubscriber) objPoll;
                        this.ICustomTabsCallbackDefault.remove(Integer.valueOf(leftRightEndSubscriber4.IsEnabledMessageCompanion));
                        if (this.WakelockPlusApi.IsEnabledMessageCompanion(leftRightEndSubscriber4)) {
                            leftRightEndSubscriber4.dispose();
                        }
                    }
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
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                this.FlutterError.decrementAndGet();
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void ColorUtils(LeftRightSubscriber leftRightSubscriber) {
            this.WakelockPlusApi.IsEnabledMessageCompanion(leftRightSubscriber);
            this.FlutterError.decrementAndGet();
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void FlutterError(boolean z, Object obj) {
            synchronized (this) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(z ? ColorUtilsCompanion : ColorUtils, obj);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void ColorUtils(boolean z, LeftRightEndSubscriber leftRightEndSubscriber) {
            synchronized (this) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(z ? IsEnabledMessage : IsEnabledMessageCompanion, leftRightEndSubscriber);
            }
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableGroupJoin.JoinSupport
        public final void IsEnabledMessageCompanion(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                FlutterError();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    static final class LeftRightSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
        final boolean ColorUtils;
        final JoinSupport FlutterError;

        LeftRightSubscriber(JoinSupport joinSupport, boolean z) {
            this.FlutterError = joinSupport;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            this.FlutterError.FlutterError(this.ColorUtils, obj);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.ColorUtils(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.ColorUtils(this);
        }
    }

    static final class LeftRightEndSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
        final boolean FlutterError;
        final JoinSupport IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        LeftRightEndSubscriber(JoinSupport joinSupport, boolean z, int i) {
            this.IsEnabledMessage = joinSupport;
            this.FlutterError = z;
            this.IsEnabledMessageCompanion = i;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            if (SubscriptionHelper.IsEnabledMessage(this)) {
                this.IsEnabledMessage.ColorUtils(this.FlutterError, this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage.ColorUtils(this.FlutterError, this);
        }
    }
}
