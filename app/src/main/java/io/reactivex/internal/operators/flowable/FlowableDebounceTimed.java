package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDebounceTimed<T> extends AbstractFlowableWithUpstream<T, T> {
    final TimeUnit ColorUtils;
    final long ColorUtilsCompanion;
    final Scheduler IsEnabledMessage;

    public FlowableDebounceTimed(Flowable<T> flowable, long j, TimeUnit timeUnit, Scheduler scheduler) {
        super(flowable);
        this.ColorUtilsCompanion = j;
        this.ColorUtils = timeUnit;
        this.IsEnabledMessage = scheduler;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DebounceTimedSubscriber(new SerializedSubscriber(subscriber), this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage.createWorker()));
    }

    static final class DebounceTimedSubscriber<T> extends AtomicLong implements FlowableSubscriber<T>, Subscription {
        boolean ColorUtils;
        final long ColorUtilsCompanion;
        volatile long FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;
        Subscription ToggleMessage;
        final Scheduler.Worker ToggleMessageCompanion;
        final TimeUnit WakelockPlusApi;

        DebounceTimedSubscriber(Subscriber<? super T> subscriber, long j, TimeUnit timeUnit, Scheduler.Worker worker) {
            this.IsEnabledMessage = subscriber;
            this.ColorUtilsCompanion = j;
            this.WakelockPlusApi = timeUnit;
            this.ToggleMessageCompanion = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription)) {
                this.ToggleMessage = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            long j = this.FlutterError + 1;
            this.FlutterError = j;
            Disposable disposable = this.IsEnabledMessageCompanion;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = new DebounceEmitter(t, j, this);
            this.IsEnabledMessageCompanion = debounceEmitter;
            DisposableHelper.ColorUtilsCompanion(debounceEmitter, this.ToggleMessageCompanion.schedule(debounceEmitter, this.ColorUtilsCompanion, this.WakelockPlusApi));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            Disposable disposable = this.IsEnabledMessageCompanion;
            if (disposable != null) {
                disposable.dispose();
            }
            this.IsEnabledMessage.onError(th);
            this.ToggleMessageCompanion.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            Disposable disposable = this.IsEnabledMessageCompanion;
            if (disposable != null) {
                disposable.dispose();
            }
            DebounceEmitter debounceEmitter = (DebounceEmitter) disposable;
            if (debounceEmitter != null) {
                debounceEmitter.IsEnabledMessageCompanion();
            }
            this.IsEnabledMessage.onComplete();
            this.ToggleMessageCompanion.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ToggleMessage.cancel();
            this.ToggleMessageCompanion.dispose();
        }
    }

    static final class DebounceEmitter<T> extends AtomicReference<Disposable> implements Runnable, Disposable {
        final long ColorUtils;
        final DebounceTimedSubscriber<T> ColorUtilsCompanion;
        final T IsEnabledMessage;
        final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean();

        DebounceEmitter(T t, long j, DebounceTimedSubscriber<T> debounceTimedSubscriber) {
            this.IsEnabledMessage = t;
            this.ColorUtils = j;
            this.ColorUtilsCompanion = debounceTimedSubscriber;
        }

        @Override // java.lang.Runnable
        public final void run() {
            IsEnabledMessageCompanion();
        }

        final void IsEnabledMessageCompanion() {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                DebounceTimedSubscriber<T> debounceTimedSubscriber = this.ColorUtilsCompanion;
                long j = this.ColorUtils;
                T t = this.IsEnabledMessage;
                if (j == debounceTimedSubscriber.FlutterError) {
                    if (debounceTimedSubscriber.get() != 0) {
                        debounceTimedSubscriber.IsEnabledMessage.onNext(t);
                        BackpressureHelper.IsEnabledMessageCompanion(debounceTimedSubscriber, 1L);
                        dispose();
                    } else {
                        debounceTimedSubscriber.cancel();
                        debounceTimedSubscriber.IsEnabledMessage.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }
    }
}
