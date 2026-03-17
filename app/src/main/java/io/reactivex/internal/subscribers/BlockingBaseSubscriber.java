package io.reactivex.internal.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public abstract class BlockingBaseSubscriber<T> extends CountDownLatch implements FlowableSubscriber<T> {
    Subscription ColorUtils;
    volatile boolean ColorUtilsCompanion;
    T FlutterError;
    Throwable IsEnabledMessage;

    public BlockingBaseSubscriber() {
        super(1);
    }

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    public final void onSubscribe(Subscription subscription) {
        if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
            this.ColorUtils = subscription;
            if (this.ColorUtilsCompanion) {
                return;
            }
            subscription.request(Long.MAX_VALUE);
            if (this.ColorUtilsCompanion) {
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                subscription.cancel();
            }
        }
    }

    @Override // org.reactivestreams.Subscriber
    public final void onComplete() {
        countDown();
    }

    public final T FlutterError() {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                await();
            } catch (InterruptedException e) {
                Subscription subscription = this.ColorUtils;
                this.ColorUtils = SubscriptionHelper.CANCELLED;
                if (subscription != null) {
                    subscription.cancel();
                }
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }
        Throwable th = this.IsEnabledMessage;
        if (th == null) {
            return this.FlutterError;
        }
        throw ExceptionHelper.ColorUtilsCompanion(th);
    }
}
