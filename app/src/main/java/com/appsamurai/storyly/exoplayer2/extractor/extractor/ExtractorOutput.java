package com.appsamurai.storyly.exoplayer2.extractor.extractor;

/* JADX INFO: loaded from: classes4.dex */
public interface ExtractorOutput {
    public static final ExtractorOutput PLACEHOLDER = new ExtractorOutput() { // from class: com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput.1
        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput
        public TrackOutput track(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput
        public void endTracks() {
            throw new UnsupportedOperationException();
        }

        @Override // com.appsamurai.storyly.exoplayer2.extractor.extractor.ExtractorOutput
        public void seekMap(SeekMap seekMap) {
            throw new UnsupportedOperationException();
        }
    };

    void endTracks();

    void seekMap(SeekMap seekMap);

    TrackOutput track(int i, int i2);
}
