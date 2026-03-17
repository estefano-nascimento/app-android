package androidx.media3.extractor;

/* JADX INFO: loaded from: classes6.dex */
public interface ExtractorOutput {
    public static final ExtractorOutput IEngagementSignalsCallbackStubProxy = new ExtractorOutput() { // from class: androidx.media3.extractor.ExtractorOutput.1
        @Override // androidx.media3.extractor.ExtractorOutput
        public TrackOutput IsEnabledMessage(int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public void ColorUtilsCompanion() {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.media3.extractor.ExtractorOutput
        public void IsEnabledMessageCompanion(SeekMap seekMap) {
            throw new UnsupportedOperationException();
        }
    };

    void ColorUtilsCompanion();

    TrackOutput IsEnabledMessage(int i, int i2);

    void IsEnabledMessageCompanion(SeekMap seekMap);
}
