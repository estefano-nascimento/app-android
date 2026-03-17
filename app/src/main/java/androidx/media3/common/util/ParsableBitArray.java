package androidx.media3.common.util;

import com.google.errorprone.annotations.CheckReturnValue;

/* JADX INFO: loaded from: classes6.dex */
@CheckReturnValue
public final class ParsableBitArray {
    public byte[] ColorUtils;
    public int ColorUtilsCompanion;
    public int FlutterError;
    public int IsEnabledMessage;

    public ParsableBitArray() {
        this.ColorUtils = Util.ColorUtilsCompanion;
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i) {
        this.ColorUtils = bArr;
        this.ColorUtilsCompanion = i;
    }

    public final void IsEnabledMessageCompanion() {
        int i = this.IsEnabledMessage + 1;
        this.IsEnabledMessage = i;
        if (i == 8) {
            this.IsEnabledMessage = 0;
            this.FlutterError++;
        }
        FlutterError();
    }

    public final void ColorUtils(int i) {
        int i2 = i / 8;
        int i3 = this.FlutterError + i2;
        this.FlutterError = i3;
        int i4 = this.IsEnabledMessage + (i - (i2 * 8));
        this.IsEnabledMessage = i4;
        if (i4 > 7) {
            this.FlutterError = i3 + 1;
            this.IsEnabledMessage = i4 - 8;
        }
        FlutterError();
    }

    public final boolean ColorUtilsCompanion() {
        boolean z = (this.ColorUtils[this.FlutterError] & (128 >> this.IsEnabledMessage)) != 0;
        IsEnabledMessageCompanion();
        return z;
    }

    public final int IsEnabledMessage(int i) {
        int i2;
        if (i == 0) {
            return 0;
        }
        this.IsEnabledMessage += i;
        int i3 = 0;
        while (true) {
            i2 = this.IsEnabledMessage;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.IsEnabledMessage = i4;
            byte[] bArr = this.ColorUtils;
            int i5 = this.FlutterError;
            this.FlutterError = i5 + 1;
            i3 |= (bArr[i5] & 255) << i4;
        }
        byte[] bArr2 = this.ColorUtils;
        int i6 = this.FlutterError;
        byte b = bArr2[i6];
        if (i2 == 8) {
            this.IsEnabledMessage = 0;
            this.FlutterError = i6 + 1;
        }
        FlutterError();
        return ((-1) >>> (32 - i)) & (((b & 255) >> (8 - i2)) | i3);
    }

    public final long FlutterError(int i) {
        if (i <= 32) {
            return Util.WakelockPlusApiCompanionExternalSyntheticLambda1(IsEnabledMessage(i));
        }
        return Util.IsEnabledMessageCompanion(IsEnabledMessage(i - 32), IsEnabledMessage(32));
    }

    public final void ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        int i3 = i2 >> 3;
        while (i < i3) {
            byte[] bArr2 = this.ColorUtils;
            int i4 = this.FlutterError;
            int i5 = i4 + 1;
            this.FlutterError = i5;
            byte b = bArr2[i4];
            int i6 = this.IsEnabledMessage;
            byte b2 = (byte) (b << i6);
            bArr[i] = b2;
            bArr[i] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
            i++;
        }
        int i7 = i2 & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i3] & (255 >> i7));
        bArr[i3] = b3;
        int i8 = this.IsEnabledMessage;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.ColorUtils;
            int i9 = this.FlutterError;
            this.FlutterError = i9 + 1;
            bArr[i3] = (byte) (b3 | ((bArr3[i9] & 255) << i8));
            this.IsEnabledMessage = i8 - 8;
        }
        int i10 = this.IsEnabledMessage + i7;
        this.IsEnabledMessage = i10;
        byte[] bArr4 = this.ColorUtils;
        int i11 = this.FlutterError;
        bArr[i3] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i3]);
        if (i10 == 8) {
            this.IsEnabledMessage = 0;
            this.FlutterError = i11 + 1;
        }
        FlutterError();
    }

    public final void FlutterError(byte[] bArr, int i) {
        Assertions.FlutterError(this.IsEnabledMessage == 0);
        System.arraycopy(this.ColorUtils, this.FlutterError, bArr, 0, i);
        this.FlutterError += i;
        FlutterError();
    }

    public final void IsEnabledMessageCompanion(int i) {
        Assertions.FlutterError(this.IsEnabledMessage == 0);
        this.FlutterError += i;
        FlutterError();
    }

    public final void FlutterError() {
        int i;
        int i2 = this.FlutterError;
        Assertions.FlutterError(i2 >= 0 && (i2 < (i = this.ColorUtilsCompanion) || (i2 == i && this.IsEnabledMessage == 0)));
    }

    public final void FlutterError(ParsableByteArray parsableByteArray) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtilsCompanion;
        this.ColorUtils = bArr;
        this.FlutterError = 0;
        this.IsEnabledMessage = 0;
        this.ColorUtilsCompanion = i;
        int i2 = parsableByteArray.ColorUtils * 8;
        int i3 = i2 / 8;
        this.FlutterError = i3;
        this.IsEnabledMessage = i2 - (i3 * 8);
        FlutterError();
    }
}
