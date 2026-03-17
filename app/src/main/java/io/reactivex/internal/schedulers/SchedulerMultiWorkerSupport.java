package io.reactivex.internal.schedulers;

import io.reactivex.Scheduler;

/* JADX INFO: loaded from: classes5.dex */
public interface SchedulerMultiWorkerSupport {

    /* JADX INFO: loaded from: classes11.dex */
    public interface WorkerCallback {
        void ColorUtilsCompanion(int i, Scheduler.Worker worker);
    }

    void ColorUtilsCompanion(int i, WorkerCallback workerCallback);
}
