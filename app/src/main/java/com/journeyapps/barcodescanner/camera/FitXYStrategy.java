package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.Size;

/* JADX INFO: loaded from: classes10.dex */
public class FitXYStrategy extends PreviewScalingStrategy {
    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    protected final float IsEnabledMessage(Size size, Size size2) {
        if (size.ColorUtilsCompanion <= 0 || size.IsEnabledMessage <= 0) {
            return 0.0f;
        }
        float f = (size.ColorUtilsCompanion * 1.0f) / size2.ColorUtilsCompanion;
        if (f < 1.0f) {
            f = 1.0f / f;
        }
        float f2 = (size.IsEnabledMessage * 1.0f) / size2.IsEnabledMessage;
        if (f2 < 1.0f) {
            f2 = 1.0f / f2;
        }
        float f3 = (1.0f / f) / f2;
        float f4 = ((size.ColorUtilsCompanion * 1.0f) / size.IsEnabledMessage) / ((size2.ColorUtilsCompanion * 1.0f) / size2.IsEnabledMessage);
        if (f4 < 1.0f) {
            f4 = 1.0f / f4;
        }
        return f3 * (((1.0f / f4) / f4) / f4);
    }

    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    public final Rect FlutterError(Size size, Size size2) {
        return new Rect(0, 0, size2.ColorUtilsCompanion, size2.IsEnabledMessage);
    }
}
