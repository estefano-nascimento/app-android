package br.com.topaz.heartbeat.websocket;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.ResultReceiver;

/* JADX INFO: loaded from: classes2.dex */
public class WebSocketAppCloseService extends Service {
    public static final int RESULT_REMOVE_THREAD = 1;
    public static final int RESULT_TASK_REMOVED = 0;
    private ResultReceiver receiver;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        synchronized (this) {
            ResultReceiver resultReceiver = this.receiver;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
                this.receiver = null;
            }
            stopSelf();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this) {
            if (intent != null) {
                if (intent.hasExtra("rr")) {
                    ResultReceiver resultReceiver = this.receiver;
                    if (resultReceiver != null) {
                        resultReceiver.send(1, null);
                    }
                    this.receiver = (ResultReceiver) (Build.VERSION.SDK_INT >= 33 ? intent.getParcelableExtra("rr", ResultReceiver.class) : intent.getParcelableExtra("rr"));
                }
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public void onDestroy() {
        synchronized (this) {
            super.onDestroy();
            this.receiver = null;
        }
    }
}
