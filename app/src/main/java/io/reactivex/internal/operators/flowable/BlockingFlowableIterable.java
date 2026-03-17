package io.reactivex.internal.operators.flowable;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingFlowableIterable<T> implements Iterable<T> {
    final Flowable<T> ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public BlockingFlowableIterable(Flowable<T> flowable, int i) {
        this.ColorUtilsCompanion = flowable;
        this.IsEnabledMessageCompanion = i;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        BlockingFlowableIterator blockingFlowableIterator = new BlockingFlowableIterator(this.IsEnabledMessageCompanion);
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) blockingFlowableIterator);
        return blockingFlowableIterator;
    }

    static final class BlockingFlowableIterator<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Iterator<T>, Runnable, Disposable {
        volatile boolean ColorUtils;
        Throwable ColorUtilsCompanion;
        final long FlutterError;
        final long IsEnabledMessage;
        final Condition IsEnabledMessageCompanion;
        long ToggleMessage;
        final SpscArrayQueue<T> ToggleMessageCompanion;
        final Lock WakelockPlusApi;

        BlockingFlowableIterator(int i) {
            this.ToggleMessageCompanion = new SpscArrayQueue<>(i);
            this.FlutterError = i;
            this.IsEnabledMessage = i - (i >> 2);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.WakelockPlusApi = reentrantLock;
            this.IsEnabledMessageCompanion = reentrantLock.newCondition();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            while (true) {
                boolean z = this.ColorUtils;
                boolean zIsEmpty = this.ToggleMessageCompanion.isEmpty();
                if (z) {
                    Throwable th = this.ColorUtilsCompanion;
                    if (th != null) {
                        throw ExceptionHelper.ColorUtilsCompanion(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                BlockingHelper.IsEnabledMessageCompanion();
                this.WakelockPlusApi.lock();
                while (!this.ColorUtils && this.ToggleMessageCompanion.isEmpty()) {
                    try {
                        try {
                            this.IsEnabledMessageCompanion.await();
                        } catch (InterruptedException e) {
                            run();
                            throw ExceptionHelper.ColorUtilsCompanion(e);
                        }
                    } finally {
                        this.WakelockPlusApi.unlock();
                    }
                }
            }
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext()) {
                T tPoll = this.ToggleMessageCompanion.poll();
                long j = this.ToggleMessage + 1;
                if (j == this.IsEnabledMessage) {
                    this.ToggleMessage = 0L;
                    get().request(j);
                } else {
                    this.ToggleMessage = j;
                }
                return tPoll;
            }
            throw new NoSuchElementException();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, this.FlutterError);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (!this.ToggleMessageCompanion.offer(t)) {
                SubscriptionHelper.IsEnabledMessage(this);
                onError(new MissingBackpressureException("Queue full?!"));
            } else {
                ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = th;
            this.ColorUtils = true;
            ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils = true;
            ColorUtils();
        }

        private void ColorUtils() {
            this.WakelockPlusApi.lock();
            try {
                this.IsEnabledMessageCompanion.signalAll();
            } finally {
                this.WakelockPlusApi.unlock();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            SubscriptionHelper.IsEnabledMessage(this);
            ColorUtils();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException(ProductAction.ACTION_REMOVE);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }
    }
}
