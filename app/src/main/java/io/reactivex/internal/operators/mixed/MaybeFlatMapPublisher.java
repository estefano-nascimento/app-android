package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeFlatMapPublisher<T, R> extends Flowable<R> {
    final MaybeSource<T> ColorUtils;
    final Function<? super T, ? extends Publisher<? extends R>> FlutterError;

    public MaybeFlatMapPublisher(MaybeSource<T> maybeSource, Function<? super T, ? extends Publisher<? extends R>> function) {
        this.ColorUtils = maybeSource;
        this.FlutterError = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.ColorUtils.subscribe(new FlatMapPublisherSubscriber(subscriber, this.FlutterError));
    }

    static final class FlatMapPublisherSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<R>, MaybeObserver<T>, Subscription {
        Disposable ColorUtils;
        final Subscriber<? super R> ColorUtilsCompanion;
        final Function<? super T, ? extends Publisher<? extends R>> FlutterError;
        final AtomicLong IsEnabledMessageCompanion = new AtomicLong();

        FlatMapPublisherSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function) {
            this.ColorUtilsCompanion = subscriber;
            this.FlutterError = function;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(R r) {
            this.ColorUtilsCompanion.onNext(r);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils.dispose();
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            try {
                ((Publisher) ObjectHelper.ColorUtils(this.FlutterError.apply(t), "The mapper returned a null Publisher")).subscribe(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this, this.IsEnabledMessageCompanion, subscription);
        }
    }
}
