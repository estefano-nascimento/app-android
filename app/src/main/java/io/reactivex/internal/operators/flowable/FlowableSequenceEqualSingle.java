package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.operators.flowable.FlowableSequenceEqual;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSequenceEqualSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {
    final int ColorUtils;
    final Publisher<? extends T> ColorUtilsCompanion;
    final Publisher<? extends T> IsEnabledMessage;
    final BiPredicate<? super T, ? super T> IsEnabledMessageCompanion;

    public FlowableSequenceEqualSingle(Publisher<? extends T> publisher, Publisher<? extends T> publisher2, BiPredicate<? super T, ? super T> biPredicate, int i) {
        this.ColorUtilsCompanion = publisher;
        this.IsEnabledMessage = publisher2;
        this.IsEnabledMessageCompanion = biPredicate;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.ColorUtils, this.IsEnabledMessageCompanion);
        singleObserver.onSubscribe(equalCoordinator);
        Publisher<? extends T> publisher = this.ColorUtilsCompanion;
        Publisher<? extends T> publisher2 = this.IsEnabledMessage;
        publisher.subscribe(equalCoordinator.ColorUtils);
        publisher2.subscribe(equalCoordinator.IsEnabledMessageCompanion);
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<Boolean> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSequenceEqual(this.ColorUtilsCompanion, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils));
    }

    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable, FlowableSequenceEqual.EqualCoordinatorHelper {
        final FlowableSequenceEqual.EqualSubscriber<T> ColorUtils;
        final BiPredicate<? super T, ? super T> ColorUtilsCompanion;
        final SingleObserver<? super Boolean> FlutterError;
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final FlowableSequenceEqual.EqualSubscriber<T> IsEnabledMessageCompanion;
        T Messages_gKt;
        T ToggleMessage;

        EqualCoordinator(SingleObserver<? super Boolean> singleObserver, int i, BiPredicate<? super T, ? super T> biPredicate) {
            this.FlutterError = singleObserver;
            this.ColorUtilsCompanion = biPredicate;
            this.ColorUtils = new FlowableSequenceEqual.EqualSubscriber<>(this, i);
            this.IsEnabledMessageCompanion = new FlowableSequenceEqual.EqualSubscriber<>(this, i);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        public final void IsEnabledMessage() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                SimpleQueue<T> simpleQueue = this.ColorUtils.WakelockPlusApiCompanion;
                SimpleQueue<T> simpleQueue2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                if (simpleQueue != null && simpleQueue2 != null) {
                    while (!isDisposed()) {
                        if (this.IsEnabledMessage.get() != null) {
                            ColorUtils();
                            this.FlutterError.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                            return;
                        }
                        boolean z = this.ColorUtils.IsEnabledMessageCompanion;
                        T tPoll = this.ToggleMessage;
                        if (tPoll == null) {
                            try {
                                tPoll = simpleQueue.poll();
                                this.ToggleMessage = tPoll;
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                ColorUtils();
                                ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th);
                                this.FlutterError.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                return;
                            }
                        }
                        boolean z2 = tPoll == null;
                        boolean z3 = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
                        T tPoll2 = this.Messages_gKt;
                        if (tPoll2 == null) {
                            try {
                                tPoll2 = simpleQueue2.poll();
                                this.Messages_gKt = tPoll2;
                            } catch (Throwable th2) {
                                Exceptions.ColorUtils(th2);
                                ColorUtils();
                                ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th2);
                                this.FlutterError.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                return;
                            }
                        }
                        boolean z4 = tPoll2 == null;
                        if (z && z3 && z2 && z4) {
                            this.FlutterError.onSuccess(Boolean.TRUE);
                            return;
                        }
                        if (z && z3 && z2 != z4) {
                            ColorUtils();
                            this.FlutterError.onSuccess(Boolean.FALSE);
                            return;
                        }
                        if (!z2 && !z4) {
                            try {
                                if (!this.ColorUtilsCompanion.IsEnabledMessage(tPoll, tPoll2)) {
                                    ColorUtils();
                                    this.FlutterError.onSuccess(Boolean.FALSE);
                                    return;
                                } else {
                                    this.ToggleMessage = null;
                                    this.Messages_gKt = null;
                                    this.ColorUtils.ColorUtils();
                                    this.IsEnabledMessageCompanion.ColorUtils();
                                }
                            } catch (Throwable th3) {
                                Exceptions.ColorUtils(th3);
                                ColorUtils();
                                ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th3);
                                this.FlutterError.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                return;
                            }
                        }
                    }
                    SimpleQueue<T> simpleQueue3 = this.ColorUtils.WakelockPlusApiCompanion;
                    if (simpleQueue3 != null) {
                        simpleQueue3.clear();
                    }
                    SimpleQueue<T> simpleQueue4 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                    if (simpleQueue4 != null) {
                        simpleQueue4.clear();
                        return;
                    }
                    return;
                }
                if (isDisposed()) {
                    SimpleQueue<T> simpleQueue5 = this.ColorUtils.WakelockPlusApiCompanion;
                    if (simpleQueue5 != null) {
                        simpleQueue5.clear();
                    }
                    SimpleQueue<T> simpleQueue6 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                    if (simpleQueue6 != null) {
                        simpleQueue6.clear();
                        return;
                    }
                    return;
                }
                if (this.IsEnabledMessage.get() != null) {
                    ColorUtils();
                    this.FlutterError.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        private void ColorUtils() {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
            SimpleQueue<T> simpleQueue = this.ColorUtils.WakelockPlusApiCompanion;
            if (simpleQueue != null) {
                simpleQueue.clear();
            }
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            SimpleQueue<T> simpleQueue2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
            if (simpleQueue2 != null) {
                simpleQueue2.clear();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
            SubscriptionHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            if (getAndIncrement() == 0) {
                SimpleQueue<T> simpleQueue = this.ColorUtils.WakelockPlusApiCompanion;
                if (simpleQueue != null) {
                    simpleQueue.clear();
                }
                SimpleQueue<T> simpleQueue2 = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                if (simpleQueue2 != null) {
                    simpleQueue2.clear();
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableSequenceEqual.EqualCoordinatorHelper
        public final void IsEnabledMessage(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                IsEnabledMessage();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
