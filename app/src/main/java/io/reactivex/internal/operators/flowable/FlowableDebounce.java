package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableDebounce<T, U> extends AbstractFlowableWithUpstream<T, T> {
    final Function<? super T, ? extends Publisher<U>> ColorUtilsCompanion;

    public FlowableDebounce(Flowable<T> flowable, Function<? super T, ? extends Publisher<U>> function) {
        super(flowable);
        this.ColorUtilsCompanion = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DebounceSubscriber(new SerializedSubscriber(subscriber), this.ColorUtilsCompanion));
    }

    static final class DebounceSubscriber<T, U> extends AtomicLong implements FlowableSubscriber<T>, Subscription {
        final Function<? super T, ? extends Publisher<U>> ColorUtils;
        final AtomicReference<Disposable> ColorUtilsCompanion = new AtomicReference<>();
        boolean FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        volatile long IsEnabledMessageCompanion;
        Subscription WakelockPlusApi;

        DebounceSubscriber(Subscriber<? super T> subscriber, Function<? super T, ? extends Publisher<U>> function) {
            this.IsEnabledMessage = subscriber;
            this.ColorUtils = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApi, subscription)) {
                this.WakelockPlusApi = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            long j = this.IsEnabledMessageCompanion + 1;
            this.IsEnabledMessageCompanion = j;
            Disposable disposable = this.ColorUtilsCompanion.get();
            if (disposable != null) {
                disposable.dispose();
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The publisher supplied is null");
                DebounceInnerSubscriber debounceInnerSubscriber = new DebounceInnerSubscriber(this, j, t);
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ColorUtilsCompanion, disposable, debounceInnerSubscriber)) {
                    publisher.subscribe(debounceInnerSubscriber);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            Disposable disposable = this.ColorUtilsCompanion.get();
            if (DisposableHelper.FlutterError(disposable)) {
                return;
            }
            DebounceInnerSubscriber debounceInnerSubscriber = (DebounceInnerSubscriber) disposable;
            if (debounceInnerSubscriber != null) {
                debounceInnerSubscriber.ColorUtilsCompanion();
            }
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            this.IsEnabledMessage.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApi.cancel();
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
        }

        final void FlutterError(long j, T t) {
            if (j == this.IsEnabledMessageCompanion) {
                if (get() != 0) {
                    this.IsEnabledMessage.onNext(t);
                    BackpressureHelper.IsEnabledMessageCompanion(this, 1L);
                } else {
                    cancel();
                    this.IsEnabledMessage.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
                }
            }
        }

        static final class DebounceInnerSubscriber<T, U> extends DisposableSubscriber<U> {
            final T ColorUtils;
            final DebounceSubscriber<T, U> ColorUtilsCompanion;
            final long FlutterError;
            boolean IsEnabledMessage;
            final AtomicBoolean IsEnabledMessageCompanion = new AtomicBoolean();

            DebounceInnerSubscriber(DebounceSubscriber<T, U> debounceSubscriber, long j, T t) {
                this.ColorUtilsCompanion = debounceSubscriber;
                this.FlutterError = j;
                this.ColorUtils = t;
            }

            final void ColorUtilsCompanion() {
                if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                    this.ColorUtilsCompanion.FlutterError(this.FlutterError, this.ColorUtils);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public final void onError(Throwable th) {
                if (this.IsEnabledMessage) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                } else {
                    this.IsEnabledMessage = true;
                    this.ColorUtilsCompanion.onError(th);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public final void onComplete() {
                if (this.IsEnabledMessage) {
                    return;
                }
                this.IsEnabledMessage = true;
                ColorUtilsCompanion();
            }

            @Override // org.reactivestreams.Subscriber
            public final void onNext(U u) {
                if (this.IsEnabledMessage) {
                    return;
                }
                this.IsEnabledMessage = true;
                dispose();
                ColorUtilsCompanion();
            }
        }
    }
}
