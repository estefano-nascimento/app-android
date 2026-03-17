package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class PassthroughSectionPayloadReader implements SectionPayloadReader {
    private TimestampAdjuster ColorUtilsCompanion;
    private Format FlutterError;
    private TrackOutput IsEnabledMessage;

    public PassthroughSectionPayloadReader(String str) {
        Format.Builder builder = new Format.Builder();
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(str);
        this.FlutterError = new Format(builder, (byte) 0);
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public final void IsEnabledMessage(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.ColorUtilsCompanion = timestampAdjuster;
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 5);
            this.IsEnabledMessage = trackOutputIsEnabledMessage;
            trackOutputIsEnabledMessage.ColorUtilsCompanion(this.FlutterError);
            return;
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        Assertions.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        Util.ColorUtilsCompanion(this.IsEnabledMessage);
        long jIsEnabledMessageCompanion = this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        long jColorUtils = this.ColorUtilsCompanion.ColorUtils();
        if (jIsEnabledMessageCompanion == C.TIME_UNSET || jColorUtils == C.TIME_UNSET) {
            return;
        }
        if (jColorUtils != this.FlutterError.MediaBrowserCompat) {
            Format.Builder builder = new Format.Builder(this.FlutterError, (byte) 0);
            builder.IPostMessageService = jColorUtils;
            Format format = new Format(builder, (byte) 0);
            this.FlutterError = format;
            this.IsEnabledMessage.ColorUtilsCompanion(format);
        }
        int i = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        this.IsEnabledMessage.FlutterError(parsableByteArray, i);
        this.IsEnabledMessage.ColorUtilsCompanion(jIsEnabledMessageCompanion, 1, i, 0, null);
    }
}
