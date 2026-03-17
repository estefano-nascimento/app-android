package com.appsamurai.storyly.exoplayer2.extractor.extractor;

/* JADX INFO: loaded from: classes4.dex */
public final class DummyExtractorOutput implements ExtractorOutput {
    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput
    public final void endTracks() {
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput
    public final void seekMap(SeekMap seekMap) {
    }

    @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput
    public final TrackOutput track(int i, int i2) {
        return new DummyTrackOutput();
    }
}
