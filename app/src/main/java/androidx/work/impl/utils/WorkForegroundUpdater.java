package androidx.work.impl.utils;

import android.content.Context;
import androidx.work.ForegroundInfo;
import androidx.work.ForegroundUpdater;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class WorkForegroundUpdater implements ForegroundUpdater {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("WMFgUpdater");
    final ForegroundProcessor ColorUtils;
    private final TaskExecutor FlutterError;
    final WorkSpecDao IsEnabledMessage;

    public WorkForegroundUpdater(WorkDatabase workDatabase, ForegroundProcessor foregroundProcessor, TaskExecutor taskExecutor) {
        this.ColorUtils = foregroundProcessor;
        this.FlutterError = taskExecutor;
        this.IsEnabledMessage = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.work.ForegroundUpdater
    public final ListenableFuture<Void> FlutterError(final Context context, final UUID uuid, final ForegroundInfo foregroundInfo) {
        final SettableFuture settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
        this.FlutterError.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.work.impl.utils.WorkForegroundUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!settableFutureColorUtilsCompanion.isCancelled()) {
                        String string = uuid.toString();
                        WorkInfo.State state = WorkForegroundUpdater.this.IsEnabledMessage.getState(string);
                        if (state == null || state == WorkInfo.State.SUCCEEDED || state == WorkInfo.State.FAILED || state == WorkInfo.State.CANCELLED) {
                            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                        }
                        WorkForegroundUpdater.this.ColorUtils.ColorUtils(string, foregroundInfo);
                        context.startService(SystemForegroundDispatcher.FlutterError(context, string, foregroundInfo));
                    }
                    settableFutureColorUtilsCompanion.ColorUtils((Object) null);
                } catch (Throwable th) {
                    settableFutureColorUtilsCompanion.IsEnabledMessage(th);
                }
            }
        });
        return settableFutureColorUtilsCompanion;
    }
}
