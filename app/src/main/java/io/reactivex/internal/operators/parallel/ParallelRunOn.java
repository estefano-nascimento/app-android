package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelRunOn<T> extends ParallelFlowable<T> {
    final int ColorUtils;
    final ParallelFlowable<? extends T> ColorUtilsCompanion;
    final Scheduler FlutterError;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super T>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<T>[] subscriberArr2 = new Subscriber[length];
            Object obj = this.FlutterError;
            if (obj instanceof SchedulerMultiWorkerSupport) {
                ((SchedulerMultiWorkerSupport) obj).ColorUtilsCompanion(length, new MultiWorkerCallback(subscriberArr, subscriberArr2));
            } else {
                for (int i = 0; i < length; i++) {
                    IsEnabledMessageCompanion(i, subscriberArr, subscriberArr2, this.FlutterError.createWorker());
                }
            }
            this.ColorUtilsCompanion.FlutterError(subscriberArr2);
        }
    }

    final void IsEnabledMessageCompanion(int i, Subscriber<? super T>[] subscriberArr, Subscriber<T>[] subscriberArr2, Scheduler.Worker worker) {
        Subscriber<? super T> subscriber = subscriberArr[i];
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.ColorUtils);
        if (subscriber instanceof ConditionalSubscriber) {
            subscriberArr2[i] = new RunOnConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtils, spscArrayQueue, worker);
        } else {
            subscriberArr2[i] = new RunOnSubscriber(subscriber, this.ColorUtils, spscArrayQueue, worker);
        }
    }

    final class MultiWorkerCallback implements SchedulerMultiWorkerSupport.WorkerCallback {
        final Subscriber<? super T>[] ColorUtils;
        final Subscriber<T>[] FlutterError;

        MultiWorkerCallback(Subscriber<? super T>[] subscriberArr, Subscriber<T>[] subscriberArr2) {
            this.ColorUtils = subscriberArr;
            this.FlutterError = subscriberArr2;
        }

        @Override // io.reactivex.internal.schedulers.SchedulerMultiWorkerSupport.WorkerCallback
        public final void ColorUtilsCompanion(int i, Scheduler.Worker worker) {
            ParallelRunOn.this.IsEnabledMessageCompanion(i, this.ColorUtils, this.FlutterError, worker);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtilsCompanion.FlutterError();
    }

    static abstract class BaseRunOnSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, Runnable {
        Throwable ColorUtils;
        final int ColorUtilsCompanion;
        volatile boolean FlutterError;
        int IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final AtomicLong Messages_gKt = new AtomicLong();
        final SpscArrayQueue<T> ToggleMessage;
        Subscription ToggleMessageCompanion;
        final int WakelockPlusApi;
        final Scheduler.Worker WakelockPlusApiCompanion;

        BaseRunOnSubscriber(int i, SpscArrayQueue<T> spscArrayQueue, Scheduler.Worker worker) {
            this.WakelockPlusApi = i;
            this.ToggleMessage = spscArrayQueue;
            this.ColorUtilsCompanion = i - (i >> 2);
            this.WakelockPlusApiCompanion = worker;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            if (!this.ToggleMessage.offer(t)) {
                this.ToggleMessageCompanion.cancel();
                onError(new MissingBackpressureException("Queue is full?!"));
            } else if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanion.schedule(this);
            }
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
                this.WakelockPlusApiCompanion.schedule(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.Messages_gKt, j);
                if (getAndIncrement() == 0) {
                    this.WakelockPlusApiCompanion.schedule(this);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ToggleMessageCompanion.cancel();
            this.WakelockPlusApiCompanion.dispose();
            if (getAndIncrement() == 0) {
                this.ToggleMessage.clear();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanion.schedule(this);
            }
        }
    }

    static final class RunOnSubscriber<T> extends BaseRunOnSubscriber<T> {
        final Subscriber<? super T> WakelockPlusApiCompanioncodec2;

        RunOnSubscriber(Subscriber<? super T> subscriber, int i, SpscArrayQueue<T> spscArrayQueue, Scheduler.Worker worker) {
            super(i, spscArrayQueue, worker);
            this.WakelockPlusApiCompanioncodec2 = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
                this.ToggleMessageCompanion = subscription;
                this.WakelockPlusApiCompanioncodec2.onSubscribe(this);
                subscription.request(this.WakelockPlusApi);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th;
            int i = this.IsEnabledMessage;
            SpscArrayQueue<T> spscArrayQueue = this.ToggleMessage;
            Subscriber<? super T> subscriber = this.WakelockPlusApiCompanioncodec2;
            int i2 = this.ColorUtilsCompanion;
            int iAddAndGet = 1;
            while (true) {
                long j = this.Messages_gKt.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.IsEnabledMessageCompanion) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z = this.FlutterError;
                    if (z && (th = this.ColorUtils) != null) {
                        spscArrayQueue.clear();
                        subscriber.onError(th);
                        this.WakelockPlusApiCompanion.dispose();
                        return;
                    }
                    T tPoll = spscArrayQueue.poll();
                    boolean z2 = tPoll == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j2++;
                        i++;
                        if (i == i2) {
                            this.ToggleMessageCompanion.request(i);
                            i = 0;
                        }
                    } else {
                        subscriber.onComplete();
                        this.WakelockPlusApiCompanion.dispose();
                        return;
                    }
                }
                if (j2 == j) {
                    if (this.IsEnabledMessageCompanion) {
                        spscArrayQueue.clear();
                        return;
                    }
                    if (this.FlutterError) {
                        Throwable th2 = this.ColorUtils;
                        if (th2 != null) {
                            spscArrayQueue.clear();
                            subscriber.onError(th2);
                            this.WakelockPlusApiCompanion.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            subscriber.onComplete();
                            this.WakelockPlusApiCompanion.dispose();
                            return;
                        }
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.Messages_gKt.addAndGet(-j2);
                }
                int i3 = get();
                if (i3 == iAddAndGet) {
                    this.IsEnabledMessage = i;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i3;
                }
            }
        }
    }

    static final class RunOnConditionalSubscriber<T> extends BaseRunOnSubscriber<T> {
        final ConditionalSubscriber<? super T> WakelockPlusApiCompanioncodec2;

        RunOnConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, int i, SpscArrayQueue<T> spscArrayQueue, Scheduler.Worker worker) {
            super(i, spscArrayQueue, worker);
            this.WakelockPlusApiCompanioncodec2 = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
                this.ToggleMessageCompanion = subscription;
                this.WakelockPlusApiCompanioncodec2.onSubscribe(this);
                subscription.request(this.WakelockPlusApi);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th;
            int i = this.IsEnabledMessage;
            SpscArrayQueue<T> spscArrayQueue = this.ToggleMessage;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.WakelockPlusApiCompanioncodec2;
            int i2 = this.ColorUtilsCompanion;
            int iAddAndGet = 1;
            while (true) {
                long j = this.Messages_gKt.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.IsEnabledMessageCompanion) {
                        spscArrayQueue.clear();
                        return;
                    }
                    boolean z = this.FlutterError;
                    if (z && (th = this.ColorUtils) != null) {
                        spscArrayQueue.clear();
                        conditionalSubscriber.onError(th);
                        this.WakelockPlusApiCompanion.dispose();
                        return;
                    }
                    T tPoll = spscArrayQueue.poll();
                    boolean z2 = tPoll == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        if (conditionalSubscriber.IsEnabledMessageCompanion(tPoll)) {
                            j2++;
                        }
                        i++;
                        if (i == i2) {
                            this.ToggleMessageCompanion.request(i);
                            i = 0;
                        }
                    } else {
                        conditionalSubscriber.onComplete();
                        this.WakelockPlusApiCompanion.dispose();
                        return;
                    }
                }
                if (j2 == j) {
                    if (this.IsEnabledMessageCompanion) {
                        spscArrayQueue.clear();
                        return;
                    }
                    if (this.FlutterError) {
                        Throwable th2 = this.ColorUtils;
                        if (th2 != null) {
                            spscArrayQueue.clear();
                            conditionalSubscriber.onError(th2);
                            this.WakelockPlusApiCompanion.dispose();
                            return;
                        } else if (spscArrayQueue.isEmpty()) {
                            conditionalSubscriber.onComplete();
                            this.WakelockPlusApiCompanion.dispose();
                            return;
                        }
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.Messages_gKt.addAndGet(-j2);
                }
                int i3 = get();
                if (i3 == iAddAndGet) {
                    this.IsEnabledMessage = i;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i3;
                }
            }
        }
    }
}
