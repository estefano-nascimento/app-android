package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class Id3Reader implements ElementaryStreamReader {
    private TrackOutput ColorUtils;
    private int ColorUtilsCompanion;
    private final ParsableByteArray FlutterError = new ParsableByteArray(10);
    private long IsEnabledMessage = C.TIME_UNSET;
    private int IsEnabledMessageCompanion;
    private boolean WakelockPlusApiCompanion;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 5);
            this.ColorUtils = trackOutputIsEnabledMessage;
            Format.Builder builder = new Format.Builder();
            if (trackIdGenerator.ColorUtils == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
            builder.WakelockPlusApiCompanioncodec2 = trackIdGenerator.IsEnabledMessage;
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_ID3);
            trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
            return;
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) {
        Assertions.IsEnabledMessageCompanion(this.ColorUtils);
        if (this.WakelockPlusApiCompanion) {
            int i = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            int i2 = this.IsEnabledMessageCompanion;
            if (i2 < 10) {
                int iMin = Math.min(i, 10 - i2);
                System.arraycopy(parsableByteArray.IsEnabledMessage, parsableByteArray.ColorUtils, this.FlutterError.IsEnabledMessage, this.IsEnabledMessageCompanion, iMin);
                if (this.IsEnabledMessageCompanion + iMin == 10) {
                    ParsableByteArray parsableByteArray2 = this.FlutterError;
                    Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                    parsableByteArray2.ColorUtils = 0;
                    ParsableByteArray parsableByteArray3 = this.FlutterError;
                    byte[] bArr = parsableByteArray3.IsEnabledMessage;
                    int i3 = parsableByteArray3.ColorUtils;
                    parsableByteArray3.ColorUtils = i3 + 1;
                    if (73 == (bArr[i3] & 255)) {
                        ParsableByteArray parsableByteArray4 = this.FlutterError;
                        byte[] bArr2 = parsableByteArray4.IsEnabledMessage;
                        int i4 = parsableByteArray4.ColorUtils;
                        parsableByteArray4.ColorUtils = i4 + 1;
                        if (68 == (bArr2[i4] & 255)) {
                            ParsableByteArray parsableByteArray5 = this.FlutterError;
                            byte[] bArr3 = parsableByteArray5.IsEnabledMessage;
                            int i5 = parsableByteArray5.ColorUtils;
                            parsableByteArray5.ColorUtils = i5 + 1;
                            if (51 == (bArr3[i5] & 255)) {
                                this.FlutterError.IsEnabledMessageCompanion(3);
                                this.ColorUtilsCompanion = this.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() + 10;
                            }
                        }
                    }
                    Log.ColorUtils("Id3Reader", "Discarding invalid ID3 tag");
                    this.WakelockPlusApiCompanion = false;
                    return;
                }
            }
            int iMin2 = Math.min(i, this.ColorUtilsCompanion - this.IsEnabledMessageCompanion);
            this.ColorUtils.FlutterError(parsableByteArray, iMin2);
            this.IsEnabledMessageCompanion += iMin2;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
        int i;
        Assertions.IsEnabledMessageCompanion(this.ColorUtils);
        if (this.WakelockPlusApiCompanion && (i = this.ColorUtilsCompanion) != 0 && this.IsEnabledMessageCompanion == i) {
            Assertions.FlutterError(this.IsEnabledMessage != C.TIME_UNSET);
            this.ColorUtils.ColorUtilsCompanion(this.IsEnabledMessage, 1, this.ColorUtilsCompanion, 0, null);
            this.WakelockPlusApiCompanion = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanion = false;
        this.IsEnabledMessage = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.WakelockPlusApiCompanion = true;
        this.IsEnabledMessage = j;
        this.ColorUtilsCompanion = 0;
        this.IsEnabledMessageCompanion = 0;
    }
}
