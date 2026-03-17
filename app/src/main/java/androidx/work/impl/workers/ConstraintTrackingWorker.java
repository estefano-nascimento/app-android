package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements WorkConstraintsCallback {
    private static final String WakelockPlusApiCompanion = Logger.ColorUtilsCompanion("ConstraintTrkngWrkr");
    final Object ColorUtils;
    ListenableWorker ColorUtilsCompanion;
    volatile boolean FlutterError;
    WorkerParameters IsEnabledMessage;
    SettableFuture<ListenableWorker.Result> IsEnabledMessageCompanion;

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void FlutterError(List<String> list) {
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.IsEnabledMessage = workerParameters;
        this.ColorUtils = new Object();
        this.FlutterError = false;
        this.IsEnabledMessageCompanion = SettableFuture.ColorUtilsCompanion();
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture<ListenableWorker.Result> startWork() {
        getBackgroundExecutor().execute(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.1
            @Override // java.lang.Runnable
            public void run() {
                final ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
                Object obj = constraintTrackingWorker.getInputData().IsEnabledMessageCompanion.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                String str = obj instanceof String ? (String) obj : null;
                if (TextUtils.isEmpty(str)) {
                    Logger.FlutterError();
                    constraintTrackingWorker.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.ColorUtilsCompanion());
                    return;
                }
                ListenableWorker listenableWorkerIsEnabledMessageCompanion = constraintTrackingWorker.getWorkerFactory().IsEnabledMessageCompanion(constraintTrackingWorker.getApplicationContext(), str, constraintTrackingWorker.IsEnabledMessage);
                constraintTrackingWorker.ColorUtilsCompanion = listenableWorkerIsEnabledMessageCompanion;
                if (listenableWorkerIsEnabledMessageCompanion == null) {
                    Logger.FlutterError();
                    constraintTrackingWorker.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.ColorUtilsCompanion());
                    return;
                }
                WorkSpec workSpec = WorkManagerImpl.FlutterError(constraintTrackingWorker.getApplicationContext()).WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(constraintTrackingWorker.getId().toString());
                if (workSpec != null) {
                    WorkConstraintsTracker workConstraintsTracker = new WorkConstraintsTracker(constraintTrackingWorker.getApplicationContext(), constraintTrackingWorker.getTaskExecutor(), constraintTrackingWorker);
                    workConstraintsTracker.ColorUtils(Collections.singletonList(workSpec));
                    if (workConstraintsTracker.IsEnabledMessageCompanion(constraintTrackingWorker.getId().toString())) {
                        Logger.FlutterError();
                        try {
                            final ListenableFuture<ListenableWorker.Result> listenableFutureStartWork = constraintTrackingWorker.ColorUtilsCompanion.startWork();
                            listenableFutureStartWork.addListener(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    synchronized (ConstraintTrackingWorker.this.ColorUtils) {
                                        if (!ConstraintTrackingWorker.this.FlutterError) {
                                            ConstraintTrackingWorker.this.IsEnabledMessageCompanion.FlutterError(listenableFutureStartWork);
                                        } else {
                                            ConstraintTrackingWorker.this.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.IsEnabledMessageCompanion());
                                        }
                                    }
                                }
                            }, constraintTrackingWorker.getBackgroundExecutor());
                            return;
                        } catch (Throwable unused) {
                            Logger.FlutterError();
                            synchronized (constraintTrackingWorker.ColorUtils) {
                                if (constraintTrackingWorker.FlutterError) {
                                    Logger.FlutterError();
                                    constraintTrackingWorker.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.IsEnabledMessageCompanion());
                                    return;
                                } else {
                                    constraintTrackingWorker.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.ColorUtilsCompanion());
                                    return;
                                }
                            }
                        }
                    }
                    Logger.FlutterError();
                    constraintTrackingWorker.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.IsEnabledMessageCompanion());
                    return;
                }
                constraintTrackingWorker.IsEnabledMessageCompanion.ColorUtils(ListenableWorker.Result.ColorUtilsCompanion());
            }
        });
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.ColorUtilsCompanion;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.ColorUtilsCompanion.stop();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.ColorUtilsCompanion;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public TaskExecutor getTaskExecutor() {
        return WorkManagerImpl.FlutterError(getApplicationContext()).ToggleMessageCompanion;
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void ColorUtilsCompanion(List<String> list) {
        Logger.FlutterError();
        synchronized (this.ColorUtils) {
            this.FlutterError = true;
        }
    }
}
