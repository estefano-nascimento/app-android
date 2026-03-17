package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFlattenIterable<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Function<? super T, ? extends Iterable<? extends R>> FlutterError;
    final int IsEnabledMessage;

    public FlowableFlattenIterable(Flowable<T> flowable, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
        super(flowable);
        this.FlutterError = function;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        if (this.IsEnabledMessageCompanion instanceof Callable) {
            try {
                Object objCall = ((Callable) this.IsEnabledMessageCompanion).call();
                if (objCall == null) {
                    EmptySubscription.IsEnabledMessage(subscriber);
                    return;
                }
                try {
                    FlowableFromIterable.ColorUtilsCompanion(subscriber, this.FlutterError.apply(objCall).iterator());
                    return;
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
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new FlattenIterableSubscriber(subscriber, this.FlutterError, this.IsEnabledMessage));
    }

    static final class FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements FlowableSubscriber<T> {
        Iterator<? extends R> ColorUtils;
        final Subscriber<? super R> ColorUtilsCompanion;
        volatile boolean FlutterError;
        int IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final int ToggleMessage;
        int ToggleMessageCompanion;
        final int WakelockPlusApi;
        Subscription WakelockPlusApiCodec;
        final Function<? super T, ? extends Iterable<? extends R>> WakelockPlusApiCompanion;
        SimpleQueue<T> WakelockPlusApiCompanioncodec2;
        final AtomicReference<Throwable> Messages_gKt = new AtomicReference<>();
        final AtomicLong WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicLong();

        FlattenIterableSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function, int i) {
            this.ColorUtilsCompanion = subscriber;
            this.WakelockPlusApiCompanion = function;
            this.ToggleMessage = i;
            this.WakelockPlusApi = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCodec, subscription)) {
                this.WakelockPlusApiCodec = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.ToggleMessageCompanion = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanioncodec2 = queueSubscription;
                        this.IsEnabledMessageCompanion = true;
                        this.ColorUtilsCompanion.onSubscribe(this);
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ToggleMessageCompanion = iColorUtilsCompanion;
                        this.WakelockPlusApiCompanioncodec2 = queueSubscription;
                        this.ColorUtilsCompanion.onSubscribe(this);
                        subscription.request(this.ToggleMessage);
                        return;
                    }
                }
                this.WakelockPlusApiCompanioncodec2 = new SpscArrayQueue(this.ToggleMessage);
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(this.ToggleMessage);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            if (this.ToggleMessageCompanion == 0 && !this.WakelockPlusApiCompanioncodec2.offer(t)) {
                onError(new MissingBackpressureException("Queue is full?!"));
            } else {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (!this.IsEnabledMessageCompanion && ExceptionHelper.IsEnabledMessageCompanion(this.Messages_gKt, th)) {
                this.IsEnabledMessageCompanion = true;
                IsEnabledMessage();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, j);
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.WakelockPlusApiCodec.cancel();
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanioncodec2.clear();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:71:0x0124 A[PHI: r6
          0x0124: PHI (r6v4 java.util.Iterator<? extends R>) = (r6v3 java.util.Iterator<? extends R>), (r6v6 java.util.Iterator<? extends R>) binds: [B:31:0x0080, B:70:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void IsEnabledMessage() {
            /*
                Method dump skipped, instruction units count: 303
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlattenIterable.FlattenIterableSubscriber.IsEnabledMessage():void");
        }

        private void ColorUtils(boolean z) {
            if (z) {
                int i = this.IsEnabledMessage + 1;
                if (i != this.WakelockPlusApi) {
                    this.IsEnabledMessage = i;
                } else {
                    this.IsEnabledMessage = 0;
                    this.WakelockPlusApiCodec.request(i);
                }
            }
        }

        private boolean ColorUtilsCompanion(boolean z, boolean z2, Subscriber<?> subscriber, SimpleQueue<?> simpleQueue) {
            if (this.FlutterError) {
                this.ColorUtils = null;
                simpleQueue.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.Messages_gKt.get() == null) {
                if (!z2) {
                    return false;
                }
                subscriber.onComplete();
                return true;
            }
            Throwable thColorUtils = ExceptionHelper.ColorUtils(this.Messages_gKt);
            this.ColorUtils = null;
            simpleQueue.clear();
            subscriber.onError(thColorUtils);
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtils = null;
            this.WakelockPlusApiCompanioncodec2.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtils == null && this.WakelockPlusApiCompanioncodec2.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final R poll() throws Exception {
            Iterator<? extends R> it = this.ColorUtils;
            while (true) {
                if (it == null) {
                    T tPoll = this.WakelockPlusApiCompanioncodec2.poll();
                    if (tPoll != null) {
                        it = this.WakelockPlusApiCompanion.apply(tPoll).iterator();
                        if (it.hasNext()) {
                            this.ColorUtils = it;
                            break;
                        }
                        it = null;
                    } else {
                        return null;
                    }
                } else {
                    break;
                }
            }
            R r = (R) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.ColorUtils = null;
            }
            return r;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return ((i & 1) == 0 || this.ToggleMessageCompanion != 1) ? 0 : 1;
        }
    }
}
