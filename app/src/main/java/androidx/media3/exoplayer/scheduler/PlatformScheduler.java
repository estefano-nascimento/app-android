package androidx.media3.exoplayer.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.appsamurai.storyly.exoplayer2.core.offline.DownloadService;

/* JADX INFO: loaded from: classes6.dex */
public final class PlatformScheduler implements Scheduler {
    private static final int IsEnabledMessage;
    private final ComponentName ColorUtils;
    private final JobScheduler ColorUtilsCompanion;
    private final int FlutterError;

    static {
        IsEnabledMessage = (Util.ToggleMessage >= 26 ? 16 : 0) | 15;
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    public final boolean FlutterError(Requirements requirements, String str, String str2) {
        int i = this.FlutterError;
        ComponentName componentName = this.ColorUtils;
        int i2 = IsEnabledMessage;
        int i3 = requirements.requirements;
        int i4 = i2 & i3;
        Requirements requirements2 = i4 == i3 ? requirements : new Requirements(i4);
        if (!requirements2.equals(requirements)) {
            StringBuilder sb = new StringBuilder("Ignoring unsupported requirements: ");
            sb.append(requirements2.requirements ^ requirements.requirements);
            Log.ColorUtils("PlatformScheduler", sb.toString());
        }
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        if ((requirements.requirements & 2) != 0) {
            builder.setRequiredNetworkType(2);
        } else if ((requirements.requirements & 1) != 0) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle((requirements.requirements & 4) != 0);
        builder.setRequiresCharging((requirements.requirements & 8) != 0);
        if (Util.ToggleMessage >= 26 && (requirements.requirements & 16) != 0) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str2);
        persistableBundle.putString("service_package", str);
        persistableBundle.putInt(DownloadService.KEY_REQUIREMENTS, requirements.requirements);
        builder.setExtras(persistableBundle);
        return this.ColorUtilsCompanion.schedule(builder.build()) == 1;
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    public final boolean ColorUtilsCompanion() {
        this.ColorUtilsCompanion.cancel(this.FlutterError);
        return true;
    }

    @Override // androidx.media3.exoplayer.scheduler.Scheduler
    public final Requirements IsEnabledMessage(Requirements requirements) {
        int i = IsEnabledMessage;
        int i2 = requirements.requirements;
        int i3 = i & i2;
        return i3 == i2 ? requirements : new Requirements(i3);
    }

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public final boolean onStopJob(JobParameters jobParameters) {
            return false;
        }

        @Override // android.app.job.JobService
        public final boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int iFlutterError = new Requirements(extras.getInt(DownloadService.KEY_REQUIREMENTS)).FlutterError(this);
            if (iFlutterError == 0) {
                String str = (String) Assertions.FlutterError(extras.getString("service_action"));
                Util.ColorUtils(this, new Intent(str).setPackage((String) Assertions.FlutterError(extras.getString("service_package"))));
                return false;
            }
            StringBuilder sb = new StringBuilder("Requirements not met: ");
            sb.append(iFlutterError);
            Log.ColorUtils("PlatformScheduler", sb.toString());
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.Service
        public final void onCreate() {
            super.onCreate();
        }

        @Override // android.app.Service, android.content.ContextWrapper
        public final void attachBaseContext(Context context) {
            super.attachBaseContext(context);
        }
    }
}
