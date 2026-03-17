package io.reactivex.internal.util;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class EndConsumerHelper {
    private EndConsumerHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static boolean ColorUtils(Disposable disposable, Disposable disposable2, Class<?> cls) {
        ObjectHelper.ColorUtils(disposable2, "next is null");
        if (disposable == null) {
            return true;
        }
        disposable2.dispose();
        if (disposable == DisposableHelper.DISPOSED) {
            return false;
        }
        ColorUtils(cls);
        return false;
    }

    public static boolean FlutterError(AtomicReference<Disposable> atomicReference, Disposable disposable, Class<?> cls) {
        ObjectHelper.ColorUtils(disposable, "next is null");
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, null, disposable)) {
            return true;
        }
        disposable.dispose();
        if (atomicReference.get() == DisposableHelper.DISPOSED) {
            return false;
        }
        ColorUtils(cls);
        return false;
    }

    public static boolean ColorUtils(Subscription subscription, Subscription subscription2, Class<?> cls) {
        ObjectHelper.ColorUtils(subscription2, "next is null");
        if (subscription == null) {
            return true;
        }
        subscription2.cancel();
        if (subscription == SubscriptionHelper.CANCELLED) {
            return false;
        }
        ColorUtils(cls);
        return false;
    }

    public static boolean FlutterError(AtomicReference<Subscription> atomicReference, Subscription subscription, Class<?> cls) {
        ObjectHelper.ColorUtils(subscription, "next is null");
        if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, null, subscription)) {
            return true;
        }
        subscription.cancel();
        if (atomicReference.get() == SubscriptionHelper.CANCELLED) {
            return false;
        }
        ColorUtils(cls);
        return false;
    }

    private static void ColorUtils(Class<?> cls) {
        String name = cls.getName();
        StringBuilder sb = new StringBuilder("It is not allowed to subscribe with a(n) ");
        sb.append(name);
        sb.append(" multiple times. Please create a fresh instance of ");
        sb.append(name);
        sb.append(" and subscribe that to the target source instead.");
        RxJavaPlugins.IsEnabledMessageCompanion(new ProtocolViolationException(sb.toString()));
    }
}
