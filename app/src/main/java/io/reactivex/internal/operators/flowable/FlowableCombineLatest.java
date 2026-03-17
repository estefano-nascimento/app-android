package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableMap;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableCombineLatest<T, R> extends Flowable<R> {
    final Iterable<? extends Publisher<? extends T>> ColorUtils;
    final Publisher<? extends T>[] ColorUtilsCompanion;
    final Function<? super Object[], ? extends R> FlutterError;
    final int IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;

    public FlowableCombineLatest(Publisher<? extends T>[] publisherArr, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.ColorUtilsCompanion = publisherArr;
        this.ColorUtils = null;
        this.FlutterError = function;
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = z;
    }

    public FlowableCombineLatest(Iterable<? extends Publisher<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.ColorUtilsCompanion = null;
        this.ColorUtils = iterable;
        this.FlutterError = function;
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.ColorUtilsCompanion;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator it = (Iterator) ObjectHelper.ColorUtils(this.ColorUtils.iterator(), "The iterator returned is null");
                length = 0;
                while (it.hasNext()) {
                    try {
                        try {
                            Publisher<? extends T> publisher = (Publisher) ObjectHelper.ColorUtils(it.next(), "The publisher returned by the iterator is null");
                            if (length == publisherArr.length) {
                                Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                                publisherArr = publisherArr2;
                            }
                            publisherArr[length] = publisher;
                            length++;
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            EmptySubscription.ColorUtils(th, subscriber);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        EmptySubscription.ColorUtils(th2, subscriber);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                EmptySubscription.ColorUtils(th3, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        int i = length;
        if (i == 0) {
            EmptySubscription.IsEnabledMessage(subscriber);
            return;
        }
        if (i == 1) {
            publisherArr[0].subscribe(new FlowableMap.MapSubscriber(subscriber, new SingletonArrayFunc()));
            return;
        }
        CombineLatestCoordinator combineLatestCoordinator = new CombineLatestCoordinator(subscriber, this.FlutterError, i, this.IsEnabledMessage, this.IsEnabledMessageCompanion);
        subscriber.onSubscribe(combineLatestCoordinator);
        CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = combineLatestCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1;
        for (int i2 = 0; i2 < i && !combineLatestCoordinator.ColorUtils && !combineLatestCoordinator.ColorUtilsCompanion; i2++) {
            publisherArr[i2].subscribe(combineLatestInnerSubscriberArr[i2]);
        }
    }

    static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
        volatile boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final boolean FlutterError;
        int IsEnabledMessage;
        final Function<? super Object[], ? extends R> IsEnabledMessageCompanion;
        int Messages_gKt;
        final AtomicReference<Throwable> ToggleMessage;
        boolean ToggleMessageCompanion;
        final Object[] WakelockPlusApi;
        final Subscriber<? super R> WakelockPlusApiCompanion;
        final SpscLinkedArrayQueue<Object> WakelockPlusApiCompanionExternalSyntheticLambda0;
        final CombineLatestInnerSubscriber<T>[] WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicLong WakelockPlusApiCompanioncodec2;

        CombineLatestCoordinator(Subscriber<? super R> subscriber, Function<? super Object[], ? extends R> function, int i, int i2, boolean z) {
            this.WakelockPlusApiCompanion = subscriber;
            this.IsEnabledMessageCompanion = function;
            CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = new CombineLatestInnerSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                combineLatestInnerSubscriberArr[i3] = new CombineLatestInnerSubscriber<>(this, i3, i2);
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = combineLatestInnerSubscriberArr;
            this.WakelockPlusApi = new Object[i];
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new SpscLinkedArrayQueue<>(i2);
            this.WakelockPlusApiCompanioncodec2 = new AtomicLong();
            this.ToggleMessage = new AtomicReference<>();
            this.FlutterError = z;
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
            this.ColorUtilsCompanion = true;
            for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriber);
            }
        }

        final void ColorUtils(int i, T t) {
            boolean z;
            synchronized (this) {
                Object[] objArr = this.WakelockPlusApi;
                int i2 = this.Messages_gKt;
                if (objArr[i] == null) {
                    i2++;
                    this.Messages_gKt = i2;
                }
                objArr[i] = t;
                if (objArr.length == i2) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1[i].ColorUtils();
            } else {
                IsEnabledMessageCompanion();
            }
        }

        final void FlutterError(int i) {
            int i2;
            synchronized (this) {
                Object[] objArr = this.WakelockPlusApi;
                if (objArr[i] != null && (i2 = this.IsEnabledMessage + 1) != objArr.length) {
                    this.IsEnabledMessage = i2;
                } else {
                    this.ColorUtils = true;
                    IsEnabledMessageCompanion();
                }
            }
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            if (this.ToggleMessageCompanion) {
                Subscriber<? super R> subscriber = this.WakelockPlusApiCompanion;
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                while (!this.ColorUtilsCompanion) {
                    Throwable th = this.ToggleMessage.get();
                    if (th != null) {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                    boolean z = this.ColorUtils;
                    boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                    if (!zIsEmpty) {
                        subscriber.onNext(null);
                    }
                    if (z && zIsEmpty) {
                        subscriber.onComplete();
                        return;
                    } else {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
                spscLinkedArrayQueue.clear();
                return;
            }
            Subscriber<? super R> subscriber2 = this.WakelockPlusApiCompanion;
            SpscLinkedArrayQueue<?> spscLinkedArrayQueue2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            int iAddAndGet2 = 1;
            do {
                long j = this.WakelockPlusApiCompanioncodec2.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z2 = this.ColorUtils;
                    Object objPoll = spscLinkedArrayQueue2.poll();
                    boolean z3 = objPoll == null;
                    if (IsEnabledMessageCompanion(z2, z3, subscriber2, spscLinkedArrayQueue2)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    try {
                        subscriber2.onNext((Object) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply((Object[]) spscLinkedArrayQueue2.poll()), "The combiner returned a null value"));
                        ((CombineLatestInnerSubscriber) objPoll).ColorUtils();
                        j2++;
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                            SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriber);
                        }
                        ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th2);
                        subscriber2.onError(ExceptionHelper.ColorUtils(this.ToggleMessage));
                        return;
                    }
                }
                if (j2 == j && IsEnabledMessageCompanion(this.ColorUtils, spscLinkedArrayQueue2.isEmpty(), subscriber2, spscLinkedArrayQueue2)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.WakelockPlusApiCompanioncodec2.addAndGet(-j2);
                }
                iAddAndGet2 = addAndGet(-iAddAndGet2);
            } while (iAddAndGet2 != 0);
        }

        private boolean IsEnabledMessageCompanion(boolean z, boolean z2, Subscriber<?> subscriber, SpscLinkedArrayQueue<?> spscLinkedArrayQueue) {
            int i = 0;
            if (this.ColorUtilsCompanion) {
                CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                int length = combineLatestInnerSubscriberArr.length;
                while (i < length) {
                    SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriberArr[i]);
                    i++;
                }
                spscLinkedArrayQueue.clear();
                return true;
            }
            if (z) {
                if (!this.FlutterError) {
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessage);
                    if (thColorUtils != null && thColorUtils != ExceptionHelper.IsEnabledMessage) {
                        CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        int length2 = combineLatestInnerSubscriberArr2.length;
                        while (i < length2) {
                            SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriberArr2[i]);
                            i++;
                        }
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(thColorUtils);
                        return true;
                    }
                    if (z2) {
                        CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        int length3 = combineLatestInnerSubscriberArr3.length;
                        while (i < length3) {
                            SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriberArr3[i]);
                            i++;
                        }
                        subscriber.onComplete();
                        return true;
                    }
                } else if (z2) {
                    CombineLatestInnerSubscriber<T>[] combineLatestInnerSubscriberArr4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    int length4 = combineLatestInnerSubscriberArr4.length;
                    while (i < length4) {
                        SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriberArr4[i]);
                        i++;
                    }
                    Throwable thColorUtils2 = ExceptionHelper.ColorUtils(this.ToggleMessage);
                    if (thColorUtils2 != null && thColorUtils2 != ExceptionHelper.IsEnabledMessage) {
                        subscriber.onError(thColorUtils2);
                    } else {
                        subscriber.onComplete();
                    }
                    return true;
                }
            }
            return false;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final R poll() throws Exception {
            Object objPoll = this.WakelockPlusApiCompanionExternalSyntheticLambda0.poll();
            if (objPoll == null) {
                return null;
            }
            R r = (R) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply((Object[]) this.WakelockPlusApiCompanionExternalSyntheticLambda0.poll()), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber) objPoll).ColorUtils();
            return r;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda0.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int i2 = i & 2;
            this.ToggleMessageCompanion = i2 != 0;
            return i2;
        }
    }

    static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        final int ColorUtils;
        final CombineLatestCoordinator<T, ?> ColorUtilsCompanion;
        final int FlutterError;
        int IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> combineLatestCoordinator, int i, int i2) {
            this.ColorUtilsCompanion = combineLatestCoordinator;
            this.FlutterError = i;
            this.IsEnabledMessageCompanion = i2;
            this.ColorUtils = i2 - (i2 >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, this.IsEnabledMessageCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtilsCompanion.ColorUtils(this.FlutterError, t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            CombineLatestCoordinator<T, ?> combineLatestCoordinator = this.ColorUtilsCompanion;
            int i = this.FlutterError;
            if (!ExceptionHelper.IsEnabledMessageCompanion(combineLatestCoordinator.ToggleMessage, th)) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            if (!combineLatestCoordinator.FlutterError) {
                for (CombineLatestInnerSubscriber<T> combineLatestInnerSubscriber : combineLatestCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    SubscriptionHelper.IsEnabledMessage(combineLatestInnerSubscriber);
                }
                combineLatestCoordinator.ColorUtils = true;
                combineLatestCoordinator.IsEnabledMessageCompanion();
                return;
            }
            combineLatestCoordinator.FlutterError(i);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion.FlutterError(this.FlutterError);
        }

        public final void ColorUtils() {
            int i = this.IsEnabledMessage + 1;
            if (i != this.ColorUtils) {
                this.IsEnabledMessage = i;
            } else {
                this.IsEnabledMessage = 0;
                get().request(i);
            }
        }
    }

    final class SingletonArrayFunc implements Function<T, R> {
        SingletonArrayFunc() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.lang.Object[]] */
        @Override // io.reactivex.functions.Function
        public final R apply(T t) throws Exception {
            return FlowableCombineLatest.this.FlutterError.apply(new Object[]{t});
        }
    }
}
