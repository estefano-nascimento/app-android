package androidx.work.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.arch.core.util.Function;
import androidx.work.Configuration;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Logger;
import androidx.work.OneTimeWorkRequest;
import androidx.work.Operation;
import androidx.work.PeriodicWorkRequest;
import androidx.work.R;
import androidx.work.WorkContinuation;
import androidx.work.WorkInfo;
import androidx.work.WorkManager;
import androidx.work.WorkRequest;
import androidx.work.impl.background.greedy.GreedyScheduler;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.CancelWorkRunnable;
import androidx.work.impl.utils.ForceStopRunnable;
import androidx.work.impl.utils.PreferenceUtils;
import androidx.work.impl.utils.StatusRunnable;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import androidx.work.impl.utils.taskexecutor.WorkManagerTaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WorkManagerImpl extends WorkManager {
    public Context ColorUtils;
    public Processor ColorUtilsCompanion;
    public List<Scheduler> FlutterError;
    public Configuration IsEnabledMessage;
    public PreferenceUtils IsEnabledMessageCompanion;
    public TaskExecutor ToggleMessageCompanion;
    public WorkDatabase WakelockPlusApi;
    private BroadcastReceiver.PendingResult WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final String Messages_gKt = Logger.ColorUtilsCompanion("WorkManagerImpl");
    private static WorkManagerImpl WakelockPlusApiCompanion = null;
    private static WorkManagerImpl ToggleMessage = null;
    private static final Object ArtificialStackFrames = new Object();

    @Deprecated
    private static WorkManagerImpl IsEnabledMessage() {
        synchronized (ArtificialStackFrames) {
            WorkManagerImpl workManagerImpl = WakelockPlusApiCompanion;
            if (workManagerImpl != null) {
                return workManagerImpl;
            }
            return ToggleMessage;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static WorkManagerImpl FlutterError(Context context) {
        WorkManagerImpl workManagerImplIsEnabledMessage;
        synchronized (ArtificialStackFrames) {
            workManagerImplIsEnabledMessage = IsEnabledMessage();
            if (workManagerImplIsEnabledMessage == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext instanceof Configuration.Provider) {
                    IsEnabledMessageCompanion(applicationContext, ((Configuration.Provider) applicationContext).ColorUtilsCompanion());
                    workManagerImplIsEnabledMessage = FlutterError(applicationContext);
                } else {
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            }
        }
        return workManagerImplIsEnabledMessage;
    }

    public static void IsEnabledMessageCompanion(Context context, Configuration configuration) {
        synchronized (ArtificialStackFrames) {
            WorkManagerImpl workManagerImpl = WakelockPlusApiCompanion;
            if (workManagerImpl != null && ToggleMessage != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
            if (workManagerImpl == null) {
                Context applicationContext = context.getApplicationContext();
                if (ToggleMessage == null) {
                    ToggleMessage = new WorkManagerImpl(applicationContext, configuration, new WorkManagerTaskExecutor(configuration.ToggleMessage));
                }
                WakelockPlusApiCompanion = ToggleMessage;
            }
        }
    }

    private WorkManagerImpl(Context context, Configuration configuration, TaskExecutor taskExecutor) {
        this(context, configuration, taskExecutor, context.getResources().getBoolean(R.bool.ColorUtils));
    }

    private WorkManagerImpl(Context context, Configuration configuration, TaskExecutor taskExecutor, boolean z) {
        this(context, configuration, taskExecutor, WorkDatabase.IsEnabledMessageCompanion(context.getApplicationContext(), taskExecutor.ColorUtilsCompanion(), z));
    }

    private WorkManagerImpl(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        Logger.IsEnabledMessageCompanion(new Logger.LogcatLogger(configuration.ColorUtilsCompanion));
        List<Scheduler> listAsList = Arrays.asList(Schedulers.IsEnabledMessageCompanion(applicationContext, this), new GreedyScheduler(applicationContext, configuration, taskExecutor, this));
        Processor processor = new Processor(context, configuration, taskExecutor, workDatabase, listAsList);
        Context applicationContext2 = context.getApplicationContext();
        this.ColorUtils = applicationContext2;
        this.IsEnabledMessage = configuration;
        this.ToggleMessageCompanion = taskExecutor;
        this.WakelockPlusApi = workDatabase;
        this.FlutterError = listAsList;
        this.ColorUtilsCompanion = processor;
        this.IsEnabledMessageCompanion = new PreferenceUtils(workDatabase);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = false;
        if (Build.VERSION.SDK_INT >= 24 && applicationContext2.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(new ForceStopRunnable(applicationContext2, this));
    }

    @Override // androidx.work.WorkManager
    public final Operation FlutterError(List<? extends WorkRequest> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new WorkContinuationImpl(this, list).FlutterError();
    }

    @Override // androidx.work.WorkManager
    public final WorkContinuation ColorUtils(List<OneTimeWorkRequest> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new WorkContinuationImpl(this, list);
    }

    @Override // androidx.work.WorkManager
    public final Operation IsEnabledMessageCompanion(String str) {
        CancelWorkRunnable cancelWorkRunnableColorUtils = CancelWorkRunnable.ColorUtils(str, this, true);
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(cancelWorkRunnableColorUtils);
        return cancelWorkRunnableColorUtils.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkManagerImpl$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ PreferenceUtils FlutterError;
        final /* synthetic */ SettableFuture IsEnabledMessageCompanion;

        @Override // java.lang.Runnable
        public void run() {
            try {
                SettableFuture settableFuture = this.IsEnabledMessageCompanion;
                Long longValue = this.FlutterError.ColorUtils.Messages_gKt().getLongValue("last_cancel_all_time_ms");
                settableFuture.ColorUtils(Long.valueOf(longValue != null ? longValue.longValue() : 0L));
            } catch (Throwable th) {
                this.IsEnabledMessageCompanion.IsEnabledMessage(th);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkManagerImpl$2 */
    class AnonymousClass2 implements Function<List<WorkSpec.WorkInfoPojo>, WorkInfo> {
        @Override // androidx.arch.core.util.Function
        public /* synthetic */ WorkInfo FlutterError(List<WorkSpec.WorkInfoPojo> list) {
            List<WorkSpec.WorkInfoPojo> list2 = list;
            if (list2 == null || list2.size() <= 0) {
                return null;
            }
            return list2.get(0).toWorkInfo();
        }
    }

    @Override // androidx.work.WorkManager
    public final ListenableFuture<List<WorkInfo>> FlutterError(String str) {
        StatusRunnable<List<WorkInfo>> statusRunnableColorUtils = StatusRunnable.ColorUtils(this, str);
        this.ToggleMessageCompanion.ColorUtilsCompanion().execute(statusRunnableColorUtils);
        return statusRunnableColorUtils.ColorUtils;
    }

    public final void IsEnabledMessageCompanion() {
        synchronized (ArtificialStackFrames) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
            BroadcastReceiver.PendingResult pendingResult = this.WakelockPlusApiCodec;
            if (pendingResult != null) {
                pendingResult.finish();
                this.WakelockPlusApiCodec = null;
            }
        }
    }

    public final void IsEnabledMessageCompanion(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (ArtificialStackFrames) {
            this.WakelockPlusApiCodec = pendingResult;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                pendingResult.finish();
                this.WakelockPlusApiCodec = null;
            }
        }
    }

    @Override // androidx.work.WorkManager
    public final Operation ColorUtils(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, PeriodicWorkRequest periodicWorkRequest) {
        ExistingWorkPolicy existingWorkPolicy;
        if (existingPeriodicWorkPolicy == ExistingPeriodicWorkPolicy.KEEP) {
            existingWorkPolicy = ExistingWorkPolicy.KEEP;
        } else {
            existingWorkPolicy = ExistingWorkPolicy.REPLACE;
        }
        return new WorkContinuationImpl(this, str, existingWorkPolicy, Collections.singletonList(periodicWorkRequest)).FlutterError();
    }

    public final void ColorUtilsCompanion() {
        SystemJobScheduler.ColorUtilsCompanion(this.ColorUtils);
        this.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().resetScheduledState();
        Schedulers.IsEnabledMessage(this.IsEnabledMessage, this.WakelockPlusApi, this.FlutterError);
    }
}
