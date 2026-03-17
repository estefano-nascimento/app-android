package androidx.work.impl;

import android.content.Context;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Configuration;
import androidx.work.Data;
import androidx.work.InputMerger;
import androidx.work.InputMergerFactory;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import androidx.work.impl.utils.PackageManagerHelper;
import androidx.work.impl.utils.WorkForegroundRunnable;
import androidx.work.impl.utils.WorkForegroundUpdater;
import androidx.work.impl.utils.WorkProgressUpdater;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public class WorkerWrapper implements Runnable {
    static final String IsEnabledMessage = Logger.ColorUtilsCompanion("WorkerWrapper");
    private WorkerParameters.RuntimeExtras ArtificialStackFrames;
    volatile boolean ColorUtils;
    Context ColorUtilsCompanion;
    private String CoroutineDebuggingKt;
    private WorkSpecDao ICustomTabsCallback;
    private String ICustomTabsCallbackDefault;
    private Configuration Messages_gKt;
    WorkSpec ToggleMessage;
    TaskExecutor ToggleMessageCompanion;
    ListenableWorker WakelockPlusApi;
    private List<String> WakelockPlusApiCodec;
    private DependencyDao WakelockPlusApiCompanionExternalSyntheticLambda0;
    private ForegroundProcessor WakelockPlusApiCompanionExternalSyntheticLambda1;
    private List<Scheduler> WakelockPlusApiCompanioncodec2;
    private WorkDatabase _BOUNDARY;
    private WorkTagDao _CREATION;
    ListenableWorker.Result WakelockPlusApiCompanion = ListenableWorker.Result.ColorUtilsCompanion();
    SettableFuture<Boolean> IsEnabledMessageCompanion = SettableFuture.ColorUtilsCompanion();
    ListenableFuture<ListenableWorker.Result> FlutterError = null;

    WorkerWrapper(Builder builder) {
        this.ColorUtilsCompanion = builder.FlutterError;
        this.ToggleMessageCompanion = builder.ToggleMessage;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = builder.IsEnabledMessageCompanion;
        this.ICustomTabsCallbackDefault = builder.ToggleMessageCompanion;
        this.WakelockPlusApiCompanioncodec2 = builder.IsEnabledMessage;
        this.ArtificialStackFrames = builder.ColorUtilsCompanion;
        this.WakelockPlusApi = builder.WakelockPlusApiCompanion;
        this.Messages_gKt = builder.ColorUtils;
        WorkDatabase workDatabase = builder.WakelockPlusApi;
        this._BOUNDARY = workDatabase;
        this.ICustomTabsCallback = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = this._BOUNDARY.WakelockPlusApi();
        this._CREATION = this._BOUNDARY.WakelockPlusApiCompanioncodec2();
    }

    @Override // java.lang.Runnable
    public void run() {
        Data dataIsEnabledMessageCompanion;
        List<String> tagsForWorkSpecId = this._CREATION.getTagsForWorkSpecId(this.ICustomTabsCallbackDefault);
        this.WakelockPlusApiCodec = tagsForWorkSpecId;
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.ICustomTabsCallbackDefault);
        sb.append(", tags={ ");
        boolean z = true;
        for (String str : tagsForWorkSpecId) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        this.CoroutineDebuggingKt = sb.toString();
        if (FlutterError()) {
            return;
        }
        WorkDatabase workDatabase = this._BOUNDARY;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            WorkSpec workSpec = this.ICustomTabsCallback.getWorkSpec(this.ICustomTabsCallbackDefault);
            this.ToggleMessage = workSpec;
            if (workSpec == null) {
                Logger.FlutterError();
                IsEnabledMessageCompanion(false);
                this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                return;
            }
            if (workSpec.state != WorkInfo.State.ENQUEUED) {
                ColorUtilsCompanion();
                this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                Logger.FlutterError();
                String str2 = this.ToggleMessage.workerClassName;
                return;
            }
            if (this.ToggleMessage.isPeriodic() || this.ToggleMessage.isBackedOff()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.ToggleMessage.periodStartTime != 0 && jCurrentTimeMillis < this.ToggleMessage.calculateNextRunTime()) {
                    Logger.FlutterError();
                    String str3 = this.ToggleMessage.workerClassName;
                    IsEnabledMessageCompanion(true);
                    this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                    return;
                }
            }
            this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            this._BOUNDARY.IsEnabledMessageCompanion();
            if (this.ToggleMessage.isPeriodic()) {
                dataIsEnabledMessageCompanion = this.ToggleMessage.input;
            } else {
                InputMergerFactory inputMergerFactory = this.Messages_gKt.IsEnabledMessage;
                InputMerger inputMergerColorUtilsCompanion = InputMerger.ColorUtilsCompanion(this.ToggleMessage.inputMergerClassName);
                if (inputMergerColorUtilsCompanion == null) {
                    Logger.FlutterError();
                    String str4 = this.ToggleMessage.inputMergerClassName;
                    ToggleMessageCompanion();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.ToggleMessage.input);
                    arrayList.addAll(this.ICustomTabsCallback.getInputsFromPrerequisites(this.ICustomTabsCallbackDefault));
                    dataIsEnabledMessageCompanion = inputMergerColorUtilsCompanion.IsEnabledMessageCompanion(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.ICustomTabsCallbackDefault), dataIsEnabledMessageCompanion, this.WakelockPlusApiCodec, this.ArtificialStackFrames, this.ToggleMessage.runAttemptCount, this.Messages_gKt.ColorUtils, this.ToggleMessageCompanion, this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1, new WorkProgressUpdater(this._BOUNDARY, this.ToggleMessageCompanion), new WorkForegroundUpdater(this._BOUNDARY, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ToggleMessageCompanion));
            if (this.WakelockPlusApi == null) {
                this.WakelockPlusApi = this.Messages_gKt.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ToggleMessage.workerClassName, workerParameters);
            }
            ListenableWorker listenableWorker = this.WakelockPlusApi;
            if (listenableWorker == null) {
                Logger.FlutterError();
                String str5 = this.ToggleMessage.workerClassName;
                ToggleMessageCompanion();
                return;
            }
            if (listenableWorker.isUsed()) {
                Logger.FlutterError();
                String str6 = this.ToggleMessage.workerClassName;
                ToggleMessageCompanion();
                return;
            }
            this.WakelockPlusApi.setUsed();
            if (!WakelockPlusApiCompanion()) {
                ColorUtilsCompanion();
                return;
            }
            if (FlutterError()) {
                return;
            }
            final SettableFuture settableFutureColorUtilsCompanion = SettableFuture.ColorUtilsCompanion();
            WorkForegroundRunnable workForegroundRunnable = new WorkForegroundRunnable(this.ColorUtilsCompanion, this.ToggleMessage, this.WakelockPlusApi, workerParameters.ColorUtilsCompanion, this.ToggleMessageCompanion);
            this.ToggleMessageCompanion.IsEnabledMessageCompanion().execute(workForegroundRunnable);
            final SettableFuture<Void> settableFuture = workForegroundRunnable.IsEnabledMessage;
            settableFuture.addListener(new Runnable() { // from class: androidx.work.impl.WorkerWrapper.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        settableFuture.get();
                        Logger.FlutterError();
                        String str7 = WorkerWrapper.IsEnabledMessage;
                        String str8 = WorkerWrapper.this.ToggleMessage.workerClassName;
                        WorkerWrapper workerWrapper = WorkerWrapper.this;
                        workerWrapper.FlutterError = workerWrapper.WakelockPlusApi.startWork();
                        settableFutureColorUtilsCompanion.FlutterError(WorkerWrapper.this.FlutterError);
                    } catch (Throwable th) {
                        settableFutureColorUtilsCompanion.IsEnabledMessage(th);
                    }
                }
            }, this.ToggleMessageCompanion.IsEnabledMessageCompanion());
            final String str7 = this.CoroutineDebuggingKt;
            settableFutureColorUtilsCompanion.addListener(new Runnable() { // from class: androidx.work.impl.WorkerWrapper.2
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v0 */
                /* JADX WARN: Type inference failed for: r0v1 */
                /* JADX WARN: Type inference failed for: r0v10 */
                /* JADX WARN: Type inference failed for: r0v11 */
                /* JADX WARN: Type inference failed for: r0v12 */
                /* JADX WARN: Type inference failed for: r0v2 */
                /* JADX WARN: Type inference failed for: r0v3 */
                /* JADX WARN: Type inference failed for: r0v4 */
                /* JADX WARN: Type inference failed for: r0v7 */
                /* JADX WARN: Type inference failed for: r0v9 */
                @Override // java.lang.Runnable
                public void run() {
                    ?? r0 = 0;
                    r0 = 0;
                    r0 = 0;
                    r0 = 0;
                    try {
                        try {
                            ListenableWorker.Result result = (ListenableWorker.Result) settableFutureColorUtilsCompanion.get();
                            if (result == null) {
                                Logger.FlutterError();
                                String str8 = WorkerWrapper.IsEnabledMessage;
                                r0 = WorkerWrapper.this.ToggleMessage.workerClassName;
                            } else {
                                Logger.FlutterError();
                                String str9 = WorkerWrapper.IsEnabledMessage;
                                String str10 = WorkerWrapper.this.ToggleMessage.workerClassName;
                                WorkerWrapper.this.WakelockPlusApiCompanion = result;
                            }
                        } catch (InterruptedException e) {
                            e = e;
                            Logger.FlutterError();
                            String str11 = WorkerWrapper.IsEnabledMessage;
                            new Throwable[1][r0] = e;
                        } catch (CancellationException e2) {
                            Logger.FlutterError();
                            String str12 = WorkerWrapper.IsEnabledMessage;
                            new Throwable[1][r0] = e2;
                        } catch (ExecutionException e3) {
                            e = e3;
                            Logger.FlutterError();
                            String str112 = WorkerWrapper.IsEnabledMessage;
                            new Throwable[1][r0] = e;
                        }
                    } finally {
                        WorkerWrapper.this.IsEnabledMessageCompanion();
                    }
                }
            }, this.ToggleMessageCompanion.ColorUtilsCompanion());
        } finally {
            this._BOUNDARY.IsEnabledMessageCompanion();
        }
    }

    final void IsEnabledMessageCompanion() {
        if (!FlutterError()) {
            WorkDatabase workDatabase = this._BOUNDARY;
            workDatabase.ColorUtilsCompanion();
            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
            supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
            try {
                WorkInfo.State state = this.ICustomTabsCallback.getState(this.ICustomTabsCallbackDefault);
                this._BOUNDARY.WakelockPlusApiCompanionExternalSyntheticLambda0().delete(this.ICustomTabsCallbackDefault);
                if (state == null) {
                    IsEnabledMessageCompanion(false);
                } else if (state == WorkInfo.State.RUNNING) {
                    ListenableWorker.Result result = this.WakelockPlusApiCompanion;
                    if (result instanceof ListenableWorker.Result.Success) {
                        Logger.FlutterError();
                        if (this.ToggleMessage.isPeriodic()) {
                            ColorUtils();
                        } else {
                            WorkDatabase workDatabase2 = this._BOUNDARY;
                            workDatabase2.ColorUtilsCompanion();
                            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion2 = workDatabase2.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                            workDatabase2.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion2);
                            supportSQLiteDatabaseIsEnabledMessageCompanion2.ColorUtils();
                            try {
                                this.ICustomTabsCallback.setState(WorkInfo.State.SUCCEEDED, this.ICustomTabsCallbackDefault);
                                this.ICustomTabsCallback.setOutput(this.ICustomTabsCallbackDefault, ((ListenableWorker.Result.Success) this.WakelockPlusApiCompanion).ColorUtils);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                for (String str : this.WakelockPlusApiCompanionExternalSyntheticLambda0.getDependentWorkIds(this.ICustomTabsCallbackDefault)) {
                                    if (this.ICustomTabsCallback.getState(str) == WorkInfo.State.BLOCKED && this.WakelockPlusApiCompanionExternalSyntheticLambda0.hasCompletedAllPrerequisites(str)) {
                                        Logger.FlutterError();
                                        this.ICustomTabsCallback.setState(WorkInfo.State.ENQUEUED, str);
                                        this.ICustomTabsCallback.setPeriodStartTime(str, jCurrentTimeMillis);
                                    }
                                }
                                this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                                this._BOUNDARY.IsEnabledMessageCompanion();
                                IsEnabledMessageCompanion(false);
                            } catch (Throwable th) {
                                this._BOUNDARY.IsEnabledMessageCompanion();
                                IsEnabledMessageCompanion(false);
                                throw th;
                            }
                        }
                    } else if (result instanceof ListenableWorker.Result.Retry) {
                        Logger.FlutterError();
                        IsEnabledMessage();
                    } else {
                        Logger.FlutterError();
                        if (this.ToggleMessage.isPeriodic()) {
                            ColorUtils();
                        } else {
                            ToggleMessageCompanion();
                        }
                    }
                } else if (state != WorkInfo.State.SUCCEEDED && state != WorkInfo.State.FAILED && state != WorkInfo.State.CANCELLED) {
                    IsEnabledMessage();
                }
                this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            } finally {
                this._BOUNDARY.IsEnabledMessageCompanion();
            }
        }
        List<Scheduler> list = this.WakelockPlusApiCompanioncodec2;
        if (list != null) {
            Iterator<Scheduler> it = list.iterator();
            while (it.hasNext()) {
                it.next().IsEnabledMessageCompanion(this.ICustomTabsCallbackDefault);
            }
            Schedulers.IsEnabledMessage(this.Messages_gKt, this._BOUNDARY, this.WakelockPlusApiCompanioncodec2);
        }
    }

    private void ColorUtilsCompanion() {
        if (this.ICustomTabsCallback.getState(this.ICustomTabsCallbackDefault) == WorkInfo.State.RUNNING) {
            Logger.FlutterError();
            IsEnabledMessageCompanion(true);
        } else {
            Logger.FlutterError();
            IsEnabledMessageCompanion(false);
        }
    }

    final boolean FlutterError() {
        if (!this.ColorUtils) {
            return false;
        }
        Logger.FlutterError();
        WorkInfo.State state = this.ICustomTabsCallback.getState(this.ICustomTabsCallbackDefault);
        if (state == null) {
            IsEnabledMessageCompanion(false);
        } else {
            IsEnabledMessageCompanion(!(state == WorkInfo.State.SUCCEEDED || state == WorkInfo.State.FAILED || state == WorkInfo.State.CANCELLED));
        }
        return true;
    }

    private void FlutterError(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.ICustomTabsCallback.getState(str2) != WorkInfo.State.CANCELLED) {
                this.ICustomTabsCallback.setState(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.WakelockPlusApiCompanionExternalSyntheticLambda0.getDependentWorkIds(str2));
        }
    }

    public static class Builder {
        Configuration ColorUtils;
        WorkerParameters.RuntimeExtras ColorUtilsCompanion = new WorkerParameters.RuntimeExtras();
        Context FlutterError;
        List<Scheduler> IsEnabledMessage;
        ForegroundProcessor IsEnabledMessageCompanion;
        TaskExecutor ToggleMessage;
        String ToggleMessageCompanion;
        WorkDatabase WakelockPlusApi;
        ListenableWorker WakelockPlusApiCompanion;

        public Builder(Context context, Configuration configuration, TaskExecutor taskExecutor, ForegroundProcessor foregroundProcessor, WorkDatabase workDatabase, String str) {
            this.FlutterError = context.getApplicationContext();
            this.ToggleMessage = taskExecutor;
            this.IsEnabledMessageCompanion = foregroundProcessor;
            this.ColorUtils = configuration;
            this.WakelockPlusApi = workDatabase;
            this.ToggleMessageCompanion = str;
        }
    }

    private void IsEnabledMessage() {
        WorkDatabase workDatabase = this._BOUNDARY;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.ICustomTabsCallback.setState(WorkInfo.State.ENQUEUED, this.ICustomTabsCallbackDefault);
            this.ICustomTabsCallback.setPeriodStartTime(this.ICustomTabsCallbackDefault, System.currentTimeMillis());
            this.ICustomTabsCallback.markWorkSpecScheduled(this.ICustomTabsCallbackDefault, -1L);
            this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this._BOUNDARY.IsEnabledMessageCompanion();
            IsEnabledMessageCompanion(true);
        }
    }

    private void ColorUtils() {
        WorkDatabase workDatabase = this._BOUNDARY;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            this.ICustomTabsCallback.setPeriodStartTime(this.ICustomTabsCallbackDefault, System.currentTimeMillis());
            this.ICustomTabsCallback.setState(WorkInfo.State.ENQUEUED, this.ICustomTabsCallbackDefault);
            this.ICustomTabsCallback.resetWorkSpecRunAttemptCount(this.ICustomTabsCallbackDefault);
            this.ICustomTabsCallback.markWorkSpecScheduled(this.ICustomTabsCallbackDefault, -1L);
            this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this._BOUNDARY.IsEnabledMessageCompanion();
            IsEnabledMessageCompanion(false);
        }
    }

    private void IsEnabledMessageCompanion(boolean z) {
        ListenableWorker listenableWorker;
        WorkDatabase workDatabase = this._BOUNDARY;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            if (!this._BOUNDARY.WakelockPlusApiCompanionExternalSyntheticLambda1().hasUnfinishedWork()) {
                PackageManagerHelper.IsEnabledMessage(this.ColorUtilsCompanion, RescheduleReceiver.class, false);
            }
            if (z) {
                this.ICustomTabsCallback.setState(WorkInfo.State.ENQUEUED, this.ICustomTabsCallbackDefault);
                this.ICustomTabsCallback.markWorkSpecScheduled(this.ICustomTabsCallbackDefault, -1L);
            }
            if (this.ToggleMessage != null && (listenableWorker = this.WakelockPlusApi) != null && listenableWorker.isRunInForeground()) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(this.ICustomTabsCallbackDefault);
            }
            this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            this._BOUNDARY.IsEnabledMessageCompanion();
            this.IsEnabledMessageCompanion.ColorUtils(Boolean.valueOf(z));
        } catch (Throwable th) {
            this._BOUNDARY.IsEnabledMessageCompanion();
            throw th;
        }
    }

    private boolean WakelockPlusApiCompanion() {
        WorkDatabase workDatabase = this._BOUNDARY;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            boolean z = false;
            if (this.ICustomTabsCallback.getState(this.ICustomTabsCallbackDefault) == WorkInfo.State.ENQUEUED) {
                this.ICustomTabsCallback.setState(WorkInfo.State.RUNNING, this.ICustomTabsCallbackDefault);
                this.ICustomTabsCallback.incrementWorkSpecRunAttemptCount(this.ICustomTabsCallbackDefault);
                z = true;
            }
            this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return z;
        } finally {
            this._BOUNDARY.IsEnabledMessageCompanion();
        }
    }

    private void ToggleMessageCompanion() {
        WorkDatabase workDatabase = this._BOUNDARY;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            FlutterError(this.ICustomTabsCallbackDefault);
            this.ICustomTabsCallback.setOutput(this.ICustomTabsCallbackDefault, ((ListenableWorker.Result.Failure) this.WakelockPlusApiCompanion).ColorUtils);
            this._BOUNDARY.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            this._BOUNDARY.IsEnabledMessageCompanion();
            IsEnabledMessageCompanion(false);
        }
    }
}
