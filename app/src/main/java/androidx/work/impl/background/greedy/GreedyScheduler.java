package androidx.work.impl.background.greedy;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.ProcessUtils;
import androidx.work.impl.utils.StartWorkRunnable;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class GreedyScheduler implements Scheduler, WorkConstraintsCallback, ExecutionListener {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("GreedyScheduler");
    Boolean ColorUtils;
    private DelayedWorkTracker ColorUtilsCompanion;
    private final Context FlutterError;
    private final WorkManagerImpl Messages_gKt;
    private final WorkConstraintsTracker ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private final Set<WorkSpec> IsEnabledMessageCompanion = new HashSet();
    private final Object WakelockPlusApiCompanion = new Object();

    @Override // androidx.work.impl.Scheduler
    public final boolean FlutterError() {
        return false;
    }

    public GreedyScheduler(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkManagerImpl workManagerImpl) {
        this.FlutterError = context;
        this.Messages_gKt = workManagerImpl;
        this.ToggleMessageCompanion = new WorkConstraintsTracker(context, taskExecutor, this);
        this.ColorUtilsCompanion = new DelayedWorkTracker(this, configuration.WakelockPlusApi);
    }

    @Override // androidx.work.impl.Scheduler
    public final void IsEnabledMessage(WorkSpec... workSpecArr) {
        if (this.ColorUtils == null) {
            this.ColorUtils = Boolean.valueOf(ProcessUtils.IsEnabledMessage(this.FlutterError, this.Messages_gKt.IsEnabledMessage));
        }
        if (!this.ColorUtils.booleanValue()) {
            Logger.FlutterError();
            return;
        }
        IsEnabledMessage();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (WorkSpec workSpec : workSpecArr) {
            long jCalculateNextRunTime = workSpec.calculateNextRunTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (workSpec.state == WorkInfo.State.ENQUEUED) {
                if (jCurrentTimeMillis < jCalculateNextRunTime) {
                    DelayedWorkTracker delayedWorkTracker = this.ColorUtilsCompanion;
                    if (delayedWorkTracker != null) {
                        delayedWorkTracker.ColorUtils(workSpec);
                    }
                } else if (!workSpec.hasConstraints()) {
                    Logger.FlutterError();
                    String str = workSpec.id;
                    WorkManagerImpl workManagerImpl = this.Messages_gKt;
                    workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StartWorkRunnable(workManagerImpl, workSpec.id, null));
                } else if (workSpec.constraints.WakelockPlusApi) {
                    Logger.FlutterError();
                } else if (Build.VERSION.SDK_INT >= 24 && workSpec.constraints.ColorUtilsCompanion.IsEnabledMessageCompanion.size() > 0) {
                    Logger.FlutterError();
                } else {
                    hashSet.add(workSpec);
                    hashSet2.add(workSpec.id);
                }
            }
        }
        synchronized (this.WakelockPlusApiCompanion) {
            if (!hashSet.isEmpty()) {
                Logger.FlutterError();
                TextUtils.join(",", hashSet2);
                this.IsEnabledMessageCompanion.addAll(hashSet);
                this.ToggleMessageCompanion.ColorUtils(this.IsEnabledMessageCompanion);
            }
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final void IsEnabledMessageCompanion(String str) {
        Runnable runnableRemove;
        if (this.ColorUtils == null) {
            this.ColorUtils = Boolean.valueOf(ProcessUtils.IsEnabledMessage(this.FlutterError, this.Messages_gKt.IsEnabledMessage));
        }
        if (!this.ColorUtils.booleanValue()) {
            Logger.FlutterError();
            return;
        }
        IsEnabledMessage();
        Logger.FlutterError();
        DelayedWorkTracker delayedWorkTracker = this.ColorUtilsCompanion;
        if (delayedWorkTracker != null && (runnableRemove = delayedWorkTracker.IsEnabledMessageCompanion.remove(str)) != null) {
            delayedWorkTracker.IsEnabledMessage.ColorUtils(runnableRemove);
        }
        WorkManagerImpl workManagerImpl = this.Messages_gKt;
        workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StopWorkRunnable(workManagerImpl, str, false));
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void FlutterError(List<String> list) {
        for (String str : list) {
            Logger.FlutterError();
            WorkManagerImpl workManagerImpl = this.Messages_gKt;
            workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StartWorkRunnable(workManagerImpl, str, null));
        }
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void ColorUtilsCompanion(List<String> list) {
        for (String str : list) {
            Logger.FlutterError();
            WorkManagerImpl workManagerImpl = this.Messages_gKt;
            workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StopWorkRunnable(workManagerImpl, str, false));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        androidx.work.Logger.FlutterError();
        r3.IsEnabledMessageCompanion.remove(r1);
        r3.ToggleMessageCompanion.ColorUtils(r3.IsEnabledMessageCompanion);
     */
    @Override // androidx.work.impl.ExecutionListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            java.lang.Object r5 = r3.WakelockPlusApiCompanion
            monitor-enter(r5)
            java.util.Set<androidx.work.impl.model.WorkSpec> r0 = r3.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2e
        L9:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L2c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L2e
            androidx.work.impl.model.WorkSpec r1 = (androidx.work.impl.model.WorkSpec) r1     // Catch: java.lang.Throwable -> L2e
            java.lang.String r2 = r1.id     // Catch: java.lang.Throwable -> L2e
            boolean r2 = r2.equals(r4)     // Catch: java.lang.Throwable -> L2e
            if (r2 == 0) goto L9
            androidx.work.Logger.FlutterError()     // Catch: java.lang.Throwable -> L2e
            java.util.Set<androidx.work.impl.model.WorkSpec> r4 = r3.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L2e
            r4.remove(r1)     // Catch: java.lang.Throwable -> L2e
            androidx.work.impl.constraints.WorkConstraintsTracker r4 = r3.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L2e
            java.util.Set<androidx.work.impl.model.WorkSpec> r0 = r3.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L2e
            r4.ColorUtils(r0)     // Catch: java.lang.Throwable -> L2e
        L2c:
            monitor-exit(r5)
            return
        L2e:
            r4 = move-exception
            monitor-exit(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.background.greedy.GreedyScheduler.FlutterError(java.lang.String, boolean):void");
    }

    private void IsEnabledMessage() {
        if (this.WakelockPlusApi) {
            return;
        }
        Processor processor = this.Messages_gKt.ColorUtilsCompanion;
        synchronized (processor.IsEnabledMessage) {
            processor.FlutterError.add(this);
        }
        this.WakelockPlusApi = true;
    }
}
