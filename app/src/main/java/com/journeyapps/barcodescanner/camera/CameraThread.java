package com.journeyapps.barcodescanner.camera;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes10.dex */
public class CameraThread {
    private static CameraThread ColorUtilsCompanion;
    public Handler FlutterError;
    HandlerThread IsEnabledMessageCompanion;
    int IsEnabledMessage = 0;
    public final Object ColorUtils = new Object();

    public static CameraThread ColorUtils() {
        if (ColorUtilsCompanion == null) {
            ColorUtilsCompanion = new CameraThread();
        }
        return ColorUtilsCompanion;
    }

    private CameraThread() {
    }

    public final void IsEnabledMessage() {
        synchronized (this.ColorUtils) {
            if (this.FlutterError == null) {
                if (this.IsEnabledMessage <= 0) {
                    throw new IllegalStateException("CameraThread is not open");
                }
                HandlerThread handlerThread = new HandlerThread("CameraThread");
                this.IsEnabledMessageCompanion = handlerThread;
                handlerThread.start();
                this.FlutterError = new Handler(this.IsEnabledMessageCompanion.getLooper());
            }
        }
    }
}
