package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class NewThreadScheduler extends Scheduler {
    private static final RxThreadFactory FlutterError = new RxThreadFactory("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.newthread-priority", 5).intValue())));
    final ThreadFactory ColorUtils;

    public NewThreadScheduler() {
        this(FlutterError);
    }

    private NewThreadScheduler(ThreadFactory threadFactory) {
        this.ColorUtils = threadFactory;
    }

    @Override // io.reactivex.Scheduler
    public final Scheduler.Worker createWorker() {
        return new NewThreadWorker(this.ColorUtils);
    }
}
