package com.journeyapps.barcodescanner.camera;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes10.dex */
public class CameraSurface {
    SurfaceTexture ColorUtils;
    SurfaceHolder FlutterError;

    public CameraSurface(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalArgumentException("surfaceHolder may not be null");
        }
        this.FlutterError = surfaceHolder;
    }

    public CameraSurface(SurfaceTexture surfaceTexture) {
        if (surfaceTexture == null) {
            throw new IllegalArgumentException("surfaceTexture may not be null");
        }
        this.ColorUtils = surfaceTexture;
    }
}
