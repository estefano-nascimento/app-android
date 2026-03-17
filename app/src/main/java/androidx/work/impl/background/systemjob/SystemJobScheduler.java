package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.Configuration;
import androidx.work.Logger;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo;
import androidx.work.impl.Scheduler;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.SystemIdInfo;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.model.WorkSpecDao;
import androidx.work.impl.utils.IdGenerator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class SystemJobScheduler implements Scheduler {
    private static final String FlutterError = Logger.ColorUtilsCompanion("SystemJobScheduler");
    private final SystemJobInfoConverter ColorUtils;
    private final WorkManagerImpl ColorUtilsCompanion;
    private final Context IsEnabledMessage;
    private final JobScheduler IsEnabledMessageCompanion;

    @Override // androidx.work.impl.Scheduler
    public final boolean FlutterError() {
        return true;
    }

    public SystemJobScheduler(Context context, WorkManagerImpl workManagerImpl) {
        this(context, workManagerImpl, (JobScheduler) context.getSystemService("jobscheduler"), new SystemJobInfoConverter(context));
    }

    private SystemJobScheduler(Context context, WorkManagerImpl workManagerImpl, JobScheduler jobScheduler, SystemJobInfoConverter systemJobInfoConverter) {
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = workManagerImpl;
        this.IsEnabledMessageCompanion = jobScheduler;
        this.ColorUtils = systemJobInfoConverter;
    }

    private void ColorUtilsCompanion(WorkSpec workSpec, int i) {
        JobInfo jobInfoColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(workSpec, i);
        Logger.FlutterError();
        String str = workSpec.id;
        Integer.valueOf(i);
        try {
            if (this.IsEnabledMessageCompanion.schedule(jobInfoColorUtilsCompanion) == 0) {
                Logger.FlutterError();
                String str2 = workSpec.id;
                if (workSpec.expedited && workSpec.outOfQuotaPolicy == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    workSpec.expedited = false;
                    String str3 = workSpec.id;
                    Logger.FlutterError();
                    ColorUtilsCompanion(workSpec, i);
                }
            }
        } catch (IllegalStateException e) {
            List<JobInfo> listIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage, this.IsEnabledMessageCompanion);
            int size = listIsEnabledMessage != null ? listIsEnabledMessage.size() : 0;
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(size);
            objArr[1] = Integer.valueOf(this.ColorUtilsCompanion.WakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1().getScheduledWork().size());
            Configuration configuration = this.ColorUtilsCompanion.IsEnabledMessage;
            objArr[2] = Integer.valueOf(Build.VERSION.SDK_INT == 23 ? configuration.ToggleMessageCompanion / 2 : configuration.ToggleMessageCompanion);
            String str4 = String.format(locale, "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", objArr);
            Logger.FlutterError();
            throw new IllegalStateException(str4, e);
        } catch (Throwable unused) {
            Logger.FlutterError();
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final void IsEnabledMessageCompanion(String str) {
        List<Integer> listFlutterError = FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion, str);
        if (listFlutterError == null || listFlutterError.isEmpty()) {
            return;
        }
        Iterator<Integer> it = listFlutterError.iterator();
        while (it.hasNext()) {
            ColorUtilsCompanion(this.IsEnabledMessageCompanion, it.next().intValue());
        }
        this.ColorUtilsCompanion.WakelockPlusApi.WakelockPlusApiCompanion().removeSystemIdInfo(str);
    }

    private static void ColorUtilsCompanion(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable unused) {
            Logger.FlutterError();
            Locale.getDefault();
            Integer.valueOf(i);
        }
    }

    public static void ColorUtilsCompanion(Context context) {
        List<JobInfo> listIsEnabledMessage;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listIsEnabledMessage = IsEnabledMessage(context, jobScheduler)) == null || listIsEnabledMessage.isEmpty()) {
            return;
        }
        Iterator<JobInfo> it = listIsEnabledMessage.iterator();
        while (it.hasNext()) {
            ColorUtilsCompanion(jobScheduler, it.next().getId());
        }
    }

    public static boolean ColorUtils(Context context, WorkManagerImpl workManagerImpl) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listIsEnabledMessage = IsEnabledMessage(context, jobScheduler);
        List<String> workSpecIds = workManagerImpl.WakelockPlusApi.WakelockPlusApiCompanion().getWorkSpecIds();
        boolean z = false;
        HashSet hashSet = new HashSet(listIsEnabledMessage != null ? listIsEnabledMessage.size() : 0);
        if (listIsEnabledMessage != null && !listIsEnabledMessage.isEmpty()) {
            for (JobInfo jobInfo : listIsEnabledMessage) {
                String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(jobInfo);
                if (!TextUtils.isEmpty(strIsEnabledMessageCompanion)) {
                    hashSet.add(strIsEnabledMessageCompanion);
                } else {
                    ColorUtilsCompanion(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator<String> it = workSpecIds.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains(it.next())) {
                Logger.FlutterError();
                z = true;
                break;
            }
        }
        if (z) {
            WorkDatabase workDatabase = workManagerImpl.WakelockPlusApi;
            workDatabase.ColorUtilsCompanion();
            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
            supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
            try {
                WorkSpecDao workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1();
                Iterator<String> it2 = workSpecIds.iterator();
                while (it2.hasNext()) {
                    workSpecDaoWakelockPlusApiCompanionExternalSyntheticLambda1.markWorkSpecScheduled(it2.next(), -1L);
                }
                workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
            } finally {
                workDatabase.IsEnabledMessageCompanion();
            }
        }
        return z;
    }

    private static List<JobInfo> IsEnabledMessage(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable unused) {
            Logger.FlutterError();
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static List<Integer> FlutterError(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listIsEnabledMessage = IsEnabledMessage(context, jobScheduler);
        if (listIsEnabledMessage == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listIsEnabledMessage) {
            if (str.equals(IsEnabledMessageCompanion(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static String IsEnabledMessageCompanion(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final void IsEnabledMessage(WorkSpec... workSpecArr) {
        List<Integer> listFlutterError;
        int iIsEnabledMessage;
        WorkDatabase workDatabase = this.ColorUtilsCompanion.WakelockPlusApi;
        IdGenerator idGenerator = new IdGenerator(workDatabase);
        for (WorkSpec workSpec : workSpecArr) {
            workDatabase.ColorUtilsCompanion();
            SupportSQLiteDatabase supportSQLiteDatabaseIsEnabledMessageCompanion = workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            workDatabase.ColorUtilsCompanion.ColorUtilsCompanion(supportSQLiteDatabaseIsEnabledMessageCompanion);
            supportSQLiteDatabaseIsEnabledMessageCompanion.ColorUtils();
            try {
                WorkSpec workSpec2 = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(workSpec.id);
                if (workSpec2 == null) {
                    Logger.FlutterError();
                    String str = workSpec.id;
                    workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                } else if (workSpec2.state != WorkInfo.State.ENQUEUED) {
                    Logger.FlutterError();
                    String str2 = workSpec.id;
                    workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                } else {
                    SystemIdInfo systemIdInfo = workDatabase.WakelockPlusApiCompanion().getSystemIdInfo(workSpec.id);
                    int iIsEnabledMessage2 = systemIdInfo != null ? systemIdInfo.systemId : idGenerator.IsEnabledMessage(this.ColorUtilsCompanion.IsEnabledMessage.WakelockPlusApiCompanion, this.ColorUtilsCompanion.IsEnabledMessage.Messages_gKt);
                    if (systemIdInfo == null) {
                        this.ColorUtilsCompanion.WakelockPlusApi.WakelockPlusApiCompanion().insertSystemIdInfo(new SystemIdInfo(workSpec.id, iIsEnabledMessage2));
                    }
                    ColorUtilsCompanion(workSpec, iIsEnabledMessage2);
                    if (Build.VERSION.SDK_INT == 23 && (listFlutterError = FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion, workSpec.id)) != null) {
                        int iIndexOf = listFlutterError.indexOf(Integer.valueOf(iIsEnabledMessage2));
                        if (iIndexOf >= 0) {
                            listFlutterError.remove(iIndexOf);
                        }
                        if (!listFlutterError.isEmpty()) {
                            iIsEnabledMessage = listFlutterError.get(0).intValue();
                        } else {
                            iIsEnabledMessage = idGenerator.IsEnabledMessage(this.ColorUtilsCompanion.IsEnabledMessage.WakelockPlusApiCompanion, this.ColorUtilsCompanion.IsEnabledMessage.Messages_gKt);
                        }
                        ColorUtilsCompanion(workSpec, iIsEnabledMessage);
                    }
                    workDatabase.IsEnabledMessageCompanion.IsEnabledMessageCompanion().ToggleMessage();
                }
                workDatabase.IsEnabledMessageCompanion();
            } catch (Throwable th) {
                workDatabase.IsEnabledMessageCompanion();
                throw th;
            }
        }
    }
}
