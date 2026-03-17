package androidx.work.impl.utils;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.WorkSpecDao;

/* JADX INFO: loaded from: classes2.dex */
public class StopWorkRunnable implements Runnable {
    private static final String ColorUtils = Logger.ColorUtilsCompanion("StopWorkRunnable");
    private final String ColorUtilsCompanion;
    private final WorkManagerImpl FlutterError;
    private final boolean IsEnabledMessage;

    public StopWorkRunnable(WorkManagerImpl workManagerImpl, String str, boolean z) {
        this.FlutterError = workManagerImpl;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zWakelockPlusApiCompanion;
        WorkDatabase workDatabase = this.FlutterError.WakelockPlusApi;
        Processor processor = this.FlutterError.ColorUtilsCompanion;
        WorkSpecDao workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            boolean zIsEnabledMessageCompanion = processor.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            if (this.IsEnabledMessage) {
                zWakelockPlusApiCompanion = this.FlutterError.ColorUtilsCompanion.ToggleMessage(this.ColorUtilsCompanion);
            } else {
                if (!zIsEnabledMessageCompanion && workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getState(this.ColorUtilsCompanion) == WorkInfo.State.RUNNING) {
                    workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.setState(WorkInfo.State.ENQUEUED, this.ColorUtilsCompanion);
                }
                zWakelockPlusApiCompanion = this.FlutterError.ColorUtilsCompanion.WakelockPlusApiCompanion(this.ColorUtilsCompanion);
            }
            Logger.FlutterError();
            Boolean.valueOf(zWakelockPlusApiCompanion);
            workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
        } finally {
            workDatabase.IsEnabledMessageCompanion();
        }
    }
}
