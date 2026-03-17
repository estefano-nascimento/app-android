package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableUsing<T, D> extends Flowable<T> {
    final Consumer<? super D> ColorUtils;
    final boolean ColorUtilsCompanion;
    final Function<? super D, ? extends Publisher<? extends T>> FlutterError;
    final Callable<? extends D> IsEnabledMessageCompanion;

    public FlowableUsing(Callable<? extends D> callable, Function<? super D, ? extends Publisher<? extends T>> function, Consumer<? super D> consumer, boolean z) {
        this.IsEnabledMessageCompanion = callable;
        this.FlutterError = function;
        this.ColorUtils = consumer;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            D dCall = this.IsEnabledMessageCompanion.call();
            try {
                ((Publisher) ObjectHelper.ColorUtils(this.FlutterError.apply(dCall), "The sourceSupplier returned a null Publisher")).subscribe(new UsingSubscriber(subscriber, dCall, this.ColorUtils, this.ColorUtilsCompanion));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                try {
                    this.ColorUtils.accept(dCall);
                    EmptySubscription.ColorUtils(th, subscriber);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    EmptySubscription.ColorUtils(new CompositeException(th, th2), subscriber);
                }
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            EmptySubscription.ColorUtils(th3, subscriber);
        }
    }

    static final class UsingSubscriber<T, D> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {
        final D ColorUtils;
        final Consumer<? super D> ColorUtilsCompanion;
        Subscription FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;

        UsingSubscriber(Subscriber<? super T> subscriber, D d, Consumer<? super D> consumer, boolean z) {
            this.IsEnabledMessage = subscriber;
            this.ColorUtils = d;
            this.ColorUtilsCompanion = consumer;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                if (compareAndSet(false, true)) {
                    try {
                        this.ColorUtilsCompanion.accept(this.ColorUtils);
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                        Exceptions.ColorUtils(th);
                    }
                } else {
                    th = null;
                }
                this.FlutterError.cancel();
                if (th != null) {
                    this.IsEnabledMessage.onError(new CompositeException(th, th));
                    return;
                } else {
                    this.IsEnabledMessage.onError(th);
                    return;
                }
            }
            this.IsEnabledMessage.onError(th);
            this.FlutterError.cancel();
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                if (compareAndSet(false, true)) {
                    try {
                        this.ColorUtilsCompanion.accept(this.ColorUtils);
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessage.onError(th);
                        return;
                    }
                }
                this.FlutterError.cancel();
                this.IsEnabledMessage.onComplete();
                return;
            }
            this.IsEnabledMessage.onComplete();
            this.FlutterError.cancel();
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.FlutterError.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            IsEnabledMessage();
            this.FlutterError.cancel();
        }

        private void IsEnabledMessage() {
            if (compareAndSet(false, true)) {
                try {
                    this.ColorUtilsCompanion.accept(this.ColorUtils);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }
    }
}
