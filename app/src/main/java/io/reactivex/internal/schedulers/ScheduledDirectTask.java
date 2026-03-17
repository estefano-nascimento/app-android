package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public final class ScheduledDirectTask extends AbstractDirectTask implements Callable<Void> {
    public ScheduledDirectTask(Runnable runnable) {
        super(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
    public Void call() throws Exception {
        this.IsEnabledMessage = Thread.currentThread();
        try {
            this.FlutterError.run();
            return null;
        } finally {
            lazySet(ColorUtils);
            this.IsEnabledMessage = null;
        }
    }
}
