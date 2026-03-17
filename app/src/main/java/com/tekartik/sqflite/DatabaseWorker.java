package com.tekartik.sqflite;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes10.dex */
class DatabaseWorker {
    private HandlerThread ColorUtils;
    private final String ColorUtilsCompanion;
    Handler FlutterError;
    DatabaseTask IsEnabledMessage;
    protected Runnable IsEnabledMessageCompanion;
    private final int WakelockPlusApi;

    DatabaseWorker(String str, int i) {
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApi = i;
    }

    final void FlutterError(Runnable runnable) {
        synchronized (this) {
            HandlerThread handlerThread = new HandlerThread(this.ColorUtilsCompanion, this.WakelockPlusApi);
            this.ColorUtils = handlerThread;
            handlerThread.start();
            this.FlutterError = new Handler(this.ColorUtils.getLooper());
            this.IsEnabledMessageCompanion = runnable;
        }
    }

    final void ColorUtils() {
        synchronized (this) {
            HandlerThread handlerThread = this.ColorUtils;
            if (handlerThread != null) {
                handlerThread.quit();
                this.ColorUtils = null;
                this.FlutterError = null;
            }
        }
    }

    final Integer IsEnabledMessage() {
        DatabaseDelegate databaseDelegate;
        DatabaseTask databaseTask = this.IsEnabledMessage;
        if (databaseTask == null || (databaseDelegate = databaseTask.IsEnabledMessageCompanion) == null) {
            return null;
        }
        return Integer.valueOf(databaseDelegate.ColorUtils());
    }

    final /* synthetic */ void ColorUtils(DatabaseTask databaseTask) {
        databaseTask.FlutterError.run();
        this.IsEnabledMessage = databaseTask;
        this.IsEnabledMessageCompanion.run();
    }
}
