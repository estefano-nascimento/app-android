package io.reactivex.internal.operators.parallel;

import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelMap<T, R> extends ParallelFlowable<R> {
    final ParallelFlowable<T> ColorUtils;
    final Function<? super T, ? extends R> ColorUtilsCompanion;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super R>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super R> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelMapConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtilsCompanion);
                } else {
                    subscriberArr2[i] = new ParallelMapSubscriber(subscriber, this.ColorUtilsCompanion);
                }
            }
            this.ColorUtils.FlutterError(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    static final class ParallelMapSubscriber<T, R> implements FlowableSubscriber<T>, Subscription {
        final Function<? super T, ? extends R> ColorUtils;
        boolean ColorUtilsCompanion;
        Subscription FlutterError;
        final Subscriber<? super R> IsEnabledMessageCompanion;

        ParallelMapSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends R> function) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ColorUtils = function;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.FlutterError.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                this.IsEnabledMessageCompanion.onNext(ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessageCompanion.onComplete();
        }
    }

    static final class ParallelMapConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {
        final ConditionalSubscriber<? super R> ColorUtils;
        final Function<? super T, ? extends R> ColorUtilsCompanion;
        boolean IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        ParallelMapConditionalSubscriber(ConditionalSubscriber<? super R> conditionalSubscriber, Function<? super T, ? extends R> function) {
            this.ColorUtils = conditionalSubscriber;
            this.ColorUtilsCompanion = function;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.IsEnabledMessageCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            try {
                this.ColorUtils.onNext(ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.IsEnabledMessage) {
                return false;
            }
            try {
                return this.ColorUtils.IsEnabledMessageCompanion(ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper returned a null value"));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                onError(th);
                return false;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils.onComplete();
        }
    }
}
