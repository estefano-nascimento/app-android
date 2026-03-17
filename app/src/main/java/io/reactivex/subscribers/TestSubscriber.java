package io.reactivex.subscribers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements FlowableSubscriber<T>, Subscription, Disposable {
    private final AtomicLong ArtificialStackFrames;
    private final Subscriber<? super T> Messages_gKt;
    private volatile boolean ToggleMessageCompanion;
    private final AtomicReference<Subscription> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private QueueSubscription<T> WakelockPlusApiCompanioncodec2;

    enum EmptySubscriber implements FlowableSubscriber<Object> {
        INSTANCE;

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
        }
    }

    public TestSubscriber() {
        this(EmptySubscriber.INSTANCE, Long.MAX_VALUE);
    }

    public TestSubscriber(long j) {
        this(EmptySubscriber.INSTANCE, j);
    }

    private TestSubscriber(Subscriber<? super T> subscriber, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Negative initial request not allowed");
        }
        this.Messages_gKt = subscriber;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicReference<>();
        this.ArtificialStackFrames = new AtomicLong(j);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        this.WakelockPlusApi = Thread.currentThread();
        if (subscription == null) {
            this.IsEnabledMessageCompanion.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0, null, subscription)) {
            subscription.cancel();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() != SubscriptionHelper.CANCELLED) {
                List<Throwable> list = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("onSubscribe received multiple subscriptions: ");
                sb.append(subscription);
                list.add(new IllegalStateException(sb.toString()));
                return;
            }
            return;
        }
        if (this.ToggleMessage != 0 && (subscription instanceof QueueSubscription)) {
            QueueSubscription<T> queueSubscription = (QueueSubscription) subscription;
            this.WakelockPlusApiCompanioncodec2 = queueSubscription;
            int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(this.ToggleMessage);
            this.IsEnabledMessage = iColorUtilsCompanion;
            if (iColorUtilsCompanion == 1) {
                this.ColorUtilsCompanion = true;
                this.WakelockPlusApi = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.WakelockPlusApiCompanioncodec2.poll();
                        if (tPoll != null) {
                            this.WakelockPlusApiCompanion.add(tPoll);
                        } else {
                            this.FlutterError++;
                            return;
                        }
                    } catch (Throwable th) {
                        this.IsEnabledMessageCompanion.add(th);
                        return;
                    }
                }
            }
        }
        this.Messages_gKt.onSubscribe(subscription);
        long andSet = this.ArtificialStackFrames.getAndSet(0L);
        if (andSet != 0) {
            subscription.request(andSet);
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        if (!this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() == null) {
                this.IsEnabledMessageCompanion.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.WakelockPlusApi = Thread.currentThread();
        if (this.IsEnabledMessage != 2) {
            this.WakelockPlusApiCompanion.add(t);
            if (t == null) {
                this.IsEnabledMessageCompanion.add(new NullPointerException("onNext received a null value"));
            }
            this.Messages_gKt.onNext(t);
            return;
        }
        while (true) {
            try {
                T tPoll = this.WakelockPlusApiCompanioncodec2.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.WakelockPlusApiCompanion.add(tPoll);
                }
            } catch (Throwable th) {
                this.IsEnabledMessageCompanion.add(th);
                this.WakelockPlusApiCompanioncodec2.cancel();
                return;
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (!this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() == null) {
                this.IsEnabledMessageCompanion.add(new NullPointerException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.WakelockPlusApi = Thread.currentThread();
            this.IsEnabledMessageCompanion.add(th);
            if (th == null) {
                this.IsEnabledMessageCompanion.add(new IllegalStateException("onError received a null Throwable"));
            }
            this.Messages_gKt.onError(th);
        } finally {
            this.ColorUtils.countDown();
        }
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        if (!this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0.get() == null) {
                this.IsEnabledMessageCompanion.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.WakelockPlusApi = Thread.currentThread();
            this.FlutterError++;
            this.Messages_gKt.onComplete();
        } finally {
            this.ColorUtils.countDown();
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        SubscriptionHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ArtificialStackFrames, j);
    }

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
        if (this.ToggleMessageCompanion) {
            return;
        }
        this.ToggleMessageCompanion = true;
        SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        cancel();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ToggleMessageCompanion;
    }
}
