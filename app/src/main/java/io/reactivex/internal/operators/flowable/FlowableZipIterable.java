package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableZipIterable<T, U, V> extends AbstractFlowableWithUpstream<T, V> {
    final BiFunction<? super T, ? super U, ? extends V> ColorUtilsCompanion;
    final Iterable<U> IsEnabledMessage;

    public FlowableZipIterable(Flowable<T> flowable, Iterable<U> iterable, BiFunction<? super T, ? super U, ? extends V> biFunction) {
        super(flowable);
        this.IsEnabledMessage = iterable;
        this.ColorUtilsCompanion = biFunction;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super V> subscriber) {
        try {
            Iterator it = (Iterator) ObjectHelper.ColorUtils(this.IsEnabledMessage.iterator(), "The iterator returned by other is null");
            try {
                if (!it.hasNext()) {
                    EmptySubscription.IsEnabledMessage(subscriber);
                } else {
                    this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ZipIterableSubscriber(subscriber, it, this.ColorUtilsCompanion));
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptySubscription.ColorUtils(th, subscriber);
            }
        } catch (Throwable th2) {
            Exceptions.ColorUtils(th2);
            EmptySubscription.ColorUtils(th2, subscriber);
        }
    }

    static final class ZipIterableSubscriber<T, U, V> implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super V> ColorUtils;
        final Iterator<U> ColorUtilsCompanion;
        Subscription FlutterError;
        final BiFunction<? super T, ? super U, ? extends V> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ZipIterableSubscriber(Subscriber<? super V> subscriber, Iterator<U> it, BiFunction<? super T, ? super U, ? extends V> biFunction) {
            this.ColorUtils = subscriber;
            this.ColorUtilsCompanion = it;
            this.IsEnabledMessage = biFunction;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            try {
                try {
                    this.ColorUtils.onNext(ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(t, ObjectHelper.ColorUtils(this.ColorUtilsCompanion.next(), "The iterator returned a null value")), "The zipper function returned a null value"));
                    try {
                        if (this.ColorUtilsCompanion.hasNext()) {
                            return;
                        }
                        this.IsEnabledMessageCompanion = true;
                        this.FlutterError.cancel();
                        this.ColorUtils.onComplete();
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessageCompanion = true;
                        this.FlutterError.cancel();
                        this.ColorUtils.onError(th);
                    }
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    this.IsEnabledMessageCompanion = true;
                    this.FlutterError.cancel();
                    this.ColorUtils.onError(th2);
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                this.IsEnabledMessageCompanion = true;
                this.FlutterError.cancel();
                this.ColorUtils.onError(th3);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessageCompanion = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtils.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.FlutterError.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError.cancel();
        }
    }
}
