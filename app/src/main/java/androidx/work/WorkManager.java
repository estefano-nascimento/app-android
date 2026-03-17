package androidx.work;

import android.content.Context;
import androidx.work.impl.WorkManagerImpl;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WorkManager {
    public abstract Operation ColorUtils(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, PeriodicWorkRequest periodicWorkRequest);

    public abstract WorkContinuation ColorUtils(List<OneTimeWorkRequest> list);

    public abstract Operation FlutterError(List<? extends WorkRequest> list);

    public abstract ListenableFuture<List<WorkInfo>> FlutterError(String str);

    public abstract Operation IsEnabledMessageCompanion(String str);

    public static WorkManager IsEnabledMessage(Context context) {
        return WorkManagerImpl.FlutterError(context);
    }

    public static void IsEnabledMessage(Context context, Configuration configuration) {
        WorkManagerImpl.IsEnabledMessageCompanion(context, configuration);
    }
}
