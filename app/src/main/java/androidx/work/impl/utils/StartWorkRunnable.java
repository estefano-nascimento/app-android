package androidx.work.impl.utils;

import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;

/* JADX INFO: loaded from: classes2.dex */
public class StartWorkRunnable implements Runnable {
    private WorkerParameters.RuntimeExtras ColorUtilsCompanion;
    private String FlutterError;
    private WorkManagerImpl IsEnabledMessage;

    public StartWorkRunnable(WorkManagerImpl workManagerImpl, String str, WorkerParameters.RuntimeExtras runtimeExtras) {
        this.IsEnabledMessage = workManagerImpl;
        this.FlutterError = str;
        this.ColorUtilsCompanion = runtimeExtras;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.IsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion(this.FlutterError, this.ColorUtilsCompanion);
    }
}
