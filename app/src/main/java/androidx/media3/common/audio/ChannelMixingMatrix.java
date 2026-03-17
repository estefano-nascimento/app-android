package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelMixingMatrix {
    final int ColorUtils;
    final int ColorUtilsCompanion;
    final boolean FlutterError;
    private final boolean IsEnabledMessage;
    final float[] IsEnabledMessageCompanion;
    private final boolean ToggleMessageCompanion;

    public static ChannelMixingMatrix FlutterError(int i, int i2) {
        float[] fArrIsEnabledMessageCompanion;
        if (i == i2) {
            fArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
        } else if (i == 1 && i2 == 2) {
            fArrIsEnabledMessageCompanion = new float[]{1.0f, 1.0f};
        } else {
            if (i != 2 || i2 != 1) {
                StringBuilder sb = new StringBuilder("Default channel mixing coefficients for ");
                sb.append(i);
                sb.append("->");
                sb.append(i2);
                sb.append(" are not yet implemented.");
                throw new UnsupportedOperationException(sb.toString());
            }
            fArrIsEnabledMessageCompanion = new float[]{0.5f, 0.5f};
        }
        return new ChannelMixingMatrix(i, i2, fArrIsEnabledMessageCompanion);
    }

    private ChannelMixingMatrix(int i, int i2, float[] fArr) {
        Assertions.FlutterError(i > 0, "Input channel count must be positive.");
        Assertions.FlutterError(i2 > 0, "Output channel count must be positive.");
        Assertions.FlutterError(fArr.length == i * i2, "Coefficient array length is invalid.");
        this.ColorUtils = i;
        this.ColorUtilsCompanion = i2;
        for (int i3 = 0; i3 < fArr.length; i3++) {
            if (fArr[i3] < 0.0f) {
                StringBuilder sb = new StringBuilder("Coefficient at index ");
                sb.append(i3);
                sb.append(" is negative.");
                throw new IllegalArgumentException(sb.toString());
            }
        }
        this.IsEnabledMessageCompanion = fArr;
        boolean z = true;
        boolean z2 = true;
        boolean z3 = true;
        int i4 = 0;
        while (i4 < i) {
            int i5 = 0;
            while (i5 < i2) {
                float f = this.IsEnabledMessageCompanion[(this.ColorUtilsCompanion * i4) + i5];
                boolean z4 = i4 == i5;
                if (f != 1.0f && z4) {
                    z2 = false;
                }
                if (f != 0.0f) {
                    z = false;
                    if (!z4) {
                        z3 = false;
                    }
                }
                i5++;
            }
            i4++;
        }
        this.ToggleMessageCompanion = z;
        boolean z5 = this.ColorUtils == this.ColorUtilsCompanion && z3;
        this.IsEnabledMessage = z5;
        this.FlutterError = z5 && z2;
    }

    private static float[] IsEnabledMessageCompanion(int i) {
        float[] fArr = new float[i * i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[(i * i2) + i2] = 1.0f;
        }
        return fArr;
    }
}
