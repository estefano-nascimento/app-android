package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableAmb<T> extends Flowable<T> {
    final Iterable<? extends Publisher<? extends T>> ColorUtils;
    final Publisher<? extends T>[] FlutterError;

    public FlowableAmb(Publisher<? extends T>[] publisherArr, Iterable<? extends Publisher<? extends T>> iterable) {
        this.FlutterError = publisherArr;
        this.ColorUtils = iterable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.FlutterError;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                length = 0;
                for (Publisher<? extends T> publisher : this.ColorUtils) {
                    if (publisher == null) {
                        EmptySubscription.ColorUtils(new NullPointerException("One of the sources is null"), subscriber);
                        return;
                    }
                    if (length == publisherArr.length) {
                        Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                        System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                        publisherArr = publisherArr2;
                    }
                    publisherArr[length] = publisher;
                    length++;
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptySubscription.ColorUtils(th, subscriber);
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            EmptySubscription.IsEnabledMessage(subscriber);
            return;
        }
        if (length == 1) {
            publisherArr[0].subscribe(subscriber);
            return;
        }
        AmbCoordinator ambCoordinator = new AmbCoordinator(subscriber, length);
        AmbInnerSubscriber<T>[] ambInnerSubscriberArr = ambCoordinator.IsEnabledMessageCompanion;
        int length2 = ambInnerSubscriberArr.length;
        int i = 0;
        while (i < length2) {
            int i2 = i + 1;
            ambInnerSubscriberArr[i] = new AmbInnerSubscriber<>(ambCoordinator, i2, ambCoordinator.ColorUtilsCompanion);
            i = i2;
        }
        ambCoordinator.IsEnabledMessage.lazySet(0);
        ambCoordinator.ColorUtilsCompanion.onSubscribe(ambCoordinator);
        for (int i3 = 0; i3 < length2 && ambCoordinator.IsEnabledMessage.get() == 0; i3++) {
            publisherArr[i3].subscribe(ambInnerSubscriberArr[i3]);
        }
    }

    static final class AmbCoordinator<T> implements Subscription {
        final Subscriber<? super T> ColorUtilsCompanion;
        final AtomicInteger IsEnabledMessage = new AtomicInteger();
        final AmbInnerSubscriber<T>[] IsEnabledMessageCompanion;

        AmbCoordinator(Subscriber<? super T> subscriber, int i) {
            this.ColorUtilsCompanion = subscriber;
            this.IsEnabledMessageCompanion = new AmbInnerSubscriber[i];
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                int i = this.IsEnabledMessage.get();
                if (i > 0) {
                    this.IsEnabledMessageCompanion[i - 1].request(j);
                    return;
                }
                if (i == 0) {
                    for (AmbInnerSubscriber<T> ambInnerSubscriber : this.IsEnabledMessageCompanion) {
                        ambInnerSubscriber.request(j);
                    }
                }
            }
        }

        public final boolean ColorUtilsCompanion(int i) {
            int i2 = 0;
            if (this.IsEnabledMessage.get() != 0 || !this.IsEnabledMessage.compareAndSet(0, i)) {
                return false;
            }
            AmbInnerSubscriber<T>[] ambInnerSubscriberArr = this.IsEnabledMessageCompanion;
            int length = ambInnerSubscriberArr.length;
            while (i2 < length) {
                int i3 = i2 + 1;
                if (i3 != i) {
                    ambInnerSubscriberArr[i2].cancel();
                }
                i2 = i3;
            }
            return true;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.IsEnabledMessage.get() != -1) {
                this.IsEnabledMessage.lazySet(-1);
                for (AmbInnerSubscriber<T> ambInnerSubscriber : this.IsEnabledMessageCompanion) {
                    ambInnerSubscriber.cancel();
                }
            }
        }
    }

    static final class AmbInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
        final AmbCoordinator<T> ColorUtils;
        final AtomicLong ColorUtilsCompanion = new AtomicLong();
        final Subscriber<? super T> FlutterError;
        boolean IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        AmbInnerSubscriber(AmbCoordinator<T> ambCoordinator, int i, Subscriber<? super T> subscriber) {
            this.ColorUtils = ambCoordinator;
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this, this.ColorUtilsCompanion, subscription);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this, this.ColorUtilsCompanion, j);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                this.FlutterError.onNext(t);
            } else if (this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion)) {
                this.IsEnabledMessage = true;
                this.FlutterError.onNext(t);
            } else {
                get().cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                this.FlutterError.onError(th);
            } else if (this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion)) {
                this.IsEnabledMessage = true;
                this.FlutterError.onError(th);
            } else {
                get().cancel();
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                this.FlutterError.onComplete();
            } else if (this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessageCompanion)) {
                this.IsEnabledMessage = true;
                this.FlutterError.onComplete();
            } else {
                get().cancel();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this);
        }
    }
}
