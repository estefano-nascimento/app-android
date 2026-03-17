package androidx.work.impl.utils;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Logger;
import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class EnqueueRunnable implements Runnable {
    private static final String FlutterError = Logger.ColorUtilsCompanion("EnqueueRunnable");
    public final OperationImpl IsEnabledMessage = new OperationImpl();
    private final WorkContinuationImpl IsEnabledMessageCompanion;

    public EnqueueRunnable(WorkContinuationImpl workContinuationImpl) {
        this.IsEnabledMessageCompanion = workContinuationImpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0255 A[LOOP:6: B:129:0x024f->B:131:0x0255, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean ColorUtils(androidx.work.impl.WorkContinuationImpl r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.utils.EnqueueRunnable.ColorUtils(androidx.work.impl.WorkContinuationImpl):boolean");
    }

    private boolean IsEnabledMessage() {
        WorkDatabase workDatabase = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.WakelockPlusApi;
        workDatabase.ColorUtilsCompanion();
        SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
        supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
        try {
            boolean zColorUtils = ColorUtils(this.IsEnabledMessageCompanion);
            workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            return zColorUtils;
        } finally {
            workDatabase.IsEnabledMessageCompanion();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (WorkContinuationImpl.ColorUtils(this.IsEnabledMessageCompanion, new HashSet())) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.IsEnabledMessageCompanion));
            }
            if (IsEnabledMessage()) {
                PackageManagerHelper.IsEnabledMessage(this.IsEnabledMessageCompanion.WakelockPlusApiCompanion.ColorUtils, RescheduleReceiver.class, true);
                WorkManagerImpl workManagerImpl = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion;
                Schedulers.IsEnabledMessage(workManagerImpl.IsEnabledMessage, workManagerImpl.WakelockPlusApi, workManagerImpl.FlutterError);
            }
            this.IsEnabledMessage.IsEnabledMessage(Operation.ColorUtils);
        } catch (Throwable th) {
            this.IsEnabledMessage.IsEnabledMessage(new Operation.State.FAILURE(th));
        }
    }
}
