package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSkipLastTimed<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;
    final int ColorUtilsCompanion;
    final boolean FlutterError;
    final Scheduler IsEnabledMessage;
    final TimeUnit ToggleMessage;

    public FlowableSkipLastTimed(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
        super(flowable);
        this.ColorUtils = j;
        this.ToggleMessage = timeUnit;
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = i;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SkipLastTimedSubscriber(subscriber, this.ColorUtils, this.ToggleMessage, this.IsEnabledMessage, this.ColorUtilsCompanion, this.FlutterError));
    }

    static final class SkipLastTimedSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        volatile boolean ColorUtils;
        final Subscriber<? super T> ColorUtilsCompanion;
        Throwable FlutterError;
        final boolean IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final long Messages_gKt;
        final SpscLinkedArrayQueue<Object> ToggleMessage;
        final AtomicLong ToggleMessageCompanion = new AtomicLong();
        final Scheduler WakelockPlusApi;
        final TimeUnit WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanioncodec2;

        SkipLastTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.ColorUtilsCompanion = subscriber;
            this.Messages_gKt = j;
            this.WakelockPlusApiCompanion = timeUnit;
            this.WakelockPlusApi = scheduler;
            this.ToggleMessage = new SpscLinkedArrayQueue<>(i);
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2, subscription)) {
                this.WakelockPlusApiCompanioncodec2 = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ToggleMessage.IsEnabledMessage(Long.valueOf(this.WakelockPlusApi.now(this.WakelockPlusApiCompanion)), t);
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError = th;
            this.IsEnabledMessageCompanion = true;
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, j);
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.WakelockPlusApiCompanioncodec2.cancel();
            if (getAndIncrement() == 0) {
                this.ToggleMessage.clear();
            }
        }

        private void IsEnabledMessage() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = this.ColorUtilsCompanion;
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.ToggleMessage;
            boolean z = this.IsEnabledMessage;
            TimeUnit timeUnit = this.WakelockPlusApiCompanion;
            Scheduler scheduler = this.WakelockPlusApi;
            long j = this.Messages_gKt;
            int iAddAndGet = 1;
            do {
                long j2 = this.ToggleMessageCompanion.get();
                long j3 = 0;
                while (j3 != j2) {
                    boolean z2 = this.IsEnabledMessageCompanion;
                    Long l = (Long) spscLinkedArrayQueue.IsEnabledMessageCompanion();
                    boolean z3 = l == null;
                    long jNow = scheduler.now(timeUnit);
                    if (!z3 && l.longValue() > jNow - j) {
                        z3 = true;
                    }
                    if (!this.ColorUtils) {
                        if (z2) {
                            if (!z) {
                                Throwable th = this.FlutterError;
                                if (th != null) {
                                    this.ToggleMessage.clear();
                                    subscriber.onError(th);
                                    return;
                                } else if (z3) {
                                    subscriber.onComplete();
                                    return;
                                }
                            } else if (z3) {
                                Throwable th2 = this.FlutterError;
                                if (th2 != null) {
                                    subscriber.onError(th2);
                                    return;
                                } else {
                                    subscriber.onComplete();
                                    return;
                                }
                            }
                        }
                        if (z3) {
                            break;
                        }
                        spscLinkedArrayQueue.poll();
                        subscriber.onNext(spscLinkedArrayQueue.poll());
                        j3++;
                    } else {
                        this.ToggleMessage.clear();
                        return;
                    }
                }
                if (j3 != 0) {
                    BackpressureHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, j3);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
