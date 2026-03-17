package androidx.work.impl.utils;

import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.Preference;
import androidx.work.impl.model.WorkSpecDao;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CancelWorkRunnable implements Runnable {
    public final OperationImpl IsEnabledMessage = new OperationImpl();

    abstract void ColorUtils();

    @Override // java.lang.Runnable
    public void run() {
        try {
            ColorUtils();
            this.IsEnabledMessage.IsEnabledMessage(Operation.ColorUtils);
        } catch (Throwable th) {
            this.IsEnabledMessage.IsEnabledMessage(new Operation.State.FAILURE(th));
        }
    }

    public static CancelWorkRunnable FlutterError(final UUID uuid, final WorkManagerImpl workManagerImpl) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.1
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            final void ColorUtils() {
                WorkDatabase workDatabase = workManagerImpl.WakelockPlusApi;
                workDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    ColorUtils(workManagerImpl, uuid.toString());
                    workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                    workDatabase.IsEnabledMessageCompanion();
                    WorkManagerImpl workManagerImpl2 = workManagerImpl;
                    Schedulers.IsEnabledMessage(workManagerImpl2.IsEnabledMessage, workManagerImpl2.WakelockPlusApi, workManagerImpl2.FlutterError);
                } catch (Throwable th) {
                    workDatabase.IsEnabledMessageCompanion();
                    throw th;
                }
            }
        };
    }

    public static CancelWorkRunnable ColorUtils(final String str, final WorkManagerImpl workManagerImpl, final boolean z) {
        return new CancelWorkRunnable() { // from class: androidx.work.impl.utils.CancelWorkRunnable.3
            @Override // androidx.work.impl.utils.CancelWorkRunnable
            final void ColorUtils() {
                WorkDatabase workDatabase = workManagerImpl.WakelockPlusApi;
                workDatabase.ColorUtilsCompanion();
                SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
                workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
                supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
                try {
                    Iterator<String> it = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getUnfinishedWorkWithName(str).iterator();
                    while (it.hasNext()) {
                        ColorUtils(workManagerImpl, it.next());
                    }
                    workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                    workDatabase.IsEnabledMessageCompanion();
                    if (z) {
                        WorkManagerImpl workManagerImpl2 = workManagerImpl;
                        Schedulers.IsEnabledMessage(workManagerImpl2.IsEnabledMessage, workManagerImpl2.WakelockPlusApi, workManagerImpl2.FlutterError);
                    }
                } catch (Throwable th) {
                    workDatabase.IsEnabledMessageCompanion();
                    throw th;
                }
            }
        };
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.CancelWorkRunnable$2, reason: invalid class name */
    class AnonymousClass2 extends CancelWorkRunnable {
        final /* synthetic */ WorkManagerImpl ColorUtilsCompanion;
        final /* synthetic */ String IsEnabledMessageCompanion;

        @Override // androidx.work.impl.utils.CancelWorkRunnable
        final void ColorUtils() {
            WorkDatabase workDatabase = this.ColorUtilsCompanion.WakelockPlusApi;
            workDatabase.ColorUtilsCompanion();
            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
            supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
            try {
                Iterator<String> it = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getUnfinishedWorkWithTag(this.IsEnabledMessageCompanion).iterator();
                while (it.hasNext()) {
                    ColorUtils(this.ColorUtilsCompanion, it.next());
                }
                workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                workDatabase.IsEnabledMessageCompanion();
                WorkManagerImpl workManagerImpl = this.ColorUtilsCompanion;
                Schedulers.IsEnabledMessage(workManagerImpl.IsEnabledMessage, workManagerImpl.WakelockPlusApi, workManagerImpl.FlutterError);
            } catch (Throwable th) {
                workDatabase.IsEnabledMessageCompanion();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.CancelWorkRunnable$4, reason: invalid class name */
    class AnonymousClass4 extends CancelWorkRunnable {
        final /* synthetic */ WorkManagerImpl ColorUtils;

        @Override // androidx.work.impl.utils.CancelWorkRunnable
        final void ColorUtils() {
            WorkDatabase workDatabase = this.ColorUtils.WakelockPlusApi;
            workDatabase.ColorUtilsCompanion();
            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
            supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
            try {
                Iterator<String> it = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getAllUnfinishedWork().iterator();
                while (it.hasNext()) {
                    ColorUtils(this.ColorUtils, it.next());
                }
                PreferenceUtils preferenceUtils = new PreferenceUtils(this.ColorUtils.WakelockPlusApi);
                preferenceUtils.ColorUtils.Messages_gKt().insertPreference(new Preference("last_cancel_all_time_ms", System.currentTimeMillis()));
                workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            } finally {
                workDatabase.IsEnabledMessageCompanion();
            }
        }
    }

    static void ColorUtils(WorkManagerImpl workManagerImpl, String str) {
        WorkDatabase workDatabase = workManagerImpl.WakelockPlusApi;
        WorkSpecDao workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
        DependencyDao dependencyDaoWakelockPlusApi = workDatabase.WakelockPlusApi();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            WorkInfo.State state = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getState(str2);
            if (state != WorkInfo.State.SUCCEEDED && state != WorkInfo.State.FAILED) {
                workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.setState(WorkInfo.State.CANCELLED, str2);
            }
            linkedList.addAll(dependencyDaoWakelockPlusApi.getDependentWorkIds(str2));
        }
        workManagerImpl.ColorUtilsCompanion.FlutterError(str);
        Iterator<Scheduler> it = workManagerImpl.FlutterError.iterator();
        while (it.hasNext()) {
            it.next().IsEnabledMessageCompanion(str);
        }
    }
}
