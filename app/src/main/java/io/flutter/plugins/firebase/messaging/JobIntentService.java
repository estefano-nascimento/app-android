package io.flutter.plugins.firebase.messaging;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
abstract class JobIntentService extends Service {
    private static char[] ColorUtils = null;
    static final boolean DEBUG = false;
    private static int IsEnabledMessage = 0;
    private static long IsEnabledMessageCompanion = 0;
    static final String TAG = "JobIntentService";
    static final HashMap<ComponentNameWithWakeful, WorkEnqueuer> sClassWorkEnqueuer;
    static final Object sLock;
    WorkEnqueuer mCompatWorkEnqueuer;
    CommandProcessor mCurProcessor;
    CompatJobEngine mJobImpl;
    private static final byte[] $$h = {60, -23, 83, 101};
    private static final int $$i = 97;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {48, 66, -28, -40, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$e = 230;
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private static int FlutterError = 0;
    boolean mInterruptIfStopped = false;
    boolean mStopped = false;
    boolean mDestroyed = false;
    final ArrayList<CompatWorkItem> mCompatQueue = new ArrayList<>();

    interface CompatJobEngine {
        IBinder compatGetBinder();

        GenericWorkItem dequeueWork();
    }

    interface GenericWorkItem {
        void complete();

        Intent getIntent();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$j(int r6, short r7, short r8) {
        /*
            int r8 = r8 * 3
            int r8 = 101 - r8
            byte[] r0 = io.flutter.plugins.firebase.messaging.JobIntentService.$$h
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r6 = r6 * 4
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L19
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2c
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L27:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2c:
            int r3 = -r3
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.JobIntentService.$$j(int, short, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r7, short r8, byte r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r8 = 25 - r8
            byte[] r0 = io.flutter.plugins.firebase.messaging.JobIntentService.$$d
            int r9 = r9 * 3
            int r9 = 36 - r9
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r9
            r5 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            int r9 = r9 + 1
            if (r5 != r8) goto L26
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L26:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2b:
            int r7 = r7 + r9
            r9 = r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.JobIntentService.c(short, short, byte, java.lang.Object[]):void");
    }

    protected abstract void onHandleWork(Intent intent);

    static {
        IsEnabledMessage = 1;
        ColorUtilsCompanion();
        sLock = new Object();
        sClassWorkEnqueuer = new HashMap<>();
        int i = FlutterError + 69;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    static class ComponentNameWithWakeful {
        private ComponentName componentName;
        private boolean useWakefulService;

        ComponentNameWithWakeful(ComponentName componentName, boolean z) {
            this.componentName = componentName;
            this.useWakefulService = z;
        }
    }

    static abstract class WorkEnqueuer {
        final ComponentName mComponentName;
        boolean mHasJobId;
        int mJobId;

        abstract void enqueueWork(Intent intent);

        public void serviceProcessingFinished() {
        }

        public void serviceProcessingStarted() {
        }

        public void serviceStartReceived() {
        }

        WorkEnqueuer(ComponentName componentName) {
            this.mComponentName = componentName;
        }

        void ensureJobId(int i) {
            if (!this.mHasJobId) {
                this.mHasJobId = true;
                this.mJobId = i;
            } else {
                if (this.mJobId == i) {
                    return;
                }
                StringBuilder sb = new StringBuilder("Given job ID ");
                sb.append(i);
                sb.append(" is different than previous ");
                sb.append(this.mJobId);
                throw new IllegalArgumentException(sb.toString());
            }
        }
    }

    private static void d(char c, int i, int i2, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i2];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i2) {
            int i4 = $10 + 57;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            int i6 = artificialStackFrames.IsEnabledMessage;
            try {
                Object[] objArr2 = {Integer.valueOf(ColorUtils[i + i6])};
                Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (46966 - AndroidCharacter.getMirror('0')), 1681 - ((byte) KeyEvent.getModifierMetaStateMask()), 33 - View.resolveSizeAndState(0, 0, 0), -686210087, false, $$j(b, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i6), Long.valueOf(IsEnabledMessageCompanion), Integer.valueOf(c)};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), 2638 - (ViewConfiguration.getEdgeSlop() >> 16), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 41, -1974939032, false, $$j(b3, b4, (byte) (b4 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), ExpandableListView.getPackedPositionGroup(0L) + 5125, 79 - TextUtils.getTrimmedLength(""), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i2];
        artificialStackFrames.IsEnabledMessage = 0;
        int i7 = $10 + 31;
        $11 = i7 % 128;
        int i8 = i7 % 2;
        while (artificialStackFrames.IsEnabledMessage < i2) {
            int i9 = $11 + 95;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr5 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 5124, ExpandableListView.getPackedPositionChild(0L) + 80, -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    static final class CompatWorkEnqueuer extends WorkEnqueuer {
        private final Context mContext;
        private final PowerManager.WakeLock mLaunchWakeLock;
        boolean mLaunchingService;
        private final PowerManager.WakeLock mRunWakeLock;
        boolean mServiceProcessing;

        CompatWorkEnqueuer(Context context, ComponentName componentName) {
            super(componentName);
            this.mContext = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            StringBuilder sb = new StringBuilder();
            sb.append(componentName.getClassName());
            sb.append(":launch");
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, sb.toString());
            this.mLaunchWakeLock = wakeLockNewWakeLock;
            wakeLockNewWakeLock.setReferenceCounted(false);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(componentName.getClassName());
            sb2.append(":run");
            PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, sb2.toString());
            this.mRunWakeLock = wakeLockNewWakeLock2;
            wakeLockNewWakeLock2.setReferenceCounted(false);
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.WorkEnqueuer
        final void enqueueWork(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.mComponentName);
            if (this.mContext.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.mLaunchingService) {
                        this.mLaunchingService = true;
                        if (!this.mServiceProcessing) {
                            this.mLaunchWakeLock.acquire(60000L);
                        }
                    }
                }
            }
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.WorkEnqueuer
        public final void serviceStartReceived() {
            synchronized (this) {
                this.mLaunchingService = false;
            }
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.WorkEnqueuer
        public final void serviceProcessingStarted() {
            synchronized (this) {
                if (!this.mServiceProcessing) {
                    this.mServiceProcessing = true;
                    this.mRunWakeLock.acquire(600000L);
                    this.mLaunchWakeLock.release();
                }
            }
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.WorkEnqueuer
        public final void serviceProcessingFinished() {
            synchronized (this) {
                if (this.mServiceProcessing) {
                    if (this.mLaunchingService) {
                        this.mLaunchWakeLock.acquire(60000L);
                    }
                    this.mServiceProcessing = false;
                    this.mRunWakeLock.release();
                }
            }
        }
    }

    static final class JobServiceEngineImpl extends JobServiceEngine implements CompatJobEngine {
        static final boolean DEBUG = false;
        static final String TAG = "JobServiceEngineImpl";
        final Object mLock;
        JobParameters mParams;
        final JobIntentService mService;

        final class WrapperWorkItem implements GenericWorkItem {
            final JobWorkItem mJobWork;

            WrapperWorkItem(JobWorkItem jobWorkItem) {
                this.mJobWork = jobWorkItem;
            }

            @Override // io.flutter.plugins.firebase.messaging.JobIntentService.GenericWorkItem
            public final Intent getIntent() {
                return this.mJobWork.getIntent();
            }

            @Override // io.flutter.plugins.firebase.messaging.JobIntentService.GenericWorkItem
            public final void complete() {
                synchronized (JobServiceEngineImpl.this.mLock) {
                    if (JobServiceEngineImpl.this.mParams != null) {
                        try {
                            JobServiceEngineImpl.this.mParams.completeWork(this.mJobWork);
                        } catch (IllegalArgumentException | SecurityException unused) {
                        }
                    }
                }
            }
        }

        JobServiceEngineImpl(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.mLock = new Object();
            this.mService = jobIntentService;
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.CompatJobEngine
        public final IBinder compatGetBinder() {
            return getBinder();
        }

        public final boolean onStartJob(JobParameters jobParameters) {
            this.mParams = jobParameters;
            this.mService.ensureProcessorRunningLocked(false);
            return true;
        }

        public final boolean onStopJob(JobParameters jobParameters) {
            boolean zDoStopCurrentWork = this.mService.doStopCurrentWork();
            synchronized (this.mLock) {
                this.mParams = null;
            }
            return zDoStopCurrentWork;
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.CompatJobEngine
        public final GenericWorkItem dequeueWork() {
            synchronized (this.mLock) {
                JobParameters jobParameters = this.mParams;
                if (jobParameters == null) {
                    return null;
                }
                try {
                    JobWorkItem jobWorkItemDequeueWork = jobParameters.dequeueWork();
                    if (jobWorkItemDequeueWork == null) {
                        return null;
                    }
                    jobWorkItemDequeueWork.getIntent().setExtrasClassLoader(this.mService.getClassLoader());
                    return new WrapperWorkItem(jobWorkItemDequeueWork);
                } catch (SecurityException unused) {
                    return null;
                }
            }
        }
    }

    static final class JobWorkEnqueuer extends WorkEnqueuer {
        private final JobInfo mJobInfo;
        private final JobScheduler mJobScheduler;

        JobWorkEnqueuer(Context context, ComponentName componentName, int i) {
            super(componentName);
            ensureJobId(i);
            this.mJobInfo = new JobInfo.Builder(i, this.mComponentName).setOverrideDeadline(0L).build();
            this.mJobScheduler = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.WorkEnqueuer
        final void enqueueWork(Intent intent) {
            this.mJobScheduler.enqueue(this.mJobInfo, NotificationCompat$$ExternalSyntheticApiModelOutline0.gH_(intent));
        }
    }

    final class CompatWorkItem implements GenericWorkItem {
        final Intent mIntent;
        final int mStartId;

        CompatWorkItem(Intent intent, int i) {
            this.mIntent = intent;
            this.mStartId = i;
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.GenericWorkItem
        public final void complete() {
            JobIntentService.this.stopSelf(this.mStartId);
        }

        @Override // io.flutter.plugins.firebase.messaging.JobIntentService.GenericWorkItem
        public final Intent getIntent() {
            return this.mIntent;
        }
    }

    final class CommandProcessor extends AsyncTask<Void, Void, Void> {
        CommandProcessor() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public final Void doInBackground(Void... voidArr) {
            while (true) {
                GenericWorkItem genericWorkItemDequeueWork = JobIntentService.this.dequeueWork();
                if (genericWorkItemDequeueWork == null) {
                    return null;
                }
                JobIntentService.this.onHandleWork(genericWorkItemDequeueWork.getIntent());
                genericWorkItemDequeueWork.complete();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public final void onCancelled(Void r1) {
            JobIntentService.this.processorFinished();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public final void onPostExecute(Void r1) {
            JobIntentService.this.processorFinished();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.mJobImpl = new JobServiceEngineImpl(this);
            this.mCompatWorkEnqueuer = null;
            int i4 = ColorUtilsCompanion + 39;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.mCompatWorkEnqueuer = getWorkEnqueuer(this, new ComponentName(this, getClass()), false, 0, true);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        this.mCompatWorkEnqueuer.serviceStartReceived();
        synchronized (this.mCompatQueue) {
            ArrayList<CompatWorkItem> arrayList = this.mCompatQueue;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new CompatWorkItem(intent, i2));
            ensureProcessorRunningLocked(true);
        }
        return 3;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        CompatJobEngine compatJobEngine = this.mJobImpl;
        if (compatJobEngine == null) {
            return null;
        }
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        IBinder iBinderCompatGetBinder = compatJobEngine.compatGetBinder();
        int i7 = ColorUtilsCompanion + 3;
        WakelockPlusApiCompanion = i7 % 128;
        int i8 = i7 % 2;
        return iBinderCompatGetBinder;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        doStopCurrentWork();
        synchronized (this.mCompatQueue) {
            this.mDestroyed = true;
            this.mCompatWorkEnqueuer.serviceProcessingFinished();
        }
    }

    public static void enqueueWork(Context context, Class cls, int i, Intent intent, boolean z) {
        int i2 = 2 % 2;
        enqueueWork(context, new ComponentName(context, (Class<?>) cls), i, intent, z);
        int i3 = WakelockPlusApiCompanion + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static void enqueueWork(Context context, ComponentName componentName, int i, Intent intent, boolean z) {
        if (intent == null) {
            throw new IllegalArgumentException("work must not be null");
        }
        synchronized (sLock) {
            WorkEnqueuer workEnqueuer = getWorkEnqueuer(context, componentName, true, i, z);
            workEnqueuer.ensureJobId(i);
            try {
                workEnqueuer.enqueueWork(intent);
            } catch (IllegalStateException e) {
                if (z) {
                    getWorkEnqueuer(context, componentName, true, i, false).enqueueWork(intent);
                } else {
                    throw e;
                }
            }
        }
    }

    static WorkEnqueuer getWorkEnqueuer(Context context, ComponentName componentName, boolean z, int i, boolean z2) {
        WorkEnqueuer compatWorkEnqueuer;
        int i2;
        int i3 = 2 % 2;
        ComponentNameWithWakeful componentNameWithWakeful = new ComponentNameWithWakeful(componentName, z2);
        HashMap<ComponentNameWithWakeful, WorkEnqueuer> map = sClassWorkEnqueuer;
        WorkEnqueuer workEnqueuer = map.get(componentNameWithWakeful);
        if (workEnqueuer != null) {
            return workEnqueuer;
        }
        int i4 = WakelockPlusApiCompanion + 31;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (Build.VERSION.SDK_INT < 26 || z2) {
            compatWorkEnqueuer = new CompatWorkEnqueuer(context, componentName);
            i2 = ColorUtilsCompanion + 107;
            WakelockPlusApiCompanion = i2 % 128;
        } else {
            int i6 = WakelockPlusApiCompanion + 31;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            if (!z) {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            compatWorkEnqueuer = new JobWorkEnqueuer(context, componentName, i);
            i2 = ColorUtilsCompanion + 33;
            WakelockPlusApiCompanion = i2 % 128;
        }
        int i8 = i2 % 2;
        WorkEnqueuer workEnqueuer2 = compatWorkEnqueuer;
        map.put(componentNameWithWakeful, workEnqueuer2);
        return workEnqueuer2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b A[PHI: r1
      0x001b: PHI (r1v5 io.flutter.plugins.firebase.messaging.JobIntentService$CommandProcessor) = 
      (r1v4 io.flutter.plugins.firebase.messaging.JobIntentService$CommandProcessor)
      (r1v11 io.flutter.plugins.firebase.messaging.JobIntentService$CommandProcessor)
     binds: [B:8:0x0019, B:5:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean doStopCurrentWork() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = io.flutter.plugins.firebase.messaging.JobIntentService.ColorUtilsCompanion
            int r1 = r1 + 119
            int r2 = r1 % 128
            io.flutter.plugins.firebase.messaging.JobIntentService.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            io.flutter.plugins.firebase.messaging.JobIntentService$CommandProcessor r1 = r4.mCurProcessor
            r2 = 37
            int r2 = r2 / 0
            if (r1 == 0) goto L29
            goto L1b
        L17:
            io.flutter.plugins.firebase.messaging.JobIntentService$CommandProcessor r1 = r4.mCurProcessor
            if (r1 == 0) goto L29
        L1b:
            boolean r2 = r4.mInterruptIfStopped
            r1.cancel(r2)
            int r1 = io.flutter.plugins.firebase.messaging.JobIntentService.ColorUtilsCompanion
            int r1 = r1 + 87
            int r2 = r1 % 128
            io.flutter.plugins.firebase.messaging.JobIntentService.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
        L29:
            r1 = 1
            r4.mStopped = r1
            boolean r1 = r4.onStopCurrentWork()
            int r2 = io.flutter.plugins.firebase.messaging.JobIntentService.ColorUtilsCompanion
            int r2 = r2 + 109
            int r3 = r2 % 128
            io.flutter.plugins.firebase.messaging.JobIntentService.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.firebase.messaging.JobIntentService.doStopCurrentWork():boolean");
    }

    void ensureProcessorRunningLocked(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.mCurProcessor == null) {
            this.mCurProcessor = new CommandProcessor();
            WorkEnqueuer workEnqueuer = this.mCompatWorkEnqueuer;
            if (workEnqueuer != null) {
                int i3 = ColorUtilsCompanion + 1;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                if (!(!z)) {
                    workEnqueuer.serviceProcessingStarted();
                }
            }
            this.mCurProcessor.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    void processorFinished() {
        ArrayList<CompatWorkItem> arrayList = this.mCompatQueue;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.mCurProcessor = null;
                ArrayList<CompatWorkItem> arrayList2 = this.mCompatQueue;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    ensureProcessorRunningLocked(false);
                } else if (!this.mDestroyed) {
                    this.mCompatWorkEnqueuer.serviceProcessingFinished();
                }
            }
        }
    }

    GenericWorkItem dequeueWork() {
        GenericWorkItem genericWorkItemDequeueWork;
        CompatJobEngine compatJobEngine = this.mJobImpl;
        if (compatJobEngine != null && (genericWorkItemDequeueWork = compatJobEngine.dequeueWork()) != null) {
            return genericWorkItemDequeueWork;
        }
        synchronized (this.mCompatQueue) {
            if (this.mCompatQueue.size() > 0) {
                return this.mCompatQueue.remove(0);
            }
            return null;
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
            byte[] bArr = $$d;
            byte b = bArr[15];
            Object[] objArr2 = new Object[1];
            c(b, b, (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, trimmedLength, windowTouchSlop, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        d((char) (49238 - AndroidCharacter.getMirror('0')), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) - 89, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        d((char) TextUtils.getOffsetAfter("", 0), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_picker_scroll_to_previous_month).substring(6, 8).length() + 20, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 31, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
            int i4 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
            int i5 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
            byte[] bArr2 = $$d;
            Object[] objArr5 = new Object[1];
            c((byte) (-bArr2[18]), (byte) (-bArr2[23]), bArr2[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, i4, i5, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int defaultSize = 35 - View.getDefaultSize(0, 0);
                byte[] bArr3 = $$d;
                Object[] objArr6 = new Object[1];
                c(bArr3[8], bArr3[24], bArr3[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, scrollDefaultDelay, defaultSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
            int i9 = (~((-960059678) | i8)) | 153161733;
            int i10 = ~((~i8) | 1002428799);
            int i11 = ((127161010 + ((i9 | i10) * (-470))) + (((~(i8 | (-806897945))) | i10) * 470)) - 759685848;
            int i12 = (i11 << 13) ^ i11;
            int i13 = i12 ^ (i12 >>> 17);
            ((int[]) objArr[0])[0] = i13 ^ (i13 << 5);
            c = 2;
        } else {
            Object[] objArr8 = new Object[1];
            d((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.call_notification_answer_video_action).substring(2, 5).codePointAt(1) - 64, 15 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            d((char) (23537 - TextUtils.lastIndexOf("", '0')), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 18, 15 - ((byte) KeyEvent.getModifierMetaStateMask()), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {891491090};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1187, TextUtils.getTrimmedLength("") + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -759685848, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    int i14 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 872;
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                    byte[] bArr4 = $$d;
                    Object[] objArr12 = new Object[1];
                    c(bArr4[8], bArr4[24], bArr4[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c2, i14, tapTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-16777216) - Color.rgb(0, 0, 0)), 1091 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                    int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
                    int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                    byte[] bArr5 = $$d;
                    Object[] objArr13 = new Object[1];
                    c(bArr5[8], bArr5[24], bArr5[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, offsetBefore, windowTouchSlop2, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    d((char) (49190 - TextUtils.getCapsMode("", 0, 0)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).codePointAt(1) - 97, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) - 92, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    d((char) (ViewConfiguration.getTouchSlop() >> 8), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_input_invalid_not_allowed).substring(0, 3).length() + 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.nav_app_bar_navigate_up_description).substring(0, 3).codePointAt(0) - 63, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int i15 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                        int i16 = 36 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                        byte[] bArr6 = $$d;
                        Object[] objArr16 = new Object[1];
                        c((byte) (-bArr6[18]), (byte) (-bArr6[23]), bArr6[22], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, i15, i16, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cArgb = (char) Color.argb(0, 0, 0, 0);
                        int maxKeyCode = 872 - (KeyEvent.getMaxKeyCode() >> 16);
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
                        byte[] bArr7 = $$d;
                        byte b2 = bArr7[15];
                        Object[] objArr17 = new Object[1];
                        c(b2, b2, (byte) (-bArr7[34]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, maxKeyCode, iNormalizeMetaState, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i17 = WakelockPlusApiCompanion + 71;
                    ColorUtilsCompanion = i17 % 128;
                    c = 2;
                    int i18 = i17 % 2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i19 = ((int[]) objArr[3])[0];
        int i20 = ((int[]) objArr[c])[0];
        if (i20 == i19) {
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[c] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i21 = ((int[]) objArr[0])[0];
            int i22 = ((int[]) objArr[c])[0];
            int i23 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i24 = i21 + (-138618928) + (((-806617345) | elapsedCpuTime) * (-627)) + (((~((-241876613) | elapsedCpuTime)) | 913713920) * (-627)) + (((~(elapsedCpuTime | 913713920)) | (~((~elapsedCpuTime) | 241876612))) * 627);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            ((int[]) objArr18[0])[0] = i26 ^ (i26 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr2 = (String[]) objArr[1];
        if (strArr2 != null) {
            int i27 = WakelockPlusApiCompanion + 55;
            ColorUtilsCompanion = i27 % 128;
            int i28 = i27 % 2;
            for (String str : strArr2) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i20];
        int i29 = i20 - 1;
        iArr[i29] = 1;
        Toast.makeText((Context) null, iArr[((i20 * i29) % 2) - 1], 1).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i30 = ((int[]) objArr[0])[0];
        int i31 = ((int[]) objArr[2])[0];
        int i32 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i33 = i30 + ((((~((-367192413) | r1)) | 285272404) * (-566)) - 588986052) + ((~((((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 830356069) | (-81920009))) * 566);
        int i34 = (i33 << 13) ^ i33;
        int i35 = i34 ^ (i34 >>> 17);
        ((int[]) objArr19[0])[0] = i35 ^ (i35 << 5);
    }

    static void ColorUtilsCompanion() {
        ColorUtils = new char[]{62313, 30108, 65176, 26516, 59535, 20867, 55984, 17392, 50359, 19889, 46818, 16357, 41161, 10697, 37584, 7115, 40133, 1489, 36592, 63465, 30947, 57825, 13131, 46520, 16059, 42928, 10421, 37289, 6806, 33706, 1179, 36229, 30342, 65508, 24831, 59889, 21223, 13124, 46517, 16044, 42913, 10472, 37280, 6803, 33686, 1177, 36298, 30393, 65513, 24805, 59880, 21223, 56293, 26805, 60994, 25933, 64604, 29504, 51799, 16756, 55411, 24388, 54903, 11627, 41994, 15143, 45569, 2324, 32799};
        IsEnabledMessageCompanion = 1319333551496410580L;
    }

    public void setInterruptIfStopped(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.mInterruptIfStopped = z;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
    }

    public boolean onStopCurrentWork() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public boolean isStopped() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.mStopped;
        }
        throw null;
    }
}
