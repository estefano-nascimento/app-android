package androidx.media3.extractor.avif;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SingleSampleExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.mp4.Atom;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AvifExtractor implements Extractor {
    private final ParsableByteArray IsEnabledMessage = new ParsableByteArray(4);
    private final SingleSampleExtractor ColorUtils = new SingleSampleExtractor(-1, -1, "image/avif");

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        extractorInput.IsEnabledMessage(4);
        return IsEnabledMessage(extractorInput, Atom.TYPE_ftyp) && IsEnabledMessage(extractorInput, 1635150182);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ColorUtils.IsEnabledMessageCompanion(extractorOutput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        return this.ColorUtils.IsEnabledMessage(extractorInput, positionHolder);
    }

    private boolean IsEnabledMessage(ExtractorInput extractorInput, int i) throws IOException {
        this.IsEnabledMessage.ColorUtilsCompanion(4);
        extractorInput.IsEnabledMessageCompanion(this.IsEnabledMessage.IsEnabledMessage, 0, 4);
        return this.IsEnabledMessage.ICustomTabsCallbackDefault() == ((long) i);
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
