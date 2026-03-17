package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.StartWorkRunnable;
import androidx.work.impl.utils.StopWorkRunnable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SystemJobService extends JobService implements ExecutionListener {
    private static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("SystemJobService");
    private final Map<String, JobParameters> ColorUtils = new HashMap();
    private WorkManagerImpl FlutterError;

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            WorkManagerImpl workManagerImplFlutterError = WorkManagerImpl.FlutterError(getApplicationContext());
            this.FlutterError = workManagerImplFlutterError;
            workManagerImplFlutterError.ColorUtilsCompanion.IsEnabledMessageCompanion(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            Logger.FlutterError();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        WorkManagerImpl workManagerImpl = this.FlutterError;
        if (workManagerImpl != null) {
            Processor processor = workManagerImpl.ColorUtilsCompanion;
            synchronized (processor.IsEnabledMessage) {
                processor.FlutterError.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.RuntimeExtras runtimeExtras;
        if (this.FlutterError == null) {
            Logger.FlutterError();
            jobFinished(jobParameters, true);
            return false;
        }
        String strFlutterError = FlutterError(jobParameters);
        if (TextUtils.isEmpty(strFlutterError)) {
            Logger.FlutterError();
            return false;
        }
        synchronized (this.ColorUtils) {
            if (this.ColorUtils.containsKey(strFlutterError)) {
                Logger.FlutterError();
                return false;
            }
            Logger.FlutterError();
            this.ColorUtils.put(strFlutterError, jobParameters);
            if (Build.VERSION.SDK_INT >= 24) {
                runtimeExtras = new WorkerParameters.RuntimeExtras();
                if (jobParameters.getTriggeredContentUris() != null) {
                    runtimeExtras.IsEnabledMessage = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    runtimeExtras.ColorUtilsCompanion = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    runtimeExtras.ColorUtils = jobParameters.getNetwork();
                }
            } else {
                runtimeExtras = null;
            }
            WorkManagerImpl workManagerImpl = this.FlutterError;
            workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StartWorkRunnable(workManagerImpl, strFlutterError, runtimeExtras));
            return true;
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.FlutterError == null) {
            Logger.FlutterError();
            return true;
        }
        String strFlutterError = FlutterError(jobParameters);
        if (TextUtils.isEmpty(strFlutterError)) {
            Logger.FlutterError();
            return false;
        }
        Logger.FlutterError();
        synchronized (this.ColorUtils) {
            this.ColorUtils.remove(strFlutterError);
        }
        WorkManagerImpl workManagerImpl = this.FlutterError;
        workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(new StopWorkRunnable(workManagerImpl, strFlutterError, false));
        return !this.FlutterError.ColorUtilsCompanion.ColorUtils(strFlutterError);
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void FlutterError(String str, boolean z) {
        JobParameters jobParametersRemove;
        Logger.FlutterError();
        synchronized (this.ColorUtils) {
            jobParametersRemove = this.ColorUtils.remove(str);
        }
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, z);
        }
    }

    private static String FlutterError(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
