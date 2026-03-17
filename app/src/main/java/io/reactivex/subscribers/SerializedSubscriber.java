package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class SerializedSubscriber<T> implements FlowableSubscriber<T>, Subscription {
    boolean ColorUtils;
    AppendOnlyLinkedArrayList<Object> ColorUtilsCompanion;
    volatile boolean FlutterError;
    final boolean IsEnabledMessage;
    final Subscriber<? super T> IsEnabledMessageCompanion;
    Subscription Messages_gKt;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, (byte) 0);
    }

    private SerializedSubscriber(Subscriber<? super T> subscriber, byte b) {
        this.IsEnabledMessageCompanion = subscriber;
        this.IsEnabledMessage = false;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
            this.Messages_gKt = subscription;
            this.IsEnabledMessageCompanion.onSubscribe(this);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        if (this.FlutterError) {
            return;
        }
        if (t == null) {
            this.Messages_gKt.cancel();
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.FlutterError) {
                return;
            }
            if (this.ColorUtils) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList2 = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList2 == null) {
                    appendOnlyLinkedArrayList2 = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtilsCompanion = appendOnlyLinkedArrayList2;
                }
                appendOnlyLinkedArrayList2.FlutterError(NotificationLite.IsEnabledMessageCompanion(t));
                return;
            }
            this.ColorUtils = true;
            this.IsEnabledMessageCompanion.onNext(t);
            do {
                synchronized (this) {
                    appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                    if (appendOnlyLinkedArrayList == null) {
                        this.ColorUtils = false;
                        return;
                    }
                    this.ColorUtilsCompanion = null;
                }
            } while (!appendOnlyLinkedArrayList.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        if (this.FlutterError) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.FlutterError) {
                if (this.ColorUtils) {
                    this.FlutterError = true;
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                        this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                    }
                    Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(th);
                    if (this.IsEnabledMessage) {
                        appendOnlyLinkedArrayList.FlutterError(objIsEnabledMessageCompanion);
                    } else {
                        appendOnlyLinkedArrayList.IsEnabledMessageCompanion[0] = objIsEnabledMessageCompanion;
                    }
                    return;
                }
                this.FlutterError = true;
                this.ColorUtils = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessageCompanion.onError(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.FlutterError) {
            return;
        }
        synchronized (this) {
            if (this.FlutterError) {
                return;
            }
            if (this.ColorUtils) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.ColorUtils());
                return;
            }
            this.FlutterError = true;
            this.ColorUtils = true;
            this.IsEnabledMessageCompanion.onComplete();
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        this.Messages_gKt.request(j);
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        this.Messages_gKt.cancel();
    }
}
