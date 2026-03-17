package io.reactivex.processors;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class AsyncProcessor<T> extends FlowableProcessor<T> {
    static final AsyncSubscription[] FlutterError = new AsyncSubscription[0];
    static final AsyncSubscription[] IsEnabledMessageCompanion = new AsyncSubscription[0];
    T ColorUtils;
    Throwable ColorUtilsCompanion;
    final AtomicReference<AsyncSubscription<T>[]> IsEnabledMessage = new AtomicReference<>(FlutterError);

    AsyncProcessor() {
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (this.IsEnabledMessage.get() == IsEnabledMessageCompanion) {
            subscription.cancel();
        } else {
            subscription.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.IsEnabledMessage.get() == IsEnabledMessageCompanion) {
            return;
        }
        this.ColorUtils = t;
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        AsyncSubscription<T>[] asyncSubscriptionArr = this.IsEnabledMessage.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = IsEnabledMessageCompanion;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ColorUtils = null;
        this.ColorUtilsCompanion = th;
        for (AsyncSubscription<T> asyncSubscription : this.IsEnabledMessage.getAndSet(asyncSubscriptionArr2)) {
            asyncSubscription.IsEnabledMessage(th);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        AsyncSubscription<T>[] asyncSubscriptionArr = this.IsEnabledMessage.get();
        AsyncSubscription<T>[] asyncSubscriptionArr2 = IsEnabledMessageCompanion;
        if (asyncSubscriptionArr == asyncSubscriptionArr2) {
            return;
        }
        T t = this.ColorUtils;
        AsyncSubscription<T>[] andSet = this.IsEnabledMessage.getAndSet(asyncSubscriptionArr2);
        int i = 0;
        if (t == null) {
            int length = andSet.length;
            while (i < length) {
                andSet[i].IsEnabledMessageCompanion();
                i++;
            }
            return;
        }
        int length2 = andSet.length;
        while (i < length2) {
            andSet[i].ColorUtils(t);
            i++;
        }
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        AsyncSubscription<T> asyncSubscription = new AsyncSubscription<>(subscriber, this);
        subscriber.onSubscribe(asyncSubscription);
        do {
            asyncSubscriptionArr = this.IsEnabledMessage.get();
            if (asyncSubscriptionArr == IsEnabledMessageCompanion) {
                Throwable th = this.ColorUtilsCompanion;
                if (th != null) {
                    subscriber.onError(th);
                    return;
                }
                T t = this.ColorUtils;
                if (t != null) {
                    asyncSubscription.ColorUtils(t);
                    return;
                } else {
                    asyncSubscription.IsEnabledMessageCompanion();
                    return;
                }
            }
            int length = asyncSubscriptionArr.length;
            asyncSubscriptionArr2 = new AsyncSubscription[length + 1];
            System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr2, 0, length);
            asyncSubscriptionArr2[length] = asyncSubscription;
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, asyncSubscriptionArr, asyncSubscriptionArr2));
        if (asyncSubscription.get() == 4) {
            IsEnabledMessageCompanion(asyncSubscription);
        }
    }

    final void IsEnabledMessageCompanion(AsyncSubscription<T> asyncSubscription) {
        AsyncSubscription<T>[] asyncSubscriptionArr;
        AsyncSubscription[] asyncSubscriptionArr2;
        do {
            asyncSubscriptionArr = this.IsEnabledMessage.get();
            int length = asyncSubscriptionArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (asyncSubscriptionArr[i] == asyncSubscription) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                asyncSubscriptionArr2 = FlutterError;
            } else {
                AsyncSubscription[] asyncSubscriptionArr3 = new AsyncSubscription[length - 1];
                System.arraycopy(asyncSubscriptionArr, 0, asyncSubscriptionArr3, 0, i);
                System.arraycopy(asyncSubscriptionArr, i + 1, asyncSubscriptionArr3, i, (length - i) - 1);
                asyncSubscriptionArr2 = asyncSubscriptionArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, asyncSubscriptionArr, asyncSubscriptionArr2));
    }

    static final class AsyncSubscription<T> extends DeferredScalarSubscription<T> {
        final AsyncProcessor<T> ColorUtils;

        AsyncSubscription(Subscriber<? super T> subscriber, AsyncProcessor<T> asyncProcessor) {
            super(subscriber);
            this.ColorUtils = asyncProcessor;
        }

        @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
        public final void cancel() {
            if (getAndSet(4) != 4) {
                this.ColorUtils.IsEnabledMessageCompanion(this);
            }
        }

        final void IsEnabledMessageCompanion() {
            if (get() == 4) {
                return;
            }
            this.Messages_gKt.onComplete();
        }

        final void IsEnabledMessage(Throwable th) {
            if (get() == 4) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.Messages_gKt.onError(th);
            }
        }
    }
}
