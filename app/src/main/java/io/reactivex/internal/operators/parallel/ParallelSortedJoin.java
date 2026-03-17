package io.reactivex.internal.operators.parallel;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import defpackage.ColorUtils;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelSortedJoin<T> extends Flowable<T> {
    final Comparator<? super T> ColorUtils;
    final ParallelFlowable<List<T>> ColorUtilsCompanion;

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        SortedJoinSubscription sortedJoinSubscription = new SortedJoinSubscription(subscriber, this.ColorUtilsCompanion.FlutterError(), this.ColorUtils);
        subscriber.onSubscribe(sortedJoinSubscription);
        this.ColorUtilsCompanion.FlutterError(sortedJoinSubscription.WakelockPlusApi);
    }

    static final class SortedJoinSubscription<T> extends AtomicInteger implements Subscription {
        final Comparator<? super T> ColorUtils;
        final int[] ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        volatile boolean IsEnabledMessageCompanion;
        final List<T>[] Messages_gKt;
        final SortedJoinInnerSubscriber<T>[] WakelockPlusApi;
        final AtomicLong WakelockPlusApiCompanion = new AtomicLong();
        final AtomicInteger ToggleMessageCompanion = new AtomicInteger();
        final AtomicReference<Throwable> IsEnabledMessage = new AtomicReference<>();

        SortedJoinSubscription(Subscriber<? super T> subscriber, int i, Comparator<? super T> comparator) {
            this.FlutterError = subscriber;
            this.ColorUtils = comparator;
            SortedJoinInnerSubscriber<T>[] sortedJoinInnerSubscriberArr = new SortedJoinInnerSubscriber[i];
            for (int i2 = 0; i2 < i; i2++) {
                sortedJoinInnerSubscriberArr[i2] = new SortedJoinInnerSubscriber<>(this, i2);
            }
            this.WakelockPlusApi = sortedJoinInnerSubscriberArr;
            this.Messages_gKt = new List[i];
            this.ColorUtilsCompanion = new int[i];
            this.ToggleMessageCompanion.lazySet(i);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j);
                if (this.ToggleMessageCompanion.get() == 0) {
                    IsEnabledMessage();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            for (SortedJoinInnerSubscriber<T> sortedJoinInnerSubscriber : this.WakelockPlusApi) {
                SubscriptionHelper.IsEnabledMessage(sortedJoinInnerSubscriber);
            }
            if (getAndIncrement() == 0) {
                Arrays.fill(this.Messages_gKt, (Object) null);
            }
        }

        final void IsEnabledMessage() {
            T t;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = this.FlutterError;
            List<T>[] listArr = this.Messages_gKt;
            int[] iArr = this.ColorUtilsCompanion;
            int length = iArr.length;
            int i = 1;
            while (true) {
                long j = this.WakelockPlusApiCompanion.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.IsEnabledMessageCompanion) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th = this.IsEnabledMessage.get();
                    if (th != null) {
                        for (SortedJoinInnerSubscriber<T> sortedJoinInnerSubscriber : this.WakelockPlusApi) {
                            SubscriptionHelper.IsEnabledMessage(sortedJoinInnerSubscriber);
                        }
                        Arrays.fill(listArr, (Object) null);
                        subscriber.onError(th);
                        return;
                    }
                    int i2 = -1;
                    ColorUtils colorUtils = null;
                    for (int i3 = 0; i3 < length; i3++) {
                        List<T> list = listArr[i3];
                        int i4 = iArr[i3];
                        if (list.size() != i4) {
                            if (colorUtils == null) {
                                t = list.get(i4);
                            } else {
                                t = list.get(i4);
                                try {
                                    if (this.ColorUtils.compare(colorUtils, t) > 0) {
                                    }
                                } catch (Throwable th2) {
                                    Exceptions.ColorUtils(th2);
                                    for (SortedJoinInnerSubscriber<T> sortedJoinInnerSubscriber2 : this.WakelockPlusApi) {
                                        SubscriptionHelper.IsEnabledMessage(sortedJoinInnerSubscriber2);
                                    }
                                    Arrays.fill(listArr, (Object) null);
                                    if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, null, th2)) {
                                        RxJavaPlugins.IsEnabledMessageCompanion(th2);
                                    }
                                    subscriber.onError(this.IsEnabledMessage.get());
                                    return;
                                }
                            }
                            colorUtils = (Object) t;
                            i2 = i3;
                        }
                    }
                    if (colorUtils == null) {
                        Arrays.fill(listArr, (Object) null);
                        subscriber.onComplete();
                        return;
                    } else {
                        subscriber.onNext(colorUtils);
                        iArr[i2] = iArr[i2] + 1;
                        j2++;
                    }
                }
                if (j2 == j) {
                    if (this.IsEnabledMessageCompanion) {
                        Arrays.fill(listArr, (Object) null);
                        return;
                    }
                    Throwable th3 = this.IsEnabledMessage.get();
                    if (th3 != null) {
                        for (SortedJoinInnerSubscriber<T> sortedJoinInnerSubscriber3 : this.WakelockPlusApi) {
                            SubscriptionHelper.IsEnabledMessage(sortedJoinInnerSubscriber3);
                        }
                        Arrays.fill(listArr, (Object) null);
                        subscriber.onError(th3);
                        return;
                    }
                    for (int i5 = 0; i5 < length; i5++) {
                        if (iArr[i5] == listArr[i5].size()) {
                        }
                    }
                    Arrays.fill(listArr, (Object) null);
                    subscriber.onComplete();
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.WakelockPlusApiCompanion.addAndGet(-j2);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i && (iAddAndGet = addAndGet(-i)) == 0) {
                    return;
                } else {
                    i = iAddAndGet;
                }
            }
        }
    }

    static final class SortedJoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<List<T>> {
        final SortedJoinSubscription<T> ColorUtils;
        final int ColorUtilsCompanion;

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public final /* synthetic */ void onNext(Object obj) {
            SortedJoinSubscription<T> sortedJoinSubscription = this.ColorUtils;
            int i = this.ColorUtilsCompanion;
            sortedJoinSubscription.Messages_gKt[i] = (List) obj;
            if (sortedJoinSubscription.ToggleMessageCompanion.decrementAndGet() == 0) {
                sortedJoinSubscription.IsEnabledMessage();
            }
        }

        SortedJoinInnerSubscriber(SortedJoinSubscription<T> sortedJoinSubscription, int i) {
            this.ColorUtils = sortedJoinSubscription;
            this.ColorUtilsCompanion = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            SortedJoinSubscription<T> sortedJoinSubscription = this.ColorUtils;
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(sortedJoinSubscription.IsEnabledMessage, null, th)) {
                sortedJoinSubscription.IsEnabledMessage();
            } else if (th != sortedJoinSubscription.IsEnabledMessage.get()) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }
}
