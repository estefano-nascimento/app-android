package com.journeyapps.barcodescanner.camera;

import android.graphics.Rect;
import com.journeyapps.barcodescanner.Size;

/* JADX INFO: loaded from: classes10.dex */
public class FitCenterStrategy extends PreviewScalingStrategy {
    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    protected final float IsEnabledMessage(Size size, Size size2) {
        if (size.ColorUtilsCompanion <= 0 || size.IsEnabledMessage <= 0) {
            return 0.0f;
        }
        Size sizeColorUtils = size.ColorUtils(size2);
        float fPow = (sizeColorUtils.ColorUtilsCompanion * 1.0f) / size.ColorUtilsCompanion;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f = ((size2.ColorUtilsCompanion * 1.0f) / sizeColorUtils.ColorUtilsCompanion) * ((size2.IsEnabledMessage * 1.0f) / sizeColorUtils.IsEnabledMessage);
        return fPow * (((1.0f / f) / f) / f);
    }

    @Override // com.journeyapps.barcodescanner.camera.PreviewScalingStrategy
    public final Rect FlutterError(Size size, Size size2) {
        Size sizeColorUtils = size.ColorUtils(size2);
        int i = (sizeColorUtils.ColorUtilsCompanion - size2.ColorUtilsCompanion) / 2;
        int i2 = (sizeColorUtils.IsEnabledMessage - size2.IsEnabledMessage) / 2;
        return new Rect(-i, -i2, sizeColorUtils.ColorUtilsCompanion - i, sizeColorUtils.IsEnabledMessage - i2);
    }
}
