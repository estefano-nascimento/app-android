package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableElementAt<T> extends AbstractFlowableWithUpstream<T, T> {
    final long ColorUtils;
    final T ColorUtilsCompanion;
    final boolean IsEnabledMessage;

    public FlowableElementAt(Flowable<T> flowable, long j, T t, boolean z) {
        super(flowable);
        this.ColorUtils = j;
        this.ColorUtilsCompanion = t;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ElementAtSubscriber(subscriber, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage));
    }

    static final class ElementAtSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {
        final boolean ColorUtils;
        final T ColorUtilsCompanion;
        long FlutterError;
        boolean IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        Subscription ToggleMessageCompanion;

        ElementAtSubscriber(Subscriber<? super T> subscriber, long j, T t, boolean z) {
            super(subscriber);
            this.IsEnabledMessageCompanion = j;
            this.ColorUtilsCompanion = t;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
                this.ToggleMessageCompanion = subscription;
                this.Messages_gKt.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            long j = this.FlutterError;
            if (j != this.IsEnabledMessageCompanion) {
                this.FlutterError = j + 1;
                return;
            }
            this.IsEnabledMessage = true;
            this.ToggleMessageCompanion.cancel();
            ColorUtils(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.Messages_gKt.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            T t = this.ColorUtilsCompanion;
            if (t != null) {
                ColorUtils(t);
            } else if (this.ColorUtils) {
                this.Messages_gKt.onError(new NoSuchElementException());
            } else {
                this.Messages_gKt.onComplete();
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.ToggleMessageCompanion.cancel();
        }
    }
}
