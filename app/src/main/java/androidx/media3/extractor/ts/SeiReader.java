package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SeiReader {
    private final List<Format> ColorUtils;
    final TrackOutput[] FlutterError;

    public SeiReader(List<Format> list) {
        this.ColorUtils = list;
        this.FlutterError = new TrackOutput[list.size()];
    }

    public final void IsEnabledMessage(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        String str;
        for (int i = 0; i < this.FlutterError.length; i++) {
            trackIdGenerator.FlutterError();
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 3);
                Format format = this.ColorUtils.get(i);
                String str2 = format.MediaBrowserCompatApi21Impl;
                boolean z = MimeTypes.APPLICATION_CEA608.equals(str2) || MimeTypes.APPLICATION_CEA708.equals(str2);
                StringBuilder sb = new StringBuilder("Invalid closed caption MIME type provided: ");
                sb.append(str2);
                Assertions.FlutterError(z, sb.toString());
                if (format.ITrustedWebActivityServiceStub != null) {
                    str = format.ITrustedWebActivityServiceStub;
                } else {
                    if (trackIdGenerator.ColorUtils == Integer.MIN_VALUE) {
                        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
                    }
                    str = trackIdGenerator.IsEnabledMessage;
                }
                Format.Builder builder = new Format.Builder();
                builder.WakelockPlusApiCompanioncodec2 = str;
                builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str2);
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
}
