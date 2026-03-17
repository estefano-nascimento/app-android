package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableObserveOn<T> extends AbstractFlowableWithUpstream<T, T> {
    final int ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final boolean IsEnabledMessage;

    public FlowableObserveOn(Flowable<T> flowable, Scheduler scheduler, boolean z, int i) {
        super(flowable);
        this.ColorUtilsCompanion = scheduler;
        this.IsEnabledMessage = z;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        Scheduler.Worker workerCreateWorker = this.ColorUtilsCompanion.createWorker();
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ObserveOnConditionalSubscriber((ConditionalSubscriber) subscriber, workerCreateWorker, this.IsEnabledMessage, this.ColorUtils));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ObserveOnSubscriber(subscriber, workerCreateWorker, this.IsEnabledMessage, this.ColorUtils));
        }
    }

    static abstract class BaseObserveOnSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T>, Runnable {
        Throwable ColorUtils;
        final boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        volatile boolean IsEnabledMessage;
        final int IsEnabledMessageCompanion;
        long Messages_gKt;
        final AtomicLong ToggleMessage = new AtomicLong();
        SimpleQueue<T> ToggleMessageCompanion;
        final int WakelockPlusApi;
        final Scheduler.Worker WakelockPlusApiCodec;
        boolean WakelockPlusApiCompanion;
        int WakelockPlusApiCompanionExternalSyntheticLambda0;
        Subscription WakelockPlusApiCompanioncodec2;

        abstract void ColorUtils();

        abstract void ColorUtilsCompanion();

        abstract void IsEnabledMessageCompanion();

        BaseObserveOnSubscriber(Scheduler.Worker worker, boolean z, int i) {
            this.WakelockPlusApiCodec = worker;
            this.ColorUtilsCompanion = z;
            this.WakelockPlusApi = i;
            this.IsEnabledMessageCompanion = i - (i >> 2);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = th;
            this.FlutterError = true;
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCodec.schedule(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessage, j);
                if (getAndIncrement() == 0) {
                    this.WakelockPlusApiCodec.schedule(this);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.WakelockPlusApiCompanioncodec2.cancel();
            this.WakelockPlusApiCodec.dispose();
            if (getAndIncrement() == 0) {
                this.ToggleMessageCompanion.clear();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCompanion) {
                ColorUtilsCompanion();
            } else if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == 1) {
                ColorUtils();
            } else {
                IsEnabledMessageCompanion();
            }
        }

        final boolean IsEnabledMessageCompanion(boolean z, boolean z2, Subscriber<?> subscriber) {
            if (this.IsEnabledMessage) {
                clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.ColorUtilsCompanion) {
                if (!z2) {
                    return false;
                }
                this.IsEnabledMessage = true;
                Throwable th = this.ColorUtils;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                this.WakelockPlusApiCodec.dispose();
                return true;
            }
            Throwable th2 = this.ColorUtils;
            if (th2 != null) {
                this.IsEnabledMessage = true;
                clear();
                subscriber.onError(th2);
                this.WakelockPlusApiCodec.dispose();
                return true;
            }
            if (!z2) {
                return false;
            }
            this.IsEnabledMessage = true;
            subscriber.onComplete();
            this.WakelockPlusApiCodec.dispose();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ToggleMessageCompanion.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ToggleMessageCompanion.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCodec.schedule(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 2) {
                if (!this.ToggleMessageCompanion.offer(t)) {
                    this.WakelockPlusApiCompanioncodec2.cancel();
                    this.ColorUtils = new MissingBackpressureException("Queue is full?!");
                    this.FlutterError = true;
                }
                if (getAndIncrement() == 0) {
                    this.WakelockPlusApiCodec.schedule(this);
                    return;
                }
                return;
            }
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCodec.schedule(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.WakelockPlusApiCompanion = true;
            return 2;
        }
    }

    static final class ObserveOnSubscriber<T> extends BaseObserveOnSubscriber<T> implements FlowableSubscriber<T> {
        final Subscriber<? super T> ArtificialStackFrames;

        ObserveOnSubscriber(Subscriber<? super T> subscriber, Scheduler.Worker worker, boolean z, int i) {
            super(worker, z, i);
            this.ArtificialStackFrames = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2, subscription)) {
                this.WakelockPlusApiCompanioncodec2 = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.FlutterError = true;
                        this.ArtificialStackFrames.onSubscribe(this);
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 2;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.ArtificialStackFrames.onSubscribe(this);
                        subscription.request(this.WakelockPlusApi);
                        return;
                    }
                }
                this.ToggleMessageCompanion = new SpscArrayQueue(this.WakelockPlusApi);
                this.ArtificialStackFrames.onSubscribe(this);
                subscription.request(this.WakelockPlusApi);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        final void ColorUtils() {
            Subscriber<? super T> subscriber = this.ArtificialStackFrames;
            SimpleQueue<T> simpleQueue = this.ToggleMessageCompanion;
            long j = this.Messages_gKt;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.ToggleMessage.get();
                while (j != j2) {
                    try {
                        T tPoll = simpleQueue.poll();
                        if (this.IsEnabledMessage) {
                            return;
                        }
                        if (tPoll == null) {
                            this.IsEnabledMessage = true;
                            subscriber.onComplete();
                            this.WakelockPlusApiCodec.dispose();
                            return;
                        }
                        subscriber.onNext(tPoll);
                        j++;
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessage = true;
                        this.WakelockPlusApiCompanioncodec2.cancel();
                        subscriber.onError(th);
                        this.WakelockPlusApiCodec.dispose();
                        return;
                    }
                }
                if (this.IsEnabledMessage) {
                    return;
                }
                if (simpleQueue.isEmpty()) {
                    this.IsEnabledMessage = true;
                    subscriber.onComplete();
                    this.WakelockPlusApiCodec.dispose();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.Messages_gKt = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        final void IsEnabledMessageCompanion() {
            Subscriber<? super T> subscriber = this.ArtificialStackFrames;
            SimpleQueue<T> simpleQueue = this.ToggleMessageCompanion;
            long j = this.Messages_gKt;
            int iAddAndGet = 1;
            while (true) {
                long jAddAndGet = this.ToggleMessage.get();
                while (j != jAddAndGet) {
                    boolean z = this.FlutterError;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z2 = tPoll == null;
                        if (!IsEnabledMessageCompanion(z, z2, subscriber)) {
                            if (z2) {
                                break;
                            }
                            subscriber.onNext(tPoll);
                            j++;
                            if (j == this.IsEnabledMessageCompanion) {
                                if (jAddAndGet != Long.MAX_VALUE) {
                                    jAddAndGet = this.ToggleMessage.addAndGet(-j);
                                }
                                this.WakelockPlusApiCompanioncodec2.request(j);
                                j = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessage = true;
                        this.WakelockPlusApiCompanioncodec2.cancel();
                        simpleQueue.clear();
                        subscriber.onError(th);
                        this.WakelockPlusApiCodec.dispose();
                        return;
                    }
                }
                if (j == jAddAndGet && IsEnabledMessageCompanion(this.FlutterError, simpleQueue.isEmpty(), subscriber)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.Messages_gKt = j;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        final void ColorUtilsCompanion() {
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                boolean z = this.FlutterError;
                this.ArtificialStackFrames.onNext(null);
                if (z) {
                    this.IsEnabledMessage = true;
                    Throwable th = this.ColorUtils;
                    if (th != null) {
                        this.ArtificialStackFrames.onError(th);
                    } else {
                        this.ArtificialStackFrames.onComplete();
                    }
                    this.WakelockPlusApiCodec.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.ToggleMessageCompanion.poll();
            if (tPoll != null && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 1) {
                long j = this.Messages_gKt + 1;
                if (j == this.IsEnabledMessageCompanion) {
                    this.Messages_gKt = 0L;
                    this.WakelockPlusApiCompanioncodec2.request(j);
                } else {
                    this.Messages_gKt = j;
                }
            }
            return tPoll;
        }
    }

    static final class ObserveOnConditionalSubscriber<T> extends BaseObserveOnSubscriber<T> {
        long ArtificialStackFrames;
        final ConditionalSubscriber<? super T> WakelockPlusApiCompanionExternalSyntheticLambda1;

        ObserveOnConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Scheduler.Worker worker, boolean z, int i) {
            super(worker, z, i);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2, subscription)) {
                this.WakelockPlusApiCompanioncodec2 = subscription;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.FlutterError = true;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.onSubscribe(this);
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = 2;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.onSubscribe(this);
                        subscription.request(this.WakelockPlusApi);
                        return;
                    }
                }
                this.ToggleMessageCompanion = new SpscArrayQueue(this.WakelockPlusApi);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.onSubscribe(this);
                subscription.request(this.WakelockPlusApi);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        final void ColorUtils() {
            ConditionalSubscriber<? super T> conditionalSubscriber = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            SimpleQueue<T> simpleQueue = this.ToggleMessageCompanion;
            long j = this.Messages_gKt;
            int iAddAndGet = 1;
            while (true) {
                long j2 = this.ToggleMessage.get();
                while (j != j2) {
                    try {
                        T tPoll = simpleQueue.poll();
                        if (this.IsEnabledMessage) {
                            return;
                        }
                        if (tPoll == null) {
                            this.IsEnabledMessage = true;
                            conditionalSubscriber.onComplete();
                            this.WakelockPlusApiCodec.dispose();
                            return;
                        } else if (conditionalSubscriber.IsEnabledMessageCompanion(tPoll)) {
                            j++;
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessage = true;
                        this.WakelockPlusApiCompanioncodec2.cancel();
                        conditionalSubscriber.onError(th);
                        this.WakelockPlusApiCodec.dispose();
                        return;
                    }
                }
                if (this.IsEnabledMessage) {
                    return;
                }
                if (simpleQueue.isEmpty()) {
                    this.IsEnabledMessage = true;
                    conditionalSubscriber.onComplete();
                    this.WakelockPlusApiCodec.dispose();
                    return;
                } else {
                    int i = get();
                    if (iAddAndGet == i) {
                        this.Messages_gKt = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    } else {
                        iAddAndGet = i;
                    }
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        final void IsEnabledMessageCompanion() {
            ConditionalSubscriber<? super T> conditionalSubscriber = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            SimpleQueue<T> simpleQueue = this.ToggleMessageCompanion;
            long j = this.Messages_gKt;
            long j2 = this.ArtificialStackFrames;
            int iAddAndGet = 1;
            while (true) {
                long j3 = this.ToggleMessage.get();
                while (j != j3) {
                    boolean z = this.FlutterError;
                    try {
                        T tPoll = simpleQueue.poll();
                        boolean z2 = tPoll == null;
                        if (!IsEnabledMessageCompanion(z, z2, conditionalSubscriber)) {
                            if (z2) {
                                break;
                            }
                            if (conditionalSubscriber.IsEnabledMessageCompanion(tPoll)) {
                                j++;
                            }
                            j2++;
                            if (j2 == this.IsEnabledMessageCompanion) {
                                this.WakelockPlusApiCompanioncodec2.request(j2);
                                j2 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessage = true;
                        this.WakelockPlusApiCompanioncodec2.cancel();
                        simpleQueue.clear();
                        conditionalSubscriber.onError(th);
                        this.WakelockPlusApiCodec.dispose();
                        return;
                    }
                }
                if (j == j3 && IsEnabledMessageCompanion(this.FlutterError, simpleQueue.isEmpty(), conditionalSubscriber)) {
                    return;
                }
                int i = get();
                if (iAddAndGet == i) {
                    this.Messages_gKt = j;
                    this.ArtificialStackFrames = j2;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i;
                }
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn.BaseObserveOnSubscriber
        final void ColorUtilsCompanion() {
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                boolean z = this.FlutterError;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.onNext(null);
                if (z) {
                    this.IsEnabledMessage = true;
                    Throwable th = this.ColorUtils;
                    if (th != null) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.onError(th);
                    } else {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.onComplete();
                    }
                    this.WakelockPlusApiCodec.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.ToggleMessageCompanion.poll();
            if (tPoll != null && this.WakelockPlusApiCompanionExternalSyntheticLambda0 != 1) {
                long j = this.ArtificialStackFrames + 1;
                if (j == this.IsEnabledMessageCompanion) {
                    this.ArtificialStackFrames = 0L;
                    this.WakelockPlusApiCompanioncodec2.request(j);
                } else {
                    this.ArtificialStackFrames = j;
                }
            }
            return tPoll;
        }
    }
}
