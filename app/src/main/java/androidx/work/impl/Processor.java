package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.Configuration;
import androidx.work.ForegroundInfo;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkerWrapper;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public class Processor implements ExecutionListener, ForegroundProcessor {
    private static final String ColorUtilsCompanion = Logger.ColorUtilsCompanion("Processor");
    private Context IsEnabledMessageCompanion;
    private Configuration Messages_gKt;
    private List<Scheduler> WakelockPlusApi;
    private TaskExecutor WakelockPlusApiCodec;
    private WorkDatabase WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Map<String, WorkerWrapper> ToggleMessageCompanion = new HashMap();
    private Map<String, WorkerWrapper> WakelockPlusApiCompanion = new HashMap();
    private Set<String> ColorUtils = new HashSet();
    public final List<ExecutionListener> FlutterError = new ArrayList();
    private PowerManager.WakeLock ToggleMessage = null;
    public final Object IsEnabledMessage = new Object();

    public Processor(Context context, Configuration configuration, TaskExecutor taskExecutor, WorkDatabase workDatabase, List<Scheduler> list) {
        this.IsEnabledMessageCompanion = context;
        this.Messages_gKt = configuration;
        this.WakelockPlusApiCodec = taskExecutor;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = workDatabase;
        this.WakelockPlusApi = list;
    }

    public final boolean IsEnabledMessageCompanion(String str, WorkerParameters.RuntimeExtras runtimeExtras) {
        synchronized (this.IsEnabledMessage) {
            if (ColorUtilsCompanion(str)) {
                Logger.FlutterError();
                return false;
            }
            WorkerWrapper.Builder builder = new WorkerWrapper.Builder(this.IsEnabledMessageCompanion, this.Messages_gKt, this.WakelockPlusApiCodec, this, this.WakelockPlusApiCompanionExternalSyntheticLambda1, str);
            builder.IsEnabledMessage = this.WakelockPlusApi;
            if (runtimeExtras != null) {
                builder.ColorUtilsCompanion = runtimeExtras;
            }
            WorkerWrapper workerWrapper = new WorkerWrapper(builder);
            SettableFuture<Boolean> settableFuture = workerWrapper.IsEnabledMessageCompanion;
            settableFuture.addListener(new FutureListener(this, str, settableFuture), this.WakelockPlusApiCodec.IsEnabledMessageCompanion());
            this.ToggleMessageCompanion.put(str, workerWrapper);
            this.WakelockPlusApiCodec.ColorUtilsCompanion().execute(workerWrapper);
            Logger.FlutterError();
            getClass().getSimpleName();
            return true;
        }
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    public final void ColorUtils(String str, ForegroundInfo foregroundInfo) {
        synchronized (this.IsEnabledMessage) {
            Logger.FlutterError();
            WorkerWrapper workerWrapperRemove = this.ToggleMessageCompanion.remove(str);
            if (workerWrapperRemove != null) {
                if (this.ToggleMessage == null) {
                    PowerManager.WakeLock wakeLockIsEnabledMessageCompanion = WakeLocks.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, "ProcessorForegroundLck");
                    this.ToggleMessage = wakeLockIsEnabledMessageCompanion;
                    wakeLockIsEnabledMessageCompanion.acquire();
                }
                this.WakelockPlusApiCompanion.put(str, workerWrapperRemove);
                ContextCompat.startForegroundService(this.IsEnabledMessageCompanion, SystemForegroundDispatcher.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, str, foregroundInfo));
            }
        }
    }

    public final boolean ToggleMessage(String str) {
        boolean zFlutterError;
        synchronized (this.IsEnabledMessage) {
            Logger.FlutterError();
            zFlutterError = FlutterError(str, this.WakelockPlusApiCompanion.remove(str));
        }
        return zFlutterError;
    }

    public final boolean WakelockPlusApiCompanion(String str) {
        boolean zFlutterError;
        synchronized (this.IsEnabledMessage) {
            Logger.FlutterError();
            zFlutterError = FlutterError(str, this.ToggleMessageCompanion.remove(str));
        }
        return zFlutterError;
    }

    public final boolean FlutterError(String str) {
        boolean zFlutterError;
        synchronized (this.IsEnabledMessage) {
            Logger.FlutterError();
            this.ColorUtils.add(str);
            WorkerWrapper workerWrapperRemove = this.WakelockPlusApiCompanion.remove(str);
            boolean z = workerWrapperRemove != null;
            if (workerWrapperRemove == null) {
                workerWrapperRemove = this.ToggleMessageCompanion.remove(str);
            }
            zFlutterError = FlutterError(str, workerWrapperRemove);
            if (z) {
                ColorUtils();
            }
        }
        return zFlutterError;
    }

    @Override // androidx.work.impl.foreground.ForegroundProcessor
    public final void IsEnabledMessage(String str) {
        synchronized (this.IsEnabledMessage) {
            this.WakelockPlusApiCompanion.remove(str);
            ColorUtils();
        }
    }

    public final boolean ColorUtils(String str) {
        boolean zContains;
        synchronized (this.IsEnabledMessage) {
            zContains = this.ColorUtils.contains(str);
        }
        return zContains;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.IsEnabledMessage
            monitor-enter(r0)
            java.util.Map<java.lang.String, androidx.work.impl.WorkerWrapper> r1 = r2.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L16
            java.util.Map<java.lang.String, androidx.work.impl.WorkerWrapper> r1 = r2.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L19
            boolean r3 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L14
            goto L16
        L14:
            r3 = 0
            goto L17
        L16:
            r3 = 1
        L17:
            monitor-exit(r0)
            return r3
        L19:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.Processor.ColorUtilsCompanion(java.lang.String):boolean");
    }

    public final boolean IsEnabledMessageCompanion(String str) {
        boolean zContainsKey;
        synchronized (this.IsEnabledMessage) {
            zContainsKey = this.WakelockPlusApiCompanion.containsKey(str);
        }
        return zContainsKey;
    }

    public final void IsEnabledMessageCompanion(ExecutionListener executionListener) {
        synchronized (this.IsEnabledMessage) {
            this.FlutterError.add(executionListener);
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void FlutterError(String str, boolean z) {
        synchronized (this.IsEnabledMessage) {
            this.ToggleMessageCompanion.remove(str);
            Logger.FlutterError();
            getClass().getSimpleName();
            Boolean.valueOf(z);
            Iterator<ExecutionListener> it = this.FlutterError.iterator();
            while (it.hasNext()) {
                it.next().FlutterError(str, z);
            }
        }
    }

    private void ColorUtils() {
        synchronized (this.IsEnabledMessage) {
            if (!(!this.WakelockPlusApiCompanion.isEmpty())) {
                try {
                    this.IsEnabledMessageCompanion.startService(SystemForegroundDispatcher.FlutterError(this.IsEnabledMessageCompanion));
                } catch (Throwable unused) {
                    Logger.FlutterError();
                }
                PowerManager.WakeLock wakeLock = this.ToggleMessage;
                if (wakeLock != null) {
                    wakeLock.release();
                    this.ToggleMessage = null;
                }
            }
        }
    }

    private static boolean FlutterError(String str, WorkerWrapper workerWrapper) {
        boolean zIsDone = false;
        if (workerWrapper != null) {
            workerWrapper.ColorUtils = true;
            workerWrapper.FlutterError();
            ListenableFuture<ListenableWorker.Result> listenableFuture = workerWrapper.FlutterError;
            if (listenableFuture != null) {
                zIsDone = listenableFuture.isDone();
                workerWrapper.FlutterError.cancel(true);
            }
            ListenableWorker listenableWorker = workerWrapper.WakelockPlusApi;
            if (listenableWorker != null && !zIsDone) {
                listenableWorker.stop();
            } else {
                WorkSpec workSpec = workerWrapper.ToggleMessage;
                Logger.FlutterError();
            }
            Logger.FlutterError();
            return true;
        }
        Logger.FlutterError();
        return false;
    }

    static class FutureListener implements Runnable {
        private ExecutionListener ColorUtilsCompanion;
        private String FlutterError;
        private ListenableFuture<Boolean> IsEnabledMessage;

        FutureListener(ExecutionListener executionListener, String str, ListenableFuture<Boolean> listenableFuture) {
            this.ColorUtilsCompanion = executionListener;
            this.FlutterError = str;
            this.IsEnabledMessage = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = this.IsEnabledMessage.get().booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.ColorUtilsCompanion.FlutterError(this.FlutterError, zBooleanValue);
        }
    }
}
