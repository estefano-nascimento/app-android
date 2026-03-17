package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDoFinally<T> extends AbstractFlowableWithUpstream<T, T> {
    final Action ColorUtils;

    public FlowableDoFinally(Flowable<T> flowable, Action action) {
        super(flowable);
        this.ColorUtils = action;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DoFinallyConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtils));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DoFinallySubscriber(subscriber, this.ColorUtils));
        }
    }

    static final class DoFinallySubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {
        Subscription ColorUtils;
        boolean ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        final Action IsEnabledMessage;
        QueueSubscription<T> IsEnabledMessageCompanion;

        DoFinallySubscriber(Subscriber<? super T> subscriber, Action action) {
            this.FlutterError = subscriber;
            this.IsEnabledMessage = action;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                if (subscription instanceof QueueSubscription) {
                    this.IsEnabledMessageCompanion = (QueueSubscription) subscription;
                }
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
            if (compareAndSet(0, 1)) {
                try {
                    this.IsEnabledMessage.run();
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.onComplete();
            if (compareAndSet(0, 1)) {
                try {
                    this.IsEnabledMessage.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils.cancel();
            if (compareAndSet(0, 1)) {
                try {
                    this.IsEnabledMessage.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtils.request(j);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            QueueSubscription<T> queueSubscription = this.IsEnabledMessageCompanion;
            if (queueSubscription == null || (i & 4) != 0) {
                return 0;
            }
            int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(i);
            if (iColorUtilsCompanion != 0) {
                this.ColorUtilsCompanion = iColorUtilsCompanion == 1;
            }
            return iColorUtilsCompanion;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.IsEnabledMessageCompanion.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.IsEnabledMessageCompanion.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.IsEnabledMessageCompanion.poll();
            if (tPoll == null && this.ColorUtilsCompanion && compareAndSet(0, 1)) {
                try {
                    this.IsEnabledMessage.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
            return tPoll;
        }
    }

    static final class DoFinallyConditionalSubscriber<T> extends BasicIntQueueSubscription<T> implements ConditionalSubscriber<T> {
        QueueSubscription<T> ColorUtils;
        final ConditionalSubscriber<? super T> ColorUtilsCompanion;
        final Action FlutterError;
        Subscription IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        DoFinallyConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Action action) {
            this.ColorUtilsCompanion = conditionalSubscriber;
            this.FlutterError = action;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessage, subscription)) {
                this.IsEnabledMessage = subscription;
                if (subscription instanceof QueueSubscription) {
                    this.ColorUtils = (QueueSubscription) subscription;
                }
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtilsCompanion.onNext(t);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            return this.ColorUtilsCompanion.IsEnabledMessageCompanion(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(th2);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessage.cancel();
            if (compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.IsEnabledMessage.request(j);
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            QueueSubscription<T> queueSubscription = this.ColorUtils;
            if (queueSubscription == null || (i & 4) != 0) {
                return 0;
            }
            int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(i);
            if (iColorUtilsCompanion != 0) {
                this.IsEnabledMessageCompanion = iColorUtilsCompanion == 1;
            }
            return iColorUtilsCompanion;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtils.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtils.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.ColorUtils.poll();
            if (tPoll == null && this.IsEnabledMessageCompanion && compareAndSet(0, 1)) {
                try {
                    this.FlutterError.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
            return tPoll;
        }
    }
}
