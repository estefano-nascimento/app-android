package com.journeyapps.barcodescanner;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes10.dex */
public class RotationListener {
    RotationCallback ColorUtils;
    OrientationEventListener ColorUtilsCompanion;
    WindowManager FlutterError;
    private int IsEnabledMessage;

    public final void ColorUtils(Context context, RotationCallback rotationCallback) {
        OrientationEventListener orientationEventListener = this.ColorUtilsCompanion;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.ColorUtilsCompanion = null;
        this.FlutterError = null;
        this.ColorUtils = null;
        Context applicationContext = context.getApplicationContext();
        this.ColorUtils = rotationCallback;
        this.FlutterError = (WindowManager) applicationContext.getSystemService("window");
        OrientationEventListener orientationEventListener2 = new OrientationEventListener(applicationContext) { // from class: com.journeyapps.barcodescanner.RotationListener.1
            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int rotation;
                WindowManager windowManager = RotationListener.this.FlutterError;
                RotationCallback rotationCallback2 = RotationListener.this.ColorUtils;
                if (RotationListener.this.FlutterError == null || rotationCallback2 == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == RotationListener.this.IsEnabledMessage) {
                    return;
                }
                RotationListener.this.IsEnabledMessage = rotation;
                rotationCallback2.FlutterError();
            }
        };
        this.ColorUtilsCompanion = orientationEventListener2;
        orientationEventListener2.enable();
        this.IsEnabledMessage = this.FlutterError.getDefaultDisplay().getRotation();
    }
}
