package io.reactivex.internal.subscribers;

import android.os.Process;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements FlowableSubscriber<T> {
    public static int ToggleMessageCompanion;
    public static int WakelockPlusApi;
    protected boolean IsEnabledMessage;
    protected Subscription WakelockPlusApiCompanion;

    public DeferredScalarSubscriber(Subscriber<? super R> subscriber) {
        super(subscriber);
    }

    public void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanion, subscription)) {
            this.WakelockPlusApiCompanion = subscription;
            this.Messages_gKt.onSubscribe(this);
            subscription.request(Long.MAX_VALUE);
        }
    }

    public void onError(Throwable th) {
        this.ArtificialStackFrames = null;
        this.Messages_gKt.onError(th);
    }

    public void onComplete() {
        if (this.IsEnabledMessage) {
            ColorUtils(this.ArtificialStackFrames);
        } else {
            this.Messages_gKt.onComplete();
        }
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, org.reactivestreams.Subscription
    public void cancel() {
        super.cancel();
        this.WakelockPlusApiCompanion.cancel();
    }

    public static int IsEnabledMessageCompanion() {
        int i = WakelockPlusApi;
        int i2 = i % 8055261;
        WakelockPlusApi = i + 1;
        if (i2 != 0) {
            return ToggleMessageCompanion;
        }
        int iMyUid = Process.myUid();
        ToggleMessageCompanion = iMyUid;
        return iMyUid;
    }
}
