package androidx.work.impl.constraints.trackers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.Logger;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BroadcastReceiverConstraintTracker<T> extends ConstraintTracker<T> {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("BrdcstRcvrCnstrntTrckr");
    private final BroadcastReceiver ColorUtilsCompanion;

    public abstract IntentFilter ColorUtils();

    public abstract void IsEnabledMessageCompanion(Intent intent);

    public BroadcastReceiverConstraintTracker(Context context, TaskExecutor taskExecutor) {
        super(context, taskExecutor);
        this.ColorUtilsCompanion = new BroadcastReceiver() { // from class: androidx.work.impl.constraints.trackers.BroadcastReceiverConstraintTracker.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent != null) {
                    BroadcastReceiverConstraintTracker.this.IsEnabledMessageCompanion(intent);
                }
            }
        };
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    public final void FlutterError() {
        Logger.FlutterError();
        getClass().getSimpleName();
        this.FlutterError.registerReceiver(this.ColorUtilsCompanion, ColorUtils());
    }

    @Override // androidx.work.impl.constraints.trackers.ConstraintTracker
    public final void IsEnabledMessageCompanion() {
        Logger.FlutterError();
        getClass().getSimpleName();
        this.FlutterError.unregisterReceiver(this.ColorUtilsCompanion);
    }
}
