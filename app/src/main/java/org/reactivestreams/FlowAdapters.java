package org.reactivestreams;

import java.util.concurrent.Flow;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowAdapters {
    private FlowAdapters() {
        throw new IllegalStateException("No instances!");
    }

    static final class FlowToReactiveSubscription implements Flow.Subscription {
        final Subscription IsEnabledMessage;

        public FlowToReactiveSubscription(Subscription subscription) {
            this.IsEnabledMessage = subscription;
        }

        @Override // java.util.concurrent.Flow.Subscription
        public final void request(long j) {
            this.IsEnabledMessage.request(j);
        }

        @Override // java.util.concurrent.Flow.Subscription
        public final void cancel() {
            this.IsEnabledMessage.cancel();
        }
    }

    static final class ReactiveToFlowSubscription implements Subscription {
        final Flow.Subscription ColorUtilsCompanion;

        public ReactiveToFlowSubscription(Flow.Subscription subscription) {
            this.ColorUtilsCompanion = subscription;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
        }
    }

    static final class FlowToReactiveSubscriber<T> implements Flow.Subscriber<T> {
        final Subscriber<? super T> FlutterError;

        public FlowToReactiveSubscriber(Subscriber<? super T> subscriber) {
            this.FlutterError = subscriber;
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onSubscribe(Flow.Subscription subscription) {
            this.FlutterError.onSubscribe(subscription == null ? null : new ReactiveToFlowSubscription(subscription));
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onComplete() {
            this.FlutterError.onComplete();
        }
    }

    static final class ReactiveToFlowSubscriber<T> implements Subscriber<T> {
        final Flow.Subscriber<? super T> FlutterError;

        public ReactiveToFlowSubscriber(Flow.Subscriber<? super T> subscriber) {
            this.FlutterError = subscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.FlutterError.onSubscribe(subscription == null ? null : new FlowToReactiveSubscription(subscription));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.FlutterError.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.onComplete();
        }
    }

    static final class ReactiveToFlowProcessor<T, U> implements Processor<T, U> {
        final Flow.Processor<? super T, ? extends U> ColorUtils;

        @Override // org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            this.ColorUtils.onSubscribe(subscription == null ? null : new FlowToReactiveSubscription(subscription));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtils.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }

        @Override // org.reactivestreams.Publisher
        public final void subscribe(Subscriber<? super U> subscriber) {
            this.ColorUtils.subscribe(subscriber == null ? null : new FlowToReactiveSubscriber(subscriber));
        }
    }

    static final class FlowToReactiveProcessor<T, U> implements Flow.Processor<T, U> {
        final Processor<? super T, ? extends U> ColorUtilsCompanion;

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onSubscribe(Flow.Subscription subscription) {
            this.ColorUtilsCompanion.onSubscribe(subscription == null ? null : new ReactiveToFlowSubscription(subscription));
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onNext(T t) {
            this.ColorUtilsCompanion.onNext(t);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // java.util.concurrent.Flow.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // java.util.concurrent.Flow.Publisher
        public final void subscribe(Flow.Subscriber<? super U> subscriber) {
            this.ColorUtilsCompanion.subscribe(subscriber == null ? null : new ReactiveToFlowSubscriber(subscriber));
        }
    }

    static final class ReactivePublisherFromFlow<T> implements Publisher<T> {
        final Flow.Publisher<? extends T> ColorUtils;

        @Override // org.reactivestreams.Publisher
        public final void subscribe(Subscriber<? super T> subscriber) {
            this.ColorUtils.subscribe(subscriber == null ? null : new FlowToReactiveSubscriber(subscriber));
        }
    }

    static final class FlowPublisherFromReactive<T> implements Flow.Publisher<T> {
        final Publisher<? extends T> FlutterError;

        @Override // java.util.concurrent.Flow.Publisher
        public final void subscribe(Flow.Subscriber<? super T> subscriber) {
            this.FlutterError.subscribe(subscriber == null ? null : new ReactiveToFlowSubscriber(subscriber));
        }
    }
}
