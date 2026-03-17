package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class Trackers {
    private static Trackers ColorUtils;
    public NetworkStateTracker ColorUtilsCompanion;
    public BatteryChargingTracker FlutterError;
    public BatteryNotLowTracker IsEnabledMessage;
    public StorageNotLowTracker IsEnabledMessageCompanion;

    public static Trackers IsEnabledMessageCompanion(Context context, TaskExecutor taskExecutor) {
        Trackers trackers;
        synchronized (Trackers.class) {
            if (ColorUtils == null) {
                ColorUtils = new Trackers(context, taskExecutor);
            }
            trackers = ColorUtils;
        }
        return trackers;
    }

    private Trackers(Context context, TaskExecutor taskExecutor) {
        Context applicationContext = context.getApplicationContext();
        this.FlutterError = new BatteryChargingTracker(applicationContext, taskExecutor);
        this.IsEnabledMessage = new BatteryNotLowTracker(applicationContext, taskExecutor);
        this.ColorUtilsCompanion = new NetworkStateTracker(applicationContext, taskExecutor);
        this.IsEnabledMessageCompanion = new StorageNotLowTracker(applicationContext, taskExecutor);
    }
}
