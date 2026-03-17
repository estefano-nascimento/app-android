package io.reactivex.processors;

import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class SerializedProcessor<T> extends FlowableProcessor<T> {
    final FlowableProcessor<T> ColorUtils;
    AppendOnlyLinkedArrayList<Object> ColorUtilsCompanion;
    volatile boolean IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    public SerializedProcessor(FlowableProcessor<T> flowableProcessor) {
        this.ColorUtils = flowableProcessor;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.ColorUtils.subscribe(subscriber);
    }

    @Override // org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (!this.IsEnabledMessage) {
            synchronized (this) {
                boolean z = true;
                if (!this.IsEnabledMessage) {
                    if (this.IsEnabledMessageCompanion) {
                        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                        if (appendOnlyLinkedArrayList == null) {
                            appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                            this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                        }
                        appendOnlyLinkedArrayList.FlutterError(NotificationLite.IsEnabledMessageCompanion(subscription));
                        return;
                    }
                    this.IsEnabledMessageCompanion = true;
                    z = false;
                }
                if (!z) {
                    this.ColorUtils.onSubscribe(subscription);
                    ColorUtils();
                    return;
                }
            }
        }
        subscription.cancel();
    }

    @Override // org.reactivestreams.Subscriber
    public final void onNext(T t) {
        if (this.IsEnabledMessage) {
            return;
        }
        synchronized (this) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.IsEnabledMessageCompanion) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.IsEnabledMessageCompanion(t));
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtils.onNext(t);
            ColorUtils();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onError(Throwable th) {
        if (this.IsEnabledMessage) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.IsEnabledMessage) {
                this.IsEnabledMessage = true;
                if (this.IsEnabledMessageCompanion) {
                    AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                    if (appendOnlyLinkedArrayList == null) {
                        appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                        this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                    }
                    appendOnlyLinkedArrayList.IsEnabledMessageCompanion[0] = NotificationLite.IsEnabledMessageCompanion(th);
                    return;
                }
                this.IsEnabledMessageCompanion = true;
                z = false;
            }
            if (z) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtils.onError(th);
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        if (this.IsEnabledMessage) {
            return;
        }
        synchronized (this) {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            if (this.IsEnabledMessageCompanion) {
                AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    appendOnlyLinkedArrayList = new AppendOnlyLinkedArrayList<>();
                    this.ColorUtilsCompanion = appendOnlyLinkedArrayList;
                }
                appendOnlyLinkedArrayList.FlutterError(NotificationLite.ColorUtils());
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.ColorUtils.onComplete();
        }
    }

    private void ColorUtils() {
        AppendOnlyLinkedArrayList<Object> appendOnlyLinkedArrayList;
        while (true) {
            synchronized (this) {
                appendOnlyLinkedArrayList = this.ColorUtilsCompanion;
                if (appendOnlyLinkedArrayList == null) {
                    this.IsEnabledMessageCompanion = false;
                    return;
                }
                this.ColorUtilsCompanion = null;
            }
            appendOnlyLinkedArrayList.ColorUtilsCompanion(this.ColorUtils);
        }
    }
}
