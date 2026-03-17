package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.view.LifecycleService;
import androidx.work.Logger;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.CancelWorkRunnable;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class SystemForegroundService extends LifecycleService implements SystemForegroundDispatcher.Callback {
    private static final String ColorUtils = Logger.ColorUtilsCompanion("SystemFgService");
    private static SystemForegroundService FlutterError = null;
    SystemForegroundDispatcher ColorUtilsCompanion;
    private Handler IsEnabledMessage;
    NotificationManager IsEnabledMessageCompanion;
    private boolean WakelockPlusApiCompanion;

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        FlutterError = this;
        ColorUtils();
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.WakelockPlusApiCompanion) {
            Logger.FlutterError();
            this.ColorUtilsCompanion.ColorUtilsCompanion();
            ColorUtils();
            this.WakelockPlusApiCompanion = false;
        }
        if (intent == null) {
            return 3;
        }
        final SystemForegroundDispatcher systemForegroundDispatcher = this.ColorUtilsCompanion;
        String action = intent.getAction();
        if (!"ACTION_START_FOREGROUND".equals(action)) {
            if ("ACTION_NOTIFY".equals(action)) {
                systemForegroundDispatcher.FlutterError(intent);
                return 3;
            }
            if (!"ACTION_CANCEL_WORK".equals(action)) {
                if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                    return 3;
                }
                Logger.FlutterError();
                SystemForegroundDispatcher.Callback callback = systemForegroundDispatcher.FlutterError;
                if (callback == null) {
                    return 3;
                }
                callback.IsEnabledMessageCompanion();
                return 3;
            }
            Logger.FlutterError();
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            WorkManagerImpl workManagerImpl = systemForegroundDispatcher.ToggleMessageCompanion;
            CancelWorkRunnable cancelWorkRunnableFlutterError = CancelWorkRunnable.FlutterError(UUID.fromString(stringExtra), workManagerImpl);
            workManagerImpl.ToggleMessageCompanion.IsEnabledMessageCompanion(cancelWorkRunnableFlutterError);
            OperationImpl operationImpl = cancelWorkRunnableFlutterError.IsEnabledMessage;
            return 3;
        }
        Logger.FlutterError();
        final String stringExtra2 = intent.getStringExtra("KEY_WORKSPEC_ID");
        final WorkDatabase workDatabase = systemForegroundDispatcher.ToggleMessageCompanion.WakelockPlusApi;
        systemForegroundDispatcher.WakelockPlusApi.IsEnabledMessageCompanion(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundDispatcher.1
            final /* synthetic */ WorkDatabase IsEnabledMessage;
            final /* synthetic */ String IsEnabledMessageCompanion;

            AnonymousClass1(final WorkDatabase workDatabase2, final String stringExtra22) {
                workDatabase = workDatabase2;
                str = stringExtra22;
            }

            @Override // java.lang.Runnable
            public void run() {
                WorkSpec workSpec = workDatabase.WakelockPlusApiCompanionExternalSyntheticLambda1().getWorkSpec(str);
                if (workSpec == null || !workSpec.hasConstraints()) {
                    return;
                }
                synchronized (SystemForegroundDispatcher.this.WakelockPlusApiCompanion) {
                    SystemForegroundDispatcher.this.ToggleMessage.put(str, workSpec);
                    SystemForegroundDispatcher.this.Messages_gKt.add(workSpec);
                    SystemForegroundDispatcher.this.ColorUtils.ColorUtils(SystemForegroundDispatcher.this.Messages_gKt);
                }
            }
        });
        systemForegroundDispatcher.FlutterError(intent);
        return 3;
    }

    @Override // androidx.view.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    private void ColorUtils() {
        this.IsEnabledMessage = new Handler(Looper.getMainLooper());
        this.IsEnabledMessageCompanion = (NotificationManager) getApplicationContext().getSystemService("notification");
        SystemForegroundDispatcher systemForegroundDispatcher = new SystemForegroundDispatcher(getApplicationContext());
        this.ColorUtilsCompanion = systemForegroundDispatcher;
        if (systemForegroundDispatcher.FlutterError != null) {
            Logger.FlutterError();
        } else {
            systemForegroundDispatcher.FlutterError = this;
        }
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public final void IsEnabledMessageCompanion() {
        this.WakelockPlusApiCompanion = true;
        Logger.FlutterError();
        if (Build.VERSION.SDK_INT >= 26) {
            stopForeground(true);
        }
        FlutterError = null;
        stopSelf();
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public final void IsEnabledMessage(final int i, final int i2, final Notification notification) {
        this.IsEnabledMessage.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT < 29) {
                    SystemForegroundService.this.startForeground(i, notification);
                } else {
                    SystemForegroundService.this.startForeground(i, notification, i2);
                }
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public final void IsEnabledMessage(final int i, final Notification notification) {
        this.IsEnabledMessage.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.2
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.IsEnabledMessageCompanion.notify(i, notification);
            }
        });
    }

    @Override // androidx.work.impl.foreground.SystemForegroundDispatcher.Callback
    public final void FlutterError(final int i) {
        this.IsEnabledMessage.post(new Runnable() { // from class: androidx.work.impl.foreground.SystemForegroundService.3
            @Override // java.lang.Runnable
            public void run() {
                SystemForegroundService.this.IsEnabledMessageCompanion.cancel(i);
            }
        });
    }

    @Override // androidx.view.LifecycleService, android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }
}
