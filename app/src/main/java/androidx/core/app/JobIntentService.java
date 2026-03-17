package androidx.core.app;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class JobIntentService extends Service {
    static final Object ColorUtils = new Object();
    static final HashMap<ComponentName, WorkEnqueuer> IsEnabledMessageCompanion = new HashMap<>();
    CommandProcessor ColorUtilsCompanion;
    final ArrayList<CompatWorkItem> FlutterError;
    WorkEnqueuer IsEnabledMessage;
    CompatJobEngine ToggleMessageCompanion;
    boolean ToggleMessage = false;
    boolean WakelockPlusApi = false;
    boolean Messages_gKt = false;

    interface CompatJobEngine {
        GenericWorkItem IsEnabledMessageCompanion();
    }

    interface GenericWorkItem {
        void ColorUtils();

        Intent FlutterError();
    }

    static final class JobWorkEnqueuer extends WorkEnqueuer {
    }

    static abstract class WorkEnqueuer {
        public void ColorUtilsCompanion() {
        }
    }

    static final class CompatWorkEnqueuer extends WorkEnqueuer {
        boolean ColorUtils;
        boolean ColorUtilsCompanion;
        private final PowerManager.WakeLock FlutterError;
        private final PowerManager.WakeLock IsEnabledMessageCompanion;

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        public final void ColorUtilsCompanion() {
            synchronized (this) {
                if (this.ColorUtilsCompanion) {
                    if (this.ColorUtils) {
                        this.FlutterError.acquire(60000L);
                    }
                    this.ColorUtilsCompanion = false;
                    this.IsEnabledMessageCompanion.release();
                }
            }
        }
    }

    static final class JobServiceEngineImpl extends JobServiceEngine implements CompatJobEngine {
        JobParameters ColorUtilsCompanion;
        final Object IsEnabledMessage;
        final JobIntentService IsEnabledMessageCompanion;

        final class WrapperWorkItem implements GenericWorkItem {
            final JobWorkItem IsEnabledMessage;

            WrapperWorkItem(JobWorkItem jobWorkItem) {
                this.IsEnabledMessage = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public final Intent FlutterError() {
                return this.IsEnabledMessage.getIntent();
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public final void ColorUtils() {
                synchronized (JobServiceEngineImpl.this.IsEnabledMessage) {
                    if (JobServiceEngineImpl.this.ColorUtilsCompanion != null) {
                        JobServiceEngineImpl.this.ColorUtilsCompanion.completeWork(this.IsEnabledMessage);
                    }
                }
            }
        }

        public final boolean onStartJob(JobParameters jobParameters) {
            this.ColorUtilsCompanion = jobParameters;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            return true;
        }

        public final boolean onStopJob(JobParameters jobParameters) {
            JobIntentService jobIntentService = this.IsEnabledMessageCompanion;
            CommandProcessor commandProcessor = jobIntentService.ColorUtilsCompanion;
            if (commandProcessor != null) {
                commandProcessor.cancel(jobIntentService.ToggleMessage);
            }
            jobIntentService.WakelockPlusApi = true;
            synchronized (this.IsEnabledMessage) {
                this.ColorUtilsCompanion = null;
            }
            return true;
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        public final GenericWorkItem IsEnabledMessageCompanion() {
            synchronized (this.IsEnabledMessage) {
                JobParameters jobParameters = this.ColorUtilsCompanion;
                if (jobParameters == null) {
                    return null;
                }
                JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                if (jobWorkItemDequeueWork == null) {
                    return null;
                }
                jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.IsEnabledMessageCompanion.getClassLoader());
                return new WrapperWorkItem(jobWorkItemDequeueWork);
            }
        }
    }

    final class CompatWorkItem implements GenericWorkItem {
        final int ColorUtils;
        final Intent FlutterError;
        final /* synthetic */ JobIntentService IsEnabledMessage;

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public final void ColorUtils() {
            this.IsEnabledMessage.stopSelf(this.ColorUtils);
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public final Intent FlutterError() {
            return this.FlutterError;
        }
    }

    final class CommandProcessor extends AsyncTask<Void, Void, Void> {
        CommandProcessor() {
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
            while (true) {
                GenericWorkItem genericWorkItemColorUtils = JobIntentService.this.ColorUtils();
                if (genericWorkItemColorUtils == null) {
                    return null;
                }
                genericWorkItemColorUtils.FlutterError();
                genericWorkItemColorUtils.ColorUtils();
            }
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onCancelled(Void r1) {
            JobIntentService.this.FlutterError();
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(Void r1) {
            JobIntentService.this.FlutterError();
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.FlutterError = null;
        } else {
            this.FlutterError = new ArrayList<>();
        }
    }

    final void ColorUtilsCompanion() {
        if (this.ColorUtilsCompanion == null) {
            CommandProcessor commandProcessor = new CommandProcessor();
            this.ColorUtilsCompanion = commandProcessor;
            commandProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    final void FlutterError() {
        ArrayList<CompatWorkItem> arrayList = this.FlutterError;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.ColorUtilsCompanion = null;
                ArrayList<CompatWorkItem> arrayList2 = this.FlutterError;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ColorUtilsCompanion();
                } else if (!this.Messages_gKt) {
                    this.IsEnabledMessage.ColorUtilsCompanion();
                }
            }
        }
    }

    final GenericWorkItem ColorUtils() {
        CompatJobEngine compatJobEngine = this.ToggleMessageCompanion;
        if (compatJobEngine != null) {
            return compatJobEngine.IsEnabledMessageCompanion();
        }
        synchronized (this.FlutterError) {
            if (this.FlutterError.size() <= 0) {
                return null;
            }
            return this.FlutterError.remove(0);
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
