package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableIntervalRange extends Flowable<Long> {
    final long ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final long FlutterError;
    final long IsEnabledMessage;
    final long IsEnabledMessageCompanion;
    final TimeUnit ToggleMessageCompanion;

    public FlowableIntervalRange(long j, long j2, long j3, long j4, TimeUnit timeUnit, Scheduler scheduler) {
        this.IsEnabledMessageCompanion = j3;
        this.FlutterError = j4;
        this.ToggleMessageCompanion = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.ColorUtils = j;
        this.IsEnabledMessage = j2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Long> subscriber) {
        IntervalRangeSubscriber intervalRangeSubscriber = new IntervalRangeSubscriber(subscriber, this.ColorUtils, this.IsEnabledMessage);
        subscriber.onSubscribe(intervalRangeSubscriber);
        Scheduler scheduler = this.ColorUtilsCompanion;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker workerCreateWorker = scheduler.createWorker();
            DisposableHelper.IsEnabledMessage(intervalRangeSubscriber.ColorUtils, workerCreateWorker);
            workerCreateWorker.schedulePeriodically(intervalRangeSubscriber, this.IsEnabledMessageCompanion, this.FlutterError, this.ToggleMessageCompanion);
        } else {
            DisposableHelper.IsEnabledMessage(intervalRangeSubscriber.ColorUtils, scheduler.schedulePeriodicallyDirect(intervalRangeSubscriber, this.IsEnabledMessageCompanion, this.FlutterError, this.ToggleMessageCompanion));
        }
    }

    static final class IntervalRangeSubscriber extends AtomicLong implements Subscription, Runnable {
        final AtomicReference<Disposable> ColorUtils = new AtomicReference<>();
        final Subscriber<? super Long> ColorUtilsCompanion;
        final long FlutterError;
        long IsEnabledMessage;

        IntervalRangeSubscriber(Subscriber<? super Long> subscriber, long j, long j2) {
            this.ColorUtilsCompanion = subscriber;
            this.IsEnabledMessage = j;
            this.FlutterError = j2;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.ColorUtils.get() != DisposableHelper.DISPOSED) {
                long j = get();
                if (j != 0) {
                    long j2 = this.IsEnabledMessage;
                    this.ColorUtilsCompanion.onNext(Long.valueOf(j2));
                    if (j2 == this.FlutterError) {
                        if (this.ColorUtils.get() != DisposableHelper.DISPOSED) {
                            this.ColorUtilsCompanion.onComplete();
                        }
                        DisposableHelper.IsEnabledMessage(this.ColorUtils);
                        return;
                    } else {
                        this.IsEnabledMessage = j2 + 1;
                        if (j != Long.MAX_VALUE) {
                            decrementAndGet();
                            return;
                        }
                        return;
                    }
                }
                Subscriber<? super Long> subscriber = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Can't deliver value ");
                sb.append(this.IsEnabledMessage);
                sb.append(" due to lack of requests");
                subscriber.onError(new MissingBackpressureException(sb.toString()));
                DisposableHelper.IsEnabledMessage(this.ColorUtils);
            }
        }
    }
}
