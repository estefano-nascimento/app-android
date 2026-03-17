package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class UnicastProcessor<T> extends FlowableProcessor<T> {
    final BasicIntQueueSubscription<T> ArtificialStackFrames;
    volatile boolean ColorUtils;
    volatile boolean ColorUtilsCompanion;
    final AtomicReference<Subscriber<? super T>> FlutterError;
    final boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    final AtomicReference<Runnable> Messages_gKt;
    final SpscLinkedArrayQueue<T> ToggleMessage;
    Throwable ToggleMessageCompanion;
    final AtomicBoolean WakelockPlusApi;
    final AtomicLong WakelockPlusApiCompanion;

    @CheckReturnValue
    public static <T> UnicastProcessor<T> ColorUtils() {
        return new UnicastProcessor<>(bufferSize());
    }

    @CheckReturnValue
    public static <T> UnicastProcessor<T> IsEnabledMessageCompanion(int i) {
        return new UnicastProcessor<>(i);
    }

    @CheckReturnValue
    public static <T> UnicastProcessor<T> IsEnabledMessageCompanion(int i, Runnable runnable) {
        ObjectHelper.ColorUtils(runnable, "onTerminate");
        return new UnicastProcessor<>(i, runnable);
    }

    private UnicastProcessor(int i) {
        this(i, null, (byte) 0);
    }

    private UnicastProcessor(int i, Runnable runnable) {
        this(i, runnable, (byte) 0);
    }

    private UnicastProcessor(int i, Runnable runnable, byte b) {
        this.ToggleMessage = new SpscLinkedArrayQueue<>(ObjectHelper.IsEnabledMessageCompanion(i, "capacityHint"));
        this.Messages_gKt = new AtomicReference<>(runnable);
        this.IsEnabledMessage = true;
        this.FlutterError = new AtomicReference<>();
        this.WakelockPlusApi = new AtomicBoolean();
        this.ArtificialStackFrames = new UnicastQueueSubscription();
        this.WakelockPlusApiCompanion = new AtomicLong();
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void ColorUtilsCompanion() {
        long j;
        if (this.ArtificialStackFrames.getAndIncrement() != 0) {
            return;
        }
        int i = 1;
        Subscriber<? super T> subscriber = this.FlutterError.get();
        int iAddAndGet = 1;
        while (subscriber == null) {
            iAddAndGet = this.ArtificialStackFrames.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            subscriber = this.FlutterError.get();
            i = 1;
        }
        if (this.IsEnabledMessageCompanion) {
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.ToggleMessage;
            boolean z = this.IsEnabledMessage;
            int iAddAndGet2 = i;
            while (!this.ColorUtilsCompanion) {
                boolean z2 = this.ColorUtils;
                if ((!z) && z2 && this.ToggleMessageCompanion != null) {
                    spscLinkedArrayQueue.clear();
                    this.FlutterError.lazySet(null);
                    subscriber.onError(this.ToggleMessageCompanion);
                    return;
                }
                subscriber.onNext(null);
                if (z2) {
                    this.FlutterError.lazySet(null);
                    Throwable th = this.ToggleMessageCompanion;
                    if (th != null) {
                        subscriber.onError(th);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                iAddAndGet2 = this.ArtificialStackFrames.addAndGet(-iAddAndGet2);
                if (iAddAndGet2 == 0) {
                    return;
                }
            }
            spscLinkedArrayQueue.clear();
            this.FlutterError.lazySet(null);
            return;
        }
        SpscLinkedArrayQueue<T> spscLinkedArrayQueue2 = this.ToggleMessage;
        boolean z3 = !this.IsEnabledMessage;
        int iAddAndGet3 = i;
        while (true) {
            long j2 = this.WakelockPlusApiCompanion.get();
            long j3 = 0;
            while (true) {
                if (j2 == j3) {
                    j = j3;
                    break;
                }
                boolean z4 = this.ColorUtils;
                T tPoll = spscLinkedArrayQueue2.poll();
                int i2 = tPoll == null ? i : 0;
                j = j3;
                if (!FlutterError(z3, z4, i2, subscriber, spscLinkedArrayQueue2)) {
                    if (i2 != 0) {
                        break;
                    }
                    subscriber.onNext(tPoll);
                    j3 = j + 1;
                    i = 1;
                } else {
                    return;
                }
            }
            if (j2 == j3 && FlutterError(z3, this.ColorUtils, spscLinkedArrayQueue2.isEmpty(), subscriber, spscLinkedArrayQueue2)) {
                return;
            }
            if (j != 0 && j2 != Long.MAX_VALUE) {
                this.WakelockPlusApiCompanion.addAndGet(-j);
            }
            iAddAndGet3 = this.ArtificialStackFrames.addAndGet(-iAddAndGet3);
            if (iAddAndGet3 == 0) {
                return;
            } else {
                i = 1;
            }
        }
    }

    private boolean FlutterError(boolean z, boolean z2, boolean z3, Subscriber<? super T> subscriber, SpscLinkedArrayQueue<T> spscLinkedArrayQueue) {
        if (this.ColorUtilsCompanion) {
            spscLinkedArrayQueue.clear();
            this.FlutterError.lazySet(null);
            return true;
        }
        if (!z2) {
            return false;
        }
        if (z && this.ToggleMessageCompanion != null) {
            spscLinkedArrayQueue.clear();
            this.FlutterError.lazySet(null);
            subscriber.onError(this.ToggleMessageCompanion);
            return true;
        }
        if (!z3) {
            return false;
        }
        Throwable th = this.ToggleMessageCompanion;
        this.FlutterError.lazySet(null);
        if (th != null) {
            subscriber.onError(th);
        } else {
            subscriber.onComplete();
        }
        return true;
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (this.ColorUtils || this.ColorUtilsCompanion) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ColorUtils || this.ColorUtilsCompanion) {
            return;
        }
        this.ToggleMessage.offer(t);
        ColorUtilsCompanion();
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ColorUtils || this.ColorUtilsCompanion) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ToggleMessageCompanion = th;
        this.ColorUtils = true;
        Runnable andSet = this.Messages_gKt.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
        ColorUtilsCompanion();
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.ColorUtils || this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtils = true;
        Runnable andSet = this.Messages_gKt.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
        ColorUtilsCompanion();
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (!this.WakelockPlusApi.get() && this.WakelockPlusApi.compareAndSet(false, true)) {
            subscriber.onSubscribe(this.ArtificialStackFrames);
            this.FlutterError.set(subscriber);
            if (this.ColorUtilsCompanion) {
                this.FlutterError.lazySet(null);
                return;
            } else {
                ColorUtilsCompanion();
                return;
            }
        }
        EmptySubscription.ColorUtils(new IllegalStateException("This processor allows only a single Subscriber"), subscriber);
    }

    final class UnicastQueueSubscription extends BasicIntQueueSubscription<T> {
        UnicastQueueSubscription() {
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            return UnicastProcessor.this.ToggleMessage.poll();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return UnicastProcessor.this.ToggleMessage.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            UnicastProcessor.this.ToggleMessage.clear();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            UnicastProcessor.this.IsEnabledMessageCompanion = true;
            return 2;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(UnicastProcessor.this.WakelockPlusApiCompanion, j);
                UnicastProcessor.this.ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (UnicastProcessor.this.ColorUtilsCompanion) {
                return;
            }
            UnicastProcessor.this.ColorUtilsCompanion = true;
            Runnable andSet = UnicastProcessor.this.Messages_gKt.getAndSet(null);
            if (andSet != null) {
                andSet.run();
            }
            if (UnicastProcessor.this.IsEnabledMessageCompanion || UnicastProcessor.this.ArtificialStackFrames.getAndIncrement() != 0) {
                return;
            }
            UnicastProcessor.this.ToggleMessage.clear();
            UnicastProcessor.this.FlutterError.lazySet(null);
        }
    }
}
