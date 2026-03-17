package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
final class FixedSampleSizeRechunker {

    public static final class Results {
        public final int[] ColorUtils;
        public final long ColorUtilsCompanion;
        public final long[] FlutterError;
        public final int IsEnabledMessage;
        public final int[] IsEnabledMessageCompanion;
        public final long[] WakelockPlusApiCompanion;

        /* synthetic */ Results(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j, byte b) {
            this(jArr, iArr, i, jArr2, iArr2, j);
        }

        private Results(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.FlutterError = jArr;
            this.IsEnabledMessageCompanion = iArr;
            this.IsEnabledMessage = i;
            this.WakelockPlusApiCompanion = jArr2;
            this.ColorUtils = iArr2;
            this.ColorUtilsCompanion = j;
        }
    }

    public static Results IsEnabledMessage(int i, long[] jArr, int[] iArr, long j) {
        int i2 = 8192 / i;
        int iFlutterError = 0;
        for (int i3 : iArr) {
            iFlutterError += Util.FlutterError(i3, i2);
        }
        long[] jArr2 = new long[iFlutterError];
        int[] iArr2 = new int[iFlutterError];
        long[] jArr3 = new long[iFlutterError];
        int[] iArr3 = new int[iFlutterError];
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            long j2 = jArr[i6];
            while (i7 > 0) {
                int iMin = Math.min(i2, i7);
                jArr2[i5] = j2;
                int i8 = i * iMin;
                iArr2[i5] = i8;
                iMax = Math.max(iMax, i8);
                jArr3[i5] = ((long) i4) * j;
                iArr3[i5] = 1;
                j2 += (long) iArr2[i5];
                i4 += iMin;
                i7 -= iMin;
                i5++;
            }
        }
        return new Results(jArr2, iArr2, iMax, jArr3, iArr3, j * ((long) i4), (byte) 0);
    }

    private FixedSampleSizeRechunker() {
    }
}
