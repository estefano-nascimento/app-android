package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.TrackOutput;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class TrueHdSampleRechunker {
    private int ColorUtils;
    private int ColorUtilsCompanion;
    public boolean FlutterError;
    private int IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    private long Messages_gKt;
    private final byte[] ToggleMessage = new byte[10];

    public final void ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        if (this.FlutterError) {
            return;
        }
        extractorInput.IsEnabledMessageCompanion(this.ToggleMessage, 0, 10);
        extractorInput.IsEnabledMessageCompanion();
        if (Ac3Util.ColorUtils(this.ToggleMessage) == 0) {
            return;
        }
        this.FlutterError = true;
    }

    public final void IsEnabledMessage(TrackOutput trackOutput, long j, int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        Assertions.ColorUtilsCompanion(this.IsEnabledMessage <= i2 + i3, "TrueHD chunk samples must be contiguous in the sample queue.");
        if (this.FlutterError) {
            int i4 = this.IsEnabledMessageCompanion;
            int i5 = i4 + 1;
            this.IsEnabledMessageCompanion = i5;
            if (i4 == 0) {
                this.Messages_gKt = j;
                this.ColorUtils = i;
                this.ColorUtilsCompanion = 0;
            }
            this.ColorUtilsCompanion += i2;
            this.IsEnabledMessage = i3;
            if (i5 >= 16) {
                FlutterError(trackOutput, cryptoData);
            }
        }
    }

    public final void FlutterError(TrackOutput trackOutput, TrackOutput.CryptoData cryptoData) {
        if (this.IsEnabledMessageCompanion > 0) {
            trackOutput.ColorUtilsCompanion(this.Messages_gKt, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage, cryptoData);
            this.IsEnabledMessageCompanion = 0;
        }
    }
}
