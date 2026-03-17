package com.journeyapps.barcodescanner;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes10.dex */
public class SourceData {
    int ColorUtils;
    Rect ColorUtilsCompanion;
    RawImageData FlutterError;
    int IsEnabledMessage;
    public boolean IsEnabledMessageCompanion;
    int Messages_gKt = 1;

    public SourceData(byte[] bArr, int i, int i2, int i3, int i4) {
        this.FlutterError = new RawImageData(bArr, i, i2);
        this.IsEnabledMessage = i4;
        this.ColorUtils = i3;
        if (i * i2 <= bArr.length) {
            return;
        }
        StringBuilder sb = new StringBuilder("Image data does not match the resolution. ");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append(" > ");
        sb.append(bArr.length);
        throw new IllegalArgumentException(sb.toString());
    }
}
