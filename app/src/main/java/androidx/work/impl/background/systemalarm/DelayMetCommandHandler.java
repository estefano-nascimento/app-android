package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.utils.WorkTimer;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DelayMetCommandHandler implements WorkConstraintsCallback, ExecutionListener, WorkTimer.TimeLimitExceededListener {
    private static final String ToggleMessage = Logger.ColorUtilsCompanion("DelayMetCommandHandler");
    final int ColorUtils;
    final SystemAlarmDispatcher ColorUtilsCompanion;
    PowerManager.WakeLock FlutterError;
    final Context IsEnabledMessageCompanion;
    final WorkConstraintsTracker Messages_gKt;
    final String WakelockPlusApiCompanion;
    boolean IsEnabledMessage = false;
    private int WakelockPlusApi = 0;
    private final Object ToggleMessageCompanion = new Object();

    DelayMetCommandHandler(Context context, int i, String str, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.IsEnabledMessageCompanion = context;
        this.ColorUtils = i;
        this.ColorUtilsCompanion = systemAlarmDispatcher;
        this.WakelockPlusApiCompanion = str;
        this.Messages_gKt = new WorkConstraintsTracker(context, systemAlarmDispatcher.ToggleMessage, this);
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void FlutterError(List<String> list) {
        if (list.contains(this.WakelockPlusApiCompanion)) {
            synchronized (this.ToggleMessageCompanion) {
                if (this.WakelockPlusApi == 0) {
                    this.WakelockPlusApi = 1;
                    Logger.FlutterError();
                    if (this.ColorUtilsCompanion.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, null)) {
                        this.ColorUtilsCompanion.ArtificialStackFrames.FlutterError(this.WakelockPlusApiCompanion, this);
                    } else {
                        ColorUtils();
                    }
                } else {
                    Logger.FlutterError();
                }
            }
        }
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void FlutterError(String str, boolean z) {
        Logger.FlutterError();
        Boolean.valueOf(z);
        ColorUtils();
        if (z) {
            Intent intentIsEnabledMessageCompanion = CommandHandler.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion);
            SystemAlarmDispatcher systemAlarmDispatcher = this.ColorUtilsCompanion;
            systemAlarmDispatcher.WakelockPlusApi.post(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, intentIsEnabledMessageCompanion, this.ColorUtils));
        }
        if (this.IsEnabledMessage) {
            Intent intentColorUtilsCompanion = CommandHandler.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
            SystemAlarmDispatcher systemAlarmDispatcher2 = this.ColorUtilsCompanion;
            systemAlarmDispatcher2.WakelockPlusApi.post(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher2, intentColorUtilsCompanion, this.ColorUtils));
        }
    }

    @Override // androidx.work.impl.utils.WorkTimer.TimeLimitExceededListener
    public final void IsEnabledMessage(String str) {
        Logger.FlutterError();
        IsEnabledMessage();
    }

    @Override // androidx.work.impl.constraints.WorkConstraintsCallback
    public final void ColorUtilsCompanion(List<String> list) {
        IsEnabledMessage();
    }

    final void IsEnabledMessage() {
        synchronized (this.ToggleMessageCompanion) {
            if (this.WakelockPlusApi < 2) {
                this.WakelockPlusApi = 2;
                Logger.FlutterError();
                Intent intentColorUtils = CommandHandler.ColorUtils(this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion);
                SystemAlarmDispatcher systemAlarmDispatcher = this.ColorUtilsCompanion;
                systemAlarmDispatcher.WakelockPlusApi.post(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher, intentColorUtils, this.ColorUtils));
                if (this.ColorUtilsCompanion.WakelockPlusApiCompanion.ColorUtilsCompanion(this.WakelockPlusApiCompanion)) {
                    Logger.FlutterError();
                    Intent intentIsEnabledMessageCompanion = CommandHandler.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion);
                    SystemAlarmDispatcher systemAlarmDispatcher2 = this.ColorUtilsCompanion;
                    systemAlarmDispatcher2.WakelockPlusApi.post(new SystemAlarmDispatcher.AddRunnable(systemAlarmDispatcher2, intentIsEnabledMessageCompanion, this.ColorUtils));
                } else {
                    Logger.FlutterError();
                }
            } else {
                Logger.FlutterError();
            }
        }
    }

    private void ColorUtils() {
        synchronized (this.ToggleMessageCompanion) {
            this.Messages_gKt.IsEnabledMessageCompanion();
            this.ColorUtilsCompanion.ArtificialStackFrames.ColorUtils(this.WakelockPlusApiCompanion);
            PowerManager.WakeLock wakeLock = this.FlutterError;
            if (wakeLock != null && wakeLock.isHeld()) {
                Logger.FlutterError();
                this.FlutterError.release();
            }
        }
    }
}
