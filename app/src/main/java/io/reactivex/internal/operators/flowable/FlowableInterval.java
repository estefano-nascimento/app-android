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

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableInterval extends Flowable<Long> {
    final long ColorUtils;
    final TimeUnit FlutterError;
    final long IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;

    public FlowableInterval(long j, long j2, TimeUnit timeUnit, Scheduler scheduler) {
        this.ColorUtils = j;
        this.IsEnabledMessage = j2;
        this.FlutterError = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Long> subscriber) {
        IntervalSubscriber intervalSubscriber = new IntervalSubscriber(subscriber);
        subscriber.onSubscribe(intervalSubscriber);
        Scheduler scheduler = this.IsEnabledMessageCompanion;
        if (scheduler instanceof TrampolineScheduler) {
            Scheduler.Worker workerCreateWorker = scheduler.createWorker();
            DisposableHelper.IsEnabledMessage(intervalSubscriber.ColorUtils, workerCreateWorker);
            workerCreateWorker.schedulePeriodically(intervalSubscriber, this.ColorUtils, this.IsEnabledMessage, this.FlutterError);
        } else {
            DisposableHelper.IsEnabledMessage(intervalSubscriber.ColorUtils, scheduler.schedulePeriodicallyDirect(intervalSubscriber, this.ColorUtils, this.IsEnabledMessage, this.FlutterError));
        }
    }

    static final class IntervalSubscriber extends AtomicLong implements Subscription, Runnable {
        final AtomicReference<Disposable> ColorUtils = new AtomicReference<>();
        long FlutterError;
        final Subscriber<? super Long> IsEnabledMessage;

        IntervalSubscriber(Subscriber<? super Long> subscriber) {
            this.IsEnabledMessage = subscriber;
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
                if (get() != 0) {
                    Subscriber<? super Long> subscriber = this.IsEnabledMessage;
                    long j = this.FlutterError;
                    this.FlutterError = j + 1;
                    subscriber.onNext(Long.valueOf(j));
                    BackpressureHelper.IsEnabledMessageCompanion(this, 1L);
                    return;
                }
                Subscriber<? super Long> subscriber2 = this.IsEnabledMessage;
                StringBuilder sb = new StringBuilder("Can't deliver value ");
                sb.append(this.FlutterError);
                sb.append(" due to lack of requests");
                subscriber2.onError(new MissingBackpressureException(sb.toString()));
                DisposableHelper.IsEnabledMessage(this.ColorUtils);
            }
        }
    }
}
