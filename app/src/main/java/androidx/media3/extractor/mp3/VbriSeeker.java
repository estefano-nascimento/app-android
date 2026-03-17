package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes6.dex */
final class VbriSeeker implements Seeker {
    private final long ColorUtils;
    private final long[] ColorUtilsCompanion;
    private final int FlutterError;
    private final long IsEnabledMessage;
    private final long[] IsEnabledMessageCompanion;

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    public static VbriSeeker IsEnabledMessage(long j, long j2, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int i_CREATION;
        ParsableByteArray parsableByteArray2 = parsableByteArray;
        parsableByteArray2.IsEnabledMessageCompanion(10);
        int iFlutterError = parsableByteArray.FlutterError();
        if (iFlutterError <= 0) {
            return null;
        }
        int i = header.ColorUtilsCompanion;
        long jColorUtils = Util.ColorUtils(iFlutterError, ((long) (i >= 32000 ? 1152 : 576)) * 1000000, i);
        int i_CREATION2 = parsableByteArray._CREATION();
        int i_CREATION3 = parsableByteArray._CREATION();
        int i_CREATION4 = parsableByteArray._CREATION();
        parsableByteArray2.IsEnabledMessageCompanion(2);
        long j3 = j2 + ((long) header.ColorUtils);
        long[] jArr = new long[i_CREATION2];
        long[] jArr2 = new long[i_CREATION2];
        int i2 = 0;
        long j4 = j2;
        while (i2 < i_CREATION2) {
            int i3 = i_CREATION3;
            long j5 = j3;
            jArr[i2] = (((long) i2) * jColorUtils) / ((long) i_CREATION2);
            jArr2[i2] = Math.max(j4, j5);
            if (i_CREATION4 == 1) {
                byte[] bArr = parsableByteArray2.IsEnabledMessage;
                int i4 = parsableByteArray2.ColorUtils;
                parsableByteArray2.ColorUtils = i4 + 1;
                i_CREATION = bArr[i4] & 255;
            } else if (i_CREATION4 == 2) {
                i_CREATION = parsableByteArray._CREATION();
            } else if (i_CREATION4 == 3) {
                i_CREATION = parsableByteArray.CoroutineDebuggingKt();
            } else {
                if (i_CREATION4 != 4) {
                    return null;
                }
                i_CREATION = parsableByteArray._BOUNDARY();
            }
            j4 += ((long) i_CREATION) * ((long) i3);
            i2++;
            parsableByteArray2 = parsableByteArray;
            i_CREATION2 = i_CREATION2;
            i_CREATION3 = i3;
            j3 = j5;
        }
        if (j != -1 && j != j4) {
            StringBuilder sb = new StringBuilder("VBRI data size mismatch: ");
            sb.append(j);
            sb.append(", ");
            sb.append(j4);
            Log.ColorUtils("VbriSeeker", sb.toString());
        }
        return new VbriSeeker(jArr, jArr2, jColorUtils, j4, header.IsEnabledMessageCompanion);
    }

    private VbriSeeker(long[] jArr, long[] jArr2, long j, long j2, int i) {
        this.ColorUtilsCompanion = jArr;
        this.IsEnabledMessageCompanion = jArr2;
        this.IsEnabledMessage = j;
        this.ColorUtils = j2;
        this.FlutterError = i;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(this.ColorUtilsCompanion, j, true);
        SeekPoint seekPoint = new SeekPoint(this.ColorUtilsCompanion[iColorUtilsCompanion], this.IsEnabledMessageCompanion[iColorUtilsCompanion]);
        if (seekPoint.ColorUtilsCompanion < j) {
            long[] jArr = this.ColorUtilsCompanion;
            if (iColorUtilsCompanion != jArr.length - 1) {
                int i = iColorUtilsCompanion + 1;
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(jArr[i], this.IsEnabledMessageCompanion[i]));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long FlutterError(long j) {
        return this.ColorUtilsCompanion[Util.ColorUtilsCompanion(this.IsEnabledMessageCompanion, j, true)];
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long ColorUtils() {
        return this.ColorUtils;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final int IsEnabledMessage() {
        return this.FlutterError;
    }
}
