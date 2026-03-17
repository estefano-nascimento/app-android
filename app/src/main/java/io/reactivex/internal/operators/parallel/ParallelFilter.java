package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelFilter<T> extends ParallelFlowable<T> {
    final ParallelFlowable<T> ColorUtils;
    final Predicate<? super T> ColorUtilsCompanion;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super T>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super T> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtilsCompanion);
                } else {
                    subscriberArr2[i] = new ParallelFilterSubscriber(subscriber, this.ColorUtilsCompanion);
                }
            }
            this.ColorUtils.FlutterError(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    static abstract class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {
        boolean ColorUtils;
        Subscription ColorUtilsCompanion;
        final Predicate<? super T> FlutterError;

        BaseFilterSubscriber(Predicate<? super T> predicate) {
            this.FlutterError = predicate;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t) || this.ColorUtils) {
                return;
            }
            this.ColorUtilsCompanion.request(1L);
        }
    }

    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {
        final Subscriber<? super T> IsEnabledMessage;

        ParallelFilterSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            super(predicate);
            this.IsEnabledMessage = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.ColorUtils) {
                return false;
            }
            try {
                if (!this.FlutterError.test(t)) {
                    return false;
                }
                this.IsEnabledMessage.onNext(t);
                return true;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.IsEnabledMessage.onComplete();
        }
    }

    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {
        final ConditionalSubscriber<? super T> IsEnabledMessageCompanion;

        ParallelFilterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate) {
            super(predicate);
            this.IsEnabledMessageCompanion = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.ColorUtils) {
                return false;
            }
            try {
                if (this.FlutterError.test(t)) {
                    return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(t);
                }
                return false;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtils) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils = true;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
