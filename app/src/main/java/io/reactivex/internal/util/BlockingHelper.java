package io.reactivex.internal.util;

import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.NonBlockingThread;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public final class BlockingHelper {
    private BlockingHelper() {
        throw new IllegalStateException("No instances!");
    }

    public static void IsEnabledMessageCompanion(CountDownLatch countDownLatch, Disposable disposable) {
        if (countDownLatch.getCount() == 0) {
            return;
        }
        try {
            IsEnabledMessageCompanion();
            countDownLatch.await();
        } catch (InterruptedException e) {
            disposable.dispose();
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for subscription to complete.", e);
        }
    }

    public static void IsEnabledMessageCompanion() {
        if (RxJavaPlugins.ColorUtils()) {
            if ((Thread.currentThread() instanceof NonBlockingThread) || RxJavaPlugins.IsEnabledMessage()) {
                StringBuilder sb = new StringBuilder("Attempt to block on a Scheduler ");
                sb.append(Thread.currentThread().getName());
                sb.append(" that doesn't support blocking operators as they may lead to deadlock");
                throw new IllegalStateException(sb.toString());
            }
        }
    }
}
