package com.tencent.could.aicamare;

import android.hardware.Camera;
import com.tencent.could.aicamare.callback.CameraEventListener;

/* JADX INFO: loaded from: classes10.dex */
public class a implements Camera.AutoFocusCallback {
    public final /* synthetic */ d a;

    public a(d dVar) {
        this.a = dVar;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        this.a.e = false;
        d dVar = this.a;
        StringBuilder sb = new StringBuilder("cameraFocus focus: ");
        sb.append(z);
        dVar.a(sb.toString());
        CameraEventListener cameraEventListener = this.a.b;
        if (cameraEventListener != null) {
            cameraEventListener.onAutoFocusSucceed();
        }
    }
}
