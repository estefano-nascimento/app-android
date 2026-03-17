package androidx.media3.extractor.heif;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Sniffer;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class HeifExtractor implements Extractor {
    private final ParsableByteArray ColorUtilsCompanion = new ParsableByteArray(4);
    private final SingleSampleExtractor IsEnabledMessage = new SingleSampleExtractor(-1, -1, "image/heif");

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessage(4);
        return IsEnabledMessageCompanion(extractorInput, Atom.TYPE_ftyp) && IsEnabledMessageCompanion(extractorInput, Sniffer.BRAND_HEIC);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(extractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        return this.IsEnabledMessage.IsEnabledMessage(extractorInput, positionHolder);
    }

    private boolean IsEnabledMessageCompanion(ExtractorInput extractorInput, int i) throws IOException {
        this.ColorUtilsCompanion.ColorUtilsCompanion(4);
        extractorInput.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 0, 4);
        return this.ColorUtilsCompanion.ICustomTabsCallbackDefault() == ((long) i);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        SingleSampleExtractor singleSampleExtractor = this.IsEnabledMessage;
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
