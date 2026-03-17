package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class CommandHandler implements ExecutionListener {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("CommandHandler");
    final Context ColorUtilsCompanion;
    final Map<String, ExecutionListener> ColorUtils = new HashMap();
    final Object IsEnabledMessageCompanion = new Object();

    static Intent IsEnabledMessageCompanion(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_SCHEDULE_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    static Intent FlutterError(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    static Intent ColorUtils(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    static Intent ColorUtilsCompanion(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_CONSTRAINTS_CHANGED");
        return intent;
    }

    static Intent IsEnabledMessageCompanion(Context context, String str, boolean z) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z);
        return intent;
    }

    CommandHandler(Context context) {
        this.ColorUtilsCompanion = context;
    }

    @Override // androidx.work.impl.ExecutionListener
    public final void FlutterError(String str, boolean z) {
        synchronized (this.IsEnabledMessageCompanion) {
            ExecutionListener executionListenerRemove = this.ColorUtils.remove(str);
            if (executionListenerRemove != null) {
                executionListenerRemove.FlutterError(str, z);
            }
        }
    }

    final boolean FlutterError() {
        boolean zIsEmpty;
        synchronized (this.IsEnabledMessageCompanion) {
            zIsEmpty = this.ColorUtils.isEmpty();
        }
        return !zIsEmpty;
    }
}
