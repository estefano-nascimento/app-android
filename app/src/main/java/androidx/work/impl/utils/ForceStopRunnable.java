package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.os.BuildCompat;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.model.WorkProgressDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import br.com.topaz.c.b$$ExternalSyntheticApiModelOutline0;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class ForceStopRunnable implements Runnable {
    private final Context ColorUtils;
    private final WorkManagerImpl ColorUtilsCompanion;
    private int IsEnabledMessage = 0;
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("ForceStopRunnable");
    private static final long FlutterError = TimeUnit.DAYS.toMillis(3650);

    public ForceStopRunnable(Context context, WorkManagerImpl workManagerImpl) {
        this.ColorUtils = context.getApplicationContext();
        this.ColorUtilsCompanion = workManagerImpl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        r0 = r9.ColorUtilsCompanion;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.ForceStopRunnable.run():void");
    }

    private boolean ColorUtilsCompanion() {
        try {
            PendingIntent pendingIntentIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, BuildCompat.ColorUtils() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentIsEnabledMessageCompanion != null) {
                    pendingIntentIsEnabledMessageCompanion.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.ColorUtils.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i = 0; i < historicalProcessExitReasons.size(); i++) {
                        if (b$$ExternalSyntheticApiModelOutline0.m(historicalProcessExitReasons.get(i)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentIsEnabledMessageCompanion == null) {
                ColorUtilsCompanion(this.ColorUtils);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e) {
            Logger.FlutterError();
            new Throwable[1][0] = e;
            return true;
        }
    }

    private boolean FlutterError() {
        boolean zColorUtils = SystemJobScheduler.ColorUtils(this.ColorUtils, this.ColorUtilsCompanion);
        WorkDatabase workDatabase = this.ColorUtilsCompanion.WakelockPlusApi;
        WorkSpecDao workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
        WorkProgressDao workProgressDaoWakelockPlusApiCompanionExternalSyntheticLambda0 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda0();
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            List<WorkSpec> runningWork = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getRunningWork();
            boolean z = (runningWork == null || runningWork.isEmpty()) ? false : true;
            if (z) {
                for (WorkSpec workSpec : runningWork) {
                    workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.setState(WorkInfo.State.ENQUEUED, workSpec.id);
                    workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.markWorkSpecScheduled(workSpec.id, -1L);
                }
            }
            workProgressDaoWakelockPlusApiCompanionExternalSyntheticLambda0.deleteAll();
            workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return z || zColorUtils;
        } finally {
            workDatabase.IsEnabledMessageCompanion();
        }
    }

    static void ColorUtilsCompanion(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentIsEnabledMessageCompanion = IsEnabledMessageCompanion(context, BuildCompat.ColorUtils() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = FlutterError;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis + j, pendingIntentIsEnabledMessageCompanion);
        }
    }

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            Logger.FlutterError();
            ForceStopRunnable.ColorUtilsCompanion(context);
        }
    }

    private static PendingIntent IsEnabledMessageCompanion(Context context, int i) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return PendingIntent.getBroadcast(context, -1, intent, i);
    }
}
