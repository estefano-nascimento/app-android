package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowablePublishAlt<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {
    final AtomicReference<PublishConnection<T>> FlutterError = new AtomicReference<>();
    final Publisher<T> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public FlowablePublishAlt(Publisher<T> publisher, int i) {
        this.IsEnabledMessage = publisher;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    public final void ColorUtils(Consumer<? super Disposable> consumer) {
        PublishConnection<T> publishConnection;
        while (true) {
            publishConnection = this.FlutterError.get();
            if (publishConnection != null && !publishConnection.isDisposed()) {
                break;
            }
            PublishConnection<T> publishConnection2 = new PublishConnection<>(this.FlutterError, this.IsEnabledMessageCompanion);
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        boolean z = false;
        if (!publishConnection.IsEnabledMessageCompanion.get() && publishConnection.IsEnabledMessageCompanion.compareAndSet(false, true)) {
            z = true;
        }
        try {
            consumer.accept(publishConnection);
            if (z) {
                this.IsEnabledMessage.subscribe(publishConnection);
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        PublishConnection<T> publishConnection;
        InnerSubscription<T>[] innerSubscriptionArr;
        InnerSubscription[] innerSubscriptionArr2;
        while (true) {
            publishConnection = this.FlutterError.get();
            if (publishConnection != null) {
                break;
            }
            PublishConnection<T> publishConnection2 = new PublishConnection<>(this.FlutterError, this.IsEnabledMessageCompanion);
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, publishConnection, publishConnection2)) {
                publishConnection = publishConnection2;
                break;
            }
        }
        InnerSubscription<T> innerSubscription = new InnerSubscription<>(subscriber, publishConnection);
        subscriber.onSubscribe(innerSubscription);
        do {
            innerSubscriptionArr = publishConnection.WakelockPlusApiCodec.get();
            if (innerSubscriptionArr == PublishConnection.FlutterError) {
                Throwable th = publishConnection.WakelockPlusApiCompanion;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            int length = innerSubscriptionArr.length;
            innerSubscriptionArr2 = new InnerSubscription[length + 1];
            System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
            innerSubscriptionArr2[length] = innerSubscription;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(publishConnection.WakelockPlusApiCodec, innerSubscriptionArr, innerSubscriptionArr2));
        if (innerSubscription.get() == Long.MIN_VALUE) {
            publishConnection.IsEnabledMessage(innerSubscription);
        } else {
            publishConnection.FlutterError();
        }
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    public final void FlutterError(Disposable disposable) {
        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, (PublishConnection) disposable, null);
    }

    static final class PublishConnection<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        int ColorUtils;
        final int ColorUtilsCompanion;
        volatile SimpleQueue<T> Messages_gKt;
        volatile boolean ToggleMessage;
        int ToggleMessageCompanion;
        final AtomicReference<PublishConnection<T>> WakelockPlusApi;
        Throwable WakelockPlusApiCompanion;
        static final InnerSubscription[] IsEnabledMessage = new InnerSubscription[0];
        static final InnerSubscription[] FlutterError = new InnerSubscription[0];
        final AtomicReference<Subscription> WakelockPlusApiCompanioncodec2 = new AtomicReference<>();
        final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean();
        final AtomicReference<InnerSubscription<T>[]> WakelockPlusApiCodec = new AtomicReference<>(IsEnabledMessage);

        PublishConnection(AtomicReference<PublishConnection<T>> atomicReference, int i) {
            this.WakelockPlusApi = atomicReference;
            this.ColorUtilsCompanion = i;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApiCodec.getAndSet(FlutterError);
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, this, null);
            SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCompanioncodec2);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCodec.get() == FlutterError;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.WakelockPlusApiCompanioncodec2, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.ToggleMessageCompanion = iColorUtilsCompanion;
                        this.Messages_gKt = queueSubscription;
                        this.ToggleMessage = true;
                        FlutterError();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ToggleMessageCompanion = iColorUtilsCompanion;
                        this.Messages_gKt = queueSubscription;
                        subscription.request(this.ColorUtilsCompanion);
                        return;
                    }
                }
                this.Messages_gKt = new SpscArrayQueue(this.ColorUtilsCompanion);
                subscription.request(this.ColorUtilsCompanion);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ToggleMessageCompanion == 0 && !this.Messages_gKt.offer(t)) {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            } else {
                FlutterError();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ToggleMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.WakelockPlusApiCompanion = th;
            this.ToggleMessage = true;
            FlutterError();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ToggleMessage = true;
            FlutterError();
        }

        final void FlutterError() {
            long j;
            if (getAndIncrement() != 0) {
                return;
            }
            SimpleQueue<T> simpleQueue = this.Messages_gKt;
            int i = this.ColorUtils;
            int i2 = this.ColorUtilsCompanion;
            int i3 = i2 - (i2 >> 2);
            boolean z = this.ToggleMessageCompanion != 1;
            int iAddAndGet = 1;
            SimpleQueue<T> simpleQueue2 = simpleQueue;
            int i4 = i;
            while (true) {
                if (simpleQueue2 != null) {
                    InnerSubscription<T>[] innerSubscriptionArr = this.WakelockPlusApiCodec.get();
                    int length = innerSubscriptionArr.length;
                    long jMin = Long.MAX_VALUE;
                    int i5 = 0;
                    boolean z2 = false;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        InnerSubscription<T> innerSubscription = innerSubscriptionArr[i5];
                        long j2 = innerSubscription.get();
                        if (j2 != Long.MIN_VALUE) {
                            jMin = Math.min(j2 - innerSubscription.ColorUtilsCompanion, jMin);
                            z2 = true;
                        }
                        i5++;
                    }
                    if (!z2) {
                        jMin = 0;
                    }
                    while (jMin != 0) {
                        boolean z3 = this.ToggleMessage;
                        try {
                            T tPoll = simpleQueue2.poll();
                            boolean z4 = tPoll == null;
                            if (!FlutterError(z3, z4)) {
                                if (z4) {
                                    break;
                                }
                                int length2 = innerSubscriptionArr.length;
                                int i6 = 0;
                                while (i6 < length2) {
                                    InnerSubscription<T> innerSubscription2 = innerSubscriptionArr[i6];
                                    if (innerSubscription2.get() != j) {
                                        innerSubscription2.ColorUtils.onNext(tPoll);
                                        innerSubscription2.ColorUtilsCompanion++;
                                    }
                                    i6++;
                                    j = Long.MIN_VALUE;
                                }
                                if (z && (i4 = i4 + 1) == i3) {
                                    this.WakelockPlusApiCompanioncodec2.get().request(i3);
                                    i4 = 0;
                                }
                                jMin--;
                                j = innerSubscriptionArr == this.WakelockPlusApiCodec.get() ? Long.MIN_VALUE : Long.MIN_VALUE;
                            } else {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            this.WakelockPlusApiCompanioncodec2.get().cancel();
                            simpleQueue2.clear();
                            this.ToggleMessage = true;
                            FlutterError(th);
                            return;
                        }
                    }
                    if (FlutterError(this.ToggleMessage, simpleQueue2.isEmpty())) {
                        return;
                    }
                }
                this.ColorUtils = i4;
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (simpleQueue2 == null) {
                    simpleQueue2 = this.Messages_gKt;
                }
            }
        }

        private boolean FlutterError(boolean z, boolean z2) {
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.WakelockPlusApiCompanion;
            if (th != null) {
                FlutterError(th);
                return true;
            }
            for (InnerSubscription<T> innerSubscription : this.WakelockPlusApiCodec.getAndSet(FlutterError)) {
                if (innerSubscription.get() != Long.MIN_VALUE) {
                    innerSubscription.ColorUtils.onComplete();
                }
            }
            return true;
        }

        private void FlutterError(Throwable th) {
            for (InnerSubscription<T> innerSubscription : this.WakelockPlusApiCodec.getAndSet(FlutterError)) {
                if (innerSubscription.get() != Long.MIN_VALUE) {
                    innerSubscription.ColorUtils.onError(th);
                }
            }
        }

        final void IsEnabledMessage(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = this.WakelockPlusApiCodec.get();
                int length = innerSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerSubscriptionArr[i] == innerSubscription) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriptionArr2 = IsEnabledMessage;
                } else {
                    InnerSubscription[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i);
                    System.arraycopy(innerSubscriptionArr, i + 1, innerSubscriptionArr3, i, (length - i) - 1);
                    innerSubscriptionArr2 = innerSubscriptionArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCodec, innerSubscriptionArr, innerSubscriptionArr2));
        }
    }

    static final class InnerSubscription<T> extends AtomicLong implements Subscription {
        final Subscriber<? super T> ColorUtils;
        long ColorUtilsCompanion;
        final PublishConnection<T> FlutterError;

        InnerSubscription(Subscriber<? super T> subscriber, PublishConnection<T> publishConnection) {
            this.ColorUtils = subscriber;
            this.FlutterError = publishConnection;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtils(this, j);
            this.FlutterError.FlutterError();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.FlutterError.IsEnabledMessage(this);
                this.FlutterError.FlutterError();
            }
        }
    }
}
