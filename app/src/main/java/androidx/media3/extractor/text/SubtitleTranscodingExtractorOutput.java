package androidx.media3.extractor.text;

import android.util.SparseArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;

/* JADX INFO: loaded from: classes6.dex */
public final class SubtitleTranscodingExtractorOutput implements ExtractorOutput {
    private final SubtitleParser.Factory ColorUtils;
    private final ExtractorOutput ColorUtilsCompanion;
    final SparseArray<SubtitleTranscodingTrackOutput> IsEnabledMessage = new SparseArray<>();

    public SubtitleTranscodingExtractorOutput(ExtractorOutput extractorOutput, SubtitleParser.Factory factory) {
        this.ColorUtilsCompanion = extractorOutput;
        this.ColorUtils = factory;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput IsEnabledMessage(int i, int i2) {
        if (i2 != 3) {
            return this.ColorUtilsCompanion.IsEnabledMessage(i, i2);
        }
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput = this.IsEnabledMessage.get(i);
        if (subtitleTranscodingTrackOutput != null) {
            return subtitleTranscodingTrackOutput;
        }
        SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput2 = new SubtitleTranscodingTrackOutput(this.ColorUtilsCompanion.IsEnabledMessage(i, i2), this.ColorUtils);
        this.IsEnabledMessage.put(i, subtitleTranscodingTrackOutput2);
        return subtitleTranscodingTrackOutput2;
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void ColorUtilsCompanion() {
        this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void IsEnabledMessageCompanion(SeekMap seekMap) {
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(seekMap);
    }
}
