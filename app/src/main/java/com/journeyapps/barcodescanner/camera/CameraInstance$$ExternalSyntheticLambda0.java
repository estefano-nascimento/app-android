package com.journeyapps.barcodescanner.camera;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class CameraInstance$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ CameraInstance FlutterError;
    public final /* synthetic */ CameraParametersCallback IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        CameraInstance cameraInstance = this.FlutterError;
        CameraParametersCallback cameraParametersCallback = this.IsEnabledMessageCompanion;
        Camera camera = cameraInstance.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
        if (camera != null) {
            try {
                camera.getParameters();
                camera.setParameters(cameraParametersCallback.IsEnabledMessageCompanion());
            } catch (RuntimeException unused) {
            }
        }
    }
}
