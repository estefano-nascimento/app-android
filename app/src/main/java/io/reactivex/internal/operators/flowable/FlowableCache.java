package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> implements FlowableSubscriber<T> {
    volatile boolean ColorUtils;
    final int IsEnabledMessage;
    Throwable Messages_gKt;
    final Node<T> ToggleMessage;
    volatile long ToggleMessageCompanion;
    final AtomicReference<CacheSubscription<T>[]> WakelockPlusApi;
    int WakelockPlusApiCodec;
    final AtomicBoolean WakelockPlusApiCompanion;
    Node<T> WakelockPlusApiCompanionExternalSyntheticLambda1;
    static final CacheSubscription[] FlutterError = new CacheSubscription[0];
    static final CacheSubscription[] ColorUtilsCompanion = new CacheSubscription[0];

    public FlowableCache(Flowable<T> flowable, int i) {
        super(flowable);
        this.IsEnabledMessage = i;
        this.WakelockPlusApiCompanion = new AtomicBoolean();
        Node<T> node = new Node<>(i);
        this.ToggleMessage = node;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = node;
        this.WakelockPlusApi = new AtomicReference<>(FlutterError);
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        CacheSubscription<T>[] cacheSubscriptionArr;
        CacheSubscription[] cacheSubscriptionArr2;
        CacheSubscription<T> cacheSubscription = new CacheSubscription<>(subscriber, this);
        subscriber.onSubscribe(cacheSubscription);
        do {
            cacheSubscriptionArr = this.WakelockPlusApi.get();
            if (cacheSubscriptionArr == ColorUtilsCompanion) {
                break;
            }
            int length = cacheSubscriptionArr.length;
            cacheSubscriptionArr2 = new CacheSubscription[length + 1];
            System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr2, 0, length);
            cacheSubscriptionArr2[length] = cacheSubscription;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, cacheSubscriptionArr, cacheSubscriptionArr2));
        if (!this.WakelockPlusApiCompanion.get() && this.WakelockPlusApiCompanion.compareAndSet(false, true)) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) this);
        } else {
            IsEnabledMessageCompanion(cacheSubscription);
        }
    }

    final void IsEnabledMessageCompanion(CacheSubscription<T> cacheSubscription) {
        if (cacheSubscription.getAndIncrement() != 0) {
            return;
        }
        long j = cacheSubscription.ColorUtils;
        int i = cacheSubscription.IsEnabledMessage;
        Node<T> node = cacheSubscription.IsEnabledMessageCompanion;
        AtomicLong atomicLong = cacheSubscription.WakelockPlusApi;
        Subscriber<? super T> subscriber = cacheSubscription.FlutterError;
        int i2 = this.IsEnabledMessage;
        int iAddAndGet = 1;
        while (true) {
            boolean z = this.ColorUtils;
            boolean z2 = this.ToggleMessageCompanion == j;
            if (z && z2) {
                cacheSubscription.IsEnabledMessageCompanion = null;
                Throwable th = this.Messages_gKt;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            if (!z2) {
                long j2 = atomicLong.get();
                if (j2 == Long.MIN_VALUE) {
                    cacheSubscription.IsEnabledMessageCompanion = null;
                    return;
                } else if (j2 != j) {
                    if (i == i2) {
                        node = node.ColorUtilsCompanion;
                        i = 0;
                    }
                    subscriber.onNext(node.FlutterError[i]);
                    i++;
                    j++;
                }
            }
            cacheSubscription.ColorUtils = j;
            cacheSubscription.IsEnabledMessage = i;
            cacheSubscription.IsEnabledMessageCompanion = node;
            iAddAndGet = cacheSubscription.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        int i = this.WakelockPlusApiCodec;
        if (i == this.IsEnabledMessage) {
            Node<T> node = new Node<>(i);
            node.FlutterError[0] = t;
            this.WakelockPlusApiCodec = 1;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion = node;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = node;
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.FlutterError[i] = t;
            this.WakelockPlusApiCodec = i + 1;
        }
        this.ToggleMessageCompanion++;
        for (CacheSubscription<T> cacheSubscription : this.WakelockPlusApi.get()) {
            IsEnabledMessageCompanion(cacheSubscription);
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
        for (CacheSubscription<T> cacheSubscription : this.WakelockPlusApi.getAndSet(ColorUtilsCompanion)) {
            IsEnabledMessageCompanion(cacheSubscription);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        this.ColorUtils = true;
        for (CacheSubscription<T> cacheSubscription : this.WakelockPlusApi.getAndSet(ColorUtilsCompanion)) {
            IsEnabledMessageCompanion(cacheSubscription);
        }
    }

    static final class CacheSubscription<T> extends AtomicInteger implements Subscription {
        long ColorUtils;
        final FlowableCache<T> ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        int IsEnabledMessage;
        Node<T> IsEnabledMessageCompanion;
        final AtomicLong WakelockPlusApi = new AtomicLong();

        CacheSubscription(Subscriber<? super T> subscriber, FlowableCache<T> flowableCache) {
            this.FlutterError = subscriber;
            this.ColorUtilsCompanion = flowableCache;
            this.IsEnabledMessageCompanion = flowableCache.ToggleMessage;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtils(this.WakelockPlusApi, j);
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            CacheSubscription<T>[] cacheSubscriptionArr;
            CacheSubscription[] cacheSubscriptionArr2;
            if (this.WakelockPlusApi.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                FlowableCache<T> flowableCache = this.ColorUtilsCompanion;
                do {
                    cacheSubscriptionArr = flowableCache.WakelockPlusApi.get();
                    int length = cacheSubscriptionArr.length;
                    if (length == 0) {
                        return;
                    }
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            i = -1;
                            break;
                        } else if (cacheSubscriptionArr[i] == this) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (i < 0) {
                        return;
                    }
                    if (length == 1) {
                        cacheSubscriptionArr2 = FlowableCache.FlutterError;
                    } else {
                        CacheSubscription[] cacheSubscriptionArr3 = new CacheSubscription[length - 1];
                        System.arraycopy(cacheSubscriptionArr, 0, cacheSubscriptionArr3, 0, i);
                        System.arraycopy(cacheSubscriptionArr, i + 1, cacheSubscriptionArr3, i, (length - i) - 1);
                        cacheSubscriptionArr2 = cacheSubscriptionArr3;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(flowableCache.WakelockPlusApi, cacheSubscriptionArr, cacheSubscriptionArr2));
            }
        }
    }

    static final class Node<T> {
        volatile Node<T> ColorUtilsCompanion;
        final T[] FlutterError;

        Node(int i) {
            this.FlutterError = (T[]) new Object[i];
        }
    }
}
