package androidx.work.impl.utils;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Data;
import androidx.work.Logger;
import androidx.work.ProgressUpdater;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.WorkProgress;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class WorkProgressUpdater implements ProgressUpdater {
    static final String IsEnabledMessage = Logger.ColorUtilsCompanion("WorkProgressUpdater");
    final TaskExecutor ColorUtilsCompanion;
    final WorkDatabase FlutterError;

    public WorkProgressUpdater(WorkDatabase workDatabase, TaskExecutor taskExecutor) {
        this.FlutterError = workDatabase;
        this.ColorUtilsCompanion = taskExecutor;
    }

    @Override // androidx.work.ProgressUpdater
    public final ListenableFuture<Void> ColorUtils(final UUID uuid, final Data data) {
        final SettableFuture settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.work.impl.utils.WorkProgressUpdater.1
            @Override // java.lang.Runnable
            public void run() {
                WorkSpec workSpec;
                String string = uuid.toString();
                Logger.FlutterError();
                String str = WorkProgressUpdater.IsEnabledMessage;
                WorkDatabase workDatabase = WorkProgressUpdater.this.FlutterError;
                workDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    workSpec = WorkProgressUpdater.this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(string);
                } finally {
                    try {
                    } finally {
                    }
                }
                if (workSpec != null) {
                    if (workSpec.state == WorkInfo.State.RUNNING) {
                        WorkProgressUpdater.this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0().insert(new WorkProgress(string, data));
                    } else {
                        Logger.FlutterError();
                        String str2 = WorkProgressUpdater.IsEnabledMessage;
                    }
                    settableFutureColorUtilsCompanion.ColorUtils((Object) null);
                    WorkProgressUpdater.this.FlutterError.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                    return;
                }
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
        });
        return settableFutureColorUtilsCompanion;
    }
}
