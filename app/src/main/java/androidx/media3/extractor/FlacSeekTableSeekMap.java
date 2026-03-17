package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;

/* JADX INFO: loaded from: classes6.dex */
public final class FlacSeekTableSeekMap implements SeekMap {
    private final FlacStreamMetadata ColorUtilsCompanion;
    private final long IsEnabledMessage;

    @Override // androidx.media3.extractor.SeekMap
    public final boolean ColorUtilsCompanion() {
        return true;
    }

    public FlacSeekTableSeekMap(FlacStreamMetadata flacStreamMetadata, long j) {
        this.ColorUtilsCompanion = flacStreamMetadata;
        this.IsEnabledMessage = j;
    }

    @Override // androidx.media3.extractor.SeekMap
    public final long FlutterError() {
        return this.ColorUtilsCompanion.IsEnabledMessage();
    }

    @Override // androidx.media3.extractor.SeekMap
    public final SeekMap.SeekPoints ColorUtils(long j) {
        Assertions.IsEnabledMessageCompanion(this.ColorUtilsCompanion.WakelockPlusApiCodec);
        long[] jArr = this.ColorUtilsCompanion.WakelockPlusApiCodec.IsEnabledMessageCompanion;
        long[] jArr2 = this.ColorUtilsCompanion.WakelockPlusApiCodec.FlutterError;
        FlacStreamMetadata flacStreamMetadata = this.ColorUtilsCompanion;
        int iColorUtilsCompanion = Util.ColorUtilsCompanion(jArr, Util.IsEnabledMessage((((long) flacStreamMetadata.ToggleMessageCompanion) * j) / 1000000, 0L, flacStreamMetadata.ArtificialStackFrames - 1), false);
        SeekPoint seekPointColorUtilsCompanion = ColorUtilsCompanion(iColorUtilsCompanion == -1 ? 0L : jArr[iColorUtilsCompanion], iColorUtilsCompanion != -1 ? jArr2[iColorUtilsCompanion] : 0L);
        if (seekPointColorUtilsCompanion.ColorUtilsCompanion == j || iColorUtilsCompanion == jArr.length - 1) {
            return new SeekMap.SeekPoints(seekPointColorUtilsCompanion);
        }
        int i = iColorUtilsCompanion + 1;
        return new SeekMap.SeekPoints(seekPointColorUtilsCompanion, ColorUtilsCompanion(jArr[i], jArr2[i]));
    }

    private SeekPoint ColorUtilsCompanion(long j, long j2) {
        return new SeekPoint((j * 1000000) / ((long) this.ColorUtilsCompanion.ToggleMessageCompanion), this.IsEnabledMessage + j2);
    }
}
