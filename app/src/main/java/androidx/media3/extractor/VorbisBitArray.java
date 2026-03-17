package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public final class VorbisBitArray {
    int ColorUtilsCompanion;
    private final byte[] FlutterError;
    int IsEnabledMessage;
    private final int IsEnabledMessageCompanion;

    public VorbisBitArray(byte[] bArr) {
        this.FlutterError = bArr;
        this.IsEnabledMessageCompanion = bArr.length;
    }

    public final boolean ColorUtilsCompanion() {
        boolean z = (((this.FlutterError[this.IsEnabledMessage] & 255) >> this.ColorUtilsCompanion) & 1) == 1;
        ColorUtils(1);
        return z;
    }

    public final int IsEnabledMessage(int i) {
        int i2 = this.IsEnabledMessage;
        int iMin = Math.min(i, 8 - this.ColorUtilsCompanion);
        int i3 = i2 + 1;
        int i4 = ((this.FlutterError[i2] & 255) >> this.ColorUtilsCompanion) & (255 >> (8 - iMin));
        while (iMin < i) {
            i4 |= (this.FlutterError[i3] & 255) << iMin;
            iMin += 8;
            i3++;
        }
        ColorUtils(i);
        return ((-1) >>> (32 - i)) & i4;
    }

    public final void ColorUtils(int i) {
        int i2 = i / 8;
        int i3 = this.IsEnabledMessage + i2;
        this.IsEnabledMessage = i3;
        int i4 = this.ColorUtilsCompanion + (i - (i2 * 8));
        this.ColorUtilsCompanion = i4;
        if (i4 > 7) {
            this.IsEnabledMessage = i3 + 1;
            this.ColorUtilsCompanion = i4 - 8;
        }
        IsEnabledMessage();
    }

    private void IsEnabledMessage() {
        int i;
        int i2 = this.IsEnabledMessage;
        Assertions.FlutterError(i2 >= 0 && (i2 < (i = this.IsEnabledMessageCompanion) || (i2 == i && this.ColorUtilsCompanion == 0)));
    }
}
