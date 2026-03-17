package androidx.media3.exoplayer.rtsp.reader;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.rtsp.RtpPayloadFormat;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class RtpAc3Reader implements RtpPayloadReader {
    private final RtpPayloadFormat ColorUtilsCompanion;
    private long FlutterError;
    private int IsEnabledMessage;
    private TrackOutput ToggleMessageCompanion;
    private long WakelockPlusApi;
    private final ParsableBitArray ColorUtils = new ParsableBitArray();
    private long IsEnabledMessageCompanion = C.TIME_UNSET;

    public RtpAc3Reader(RtpPayloadFormat rtpPayloadFormat) {
        this.ColorUtilsCompanion = rtpPayloadFormat;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput, int i) {
        TrackOutput trackOutputIsEnabledMessage = extractorOutput.IsEnabledMessage(i, 1);
        this.ToggleMessageCompanion = trackOutputIsEnabledMessage;
        trackOutputIsEnabledMessage.ColorUtilsCompanion(this.ColorUtilsCompanion.ColorUtils);
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void FlutterError(long j) {
        Assertions.FlutterError(this.IsEnabledMessageCompanion == C.TIME_UNSET);
        this.IsEnabledMessageCompanion = j;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void ColorUtilsCompanion(ParsableByteArray parsableByteArray, long j, int i, boolean z) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i2 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i2 + 1;
        int i3 = bArr[i2] & 3;
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i4 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i4 + 1;
        int i5 = bArr2[i4] & 255;
        long jColorUtilsCompanion = RtpReaderUtils.ColorUtilsCompanion(this.WakelockPlusApi, j, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.FlutterError);
        if (i3 == 0) {
            if (this.IsEnabledMessage > 0) {
                FlutterError();
            }
            if (i5 != 1) {
                ParsableBitArray parsableBitArray = this.ColorUtils;
                byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                int length = bArr3.length;
                parsableBitArray.ColorUtils = bArr3;
                parsableBitArray.FlutterError = 0;
                parsableBitArray.IsEnabledMessage = 0;
                parsableBitArray.ColorUtilsCompanion = length;
                this.ColorUtils.IsEnabledMessageCompanion(2);
                for (int i6 = 0; i6 < i5; i6++) {
                    Ac3Util.SyncFrameInfo syncFrameInfoFlutterError = Ac3Util.FlutterError(this.ColorUtils);
                    ((TrackOutput) Assertions.FlutterError(this.ToggleMessageCompanion)).FlutterError(parsableByteArray, syncFrameInfoFlutterError.ColorUtilsCompanion);
                    ((TrackOutput) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).ColorUtilsCompanion(jColorUtilsCompanion, 1, syncFrameInfoFlutterError.ColorUtilsCompanion, 0, null);
                    jColorUtilsCompanion += ((long) (syncFrameInfoFlutterError.ColorUtils / syncFrameInfoFlutterError.WakelockPlusApi)) * 1000000;
                    this.ColorUtils.IsEnabledMessageCompanion(syncFrameInfoFlutterError.ColorUtilsCompanion);
                }
                return;
            }
            int i7 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            ((TrackOutput) Assertions.FlutterError(this.ToggleMessageCompanion)).FlutterError(parsableByteArray, i7);
            ((TrackOutput) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).ColorUtilsCompanion(jColorUtilsCompanion, 1, i7, 0, null);
            return;
        }
        if (i3 == 1 || i3 == 2) {
            if (this.IsEnabledMessage > 0) {
                FlutterError();
            }
        } else if (i3 != 3) {
            throw new IllegalArgumentException(String.valueOf(i3));
        }
        int i8 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        ((TrackOutput) Assertions.FlutterError(this.ToggleMessageCompanion)).FlutterError(parsableByteArray, i8);
        this.IsEnabledMessage += i8;
        this.FlutterError = jColorUtilsCompanion;
        if (z && i3 == 3) {
            FlutterError();
        }
    }

    private void FlutterError() {
        ((TrackOutput) Util.ColorUtilsCompanion(this.ToggleMessageCompanion)).ColorUtilsCompanion(this.FlutterError, 1, this.IsEnabledMessage, 0, null);
        this.IsEnabledMessage = 0;
    }

    @Override // androidx.media3.exoplayer.rtsp.reader.RtpPayloadReader
    public final void IsEnabledMessageCompanion(long j, long j2) {
        this.IsEnabledMessageCompanion = j;
        this.WakelockPlusApi = j2;
    }
}
