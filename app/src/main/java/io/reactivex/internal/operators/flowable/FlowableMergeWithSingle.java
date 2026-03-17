package io.reactivex.internal.operators.flowable;

import defpackage.ColorUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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
public final class FlowableMergeWithSingle<T> extends AbstractFlowableWithUpstream<T, T> {
    final SingleSource<? extends T> ColorUtilsCompanion;

    public FlowableMergeWithSingle(Flowable<T> flowable, SingleSource<? extends T> singleSource) {
        super(flowable);
        this.ColorUtilsCompanion = singleSource;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(subscriber);
        subscriber.onSubscribe(mergeWithObserver);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) mergeWithObserver);
        this.ColorUtilsCompanion.subscribe(mergeWithObserver.WakelockPlusApiCompanion);
    }

    static final class MergeWithObserver<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        long ColorUtils;
        final Subscriber<? super T> FlutterError;
        volatile boolean IsEnabledMessage;
        int IsEnabledMessageCompanion;
        volatile boolean Messages_gKt;
        volatile int ToggleMessage;
        final int WakelockPlusApi;
        final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        volatile SimplePlainQueue<T> WakelockPlusApiCompanionExternalSyntheticLambda1;
        T WakelockPlusApiCompanioncodec2;
        final AtomicReference<Subscription> ToggleMessageCompanion = new AtomicReference<>();
        final OtherObserver<T> WakelockPlusApiCompanion = new OtherObserver<>(this);
        final AtomicThrowable ColorUtilsCompanion = new AtomicThrowable();
        final AtomicLong WakelockPlusApiCodec = new AtomicLong();

        MergeWithObserver(Subscriber<? super T> subscriber) {
            this.FlutterError = subscriber;
            int iBufferSize = Flowable.bufferSize();
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iBufferSize;
            this.WakelockPlusApi = iBufferSize - (iBufferSize >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (compareAndSet(0, 1)) {
                long j = this.ColorUtils;
                if (this.WakelockPlusApiCodec.get() != j) {
                    SimplePlainQueue<T> simplePlainQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (simplePlainQueue == null || simplePlainQueue.isEmpty()) {
                        this.ColorUtils = j + 1;
                        this.FlutterError.onNext(t);
                        int i = this.IsEnabledMessageCompanion + 1;
                        if (i == this.WakelockPlusApi) {
                            this.IsEnabledMessageCompanion = 0;
                            this.ToggleMessageCompanion.get().request(i);
                        } else {
                            this.IsEnabledMessageCompanion = i;
                        }
                    } else {
                        simplePlainQueue.offer(t);
                    }
                } else {
                    SpscArrayQueue spscArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (spscArrayQueue == null) {
                        spscArrayQueue = new SpscArrayQueue(Flowable.bufferSize());
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = spscArrayQueue;
                    }
                    spscArrayQueue.offer(t);
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscArrayQueue spscArrayQueue2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (spscArrayQueue2 == null) {
                    spscArrayQueue2 = new SpscArrayQueue(Flowable.bufferSize());
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = spscArrayQueue2;
                }
                spscArrayQueue2.offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCodec, j);
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessage = true;
            SubscriptionHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                this.WakelockPlusApiCompanioncodec2 = null;
            }
        }

        final void ColorUtilsCompanion() {
            Subscriber<? super T> subscriber = this.FlutterError;
            long j = this.ColorUtils;
            int i = this.IsEnabledMessageCompanion;
            int i2 = this.WakelockPlusApi;
            int i3 = 1;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.WakelockPlusApiCodec.get();
                while (j != j2) {
                    if (this.IsEnabledMessage) {
                        this.WakelockPlusApiCompanioncodec2 = null;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        return;
                    }
                    if (this.ColorUtilsCompanion.get() != null) {
                        this.WakelockPlusApiCompanioncodec2 = null;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    }
                    int i4 = this.ToggleMessage;
                    if (i4 == i3) {
                        T t = this.WakelockPlusApiCompanioncodec2;
                        this.WakelockPlusApiCompanioncodec2 = null;
                        this.ToggleMessage = 2;
                        subscriber.onNext(t);
                        j++;
                    } else {
                        boolean z = this.Messages_gKt;
                        SimplePlainQueue<T> simplePlainQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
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
                                this.ToggleMessageCompanion.get().request(i2);
                                i = 0;
                            }
                            i3 = 1;
                        } else {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                if (j == j2) {
                    if (this.IsEnabledMessage) {
                        this.WakelockPlusApiCompanioncodec2 = null;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        return;
                    }
                    if (this.ColorUtilsCompanion.get() != null) {
                        this.WakelockPlusApiCompanioncodec2 = null;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        subscriber.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    }
                    boolean z3 = this.Messages_gKt;
                    SimplePlainQueue<T> simplePlainQueue2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    boolean z4 = simplePlainQueue2 == null || simplePlainQueue2.isEmpty();
                    if (z3 && z4 && this.ToggleMessage == 2) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = null;
                        subscriber.onComplete();
                        return;
                    }
                }
                this.ColorUtils = j;
                this.IsEnabledMessageCompanion = i;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                } else {
                    i3 = 1;
                }
            }
        }

        static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {
            final MergeWithObserver<T> IsEnabledMessageCompanion;

            OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.IsEnabledMessageCompanion = mergeWithObserver;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                MergeWithObserver<T> mergeWithObserver = this.IsEnabledMessageCompanion;
                if (ExceptionHelper.IsEnabledMessageCompanion(mergeWithObserver.ColorUtilsCompanion, th)) {
                    SubscriptionHelper.IsEnabledMessage(mergeWithObserver.ToggleMessageCompanion);
                    if (mergeWithObserver.getAndIncrement() == 0) {
                        mergeWithObserver.ColorUtilsCompanion();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t) {
                MergeWithObserver<T> mergeWithObserver = this.IsEnabledMessageCompanion;
                if (mergeWithObserver.compareAndSet(0, 1)) {
                    long j = mergeWithObserver.ColorUtils;
                    if (mergeWithObserver.WakelockPlusApiCodec.get() != j) {
                        mergeWithObserver.ColorUtils = j + 1;
                        mergeWithObserver.FlutterError.onNext(t);
                        mergeWithObserver.ToggleMessage = 2;
                    } else {
                        mergeWithObserver.WakelockPlusApiCompanioncodec2 = t;
                        mergeWithObserver.ToggleMessage = 1;
                        if (mergeWithObserver.decrementAndGet() == 0) {
                            return;
                        }
                    }
                } else {
                    mergeWithObserver.WakelockPlusApiCompanioncodec2 = t;
                    mergeWithObserver.ToggleMessage = 1;
                    if (mergeWithObserver.getAndIncrement() != 0) {
                        return;
                    }
                }
                mergeWithObserver.ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.Messages_gKt = true;
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th)) {
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanion);
                if (getAndIncrement() == 0) {
                    ColorUtilsCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
