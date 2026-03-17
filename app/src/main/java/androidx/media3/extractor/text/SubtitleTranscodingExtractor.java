package androidx.media3.extractor.text;

import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.text.SubtitleParser;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SubtitleTranscodingExtractor implements Extractor {
    private final Extractor ColorUtilsCompanion;
    private SubtitleTranscodingExtractorOutput IsEnabledMessage;
    private final SubtitleParser.Factory IsEnabledMessageCompanion;

    public SubtitleTranscodingExtractor(Extractor extractor, SubtitleParser.Factory factory) {
        this.ColorUtilsCompanion = extractor;
        this.IsEnabledMessageCompanion = factory;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        return this.ColorUtilsCompanion.ColorUtilsCompanion(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        SubtitleTranscodingExtractorOutput subtitleTranscodingExtractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.IsEnabledMessageCompanion);
        this.IsEnabledMessage = subtitleTranscodingExtractorOutput;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(subtitleTranscodingExtractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        return this.ColorUtilsCompanion.IsEnabledMessage(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        SubtitleTranscodingExtractorOutput subtitleTranscodingExtractorOutput = this.IsEnabledMessage;
        if (subtitleTranscodingExtractorOutput != null) {
            for (int i = 0; i < subtitleTranscodingExtractorOutput.IsEnabledMessage.size(); i++) {
                SubtitleParser subtitleParser = subtitleTranscodingExtractorOutput.IsEnabledMessage.valueAt(i).ColorUtils;
                if (subtitleParser != null) {
                    subtitleParser.ColorUtils();
                }
            }
        }
        this.ColorUtilsCompanion.ColorUtils(j, j2);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
        this.ColorUtilsCompanion.E_();
    }

    @Override // androidx.media3.extractor.Extractor
    public final Extractor ColorUtils() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
