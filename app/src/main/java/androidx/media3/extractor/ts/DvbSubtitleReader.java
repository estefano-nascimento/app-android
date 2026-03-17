package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {
    private final List<TsPayloadReader.DvbSubtitleInfo> ColorUtils;
    private int ColorUtilsCompanion;
    private final TrackOutput[] FlutterError;
    private int IsEnabledMessage;
    private long IsEnabledMessageCompanion = C.TIME_UNSET;
    private boolean WakelockPlusApiCompanion;

    public DvbSubtitleReader(List<TsPayloadReader.DvbSubtitleInfo> list) {
        this.ColorUtils = list;
        this.FlutterError = new TrackOutput[list.size()];
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.FlutterError.length; i++) {
            TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = this.ColorUtils.get(i);
            trackIdGenerator.FlutterError();
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 3);
                Format.Builder builder = new Format.Builder();
                if (trackIdGenerator.ColorUtils == Integer.MIN_VALUE) {
                    throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
                }
                builder.WakelockPlusApiCompanioncodec2 = trackIdGenerator.IsEnabledMessage;
                builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.APPLICATION_DVBSUBS);
                builder._CREATION = Collections.singletonList(dvbSubtitleInfo.ColorUtilsCompanion);
                builder._BOUNDARY = dvbSubtitleInfo.FlutterError;
                trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
                this.FlutterError[i] = trackOutputIsEnabledMessage;
            } else {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
        if (this.WakelockPlusApiCompanion) {
            Assertions.FlutterError(this.IsEnabledMessageCompanion != C.TIME_UNSET);
            for (TrackOutput trackOutput : this.FlutterError) {
                trackOutput.ColorUtilsCompanion(this.IsEnabledMessageCompanion, 1, this.ColorUtilsCompanion, 0, null);
            }
            this.WakelockPlusApiCompanion = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) {
        if (this.WakelockPlusApiCompanion) {
            if (this.IsEnabledMessage != 2 || FlutterError(parsableByteArray, 32)) {
                if (this.IsEnabledMessage != 1 || FlutterError(parsableByteArray, 0)) {
                    int i = parsableByteArray.ColorUtils;
                    int i2 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
                    for (TrackOutput trackOutput : this.FlutterError) {
                        Assertions.ColorUtilsCompanion(i >= 0 && i <= parsableByteArray.ColorUtilsCompanion);
                        parsableByteArray.ColorUtils = i;
                        trackOutput.FlutterError(parsableByteArray, i2);
                    }
                    this.ColorUtilsCompanion += i2;
                }
            }
        }
    }

    private boolean FlutterError(ParsableByteArray parsableByteArray, int i) {
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils == 0) {
            return false;
        }
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i2 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i2 + 1;
        if ((bArr[i2] & 255) != i) {
            this.WakelockPlusApiCompanion = false;
        }
        this.IsEnabledMessage--;
        return this.WakelockPlusApiCompanion;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanion = false;
        this.IsEnabledMessageCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.WakelockPlusApiCompanion = true;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = 0;
        this.IsEnabledMessage = 2;
    }
}
