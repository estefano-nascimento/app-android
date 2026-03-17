package androidx.media3.extractor;

/* JADX INFO: loaded from: classes6.dex */
public final class NoOpExtractorOutput implements ExtractorOutput {
    @Override // androidx.media3.extractor.ExtractorOutput
    public final void ColorUtilsCompanion() {
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final void IsEnabledMessageCompanion(SeekMap seekMap) {
    }

    @Override // androidx.media3.extractor.ExtractorOutput
    public final TrackOutput IsEnabledMessage(int i, int i2) {
        return new DiscardingTrackOutput();
    }
}
