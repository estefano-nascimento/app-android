package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class BoundedSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription, Disposable, LambdaConsumerIntrospection {
    final int ColorUtils;
    final Action ColorUtilsCompanion;
    final Consumer<? super Throwable> FlutterError;
    final int IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final Consumer<? super T> Messages_gKt;
    final Consumer<? super Subscription> WakelockPlusApi;

    public BoundedSubscriber(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Subscription> consumer3, int i) {
        this.Messages_gKt = consumer;
        this.FlutterError = consumer2;
        this.ColorUtilsCompanion = action;
        this.WakelockPlusApi = consumer3;
        this.IsEnabledMessage = i;
        this.ColorUtils = i - (i >> 2);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.FlutterError(this, subscription)) {
            try {
                this.WakelockPlusApi.accept(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                subscription.cancel();
                onError(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.Messages_gKt.accept(t);
            int i = this.IsEnabledMessageCompanion + 1;
            if (i != this.ColorUtils) {
                this.IsEnabledMessageCompanion = i;
            } else {
                this.IsEnabledMessageCompanion = 0;
                get().request(this.ColorUtils);
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        if (get() != SubscriptionHelper.CANCELLED) {
            lazySet(SubscriptionHelper.CANCELLED);
            try {
                this.FlutterError.accept(th);
                return;
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
                return;
            }
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (get() != SubscriptionHelper.CANCELLED) {
            lazySet(SubscriptionHelper.CANCELLED);
            try {
                this.ColorUtilsCompanion.run();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        cancel();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        get().request(j);
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        SubscriptionHelper.IsEnabledMessage(this);
    }
}
