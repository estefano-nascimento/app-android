package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiConsumer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelCollect<T, C> extends ParallelFlowable<C> {
    final ParallelFlowable<? extends T> ColorUtils;
    final BiConsumer<? super C, ? super T> ColorUtilsCompanion;
    final Callable<? extends C> FlutterError;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super C>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super Object>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                try {
                    subscriberArr2[i] = new ParallelCollectSubscriber(subscriberArr[i], ObjectHelper.ColorUtils(this.FlutterError.call(), "The initialSupplier returned a null value"), this.ColorUtilsCompanion);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    for (Subscriber<? super C> subscriber : subscriberArr) {
                        EmptySubscription.ColorUtils(th, subscriber);
                    }
                    return;
                }
            }
            this.ColorUtils.FlutterError(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    static final class ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {
        boolean ColorUtils;
        final BiConsumer<? super C, ? super T> FlutterError;
        C IsEnabledMessageCompanion;

        ParallelCollectSubscriber(Subscriber<? super C> subscriber, C c, BiConsumer<? super C, ? super T> biConsumer) {
            super(subscriber);
            this.IsEnabledMessageCompanion = c;
            this.FlutterError = biConsumer;
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanion, subscription)) {
                this.WakelockPlusApiCompanion = subscription;
                this.Messages_gKt.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            try {
                this.FlutterError.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            this.IsEnabledMessageCompanion = null;
            this.Messages_gKt.onError(th);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            C c = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            ColorUtils(c);
        }

        @Override // io.reactivex.internal.subscribers.DeferredScalarSubscriber, io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.WakelockPlusApiCompanion.cancel();
        }
    }
}
