package com.tencent.could.aicamare;

import android.hardware.Camera;
import com.tencent.could.aicamare.callback.CameraEventListener;
import com.tencent.could.aicamare.util.CameraLogger;

/* JADX INFO: loaded from: classes10.dex */
public class b implements Camera.PreviewCallback {
    public final /* synthetic */ Camera a;
    public final /* synthetic */ d b;

    public b(d dVar, Camera camera) {
        this.b = dVar;
        this.a = camera;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (this.a == null) {
            CameraLogger.b("CameraHolderImp", "currentCamera is null!", this.b.c);
            return;
        }
        CameraEventListener cameraEventListener = this.b.b;
        if (cameraEventListener != null) {
            cameraEventListener.onDataFrameCallBack(bArr);
        }
    }
}
