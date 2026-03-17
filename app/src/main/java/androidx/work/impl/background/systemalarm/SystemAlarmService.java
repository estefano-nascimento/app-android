package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.view.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.SystemAlarmDispatcher;
import androidx.work.impl.utils.WakeLocks;

/* JADX INFO: loaded from: classes6.dex */
public class SystemAlarmService extends LifecycleService implements SystemAlarmDispatcher.CommandsCompletedListener {
    private static final String IsEnabledMessageCompanion = Logger.ColorUtilsCompanion("SystemAlarmService");
    private SystemAlarmDispatcher ColorUtilsCompanion;
    private boolean IsEnabledMessage;

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        IsEnabledMessageCompanion();
        this.IsEnabledMessage = false;
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.IsEnabledMessage = true;
        this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.IsEnabledMessage) {
            Logger.FlutterError();
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            IsEnabledMessageCompanion();
            this.IsEnabledMessage = false;
        }
        if (intent == null) {
            return 3;
        }
        this.ColorUtilsCompanion.FlutterError(intent, i2);
        return 3;
    }

    @Override // androidx.work.impl.background.systemalarm.SystemAlarmDispatcher.CommandsCompletedListener
    public final void IsEnabledMessage() {
        this.IsEnabledMessage = true;
        Logger.FlutterError();
        WakeLocks.IsEnabledMessageCompanion();
        stopSelf();
    }

    private void IsEnabledMessageCompanion() {
        SystemAlarmDispatcher systemAlarmDispatcher = new SystemAlarmDispatcher(this);
        this.ColorUtilsCompanion = systemAlarmDispatcher;
        if (systemAlarmDispatcher.IsEnabledMessage != null) {
            Logger.FlutterError();
        } else {
            systemAlarmDispatcher.IsEnabledMessage = this;
        }
    }

    @Override // androidx.view.LifecycleService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
