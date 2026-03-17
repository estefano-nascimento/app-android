package androidx.media3.extractor.jpeg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.mp4.Mp4Extractor;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class JpegMotionPhotoExtractor implements Extractor {
    private Mp4Extractor ColorUtils;
    private MotionPhotoMetadata ColorUtilsCompanion;
    private ExtractorInput FlutterError;
    private int IsEnabledMessage;
    private ExtractorOutput IsEnabledMessageCompanion;
    private int ToggleMessage;
    private int ToggleMessageCompanion;
    private StartOffsetExtractorInput WakelockPlusApi;
    private final ParsableByteArray Messages_gKt = new ParsableByteArray(6);
    private long WakelockPlusApiCompanion = -1;

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        if (ColorUtils(extractorInput) != 65496) {
            return false;
        }
        int iColorUtils = ColorUtils(extractorInput);
        this.IsEnabledMessage = iColorUtils;
        if (iColorUtils == 65504) {
            this.Messages_gKt.ColorUtilsCompanion(2);
            extractorInput.IsEnabledMessageCompanion(this.Messages_gKt.IsEnabledMessage, 0, 2);
            extractorInput.IsEnabledMessage(this.Messages_gKt._CREATION() - 2);
            this.IsEnabledMessage = ColorUtils(extractorInput);
        }
        if (this.IsEnabledMessage != 65505) {
            return false;
        }
        extractorInput.IsEnabledMessage(2);
        this.Messages_gKt.ColorUtilsCompanion(6);
        extractorInput.IsEnabledMessageCompanion(this.Messages_gKt.IsEnabledMessage, 0, 6);
        return this.Messages_gKt.ICustomTabsCallbackDefault() == 1165519206 && this.Messages_gKt._CREATION() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018c  */
    @Override // androidx.media3.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessage(androidx.media3.extractor.ExtractorInput r24, androidx.media3.extractor.PositionHolder r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.jpeg.JpegMotionPhotoExtractor.IsEnabledMessage(androidx.media3.extractor.ExtractorInput, androidx.media3.extractor.PositionHolder):int");
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        if (j == 0) {
            this.ToggleMessageCompanion = 0;
            this.ColorUtils = null;
        } else if (this.ToggleMessageCompanion == 5) {
            ((Mp4Extractor) Assertions.FlutterError(this.ColorUtils)).ColorUtils(j, j2);
        }
    }

    private int ColorUtils(ExtractorInput extractorInput) throws IOException {
        this.Messages_gKt.ColorUtilsCompanion(2);
        extractorInput.IsEnabledMessageCompanion(this.Messages_gKt.IsEnabledMessage, 0, 2);
        return this.Messages_gKt._CREATION();
    }

    private void IsEnabledMessageCompanion() {
        ((ExtractorOutput) Assertions.FlutterError(this.IsEnabledMessageCompanion)).ColorUtilsCompanion();
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(new SeekMap.Unseekable(C.TIME_UNSET));
        this.ToggleMessageCompanion = 6;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.IsEnabledMessageCompanion = extractorOutput;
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
