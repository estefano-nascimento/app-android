package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes6.dex */
final class XingSeeker implements Seeker {
    private final long ColorUtils;
    private final long ColorUtilsCompanion;
    private final int FlutterError;
    private final long IsEnabledMessage;
    private final long IsEnabledMessageCompanion;
    private final int ToggleMessage;
    private final long[] WakelockPlusApiCompanion;

    public static XingSeeker IsEnabledMessage(XingFrame xingFrame, long j) {
        long jIsEnabledMessage = xingFrame.IsEnabledMessage();
        if (jIsEnabledMessage == C.TIME_UNSET) {
            return null;
        }
        if (xingFrame.ColorUtils == -1 || xingFrame.ToggleMessage == null) {
            return new XingSeeker(j, xingFrame.ColorUtilsCompanion.ColorUtils, jIsEnabledMessage, xingFrame.ColorUtilsCompanion.IsEnabledMessageCompanion);
        }
        return new XingSeeker(j, xingFrame.ColorUtilsCompanion.ColorUtils, jIsEnabledMessage, xingFrame.ColorUtilsCompanion.IsEnabledMessageCompanion, xingFrame.ColorUtils, xingFrame.ToggleMessage);
    }

    private XingSeeker(long j, int i, long j2, int i2) {
        this(j, i, j2, i2, -1L, null);
    }

    private XingSeeker(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.ColorUtils = j;
        this.ToggleMessage = i;
        this.IsEnabledMessageCompanion = j2;
        this.FlutterError = i2;
        this.ColorUtilsCompanion = j3;
        this.WakelockPlusApiCompanion = jArr;
        this.IsEnabledMessage = j3 != -1 ? j + j3 : -1L;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        if (this.WakelockPlusApiCompanion == null) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.ColorUtils + ((long) this.ToggleMessage)));
        }
        long jIsEnabledMessage = Util.IsEnabledMessage(j, 0L, this.IsEnabledMessageCompanion);
        double d = (jIsEnabledMessage * 100.0d) / this.IsEnabledMessageCompanion;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                double d3 = ((long[]) Assertions.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion))[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : r3[i + 1]) - d3));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jIsEnabledMessage, this.ColorUtils + Util.IsEnabledMessage(Math.round((d2 / 256.0d) * this.ColorUtilsCompanion), this.ToggleMessage, this.ColorUtilsCompanion - 1)));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long FlutterError(long j) {
        long j2 = j - this.ColorUtils;
        long[] jArr = this.WakelockPlusApiCompanion;
        if (jArr == null || j2 <= this.ToggleMessage) {
            return 0L;
        }
        long[] jArr2 = (long[]) Assertions.IsEnabledMessageCompanion(jArr);
        double d = (j2 * 256.0d) / this.ColorUtilsCompanion;
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(jArr2, (long) d, true);
        long j3 = this.IsEnabledMessageCompanion;
        long j4 = (((long) iColorUtilsCompanion) * j3) / 100;
        long j5 = jArr2[iColorUtilsCompanion];
        int i = iColorUtilsCompanion + 1;
        long j6 = (j3 * ((long) i)) / 100;
        return j4 + Math.round((j5 == (iColorUtilsCompanion == 99 ? 256L : jArr2[i]) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (d - j5) / (r0 - j5)) * (j6 - j4));
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return this.WakelockPlusApiCompanion != null;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final long ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public final int IsEnabledMessage() {
        return this.FlutterError;
    }
}
