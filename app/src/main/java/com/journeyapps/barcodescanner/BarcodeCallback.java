package com.journeyapps.barcodescanner;

import com.google.zxing.ResultPoint;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public interface BarcodeCallback {
    void ColorUtilsCompanion(List<ResultPoint> list);

    void IsEnabledMessage(BarcodeResult barcodeResult);
}
