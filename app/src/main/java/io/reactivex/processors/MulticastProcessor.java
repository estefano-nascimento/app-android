package io.reactivex.processors;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
@SchedulerSupport
@BackpressureSupport
public final class MulticastProcessor<T> extends FlowableProcessor<T> {
    static final MulticastSubscription[] ColorUtilsCompanion = new MulticastSubscription[0];
    static final MulticastSubscription[] IsEnabledMessage = new MulticastSubscription[0];
    final AtomicReference<Subscription> ArtificialStackFrames;
    int ColorUtils;
    volatile boolean FlutterError;
    final int IsEnabledMessageCompanion;
    volatile Throwable Messages_gKt;
    int ToggleMessage;
    final AtomicBoolean ToggleMessageCompanion;
    volatile SimpleQueue<T> WakelockPlusApi;
    final AtomicInteger WakelockPlusApiCodec;
    final int WakelockPlusApiCompanion;
    final AtomicReference<MulticastSubscription<T>[]> WakelockPlusApiCompanionExternalSyntheticLambda1;
    final boolean WakelockPlusApiCompanioncodec2;

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.FlutterError(this.ArtificialStackFrames, subscription)) {
            if (subscription instanceof QueueSubscription) {
                QueueSubscription queueSubscription = (QueueSubscription) subscription;
                int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(3);
                if (iColorUtilsCompanion == 1) {
                    this.ToggleMessage = iColorUtilsCompanion;
                    this.WakelockPlusApi = queueSubscription;
                    this.FlutterError = true;
                    ColorUtilsCompanion();
                    return;
                }
                if (iColorUtilsCompanion == 2) {
                    this.ToggleMessage = iColorUtilsCompanion;
                    this.WakelockPlusApi = queueSubscription;
                    subscription.request(this.IsEnabledMessageCompanion);
                    return;
                }
            }
            this.WakelockPlusApi = new SpscArrayQueue(this.IsEnabledMessageCompanion);
            subscription.request(this.IsEnabledMessageCompanion);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        if (this.ToggleMessageCompanion.get()) {
            return;
        }
        if (this.ToggleMessage == 0) {
            ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if (!this.WakelockPlusApi.offer(t)) {
                SubscriptionHelper.IsEnabledMessage(this.ArtificialStackFrames);
                onError(new MissingBackpressureException());
                return;
            }
        }
        ColorUtilsCompanion();
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ToggleMessageCompanion.compareAndSet(false, true)) {
            this.Messages_gKt = th;
            this.FlutterError = true;
            ColorUtilsCompanion();
            return;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.ToggleMessageCompanion.compareAndSet(false, true)) {
            this.FlutterError = true;
            ColorUtilsCompanion();
        }
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        MulticastSubscription<T>[] multicastSubscriptionArr;
        Throwable th;
        MulticastSubscription[] multicastSubscriptionArr2;
        MulticastSubscription<T> multicastSubscription = new MulticastSubscription<>(subscriber, this);
        subscriber.onSubscribe(multicastSubscription);
        do {
            multicastSubscriptionArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get();
            if (multicastSubscriptionArr == IsEnabledMessage) {
                if ((this.ToggleMessageCompanion.get() || !this.WakelockPlusApiCompanioncodec2) && (th = this.Messages_gKt) != null) {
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
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, multicastSubscriptionArr, multicastSubscriptionArr2));
        if (multicastSubscription.get() == Long.MIN_VALUE) {
            ColorUtilsCompanion(multicastSubscription);
        } else {
            ColorUtilsCompanion();
        }
    }

    final void ColorUtilsCompanion(MulticastSubscription<T> multicastSubscription) {
        while (true) {
            MulticastSubscription<T>[] multicastSubscriptionArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get();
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
            if (length != 1) {
                MulticastSubscription[] multicastSubscriptionArr2 = new MulticastSubscription[length - 1];
                System.arraycopy(multicastSubscriptionArr, 0, multicastSubscriptionArr2, 0, i);
                System.arraycopy(multicastSubscriptionArr, i + 1, multicastSubscriptionArr2, i, (length - i) - 1);
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, multicastSubscriptionArr, multicastSubscriptionArr2)) {
                    return;
                }
            } else if (this.WakelockPlusApiCompanioncodec2) {
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, multicastSubscriptionArr, IsEnabledMessage)) {
                    SubscriptionHelper.IsEnabledMessage(this.ArtificialStackFrames);
                    this.ToggleMessageCompanion.set(true);
                    return;
                }
            } else if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, multicastSubscriptionArr, ColorUtilsCompanion)) {
                return;
            }
        }
    }

    final void ColorUtilsCompanion() {
        T tPoll;
        if (this.WakelockPlusApiCodec.getAndIncrement() != 0) {
            return;
        }
        AtomicReference<MulticastSubscription<T>[]> atomicReference = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i = this.ColorUtils;
        int i2 = this.WakelockPlusApiCompanion;
        int i3 = this.ToggleMessage;
        boolean z = true;
        int iAddAndGet = 1;
        while (true) {
            SimpleQueue<T> simpleQueue = this.WakelockPlusApi;
            if (simpleQueue != null) {
                MulticastSubscription<T>[] multicastSubscriptionArr = atomicReference.get();
                if (multicastSubscriptionArr.length != 0) {
                    int length = multicastSubscriptionArr.length;
                    long j = -1;
                    long jMin = -1;
                    int i4 = 0;
                    while (i4 < length) {
                        MulticastSubscription<T> multicastSubscription = multicastSubscriptionArr[i4];
                        long j2 = multicastSubscription.get();
                        if (j2 >= 0) {
                            if (jMin == j) {
                                jMin = j2 - multicastSubscription.IsEnabledMessageCompanion;
                            } else {
                                jMin = Math.min(jMin, j2 - multicastSubscription.IsEnabledMessageCompanion);
                            }
                        }
                        i4++;
                        j = -1;
                    }
                    int i5 = i;
                    while (true) {
                        long j3 = Long.MIN_VALUE;
                        if (jMin <= 0) {
                            break;
                        }
                        MulticastSubscription<T>[] multicastSubscriptionArr2 = atomicReference.get();
                        if (multicastSubscriptionArr2 == IsEnabledMessage) {
                            simpleQueue.clear();
                            return;
                        }
                        if (multicastSubscriptionArr != multicastSubscriptionArr2) {
                            break;
                        }
                        boolean z2 = this.FlutterError;
                        try {
                            tPoll = simpleQueue.poll();
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            SubscriptionHelper.IsEnabledMessage(this.ArtificialStackFrames);
                            this.Messages_gKt = th;
                            this.FlutterError = z;
                            tPoll = null;
                            z2 = z;
                        }
                        boolean z3 = tPoll == null ? z : false;
                        if (z2 && z3) {
                            Throwable th2 = this.Messages_gKt;
                            if (th2 != null) {
                                for (MulticastSubscription<T> multicastSubscription2 : atomicReference.getAndSet(IsEnabledMessage)) {
                                    if (multicastSubscription2.get() != Long.MIN_VALUE) {
                                        multicastSubscription2.ColorUtils.onError(th2);
                                    }
                                }
                                return;
                            }
                            for (MulticastSubscription<T> multicastSubscription3 : atomicReference.getAndSet(IsEnabledMessage)) {
                                if (multicastSubscription3.get() != Long.MIN_VALUE) {
                                    multicastSubscription3.ColorUtils.onComplete();
                                }
                            }
                            return;
                        }
                        if (z3) {
                            break;
                        }
                        int length2 = multicastSubscriptionArr.length;
                        int i6 = 0;
                        while (i6 < length2) {
                            MulticastSubscription<T> multicastSubscription4 = multicastSubscriptionArr[i6];
                            if (multicastSubscription4.get() != j3) {
                                multicastSubscription4.IsEnabledMessageCompanion++;
                                multicastSubscription4.ColorUtils.onNext(tPoll);
                            }
                            i6++;
                            j3 = Long.MIN_VALUE;
                        }
                        jMin--;
                        z = true;
                        if (i3 != 1 && (i5 = i5 + 1) == i2) {
                            this.ArtificialStackFrames.get().request(i2);
                            i5 = 0;
                        }
                    }
                    if (jMin == 0) {
                        MulticastSubscription<T>[] multicastSubscriptionArr3 = atomicReference.get();
                        MulticastSubscription<T>[] multicastSubscriptionArr4 = IsEnabledMessage;
                        if (multicastSubscriptionArr3 == multicastSubscriptionArr4) {
                            simpleQueue.clear();
                            return;
                        }
                        if (multicastSubscriptionArr != multicastSubscriptionArr3) {
                            i = i5;
                        } else if (this.FlutterError && simpleQueue.isEmpty()) {
                            Throwable th3 = this.Messages_gKt;
                            if (th3 != null) {
                                for (MulticastSubscription<T> multicastSubscription5 : atomicReference.getAndSet(multicastSubscriptionArr4)) {
                                    if (multicastSubscription5.get() != Long.MIN_VALUE) {
                                        multicastSubscription5.ColorUtils.onError(th3);
                                    }
                                }
                                return;
                            }
                            for (MulticastSubscription<T> multicastSubscription6 : atomicReference.getAndSet(multicastSubscriptionArr4)) {
                                if (multicastSubscription6.get() != Long.MIN_VALUE) {
                                    multicastSubscription6.ColorUtils.onComplete();
                                }
                            }
                            return;
                        }
                    }
                    i = i5;
                }
            }
            iAddAndGet = this.WakelockPlusApiCodec.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
        final Subscriber<? super T> ColorUtils;
        final MulticastProcessor<T> IsEnabledMessage;
        long IsEnabledMessageCompanion;

        MulticastSubscription(Subscriber<? super T> subscriber, MulticastProcessor<T> multicastProcessor) {
            this.ColorUtils = subscriber;
            this.IsEnabledMessage = multicastProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            long j2;
            long j3;
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return;
                    }
                    if (j2 == Long.MAX_VALUE) {
                        return;
                    } else {
                        j3 = j2 + j;
                    }
                } while (!compareAndSet(j2, j3 >= 0 ? j3 : Long.MAX_VALUE));
                this.IsEnabledMessage.ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.IsEnabledMessage.ColorUtilsCompanion(this);
            }
        }
    }
}
