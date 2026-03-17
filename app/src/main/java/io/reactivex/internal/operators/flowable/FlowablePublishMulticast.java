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
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final int ColorUtils;
    final boolean ColorUtilsCompanion;
    final Function<? super Flowable<T>, ? extends Publisher<? extends R>> IsEnabledMessage;

    public FlowablePublishMulticast(Flowable<T> flowable, Function<? super Flowable<T>, ? extends Publisher<? extends R>> function, int i) {
        super(flowable);
        this.IsEnabledMessage = function;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = false;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        MulticastProcessor multicastProcessor = new MulticastProcessor(this.ColorUtils, this.ColorUtilsCompanion);
        try {
            ((Publisher) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(multicastProcessor), "selector returned a null Publisher")).subscribe(new OutputCanceller(subscriber, multicastProcessor));
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) multicastProcessor);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription {
        Subscription ColorUtilsCompanion;
        final Subscriber<? super R> IsEnabledMessage;
        final MulticastProcessor<?> IsEnabledMessageCompanion;

        OutputCanceller(Subscriber<? super R> subscriber, MulticastProcessor<?> multicastProcessor) {
            this.IsEnabledMessage = subscriber;
            this.IsEnabledMessageCompanion = multicastProcessor;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(R r) {
            this.IsEnabledMessage.onNext(r);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
            this.IsEnabledMessageCompanion.dispose();
        }
    }

    static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Disposable {
        volatile boolean ColorUtils;
        final boolean FlutterError;
        int IsEnabledMessage;
        Throwable Messages_gKt;
        int ToggleMessage;
        final int ToggleMessageCompanion;
        final int WakelockPlusApi;
        volatile SimpleQueue<T> WakelockPlusApiCompanion;
        static final MulticastSubscription[] IsEnabledMessageCompanion = new MulticastSubscription[0];
        static final MulticastSubscription[] ColorUtilsCompanion = new MulticastSubscription[0];
        final AtomicInteger WakelockPlusApiCompanionExternalSyntheticLambda1 = new AtomicInteger();
        final AtomicReference<Subscription> WakelockPlusApiCompanioncodec2 = new AtomicReference<>();
        final AtomicReference<MulticastSubscription<T>[]> WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicReference<>(IsEnabledMessageCompanion);

        MulticastProcessor(int i, boolean z) {
            this.ToggleMessageCompanion = i;
            this.WakelockPlusApi = i - (i >> 2);
            this.FlutterError = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.ToggleMessage = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanion = queueSubscription;
                        this.ColorUtils = true;
                        ColorUtils();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ToggleMessage = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanion = queueSubscription;
                        QueueDrainHelper.ColorUtils(subscription, this.ToggleMessageCompanion);
                        return;
                    }
                }
                this.WakelockPlusApiCompanion = QueueDrainHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                QueueDrainHelper.ColorUtils(subscription, this.ToggleMessageCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SimpleQueue<T> simpleQueue;
            SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2);
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.getAndIncrement() != 0 || (simpleQueue = this.WakelockPlusApiCompanion) == null) {
                return;
            }
            simpleQueue.clear();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanioncodec2.get() == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            if (this.ToggleMessage == 0 && !this.WakelockPlusApiCompanion.offer(t)) {
                this.WakelockPlusApiCompanioncodec2.get().cancel();
                onError(new MissingBackpressureException());
            } else {
                ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.Messages_gKt = th;
            this.ColorUtils = true;
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            ColorUtils();
        }

        final void IsEnabledMessage(MulticastSubscription<T> multicastSubscription) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            do {
                multicastSubscriptionArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
                int length = multicastSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (multicastSubscriptionArr[i] == multicastSubscription) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    multicastSubscriptionArr2 = IsEnabledMessageCompanion;
                } else {
                    MulticastSubscription[] multicastSubscriptionArr3 = new MulticastSubscription[length - 1];
                    System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr3, 0, i);
                    System.arraycopy(multicastSubscriptionArr, i + 1, multicastSubscriptionArr3, i, (length - i) - 1);
                    multicastSubscriptionArr2 = multicastSubscriptionArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, multicastSubscriptionArr, multicastSubscriptionArr2));
        }

        @Override // io.reactivex.Flowable
        public final void subscribeActual(Subscriber<? super T> subscriber) {
            MulticastSubscription<T>[] multicastSubscriptionArr;
            MulticastSubscription[] multicastSubscriptionArr2;
            MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
            subscriber.onSubscribe(multicastSubscription);
            do {
                multicastSubscriptionArr = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get();
                if (multicastSubscriptionArr == ColorUtilsCompanion) {
                    Throwable th = this.Messages_gKt;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                int length = multicastSubscriptionArr.length;
                multicastSubscriptionArr2 = new MulticastSubscription[length + 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, length);
                multicastSubscriptionArr2[length] = multicastSubscription;
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, multicastSubscriptionArr, multicastSubscriptionArr2));
            if (multicastSubscription.get() == Long.MIN_VALUE) {
                IsEnabledMessage(multicastSubscription);
            } else {
                ColorUtils();
            }
        }

        final void ColorUtils() {
            AtomicReference<MulticastSubscription<T>[]> atomicReference;
            MulticastSubscription<T>[] multicastSubscriptionArr;
            Throwable th;
            Throwable th2;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.getAndIncrement() != 0) {
                return;
            }
            SimpleQueue<T> simpleQueue = this.WakelockPlusApiCompanion;
            int i = this.IsEnabledMessage;
            int i2 = this.WakelockPlusApi;
            boolean z = this.ToggleMessage != 1;
            AtomicReference<MulticastSubscription<T>[]> atomicReference2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference2.get();
            int iAddAndGet = 1;
            while (true) {
                int length = multicastSubscriptionArr2.length;
                if (simpleQueue == null || length == 0) {
                    atomicReference = atomicReference2;
                } else {
                    int length2 = multicastSubscriptionArr2.length;
                    long j = Long.MAX_VALUE;
                    long j2 = Long.MAX_VALUE;
                    int i3 = 0;
                    while (i3 < length2) {
                        MulticastSubscription<T> multicastSubscription = multicastSubscriptionArr2[i3];
                        AtomicReference<MulticastSubscription<T>[]> atomicReference3 = atomicReference2;
                        long j3 = multicastSubscription.get() - multicastSubscription.IsEnabledMessage;
                        if (j3 == Long.MIN_VALUE) {
                            length--;
                        } else if (j2 > j3) {
                            j2 = j3;
                        }
                        i3++;
                        atomicReference2 = atomicReference3;
                    }
                    atomicReference = atomicReference2;
                    long j4 = 0;
                    if (length == 0) {
                        j2 = 0;
                    }
                    while (j2 != j4) {
                        if (isDisposed()) {
                            simpleQueue.clear();
                            return;
                        }
                        boolean z2 = this.ColorUtils;
                        if (z2 && !this.FlutterError && (th2 = this.Messages_gKt) != null) {
                            IsEnabledMessage(th2);
                            return;
                        }
                        try {
                            T tPoll = simpleQueue.poll();
                            boolean z3 = tPoll == null;
                            if (!z2 || !z3) {
                                if (z3) {
                                    break;
                                }
                                int length3 = multicastSubscriptionArr2.length;
                                int i4 = 0;
                                boolean z4 = false;
                                while (i4 < length3) {
                                    MulticastSubscription<T> multicastSubscription2 = multicastSubscriptionArr2[i4];
                                    long j5 = multicastSubscription2.get();
                                    if (j5 != Long.MIN_VALUE) {
                                        if (j5 != j) {
                                            multicastSubscription2.IsEnabledMessage++;
                                        }
                                        multicastSubscription2.FlutterError.onNext(tPoll);
                                    } else {
                                        z4 = true;
                                    }
                                    i4++;
                                    j = Long.MAX_VALUE;
                                }
                                j2--;
                                if (z && (i = i + 1) == i2) {
                                    this.WakelockPlusApiCompanioncodec2.get().request(i2);
                                    i = 0;
                                }
                                multicastSubscriptionArr = atomicReference.get();
                                if (z4 || multicastSubscriptionArr != multicastSubscriptionArr2) {
                                    break;
                                }
                                j4 = 0;
                                j = Long.MAX_VALUE;
                            } else {
                                Throwable th3 = this.Messages_gKt;
                                if (th3 != null) {
                                    IsEnabledMessage(th3);
                                    return;
                                } else {
                                    IsEnabledMessageCompanion();
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            Exceptions.ColorUtils(th4);
                            SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2);
                            IsEnabledMessage(th4);
                            return;
                        }
                    }
                    if (j2 == j4) {
                        if (isDisposed()) {
                            simpleQueue.clear();
                            return;
                        }
                        boolean z5 = this.ColorUtils;
                        if (z5 && !this.FlutterError && (th = this.Messages_gKt) != null) {
                            IsEnabledMessage(th);
                            return;
                        }
                        if (z5 && simpleQueue.isEmpty()) {
                            Throwable th5 = this.Messages_gKt;
                            if (th5 != null) {
                                IsEnabledMessage(th5);
                                return;
                            } else {
                                IsEnabledMessageCompanion();
                                return;
                            }
                        }
                    }
                }
                this.IsEnabledMessage = i;
                iAddAndGet = this.WakelockPlusApiCompanionExternalSyntheticLambda1.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (simpleQueue == null) {
                    simpleQueue = this.WakelockPlusApiCompanion;
                }
                multicastSubscriptionArr = atomicReference.get();
                multicastSubscriptionArr2 = multicastSubscriptionArr;
                atomicReference2 = atomicReference;
            }
        }

        private void IsEnabledMessage(Throwable th) {
            for (MulticastSubscription<T> multicastSubscription : this.WakelockPlusApiCompanionExternalSyntheticLambda0.getAndSet(ColorUtilsCompanion)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.FlutterError.onError(th);
                }
            }
        }

        private void IsEnabledMessageCompanion() {
            for (MulticastSubscription<T> multicastSubscription : this.WakelockPlusApiCompanionExternalSyntheticLambda0.getAndSet(ColorUtilsCompanion)) {
                if (multicastSubscription.get() != Long.MIN_VALUE) {
                    multicastSubscription.FlutterError.onComplete();
                }
            }
        }
    }

    static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
        final MulticastProcessor<T> ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        long IsEnabledMessage;

        MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.FlutterError = subscriber;
            this.ColorUtilsCompanion = multicastProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtils(this, j);
                this.ColorUtilsCompanion.ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.ColorUtilsCompanion.IsEnabledMessage(this);
                this.ColorUtilsCompanion.ColorUtils();
            }
        }
    }
}
