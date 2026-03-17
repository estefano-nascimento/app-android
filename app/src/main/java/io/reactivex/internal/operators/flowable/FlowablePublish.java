package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, FlowablePublishClassic<T> {
    final int ColorUtils;
    final AtomicReference<PublishSubscriber<T>> FlutterError;
    final Publisher<T> IsEnabledMessage;
    final Flowable<T> IsEnabledMessageCompanion;

    public static <T> ConnectableFlowable<T> FlutterError(Flowable<T> flowable, int i) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.IsEnabledMessage(new FlowablePublish(new FlowablePublisher(atomicReference, i), flowable, atomicReference, i));
    }

    private FlowablePublish(Publisher<T> publisher, Flowable<T> flowable, AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
        this.IsEnabledMessage = publisher;
        this.IsEnabledMessageCompanion = flowable;
        this.FlutterError = atomicReference;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessage.subscribe(subscriber);
    }

    @Override // io.reactivex.flowables.ConnectableFlowable
    public final void ColorUtils(Consumer<? super Disposable> consumer) {
        PublishSubscriber<T> publishSubscriber;
        while (true) {
            publishSubscriber = this.FlutterError.get();
            if (publishSubscriber != null && !publishSubscriber.isDisposed()) {
                break;
            }
            PublishSubscriber<T> publishSubscriber2 = new PublishSubscriber<>(this.FlutterError, this.ColorUtils);
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, publishSubscriber, publishSubscriber2)) {
                publishSubscriber = publishSubscriber2;
                break;
            }
        }
        boolean z = false;
        if (!publishSubscriber.WakelockPlusApiCompanion.get() && publishSubscriber.WakelockPlusApiCompanion.compareAndSet(false, true)) {
            z = true;
        }
        try {
            consumer.accept(publishSubscriber);
            if (z) {
                this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) publishSubscriber);
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    static final class PublishSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
        volatile SimpleQueue<T> ColorUtils;
        final int FlutterError;
        final AtomicReference<PublishSubscriber<T>> IsEnabledMessageCompanion;
        volatile Object Messages_gKt;
        int ToggleMessage;
        final AtomicReference<Subscription> ToggleMessageCompanion = new AtomicReference<>();
        final AtomicReference<InnerSubscriber<T>[]> WakelockPlusApi = new AtomicReference<>(IsEnabledMessage);
        final AtomicBoolean WakelockPlusApiCompanion = new AtomicBoolean();
        static final InnerSubscriber[] IsEnabledMessage = new InnerSubscriber[0];
        static final InnerSubscriber[] ColorUtilsCompanion = new InnerSubscriber[0];

        PublishSubscriber(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.IsEnabledMessageCompanion = atomicReference;
            this.FlutterError = i;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            InnerSubscriber<T>[] innerSubscriberArr = this.WakelockPlusApi.get();
            InnerSubscriber<T>[] innerSubscriberArr2 = ColorUtilsCompanion;
            if (innerSubscriberArr == innerSubscriberArr2 || this.WakelockPlusApi.getAndSet(innerSubscriberArr2) == innerSubscriberArr2) {
                return;
            }
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, this, null);
            SubscriptionHelper.IsEnabledMessage(this.ToggleMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApi.get() == ColorUtilsCompanion;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.ToggleMessageCompanion, subscription)) {
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.ToggleMessage = iColorUtilsCompanion;
                        this.ColorUtils = queueSubscription;
                        this.Messages_gKt = NotificationLite.ColorUtils();
                        IsEnabledMessage();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ToggleMessage = iColorUtilsCompanion;
                        this.ColorUtils = queueSubscription;
                        subscription.request(this.FlutterError);
                        return;
                    }
                }
                this.ColorUtils = new SpscArrayQueue(this.FlutterError);
                subscription.request(this.FlutterError);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ToggleMessage == 0 && !this.ColorUtils.offer(t)) {
                onError(new MissingBackpressureException("Prefetch queue is full?!"));
            } else {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.Messages_gKt == null) {
                this.Messages_gKt = NotificationLite.IsEnabledMessageCompanion(th);
                IsEnabledMessage();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.Messages_gKt == null) {
                this.Messages_gKt = NotificationLite.ColorUtils();
                IsEnabledMessage();
            }
        }

        final void ColorUtilsCompanion(InnerSubscriber<T> innerSubscriber) {
            InnerSubscriber<T>[] innerSubscriberArr;
            InnerSubscriber[] innerSubscriberArr2;
            do {
                innerSubscriberArr = this.WakelockPlusApi.get();
                int length = innerSubscriberArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerSubscriberArr[i].equals(innerSubscriber)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerSubscriberArr2 = IsEnabledMessage;
                } else {
                    InnerSubscriber[] innerSubscriberArr3 = new InnerSubscriber[length - 1];
                    System.arraycopy(innerSubscriberArr, 0, innerSubscriberArr3, 0, i);
                    System.arraycopy(innerSubscriberArr, i + 1, innerSubscriberArr3, i, (length - i) - 1);
                    innerSubscriberArr2 = innerSubscriberArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, innerSubscriberArr, innerSubscriberArr2));
        }

        private boolean ColorUtils(Object obj, boolean z) {
            int i = 0;
            if (obj != null) {
                if (!NotificationLite.FlutterError(obj)) {
                    Throwable thIsEnabledMessage = NotificationLite.IsEnabledMessage(obj);
                    PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, this, null);
                    InnerSubscriber<T>[] andSet = this.WakelockPlusApi.getAndSet(ColorUtilsCompanion);
                    if (andSet.length != 0) {
                        int length = andSet.length;
                        while (i < length) {
                            andSet[i].IsEnabledMessage.onError(thIsEnabledMessage);
                            i++;
                        }
                    } else {
                        RxJavaPlugins.IsEnabledMessageCompanion(thIsEnabledMessage);
                    }
                    return true;
                }
                if (z) {
                    PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, this, null);
                    InnerSubscriber<T>[] andSet2 = this.WakelockPlusApi.getAndSet(ColorUtilsCompanion);
                    int length2 = andSet2.length;
                    while (i < length2) {
                        andSet2[i].IsEnabledMessage.onComplete();
                        i++;
                    }
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:71:0x0122, code lost:
        
            if (r11 == 0) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x0127, code lost:
        
            if (r25.ToggleMessage == 1) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x0129, code lost:
        
            r25.ToggleMessageCompanion.get().request(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0135, code lost:
        
            r4 = r0;
            r3 = true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessage() {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber.IsEnabledMessage():void");
        }
    }

    static final class InnerSubscriber<T> extends AtomicLong implements Subscription {
        volatile PublishSubscriber<T> ColorUtilsCompanion;
        long FlutterError;
        final Subscriber<? super T> IsEnabledMessage;

        InnerSubscriber(Subscriber<? super T> subscriber) {
            this.IsEnabledMessage = subscriber;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtils(this, j);
                PublishSubscriber<T> publishSubscriber = this.ColorUtilsCompanion;
                if (publishSubscriber != null) {
                    publishSubscriber.IsEnabledMessage();
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            PublishSubscriber<T> publishSubscriber;
            if (get() == Long.MIN_VALUE || getAndSet(Long.MIN_VALUE) == Long.MIN_VALUE || (publishSubscriber = this.ColorUtilsCompanion) == null) {
                return;
            }
            publishSubscriber.ColorUtilsCompanion(this);
            publishSubscriber.IsEnabledMessage();
        }
    }

    static final class FlowablePublisher<T> implements Publisher<T> {
        private final AtomicReference<PublishSubscriber<T>> ColorUtilsCompanion;
        private final int IsEnabledMessageCompanion;

        FlowablePublisher(AtomicReference<PublishSubscriber<T>> atomicReference, int i) {
            this.ColorUtilsCompanion = atomicReference;
            this.IsEnabledMessageCompanion = i;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0008, code lost:
        
            continue;
         */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
        @Override // org.reactivestreams.Publisher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void subscribe(org.reactivestreams.Subscriber<? super T> r6) {
            /*
                r5 = this;
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber r0 = new io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber
                r0.<init>(r6)
                r6.onSubscribe(r0)
            L8:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber<T>> r6 = r5.ColorUtilsCompanion
                java.lang.Object r6 = r6.get()
                io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber r6 = (io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber) r6
                if (r6 == 0) goto L18
                boolean r1 = r6.isDisposed()
                if (r1 == 0) goto L2a
            L18:
                io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber r1 = new io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber<T>> r2 = r5.ColorUtilsCompanion
                int r3 = r5.IsEnabledMessageCompanion
                r1.<init>(r2, r3)
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$PublishSubscriber<T>> r2 = r5.ColorUtilsCompanion
                boolean r6 = androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r2, r6, r1)
                if (r6 == 0) goto L8
                r6 = r1
            L2a:
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber<T>[]> r1 = r6.WakelockPlusApi
                java.lang.Object r1 = r1.get()
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber[] r1 = (io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[]) r1
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber[] r2 = io.reactivex.internal.operators.flowable.FlowablePublish.PublishSubscriber.ColorUtilsCompanion
                if (r1 != r2) goto L37
                goto L8
            L37:
                int r2 = r1.length
                int r3 = r2 + 1
                io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber[] r3 = new io.reactivex.internal.operators.flowable.FlowablePublish.InnerSubscriber[r3]
                r4 = 0
                java.lang.System.arraycopy(r1, r4, r3, r4, r2)
                r3[r2] = r0
                java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.flowable.FlowablePublish$InnerSubscriber<T>[]> r2 = r6.WakelockPlusApi
                boolean r1 = androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r2, r1, r3)
                if (r1 == 0) goto L2a
                long r1 = r0.get()
                r3 = -9223372036854775808
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L58
                r6.ColorUtilsCompanion(r0)
                goto L5a
            L58:
                r0.ColorUtilsCompanion = r6
            L5a:
                r6.IsEnabledMessage()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowablePublish.FlowablePublisher.subscribe(org.reactivestreams.Subscriber):void");
        }
    }

    @Override // io.reactivex.internal.operators.flowable.FlowablePublishClassic
    public final Publisher<T> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // io.reactivex.internal.operators.flowable.FlowablePublishClassic
    public final int IsEnabledMessage() {
        return this.ColorUtils;
    }
}
