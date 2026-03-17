package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPacket;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.adobe.marketing.mobile.internal.configuration.ConfigurationDownloader;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class RtpMp4aReader implements RtpPayloadReader {
    private final int ColorUtils;
    private long ColorUtilsCompanion;
    private int FlutterError;
    private final RtpPayloadFormat IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private int ToggleMessage;
    private TrackOutput WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    public RtpMp4aReader(RtpPayloadFormat rtpPayloadFormat) {
        int iIsEnabledMessage;
        this.IsEnabledMessage = rtpPayloadFormat;
        try {
            String str = rtpPayloadFormat.IsEnabledMessageCompanion.get(ConfigurationDownloader.CONFIG_CACHE_NAME);
            if (str == null || str.length() % 2 != 0) {
                iIsEnabledMessage = 0;
            } else {
                ParsableBitArray parsableBitArray = new ParsableBitArray(Util.ColorUtilsCompanion(str));
                int iIsEnabledMessage2 = parsableBitArray.IsEnabledMessage(1);
                if (iIsEnabledMessage2 == 0) {
                    Assertions.FlutterError(parsableBitArray.IsEnabledMessage(1) == 1, "Only supports allStreamsSameTimeFraming.");
                    iIsEnabledMessage = parsableBitArray.IsEnabledMessage(6);
                    Assertions.FlutterError(parsableBitArray.IsEnabledMessage(4) == 0, "Only suppors one program.");
                    Assertions.FlutterError(parsableBitArray.IsEnabledMessage(3) == 0, "Only suppors one layer.");
                } else {
                    StringBuilder sb = new StringBuilder("unsupported audio mux version: ");
                    sb.append(iIsEnabledMessage2);
                    throw ParserException.IsEnabledMessage(sb.toString(), null);
                }
            }
            this.ColorUtils = iIsEnabledMessage + 1;
            this.IsEnabledMessageCompanion = C.TIME_UNSET;
            this.ToggleMessage = -1;
            this.FlutterError = 0;
            this.WakelockPlusApiCompanion = 0L;
            this.ColorUtilsCompanion = C.TIME_UNSET;
        } catch (ParserException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 2);
        this.WakelockPlusApi = trackOutputIsEnabledMessage;
        ((TrackOutput) Util.ColorUtilsCompanion(trackOutputIsEnabledMessage)).ColorUtilsCompanion(this.IsEnabledMessage.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        Assertions.FlutterError(this.IsEnabledMessageCompanion == C.TIME_UNSET);
        this.IsEnabledMessageCompanion = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        Assertions.IsEnabledMessageCompanion(this.WakelockPlusApi);
        int iIsEnabledMessage = RtpPacket.IsEnabledMessage(this.ToggleMessage);
        if (this.FlutterError > 0 && iIsEnabledMessage < i) {
            ColorUtils();
        }
        for (int i2 = 0; i2 < this.ColorUtils; i2++) {
            int i3 = 0;
            while (parsableByteArray.ColorUtils < parsableByteArray.ColorUtilsCompanion) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i4 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i4 + 1;
                int i5 = bArr[i4] & 255;
                i3 += i5;
                if (i5 != 255) {
                    break;
                }
            }
            this.WakelockPlusApi.FlutterError(parsableByteArray, i3);
            this.FlutterError += i3;
        }
        this.ColorUtilsCompanion = RtpReaderUtils.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j, this.IsEnabledMessageCompanion, this.IsEnabledMessage.FlutterError);
        if (z) {
            ColorUtils();
        }
        this.ToggleMessage = i;
    }

    private void ColorUtils() {
        ((TrackOutput) Assertions.FlutterError(this.WakelockPlusApi)).ColorUtilsCompanion(this.ColorUtilsCompanion, 1, this.FlutterError, 0, null);
        this.FlutterError = 0;
        this.ColorUtilsCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.FlutterError = 0;
        this.WakelockPlusApiCompanion = j2;
    }
}
