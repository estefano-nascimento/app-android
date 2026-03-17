package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeMergeArray<T> extends Flowable<T> {
    final MaybeSource<? extends T>[] IsEnabledMessageCompanion;

    interface SimpleQueueWithConsumerIndex<T> extends SimpleQueue<T> {
        void ColorUtils();

        int ColorUtilsCompanion();

        int FlutterError();

        T peek();

        @Override // java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, io.reactivex.internal.fuseable.SimpleQueue
        T poll();
    }

    public MaybeMergeArray(MaybeSource<? extends T>[] maybeSourceArr) {
        this.IsEnabledMessageCompanion = maybeSourceArr;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SimpleQueueWithConsumerIndex clqSimpleQueue;
        MaybeSource[] maybeSourceArr = this.IsEnabledMessageCompanion;
        int length = maybeSourceArr.length;
        if (length <= bufferSize()) {
            clqSimpleQueue = new MpscFillOnceSimpleQueue(length);
        } else {
            clqSimpleQueue = new ClqSimpleQueue();
        }
        MergeMaybeObserver mergeMaybeObserver = new MergeMaybeObserver(subscriber, length, clqSimpleQueue);
        subscriber.onSubscribe(mergeMaybeObserver);
        AtomicThrowable atomicThrowable = mergeMaybeObserver.ColorUtilsCompanion;
        for (MaybeSource maybeSource : maybeSourceArr) {
            if (mergeMaybeObserver.IsEnabledMessage || atomicThrowable.get() != null) {
                return;
            }
            maybeSource.subscribe(mergeMaybeObserver);
        }
    }

    static final class MergeMaybeObserver<T> extends BasicIntQueueSubscription<T> implements MaybeObserver<T> {
        boolean ColorUtils;
        long FlutterError;
        volatile boolean IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final SimpleQueueWithConsumerIndex<Object> Messages_gKt;
        final int ToggleMessageCompanion;
        final CompositeDisposable WakelockPlusApi = new CompositeDisposable();
        final AtomicLong WakelockPlusApiCompanion = new AtomicLong();
        final AtomicThrowable ColorUtilsCompanion = new AtomicThrowable();

        MergeMaybeObserver(Subscriber<? super T> subscriber, int i, SimpleQueueWithConsumerIndex<Object> simpleQueueWithConsumerIndex) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ToggleMessageCompanion = i;
            this.Messages_gKt = simpleQueueWithConsumerIndex;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T t;
            do {
                t = (T) this.Messages_gKt.poll();
            } while (t == NotificationLite.COMPLETE);
            return t;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.Messages_gKt.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.Messages_gKt.clear();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j);
                IsEnabledMessageCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.WakelockPlusApi.dispose();
            if (getAndIncrement() == 0) {
                this.Messages_gKt.clear();
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            this.WakelockPlusApi.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.Messages_gKt.offer(t);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.Messages_gKt.offer(NotificationLite.COMPLETE);
            IsEnabledMessageCompanion();
        }

        private void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            if (this.ColorUtils) {
                Subscriber<? super T> subscriber = this.IsEnabledMessageCompanion;
                SimpleQueueWithConsumerIndex<Object> simpleQueueWithConsumerIndex = this.Messages_gKt;
                int iAddAndGet2 = 1;
                while (!this.IsEnabledMessage) {
                    Throwable th = this.ColorUtilsCompanion.get();
                    if (th != null) {
                        simpleQueueWithConsumerIndex.clear();
                        subscriber.onError(th);
                        return;
                    }
                    boolean z = simpleQueueWithConsumerIndex.ColorUtilsCompanion() == this.ToggleMessageCompanion;
                    if (!simpleQueueWithConsumerIndex.isEmpty()) {
                        subscriber.onNext(null);
                    }
                    if (z) {
                        subscriber.onComplete();
                        return;
                    } else {
                        iAddAndGet2 = addAndGet(-iAddAndGet2);
                        if (iAddAndGet2 == 0) {
                            return;
                        }
                    }
                }
                simpleQueueWithConsumerIndex.clear();
                return;
            }
            Subscriber<? super T> subscriber2 = this.IsEnabledMessageCompanion;
            SimpleQueueWithConsumerIndex<Object> simpleQueueWithConsumerIndex2 = this.Messages_gKt;
            long j = this.FlutterError;
            do {
                long j2 = this.WakelockPlusApiCompanion.get();
                while (j != j2) {
                    if (this.IsEnabledMessage) {
                        simpleQueueWithConsumerIndex2.clear();
                        return;
                    }
                    if (this.ColorUtilsCompanion.get() != null) {
                        simpleQueueWithConsumerIndex2.clear();
                        subscriber2.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    } else {
                        if (simpleQueueWithConsumerIndex2.FlutterError() == this.ToggleMessageCompanion) {
                            subscriber2.onComplete();
                            return;
                        }
                        Object objPoll = simpleQueueWithConsumerIndex2.poll();
                        if (objPoll == null) {
                            break;
                        } else if (objPoll != NotificationLite.COMPLETE) {
                            subscriber2.onNext(objPoll);
                            j++;
                        }
                    }
                }
                if (j == j2) {
                    if (this.ColorUtilsCompanion.get() != null) {
                        simpleQueueWithConsumerIndex2.clear();
                        subscriber2.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                        return;
                    } else {
                        while (simpleQueueWithConsumerIndex2.peek() == NotificationLite.COMPLETE) {
                            simpleQueueWithConsumerIndex2.ColorUtils();
                        }
                        if (simpleQueueWithConsumerIndex2.FlutterError() == this.ToggleMessageCompanion) {
                            subscriber2.onComplete();
                            return;
                        }
                    }
                }
                this.FlutterError = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th)) {
                this.WakelockPlusApi.dispose();
                this.Messages_gKt.offer(NotificationLite.COMPLETE);
                IsEnabledMessageCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.ColorUtils = true;
            return 2;
        }
    }

    static final class MpscFillOnceSimpleQueue<T> extends AtomicReferenceArray<T> implements SimpleQueueWithConsumerIndex<T> {
        int ColorUtils;
        final AtomicInteger ColorUtilsCompanion;

        MpscFillOnceSimpleQueue(int i) {
            super(i);
            this.ColorUtilsCompanion = new AtomicInteger();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean offer(T t) {
            ObjectHelper.ColorUtils((Object) t, "value is null");
            int andIncrement = this.ColorUtilsCompanion.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t);
            return true;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, java.util.Queue, io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            int i = this.ColorUtils;
            if (i == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.ColorUtilsCompanion;
            do {
                T t = get(i);
                if (t != null) {
                    this.ColorUtils = i + 1;
                    lazySet(i, null);
                    return t;
                }
            } while (atomicInteger.get() != i);
            return null;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final T peek() {
            int i = this.ColorUtils;
            if (i == length()) {
                return null;
            }
            return get(i);
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final void ColorUtils() {
            int i = this.ColorUtils;
            lazySet(i, null);
            this.ColorUtils = i + 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtils == this.ColorUtilsCompanion.get();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final int ColorUtilsCompanion() {
            return this.ColorUtilsCompanion.get();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final int FlutterError() {
            return this.ColorUtils;
        }
    }

    static final class ClqSimpleQueue<T> extends ConcurrentLinkedQueue<T> implements SimpleQueueWithConsumerIndex<T> {
        int ColorUtilsCompanion;
        final AtomicInteger IsEnabledMessageCompanion = new AtomicInteger();

        ClqSimpleQueue() {
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.fuseable.SimpleQueue
        public final boolean offer(T t) {
            this.IsEnabledMessageCompanion.getAndIncrement();
            return super.offer(t);
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex, io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            T t = (T) super.poll();
            if (t != null) {
                this.ColorUtilsCompanion++;
            }
            return t;
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessageCompanion.get();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final void ColorUtils() {
            poll();
        }

        @Override // io.reactivex.internal.operators.maybe.MaybeMergeArray.SimpleQueueWithConsumerIndex
        public final int FlutterError() {
            return this.ColorUtilsCompanion;
        }
    }
}
