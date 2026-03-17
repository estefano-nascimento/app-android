package com.tekartik.sqflite;

import android.os.Handler;
import android.os.HandlerThread;
import com.tekartik.sqflite.DatabaseWorkerPool;

/* JADX INFO: loaded from: classes10.dex */
class SingleDatabaseWorkerPoolImpl implements DatabaseWorkerPool {
    final String ColorUtils;
    final int ColorUtilsCompanion;
    private HandlerThread FlutterError;
    private Handler IsEnabledMessage;

    SingleDatabaseWorkerPoolImpl(String str, int i) {
        this.ColorUtils = str;
        this.ColorUtilsCompanion = i;
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final void FlutterError() {
        HandlerThread handlerThread = new HandlerThread(this.ColorUtils, this.ColorUtilsCompanion);
        this.FlutterError = handlerThread;
        handlerThread.start();
        this.IsEnabledMessage = new Handler(this.FlutterError.getLooper());
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final void IsEnabledMessage() {
        HandlerThread handlerThread = this.FlutterError;
        if (handlerThread != null) {
            handlerThread.quit();
            this.FlutterError = null;
            this.IsEnabledMessage = null;
        }
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final void FlutterError(DatabaseTask databaseTask) {
        this.IsEnabledMessage.post(databaseTask.FlutterError);
    }

    @Override // com.tekartik.sqflite.DatabaseWorkerPool
    public final /* synthetic */ void ColorUtilsCompanion(Database database, Runnable runnable) {
        DatabaseWorkerPool.CC.FlutterError(this, database, runnable);
    }
}
