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
public final class FlowableSingle<T> extends AbstractFlowableWithUpstream<T, T> {
    final boolean ColorUtils;
    final T ColorUtilsCompanion;

    public FlowableSingle(Flowable<T> flowable, T t, boolean z) {
        super(flowable);
        this.ColorUtilsCompanion = t;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SingleElementSubscriber(subscriber, this.ColorUtilsCompanion, this.ColorUtils));
    }

    static final class SingleElementSubscriber<T> extends DeferredScalarSubscription<T> implements FlowableSubscriber<T> {
        Subscription ColorUtils;
        boolean FlutterError;
        final T IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;

        SingleElementSubscriber(Subscriber<? super T> subscriber, T t, boolean z) {
            super(subscriber);
            this.IsEnabledMessage = t;
            this.IsEnabledMessageCompanion = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.Messages_gKt.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            if (this.ArtificialStackFrames != null) {
                this.FlutterError = true;
                this.ColorUtils.cancel();
                this.Messages_gKt.onError(new IllegalArgumentException("Sequence contains more than one element!"));
                return;
            }
            this.ArtificialStackFrames = t;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.Messages_gKt.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            T t = this.ArtificialStackFrames;
            this.ArtificialStackFrames = null;
            if (t == null) {
                t = this.IsEnabledMessage;
            }
            if (t != null) {
                ColorUtils(t);
            } else if (this.IsEnabledMessageCompanion) {
                this.Messages_gKt.onError(new NoSuchElementException());
            } else {
                this.Messages_gKt.onComplete();
            }
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            this.ColorUtils.cancel();
        }
    }
}
