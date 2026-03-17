package androidx.media3.extractor.mkv;

import androidx.media3.extractor.ExtractorInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class VarintReader {
    private static final long[] ColorUtilsCompanion = {128, 64, 32, 16, 8, 4, 2, 1};
    private final byte[] FlutterError = new byte[8];
    int IsEnabledMessage;
    int IsEnabledMessageCompanion;

    public final long IsEnabledMessageCompanion(ExtractorInput extractorInput, boolean z, boolean z2, int i) throws IOException {
        if (this.IsEnabledMessage == 0) {
            if (!extractorInput.ColorUtilsCompanion(this.FlutterError, 0, 1, z)) {
                return -1L;
            }
            int iFlutterError = FlutterError(this.FlutterError[0] & 255);
            this.IsEnabledMessageCompanion = iFlutterError;
            if (iFlutterError == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.IsEnabledMessage = 1;
        }
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 > i) {
            this.IsEnabledMessage = 0;
            return -2L;
        }
        if (i2 != 1) {
            extractorInput.IsEnabledMessage(this.FlutterError, 1, i2 - 1);
        }
        this.IsEnabledMessage = 0;
        return ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessageCompanion, z2);
    }

    public static int FlutterError(int i) {
        long j;
        int i2 = 0;
        do {
            long[] jArr = ColorUtilsCompanion;
            if (i2 >= jArr.length) {
                return -1;
            }
            j = jArr[i2] & ((long) i);
            i2++;
        } while (j == 0);
        return i2;
    }

    public static long ColorUtilsCompanion(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~ColorUtilsCompanion[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }
}
