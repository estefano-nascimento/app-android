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
public final class FlowableAnySingle<T> extends Single<Boolean> implements FuseToFlowable<Boolean> {
    final Flowable<T> ColorUtilsCompanion;
    final Predicate<? super T> FlutterError;

    public FlowableAnySingle(Flowable<T> flowable, Predicate<? super T> predicate) {
        this.ColorUtilsCompanion = flowable;
        this.FlutterError = predicate;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new AnySubscriber(singleObserver, this.FlutterError));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<Boolean> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableAny(this.ColorUtilsCompanion, this.FlutterError));
    }

    static final class AnySubscriber<T> implements FlowableSubscriber<T>, Disposable {
        Subscription ColorUtils;
        final SingleObserver<? super Boolean> FlutterError;
        boolean IsEnabledMessage;
        final Predicate<? super T> IsEnabledMessageCompanion;

        AnySubscriber(SingleObserver<? super Boolean> singleObserver, Predicate<? super T> predicate) {
            this.FlutterError = singleObserver;
            this.IsEnabledMessageCompanion = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                if (this.IsEnabledMessageCompanion.test(t)) {
                    this.IsEnabledMessage = true;
                    this.ColorUtils.cancel();
                    this.ColorUtils = SubscriptionHelper.CANCELLED;
                    this.FlutterError.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.cancel();
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            this.FlutterError.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils = SubscriptionHelper.CANCELLED;
            this.FlutterError.onSuccess(Boolean.FALSE);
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
