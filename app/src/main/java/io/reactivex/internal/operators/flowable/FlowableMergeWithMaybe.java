package io.reactivex.internal.operators.flowable;

import defpackage.ColorUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableMergeWithMaybe<T> extends AbstractFlowableWithUpstream<T, T> {
    final MaybeSource<? extends T> ColorUtils;

    public FlowableMergeWithMaybe(Flowable<T> flowable, MaybeSource<? extends T> maybeSource) {
        super(flowable);
        this.ColorUtils = maybeSource;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.onSubscribe(mergeWithObserver);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) mergeWithObserver);
        this.ColorUtils.subscribe(mergeWithObserver.Messages_gKt);
    }

    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        T ArtificialStackFrames;
        final Subscriber<? super T> ColorUtils;
        int ColorUtilsCompanion;
        long IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        volatile boolean ToggleMessageCompanion;
        final int WakelockPlusApi;
        volatile int WakelockPlusApiCompanion;
        final int WakelockPlusApiCompanionExternalSyntheticLambda1;
        volatile SimplePlainQueue<T> WakelockPlusApiCompanioncodec2;
        final AtomicReference<Subscription> ToggleMessage = new AtomicReference<>();
        final OtherObserver<T> Messages_gKt = new OtherObserver<>(this);
        final AtomicThrowable FlutterError = new AtomicThrowable();
        final AtomicLong WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicLong();

        MergeWithObserver(Subscriber<? super T> subscriber) {
            this.ColorUtils = subscriber;
            int iBufferSize = Flowable.bufferSize();
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = iBufferSize;
            this.WakelockPlusApi = iBufferSize - (iBufferSize >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.IsEnabledMessage;
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() != j) {
                    SimplePlainQueue<T> simplePlainQueue = this.WakelockPlusApiCompanioncodec2;
                    if (simplePlainQueue == null || simplePlainQueue.isEmpty()) {
                        this.IsEnabledMessage = j + 1;
                        this.ColorUtils.onNext(t);
                        int i = this.ColorUtilsCompanion + 1;
                        if (i == this.WakelockPlusApi) {
                            this.ColorUtilsCompanion = 0;
                            this.ToggleMessage.get().request(i);
                        } else {
                            this.ColorUtilsCompanion = i;
                        }
                    } else {
                        simplePlainQueue.offer(t);
                    }
                } else {
                    SpscArrayQueue spscArrayQueue = this.WakelockPlusApiCompanioncodec2;
                    if (spscArrayQueue == null) {
                        spscArrayQueue = new SpscArrayQueue(Flowable.bufferSize());
                        this.WakelockPlusApiCompanioncodec2 = spscArrayQueue;
                    }
                    spscArrayQueue.offer(t);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscArrayQueue spscArrayQueue2 = this.WakelockPlusApiCompanioncodec2;
                if (spscArrayQueue2 == null) {
                    spscArrayQueue2 = new SpscArrayQueue(Flowable.bufferSize());
                    this.WakelockPlusApiCompanioncodec2 = spscArrayQueue2;
                }
                spscArrayQueue2.offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, j);
            if (getAndIncrement() == 0) {
                ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion = true;
            SubscriptionHelper.IsEnabledMessage(this.ToggleMessage);
            DisposableHelper.IsEnabledMessage(this.Messages_gKt);
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanioncodec2 = null;
                this.ArtificialStackFrames = null;
            }
        }

        final void ColorUtils() {
            Subscriber<? super T> subscriber = this.ColorUtils;
            long j = this.IsEnabledMessage;
            int i = this.ColorUtilsCompanion;
            int i2 = this.WakelockPlusApi;
            int i3 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
                while (j != j2) {
                    if (this.IsEnabledMessageCompanion) {
                        this.ArtificialStackFrames = null;
                        this.WakelockPlusApiCompanioncodec2 = null;
                        return;
                    }
                    if (this.FlutterError.get() != null) {
                        this.ArtificialStackFrames = null;
                        this.WakelockPlusApiCompanioncodec2 = null;
                        subscriber.onError(ExceptionHelper.ColorUtils(this.FlutterError));
                        return;
                    }
                    int i4 = this.WakelockPlusApiCompanion;
                    if (i4 == i3) {
                        T t = this.ArtificialStackFrames;
                        this.ArtificialStackFrames = null;
                        this.WakelockPlusApiCompanion = 2;
                        subscriber.onNext(t);
                        j++;
                    } else {
                        boolean z = this.ToggleMessageCompanion;
                        SimplePlainQueue<T> simplePlainQueue = this.WakelockPlusApiCompanioncodec2;
                        ColorUtils colorUtilsPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                        boolean z2 = colorUtilsPoll == null;
                        if (!z || !z2 || i4 != 2) {
                            if (z2) {
                                break;
                            }
                            subscriber.onNext(colorUtilsPoll);
                            j++;
                            i++;
                            if (i == i2) {
                                this.ToggleMessage.get().request(i2);
                                i = 0;
                            }
                            i3 = 1;
                        } else {
                            this.WakelockPlusApiCompanioncodec2 = null;
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                if (j == j2) {
                    if (this.IsEnabledMessageCompanion) {
                        this.ArtificialStackFrames = null;
                        this.WakelockPlusApiCompanioncodec2 = null;
                        return;
                    }
                    if (this.FlutterError.get() != null) {
                        this.ArtificialStackFrames = null;
                        this.WakelockPlusApiCompanioncodec2 = null;
                        subscriber.onError(ExceptionHelper.ColorUtils(this.FlutterError));
                        return;
                    }
                    boolean z3 = this.ToggleMessageCompanion;
                    SimplePlainQueue<T> simplePlainQueue2 = this.WakelockPlusApiCompanioncodec2;
                    boolean z4 = simplePlainQueue2 == null || simplePlainQueue2.isEmpty();
                    if (z3 && z4 && this.WakelockPlusApiCompanion == 2) {
                        this.WakelockPlusApiCompanioncodec2 = null;
                        subscriber.onComplete();
                        return;
                    }
                }
                this.IsEnabledMessage = j;
                this.ColorUtilsCompanion = i;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i3 = 1;
                }
            }
        }

        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
            final MergeWithObserver<T> ColorUtils;

            OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.ColorUtils = mergeWithObserver;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                MergeWithObserver<T> mergeWithObserver = this.ColorUtils;
                if (ExceptionHelper.IsEnabledMessageCompanion(mergeWithObserver.FlutterError, th)) {
                    SubscriptionHelper.IsEnabledMessage(mergeWithObserver.ToggleMessage);
                    if (mergeWithObserver.getAndIncrement() == 0) {
                        mergeWithObserver.ColorUtils();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                MergeWithObserver<T> mergeWithObserver = this.ColorUtils;
                mergeWithObserver.WakelockPlusApiCompanion = 2;
                if (mergeWithObserver.getAndIncrement() == 0) {
                    mergeWithObserver.ColorUtils();
                }
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(T t) {
                MergeWithObserver<T> mergeWithObserver = this.ColorUtils;
                if (mergeWithObserver.compareAndSet(0, 1)) {
                    long j = mergeWithObserver.IsEnabledMessage;
                    if (mergeWithObserver.WakelockPlusApiCompanionExternalSyntheticLambda0.get() != j) {
                        mergeWithObserver.IsEnabledMessage = j + 1;
                        mergeWithObserver.ColorUtils.onNext(t);
                        mergeWithObserver.WakelockPlusApiCompanion = 2;
                    } else {
                        mergeWithObserver.ArtificialStackFrames = t;
                        mergeWithObserver.WakelockPlusApiCompanion = 1;
                        if (mergeWithObserver.decrementAndGet() == 0) {
                            return;
                        }
                    }
                } else {
                    mergeWithObserver.ArtificialStackFrames = t;
                    mergeWithObserver.WakelockPlusApiCompanion = 1;
                    if (mergeWithObserver.getAndIncrement() != 0) {
                        return;
                    }
                }
                mergeWithObserver.ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ToggleMessageCompanion = true;
            if (getAndIncrement() == 0) {
                ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.FlutterError, th)) {
                DisposableHelper.IsEnabledMessage(this.Messages_gKt);
                if (getAndIncrement() == 0) {
                    ColorUtils();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
