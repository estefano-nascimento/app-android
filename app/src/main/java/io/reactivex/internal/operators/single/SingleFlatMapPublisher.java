package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleFlatMapPublisher<T, R> extends Flowable<R> {
    final SingleSource<T> ColorUtils;
    final Function<? super T, ? extends Publisher<? extends R>> IsEnabledMessageCompanion;

    public SingleFlatMapPublisher(SingleSource<T> singleSource, Function<? super T, ? extends Publisher<? extends R>> function) {
        this.ColorUtils = singleSource;
        this.IsEnabledMessageCompanion = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.ColorUtils.subscribe(new SingleFlatMapPublisherObserver(subscriber, this.IsEnabledMessageCompanion));
    }

    static final class SingleFlatMapPublisherObserver<S, T> extends AtomicLong implements SingleObserver<S>, FlowableSubscriber<T>, Subscription {
        final AtomicReference<Subscription> ColorUtils = new AtomicReference<>();
        final Subscriber<? super T> ColorUtilsCompanion;
        final Function<? super S, ? extends Publisher<? extends T>> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        SingleFlatMapPublisherObserver(Subscriber<? super T> subscriber, Function<? super S, ? extends Publisher<? extends T>> function) {
            this.ColorUtilsCompanion = subscriber;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion = disposable;
            this.ColorUtilsCompanion.onSubscribe(this);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(S s) {
            try {
                ((Publisher) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(s), "the mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.ColorUtils, this, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtilsCompanion.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.ColorUtils, this, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion.dispose();
            SubscriptionHelper.IsEnabledMessage(this.ColorUtils);
        }
    }
}
