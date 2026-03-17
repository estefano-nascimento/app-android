package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableScan<T> extends AbstractFlowableWithUpstream<T, T> {
    final BiFunction<T, T, T> IsEnabledMessage;

    public FlowableScan(Flowable<T> flowable, BiFunction<T, T, T> biFunction) {
        super(flowable);
        this.IsEnabledMessage = biFunction;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ScanSubscriber(subscriber, this.IsEnabledMessage));
    }

    static final class ScanSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        final BiFunction<T, T, T> ColorUtils;
        final Subscriber<? super T> ColorUtilsCompanion;
        boolean FlutterError;
        Subscription IsEnabledMessage;
        T IsEnabledMessageCompanion;

        ScanSubscriber(Subscriber<? super T> subscriber, BiFunction<T, T, T> biFunction) {
            this.ColorUtilsCompanion = subscriber;
            this.ColorUtils = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessage, subscription)) {
                this.IsEnabledMessage = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            Subscriber<? super T> subscriber = this.ColorUtilsCompanion;
            T t2 = this.IsEnabledMessageCompanion;
            if (t2 == null) {
                this.IsEnabledMessageCompanion = t;
                subscriber.onNext(t);
                return;
            }
            try {
                ?? r4 = (T) ObjectHelper.ColorUtils((Object) this.ColorUtils.apply(t2, t), "The value returned by the accumulator is null");
                this.IsEnabledMessageCompanion = r4;
                subscriber.onNext(r4);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.IsEnabledMessage.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessage.cancel();
        }
    }
}
