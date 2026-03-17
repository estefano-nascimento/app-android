package androidx.media3.extractor.text;

import androidx.media3.common.DataReader;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class SubtitleTranscodingTrackOutput implements TrackOutput {
    SubtitleParser ColorUtils;
    Format ColorUtilsCompanion;
    final TrackOutput IsEnabledMessageCompanion;
    private final SubtitleParser.Factory ToggleMessage;
    final CueEncoder IsEnabledMessage = new CueEncoder();
    private int ToggleMessageCompanion = 0;
    private int WakelockPlusApi = 0;
    private byte[] Messages_gKt = Util.ColorUtilsCompanion;
    final ParsableByteArray FlutterError = new ParsableByteArray();

    public SubtitleTranscodingTrackOutput(TrackOutput trackOutput, SubtitleParser.Factory factory) {
        this.IsEnabledMessageCompanion = trackOutput;
        this.ToggleMessage = factory;
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(Format format) {
        Assertions.FlutterError(format.MediaBrowserCompatApi21Impl);
        Assertions.ColorUtilsCompanion(MimeTypes.IsEnabledMessageCompanion(format.MediaBrowserCompatApi21Impl) == 3);
        if (!format.equals(this.ColorUtilsCompanion)) {
            this.ColorUtilsCompanion = format;
            this.ColorUtils = this.ToggleMessage.ColorUtils(format) ? this.ToggleMessage.IsEnabledMessage(format) : null;
        }
        if (this.ColorUtils == null) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(format);
            return;
        }
        TrackOutput trackOutput = this.IsEnabledMessageCompanion;
        Format.Builder builder = new Format.Builder(format, (byte) 0);
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("application/x-media3-cues");
        builder.ColorUtilsCompanion = format.MediaBrowserCompatApi21Impl;
        builder.IPostMessageService = Long.MAX_VALUE;
        builder.WakelockPlusApiCompanion = this.ToggleMessage.ColorUtilsCompanion(format);
        trackOutput.ColorUtilsCompanion(new Format(builder, (byte) 0));
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final int FlutterError(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        if (this.ColorUtils == null) {
            return this.IsEnabledMessageCompanion.FlutterError(dataReader, i, z, i2);
        }
        IsEnabledMessage(i);
        int iColorUtilsCompanion = dataReader.ColorUtilsCompanion(this.Messages_gKt, this.WakelockPlusApi, i);
        if (iColorUtilsCompanion != -1) {
            this.WakelockPlusApi += iColorUtilsCompanion;
            return iColorUtilsCompanion;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray, int i, int i2) {
        if (this.ColorUtils == null) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(parsableByteArray, i, i2);
            return;
        }
        IsEnabledMessage(i);
        parsableByteArray.IsEnabledMessageCompanion(this.Messages_gKt, this.WakelockPlusApi, i);
        this.WakelockPlusApi += i;
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final void ColorUtilsCompanion(final long j, final int i, int i2, int i3, TrackOutput.CryptoData cryptoData) {
        if (this.ColorUtils == null) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(j, i, i2, i3, cryptoData);
            return;
        }
        Assertions.FlutterError(cryptoData == null, "DRM on subtitles is not supported");
        int i4 = (this.WakelockPlusApi - i3) - i2;
        this.ColorUtils.IsEnabledMessage(this.Messages_gKt, i4, i2, SubtitleParser.OutputOptions.ColorUtilsCompanion(), new Consumer() { // from class: androidx.media3.extractor.text.SubtitleTranscodingTrackOutput$$ExternalSyntheticLambda0
            @Override // androidx.media3.common.util.Consumer
            public final void FlutterError(Object obj) {
                long j2;
                SubtitleTranscodingTrackOutput subtitleTranscodingTrackOutput = this.ColorUtilsCompanion;
                long j3 = j;
                int i5 = i;
                CuesWithTiming cuesWithTiming = (CuesWithTiming) obj;
                Assertions.IsEnabledMessageCompanion(subtitleTranscodingTrackOutput.ColorUtilsCompanion);
                CueEncoder cueEncoder = subtitleTranscodingTrackOutput.IsEnabledMessage;
                byte[] bArrIsEnabledMessageCompanion = CueEncoder.IsEnabledMessageCompanion(cuesWithTiming.IsEnabledMessage, cuesWithTiming.ColorUtilsCompanion);
                ParsableByteArray parsableByteArray = subtitleTranscodingTrackOutput.FlutterError;
                int length = bArrIsEnabledMessageCompanion.length;
                parsableByteArray.IsEnabledMessage = bArrIsEnabledMessageCompanion;
                parsableByteArray.ColorUtilsCompanion = length;
                parsableByteArray.ColorUtils = 0;
                subtitleTranscodingTrackOutput.IsEnabledMessageCompanion.FlutterError(subtitleTranscodingTrackOutput.FlutterError, bArrIsEnabledMessageCompanion.length);
                if (cuesWithTiming.ColorUtils == C.TIME_UNSET) {
                    Assertions.FlutterError(subtitleTranscodingTrackOutput.ColorUtilsCompanion.MediaBrowserCompat == Long.MAX_VALUE);
                } else {
                    if (subtitleTranscodingTrackOutput.ColorUtilsCompanion.MediaBrowserCompat == Long.MAX_VALUE) {
                        j2 = cuesWithTiming.ColorUtils;
                    } else {
                        j3 = cuesWithTiming.ColorUtils;
                        j2 = subtitleTranscodingTrackOutput.ColorUtilsCompanion.MediaBrowserCompat;
                    }
                    j3 += j2;
                }
                subtitleTranscodingTrackOutput.IsEnabledMessageCompanion.ColorUtilsCompanion(j3, i5, bArrIsEnabledMessageCompanion.length, 0, null);
            }
        });
        int i5 = i4 + i2;
        this.ToggleMessageCompanion = i5;
        if (i5 == this.WakelockPlusApi) {
            this.ToggleMessageCompanion = 0;
            this.WakelockPlusApi = 0;
        }
    }

    private void IsEnabledMessage(int i) {
        int length = this.Messages_gKt.length;
        int i2 = this.WakelockPlusApi;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.ToggleMessageCompanion;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.Messages_gKt;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.ToggleMessageCompanion, bArr2, 0, i3);
        this.ToggleMessageCompanion = 0;
        this.WakelockPlusApi = i3;
        this.Messages_gKt = bArr2;
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final /* synthetic */ void FlutterError(ParsableByteArray parsableByteArray, int i) {
        TrackOutput.CC.ColorUtils(this, parsableByteArray, i);
    }

    @Override // androidx.media3.extractor.TrackOutput
    public final /* synthetic */ int ColorUtils(DataReader dataReader, int i, boolean z) {
        return TrackOutput.CC.IsEnabledMessage(this, dataReader, i, z);
    }
}
