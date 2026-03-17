package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes6.dex */
final class AviMainHeaderChunk implements AviChunk {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;

    @Override // androidx.media3.extractor.avi.AviChunk
    public final int FlutterError() {
        return com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_avih;
    }

    public static AviMainHeaderChunk ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        int iIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(8);
        int iIsEnabledMessageCompanion2 = parsableByteArray.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(4);
        int iIsEnabledMessageCompanion4 = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(12);
        return new AviMainHeaderChunk(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion3, iIsEnabledMessageCompanion4);
    }

    private AviMainHeaderChunk(int i, int i2, int i3, int i4) {
        this.IsEnabledMessageCompanion = i;
        this.ColorUtilsCompanion = i2;
        this.ColorUtils = i3;
        this.IsEnabledMessage = i4;
    }
}
