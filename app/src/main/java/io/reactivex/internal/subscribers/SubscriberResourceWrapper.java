package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<Disposable> implements FlowableSubscriber<T>, Disposable, Subscription {
    final AtomicReference<Subscription> FlutterError = new AtomicReference<>();
    final Subscriber<? super T> IsEnabledMessageCompanion;

    public SubscriberResourceWrapper(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.FlutterError(this.FlutterError, subscription)) {
            this.IsEnabledMessageCompanion.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        this.IsEnabledMessageCompanion.onNext(t);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        DisposableHelper.IsEnabledMessage(this);
        this.IsEnabledMessageCompanion.onError(th);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        DisposableHelper.IsEnabledMessage(this);
        this.IsEnabledMessageCompanion.onComplete();
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
            this.FlutterError.get().request(j);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        SubscriptionHelper.IsEnabledMessage(this.FlutterError);
        DisposableHelper.IsEnabledMessage(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.FlutterError.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        dispose();
    }
}
