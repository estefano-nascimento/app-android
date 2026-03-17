package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.constraints.WorkConstraintsTracker;

/* JADX INFO: loaded from: classes6.dex */
class ConstraintsCommandHandler {
    private static final String ColorUtils = Logger.ColorUtilsCompanion("ConstraintsCmdHandler");
    final int ColorUtilsCompanion;
    final SystemAlarmDispatcher FlutterError;
    final WorkConstraintsTracker IsEnabledMessage;
    final Context IsEnabledMessageCompanion;

    ConstraintsCommandHandler(Context context, int i, SystemAlarmDispatcher systemAlarmDispatcher) {
        this.IsEnabledMessageCompanion = context;
        this.ColorUtilsCompanion = i;
        this.FlutterError = systemAlarmDispatcher;
        this.IsEnabledMessage = new WorkConstraintsTracker(context, systemAlarmDispatcher.ToggleMessage, null);
    }
}
