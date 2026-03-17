package androidx.media3.extractor;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SingleSampleExtractor implements Extractor {
    private final int ColorUtils;
    private ExtractorOutput ColorUtilsCompanion;
    private final int FlutterError;
    public int IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    private final String ToggleMessageCompanion;
    private TrackOutput WakelockPlusApi;

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    public SingleSampleExtractor(int i, int i2, String str) {
        this.FlutterError = i;
        this.ColorUtils = i2;
        this.ToggleMessageCompanion = str;
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        Assertions.FlutterError((this.FlutterError == -1 || this.ColorUtils == -1) ? false : true);
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.ColorUtils);
        extractorInput.IsEnabledMessageCompanion(parsableByteArray.IsEnabledMessage, 0, this.ColorUtils);
        return parsableByteArray._CREATION() == this.FlutterError;
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int i = this.IsEnabledMessage;
        if (i != 1) {
            if (i == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        int iColorUtils = ((TrackOutput) Assertions.FlutterError(this.WakelockPlusApi)).ColorUtils(extractorInput, 1024, true);
        if (iColorUtils == -1) {
            this.IsEnabledMessage = 2;
            this.WakelockPlusApi.ColorUtilsCompanion(0L, 1, this.IsEnabledMessageCompanion, 0, null);
            this.IsEnabledMessageCompanion = 0;
        } else {
            this.IsEnabledMessageCompanion += iColorUtils;
        }
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ColorUtilsCompanion = extractorOutput;
        String str = this.ToggleMessageCompanion;
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(1024, 4);
        this.WakelockPlusApi = trackOutputIsEnabledMessage;
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(str);
        trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
        this.ColorUtilsCompanion.ColorUtilsCompanion();
        this.ColorUtilsCompanion.IsEnabledMessageCompanion(new SingleSampleSeekMap());
        this.IsEnabledMessage = 1;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        if (j == 0 || this.IsEnabledMessage == 1) {
            this.IsEnabledMessage = 1;
            this.IsEnabledMessageCompanion = 0;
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
