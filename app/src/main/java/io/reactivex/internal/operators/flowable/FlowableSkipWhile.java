package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSkipWhile<T> extends AbstractFlowableWithUpstream<T, T> {
    final Predicate<? super T> IsEnabledMessage;

    public FlowableSkipWhile(Flowable<T> flowable, Predicate<? super T> predicate) {
        super(flowable);
        this.IsEnabledMessage = predicate;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SkipWhileSubscriber(subscriber, this.IsEnabledMessage));
    }

    static final class SkipWhileSubscriber<T> implements FlowableSubscriber<T>, Subscription {
        Subscription ColorUtils;
        boolean ColorUtilsCompanion;
        final Predicate<? super T> FlutterError;
        final Subscriber<? super T> IsEnabledMessageCompanion;

        SkipWhileSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            this.IsEnabledMessageCompanion = subscriber;
            this.FlutterError = predicate;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                this.IsEnabledMessageCompanion.onNext(t);
                return;
            }
            try {
                if (this.FlutterError.test(t)) {
                    this.ColorUtils.request(1L);
                } else {
                    this.ColorUtilsCompanion = true;
                    this.IsEnabledMessageCompanion.onNext(t);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtils.cancel();
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtils.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils.cancel();
        }
    }
}
