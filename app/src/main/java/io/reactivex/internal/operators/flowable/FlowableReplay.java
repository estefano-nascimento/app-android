package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableReplay<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {
    static final Callable FlutterError = new DefaultUnboundedFactory();
    final Flowable<T> ColorUtils;
    final Callable<? extends ReplayBuffer<T>> ColorUtilsCompanion;
    final Publisher<T> IsEnabledMessage;
    final AtomicReference<ReplaySubscriber<T>> IsEnabledMessageCompanion;

    interface ReplayBuffer<T> {
        void ColorUtilsCompanion(Throwable th);

        void FlutterError();

        void IsEnabledMessage(InnerSubscription<T> innerSubscription);

        void IsEnabledMessageCompanion(T t);
    }

    public static <U, R> Flowable<R> ColorUtils(Callable<? extends ConnectableFlowable<U>> callable, Function<? super Flowable<U>, ? extends Publisher<R>> function) {
        return new MulticastFlowable(callable, function);
    }

    public static <T> ConnectableFlowable<T> FlutterError(ConnectableFlowable<T> connectableFlowable, Scheduler scheduler) {
        return RxJavaPlugins.IsEnabledMessage(new ConnectableFlowableReplay(connectableFlowable, connectableFlowable.observeOn(scheduler)));
    }

    public static <T> ConnectableFlowable<T> IsEnabledMessageCompanion(Flowable<? extends T> flowable) {
        return ColorUtilsCompanion(flowable, FlutterError);
    }

    public static <T> ConnectableFlowable<T> IsEnabledMessageCompanion(Flowable<T> flowable, int i) {
        if (i != Integer.MAX_VALUE) {
            return ColorUtilsCompanion(flowable, new ReplayBufferTask(i));
        }
        return ColorUtilsCompanion(flowable, FlutterError);
    }

    public static <T> ConnectableFlowable<T> ColorUtilsCompanion(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return ColorUtilsCompanion(flowable, new ScheduledReplayBufferTask(i, j, timeUnit, scheduler));
    }

    private static <T> ConnectableFlowable<T> ColorUtilsCompanion(Flowable<T> flowable, Callable<? extends ReplayBuffer<T>> callable) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.IsEnabledMessage(new FlowableReplay(new ReplayPublisher(atomicReference, callable), flowable, atomicReference, callable));
    }

    private FlowableReplay(Publisher<T> publisher, Flowable<T> flowable, AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends ReplayBuffer<T>> callable) {
        this.IsEnabledMessage = publisher;
        this.ColorUtils = flowable;
        this.IsEnabledMessageCompanion = atomicReference;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessage.subscribe(subscriber);
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    public final void FlutterError(Disposable disposable) {
        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, (ReplaySubscriber) disposable, null);
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    public final void ColorUtils(Consumer<? super Disposable> consumer) {
        ReplaySubscriber<T> replaySubscriber;
        while (true) {
            replaySubscriber = this.IsEnabledMessageCompanion.get();
            if (replaySubscriber != null && !replaySubscriber.isDisposed()) {
                break;
            }
            try {
                ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.ColorUtilsCompanion.call());
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, replaySubscriber, replaySubscriber2)) {
                    replaySubscriber = replaySubscriber2;
                    break;
                }
            } finally {
                Exceptions.ColorUtils(th);
                RuntimeException runtimeExceptionColorUtilsCompanion = ExceptionHelper.ColorUtilsCompanion(th);
            }
        }
        boolean z = !replaySubscriber.ToggleMessage.get() && replaySubscriber.ToggleMessage.compareAndSet(false, true);
        try {
            consumer.accept(replaySubscriber);
            if (z) {
                this.ColorUtils.subscribe((FlowableSubscriber) replaySubscriber);
            }
        } catch (Throwable th) {
            if (z) {
                replaySubscriber.ToggleMessage.compareAndSet(true, false);
            }
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {
        static final InnerSubscription[] ColorUtils = new InnerSubscription[0];
        static final InnerSubscription[] IsEnabledMessageCompanion = new InnerSubscription[0];
        final ReplayBuffer<T> ColorUtilsCompanion;
        boolean FlutterError;
        final AtomicInteger IsEnabledMessage = new AtomicInteger();
        final AtomicReference<InnerSubscription<T>[]> Messages_gKt = new AtomicReference<>(ColorUtils);
        final AtomicBoolean ToggleMessage = new AtomicBoolean();
        long WakelockPlusApi;
        long WakelockPlusApiCompanion;

        ReplaySubscriber(ReplayBuffer<T> replayBuffer) {
            this.ColorUtilsCompanion = replayBuffer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.Messages_gKt.get() == IsEnabledMessageCompanion;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.Messages_gKt.set(IsEnabledMessageCompanion);
            SubscriptionHelper.IsEnabledMessage(this);
        }

        final void ColorUtils(InnerSubscription<T> innerSubscription) {
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            do {
                innerSubscriptionArr = this.Messages_gKt.get();
                int length = innerSubscriptionArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerSubscriptionArr[i].equals(innerSubscription)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriptionArr2 = ColorUtils;
                } else {
                    InnerSubscription[] innerSubscriptionArr3 = new InnerSubscription[length - 1];
                    System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr3, 0, i);
                    System.arraycopy(innerSubscriptionArr, i + 1, innerSubscriptionArr3, i, (length - i) - 1);
                    innerSubscriptionArr2 = innerSubscriptionArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.Messages_gKt, innerSubscriptionArr, innerSubscriptionArr2));
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this, subscription)) {
                FlutterError();
                for (InnerSubscription<T> innerSubscription : this.Messages_gKt.get()) {
                    this.ColorUtilsCompanion.IsEnabledMessage(innerSubscription);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(t);
            for (InnerSubscription<T> innerSubscription : this.Messages_gKt.get()) {
                this.ColorUtilsCompanion.IsEnabledMessage(innerSubscription);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (!this.FlutterError) {
                this.FlutterError = true;
                this.ColorUtilsCompanion.ColorUtilsCompanion(th);
                for (InnerSubscription<T> innerSubscription : this.Messages_gKt.getAndSet(IsEnabledMessageCompanion)) {
                    this.ColorUtilsCompanion.IsEnabledMessage(innerSubscription);
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.ColorUtilsCompanion.FlutterError();
            for (InnerSubscription<T> innerSubscription : this.Messages_gKt.getAndSet(IsEnabledMessageCompanion)) {
                this.ColorUtilsCompanion.IsEnabledMessage(innerSubscription);
            }
        }

        final void FlutterError() {
            if (this.IsEnabledMessage.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            while (!isDisposed()) {
                InnerSubscription<T>[] innerSubscriptionArr = this.Messages_gKt.get();
                long j = this.WakelockPlusApi;
                long jMax = j;
                for (InnerSubscription<T> innerSubscription : innerSubscriptionArr) {
                    jMax = Math.max(jMax, innerSubscription.ToggleMessage.get());
                }
                long j2 = this.WakelockPlusApiCompanion;
                Subscription subscription = get();
                long j3 = jMax - j;
                if (j3 != 0) {
                    this.WakelockPlusApi = jMax;
                    if (subscription == null) {
                        long j4 = j2 + j3;
                        if (j4 < 0) {
                            j4 = Long.MAX_VALUE;
                        }
                        this.WakelockPlusApiCompanion = j4;
                    } else if (j2 != 0) {
                        this.WakelockPlusApiCompanion = 0L;
                        subscription.request(j2 + j3);
                    } else {
                        subscription.request(j3);
                    }
                } else if (j2 != 0 && subscription != null) {
                    this.WakelockPlusApiCompanion = 0L;
                    subscription.request(j2);
                }
                iAddAndGet = this.IsEnabledMessage.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    static final class InnerSubscription<T> extends AtomicLong implements Subscription, Disposable {
        Object ColorUtils;
        boolean ColorUtilsCompanion;
        final ReplaySubscriber<T> FlutterError;
        boolean IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final AtomicLong ToggleMessage = new AtomicLong();

        InnerSubscription(ReplaySubscriber<T> replaySubscriber, Subscriber<? super T> subscriber) {
            this.FlutterError = replaySubscriber;
            this.IsEnabledMessageCompanion = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (!SubscriptionHelper.IsEnabledMessageCompanion(j) || BackpressureHelper.ColorUtils(this, j) == Long.MIN_VALUE) {
                return;
            }
            BackpressureHelper.ColorUtilsCompanion(this.ToggleMessage, j);
            this.FlutterError.FlutterError();
            this.FlutterError.ColorUtilsCompanion.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == Long.MIN_VALUE;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.FlutterError.ColorUtils(this);
                this.FlutterError.FlutterError();
                this.ColorUtils = null;
            }
        }
    }

    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {
        volatile int FlutterError;

        UnboundedReplayBuffer() {
            super(16);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void IsEnabledMessageCompanion(T t) {
            add(NotificationLite.IsEnabledMessageCompanion(t));
            this.FlutterError++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            add(NotificationLite.IsEnabledMessageCompanion(th));
            this.FlutterError++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void FlutterError() {
            add(NotificationLite.ColorUtils());
            this.FlutterError++;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void IsEnabledMessage(InnerSubscription<T> innerSubscription) {
            synchronized (innerSubscription) {
                if (innerSubscription.IsEnabledMessage) {
                    innerSubscription.ColorUtilsCompanion = true;
                    return;
                }
                innerSubscription.IsEnabledMessage = true;
                Subscriber<? super T> subscriber = innerSubscription.IsEnabledMessageCompanion;
                while (!innerSubscription.isDisposed()) {
                    int i = this.FlutterError;
                    Integer num = (Integer) innerSubscription.ColorUtils;
                    int iIntValue = num != null ? num.intValue() : 0;
                    long j = innerSubscription.get();
                    long j2 = j;
                    long j3 = 0;
                    while (j2 != 0 && iIntValue < i) {
                        Object obj = get(iIntValue);
                        try {
                            if (NotificationLite.IsEnabledMessage(obj, subscriber) || innerSubscription.isDisposed()) {
                                return;
                            }
                            iIntValue++;
                            j2--;
                            j3++;
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            innerSubscription.dispose();
                            if (NotificationLite.ColorUtils(obj) || NotificationLite.FlutterError(obj)) {
                                return;
                            }
                            subscriber.onError(th);
                            return;
                        }
                    }
                    if (j3 != 0) {
                        innerSubscription.ColorUtils = Integer.valueOf(iIntValue);
                        if (j != Long.MAX_VALUE) {
                            BackpressureHelper.FlutterError(innerSubscription, j3);
                        }
                    }
                    synchronized (innerSubscription) {
                        if (!innerSubscription.ColorUtilsCompanion) {
                            innerSubscription.IsEnabledMessage = false;
                            return;
                        }
                        innerSubscription.ColorUtilsCompanion = false;
                    }
                }
            }
        }
    }

    static final class Node extends AtomicReference<Node> {
        final Object ColorUtilsCompanion;
        final long IsEnabledMessageCompanion;

        Node(Object obj, long j) {
            this.ColorUtilsCompanion = obj;
            this.IsEnabledMessageCompanion = j;
        }
    }

    static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {
        long ColorUtils;
        int IsEnabledMessage;
        Node IsEnabledMessageCompanion;

        Object ColorUtils(Object obj) {
            return obj;
        }

        Object ColorUtilsCompanion(Object obj) {
            return obj;
        }

        void IsEnabledMessageCompanion() {
        }

        BoundedReplayBuffer() {
            Node node = new Node(null, 0L);
            this.IsEnabledMessageCompanion = node;
            set(node);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void IsEnabledMessageCompanion(T t) {
            Object objColorUtilsCompanion = ColorUtilsCompanion(NotificationLite.IsEnabledMessageCompanion(t));
            long j = this.ColorUtils + 1;
            this.ColorUtils = j;
            Node node = new Node(objColorUtilsCompanion, j);
            this.IsEnabledMessageCompanion.set(node);
            this.IsEnabledMessageCompanion = node;
            this.IsEnabledMessage++;
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            Object objColorUtilsCompanion = ColorUtilsCompanion(NotificationLite.IsEnabledMessageCompanion(th));
            long j = this.ColorUtils + 1;
            this.ColorUtils = j;
            Node node = new Node(objColorUtilsCompanion, j);
            this.IsEnabledMessageCompanion.set(node);
            this.IsEnabledMessageCompanion = node;
            this.IsEnabledMessage++;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void FlutterError() {
            Object objColorUtilsCompanion = ColorUtilsCompanion(NotificationLite.ColorUtils());
            long j = this.ColorUtils + 1;
            this.ColorUtils = j;
            Node node = new Node(objColorUtilsCompanion, j);
            this.IsEnabledMessageCompanion.set(node);
            this.IsEnabledMessageCompanion = node;
            this.IsEnabledMessage++;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.ReplayBuffer
        public final void IsEnabledMessage(InnerSubscription<T> innerSubscription) {
            Node node;
            synchronized (innerSubscription) {
                if (innerSubscription.IsEnabledMessage) {
                    innerSubscription.ColorUtilsCompanion = true;
                    return;
                }
                innerSubscription.IsEnabledMessage = true;
                while (!innerSubscription.isDisposed()) {
                    long j = innerSubscription.get();
                    boolean z = j == Long.MAX_VALUE;
                    Node nodeColorUtils = (Node) innerSubscription.ColorUtils;
                    if (nodeColorUtils == null) {
                        nodeColorUtils = ColorUtils();
                        innerSubscription.ColorUtils = nodeColorUtils;
                        BackpressureHelper.ColorUtilsCompanion(innerSubscription.ToggleMessage, nodeColorUtils.IsEnabledMessageCompanion);
                    }
                    long j2 = 0;
                    while (j != 0 && (node = nodeColorUtils.get()) != null) {
                        Object objColorUtils = ColorUtils(node.ColorUtilsCompanion);
                        try {
                            if (NotificationLite.IsEnabledMessage(objColorUtils, innerSubscription.IsEnabledMessageCompanion)) {
                                innerSubscription.ColorUtils = null;
                                return;
                            }
                            j2++;
                            j--;
                            if (innerSubscription.isDisposed()) {
                                innerSubscription.ColorUtils = null;
                                return;
                            }
                            nodeColorUtils = node;
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            innerSubscription.ColorUtils = null;
                            innerSubscription.dispose();
                            if (NotificationLite.ColorUtils(objColorUtils) || NotificationLite.FlutterError(objColorUtils)) {
                                return;
                            }
                            innerSubscription.IsEnabledMessageCompanion.onError(th);
                            return;
                        }
                    }
                    if (j2 != 0) {
                        innerSubscription.ColorUtils = nodeColorUtils;
                        if (!z) {
                            BackpressureHelper.FlutterError(innerSubscription, j2);
                        }
                    }
                    synchronized (innerSubscription) {
                        if (!innerSubscription.ColorUtilsCompanion) {
                            innerSubscription.IsEnabledMessage = false;
                            return;
                        }
                        innerSubscription.ColorUtilsCompanion = false;
                    }
                }
                innerSubscription.ColorUtils = null;
            }
        }

        Node ColorUtils() {
            return get();
        }

        void ColorUtilsCompanion() {
            Node node = get();
            if (node.ColorUtilsCompanion != null) {
                Node node2 = new Node(null, 0L);
                node2.lazySet(node.get());
                set(node2);
            }
        }
    }

    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        final int FlutterError;

        SizeBoundReplayBuffer(int i) {
            this.FlutterError = i;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        final void IsEnabledMessageCompanion() {
            if (this.IsEnabledMessage > this.FlutterError) {
                Node node = get().get();
                if (node == null) {
                    throw new IllegalStateException("Empty list!");
                }
                this.IsEnabledMessage--;
                set(node);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        final long ColorUtilsCompanion;
        final int FlutterError;
        final TimeUnit ToggleMessage;
        final Scheduler WakelockPlusApi;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.WakelockPlusApi = scheduler;
            this.FlutterError = i;
            this.ColorUtilsCompanion = j;
            this.ToggleMessage = timeUnit;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        final Object ColorUtilsCompanion(Object obj) {
            return new Timed(obj, this.WakelockPlusApi.now(this.ToggleMessage), this.ToggleMessage);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        final Object ColorUtils(Object obj) {
            return ((Timed) obj).FlutterError;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        final void IsEnabledMessageCompanion() {
            Node node;
            long jNow = this.WakelockPlusApi.now(this.ToggleMessage);
            long j = this.ColorUtilsCompanion;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                if (this.IsEnabledMessage > this.FlutterError && this.IsEnabledMessage > 1) {
                    i++;
                    this.IsEnabledMessage--;
                    node3 = node2.get();
                } else {
                    if (((Timed) node2.ColorUtilsCompanion).ColorUtils > jNow - j) {
                        break;
                    }
                    i++;
                    this.IsEnabledMessage--;
                    node3 = node2.get();
                }
            }
            if (i != 0) {
                set(node);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        final void ColorUtilsCompanion() {
            Node node;
            long jNow = this.WakelockPlusApi.now(this.ToggleMessage);
            long j = this.ColorUtilsCompanion;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.IsEnabledMessage <= 1 || ((Timed) node2.ColorUtilsCompanion).ColorUtils > jNow - j) {
                    break;
                }
                i++;
                this.IsEnabledMessage--;
                node3 = node2.get();
            }
            if (i != 0) {
                set(node);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableReplay.BoundedReplayBuffer
        final Node ColorUtils() {
            Node node;
            long jNow = this.WakelockPlusApi.now(this.ToggleMessage);
            long j = this.ColorUtilsCompanion;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                Timed timed = (Timed) node2.ColorUtilsCompanion;
                if (NotificationLite.FlutterError(timed.FlutterError) || NotificationLite.ColorUtils(timed.FlutterError) || timed.ColorUtils > jNow - j) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class MulticastFlowable<R, U> extends Flowable<R> {
        private final Callable<? extends ConnectableFlowable<U>> ColorUtils;
        private final Function<? super Flowable<U>, ? extends Publisher<R>> IsEnabledMessage;

        MulticastFlowable(Callable<? extends ConnectableFlowable<U>> callable, Function<? super Flowable<U>, ? extends Publisher<R>> function) {
            this.ColorUtils = callable;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.Flowable
        public final void subscribeActual(Subscriber<? super R> subscriber) {
            try {
                ConnectableFlowable connectableFlowable = (ConnectableFlowable) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The connectableFactory returned null");
                try {
                    Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(connectableFlowable), "The selector returned a null Publisher");
                    SubscriberResourceWrapper subscriberResourceWrapper = new SubscriberResourceWrapper(subscriber);
                    publisher.subscribe(subscriberResourceWrapper);
                    connectableFlowable.ColorUtils(new DisposableConsumer(subscriberResourceWrapper));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    EmptySubscription.ColorUtils(th, subscriber);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                EmptySubscription.ColorUtils(th2, subscriber);
            }
        }

        final class DisposableConsumer implements Consumer<Disposable> {
            private final SubscriberResourceWrapper<R> ColorUtilsCompanion;

            @Override // io.reactivex.functions.Consumer
            public final /* synthetic */ void accept(Disposable disposable) throws Exception {
                DisposableHelper.ColorUtils(this.ColorUtilsCompanion, disposable);
            }

            DisposableConsumer(SubscriberResourceWrapper<R> subscriberResourceWrapper) {
                this.ColorUtilsCompanion = subscriberResourceWrapper;
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ConnectableFlowableReplay<T> extends ConnectableFlowable<T> {
        private final Flowable<T> ColorUtilsCompanion;
        private final ConnectableFlowable<T> FlutterError;

        ConnectableFlowableReplay(ConnectableFlowable<T> connectableFlowable, Flowable<T> flowable) {
            this.FlutterError = connectableFlowable;
            this.ColorUtilsCompanion = flowable;
        }

        @Override // io.reactivex.flowables.ConnectableFlowable
        public final void ColorUtils(Consumer<? super Disposable> consumer) {
            this.FlutterError.ColorUtils(consumer);
        }

        @Override // io.reactivex.Flowable
        public final void subscribeActual(Subscriber<? super T> subscriber) {
            this.ColorUtilsCompanion.subscribe(subscriber);
        }
    }

    static final class ReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {
        private final int FlutterError;

        ReplayBufferTask(int i) {
            this.FlutterError = i;
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return new SizeBoundReplayBuffer(this.FlutterError);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ScheduledReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {
        private final long ColorUtils;
        private final Scheduler ColorUtilsCompanion;
        private final TimeUnit IsEnabledMessage;
        private final int IsEnabledMessageCompanion;

        ScheduledReplayBufferTask(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessageCompanion = i;
            this.ColorUtils = j;
            this.IsEnabledMessage = timeUnit;
            this.ColorUtilsCompanion = scheduler;
        }

        @Override // java.util.concurrent.Callable
        public final /* synthetic */ Object call() throws Exception {
            return new SizeAndTimeBoundReplayBuffer(this.IsEnabledMessageCompanion, this.ColorUtils, this.IsEnabledMessage, this.ColorUtilsCompanion);
        }
    }

    static final class ReplayPublisher<T> implements Publisher<T> {
        private final AtomicReference<ReplaySubscriber<T>> ColorUtilsCompanion;
        private final Callable<? extends ReplayBuffer<T>> IsEnabledMessageCompanion;

        ReplayPublisher(AtomicReference<ReplaySubscriber<T>> atomicReference, Callable<? extends ReplayBuffer<T>> callable) {
            this.ColorUtilsCompanion = atomicReference;
            this.IsEnabledMessageCompanion = callable;
        }

        @Override // org.reactivestreams.Publisher
        public final void subscribe(Subscriber<? super T> subscriber) {
            ReplaySubscriber<T> replaySubscriber;
            InnerSubscription<T>[] innerSubscriptionArr;
            InnerSubscription[] innerSubscriptionArr2;
            while (true) {
                replaySubscriber = this.ColorUtilsCompanion.get();
                if (replaySubscriber != null) {
                    break;
                }
                try {
                    ReplaySubscriber<T> replaySubscriber2 = new ReplaySubscriber<>(this.IsEnabledMessageCompanion.call());
                    if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, null, replaySubscriber2)) {
                        replaySubscriber = replaySubscriber2;
                        break;
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    EmptySubscription.ColorUtils(th, subscriber);
                    return;
                }
            }
            InnerSubscription<T> innerSubscription = new InnerSubscription<>(replaySubscriber, subscriber);
            subscriber.onSubscribe(innerSubscription);
            do {
                innerSubscriptionArr = replaySubscriber.Messages_gKt.get();
                if (innerSubscriptionArr == ReplaySubscriber.IsEnabledMessageCompanion) {
                    break;
                }
                int length = innerSubscriptionArr.length;
                innerSubscriptionArr2 = new InnerSubscription[length + 1];
                System.arraycopy(innerSubscriptionArr, 0, innerSubscriptionArr2, 0, length);
                innerSubscriptionArr2[length] = innerSubscription;
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(replaySubscriber.Messages_gKt, innerSubscriptionArr, innerSubscriptionArr2));
            if (innerSubscription.isDisposed()) {
                replaySubscriber.ColorUtils(innerSubscription);
            } else {
                replaySubscriber.FlutterError();
                replaySubscriber.ColorUtilsCompanion.IsEnabledMessage(innerSubscription);
            }
        }
    }

    static final class DefaultUnboundedFactory implements Callable<Object> {
        DefaultUnboundedFactory() {
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            return new UnboundedReplayBuffer();
        }
    }

    public static <T> ConnectableFlowable<T> IsEnabledMessageCompanion(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return ColorUtilsCompanion(flowable, new ScheduledReplayBufferTask(Integer.MAX_VALUE, j, timeUnit, scheduler));
    }
}
