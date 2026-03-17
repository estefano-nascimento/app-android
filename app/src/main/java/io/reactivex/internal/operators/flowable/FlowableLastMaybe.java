package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableLastMaybe<T> extends Maybe<T> {
    final Publisher<T> FlutterError;

    public FlowableLastMaybe(Publisher<T> publisher) {
        this.FlutterError = publisher;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.FlutterError.subscribe(new LastSubscriber(maybeObserver));
    }

    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        final MaybeObserver<? super T> ColorUtils;
        Subscription FlutterError;
        T IsEnabledMessage;

        LastSubscriber(MaybeObserver<? super T> maybeObserver) {
            this.ColorUtils = maybeObserver;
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

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.ColorUtils.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError = SubscriptionHelper.CANCELLED;
            this.IsEnabledMessage = null;
            this.ColorUtils.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError = SubscriptionHelper.CANCELLED;
            T t = this.IsEnabledMessage;
            if (t != null) {
                this.IsEnabledMessage = null;
                this.ColorUtils.onSuccess(t);
            } else {
                this.ColorUtils.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage = t;
        }
    }
}
