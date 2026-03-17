package io.reactivex.processors;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class PublishProcessor<T> extends FlowableProcessor<T> {
    Throwable ColorUtils;
    public final AtomicReference<PublishSubscription<T>[]> IsEnabledMessageCompanion = new AtomicReference<>(ColorUtilsCompanion);
    static final PublishSubscription[] IsEnabledMessage = new PublishSubscription[0];
    static final PublishSubscription[] ColorUtilsCompanion = new PublishSubscription[0];

    @CheckReturnValue
    public static <T> PublishProcessor<T> FlutterError() {
        return new PublishProcessor<>();
    }

    PublishProcessor() {
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        PublishSubscription<T> publishSubscription = new PublishSubscription<>(subscriber, this);
        subscriber.onSubscribe(publishSubscription);
        do {
            publishSubscriptionArr = this.IsEnabledMessageCompanion.get();
            if (publishSubscriptionArr == IsEnabledMessage) {
                Throwable th = this.ColorUtils;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                } else {
                    subscriber.onComplete();
                    return;
                }
            }
            int length = publishSubscriptionArr.length;
            publishSubscriptionArr2 = new PublishSubscription[length + 1];
            System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr2, 0, length);
            publishSubscriptionArr2[length] = publishSubscription;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, publishSubscriptionArr, publishSubscriptionArr2));
        if (publishSubscription.get() == Long.MIN_VALUE) {
            IsEnabledMessage(publishSubscription);
        }
    }

    final void IsEnabledMessage(PublishSubscription<T> publishSubscription) {
        PublishSubscription<T>[] publishSubscriptionArr;
        PublishSubscription[] publishSubscriptionArr2;
        do {
            publishSubscriptionArr = this.IsEnabledMessageCompanion.get();
            if (publishSubscriptionArr == IsEnabledMessage || publishSubscriptionArr == ColorUtilsCompanion) {
                return;
            }
            int length = publishSubscriptionArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (publishSubscriptionArr[i] == publishSubscription) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                publishSubscriptionArr2 = ColorUtilsCompanion;
            } else {
                PublishSubscription[] publishSubscriptionArr3 = new PublishSubscription[length - 1];
                System.arraycopy(publishSubscriptionArr, 0, publishSubscriptionArr3, 0, i);
                System.arraycopy(publishSubscriptionArr, i + 1, publishSubscriptionArr3, i, (length - i) - 1);
                publishSubscriptionArr2 = publishSubscriptionArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, publishSubscriptionArr, publishSubscriptionArr2));
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (this.IsEnabledMessageCompanion.get() == IsEnabledMessage) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (PublishSubscription<T> publishSubscription : this.IsEnabledMessageCompanion.get()) {
            long j = publishSubscription.get();
            if (j != Long.MIN_VALUE) {
                if (j != 0) {
                    publishSubscription.ColorUtils.onNext(t);
                    BackpressureHelper.FlutterError(publishSubscription, 1L);
                } else {
                    publishSubscription.cancel();
                    publishSubscription.ColorUtils.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        PublishSubscription<T>[] publishSubscriptionArr = this.IsEnabledMessageCompanion.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = IsEnabledMessage;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ColorUtils = th;
        for (PublishSubscription<T> publishSubscription : this.IsEnabledMessageCompanion.getAndSet(publishSubscriptionArr2)) {
            if (publishSubscription.get() != Long.MIN_VALUE) {
                publishSubscription.ColorUtils.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        PublishSubscription<T>[] publishSubscriptionArr = this.IsEnabledMessageCompanion.get();
        PublishSubscription<T>[] publishSubscriptionArr2 = IsEnabledMessage;
        if (publishSubscriptionArr == publishSubscriptionArr2) {
            return;
        }
        for (PublishSubscription<T> publishSubscription : this.IsEnabledMessageCompanion.getAndSet(publishSubscriptionArr2)) {
            if (publishSubscription.get() != Long.MIN_VALUE) {
                publishSubscription.ColorUtils.onComplete();
            }
        }
    }

    public static final class PublishSubscription<T> extends AtomicLong implements Subscription {
        final Subscriber<? super T> ColorUtils;
        final PublishProcessor<T> FlutterError;

        PublishSubscription(Subscriber<? super T> subscriber, PublishProcessor<T> publishProcessor) {
            this.ColorUtils = subscriber;
            this.FlutterError = publishProcessor;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtils(this, j);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.FlutterError.IsEnabledMessage(this);
            }
        }
    }
}
