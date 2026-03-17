package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatMapCompletable<T> extends Completable {
    final int ColorUtils;
    final Function<? super T, ? extends CompletableSource> FlutterError;
    final ErrorMode IsEnabledMessage;
    final Flowable<T> IsEnabledMessageCompanion;

    public FlowableConcatMapCompletable(Flowable<T> flowable, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
        this.IsEnabledMessageCompanion = flowable;
        this.FlutterError = function;
        this.IsEnabledMessage = errorMode;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ConcatMapCompletableObserver(completableObserver, this.FlutterError, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        volatile boolean IsEnabledMessage;
        final CompletableObserver IsEnabledMessageCompanion;
        final Function<? super T, ? extends CompletableSource> Messages_gKt;
        final ErrorMode ToggleMessage;
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();
        final ConcatMapInnerObserver WakelockPlusApi = new ConcatMapInnerObserver(this);
        final SimplePlainQueue<T> WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda1;

        ConcatMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
            this.IsEnabledMessageCompanion = completableObserver;
            this.Messages_gKt = function;
            this.ToggleMessage = errorMode;
            this.WakelockPlusApiCompanion = i;
            this.WakelockPlusApiCodec = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(this.WakelockPlusApiCompanion);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApiCodec.offer(t)) {
                ColorUtils();
            } else {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError = true;
            ColorUtils();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCodec.clear();
            }
        }

        final void ColorUtils() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.ColorUtilsCompanion) {
                if (!this.IsEnabledMessage) {
                    if (this.ToggleMessage == ErrorMode.BOUNDARY && this.ToggleMessageCompanion.get() != null) {
                        this.WakelockPlusApiCodec.clear();
                        this.IsEnabledMessageCompanion.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                        return;
                    }
                    boolean z = this.FlutterError;
                    T tPoll = this.WakelockPlusApiCodec.poll();
                    boolean z2 = tPoll == null;
                    if (z && z2) {
                        Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessageCompanion);
                        if (thColorUtils != null) {
                            this.IsEnabledMessageCompanion.onError(thColorUtils);
                            return;
                        } else {
                            this.IsEnabledMessageCompanion.onComplete();
                            return;
                        }
                    }
                    if (!z2) {
                        int i = this.WakelockPlusApiCompanion;
                        int i2 = i - (i >> 1);
                        int i3 = this.ColorUtils + 1;
                        if (i3 == i2) {
                            this.ColorUtils = 0;
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.request(i2);
                        } else {
                            this.ColorUtils = i3;
                        }
                        try {
                            CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.Messages_gKt.apply(tPoll), "The mapper returned a null CompletableSource");
                            this.IsEnabledMessage = true;
                            completableSource.subscribe(this.WakelockPlusApi);
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            this.WakelockPlusApiCodec.clear();
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
                            ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th);
                            this.IsEnabledMessageCompanion.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                            return;
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.WakelockPlusApiCodec.clear();
        }

        static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final ConcatMapCompletableObserver<?> ColorUtilsCompanion;

            ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.ColorUtilsCompanion = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                ConcatMapCompletableObserver<?> concatMapCompletableObserver = this.ColorUtilsCompanion;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapCompletableObserver.ToggleMessageCompanion, th)) {
                    if (concatMapCompletableObserver.ToggleMessage == ErrorMode.IMMEDIATE) {
                        concatMapCompletableObserver.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
                        Throwable thColorUtils = ExceptionHelper.ColorUtils(concatMapCompletableObserver.ToggleMessageCompanion);
                        if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                            concatMapCompletableObserver.IsEnabledMessageCompanion.onError(thColorUtils);
                        }
                        if (concatMapCompletableObserver.getAndIncrement() == 0) {
                            concatMapCompletableObserver.WakelockPlusApiCodec.clear();
                            return;
                        }
                        return;
                    }
                    concatMapCompletableObserver.IsEnabledMessage = false;
                    concatMapCompletableObserver.ColorUtils();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                ConcatMapCompletableObserver<?> concatMapCompletableObserver = this.ColorUtilsCompanion;
                concatMapCompletableObserver.IsEnabledMessage = false;
                concatMapCompletableObserver.ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                if (this.ToggleMessage != ErrorMode.IMMEDIATE) {
                    this.FlutterError = true;
                    ColorUtils();
                    return;
                }
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessageCompanion);
                if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                    this.IsEnabledMessageCompanion.onError(thColorUtils);
                }
                if (getAndIncrement() == 0) {
                    this.WakelockPlusApiCodec.clear();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
