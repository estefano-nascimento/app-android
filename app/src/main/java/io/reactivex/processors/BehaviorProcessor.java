package io.reactivex.processors;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class BehaviorProcessor<T> extends FlowableProcessor<T> {
    final ReadWriteLock FlutterError;
    long IsEnabledMessage;
    final AtomicReference<BehaviorSubscription<T>[]> Messages_gKt;
    final Lock ToggleMessage;
    final AtomicReference<Object> ToggleMessageCompanion = new AtomicReference<>();
    final Lock WakelockPlusApi;
    final AtomicReference<Throwable> WakelockPlusApiCompanion;
    static final Object[] ColorUtilsCompanion = new Object[0];
    static final BehaviorSubscription[] IsEnabledMessageCompanion = new BehaviorSubscription[0];
    static final BehaviorSubscription[] ColorUtils = new BehaviorSubscription[0];

    BehaviorProcessor() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.FlutterError = reentrantReadWriteLock;
        this.ToggleMessage = reentrantReadWriteLock.readLock();
        this.WakelockPlusApi = reentrantReadWriteLock.writeLock();
        this.Messages_gKt = new AtomicReference<>(IsEnabledMessageCompanion);
        this.WakelockPlusApiCompanion = new AtomicReference<>();
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        BehaviorSubscription<T> behaviorSubscription = new BehaviorSubscription<>(subscriber, this);
        subscriber.onSubscribe(behaviorSubscription);
        do {
            behaviorSubscriptionArr = this.Messages_gKt.get();
            if (behaviorSubscriptionArr == ColorUtils) {
                Throwable th = this.WakelockPlusApiCompanion.get();
                if (th == ExceptionHelper.IsEnabledMessage) {
                    subscriber.onComplete();
                    return;
                } else {
                    subscriber.onError(th);
                    return;
                }
            }
            int length = behaviorSubscriptionArr.length;
            behaviorSubscriptionArr2 = new BehaviorSubscription[length + 1];
            System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr2, 0, length);
            behaviorSubscriptionArr2[length] = behaviorSubscription;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.Messages_gKt, behaviorSubscriptionArr, behaviorSubscriptionArr2));
        if (behaviorSubscription.ColorUtils) {
            IsEnabledMessage((BehaviorSubscription) behaviorSubscription);
            return;
        }
        if (behaviorSubscription.ColorUtils) {
            return;
        }
        synchronized (behaviorSubscription) {
            if (behaviorSubscription.ColorUtils) {
                return;
            }
            if (behaviorSubscription.ToggleMessageCompanion) {
                return;
            }
            BehaviorProcessor<T> behaviorProcessor = behaviorSubscription.Messages_gKt;
            Lock lock = behaviorProcessor.ToggleMessage;
            lock.lock();
            behaviorSubscription.FlutterError = behaviorProcessor.IsEnabledMessage;
            Object obj = behaviorProcessor.ToggleMessageCompanion.get();
            lock.unlock();
            behaviorSubscription.IsEnabledMessage = obj != null;
            behaviorSubscription.ToggleMessageCompanion = true;
            if (obj == null || behaviorSubscription.test(obj)) {
                return;
            }
            while (!behaviorSubscription.ColorUtils) {
                synchronized (behaviorSubscription) {
                    appendOnlyLinkedArrayList = behaviorSubscription.WakelockPlusApiCompanion;
                    if (appendOnlyLinkedArrayList == null) {
                        behaviorSubscription.IsEnabledMessage = false;
                        return;
                    }
                    behaviorSubscription.WakelockPlusApiCompanion = null;
                }
                appendOnlyLinkedArrayList.IsEnabledMessageCompanion(behaviorSubscription);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (this.WakelockPlusApiCompanion.get() != null) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.WakelockPlusApiCompanion.get() != null) {
            return;
        }
        Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(t);
        ColorUtilsCompanion(objIsEnabledMessageCompanion);
        for (BehaviorSubscription<T> behaviorSubscription : this.Messages_gKt.get()) {
            behaviorSubscription.IsEnabledMessageCompanion(objIsEnabledMessageCompanion, this.IsEnabledMessage);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanion, null, th)) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(th);
        for (BehaviorSubscription<T> behaviorSubscription : IsEnabledMessage(objIsEnabledMessageCompanion)) {
            behaviorSubscription.IsEnabledMessageCompanion(objIsEnabledMessageCompanion, this.IsEnabledMessage);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanion, null, ExceptionHelper.IsEnabledMessage)) {
            Object objColorUtils = NotificationLite.ColorUtils();
            for (BehaviorSubscription<T> behaviorSubscription : IsEnabledMessage(objColorUtils)) {
                behaviorSubscription.IsEnabledMessageCompanion(objColorUtils, this.IsEnabledMessage);
            }
        }
    }

    final void IsEnabledMessage(BehaviorSubscription<T> behaviorSubscription) {
        BehaviorSubscription<T>[] behaviorSubscriptionArr;
        BehaviorSubscription[] behaviorSubscriptionArr2;
        do {
            behaviorSubscriptionArr = this.Messages_gKt.get();
            int length = behaviorSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (behaviorSubscriptionArr[i] == behaviorSubscription) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                behaviorSubscriptionArr2 = IsEnabledMessageCompanion;
            } else {
                BehaviorSubscription[] behaviorSubscriptionArr3 = new BehaviorSubscription[length - 1];
                System.arraycopy(behaviorSubscriptionArr, 0, behaviorSubscriptionArr3, 0, i);
                System.arraycopy(behaviorSubscriptionArr, i + 1, behaviorSubscriptionArr3, i, (length - i) - 1);
                behaviorSubscriptionArr2 = behaviorSubscriptionArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.Messages_gKt, behaviorSubscriptionArr, behaviorSubscriptionArr2));
    }

    private BehaviorSubscription<T>[] IsEnabledMessage(Object obj) {
        BehaviorSubscription<T>[] andSet = this.Messages_gKt.get();
        BehaviorSubscription<T>[] behaviorSubscriptionArr = ColorUtils;
        if (andSet != behaviorSubscriptionArr && (andSet = this.Messages_gKt.getAndSet(behaviorSubscriptionArr)) != behaviorSubscriptionArr) {
            ColorUtilsCompanion(obj);
        }
        return andSet;
    }

    private void ColorUtilsCompanion(Object obj) {
        Lock lock = this.WakelockPlusApi;
        lock.lock();
        this.IsEnabledMessage++;
        this.ToggleMessageCompanion.lazySet(obj);
        lock.unlock();
    }

    static final class BehaviorSubscription<T> extends AtomicLong implements Subscription, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {
        volatile boolean ColorUtils;
        boolean ColorUtilsCompanion;
        long FlutterError;
        boolean IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final BehaviorProcessor<T> Messages_gKt;
        boolean ToggleMessageCompanion;
        AppendOnlyLinkedArrayList<Object> WakelockPlusApiCompanion;

        BehaviorSubscription(Subscriber<? super T> subscriber, BehaviorProcessor<T> behaviorProcessor) {
            this.IsEnabledMessageCompanion = subscriber;
            this.Messages_gKt = behaviorProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.Messages_gKt.IsEnabledMessage((BehaviorSubscription) this);
        }

        final void IsEnabledMessageCompanion(Object obj, long j) {
            if (this.ColorUtils) {
                return;
            }
            if (!this.ColorUtilsCompanion) {
                synchronized (this) {
                    if (this.ColorUtils) {
                        return;
                    }
                    if (this.FlutterError == j) {
                        return;
                    }
                    if (this.IsEnabledMessage) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.WakelockPlusApiCompanion;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                            this.WakelockPlusApiCompanion = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.FlutterError(obj);
                        return;
                    }
                    this.ToggleMessageCompanion = true;
                    this.ColorUtilsCompanion = true;
                }
            }
            test(obj);
        }

        @Override // io.reactivex.internal.util.AppendOnlyLinkedArrayList.NonThrowingPredicate, io.reactivex.functions.Predicate
        public final boolean test(Object obj) {
            if (this.ColorUtils) {
                return true;
            }
            if (NotificationLite.FlutterError(obj)) {
                this.IsEnabledMessageCompanion.onComplete();
                return true;
            }
            if (NotificationLite.ColorUtils(obj)) {
                this.IsEnabledMessageCompanion.onError(NotificationLite.IsEnabledMessage(obj));
                return true;
            }
            long j = get();
            if (j != 0) {
                this.IsEnabledMessageCompanion.onNext((Object) NotificationLite.ColorUtilsCompanion(obj));
                if (j == Long.MAX_VALUE) {
                    return false;
                }
                decrementAndGet();
                return false;
            }
            cancel();
            this.IsEnabledMessageCompanion.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            return true;
        }
    }
}
