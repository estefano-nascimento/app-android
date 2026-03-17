package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.SystemIdInfoDao;
import androidx.work.impl.model.WorkNameDao;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.model.WorkTagDao;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class DiagnosticsWorker extends Worker {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public ListenableWorker.Result doWork() {
        WorkDatabase workDatabase = WorkManagerImpl.FlutterError(getApplicationContext()).WakelockPlusApi;
        WorkSpecDao workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
        WorkNameDao workNameDaoToggleMessage = workDatabase.ToggleMessage();
        WorkTagDao workTagDaoWakelockPlusApiCompanioncodec2 = workDatabase.WakelockPlusApiCompanioncodec2();
        SystemIdInfoDao systemIdInfoDaoWakelockPlusApiCompanion = workDatabase.WakelockPlusApiCompanion();
        List<WorkSpec> recentlyCompletedWork = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getRecentlyCompletedWork(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<WorkSpec> runningWork = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getRunningWork();
        List<WorkSpec> allEligibleWorkSpecsForScheduling = workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.getAllEligibleWorkSpecsForScheduling(200);
        if (recentlyCompletedWork != null && !recentlyCompletedWork.isEmpty()) {
            Logger.FlutterError();
            Logger.FlutterError();
            FlutterError(workNameDaoToggleMessage, workTagDaoWakelockPlusApiCompanioncodec2, systemIdInfoDaoWakelockPlusApiCompanion, recentlyCompletedWork);
        }
        if (runningWork != null && !runningWork.isEmpty()) {
            Logger.FlutterError();
            Logger.FlutterError();
            FlutterError(workNameDaoToggleMessage, workTagDaoWakelockPlusApiCompanioncodec2, systemIdInfoDaoWakelockPlusApiCompanion, runningWork);
        }
        if (allEligibleWorkSpecsForScheduling != null && !allEligibleWorkSpecsForScheduling.isEmpty()) {
            Logger.FlutterError();
            Logger.FlutterError();
            FlutterError(workNameDaoToggleMessage, workTagDaoWakelockPlusApiCompanioncodec2, systemIdInfoDaoWakelockPlusApiCompanion, allEligibleWorkSpecsForScheduling);
        }
        return ListenableWorker.Result.FlutterError();
    }

    private static String FlutterError(WorkNameDao workNameDao, WorkTagDao workTagDao, SystemIdInfoDao systemIdInfoDao, List<WorkSpec> list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        for (WorkSpec workSpec : list) {
            SystemIdInfo systemIdInfo = systemIdInfoDao.getSystemIdInfo(workSpec.id);
            Integer numValueOf = systemIdInfo != null ? Integer.valueOf(systemIdInfo.systemId) : null;
            sb.append(String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", workSpec.id, workSpec.workerClassName, numValueOf, workSpec.state.name(), TextUtils.join(",", workNameDao.getNamesForWorkSpecId(workSpec.id)), TextUtils.join(",", workTagDao.getTagsForWorkSpecId(workSpec.id))));
        }
        return sb.toString();
    }
}
