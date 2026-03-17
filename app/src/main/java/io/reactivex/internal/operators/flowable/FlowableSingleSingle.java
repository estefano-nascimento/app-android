package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.FuseToFlowable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.NoSuchElementException;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableSingleSingle<T> extends Single<T> implements FuseToFlowable<T> {
    final T ColorUtils;
    final Flowable<T> FlutterError;

    public FlowableSingleSingle(Flowable<T> flowable, T t) {
        this.FlutterError = flowable;
        this.ColorUtils = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.FlutterError.subscribe((FlowableSubscriber) new SingleElementSubscriber(singleObserver, this.ColorUtils));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<T> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableSingle(this.FlutterError, this.ColorUtils, true));
    }

    static final class SingleElementSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        T ColorUtils;
        final SingleObserver<? super T> ColorUtilsCompanion;
        boolean FlutterError;
        Subscription IsEnabledMessage;
        final T IsEnabledMessageCompanion;

        SingleElementSubscriber(SingleObserver<? super T> singleObserver, T t) {
            this.ColorUtilsCompanion = singleObserver;
            this.IsEnabledMessageCompanion = t;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessage, subscription)) {
                this.IsEnabledMessage = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            if (this.ColorUtils == null) {
                this.ColorUtils = t;
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessage.cancel();
            this.IsEnabledMessage = SubscriptionHelper.CANCELLED;
            this.ColorUtilsCompanion.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessage = SubscriptionHelper.CANCELLED;
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessage = SubscriptionHelper.CANCELLED;
            T t = this.ColorUtils;
            this.ColorUtils = null;
            if (t == null) {
                t = this.IsEnabledMessageCompanion;
            }
            if (t != null) {
                this.ColorUtilsCompanion.onSuccess(t);
            } else {
                this.ColorUtilsCompanion.onError(new NoSuchElementException());
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.cancel();
            this.IsEnabledMessage = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage == SubscriptionHelper.CANCELLED;
        }
    }
}
