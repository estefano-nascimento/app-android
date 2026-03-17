package androidx.media3.extractor.ts;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class TsUtil {
    public static boolean IsEnabledMessage(byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        for (int i5 = -4; i5 <= 4; i5++) {
            int i6 = (i5 * 188) + i3;
            if (i6 < i || i6 >= i2 || bArr[i6] != 71) {
                i4 = 0;
            } else {
                i4++;
                if (i4 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int FlutterError(byte[] bArr, int i, int i2) {
        while (i < i2 && bArr[i] != 71) {
            i++;
        }
        return i;
    }

    public static long ColorUtilsCompanion(ParsableByteArray parsableByteArray, int i, int i2) {
        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
        parsableByteArray.ColorUtils = i;
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < 5) {
            return C.TIME_UNSET;
        }
        int iFlutterError = parsableByteArray.FlutterError();
        if ((8388608 & iFlutterError) == 0 && ((2096896 & iFlutterError) >> 8) == i2 && (iFlutterError & 32) != 0) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i3 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i3 + 1;
            if ((bArr[i3] & 255) >= 7 && parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils >= 7) {
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i4 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i4 + 1;
                if ((bArr2[i4] & 16) == 16) {
                    byte[] bArr3 = new byte[6];
                    parsableByteArray.IsEnabledMessageCompanion(bArr3, 0, 6);
                    return ((((long) bArr3[0]) & 255) << 25) | ((((long) bArr3[1]) & 255) << 17) | ((((long) bArr3[2]) & 255) << 9) | ((((long) bArr3[3]) & 255) << 1) | ((((long) bArr3[4]) & 255) >> 7);
                }
            }
        }
        return C.TIME_UNSET;
    }

    private TsUtil() {
    }
}
