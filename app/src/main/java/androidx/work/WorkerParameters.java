package androidx.work;

import android.net.Network;
import android.net.Uri;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class WorkerParameters {
    ProgressUpdater ColorUtils;
    public ForegroundUpdater ColorUtilsCompanion;
    Executor FlutterError;
    UUID IsEnabledMessage;
    Data IsEnabledMessageCompanion;
    RuntimeExtras Messages_gKt;
    Set<String> ToggleMessage;
    WorkerFactory ToggleMessageCompanion;
    TaskExecutor WakelockPlusApi;
    int WakelockPlusApiCompanion;

    public static class RuntimeExtras {
        public Network ColorUtils;
        public List<String> ColorUtilsCompanion = Collections.emptyList();
        public List<Uri> IsEnabledMessage = Collections.emptyList();
    }

    public WorkerParameters(UUID uuid, Data data, Collection<String> collection, RuntimeExtras runtimeExtras, int i, Executor executor, TaskExecutor taskExecutor, WorkerFactory workerFactory, ProgressUpdater progressUpdater, ForegroundUpdater foregroundUpdater) {
        this.IsEnabledMessage = uuid;
        this.IsEnabledMessageCompanion = data;
        this.ToggleMessage = new HashSet(collection);
        this.Messages_gKt = runtimeExtras;
        this.WakelockPlusApiCompanion = i;
        this.FlutterError = executor;
        this.WakelockPlusApi = taskExecutor;
        this.ToggleMessageCompanion = workerFactory;
        this.ColorUtils = progressUpdater;
        this.ColorUtilsCompanion = foregroundUpdater;
    }
}
