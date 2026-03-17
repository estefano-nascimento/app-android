package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableAndThenPublisher<R> extends Flowable<R> {
    final Publisher<? extends R> FlutterError;
    final CompletableSource IsEnabledMessageCompanion;

    public CompletableAndThenPublisher(CompletableSource completableSource, Publisher<? extends R> publisher) {
        this.IsEnabledMessageCompanion = completableSource;
        this.FlutterError = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe(new AndThenPublisherSubscriber(subscriber, this.FlutterError));
    }

    static final class AndThenPublisherSubscriber<R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, CompletableObserver, Subscription {
        Disposable ColorUtils;
        final Subscriber<? super R> ColorUtilsCompanion;
        Publisher<? extends R> IsEnabledMessage;
        final AtomicLong IsEnabledMessageCompanion = new AtomicLong();

        AndThenPublisherSubscriber(Subscriber<? super R> subscriber, Publisher<? extends R> publisher) {
            this.ColorUtilsCompanion = subscriber;
            this.IsEnabledMessage = publisher;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(R r) {
            this.ColorUtilsCompanion.onNext(r);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            Publisher<? extends R> publisher = this.IsEnabledMessage;
            if (publisher == null) {
                this.ColorUtilsCompanion.onComplete();
            } else {
                this.IsEnabledMessage = null;
                publisher.subscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils.dispose();
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this, this.IsEnabledMessageCompanion, subscription);
        }
    }
}
