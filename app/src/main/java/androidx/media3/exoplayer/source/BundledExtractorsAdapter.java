package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.mp3.Mp3Extractor;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class BundledExtractorsAdapter implements ProgressiveMediaExtractor {
    private Extractor FlutterError;
    private ExtractorInput IsEnabledMessage;
    private final ExtractorsFactory IsEnabledMessageCompanion;

    public BundledExtractorsAdapter(ExtractorsFactory extractorsFactory) {
        this.IsEnabledMessageCompanion = extractorsFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessage(androidx.media3.common.DataReader r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, androidx.media3.extractor.ExtractorOutput r15) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.BundledExtractorsAdapter.IsEnabledMessage(androidx.media3.common.DataReader, android.net.Uri, java.util.Map, long, long, androidx.media3.extractor.ExtractorOutput):void");
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void ColorUtils() {
        Extractor extractor = this.FlutterError;
        if (extractor != null) {
            extractor.E_();
            this.FlutterError = null;
        }
        this.IsEnabledMessage = null;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void FlutterError() {
        Extractor extractor = this.FlutterError;
        if (extractor == null) {
            return;
        }
        Extractor extractorColorUtils = extractor.ColorUtils();
        if (extractorColorUtils instanceof Mp3Extractor) {
            ((Mp3Extractor) extractorColorUtils).ColorUtilsCompanion = true;
        }
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final long IsEnabledMessageCompanion() {
        ExtractorInput extractorInput = this.IsEnabledMessage;
        if (extractorInput != null) {
            return extractorInput.ColorUtilsCompanion();
        }
        return -1L;
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final void IsEnabledMessageCompanion(long j, long j2) {
        ((Extractor) Assertions.FlutterError(this.FlutterError)).ColorUtils(j, j2);
    }

    @Override // androidx.media3.exoplayer.source.ProgressiveMediaExtractor
    public final int IsEnabledMessageCompanion(PositionHolder positionHolder) throws IOException {
        return ((Extractor) Assertions.FlutterError(this.FlutterError)).IsEnabledMessage((ExtractorInput) Assertions.FlutterError(this.IsEnabledMessage), positionHolder);
    }
}
