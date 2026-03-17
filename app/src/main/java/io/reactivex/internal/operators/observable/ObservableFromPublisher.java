package io.reactivex.internal.operators.observable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFromPublisher<T> extends Observable<T> {
    final Publisher<? extends T> IsEnabledMessage;

    public ObservableFromPublisher(Publisher<? extends T> publisher) {
        this.IsEnabledMessage = publisher;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessage.subscribe(new PublisherSubscriber(observer));
    }

    static final class PublisherSubscriber<T> implements FlowableSubscriber<T>, Disposable {
        final Observer<? super T> IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        PublisherSubscriber(Observer<? super T> observer) {
            this.IsEnabledMessage = observer;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage.onNext(t);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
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
