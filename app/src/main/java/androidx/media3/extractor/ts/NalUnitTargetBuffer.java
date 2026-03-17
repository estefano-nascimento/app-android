package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class NalUnitTargetBuffer {
    boolean ColorUtils;
    public byte[] ColorUtilsCompanion;
    public int FlutterError;
    private final int IsEnabledMessage;
    boolean IsEnabledMessageCompanion;

    public NalUnitTargetBuffer(int i) {
        this.IsEnabledMessage = i;
        byte[] bArr = new byte[131];
        this.ColorUtilsCompanion = bArr;
        bArr[2] = 1;
    }

    public final void ColorUtils(int i) {
        Assertions.FlutterError(!this.ColorUtils);
        boolean z = i == this.IsEnabledMessage;
        this.ColorUtils = z;
        if (z) {
            this.FlutterError = 3;
            this.IsEnabledMessageCompanion = false;
        }
    }

    public final void ColorUtils(byte[] bArr, int i, int i2) {
        if (this.ColorUtils) {
            int i3 = i2 - i;
            byte[] bArr2 = this.ColorUtilsCompanion;
            int length = bArr2.length;
            int i4 = this.FlutterError + i3;
            if (length < i4) {
                this.ColorUtilsCompanion = Arrays.copyOf(bArr2, i4 * 2);
            }
            System.arraycopy(bArr, i, this.ColorUtilsCompanion, this.FlutterError, i3);
            this.FlutterError += i3;
        }
    }
}
