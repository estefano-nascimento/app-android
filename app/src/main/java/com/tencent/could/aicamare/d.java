package com.tencent.could.aicamare;

import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.Camera;
import com.tencent.could.aicamare.callback.CameraEventListener;
import com.tencent.could.aicamare.callback.CameraLoggerCallBack;
import com.tencent.could.aicamare.entity.CameraConfig;
import com.tencent.could.aicamare.util.CameraLogger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class d {
    public com.tencent.could.aicamare.entity.a a = new com.tencent.could.aicamare.entity.a();
    public CameraEventListener b;
    public CameraLoggerCallBack c;
    public CameraConfig d;
    public volatile boolean e;
    public WeakReference<Context> f;

    public void b(String str) {
        CameraLogger.b("CameraHolderImp", str, this.c);
    }

    public boolean a(Camera camera) {
        if (!this.d.isByteDataBuffer()) {
            camera.setPreviewCallback(new b(this, camera));
            return true;
        }
        camera.setPreviewCallbackWithBuffer(new c(this, camera));
        Camera.Size size = this.a.d;
        if (size != null) {
            camera.addCallbackBuffer(new byte[((size.width * size.height) * ImageFormat.getBitsPerPixel(17)) / 8]);
            return true;
        }
        a(3, "current size is null");
        CameraLogger.b("CameraHolderImp", "start Preview buffer happen error!", this.c);
        return false;
    }

    public void a(String str) {
        CameraLogger.a("CameraHolderImp", str, this.c);
    }

    public void a(Context context) {
        if (context == null) {
            CameraLogger.b("CameraHolderImp", "set context input a null", this.c);
            return;
        }
        WeakReference<Context> weakReference = this.f;
        if ((weakReference == null ? null : weakReference.get()) == null) {
            this.f = new WeakReference<>(context);
        }
    }

    public final void a(int i, String str) {
        CameraEventListener cameraEventListener = this.b;
        if (cameraEventListener != null) {
            cameraEventListener.onEventError(i, str);
            return;
        }
        StringBuilder sb = new StringBuilder("sendEventError, code: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(str);
        b(sb.toString());
    }
}
