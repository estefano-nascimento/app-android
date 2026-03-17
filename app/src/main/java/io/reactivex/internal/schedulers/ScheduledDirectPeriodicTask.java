package io.reactivex.internal.schedulers;

import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    public ScheduledDirectPeriodicTask(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.IsEnabledMessage = Thread.currentThread();
        try {
            this.FlutterError.run();
            this.IsEnabledMessage = null;
        } catch (Throwable th) {
            this.IsEnabledMessage = null;
            lazySet(ColorUtils);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
