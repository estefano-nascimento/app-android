package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFlatMap<T, U> extends AbstractFlowableWithUpstream<T, U> {
    final boolean ColorUtils;
    final int ColorUtilsCompanion;
    final int FlutterError;
    final Function<? super T, ? extends Publisher<? extends U>> IsEnabledMessage;

    public FlowableFlatMap(Flowable<T> flowable, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        super(flowable);
        this.IsEnabledMessage = function;
        this.ColorUtils = z;
        this.ColorUtilsCompanion = i;
        this.FlutterError = i2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        if (FlowableScalarXMap.ColorUtils(this.IsEnabledMessageCompanion, subscriber, this.IsEnabledMessage)) {
            return;
        }
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new MergeSubscriber(subscriber, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, this.FlutterError));
    }

    public static <T, U> FlowableSubscriber<T> ColorUtilsCompanion(Subscriber<? super U> subscriber, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        return new MergeSubscriber(subscriber, function, z, i, i2);
    }

    static final class MergeSubscriber<T, U> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        int ArtificialStackFrames;
        final boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final AtomicReference<InnerSubscriber<?, ?>[]> CoroutineDebuggingKt;
        Subscription ICustomTabsCallback;
        final int IsEnabledMessageCompanion;
        final Subscriber<? super U> Messages_gKt;
        long ToggleMessage;
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();
        volatile boolean WakelockPlusApi;
        final AtomicLong WakelockPlusApiCodec;
        int WakelockPlusApiCompanion;
        final Function<? super T, ? extends Publisher<? extends U>> WakelockPlusApiCompanionExternalSyntheticLambda0;
        volatile SimplePlainQueue<U> WakelockPlusApiCompanionExternalSyntheticLambda1;
        final int WakelockPlusApiCompanioncodec2;
        final int _BOUNDARY;
        long _CREATION;
        static final InnerSubscriber<?, ?>[] IsEnabledMessage = new InnerSubscriber[0];
        static final InnerSubscriber<?, ?>[] FlutterError = new InnerSubscriber[0];

        MergeSubscriber(Subscriber<? super U> subscriber, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
            AtomicReference<InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
            this.CoroutineDebuggingKt = atomicReference;
            this.WakelockPlusApiCodec = new AtomicLong();
            this.Messages_gKt = subscriber;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = function;
            this.ColorUtils = z;
            this.WakelockPlusApiCompanioncodec2 = i;
            this.IsEnabledMessageCompanion = i2;
            this._BOUNDARY = Math.max(1, i >> 1);
            atomicReference.lazySet(IsEnabledMessage);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ICustomTabsCallback, subscription)) {
                this.ICustomTabsCallback = subscription;
                this.Messages_gKt.onSubscribe(this);
                if (this.ColorUtilsCompanion) {
                    return;
                }
                int i = this.WakelockPlusApiCompanioncodec2;
                if (i == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            if (this.WakelockPlusApi) {
                return;
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0.apply(t), "The mapper returned a null Publisher");
                if (publisher instanceof Callable) {
                    try {
                        Object objCall = ((Callable) publisher).call();
                        if (objCall == null) {
                            if (this.WakelockPlusApiCompanioncodec2 == Integer.MAX_VALUE || this.ColorUtilsCompanion) {
                                return;
                            }
                            int i = this.ArtificialStackFrames + 1;
                            this.ArtificialStackFrames = i;
                            int i2 = this._BOUNDARY;
                            if (i == i2) {
                                this.ArtificialStackFrames = 0;
                                this.ICustomTabsCallback.request(i2);
                                return;
                            }
                            return;
                        }
                        if (get() == 0 && compareAndSet(0, 1)) {
                            long j = this.WakelockPlusApiCodec.get();
                            SimpleQueue<U> simpleQueueIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            if (j != 0 && (simpleQueueIsEnabledMessageCompanion == 0 || simpleQueueIsEnabledMessageCompanion.isEmpty())) {
                                this.Messages_gKt.onNext(objCall);
                                if (j != Long.MAX_VALUE) {
                                    this.WakelockPlusApiCodec.decrementAndGet();
                                }
                                if (this.WakelockPlusApiCompanioncodec2 != Integer.MAX_VALUE && !this.ColorUtilsCompanion) {
                                    int i3 = this.ArtificialStackFrames + 1;
                                    this.ArtificialStackFrames = i3;
                                    int i4 = this._BOUNDARY;
                                    if (i3 == i4) {
                                        this.ArtificialStackFrames = 0;
                                        this.ICustomTabsCallback.request(i4);
                                    }
                                }
                            } else {
                                if (simpleQueueIsEnabledMessageCompanion == 0) {
                                    simpleQueueIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                                }
                                if (!simpleQueueIsEnabledMessageCompanion.offer(objCall)) {
                                    onError(new IllegalStateException("Scalar queue full?!"));
                                    return;
                                }
                            }
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } else if (!IsEnabledMessageCompanion().offer(objCall)) {
                            onError(new IllegalStateException("Scalar queue full?!"));
                            return;
                        } else if (getAndIncrement() != 0) {
                            return;
                        }
                        ColorUtilsCompanion();
                        return;
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th);
                        if (getAndIncrement() == 0) {
                            ColorUtilsCompanion();
                            return;
                        }
                        return;
                    }
                }
                long j2 = this._CREATION;
                this._CREATION = 1 + j2;
                InnerSubscriber innerSubscriber = new InnerSubscriber(this, j2);
                do {
                    innerSubscriberArr = this.CoroutineDebuggingKt.get();
                    if (innerSubscriberArr == FlutterError) {
                        innerSubscriber.dispose();
                        return;
                    }
                    int length = innerSubscriberArr.length;
                    innerSubscriberArr2 = new InnerSubscriber[length + 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr2, 0, length);
                    innerSubscriberArr2[length] = innerSubscriber;
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.CoroutineDebuggingKt, innerSubscriberArr, innerSubscriberArr2));
                publisher.subscribe(innerSubscriber);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ICustomTabsCallback.cancel();
                onError(th2);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private void IsEnabledMessageCompanion(InnerSubscriber<T, U> innerSubscriber) {
            InnerSubscriber<?, ?>[] innerSubscriberArr;
            InnerSubscriber<?, ?>[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.CoroutineDebuggingKt.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerSubscriberArr[i] == innerSubscriber) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = IsEnabledMessage;
                } else {
                    InnerSubscriber<?, ?>[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i);
                    System.arraycopy(innerSubscriberArr, i + 1, innerSubscriberArr3, i, (length - i) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.CoroutineDebuggingKt, innerSubscriberArr, innerSubscriberArr2));
        }

        private SimpleQueue<U> IsEnabledMessageCompanion() {
            SimplePlainQueue<U> spscArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (spscArrayQueue == null) {
                if (this.WakelockPlusApiCompanioncodec2 == Integer.MAX_VALUE) {
                    spscArrayQueue = new SpscLinkedArrayQueue<>(this.IsEnabledMessageCompanion);
                } else {
                    spscArrayQueue = new SpscArrayQueue<>(this.WakelockPlusApiCompanioncodec2);
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = spscArrayQueue;
            }
            return spscArrayQueue;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.WakelockPlusApi) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                this.WakelockPlusApi = true;
                if (getAndIncrement() == 0) {
                    ColorUtilsCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCodec, j);
                if (getAndIncrement() == 0) {
                    ColorUtilsCompanion();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SimplePlainQueue<U> simplePlainQueue;
            InnerSubscriber<?, ?>[] andSet;
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.ICustomTabsCallback.cancel();
            InnerSubscriber<?, ?>[] innerSubscriberArr = this.CoroutineDebuggingKt.get();
            InnerSubscriber<?, ?>[] innerSubscriberArr2 = FlutterError;
            if (innerSubscriberArr != innerSubscriberArr2 && (andSet = this.CoroutineDebuggingKt.getAndSet(innerSubscriberArr2)) != innerSubscriberArr2) {
                for (InnerSubscriber<?, ?> innerSubscriber : andSet) {
                    innerSubscriber.dispose();
                }
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessageCompanion);
                if (thColorUtils != null && thColorUtils != ExceptionHelper.IsEnabledMessage) {
                    RxJavaPlugins.IsEnabledMessageCompanion(thColorUtils);
                }
            }
            if (getAndIncrement() != 0 || (simplePlainQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1) == null) {
                return;
            }
            simplePlainQueue.clear();
        }

        /* JADX WARN: Code restructure failed: missing block: B:101:0x0151, code lost:
        
            r10 = r13;
            r11 = r22;
            r14 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:91:0x0132, code lost:
        
            if (r10 == r14) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:92:0x0134, code lost:
        
            if (r9 != false) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:93:0x0136, code lost:
        
            r5 = r24.WakelockPlusApiCodec.addAndGet(-r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x013e, code lost:
        
            r5 = Long.MAX_VALUE;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x0143, code lost:
        
            r7.IsEnabledMessage(r10);
            r10 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:96:0x0149, code lost:
        
            r10 = r14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x014c, code lost:
        
            if (r5 == r10) goto L157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x014e, code lost:
        
            if (r22 != null) goto L101;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void ColorUtilsCompanion() {
            /*
                Method dump skipped, instruction units count: 444
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMap.MergeSubscriber.ColorUtilsCompanion():void");
        }

        private boolean IsEnabledMessage() {
            if (this.ColorUtilsCompanion) {
                SimplePlainQueue<U> simplePlainQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (simplePlainQueue != null) {
                    simplePlainQueue.clear();
                }
                return true;
            }
            if (this.ColorUtils || this.ToggleMessageCompanion.get() == null) {
                return false;
            }
            SimplePlainQueue<U> simplePlainQueue2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (simplePlainQueue2 != null) {
                simplePlainQueue2.clear();
            }
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessageCompanion);
            if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                this.Messages_gKt.onError(thColorUtils);
            }
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.WakelockPlusApi) {
                return;
            }
            this.WakelockPlusApi = true;
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }
    }

    static final class InnerSubscriber<T, U> extends AtomicReference<Subscription> implements FlowableSubscriber<U>, Disposable {
        volatile boolean ColorUtils;
        int ColorUtilsCompanion;
        final int FlutterError;
        final long IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        volatile SimpleQueue<U> ToggleMessageCompanion;
        final MergeSubscriber<T, U> WakelockPlusApi;
        long WakelockPlusApiCompanion;

        InnerSubscriber(MergeSubscriber<T, U> mergeSubscriber, long j) {
            this.IsEnabledMessage = j;
            this.WakelockPlusApi = mergeSubscriber;
            int i = mergeSubscriber.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = i >> 2;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.ColorUtilsCompanion = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.ColorUtils = true;
                        MergeSubscriber<T, U> mergeSubscriber = this.WakelockPlusApi;
                        if (mergeSubscriber.getAndIncrement() == 0) {
                            mergeSubscriber.ColorUtilsCompanion();
                            return;
                        }
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ColorUtilsCompanion = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueSubscription;
                    }
                }
                subscription.request(this.IsEnabledMessageCompanion);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            MergeSubscriber<T, U> mergeSubscriber = this.WakelockPlusApi;
            if (ExceptionHelper.IsEnabledMessageCompanion(mergeSubscriber.ToggleMessageCompanion, th)) {
                this.ColorUtils = true;
                if (!mergeSubscriber.ColorUtils) {
                    mergeSubscriber.ICustomTabsCallback.cancel();
                    for (InnerSubscriber<?, ?> innerSubscriber : mergeSubscriber.CoroutineDebuggingKt.getAndSet(MergeSubscriber.FlutterError)) {
                        innerSubscriber.dispose();
                    }
                }
                if (mergeSubscriber.getAndIncrement() == 0) {
                    mergeSubscriber.ColorUtilsCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        final void IsEnabledMessage(long j) {
            if (this.ColorUtilsCompanion != 1) {
                long j2 = this.WakelockPlusApiCompanion + j;
                if (j2 < this.FlutterError) {
                    this.WakelockPlusApiCompanion = j2;
                } else {
                    this.WakelockPlusApiCompanion = 0L;
                    get().request(j2);
                }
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

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils = true;
            MergeSubscriber<T, U> mergeSubscriber = this.WakelockPlusApi;
            if (mergeSubscriber.getAndIncrement() == 0) {
                mergeSubscriber.ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(U u) {
            if (this.ColorUtilsCompanion == 2) {
                MergeSubscriber<T, U> mergeSubscriber = this.WakelockPlusApi;
                if (mergeSubscriber.getAndIncrement() == 0) {
                    mergeSubscriber.ColorUtilsCompanion();
                    return;
                }
                return;
            }
            MergeSubscriber<T, U> mergeSubscriber2 = this.WakelockPlusApi;
            if (mergeSubscriber2.get() == 0 && mergeSubscriber2.compareAndSet(0, 1)) {
                long j = mergeSubscriber2.WakelockPlusApiCodec.get();
                SimpleQueue spscArrayQueue = this.ToggleMessageCompanion;
                if (j != 0 && (spscArrayQueue == null || spscArrayQueue.isEmpty())) {
                    mergeSubscriber2.Messages_gKt.onNext(u);
                    if (j != Long.MAX_VALUE) {
                        mergeSubscriber2.WakelockPlusApiCodec.decrementAndGet();
                    }
                    IsEnabledMessage(1L);
                } else {
                    if (spscArrayQueue == null && (spscArrayQueue = this.ToggleMessageCompanion) == null) {
                        spscArrayQueue = new SpscArrayQueue(mergeSubscriber2.IsEnabledMessageCompanion);
                        this.ToggleMessageCompanion = spscArrayQueue;
                    }
                    if (!spscArrayQueue.offer(u)) {
                        mergeSubscriber2.onError(new MissingBackpressureException("Inner queue full?!"));
                        return;
                    }
                }
                if (mergeSubscriber2.decrementAndGet() == 0) {
                    return;
                }
            } else {
                SimpleQueue spscArrayQueue2 = this.ToggleMessageCompanion;
                if (spscArrayQueue2 == null) {
                    spscArrayQueue2 = new SpscArrayQueue(mergeSubscriber2.IsEnabledMessageCompanion);
                    this.ToggleMessageCompanion = spscArrayQueue2;
                }
                if (!spscArrayQueue2.offer(u)) {
                    mergeSubscriber2.onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                } else if (mergeSubscriber2.getAndIncrement() != 0) {
                    return;
                }
            }
            mergeSubscriber2.ColorUtilsCompanion();
        }
    }
}
