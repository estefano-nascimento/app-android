package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {
    final Action ColorUtilsCompanion;
    boolean FlutterError;
    final Predicate<? super T> IsEnabledMessage;
    final Consumer<? super Throwable> IsEnabledMessageCompanion;

    public ForEachWhileSubscriber(Predicate<? super T> predicate, Consumer<? super Throwable> consumer, Action action) {
        this.IsEnabledMessage = predicate;
        this.IsEnabledMessageCompanion = consumer;
        this.ColorUtilsCompanion = action;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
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
            dispose();
            onComplete();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            dispose();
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
        try {
            this.IsEnabledMessageCompanion.accept(th);
        } catch (Throwable th2) {
            Exceptions.ColorUtils(th2);
            RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.FlutterError) {
            return;
        }
        this.FlutterError = true;
        try {
            this.ColorUtilsCompanion.run();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        SubscriptionHelper.IsEnabledMessage(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }
}
