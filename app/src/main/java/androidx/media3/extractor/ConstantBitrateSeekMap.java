package androidx.media3.extractor;

import androidx.media3.extractor.SeekMap;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public class ConstantBitrateSeekMap implements SeekMap {
    private final long ColorUtils;
    private final long ColorUtilsCompanion;
    private final int FlutterError;
    private final boolean IsEnabledMessage;
    private final long IsEnabledMessageCompanion;
    private final int ToggleMessageCompanion;
    private final long WakelockPlusApi;

    public ConstantBitrateSeekMap(long j, long j2, int i, int i2, boolean z) {
        this.WakelockPlusApi = j;
        this.ColorUtils = j2;
        this.ToggleMessageCompanion = i2 == -1 ? 1 : i2;
        this.FlutterError = i;
        this.IsEnabledMessage = z;
        if (j == -1) {
            this.ColorUtilsCompanion = -1L;
            this.IsEnabledMessageCompanion = C.TIME_UNSET;
        } else {
            long j3 = j - j2;
            this.ColorUtilsCompanion = j3;
            this.IsEnabledMessageCompanion = (Math.max(0L, j3) * 8000000) / ((long) i);
        }
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        long j2 = this.ColorUtilsCompanion;
        if (j2 == -1 && !this.IsEnabledMessage) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.ColorUtils));
        }
        long j3 = (((long) this.FlutterError) * j) / 8000000;
        long j4 = this.ToggleMessageCompanion;
        long jMin = (j3 / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L);
        long j5 = this.ColorUtils;
        long j6 = jMax + j5;
        long jMax2 = (Math.max(0L, j6 - j5) * 8000000) / ((long) this.FlutterError);
        SeekPoint seekPoint = new SeekPoint(jMax2, j6);
        if (this.ColorUtilsCompanion != -1 && jMax2 < j) {
            long j7 = ((long) this.ToggleMessageCompanion) + j6;
            if (j7 < this.WakelockPlusApi) {
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint((Math.max(0L, j7 - this.ColorUtils) * 8000000) / ((long) this.FlutterError), j7));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    public final long ColorUtilsCompanion(long j) {
        return (Math.max(0L, j - this.ColorUtils) * 8000000) / ((long) this.FlutterError);
    }

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return this.ColorUtilsCompanion != -1 || this.IsEnabledMessage;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.IsEnabledMessageCompanion;
    }
}
