package io.reactivex.internal.subscriptions;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public enum SubscriptionHelper implements Subscription {
    CANCELLED;

    @Override // org.reactivestreams.Subscription
    public final void cancel() {
    }

    @Override // org.reactivestreams.Subscription
    public final void request(long j) {
    }

    public static boolean ColorUtils(Subscription subscription, Subscription subscription2) {
        if (subscription2 == null) {
            RxJavaPlugins.IsEnabledMessageCompanion(new NullPointerException("next is null"));
            return false;
        }
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        RxJavaPlugins.IsEnabledMessageCompanion(new ProtocolViolationException("Subscription already set!"));
        return false;
    }

    public static boolean IsEnabledMessageCompanion(long j) {
        if (j > 0) {
            return true;
        }
        StringBuilder sb = new StringBuilder("n > 0 required but it was ");
        sb.append(j);
        RxJavaPlugins.IsEnabledMessageCompanion(new IllegalArgumentException(sb.toString()));
        return false;
    }

    public static void FlutterError(long j) {
        StringBuilder sb = new StringBuilder("More produced than requested: ");
        sb.append(j);
        RxJavaPlugins.IsEnabledMessageCompanion(new ProtocolViolationException(sb.toString()));
    }

    public static boolean FlutterError(AtomicReference<Subscription> atomicReference, Subscription subscription) {
        ObjectHelper.ColorUtils(subscription, "s is null");
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == CANCELLED) {
            return false;
        }
        RxJavaPlugins.IsEnabledMessageCompanion(new ProtocolViolationException("Subscription already set!"));
        return false;
    }

    public static boolean IsEnabledMessage(AtomicReference<Subscription> atomicReference) {
        Subscription andSet;
        Subscription subscription = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (subscription == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static boolean IsEnabledMessageCompanion(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, Subscription subscription) {
        if (!FlutterError(atomicReference, subscription)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        subscription.request(andSet);
        return true;
    }

    public static void ColorUtilsCompanion(AtomicReference<Subscription> atomicReference, AtomicLong atomicLong, long j) {
        Subscription subscription = atomicReference.get();
        if (subscription != null) {
            subscription.request(j);
            return;
        }
        if (IsEnabledMessageCompanion(j)) {
            BackpressureHelper.ColorUtilsCompanion(atomicLong, j);
            Subscription subscription2 = atomicReference.get();
            if (subscription2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    subscription2.request(andSet);
                }
            }
        }
    }

    public static boolean ColorUtils(AtomicReference<Subscription> atomicReference, Subscription subscription, long j) {
        if (!FlutterError(atomicReference, subscription)) {
            return false;
        }
        subscription.request(j);
        return true;
    }
}
