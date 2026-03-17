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
public final class FlowableElementAtMaybe<T> extends Maybe<T> implements FuseToFlowable<T> {
    final Flowable<T> FlutterError;
    final long IsEnabledMessageCompanion;

    public FlowableElementAtMaybe(Flowable<T> flowable, long j) {
        this.FlutterError = flowable;
        this.IsEnabledMessageCompanion = j;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.FlutterError.subscribe((FlowableSubscriber) new ElementAtSubscriber(maybeObserver, this.IsEnabledMessageCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToFlowable
    public final Flowable<T> ColorUtilsCompanion() {
        return RxJavaPlugins.ColorUtilsCompanion(new FlowableElementAt(this.FlutterError, this.IsEnabledMessageCompanion, null, false));
    }

    static final class ElementAtSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        final long ColorUtils;
        boolean ColorUtilsCompanion;
        long FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        ElementAtSubscriber(MaybeObserver<? super T> maybeObserver, long j) {
            this.IsEnabledMessage = maybeObserver;
            this.ColorUtils = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            long j = this.FlutterError;
            if (j != this.ColorUtils) {
                this.FlutterError = j + 1;
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessageCompanion.cancel();
            this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion = SubscriptionHelper.CANCELLED;
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessage.onComplete();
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
