package androidx.media3.extractor.avi;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes6.dex */
final class StreamNameChunk implements AviChunk {
    public final String FlutterError;

    @Override // androidx.media3.extractor.avi.AviChunk
    public final int FlutterError() {
        return com.appsamurai.storyly.exoplayer2.extractor.extractor.avi.AviExtractor.FOURCC_strn;
    }

    public static StreamNameChunk ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        return new StreamNameChunk(parsableByteArray.FlutterError(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils));
    }

    private StreamNameChunk(String str) {
        this.FlutterError = str;
    }
}
