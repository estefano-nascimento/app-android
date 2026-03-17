package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.SerialExecutor;
import androidx.work.impl.utils.StopWorkRunnable;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SystemAlarmDispatcher implements ExecutionListener {
    static final String FlutterError = Logger.ColorUtilsCompanion("SystemAlarmDispatcher");
    final WorkTimer ArtificialStackFrames;
    final Context ColorUtils;
    Intent ColorUtilsCompanion;
    CommandsCompletedListener IsEnabledMessage;
    final CommandHandler IsEnabledMessageCompanion;
    final WorkManagerImpl Messages_gKt;
    final TaskExecutor ToggleMessage;
    final List<Intent> ToggleMessageCompanion;
    final Handler WakelockPlusApi;
    final Processor WakelockPlusApiCompanion;

    interface CommandsCompletedListener {
        void IsEnabledMessage();
    }

    SystemAlarmDispatcher(Context context) {
        this(context, (byte) 0);
    }

    private SystemAlarmDispatcher(Context context, byte b) {
        Context applicationContext = context.getApplicationContext();
        this.ColorUtils = applicationContext;
        this.IsEnabledMessageCompanion = new CommandHandler(applicationContext);
        this.ArtificialStackFrames = new WorkTimer();
        WorkManagerImpl workManagerImplFlutterError = WorkManagerImpl.FlutterError(context);
        this.Messages_gKt = workManagerImplFlutterError;
        Processor processor = workManagerImplFlutterError.ColorUtilsCompanion;
        this.WakelockPlusApiCompanion = processor;
        this.ToggleMessage = workManagerImplFlutterError.ToggleMessageCompanion;
        synchronized (processor.IsEnabledMessage) {
            processor.FlutterError.add(this);
        }
        this.ToggleMessageCompanion = new ArrayList();
        this.ColorUtilsCompanion = null;
        this.WakelockPlusApi = new Handler(Looper.getMainLooper());
    }

    final void ColorUtilsCompanion() {
        Logger.FlutterError();
        Processor processor = this.WakelockPlusApiCompanion;
        synchronized (processor.IsEnabledMessage) {
            processor.FlutterError.remove(this);
        }
        WorkTimer workTimer = this.ArtificialStackFrames;
        if (!workTimer.ColorUtilsCompanion.isShutdown()) {
            workTimer.ColorUtilsCompanion.shutdownNow();
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void FlutterError(String str, boolean z) {
        this.WakelockPlusApi.post(new AddRunnable(this, CommandHandler.IsEnabledMessageCompanion(this.ColorUtils, str, z), 0));
    }

    public final boolean FlutterError(Intent intent, int i) {
        Logger.FlutterError();
        Integer.valueOf(i);
        if (this.WakelockPlusApi.getLooper().getThread() == Thread.currentThread()) {
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                Logger.FlutterError();
                return false;
            }
            if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && IsEnabledMessageCompanion("ACTION_CONSTRAINTS_CHANGED")) {
                return false;
            }
            intent.putExtra("KEY_START_ID", i);
            synchronized (this.ToggleMessageCompanion) {
                boolean zIsEmpty = this.ToggleMessageCompanion.isEmpty();
                this.ToggleMessageCompanion.add(intent);
                if (!(!zIsEmpty)) {
                    IsEnabledMessageCompanion();
                }
            }
            return true;
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    final void IsEnabledMessageCompanion() {
        if (this.WakelockPlusApi.getLooper().getThread() == Thread.currentThread()) {
            PowerManager.WakeLock wakeLockIsEnabledMessageCompanion = WakeLocks.IsEnabledMessageCompanion(this.ColorUtils, "ProcessCommand");
            try {
                wakeLockIsEnabledMessageCompanion.acquire();
                this.Messages_gKt.ToggleMessageCompanion.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.1
                    AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        SystemAlarmDispatcher systemAlarmDispatcher;
                        DequeueAndCheckForCompletion dequeueAndCheckForCompletion;
                        CommandHandler commandHandler;
                        Intent intent;
                        SystemAlarmDispatcher systemAlarmDispatcher2;
                        String action;
                        WorkInfo.State state;
                        synchronized (SystemAlarmDispatcher.this.ToggleMessageCompanion) {
                            SystemAlarmDispatcher systemAlarmDispatcher3 = SystemAlarmDispatcher.this;
                            systemAlarmDispatcher3.ColorUtilsCompanion = systemAlarmDispatcher3.ToggleMessageCompanion.get(0);
                        }
                        if (SystemAlarmDispatcher.this.ColorUtilsCompanion != null) {
                            String action2 = SystemAlarmDispatcher.this.ColorUtilsCompanion.getAction();
                            int intExtra = SystemAlarmDispatcher.this.ColorUtilsCompanion.getIntExtra("KEY_START_ID", 0);
                            Logger.FlutterError();
                            String str = SystemAlarmDispatcher.FlutterError;
                            Intent intent2 = SystemAlarmDispatcher.this.ColorUtilsCompanion;
                            Integer.valueOf(intExtra);
                            PowerManager.WakeLock wakeLockIsEnabledMessageCompanion2 = WakeLocks.IsEnabledMessageCompanion(SystemAlarmDispatcher.this.ColorUtils, String.format("%s (%s)", action2, Integer.valueOf(intExtra)));
                            try {
                                Logger.FlutterError();
                                String str2 = SystemAlarmDispatcher.FlutterError;
                                wakeLockIsEnabledMessageCompanion2.acquire();
                                commandHandler = SystemAlarmDispatcher.this.IsEnabledMessageCompanion;
                                intent = SystemAlarmDispatcher.this.ColorUtilsCompanion;
                                systemAlarmDispatcher2 = SystemAlarmDispatcher.this;
                                action = intent.getAction();
                            } catch (Throwable unused) {
                                Logger.FlutterError();
                                String str3 = SystemAlarmDispatcher.FlutterError;
                                Logger.FlutterError();
                                String str4 = SystemAlarmDispatcher.FlutterError;
                                wakeLockIsEnabledMessageCompanion2.release();
                                systemAlarmDispatcher = SystemAlarmDispatcher.this;
                                dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(systemAlarmDispatcher);
                            }
                            if (!"ACTION_CONSTRAINTS_CHANGED".equals(action)) {
                                if (!"ACTION_RESCHEDULE".equals(action)) {
                                    Bundle extras = intent.getExtras();
                                    String[] strArr = {"KEY_WORKSPEC_ID"};
                                    if (extras == null || extras.isEmpty()) {
                                        Logger.FlutterError();
                                        break;
                                    }
                                    for (int i = 0; i <= 0; i++) {
                                        if (extras.get(strArr[0]) == null) {
                                            Logger.FlutterError();
                                            break;
                                        }
                                    }
                                    if (!"ACTION_SCHEDULE_WORK".equals(action)) {
                                        if (!"ACTION_DELAY_MET".equals(action)) {
                                            if (!"ACTION_STOP_WORK".equals(action)) {
                                                if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                                                    Logger.FlutterError();
                                                } else {
                                                    Bundle extras2 = intent.getExtras();
                                                    String string = extras2.getString("KEY_WORKSPEC_ID");
                                                    boolean z = extras2.getBoolean("KEY_NEEDS_RESCHEDULE");
                                                    Logger.FlutterError();
                                                    Integer.valueOf(intExtra);
                                                    commandHandler.FlutterError(string, z);
                                                }
                                            } else {
                                                String string2 = intent.getExtras().getString("KEY_WORKSPEC_ID");
                                                Logger.FlutterError();
                                                WorkManagerImpl workManagerImpl = systemAlarmDispatcher2.Messages_gKt;
                                                workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StopWorkRunnable(workManagerImpl, string2, false));
                                                Alarms.IsEnabledMessage(commandHandler.ColorUtilsCompanion, systemAlarmDispatcher2.Messages_gKt, string2);
                                                systemAlarmDispatcher2.WakelockPlusApi.post(new AddRunnable(systemAlarmDispatcher2, CommandHandler.IsEnabledMessageCompanion(systemAlarmDispatcher2.ColorUtils, string2, false), 0));
                                            }
                                        } else {
                                            Bundle extras3 = intent.getExtras();
                                            synchronized (commandHandler.IsEnabledMessageCompanion) {
                                                String string3 = extras3.getString("KEY_WORKSPEC_ID");
                                                Logger.FlutterError();
                                                if (!commandHandler.ColorUtils.containsKey(string3)) {
                                                    DelayMetCommandHandler delayMetCommandHandler = new DelayMetCommandHandler(commandHandler.ColorUtilsCompanion, intExtra, string3, systemAlarmDispatcher2);
                                                    commandHandler.ColorUtils.put(string3, delayMetCommandHandler);
                                                    delayMetCommandHandler.FlutterError = WakeLocks.IsEnabledMessageCompanion(delayMetCommandHandler.IsEnabledMessageCompanion, String.format("%s (%s)", delayMetCommandHandler.WakelockPlusApiCompanion, Integer.valueOf(delayMetCommandHandler.ColorUtils)));
                                                    Logger.FlutterError();
                                                    PowerManager.WakeLock wakeLock = delayMetCommandHandler.FlutterError;
                                                    String str5 = delayMetCommandHandler.WakelockPlusApiCompanion;
                                                    delayMetCommandHandler.FlutterError.acquire();
                                                    WorkSpec workSpec = delayMetCommandHandler.ColorUtilsCompanion.Messages_gKt.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(delayMetCommandHandler.WakelockPlusApiCompanion);
                                                    if (workSpec == null) {
                                                        delayMetCommandHandler.IsEnabledMessage();
                                                    } else {
                                                        boolean zHasConstraints = workSpec.hasConstraints();
                                                        delayMetCommandHandler.IsEnabledMessage = zHasConstraints;
                                                        if (!zHasConstraints) {
                                                            Logger.FlutterError();
                                                            String str6 = delayMetCommandHandler.WakelockPlusApiCompanion;
                                                            delayMetCommandHandler.FlutterError(Collections.singletonList(delayMetCommandHandler.WakelockPlusApiCompanion));
                                                        } else {
                                                            delayMetCommandHandler.Messages_gKt.ColorUtils(Collections.singletonList(workSpec));
                                                        }
                                                    }
                                                } else {
                                                    Logger.FlutterError();
                                                }
                                            }
                                        }
                                    } else {
                                        String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
                                        Logger.FlutterError();
                                        WorkDatabase workDatabase = systemAlarmDispatcher2.Messages_gKt.WakelockPlusApi;
                                        workDatabase.ColorUtilsCompanion();
                                        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                                        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                                        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                                        try {
                                            try {
                                                WorkSpec workSpec2 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(string4);
                                                if (workSpec2 == null || (state = workSpec2.state) == WorkInfo.State.SUCCEEDED || state == WorkInfo.State.FAILED || state == WorkInfo.State.CANCELLED) {
                                                    Logger.FlutterError();
                                                } else {
                                                    long jCalculateNextRunTime = workSpec2.calculateNextRunTime();
                                                    if (!workSpec2.hasConstraints()) {
                                                        Logger.FlutterError();
                                                        Long.valueOf(jCalculateNextRunTime);
                                                        Alarms.FlutterError(commandHandler.ColorUtilsCompanion, systemAlarmDispatcher2.Messages_gKt, string4, jCalculateNextRunTime);
                                                    } else {
                                                        Logger.FlutterError();
                                                        Long.valueOf(jCalculateNextRunTime);
                                                        Alarms.FlutterError(commandHandler.ColorUtilsCompanion, systemAlarmDispatcher2.Messages_gKt, string4, jCalculateNextRunTime);
                                                        Intent intent3 = new Intent(commandHandler.ColorUtilsCompanion, (Class<?>) SystemAlarmService.class);
                                                        intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                                                        systemAlarmDispatcher2.WakelockPlusApi.post(new AddRunnable(systemAlarmDispatcher2, intent3, intExtra));
                                                    }
                                                    workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                                                }
                                            } catch (Throwable th) {
                                                Logger.FlutterError();
                                                String str7 = SystemAlarmDispatcher.FlutterError;
                                                wakeLockIsEnabledMessageCompanion2.release();
                                                SystemAlarmDispatcher systemAlarmDispatcher4 = SystemAlarmDispatcher.this;
                                                systemAlarmDispatcher4.WakelockPlusApi.post(new DequeueAndCheckForCompletion(systemAlarmDispatcher4));
                                                throw th;
                                            }
                                        } finally {
                                            workDatabase.IsEnabledMessageCompanion();
                                        }
                                    }
                                    systemAlarmDispatcher.WakelockPlusApi.post(dequeueAndCheckForCompletion);
                                }
                                Logger.FlutterError();
                                Integer.valueOf(intExtra);
                                systemAlarmDispatcher2.Messages_gKt.ColorUtilsCompanion();
                            } else {
                                Logger.FlutterError();
                                ConstraintsCommandHandler constraintsCommandHandler = new ConstraintsCommandHandler(commandHandler.ColorUtilsCompanion, intExtra, systemAlarmDispatcher2);
                                List<WorkSpec> scheduledWork = constraintsCommandHandler.FlutterError.Messages_gKt.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getScheduledWork();
                                ConstraintProxy.IsEnabledMessage(constraintsCommandHandler.IsEnabledMessageCompanion, scheduledWork);
                                constraintsCommandHandler.IsEnabledMessage.ColorUtils(scheduledWork);
                                ArrayList arrayList = new ArrayList(scheduledWork.size());
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                for (WorkSpec workSpec3 : scheduledWork) {
                                    String str8 = workSpec3.id;
                                    if (jCurrentTimeMillis >= workSpec3.calculateNextRunTime() && (!workSpec3.hasConstraints() || constraintsCommandHandler.IsEnabledMessage.IsEnabledMessageCompanion(str8))) {
                                        arrayList.add(workSpec3);
                                    }
                                }
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    String str9 = ((WorkSpec) it.next()).id;
                                    Intent intent4 = new Intent(constraintsCommandHandler.IsEnabledMessageCompanion, (Class<?>) SystemAlarmService.class);
                                    intent4.setAction("ACTION_DELAY_MET");
                                    intent4.putExtra("KEY_WORKSPEC_ID", str9);
                                    Logger.FlutterError();
                                    SystemAlarmDispatcher systemAlarmDispatcher5 = constraintsCommandHandler.FlutterError;
                                    systemAlarmDispatcher5.WakelockPlusApi.post(new AddRunnable(systemAlarmDispatcher5, intent4, constraintsCommandHandler.ColorUtilsCompanion));
                                }
                                constraintsCommandHandler.IsEnabledMessage.IsEnabledMessageCompanion();
                            }
                            Logger.FlutterError();
                            String str10 = SystemAlarmDispatcher.FlutterError;
                            wakeLockIsEnabledMessageCompanion2.release();
                            systemAlarmDispatcher = SystemAlarmDispatcher.this;
                            dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(systemAlarmDispatcher);
                            systemAlarmDispatcher.WakelockPlusApi.post(dequeueAndCheckForCompletion);
                        }
                    }
                });
                return;
            } finally {
                wakeLockIsEnabledMessageCompanion.release();
            }
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    /* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.SystemAlarmDispatcher$1 */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemAlarmDispatcher systemAlarmDispatcher;
            DequeueAndCheckForCompletion dequeueAndCheckForCompletion;
            CommandHandler commandHandler;
            Intent intent;
            SystemAlarmDispatcher systemAlarmDispatcher2;
            String action;
            WorkInfo.State state;
            synchronized (SystemAlarmDispatcher.this.ToggleMessageCompanion) {
                SystemAlarmDispatcher systemAlarmDispatcher3 = SystemAlarmDispatcher.this;
                systemAlarmDispatcher3.ColorUtilsCompanion = systemAlarmDispatcher3.ToggleMessageCompanion.get(0);
            }
            if (SystemAlarmDispatcher.this.ColorUtilsCompanion != null) {
                String action2 = SystemAlarmDispatcher.this.ColorUtilsCompanion.getAction();
                int intExtra = SystemAlarmDispatcher.this.ColorUtilsCompanion.getIntExtra("KEY_START_ID", 0);
                Logger.FlutterError();
                String str = SystemAlarmDispatcher.FlutterError;
                Intent intent2 = SystemAlarmDispatcher.this.ColorUtilsCompanion;
                Integer.valueOf(intExtra);
                PowerManager.WakeLock wakeLockIsEnabledMessageCompanion2 = WakeLocks.IsEnabledMessageCompanion(SystemAlarmDispatcher.this.ColorUtils, String.format("%s (%s)", action2, Integer.valueOf(intExtra)));
                try {
                    Logger.FlutterError();
                    String str2 = SystemAlarmDispatcher.FlutterError;
                    wakeLockIsEnabledMessageCompanion2.acquire();
                    commandHandler = SystemAlarmDispatcher.this.IsEnabledMessageCompanion;
                    intent = SystemAlarmDispatcher.this.ColorUtilsCompanion;
                    systemAlarmDispatcher2 = SystemAlarmDispatcher.this;
                    action = intent.getAction();
                } catch (Throwable unused) {
                    Logger.FlutterError();
                    String str3 = SystemAlarmDispatcher.FlutterError;
                    Logger.FlutterError();
                    String str4 = SystemAlarmDispatcher.FlutterError;
                    wakeLockIsEnabledMessageCompanion2.release();
                    systemAlarmDispatcher = SystemAlarmDispatcher.this;
                    dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(systemAlarmDispatcher);
                }
                if (!"ACTION_CONSTRAINTS_CHANGED".equals(action)) {
                    if (!"ACTION_RESCHEDULE".equals(action)) {
                        Bundle extras = intent.getExtras();
                        String[] strArr = {"KEY_WORKSPEC_ID"};
                        if (extras == null || extras.isEmpty()) {
                            Logger.FlutterError();
                            break;
                        }
                        for (int i = 0; i <= 0; i++) {
                            if (extras.get(strArr[0]) == null) {
                                Logger.FlutterError();
                                break;
                            }
                        }
                        if (!"ACTION_SCHEDULE_WORK".equals(action)) {
                            if (!"ACTION_DELAY_MET".equals(action)) {
                                if (!"ACTION_STOP_WORK".equals(action)) {
                                    if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                                        Logger.FlutterError();
                                    } else {
                                        Bundle extras2 = intent.getExtras();
                                        String string = extras2.getString("KEY_WORKSPEC_ID");
                                        boolean z = extras2.getBoolean("KEY_NEEDS_RESCHEDULE");
                                        Logger.FlutterError();
                                        Integer.valueOf(intExtra);
                                        commandHandler.FlutterError(string, z);
                                    }
                                } else {
                                    String string2 = intent.getExtras().getString("KEY_WORKSPEC_ID");
                                    Logger.FlutterError();
                                    WorkManagerImpl workManagerImpl = systemAlarmDispatcher2.Messages_gKt;
                                    workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StopWorkRunnable(workManagerImpl, string2, false));
                                    Alarms.IsEnabledMessage(commandHandler.ColorUtilsCompanion, systemAlarmDispatcher2.Messages_gKt, string2);
                                    systemAlarmDispatcher2.WakelockPlusApi.post(new AddRunnable(systemAlarmDispatcher2, CommandHandler.IsEnabledMessageCompanion(systemAlarmDispatcher2.ColorUtils, string2, false), 0));
                                }
                            } else {
                                Bundle extras3 = intent.getExtras();
                                synchronized (commandHandler.IsEnabledMessageCompanion) {
                                    String string3 = extras3.getString("KEY_WORKSPEC_ID");
                                    Logger.FlutterError();
                                    if (!commandHandler.ColorUtils.containsKey(string3)) {
                                        DelayMetCommandHandler delayMetCommandHandler = new DelayMetCommandHandler(commandHandler.ColorUtilsCompanion, intExtra, string3, systemAlarmDispatcher2);
                                        commandHandler.ColorUtils.put(string3, delayMetCommandHandler);
                                        delayMetCommandHandler.FlutterError = WakeLocks.IsEnabledMessageCompanion(delayMetCommandHandler.IsEnabledMessageCompanion, String.format("%s (%s)", delayMetCommandHandler.WakelockPlusApiCompanion, Integer.valueOf(delayMetCommandHandler.ColorUtils)));
                                        Logger.FlutterError();
                                        PowerManager.WakeLock wakeLock = delayMetCommandHandler.FlutterError;
                                        String str5 = delayMetCommandHandler.WakelockPlusApiCompanion;
                                        delayMetCommandHandler.FlutterError.acquire();
                                        WorkSpec workSpec = delayMetCommandHandler.ColorUtilsCompanion.Messages_gKt.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(delayMetCommandHandler.WakelockPlusApiCompanion);
                                        if (workSpec == null) {
                                            delayMetCommandHandler.IsEnabledMessage();
                                        } else {
                                            boolean zHasConstraints = workSpec.hasConstraints();
                                            delayMetCommandHandler.IsEnabledMessage = zHasConstraints;
                                            if (!zHasConstraints) {
                                                Logger.FlutterError();
                                                String str6 = delayMetCommandHandler.WakelockPlusApiCompanion;
                                                delayMetCommandHandler.FlutterError(Collections.singletonList(delayMetCommandHandler.WakelockPlusApiCompanion));
                                            } else {
                                                delayMetCommandHandler.Messages_gKt.ColorUtils(Collections.singletonList(workSpec));
                                            }
                                        }
                                    } else {
                                        Logger.FlutterError();
                                    }
                                }
                            }
                        } else {
                            String string4 = intent.getExtras().getString("KEY_WORKSPEC_ID");
                            Logger.FlutterError();
                            WorkDatabase workDatabase = systemAlarmDispatcher2.Messages_gKt.WakelockPlusApi;
                            workDatabase.ColorUtilsCompanion();
                            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                            workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                            supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                            try {
                                try {
                                    WorkSpec workSpec2 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(string4);
                                    if (workSpec2 == null || (state = workSpec2.state) == WorkInfo.State.SUCCEEDED || state == WorkInfo.State.FAILED || state == WorkInfo.State.CANCELLED) {
                                        Logger.FlutterError();
                                    } else {
                                        long jCalculateNextRunTime = workSpec2.calculateNextRunTime();
                                        if (!workSpec2.hasConstraints()) {
                                            Logger.FlutterError();
                                            Long.valueOf(jCalculateNextRunTime);
                                            Alarms.FlutterError(commandHandler.ColorUtilsCompanion, systemAlarmDispatcher2.Messages_gKt, string4, jCalculateNextRunTime);
                                        } else {
                                            Logger.FlutterError();
                                            Long.valueOf(jCalculateNextRunTime);
                                            Alarms.FlutterError(commandHandler.ColorUtilsCompanion, systemAlarmDispatcher2.Messages_gKt, string4, jCalculateNextRunTime);
                                            Intent intent3 = new Intent(commandHandler.ColorUtilsCompanion, (Class<?>) SystemAlarmService.class);
                                            intent3.setAction("ACTION_CONSTRAINTS_CHANGED");
                                            systemAlarmDispatcher2.WakelockPlusApi.post(new AddRunnable(systemAlarmDispatcher2, intent3, intExtra));
                                        }
                                        workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                                    }
                                } catch (Throwable th) {
                                    Logger.FlutterError();
                                    String str7 = SystemAlarmDispatcher.FlutterError;
                                    wakeLockIsEnabledMessageCompanion2.release();
                                    SystemAlarmDispatcher systemAlarmDispatcher4 = SystemAlarmDispatcher.this;
                                    systemAlarmDispatcher4.WakelockPlusApi.post(new DequeueAndCheckForCompletion(systemAlarmDispatcher4));
                                    throw th;
                                }
                            } finally {
                                workDatabase.IsEnabledMessageCompanion();
                            }
                        }
                        systemAlarmDispatcher.WakelockPlusApi.post(dequeueAndCheckForCompletion);
                    }
                    Logger.FlutterError();
                    Integer.valueOf(intExtra);
                    systemAlarmDispatcher2.Messages_gKt.ColorUtilsCompanion();
                } else {
                    Logger.FlutterError();
                    ConstraintsCommandHandler constraintsCommandHandler = new ConstraintsCommandHandler(commandHandler.ColorUtilsCompanion, intExtra, systemAlarmDispatcher2);
                    List<WorkSpec> scheduledWork = constraintsCommandHandler.FlutterError.Messages_gKt.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getScheduledWork();
                    ConstraintProxy.IsEnabledMessage(constraintsCommandHandler.IsEnabledMessageCompanion, scheduledWork);
                    constraintsCommandHandler.IsEnabledMessage.ColorUtils(scheduledWork);
                    ArrayList arrayList = new ArrayList(scheduledWork.size());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    for (WorkSpec workSpec3 : scheduledWork) {
                        String str8 = workSpec3.id;
                        if (jCurrentTimeMillis >= workSpec3.calculateNextRunTime() && (!workSpec3.hasConstraints() || constraintsCommandHandler.IsEnabledMessage.IsEnabledMessageCompanion(str8))) {
                            arrayList.add(workSpec3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str9 = ((WorkSpec) it.next()).id;
                        Intent intent4 = new Intent(constraintsCommandHandler.IsEnabledMessageCompanion, (Class<?>) SystemAlarmService.class);
                        intent4.setAction("ACTION_DELAY_MET");
                        intent4.putExtra("KEY_WORKSPEC_ID", str9);
                        Logger.FlutterError();
                        SystemAlarmDispatcher systemAlarmDispatcher5 = constraintsCommandHandler.FlutterError;
                        systemAlarmDispatcher5.WakelockPlusApi.post(new AddRunnable(systemAlarmDispatcher5, intent4, constraintsCommandHandler.ColorUtilsCompanion));
                    }
                    constraintsCommandHandler.IsEnabledMessage.IsEnabledMessageCompanion();
                }
                Logger.FlutterError();
                String str10 = SystemAlarmDispatcher.FlutterError;
                wakeLockIsEnabledMessageCompanion2.release();
                systemAlarmDispatcher = SystemAlarmDispatcher.this;
                dequeueAndCheckForCompletion = new DequeueAndCheckForCompletion(systemAlarmDispatcher);
                systemAlarmDispatcher.WakelockPlusApi.post(dequeueAndCheckForCompletion);
            }
        }
    }

    private boolean IsEnabledMessageCompanion(String str) {
        if (this.WakelockPlusApi.getLooper().getThread() == Thread.currentThread()) {
            synchronized (this.ToggleMessageCompanion) {
                Iterator<Intent> it = this.ToggleMessageCompanion.iterator();
                while (it.hasNext()) {
                    if (str.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            }
        }
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    static class DequeueAndCheckForCompletion implements Runnable {
        private final SystemAlarmDispatcher FlutterError;

        DequeueAndCheckForCompletion(SystemAlarmDispatcher systemAlarmDispatcher) {
            this.FlutterError = systemAlarmDispatcher;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemAlarmDispatcher systemAlarmDispatcher = this.FlutterError;
            Logger.FlutterError();
            if (systemAlarmDispatcher.WakelockPlusApi.getLooper().getThread() == Thread.currentThread()) {
                synchronized (systemAlarmDispatcher.ToggleMessageCompanion) {
                    if (systemAlarmDispatcher.ColorUtilsCompanion != null) {
                        Logger.FlutterError();
                        Intent intent = systemAlarmDispatcher.ColorUtilsCompanion;
                        if (!systemAlarmDispatcher.ToggleMessageCompanion.remove(0).equals(systemAlarmDispatcher.ColorUtilsCompanion)) {
                            throw new IllegalStateException("Dequeue-d command is not the first.");
                        }
                        systemAlarmDispatcher.ColorUtilsCompanion = null;
                    }
                    SerialExecutor serialExecutorColorUtilsCompanion = systemAlarmDispatcher.ToggleMessage.ColorUtilsCompanion();
                    if (!systemAlarmDispatcher.IsEnabledMessageCompanion.FlutterError() && systemAlarmDispatcher.ToggleMessageCompanion.isEmpty() && !serialExecutorColorUtilsCompanion.IsEnabledMessage()) {
                        Logger.FlutterError();
                        CommandsCompletedListener commandsCompletedListener = systemAlarmDispatcher.IsEnabledMessage;
                        if (commandsCompletedListener != null) {
                            commandsCompletedListener.IsEnabledMessage();
                        }
                    } else if (!systemAlarmDispatcher.ToggleMessageCompanion.isEmpty()) {
                        systemAlarmDispatcher.IsEnabledMessageCompanion();
                    }
                }
                return;
            }
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    static class AddRunnable implements Runnable {
        private final int ColorUtils;
        private final Intent ColorUtilsCompanion;
        private final SystemAlarmDispatcher IsEnabledMessage;

        AddRunnable(SystemAlarmDispatcher systemAlarmDispatcher, Intent intent, int i) {
            this.IsEnabledMessage = systemAlarmDispatcher;
            this.ColorUtilsCompanion = intent;
            this.ColorUtils = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.IsEnabledMessage.FlutterError(this.ColorUtilsCompanion, this.ColorUtils);
        }
    }
}
