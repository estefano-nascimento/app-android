package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.GroupedFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.EmptyComponent;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableGroupBy<T, K, V> extends AbstractFlowableWithUpstream<T, GroupedFlowable<K, V>> {
    final Function<? super Consumer<Object>, ? extends Map<K, Object>> ColorUtils;
    final int ColorUtilsCompanion;
    final Function<? super T, ? extends K> FlutterError;
    final boolean IsEnabledMessage;
    final Function<? super T, ? extends V> WakelockPlusApiCompanion;

    public FlowableGroupBy(Flowable<T> flowable, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z, Function<? super Consumer<Object>, ? extends Map<K, Object>> function3) {
        super(flowable);
        this.FlutterError = function;
        this.WakelockPlusApiCompanion = function2;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessage = z;
        this.ColorUtils = function3;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super GroupedFlowable<K, V>> subscriber) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        Map<K, Object> mapApply;
        try {
            if (this.ColorUtils == null) {
                mapApply = new ConcurrentHashMap<>();
                concurrentLinkedQueue = null;
            } else {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                mapApply = this.ColorUtils.apply(new EvictionAction(concurrentLinkedQueue));
            }
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new GroupBySubscriber(subscriber, this.FlutterError, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, mapApply, concurrentLinkedQueue));
        } catch (Exception e) {
            Exceptions.ColorUtils(e);
            subscriber.onSubscribe(EmptyComponent.INSTANCE);
            subscriber.onError(e);
        }
    }

    public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<GroupedFlowable<K, V>> implements FlowableSubscriber<T> {
        static final Object ColorUtilsCompanion = new Object();
        final SpscLinkedArrayQueue<GroupedFlowable<K, V>> ArtificialStackFrames;
        final boolean ColorUtils;
        final Function<? super T, ? extends V> CoroutineDebuggingKt;
        boolean FlutterError;
        Subscription ICustomTabsCallback;
        final int IsEnabledMessageCompanion;
        Throwable Messages_gKt;
        volatile boolean ToggleMessage;
        final Queue<GroupedUnicast<K, V>> ToggleMessageCompanion;
        final Subscriber<? super GroupedFlowable<K, V>> WakelockPlusApi;
        boolean WakelockPlusApiCodec;
        final Function<? super T, ? extends K> WakelockPlusApiCompanionExternalSyntheticLambda0;
        final Map<Object, GroupedUnicast<K, V>> WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicBoolean IsEnabledMessage = new AtomicBoolean();
        final AtomicLong WakelockPlusApiCompanioncodec2 = new AtomicLong();
        final AtomicInteger WakelockPlusApiCompanion = new AtomicInteger(1);

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final /* bridge */ /* synthetic */ Object poll() throws Exception {
            return this.ArtificialStackFrames.poll();
        }

        public GroupBySubscriber(Subscriber<? super GroupedFlowable<K, V>> subscriber, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, int i, boolean z, Map<Object, GroupedUnicast<K, V>> map, Queue<GroupedUnicast<K, V>> queue) {
            this.WakelockPlusApi = subscriber;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = function;
            this.CoroutineDebuggingKt = function2;
            this.IsEnabledMessageCompanion = i;
            this.ColorUtils = z;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = map;
            this.ToggleMessageCompanion = queue;
            this.ArtificialStackFrames = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ICustomTabsCallback, subscription)) {
                this.ICustomTabsCallback = subscription;
                this.WakelockPlusApi.onSubscribe(this);
                subscription.request(this.IsEnabledMessageCompanion);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            boolean z;
            if (this.FlutterError) {
                return;
            }
            SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.ArtificialStackFrames;
            try {
                K kApply = this.WakelockPlusApiCompanionExternalSyntheticLambda0.apply(t);
                Object obj = kApply != null ? kApply : ColorUtilsCompanion;
                GroupedUnicast<K, V> groupedUnicastColorUtilsCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(obj);
                if (groupedUnicastColorUtilsCompanion != null) {
                    z = false;
                } else {
                    if (this.IsEnabledMessage.get()) {
                        return;
                    }
                    groupedUnicastColorUtilsCompanion = GroupedUnicast.ColorUtilsCompanion(kApply, this.IsEnabledMessageCompanion, this, this.ColorUtils);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.put(obj, groupedUnicastColorUtilsCompanion);
                    this.WakelockPlusApiCompanion.getAndIncrement();
                    z = true;
                }
                try {
                    Object objColorUtils = ObjectHelper.ColorUtils(this.CoroutineDebuggingKt.apply(t), "The valueSelector returned null");
                    State<V, K> state = groupedUnicastColorUtilsCompanion.ColorUtils;
                    state.WakelockPlusApiCompanionExternalSyntheticLambda0.offer((T) objColorUtils);
                    if (state.getAndIncrement() == 0) {
                        if (state.WakelockPlusApi) {
                            state.ColorUtils();
                        } else {
                            state.IsEnabledMessageCompanion();
                        }
                    }
                    ColorUtilsCompanion();
                    if (z) {
                        spscLinkedArrayQueue.offer(groupedUnicastColorUtilsCompanion);
                        IsEnabledMessageCompanion();
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ICustomTabsCallback.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ICustomTabsCallback.cancel();
                onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = true;
            Iterator<GroupedUnicast<K, V>> it = this.WakelockPlusApiCompanionExternalSyntheticLambda1.values().iterator();
            while (it.hasNext()) {
                State<V, K> state = it.next().ColorUtils;
                state.ColorUtils = th;
                state.FlutterError = true;
                if (state.getAndIncrement() == 0) {
                    if (state.WakelockPlusApi) {
                        state.ColorUtils();
                    } else {
                        state.IsEnabledMessageCompanion();
                    }
                }
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
            Queue<GroupedUnicast<K, V>> queue = this.ToggleMessageCompanion;
            if (queue != null) {
                queue.clear();
            }
            this.Messages_gKt = th;
            this.ToggleMessage = true;
            IsEnabledMessageCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            Iterator<GroupedUnicast<K, V>> it = this.WakelockPlusApiCompanionExternalSyntheticLambda1.values().iterator();
            while (it.hasNext()) {
                State<V, K> state = it.next().ColorUtils;
                state.FlutterError = true;
                if (state.getAndIncrement() == 0) {
                    if (state.WakelockPlusApi) {
                        state.ColorUtils();
                    } else {
                        state.IsEnabledMessageCompanion();
                    }
                }
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
            Queue<GroupedUnicast<K, V>> queue = this.ToggleMessageCompanion;
            if (queue != null) {
                queue.clear();
            }
            this.FlutterError = true;
            this.ToggleMessage = true;
            IsEnabledMessageCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, j);
                IsEnabledMessageCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage.compareAndSet(false, true)) {
                ColorUtilsCompanion();
                if (this.WakelockPlusApiCompanion.decrementAndGet() == 0) {
                    this.ICustomTabsCallback.cancel();
                }
            }
        }

        private void ColorUtilsCompanion() {
            if (this.ToggleMessageCompanion != null) {
                int i = 0;
                while (true) {
                    GroupedUnicast<K, V> groupedUnicastPoll = this.ToggleMessageCompanion.poll();
                    if (groupedUnicastPoll == null) {
                        break;
                    }
                    State<V, K> state = groupedUnicastPoll.ColorUtils;
                    state.FlutterError = true;
                    if (state.getAndIncrement() == 0) {
                        if (state.WakelockPlusApi) {
                            state.ColorUtils();
                        } else {
                            state.IsEnabledMessageCompanion();
                        }
                    }
                    i++;
                }
                if (i != 0) {
                    this.WakelockPlusApiCompanion.addAndGet(-i);
                }
            }
        }

        private void IsEnabledMessageCompanion() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            if (this.WakelockPlusApiCodec) {
                SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue = this.ArtificialStackFrames;
                Subscriber<? super GroupedFlowable<K, V>> subscriber = this.WakelockPlusApi;
                while (!this.IsEnabledMessage.get()) {
                    boolean z = this.ToggleMessage;
                    if (z && !this.ColorUtils && (th = this.Messages_gKt) != null) {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                    subscriber.onNext(null);
                    if (z) {
                        Throwable th2 = this.Messages_gKt;
                        if (th2 != null) {
                            subscriber.onError(th2);
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
                spscLinkedArrayQueue.clear();
                return;
            }
            SpscLinkedArrayQueue<GroupedFlowable<K, V>> spscLinkedArrayQueue2 = this.ArtificialStackFrames;
            Subscriber<? super GroupedFlowable<K, V>> subscriber2 = this.WakelockPlusApi;
            int iAddAndGet2 = 1;
            do {
                long j = this.WakelockPlusApiCompanioncodec2.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z2 = this.ToggleMessage;
                    GroupedFlowable<K, V> groupedFlowablePoll = spscLinkedArrayQueue2.poll();
                    boolean z3 = groupedFlowablePoll == null;
                    if (!IsEnabledMessageCompanion(z2, z3, subscriber2, spscLinkedArrayQueue2)) {
                        if (z3) {
                            break;
                        }
                        subscriber2.onNext(groupedFlowablePoll);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (j2 == j && IsEnabledMessageCompanion(this.ToggleMessage, spscLinkedArrayQueue2.isEmpty(), subscriber2, spscLinkedArrayQueue2)) {
                    return;
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.WakelockPlusApiCompanioncodec2.addAndGet(-j2);
                    }
                    this.ICustomTabsCallback.request(j2);
                }
                iAddAndGet2 = addAndGet(-iAddAndGet2);
            } while (iAddAndGet2 != 0);
        }

        private boolean IsEnabledMessageCompanion(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            if (this.IsEnabledMessage.get()) {
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (this.ColorUtils) {
                if (!z || !z2) {
                    return false;
                }
                Throwable th = this.Messages_gKt;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            if (!z) {
                return false;
            }
            Throwable th2 = this.Messages_gKt;
            if (th2 != null) {
                spscLinkedArrayQueue.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ArtificialStackFrames.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ArtificialStackFrames.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.WakelockPlusApiCodec = true;
            return 2;
        }
    }

    static final class EvictionAction<K, V> implements Consumer<GroupedUnicast<K, V>> {
        final Queue<GroupedUnicast<K, V>> ColorUtils;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Object obj) throws Exception {
            this.ColorUtils.offer((GroupedUnicast) obj);
        }

        EvictionAction(Queue<GroupedUnicast<K, V>> queue) {
            this.ColorUtils = queue;
        }
    }

    static final class GroupedUnicast<K, T> extends GroupedFlowable<K, T> {
        final State<T, K> ColorUtils;

        public static <T, K> GroupedUnicast<K, T> ColorUtilsCompanion(K k, int i, GroupBySubscriber<?, K, T> groupBySubscriber, boolean z) {
            return new GroupedUnicast<>(k, new State(i, groupBySubscriber, k, z));
        }

        private GroupedUnicast(K k, State<T, K> state) {
            super(k);
            this.ColorUtils = state;
        }

        @Override // io.reactivex.Flowable
        public final void subscribeActual(Subscriber<? super T> subscriber) {
            this.ColorUtils.subscribe(subscriber);
        }
    }

    static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {
        Throwable ColorUtils;
        final boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final GroupBySubscriber<?, K, T> Messages_gKt;
        final K ToggleMessage;
        boolean WakelockPlusApi;
        int WakelockPlusApiCompanion;
        final SpscLinkedArrayQueue<T> WakelockPlusApiCompanionExternalSyntheticLambda0;
        final AtomicLong ArtificialStackFrames = new AtomicLong();
        final AtomicBoolean IsEnabledMessage = new AtomicBoolean();
        final AtomicReference<Subscriber<? super T>> IsEnabledMessageCompanion = new AtomicReference<>();
        final AtomicBoolean ToggleMessageCompanion = new AtomicBoolean();

        State(int i, GroupBySubscriber<?, K, T> groupBySubscriber, K k, boolean z) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new SpscLinkedArrayQueue<>(i);
            this.Messages_gKt = groupBySubscriber;
            this.ToggleMessage = k;
            this.ColorUtilsCompanion = z;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ArtificialStackFrames, j);
                if (getAndIncrement() == 0) {
                    if (this.WakelockPlusApi) {
                        ColorUtils();
                    } else {
                        IsEnabledMessageCompanion();
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage.compareAndSet(false, true)) {
                GroupBySubscriber<?, K, T> groupBySubscriber = this.Messages_gKt;
                Object obj = this.ToggleMessage;
                if (obj == null) {
                    obj = GroupBySubscriber.ColorUtilsCompanion;
                }
                groupBySubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1.remove(obj);
                if (groupBySubscriber.WakelockPlusApiCompanion.decrementAndGet() == 0) {
                    groupBySubscriber.ICustomTabsCallback.cancel();
                    if (groupBySubscriber.getAndIncrement() == 0) {
                        groupBySubscriber.ArtificialStackFrames.clear();
                    }
                }
            }
        }

        @Override // org.reactivestreams.Publisher
        public final void subscribe(Subscriber<? super T> subscriber) {
            if (this.ToggleMessageCompanion.compareAndSet(false, true)) {
                subscriber.onSubscribe(this);
                this.IsEnabledMessageCompanion.lazySet(subscriber);
                if (getAndIncrement() == 0) {
                    if (this.WakelockPlusApi) {
                        ColorUtils();
                        return;
                    } else {
                        IsEnabledMessageCompanion();
                        return;
                    }
                }
                return;
            }
            EmptySubscription.ColorUtils(new IllegalStateException("Only one Subscriber allowed!"), subscriber);
        }

        final void ColorUtils() {
            Throwable th;
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Subscriber<? super T> subscriber = this.IsEnabledMessageCompanion.get();
            int iAddAndGet = 1;
            while (true) {
                if (subscriber != null) {
                    if (this.IsEnabledMessage.get()) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z = this.FlutterError;
                    if (z && !this.ColorUtilsCompanion && (th = this.ColorUtils) != null) {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                    subscriber.onNext(null);
                    if (z) {
                        Throwable th2 = this.ColorUtils;
                        if (th2 != null) {
                            subscriber.onError(th2);
                            return;
                        } else {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (subscriber == null) {
                    subscriber = this.IsEnabledMessageCompanion.get();
                }
            }
        }

        final void IsEnabledMessageCompanion() {
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            boolean z = this.ColorUtilsCompanion;
            Subscriber<? super T> subscriber = this.IsEnabledMessageCompanion.get();
            int iAddAndGet = 1;
            while (true) {
                if (subscriber != null) {
                    long j = this.ArtificialStackFrames.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z2 = this.FlutterError;
                        T tPoll = spscLinkedArrayQueue.poll();
                        boolean z3 = tPoll == null;
                        if (!ColorUtilsCompanion(z2, z3, subscriber, z)) {
                            if (z3) {
                                break;
                            }
                            subscriber.onNext(tPoll);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (j2 == j && ColorUtilsCompanion(this.FlutterError, spscLinkedArrayQueue.isEmpty(), subscriber, z)) {
                        return;
                    }
                    if (j2 != 0) {
                        if (j != Long.MAX_VALUE) {
                            this.ArtificialStackFrames.addAndGet(-j2);
                        }
                        this.Messages_gKt.ICustomTabsCallback.request(j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (subscriber == null) {
                    subscriber = this.IsEnabledMessageCompanion.get();
                }
            }
        }

        private boolean ColorUtilsCompanion(boolean z, boolean z2, Subscriber<? super T> subscriber, boolean z3) {
            if (this.IsEnabledMessage.get()) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.ColorUtils;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.ColorUtils;
            if (th2 != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            T tPoll = this.WakelockPlusApiCompanionExternalSyntheticLambda0.poll();
            if (tPoll != null) {
                this.WakelockPlusApiCompanion++;
                return tPoll;
            }
            int i = this.WakelockPlusApiCompanion;
            if (i == 0) {
                return null;
            }
            this.WakelockPlusApiCompanion = 0;
            this.Messages_gKt.ICustomTabsCallback.request(i);
            return null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.WakelockPlusApi = true;
            return 2;
        }
    }
}
