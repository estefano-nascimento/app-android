package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class UserDataReader {
    private final List<Format> ColorUtilsCompanion;
    private final TrackOutput[] FlutterError;

    public UserDataReader(List<Format> list) {
        this.ColorUtilsCompanion = list;
        this.FlutterError = new TrackOutput[list.size()];
    }

    public final void ColorUtilsCompanion(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.FlutterError.length; i++) {
            trackIdGenerator.FlutterError();
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 3);
                Format format = this.ColorUtilsCompanion.get(i);
                String str = format.MediaBrowserCompatApi21Impl;
                boolean z = MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str);
                StringBuilder sb = new StringBuilder("Invalid closed caption MIME type provided: ");
                sb.append(str);
                Assertions.FlutterError(z, sb.toString());
                Format.Builder builder = new Format.Builder();
                if (trackIdGenerator.ColorUtils == Integer.MIN_VALUE) {
                    throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
                }
                builder.WakelockPlusApiCompanioncodec2 = trackIdGenerator.IsEnabledMessage;
                builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str);
                builder.IEngagementSignalsCallbackStub = format.MediaBrowserCompatCallbackHandler;
                builder._BOUNDARY = format.INotificationSideChannel_Parcel;
                builder.IsEnabledMessage = format.IPostMessageServiceDefault;
                builder._CREATION = format.INotificationSideChannelDefault;
                trackOutputIsEnabledMessage.ColorUtilsCompanion(new Format(builder, (byte) 0));
                this.FlutterError[i] = trackOutputIsEnabledMessage;
            } else {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }

    public final void ColorUtils(long j, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils < 9) {
            return;
        }
        int iFlutterError = parsableByteArray.FlutterError();
        int iFlutterError2 = parsableByteArray.FlutterError();
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr[i] & 255;
        if (iFlutterError == 434 && iFlutterError2 == 1195456820 && i2 == 3) {
            CeaUtil.IsEnabledMessageCompanion(j, parsableByteArray, this.FlutterError);
        }
    }
}
