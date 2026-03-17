package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.NoSuchElementException;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableLastSingle<T> extends Single<T> {
    final T ColorUtilsCompanion;
    final Publisher<T> IsEnabledMessage;

    public FlowableLastSingle(Publisher<T> publisher, T t) {
        this.IsEnabledMessage = publisher;
        this.ColorUtilsCompanion = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessage.subscribe(new LastSubscriber(singleObserver, this.ColorUtilsCompanion));
    }

    static final class LastSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        T ColorUtils;
        Subscription ColorUtilsCompanion;
        final T FlutterError;
        final SingleObserver<? super T> IsEnabledMessageCompanion;

        LastSubscriber(SingleObserver<? super T> singleObserver, T t) {
            this.IsEnabledMessageCompanion = singleObserver;
            this.FlutterError = t;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion.cancel();
            this.ColorUtilsCompanion = SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion == SubscriptionHelper.CANCELLED;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = SubscriptionHelper.CANCELLED;
            this.ColorUtils = null;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion = SubscriptionHelper.CANCELLED;
            T t = this.ColorUtils;
            if (t != null) {
                this.ColorUtils = null;
                this.IsEnabledMessageCompanion.onSuccess(t);
                return;
            }
            T t2 = this.FlutterError;
            if (t2 != null) {
                this.IsEnabledMessageCompanion.onSuccess(t2);
            } else {
                this.IsEnabledMessageCompanion.onError(new NoSuchElementException());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtils = t;
        }
    }
}
