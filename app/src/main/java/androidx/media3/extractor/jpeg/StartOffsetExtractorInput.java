package androidx.media3.extractor.jpeg;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ForwardingExtractorInput;

/* JADX INFO: loaded from: classes6.dex */
final class StartOffsetExtractorInput extends ForwardingExtractorInput {
    private final long IsEnabledMessageCompanion;

    public StartOffsetExtractorInput(ExtractorInput extractorInput, long j) {
        super(extractorInput);
        Assertions.ColorUtilsCompanion(extractorInput.ColorUtilsCompanion() >= j);
        this.IsEnabledMessageCompanion = j;
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public final long ColorUtilsCompanion() {
        return super.ColorUtilsCompanion() - this.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public final long FlutterError() {
        return super.FlutterError() - this.IsEnabledMessageCompanion;
    }

    @Override // androidx.media3.extractor.ForwardingExtractorInput, androidx.media3.extractor.ExtractorInput
    public final long ColorUtils() {
        return super.ColorUtils() - this.IsEnabledMessageCompanion;
    }
}
