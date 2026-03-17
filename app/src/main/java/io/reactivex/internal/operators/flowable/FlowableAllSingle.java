package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableAllSingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {
    final Flowable<T> ColorUtilsCompanion;
    final Predicate<? super T> IsEnabledMessageCompanion;

    public FlowableAllSingle(Flowable<T> flowable, Predicate<? super T> predicate) {
        this.ColorUtilsCompanion = flowable;
        this.IsEnabledMessageCompanion = predicate;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new AllSubscriber(singleObserver, this.IsEnabledMessageCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<Boolean> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableAll(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion));
    }

    static final class AllSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        final SingleObserver<? super Boolean> ColorUtilsCompanion;
        boolean FlutterError;
        final Predicate<? super T> IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        AllSubscriber(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.ColorUtilsCompanion = singleObserver;
            this.IsEnabledMessage = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            try {
                if (this.IsEnabledMessage.test(t)) {
                    return;
                }
                this.FlutterError = true;
                this.IsEnabledMessageCompanion.cancel();
                this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
                this.ColorUtilsCompanion.onSuccess(Boolean.FALSE);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.cancel();
                this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
            this.ColorUtilsCompanion.onSuccess(Boolean.TRUE);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.cancel();
            this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion == SubscriptionHelper.CANCELLED;
        }
    }
}
