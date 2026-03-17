package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTimer extends Flowable<Long> {
    final Scheduler ColorUtilsCompanion;
    final TimeUnit FlutterError;
    final long IsEnabledMessageCompanion;

    public FlowableTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.IsEnabledMessageCompanion = j;
        this.FlutterError = timeUnit;
        this.ColorUtilsCompanion = scheduler;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Long> subscriber) {
        TimerSubscriber timerSubscriber = new TimerSubscriber(subscriber);
        subscriber.onSubscribe(timerSubscriber);
        DisposableHelper.IsEnabledMessageCompanion(timerSubscriber, this.ColorUtilsCompanion.scheduleDirect(timerSubscriber, this.IsEnabledMessageCompanion, this.FlutterError));
    }

    static final class TimerSubscriber extends AtomicReference<Disposable> implements Subscription, Runnable {
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super Long> FlutterError;

        TimerSubscriber(Subscriber<? super Long> subscriber) {
            this.FlutterError = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                this.ColorUtilsCompanion = true;
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() != DisposableHelper.DISPOSED) {
                if (this.ColorUtilsCompanion) {
                    this.FlutterError.onNext(0L);
                    lazySet(EmptyDisposable.INSTANCE);
                    this.FlutterError.onComplete();
                } else {
                    lazySet(EmptyDisposable.INSTANCE);
                    this.FlutterError.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
                }
            }
        }
    }
}
