package androidx.media3.extractor.wav;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes6.dex */
final class WavSeekMap implements SeekMap {
    private final long ColorUtils;
    private final long ColorUtilsCompanion;
    private final int FlutterError;
    private final WavFormat IsEnabledMessage;
    private final long IsEnabledMessageCompanion;

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    public WavSeekMap(WavFormat wavFormat, int i, long j, long j2) {
        this.IsEnabledMessage = wavFormat;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = j;
        long j3 = (j2 - j) / ((long) wavFormat.ColorUtils);
        this.ColorUtilsCompanion = j3;
        this.ColorUtils = Util.ColorUtils(j3 * ((long) i), 1000000L, wavFormat.WakelockPlusApi);
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        long jIsEnabledMessage = Util.IsEnabledMessage((((long) this.IsEnabledMessage.WakelockPlusApi) * j) / (((long) this.FlutterError) * 1000000), 0L, this.ColorUtilsCompanion - 1);
        long j2 = this.IsEnabledMessageCompanion;
        long j3 = this.IsEnabledMessage.ColorUtils;
        long jColorUtils = Util.ColorUtils(jIsEnabledMessage * ((long) this.FlutterError), 1000000L, this.IsEnabledMessage.WakelockPlusApi);
        SeekPoint seekPoint = new SeekPoint(jColorUtils, j2 + (j3 * jIsEnabledMessage));
        if (jColorUtils >= j || jIsEnabledMessage == this.ColorUtilsCompanion - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j4 = jIsEnabledMessage + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(Util.ColorUtils(j4 * ((long) this.FlutterError), 1000000L, this.IsEnabledMessage.WakelockPlusApi), this.IsEnabledMessageCompanion + (this.IsEnabledMessage.ColorUtils * j4)));
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.ColorUtils;
    }
}
