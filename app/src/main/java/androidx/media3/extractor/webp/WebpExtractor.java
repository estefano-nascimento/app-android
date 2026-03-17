package androidx.media3.extractor.webp;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class WebpExtractor implements Extractor {
    private final ParsableByteArray FlutterError = new ParsableByteArray(4);
    private final SingleSampleExtractor ColorUtils = new SingleSampleExtractor(-1, -1, "image/webp");

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        this.FlutterError.ColorUtilsCompanion(4);
        extractorInput.IsEnabledMessageCompanion(this.FlutterError.IsEnabledMessage, 0, 4);
        if (this.FlutterError.ICustomTabsCallbackDefault() != 1380533830) {
            return false;
        }
        extractorInput.IsEnabledMessage(4);
        this.FlutterError.ColorUtilsCompanion(4);
        extractorInput.IsEnabledMessageCompanion(this.FlutterError.IsEnabledMessage, 0, 4);
        return this.FlutterError.ICustomTabsCallbackDefault() == 1464156752;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ColorUtils.IsEnabledMessageCompanion(extractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        return this.ColorUtils.IsEnabledMessage(extractorInput, positionHolder);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        SingleSampleExtractor singleSampleExtractor = this.ColorUtils;
        if (j == 0 || singleSampleExtractor.IsEnabledMessage == 1) {
            singleSampleExtractor.IsEnabledMessage = 1;
            singleSampleExtractor.IsEnabledMessageCompanion = 0;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
