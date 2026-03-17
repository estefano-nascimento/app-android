package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableOnErrorNext<T> extends AbstractFlowableWithUpstream<T, T> {
    final Function<? super Throwable, ? extends Publisher<? extends T>> ColorUtilsCompanion;
    final boolean FlutterError;

    public FlowableOnErrorNext(Flowable<T> flowable, Function<? super Throwable, ? extends Publisher<? extends T>> function, boolean z) {
        super(flowable);
        this.ColorUtilsCompanion = function;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        OnErrorNextSubscriber onErrorNextSubscriber = new OnErrorNextSubscriber(subscriber, this.ColorUtilsCompanion, this.FlutterError);
        subscriber.onSubscribe(onErrorNextSubscriber);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) onErrorNextSubscriber);
    }

    static final class OnErrorNextSubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {
        final Function<? super Throwable, ? extends Publisher<? extends T>> ColorUtils;
        boolean ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        final boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        long WakelockPlusApi;

        OnErrorNextSubscriber(Subscriber<? super T> subscriber, Function<? super Throwable, ? extends Publisher<? extends T>> function, boolean z) {
            super(false);
            this.FlutterError = subscriber;
            this.ColorUtils = function;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            if (!this.ColorUtilsCompanion) {
                this.WakelockPlusApi++;
            }
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                if (this.IsEnabledMessageCompanion) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                } else {
                    this.FlutterError.onError(th);
                    return;
                }
            }
            this.ColorUtilsCompanion = true;
            if (this.IsEnabledMessage && !(th instanceof Exception)) {
                this.FlutterError.onError(th);
                return;
            }
            try {
                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.ColorUtils.apply(th), "The nextSupplier returned a null Publisher");
                long j = this.WakelockPlusApi;
                if (j != 0) {
                    ColorUtils(j);
                }
                publisher.subscribe(this);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.FlutterError.onError(new CompositeException(th, th2));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtilsCompanion = true;
            this.FlutterError.onComplete();
        }
    }
}
