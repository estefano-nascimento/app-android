package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* JADX INFO: loaded from: classes6.dex */
public final class CeaUtil {
    public static void IsEnabledMessageCompanion(long j, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        byte b = bArr[i];
        if ((b & SignedBytes.MAX_POWER_OF_TWO) != 0) {
            parsableByteArray.IsEnabledMessageCompanion(1);
            int i2 = (b & Ascii.US) * 3;
            int i3 = parsableByteArray.ColorUtils;
            for (TrackOutput trackOutput : trackOutputArr) {
                Assertions.ColorUtilsCompanion(i3 >= 0 && i3 <= parsableByteArray.ColorUtilsCompanion);
                parsableByteArray.ColorUtils = i3;
                trackOutput.FlutterError(parsableByteArray, i2);
                Assertions.FlutterError(j != C.TIME_UNSET);
                trackOutput.ColorUtilsCompanion(j, 1, i2, 0, null);
            }
        }
    }

    private CeaUtil() {
    }

    public static void ColorUtilsCompanion(long j, ParsableByteArray parsableByteArray, TrackOutput[] trackOutputArr) {
        int i;
        while (true) {
            boolean z = true;
            if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
                    i = -1;
                    break;
                }
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i3 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i3 + 1;
                int i4 = bArr[i3] & 255;
                i2 += i4;
                if (i4 != 255) {
                    i = i2;
                    break;
                }
            }
            int i5 = 0;
            while (true) {
                if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
                    i5 = -1;
                    break;
                }
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i6 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i6 + 1;
                int i7 = bArr2[i6] & 255;
                i5 += i7;
                if (i7 != 255) {
                    break;
                }
            }
            int i8 = parsableByteArray.ColorUtils + i5;
            if (i5 == -1 || i5 > parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils) {
                Log.ColorUtils("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i8 = parsableByteArray.ColorUtilsCompanion;
            } else if (i == 4 && i5 >= 8) {
                byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                int i9 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i9 + 1;
                int i10 = bArr3[i9] & 255;
                int i_CREATION = parsableByteArray._CREATION();
                int iFlutterError = i_CREATION == 49 ? parsableByteArray.FlutterError() : 0;
                byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                int i11 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i11 + 1;
                int i12 = 255 & bArr4[i11];
                if (i_CREATION == 47) {
                    parsableByteArray.IsEnabledMessageCompanion(1);
                }
                boolean z2 = i10 == 181 && (i_CREATION == 49 || i_CREATION == 47) && i12 == 3;
                if (i_CREATION == 49) {
                    z2 &= iFlutterError == 1195456820;
                }
                if (z2) {
                    IsEnabledMessageCompanion(j, parsableByteArray, trackOutputArr);
                }
            }
            if (i8 < 0 || i8 > parsableByteArray.ColorUtilsCompanion) {
                z = false;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtils = i8;
        }
    }
}
