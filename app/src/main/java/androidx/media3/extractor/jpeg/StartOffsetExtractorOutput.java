package androidx.media3.extractor.jpeg;

import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ForwardingSeekMap;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes6.dex */
public final class StartOffsetExtractorOutput implements ExtractorOutput {
    private final ExtractorOutput ColorUtilsCompanion;
    private final long FlutterError;

    public StartOffsetExtractorOutput(long j, ExtractorOutput extractorOutput) {
        this.FlutterError = j;
        this.ColorUtilsCompanion = extractorOutput;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput IsEnabledMessage(int i, int i2) {
        return this.ColorUtilsCompanion.IsEnabledMessage(i, i2);
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void IsEnabledMessageCompanion(final SeekMap seekMap) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new ForwardingSeekMap(seekMap) { // from class: androidx.media3.extractor.jpeg.StartOffsetExtractorOutput.1
            @Override // androidx.media3.extractor.ForwardingSeekMap, androidx.media3.extractor.SeekMap
            public final SeekMap.SeekPoints ColorUtils(long j) {
                SeekMap.SeekPoints seekPointsColorUtils = seekMap.ColorUtils(j);
                return new SeekMap.SeekPoints(new SeekPoint(seekPointsColorUtils.ColorUtils.ColorUtilsCompanion, seekPointsColorUtils.ColorUtils.ColorUtils + StartOffsetExtractorOutput.this.FlutterError), new SeekPoint(seekPointsColorUtils.IsEnabledMessage.ColorUtilsCompanion, seekPointsColorUtils.IsEnabledMessage.ColorUtils + StartOffsetExtractorOutput.this.FlutterError));
            }
        });
    }
}
