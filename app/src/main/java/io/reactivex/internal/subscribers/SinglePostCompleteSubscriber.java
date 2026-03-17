package io.reactivex.internal.subscribers;

import com.appsamurai.storyly.exoplayer2.common.C;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements FlowableSubscriber<T>, Subscription {
    protected R Messages_gKt;
    protected final Subscriber<? super R> ToggleMessage;
    protected Subscription ToggleMessageCompanion;
    protected long WakelockPlusApi;

    protected void ColorUtilsCompanion(R r) {
    }

    public SinglePostCompleteSubscriber(Subscriber<? super R> subscriber) {
        this.ToggleMessage = subscriber;
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
            this.ToggleMessageCompanion = subscription;
            this.ToggleMessage.onSubscribe(this);
        }
    }

    protected final void FlutterError(R r) {
        long j = this.WakelockPlusApi;
        if (j != 0) {
            BackpressureHelper.IsEnabledMessageCompanion(this, j);
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                ColorUtilsCompanion(r);
                return;
            }
            if ((j2 & Long.MAX_VALUE) != 0) {
                lazySet(C.TIME_UNSET);
                this.ToggleMessage.onNext(r);
                this.ToggleMessage.onComplete();
                return;
            } else {
                this.Messages_gKt = r;
                if (compareAndSet(0L, Long.MIN_VALUE)) {
                    return;
                } else {
                    this.Messages_gKt = null;
                }
            }
        }
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
        long j2;
        if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, C.TIME_UNSET)) {
                        this.ToggleMessage.onNext(this.Messages_gKt);
                        this.ToggleMessage.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, BackpressureHelper.ColorUtils(j2, j)));
            this.ToggleMessageCompanion.request(j);
        }
    }

    public void cancel() {
        this.ToggleMessageCompanion.cancel();
    }
}
