package com.journeyapps.barcodescanner.camera;

import com.journeyapps.barcodescanner.Size;

/* JADX INFO: loaded from: classes10.dex */
public class DisplayConfiguration {
    public Size ColorUtilsCompanion;
    int FlutterError;
    private boolean IsEnabledMessageCompanion = false;
    public PreviewScalingStrategy IsEnabledMessage = new FitCenterStrategy();

    public DisplayConfiguration(int i, Size size) {
        this.FlutterError = i;
        this.ColorUtilsCompanion = size;
    }
}
