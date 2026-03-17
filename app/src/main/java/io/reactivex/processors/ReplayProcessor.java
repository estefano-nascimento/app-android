package io.reactivex.processors;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Scheduler;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ReplayProcessor<T> extends FlowableProcessor<T> {
    boolean ColorUtilsCompanion;
    final AtomicReference<ReplaySubscription<T>[]> IsEnabledMessage;
    final ReplayBuffer<T> IsEnabledMessageCompanion;
    private static final Object[] WakelockPlusApi = new Object[0];
    static final ReplaySubscription[] ColorUtils = new ReplaySubscription[0];
    static final ReplaySubscription[] FlutterError = new ReplaySubscription[0];

    interface ReplayBuffer<T> {
        void ColorUtils(T t);

        void ColorUtilsCompanion(Throwable th);

        void FlutterError();

        void IsEnabledMessageCompanion(ReplaySubscription<T> replaySubscription);
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        ReplaySubscription<T> replaySubscription = new ReplaySubscription<>(subscriber, this);
        subscriber.onSubscribe(replaySubscription);
        while (true) {
            ReplaySubscription<T>[] replaySubscriptionArr = this.IsEnabledMessage.get();
            if (replaySubscriptionArr == FlutterError) {
                break;
            }
            int length = replaySubscriptionArr.length;
            ReplaySubscription[] replaySubscriptionArr2 = new ReplaySubscription[length + 1];
            System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr2, 0, length);
            replaySubscriptionArr2[length] = replaySubscription;
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, replaySubscriptionArr, replaySubscriptionArr2)) {
                if (replaySubscription.ColorUtils) {
                    FlutterError(replaySubscription);
                    return;
                }
            }
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(replaySubscription);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (this.ColorUtilsCompanion) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ColorUtilsCompanion) {
            return;
        }
        ReplayBuffer<T> replayBuffer = this.IsEnabledMessageCompanion;
        replayBuffer.ColorUtils(t);
        for (ReplaySubscription<T> replaySubscription : this.IsEnabledMessage.get()) {
            replayBuffer.IsEnabledMessageCompanion(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ColorUtilsCompanion) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ColorUtilsCompanion = true;
        ReplayBuffer<T> replayBuffer = this.IsEnabledMessageCompanion;
        replayBuffer.ColorUtilsCompanion(th);
        for (ReplaySubscription<T> replaySubscription : this.IsEnabledMessage.getAndSet(FlutterError)) {
            replayBuffer.IsEnabledMessageCompanion(replaySubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = true;
        ReplayBuffer<T> replayBuffer = this.IsEnabledMessageCompanion;
        replayBuffer.FlutterError();
        for (ReplaySubscription<T> replaySubscription : this.IsEnabledMessage.getAndSet(FlutterError)) {
            replayBuffer.IsEnabledMessageCompanion(replaySubscription);
        }
    }

    final void FlutterError(ReplaySubscription<T> replaySubscription) {
        ReplaySubscription<T>[] replaySubscriptionArr;
        ReplaySubscription[] replaySubscriptionArr2;
        do {
            replaySubscriptionArr = this.IsEnabledMessage.get();
            if (replaySubscriptionArr == FlutterError || replaySubscriptionArr == ColorUtils) {
                return;
            }
            int length = replaySubscriptionArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (replaySubscriptionArr[i] == replaySubscription) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                replaySubscriptionArr2 = ColorUtils;
            } else {
                ReplaySubscription[] replaySubscriptionArr3 = new ReplaySubscription[length - 1];
                System.arraycopy(replaySubscriptionArr, 0, replaySubscriptionArr3, 0, i);
                System.arraycopy(replaySubscriptionArr, i + 1, replaySubscriptionArr3, i, (length - i) - 1);
                replaySubscriptionArr2 = replaySubscriptionArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, replaySubscriptionArr, replaySubscriptionArr2));
    }

    static final class ReplaySubscription<T> extends AtomicInteger implements Subscription {
        volatile boolean ColorUtils;
        long ColorUtilsCompanion;
        final AtomicLong FlutterError = new AtomicLong();
        Object IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final ReplayProcessor<T> ToggleMessage;

        ReplaySubscription(Subscriber<? super T> subscriber, ReplayProcessor<T> replayProcessor) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ToggleMessage = replayProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.FlutterError, j);
                this.ToggleMessage.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.ToggleMessage.FlutterError(this);
        }
    }

    static final class UnboundedReplayBuffer<T> implements ReplayBuffer<T> {
        volatile boolean ColorUtils;
        Throwable FlutterError;
        volatile int IsEnabledMessage;
        final List<T> IsEnabledMessageCompanion;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void ColorUtils(T t) {
            this.IsEnabledMessageCompanion.add(t);
            this.IsEnabledMessage++;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void IsEnabledMessageCompanion(ReplaySubscription<T> replaySubscription) {
            int iIntValue;
            if (replaySubscription.getAndIncrement() != 0) {
                return;
            }
            List<T> list = this.IsEnabledMessageCompanion;
            Subscriber<? super T> subscriber = replaySubscription.IsEnabledMessageCompanion;
            Integer num = (Integer) replaySubscription.IsEnabledMessage;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                replaySubscription.IsEnabledMessage = 0;
            }
            long j = replaySubscription.ColorUtilsCompanion;
            int iAddAndGet = 1;
            do {
                long j2 = replaySubscription.FlutterError.get();
                while (j != j2) {
                    if (replaySubscription.ColorUtils) {
                        replaySubscription.IsEnabledMessage = null;
                        return;
                    }
                    boolean z = this.ColorUtils;
                    int i = this.IsEnabledMessage;
                    if (!z || iIntValue != i) {
                        if (iIntValue == i) {
                            break;
                        }
                        subscriber.onNext(list.get(iIntValue));
                        iIntValue++;
                        j++;
                    } else {
                        replaySubscription.IsEnabledMessage = null;
                        replaySubscription.ColorUtils = true;
                        Throwable th = this.FlutterError;
                        if (th == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th);
                            return;
                        }
                    }
                }
                if (j == j2) {
                    if (replaySubscription.ColorUtils) {
                        replaySubscription.IsEnabledMessage = null;
                        return;
                    }
                    boolean z2 = this.ColorUtils;
                    int i2 = this.IsEnabledMessage;
                    if (z2 && iIntValue == i2) {
                        replaySubscription.IsEnabledMessage = null;
                        replaySubscription.ColorUtils = true;
                        Throwable th2 = this.FlutterError;
                        if (th2 == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                replaySubscription.IsEnabledMessage = Integer.valueOf(iIntValue);
                replaySubscription.ColorUtilsCompanion = j;
                iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            this.FlutterError = th;
            this.ColorUtils = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void FlutterError() {
            this.ColorUtils = true;
        }
    }

    static final class Node<T> extends AtomicReference<Node<T>> {
        final T FlutterError;

        Node(T t) {
            this.FlutterError = t;
        }
    }

    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        final T IsEnabledMessage;
        final long IsEnabledMessageCompanion;

        TimedNode(T t, long j) {
            this.IsEnabledMessage = t;
            this.IsEnabledMessageCompanion = j;
        }
    }

    static final class SizeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        final int ColorUtils;
        int ColorUtilsCompanion;
        volatile boolean FlutterError;
        volatile Node<T> IsEnabledMessage;
        Throwable IsEnabledMessageCompanion;
        Node<T> Messages_gKt;

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void ColorUtils(T t) {
            Node<T> node = new Node<>(t);
            Node<T> node2 = this.Messages_gKt;
            this.Messages_gKt = node;
            this.ColorUtilsCompanion++;
            node2.set(node);
            int i = this.ColorUtilsCompanion;
            if (i > this.ColorUtils) {
                this.ColorUtilsCompanion = i - 1;
                this.IsEnabledMessage = this.IsEnabledMessage.get();
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            this.IsEnabledMessageCompanion = th;
            ColorUtilsCompanion();
            this.FlutterError = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void FlutterError() {
            ColorUtilsCompanion();
            this.FlutterError = true;
        }

        private void ColorUtilsCompanion() {
            if (this.IsEnabledMessage.FlutterError != null) {
                Node<T> node = new Node<>(null);
                node.lazySet(this.IsEnabledMessage.get());
                this.IsEnabledMessage = node;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void IsEnabledMessageCompanion(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = replaySubscription.IsEnabledMessageCompanion;
            Node<T> node = (Node) replaySubscription.IsEnabledMessage;
            if (node == null) {
                node = this.IsEnabledMessage;
            }
            long j = replaySubscription.ColorUtilsCompanion;
            int iAddAndGet = 1;
            do {
                long j2 = replaySubscription.FlutterError.get();
                while (j != j2) {
                    if (replaySubscription.ColorUtils) {
                        replaySubscription.IsEnabledMessage = null;
                        return;
                    }
                    boolean z = this.FlutterError;
                    Node<T> node2 = node.get();
                    boolean z2 = node2 == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(node2.FlutterError);
                        j++;
                        node = node2;
                    } else {
                        replaySubscription.IsEnabledMessage = null;
                        replaySubscription.ColorUtils = true;
                        Throwable th = this.IsEnabledMessageCompanion;
                        if (th == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th);
                            return;
                        }
                    }
                }
                if (j == j2) {
                    if (replaySubscription.ColorUtils) {
                        replaySubscription.IsEnabledMessage = null;
                        return;
                    }
                    if (this.FlutterError && node.get() == null) {
                        replaySubscription.IsEnabledMessage = null;
                        replaySubscription.ColorUtils = true;
                        Throwable th2 = this.IsEnabledMessageCompanion;
                        if (th2 == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                replaySubscription.IsEnabledMessage = node;
                replaySubscription.ColorUtilsCompanion = j;
                iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    static final class SizeAndTimeBoundReplayBuffer<T> implements ReplayBuffer<T> {
        Throwable ColorUtils;
        volatile TimedNode<T> ColorUtilsCompanion;
        volatile boolean FlutterError;
        final long IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        int Messages_gKt;
        final Scheduler ToggleMessage;
        TimedNode<T> ToggleMessageCompanion;
        final TimeUnit WakelockPlusApiCompanion;

        private void ColorUtilsCompanion() {
            long jNow = this.ToggleMessage.now(this.WakelockPlusApiCompanion);
            long j = this.IsEnabledMessage;
            TimedNode<T> timedNode = this.ColorUtilsCompanion;
            while (true) {
                TimedNode<T> timedNode2 = timedNode.get();
                if (timedNode2 == null) {
                    if (timedNode.IsEnabledMessage != null) {
                        this.ColorUtilsCompanion = new TimedNode<>(null, 0L);
                        return;
                    } else {
                        this.ColorUtilsCompanion = timedNode;
                        return;
                    }
                }
                if (timedNode2.IsEnabledMessageCompanion > jNow - j) {
                    if (timedNode.IsEnabledMessage == null) {
                        this.ColorUtilsCompanion = timedNode;
                        return;
                    }
                    TimedNode<T> timedNode3 = new TimedNode<>(null, 0L);
                    timedNode3.lazySet(timedNode.get());
                    this.ColorUtilsCompanion = timedNode3;
                    return;
                }
                timedNode = timedNode2;
            }
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void ColorUtils(T t) {
            TimedNode<T> timedNode = new TimedNode<>(t, this.ToggleMessage.now(this.WakelockPlusApiCompanion));
            TimedNode<T> timedNode2 = this.ToggleMessageCompanion;
            this.ToggleMessageCompanion = timedNode;
            this.Messages_gKt++;
            timedNode2.set(timedNode);
            int i = this.Messages_gKt;
            if (i > this.IsEnabledMessageCompanion) {
                this.Messages_gKt = i - 1;
                this.ColorUtilsCompanion = this.ColorUtilsCompanion.get();
            }
            long jNow = this.ToggleMessage.now(this.WakelockPlusApiCompanion);
            long j = this.IsEnabledMessage;
            TimedNode<T> timedNode3 = this.ColorUtilsCompanion;
            while (this.Messages_gKt > 1) {
                TimedNode<T> timedNode4 = timedNode3.get();
                if (timedNode4 == null) {
                    this.ColorUtilsCompanion = timedNode3;
                    return;
                } else if (timedNode4.IsEnabledMessageCompanion > jNow - j) {
                    this.ColorUtilsCompanion = timedNode3;
                    return;
                } else {
                    this.Messages_gKt--;
                    timedNode3 = timedNode4;
                }
            }
            this.ColorUtilsCompanion = timedNode3;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            ColorUtilsCompanion();
            this.ColorUtils = th;
            this.FlutterError = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void FlutterError() {
            ColorUtilsCompanion();
            this.FlutterError = true;
        }

        @Override // io.reactivex.processors.ReplayProcessor.ReplayBuffer
        public final void IsEnabledMessageCompanion(ReplaySubscription<T> replaySubscription) {
            if (replaySubscription.getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = replaySubscription.IsEnabledMessageCompanion;
            TimedNode<T> timedNode = (TimedNode) replaySubscription.IsEnabledMessage;
            if (timedNode == null) {
                timedNode = this.ColorUtilsCompanion;
                long jNow = this.ToggleMessage.now(this.WakelockPlusApiCompanion);
                long j = this.IsEnabledMessage;
                TimedNode<T> timedNode2 = timedNode.get();
                while (timedNode2 != null && timedNode2.IsEnabledMessageCompanion <= jNow - j) {
                    TimedNode<T> timedNode3 = timedNode2;
                    timedNode2 = timedNode2.get();
                    timedNode = timedNode3;
                }
            }
            long j2 = replaySubscription.ColorUtilsCompanion;
            int iAddAndGet = 1;
            do {
                long j3 = replaySubscription.FlutterError.get();
                while (j2 != j3) {
                    if (replaySubscription.ColorUtils) {
                        replaySubscription.IsEnabledMessage = null;
                        return;
                    }
                    boolean z = this.FlutterError;
                    TimedNode<T> timedNode4 = timedNode.get();
                    boolean z2 = timedNode4 == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(timedNode4.IsEnabledMessage);
                        j2++;
                        timedNode = timedNode4;
                    } else {
                        replaySubscription.IsEnabledMessage = null;
                        replaySubscription.ColorUtils = true;
                        Throwable th = this.ColorUtils;
                        if (th == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th);
                            return;
                        }
                    }
                }
                if (j2 == j3) {
                    if (replaySubscription.ColorUtils) {
                        replaySubscription.IsEnabledMessage = null;
                        return;
                    }
                    if (this.FlutterError && timedNode.get() == null) {
                        replaySubscription.IsEnabledMessage = null;
                        replaySubscription.ColorUtils = true;
                        Throwable th2 = this.ColorUtils;
                        if (th2 == null) {
                            subscriber.onComplete();
                            return;
                        } else {
                            subscriber.onError(th2);
                            return;
                        }
                    }
                }
                replaySubscription.IsEnabledMessage = timedNode;
                replaySubscription.ColorUtilsCompanion = j2;
                iAddAndGet = replaySubscription.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
