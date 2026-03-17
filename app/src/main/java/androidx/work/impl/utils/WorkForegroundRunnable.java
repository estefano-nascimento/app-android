package androidx.work.impl.utils;

import android.content.Context;
import androidx.core.os.BuildCompat;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class WorkForegroundRunnable implements Runnable {
    static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("WorkForegroundRunnable");
    final Context ColorUtils;
    final TaskExecutor FlutterError;
    public final SettableFuture<Void> IsEnabledMessage = SettableFuture.ColorUtilsCompanion();
    final ForegroundUpdater IsEnabledMessageCompanion;
    final ListenableWorker Messages_gKt;
    final WorkSpec ToggleMessage;

    public WorkForegroundRunnable(Context context, WorkSpec workSpec, ListenableWorker listenableWorker, ForegroundUpdater foregroundUpdater, TaskExecutor taskExecutor) {
        this.ColorUtils = context;
        this.ToggleMessage = workSpec;
        this.Messages_gKt = listenableWorker;
        this.IsEnabledMessageCompanion = foregroundUpdater;
        this.FlutterError = taskExecutor;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.ToggleMessage.expedited || BuildCompat.ColorUtils()) {
            this.IsEnabledMessage.ColorUtils((Void) null);
            return;
        }
        final SettableFuture settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
        this.FlutterError.IsEnabledMessageCompanion().execute(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundRunnable.1
            @Override // java.lang.Runnable
            public void run() {
                settableFutureColorUtilsCompanion.FlutterError(WorkForegroundRunnable.this.Messages_gKt.getForegroundInfoAsync());
            }
        });
        settableFutureColorUtilsCompanion.addListener(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundRunnable.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ForegroundInfo foregroundInfo = (ForegroundInfo) settableFutureColorUtilsCompanion.get();
                    if (foregroundInfo == null) {
                        throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", WorkForegroundRunnable.this.ToggleMessage.workerClassName));
                    }
                    Logger.FlutterError();
                    String str = WorkForegroundRunnable.ColorUtilsCompanion;
                    String str2 = WorkForegroundRunnable.this.ToggleMessage.workerClassName;
                    WorkForegroundRunnable.this.Messages_gKt.setRunInForeground(true);
                    WorkForegroundRunnable.this.IsEnabledMessage.FlutterError(WorkForegroundRunnable.this.IsEnabledMessageCompanion.FlutterError(WorkForegroundRunnable.this.ColorUtils, WorkForegroundRunnable.this.Messages_gKt.getId(), foregroundInfo));
                } catch (Throwable th) {
                    WorkForegroundRunnable.this.IsEnabledMessage.IsEnabledMessage(th);
                }
            }
        }, this.FlutterError.IsEnabledMessageCompanion());
    }
}
