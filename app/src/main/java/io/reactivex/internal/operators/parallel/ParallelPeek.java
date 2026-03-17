package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.LongConsumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelPeek<T> extends ParallelFlowable<T> {
    final Action ColorUtils;
    final Action ColorUtilsCompanion;
    final Consumer<? super T> FlutterError;
    final Action IsEnabledMessage;
    final Consumer<? super Throwable> IsEnabledMessageCompanion;
    final Consumer<? super Subscription> Messages_gKt;
    final ParallelFlowable<T> ToggleMessage;
    final LongConsumer ToggleMessageCompanion;
    final Consumer<? super T> WakelockPlusApiCompanion;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super T>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                subscriberArr2[i] = new ParallelPeekSubscriber(subscriberArr[i], this);
            }
            this.ToggleMessage.FlutterError(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ToggleMessage.FlutterError();
    }

    static final class ParallelPeekSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        boolean ColorUtils;
        final ParallelPeek<T> FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        ParallelPeekSubscriber(Subscriber<? super T> subscriber, ParallelPeek<T> parallelPeek) {
            this.IsEnabledMessage = subscriber;
            this.FlutterError = parallelPeek;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            try {
                LongConsumer longConsumer = this.FlutterError.ToggleMessageCompanion;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
            this.IsEnabledMessageCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            try {
                this.FlutterError.IsEnabledMessage.run();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
            this.IsEnabledMessageCompanion.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                try {
                    this.FlutterError.Messages_gKt.accept(subscription);
                    this.IsEnabledMessage.onSubscribe(this);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    subscription.cancel();
                    this.IsEnabledMessage.onSubscribe(EmptySubscription.INSTANCE);
                    onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            try {
                this.FlutterError.WakelockPlusApiCompanion.accept(t);
                this.IsEnabledMessage.onNext(t);
                try {
                    this.FlutterError.FlutterError.accept(t);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                onError(th2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ColorUtils = true;
            try {
                this.FlutterError.IsEnabledMessageCompanion.accept(th);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.IsEnabledMessage.onError(th);
            try {
                this.FlutterError.ColorUtils.run();
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(th3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            try {
                this.FlutterError.ColorUtilsCompanion.run();
                this.IsEnabledMessage.onComplete();
                try {
                    this.FlutterError.ColorUtils.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(th2);
            }
        }
    }
}
