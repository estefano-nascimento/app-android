package androidx.media3.container;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public final class ParsableNalUnitBitArray {
    public int ColorUtils;
    public int ColorUtilsCompanion;
    public byte[] FlutterError;
    public int IsEnabledMessageCompanion = 0;

    public ParsableNalUnitBitArray(byte[] bArr, int i, int i2) {
        this.FlutterError = bArr;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        ColorUtils();
    }

    public final void IsEnabledMessage() {
        int i = this.IsEnabledMessageCompanion + 1;
        this.IsEnabledMessageCompanion = i;
        if (i == 8) {
            this.IsEnabledMessageCompanion = 0;
            int i2 = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = i2 + (IsEnabledMessageCompanion(i2 + 1) ? 2 : 1);
        }
        ColorUtils();
    }

    public final void ColorUtilsCompanion(int i) {
        int i2 = this.ColorUtilsCompanion;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.ColorUtilsCompanion = i4;
        int i5 = this.IsEnabledMessageCompanion + (i - (i3 * 8));
        this.IsEnabledMessageCompanion = i5;
        if (i5 > 7) {
            this.ColorUtilsCompanion = i4 + 1;
            this.IsEnabledMessageCompanion = i5 - 8;
        }
        while (true) {
            int i6 = i2 + 1;
            if (i6 <= this.ColorUtilsCompanion) {
                if (IsEnabledMessageCompanion(i6)) {
                    this.ColorUtilsCompanion++;
                    i2 += 3;
                } else {
                    i2 = i6;
                }
            } else {
                ColorUtils();
                return;
            }
        }
    }

    public final boolean FlutterError(int i) {
        int i2 = this.ColorUtilsCompanion;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.IsEnabledMessageCompanion + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            int i6 = i2 + 1;
            if (i6 > i4 || i4 >= this.ColorUtils) {
                break;
            }
            if (IsEnabledMessageCompanion(i6)) {
                i4++;
                i2 += 3;
            } else {
                i2 = i6;
            }
        }
        int i7 = this.ColorUtils;
        if (i4 >= i7) {
            return i4 == i7 && i5 == 0;
        }
        return true;
    }

    public final boolean FlutterError() {
        boolean z = (this.FlutterError[this.ColorUtilsCompanion] & (128 >> this.IsEnabledMessageCompanion)) != 0;
        IsEnabledMessage();
        return z;
    }

    public final int ColorUtils(int i) {
        int i2;
        this.IsEnabledMessageCompanion += i;
        int i3 = 0;
        while (true) {
            i2 = this.IsEnabledMessageCompanion;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.IsEnabledMessageCompanion = i4;
            byte[] bArr = this.FlutterError;
            int i5 = this.ColorUtilsCompanion;
            i3 |= (bArr[i5] & 255) << i4;
            if (IsEnabledMessageCompanion(i5 + 1)) {
                i = 2;
            }
            this.ColorUtilsCompanion = i5 + i;
        }
        byte[] bArr2 = this.FlutterError;
        int i6 = this.ColorUtilsCompanion;
        byte b = bArr2[i6];
        if (i2 == 8) {
            this.IsEnabledMessageCompanion = 0;
            this.ColorUtilsCompanion = i6 + (IsEnabledMessageCompanion(i6 + 1) ? 2 : 1);
        }
        ColorUtils();
        return ((-1) >>> (32 - i)) & (((b & 255) >> (8 - i2)) | i3);
    }

    public final boolean IsEnabledMessageCompanion() {
        int i = this.ColorUtilsCompanion;
        int i2 = this.IsEnabledMessageCompanion;
        int i3 = 0;
        while (this.ColorUtilsCompanion < this.ColorUtils && !FlutterError()) {
            i3++;
        }
        boolean z = this.ColorUtilsCompanion == this.ColorUtils;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        return !z && FlutterError((i3 * 2) + 1);
    }

    public final int ColorUtilsCompanion() {
        int i = 0;
        while (!FlutterError()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? ColorUtils(i) : 0);
    }

    private boolean IsEnabledMessageCompanion(int i) {
        if (2 <= i && i < this.ColorUtils) {
            byte[] bArr = this.FlutterError;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void ColorUtils() {
        int i;
        int i2 = this.ColorUtilsCompanion;
        Assertions.FlutterError(i2 >= 0 && (i2 < (i = this.ColorUtils) || (i2 == i && this.IsEnabledMessageCompanion == 0)));
    }
}
