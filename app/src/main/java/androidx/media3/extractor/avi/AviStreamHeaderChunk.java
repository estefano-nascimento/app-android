package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes6.dex */
final class AviStreamHeaderChunk implements AviChunk {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int FlutterError;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public final int ToggleMessage;

    @Override // androidx.media3.extractor.avi.AviChunk
    public final int FlutterError() {
        return com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_strh;
    }

    public static AviStreamHeaderChunk IsEnabledMessage(ParsableByteArray parsableByteArray) {
        int iIsEnabledMessageCompanion = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(12);
        int iIsEnabledMessageCompanion2 = parsableByteArray.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = parsableByteArray.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(4);
        int iIsEnabledMessageCompanion5 = parsableByteArray.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion6 = parsableByteArray.IsEnabledMessageCompanion();
        parsableByteArray.IsEnabledMessageCompanion(8);
        return new AviStreamHeaderChunk(iIsEnabledMessageCompanion, iIsEnabledMessageCompanion2, iIsEnabledMessageCompanion3, iIsEnabledMessageCompanion4, iIsEnabledMessageCompanion5, iIsEnabledMessageCompanion6);
    }

    private AviStreamHeaderChunk(int i, int i2, int i3, int i4, int i5, int i6) {
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = i2;
        this.IsEnabledMessage = i3;
        this.ColorUtils = i4;
        this.ColorUtilsCompanion = i5;
        this.ToggleMessage = i6;
    }
}
