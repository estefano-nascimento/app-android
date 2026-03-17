package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSingleMaybe<T> extends Maybe<T> implements FuseToFlowable<T> {
    final Flowable<T> ColorUtilsCompanion;

    public FlowableSingleMaybe(Flowable<T> flowable) {
        this.ColorUtilsCompanion = flowable;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new SingleElementSubscriber(maybeObserver));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<T> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSingle(this.ColorUtilsCompanion, null, false));
    }

    static final class SingleElementSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        Subscription ColorUtils;
        T ColorUtilsCompanion;
        boolean IsEnabledMessage;
        final MaybeObserver<? super T> IsEnabledMessageCompanion;

        SingleElementSubscriber(MaybeObserver<? super T> maybeObserver) {
            this.IsEnabledMessageCompanion = maybeObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.ColorUtilsCompanion == null) {
                this.ColorUtilsCompanion = t;
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils.cancel();
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessageCompanion.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            T t = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = null;
            if (t == null) {
                this.IsEnabledMessageCompanion.onComplete();
            } else {
                this.IsEnabledMessageCompanion.onSuccess(t);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.cancel();
            this.ColorUtils = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils == SubscriptionHelper.CANCELLED;
        }
    }
}
