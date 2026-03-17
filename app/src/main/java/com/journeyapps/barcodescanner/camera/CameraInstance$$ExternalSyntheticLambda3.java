package com.journeyapps.barcodescanner.camera;

import android.hardware.Camera;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class CameraInstance$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ PreviewCallback ColorUtils;
    public final /* synthetic */ CameraInstance IsEnabledMessageCompanion;

    @Override // java.lang.Runnable
    public final void run() {
        final CameraInstance cameraInstance = this.IsEnabledMessageCompanion;
        final PreviewCallback previewCallback = this.ColorUtils;
        if (cameraInstance.ToggleMessage) {
            CameraThread cameraThread = cameraInstance.ColorUtilsCompanion;
            Runnable runnable = new Runnable() { // from class: com.journeyapps.barcodescanner.camera.CameraInstance$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    CameraInstance cameraInstance2 = cameraInstance;
                    PreviewCallback previewCallback2 = previewCallback;
                    CameraManager cameraManager = cameraInstance2.IsEnabledMessageCompanion;
                    Camera camera = cameraManager.IsEnabledMessageCompanion;
                    if (camera == null || !cameraManager.WakelockPlusApiCompanion) {
                        return;
                    }
                    cameraManager.FlutterError.IsEnabledMessageCompanion = previewCallback2;
                    camera.setOneShotPreviewCallback(cameraManager.FlutterError);
                }
            };
            synchronized (cameraThread.ColorUtils) {
                cameraThread.IsEnabledMessage();
                cameraThread.FlutterError.post(runnable);
            }
        }
    }

    public /* synthetic */ CameraInstance$$ExternalSyntheticLambda3(CameraInstance cameraInstance, PreviewCallback previewCallback) {
        this.IsEnabledMessageCompanion = cameraInstance;
        this.ColorUtils = previewCallback;
    }
}
