package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.PackageManagerHelper;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class Schedulers {
    private static final String ColorUtils = Logger.ColorUtilsCompanion("Schedulers");

    public static void IsEnabledMessage(Configuration configuration, WorkDatabase workDatabase, List<Scheduler> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        WorkSpecDao workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            List<WorkSpec> eligibleWorkForScheduling = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getEligibleWorkForScheduling(Build.VERSION.SDK_INT == 23 ? configuration.ToggleMessageCompanion / 2 : configuration.ToggleMessageCompanion);
            List<WorkSpec> allEligibleWorkSpecsForScheduling = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getAllEligibleWorkSpecsForScheduling(200);
            if (eligibleWorkForScheduling != null && eligibleWorkForScheduling.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator<WorkSpec> it = eligibleWorkForScheduling.iterator();
                while (it.hasNext()) {
                    workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.markWorkSpecScheduled(it.next().id, jCurrentTimeMillis);
                }
            }
            workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            if (eligibleWorkForScheduling != null && eligibleWorkForScheduling.size() > 0) {
                WorkSpec[] workSpecArr = (WorkSpec[]) eligibleWorkForScheduling.toArray(new WorkSpec[eligibleWorkForScheduling.size()]);
                for (Scheduler scheduler : list) {
                    if (scheduler.FlutterError()) {
                        scheduler.IsEnabledMessage(workSpecArr);
                    }
                }
            }
            if (allEligibleWorkSpecsForScheduling == null || allEligibleWorkSpecsForScheduling.size() <= 0) {
                return;
            }
            WorkSpec[] workSpecArr2 = (WorkSpec[]) allEligibleWorkSpecsForScheduling.toArray(new WorkSpec[allEligibleWorkSpecsForScheduling.size()]);
            for (Scheduler scheduler2 : list) {
                if (!scheduler2.FlutterError()) {
                    scheduler2.IsEnabledMessage(workSpecArr2);
                }
            }
        } finally {
            workDatabase.IsEnabledMessageCompanion();
        }
    }

    static Scheduler IsEnabledMessageCompanion(Context context, WorkManagerImpl workManagerImpl) {
        SystemJobScheduler systemJobScheduler = new SystemJobScheduler(context, workManagerImpl);
        PackageManagerHelper.IsEnabledMessage(context, SystemJobService.class, true);
        Logger.FlutterError();
        return systemJobScheduler;
    }

    private Schedulers() {
    }
}
