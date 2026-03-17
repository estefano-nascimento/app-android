package androidx.work.impl.background.systemalarm;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.Scheduler;
import androidx.work.impl.model.WorkSpec;

/* JADX INFO: loaded from: classes6.dex */
public class SystemAlarmScheduler implements Scheduler {
    private static final String IsEnabledMessage = Logger.ColorUtilsCompanion("SystemAlarmScheduler");
    private final Context ColorUtils;

    @Override // androidx.work.impl.Scheduler
    public final boolean FlutterError() {
        return true;
    }

    @Override // androidx.work.impl.Scheduler
    public final void IsEnabledMessage(WorkSpec... workSpecArr) {
        for (WorkSpec workSpec : workSpecArr) {
            Logger.FlutterError();
            String str = workSpec.id;
            this.ColorUtils.startService(CommandHandler.IsEnabledMessageCompanion(this.ColorUtils, workSpec.id));
        }
    }

    @Override // androidx.work.impl.Scheduler
    public final void IsEnabledMessageCompanion(String str) {
        this.ColorUtils.startService(CommandHandler.ColorUtils(this.ColorUtils, str));
    }
}
