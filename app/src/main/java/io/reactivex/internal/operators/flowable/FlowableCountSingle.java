package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableCountSingle<T> extends Single<Long> implements FuseToFlowable<Long> {
    final Flowable<T> ColorUtilsCompanion;

    public FlowableCountSingle(Flowable<T> flowable) {
        this.ColorUtilsCompanion = flowable;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Long> singleObserver) {
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new CountSubscriber(singleObserver));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<Long> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableCount(this.ColorUtilsCompanion));
    }

    static final class CountSubscriber implements FlowableSubscriber<Object>, Disposable {
        long ColorUtilsCompanion;
        Subscription FlutterError;
        final SingleObserver<? super Long> IsEnabledMessageCompanion;

        CountSubscriber(SingleObserver<? super Long> singleObserver) {
            this.IsEnabledMessageCompanion = singleObserver;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessageCompanion.onSuccess(Long.valueOf(this.ColorUtilsCompanion));
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.cancel();
            this.FlutterError = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError == SubscriptionHelper.CANCELLED;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            this.ColorUtilsCompanion++;
        }
    }
}
