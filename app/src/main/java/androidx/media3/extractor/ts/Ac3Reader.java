package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class Ac3Reader implements ElementaryStreamReader {
    String ColorUtils;
    boolean ColorUtilsCompanion;
    int FlutterError;
    TrackOutput IsEnabledMessage;
    int IsEnabledMessageCompanion;
    private final ParsableByteArray Messages_gKt;
    private final ParsableBitArray ToggleMessage;
    long ToggleMessageCompanion;
    private final String WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private Format WakelockPlusApiCompanion;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    public Ac3Reader() {
        this(null, 0);
    }

    public Ac3Reader(String str, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[128]);
        this.ToggleMessage = parsableBitArray;
        this.Messages_gKt = new ParsableByteArray(parsableBitArray.ColorUtils);
        this.FlutterError = 0;
        this.ToggleMessageCompanion = C.TIME_UNSET;
        this.WakelockPlusApi = str;
        this.WakelockPlusApiCodec = i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.ColorUtils = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.IsEnabledMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) {
        Assertions.IsEnabledMessageCompanion(this.IsEnabledMessage);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i = this.FlutterError;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.WakelockPlusApiCompanioncodec2 - this.IsEnabledMessageCompanion);
                        this.IsEnabledMessage.FlutterError(parsableByteArray, iMin);
                        int i2 = this.IsEnabledMessageCompanion + iMin;
                        this.IsEnabledMessageCompanion = i2;
                        if (i2 == this.WakelockPlusApiCompanioncodec2) {
                            Assertions.FlutterError(this.ToggleMessageCompanion != C.TIME_UNSET);
                            this.IsEnabledMessage.ColorUtilsCompanion(this.ToggleMessageCompanion, 1, this.WakelockPlusApiCompanioncodec2, 0, null);
                            this.ToggleMessageCompanion += this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            this.FlutterError = 0;
                        }
                    }
                } else if (FlutterError(parsableByteArray, this.Messages_gKt.IsEnabledMessage)) {
                    IsEnabledMessageCompanion();
                    ParsableByteArray parsableByteArray2 = this.Messages_gKt;
                    Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                    parsableByteArray2.ColorUtils = 0;
                    this.IsEnabledMessage.FlutterError(this.Messages_gKt, 128);
                    this.FlutterError = 2;
                }
            } else if (ColorUtils(parsableByteArray)) {
                this.FlutterError = 1;
                this.Messages_gKt.IsEnabledMessage[0] = Ascii.VT;
                this.Messages_gKt.IsEnabledMessage[1] = 119;
                this.IsEnabledMessageCompanion = 2;
            }
        }
    }

    private boolean FlutterError(ParsableByteArray parsableByteArray, byte[] bArr) {
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, 128 - this.IsEnabledMessageCompanion);
        parsableByteArray.IsEnabledMessageCompanion(bArr, this.IsEnabledMessageCompanion, iMin);
        int i = this.IsEnabledMessageCompanion + iMin;
        this.IsEnabledMessageCompanion = i;
        return i == 128;
    }

    @RequiresNonNull
    private void IsEnabledMessageCompanion() {
        ParsableBitArray parsableBitArray = this.ToggleMessage;
        int i = 0 / 8;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.FlutterError();
        Ac3Util.SyncFrameInfo syncFrameInfoFlutterError = Ac3Util.FlutterError(this.ToggleMessage);
        if (this.WakelockPlusApiCompanion == null || syncFrameInfoFlutterError.IsEnabledMessage != this.WakelockPlusApiCompanion.IPostMessageService || syncFrameInfoFlutterError.WakelockPlusApi != this.WakelockPlusApiCompanion.AudioAttributesImplBaseParcelizer || !Util.IsEnabledMessageCompanion(syncFrameInfoFlutterError.FlutterError, this.WakelockPlusApiCompanion.MediaBrowserCompatApi21Impl)) {
            Format.Builder builder = new Format.Builder();
            builder.WakelockPlusApiCompanioncodec2 = this.ColorUtils;
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(syncFrameInfoFlutterError.FlutterError);
            builder.FlutterError = syncFrameInfoFlutterError.IsEnabledMessage;
            builder.ICustomTabsServiceStubProxy = syncFrameInfoFlutterError.WakelockPlusApi;
            builder._BOUNDARY = this.WakelockPlusApi;
            builder.ICustomTabsService_Parcel = this.WakelockPlusApiCodec;
            builder.ICustomTabsServiceDefault = syncFrameInfoFlutterError.IsEnabledMessageCompanion;
            if (com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AC3.equals(syncFrameInfoFlutterError.FlutterError)) {
                builder.IsEnabledMessageCompanion = syncFrameInfoFlutterError.IsEnabledMessageCompanion;
            }
            Format format = new Format(builder, (byte) 0);
            this.WakelockPlusApiCompanion = format;
            this.IsEnabledMessage.ColorUtilsCompanion(format);
        }
        this.WakelockPlusApiCompanioncodec2 = syncFrameInfoFlutterError.ColorUtilsCompanion;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = (((long) syncFrameInfoFlutterError.ColorUtils) * 1000000) / ((long) this.WakelockPlusApiCompanion.AudioAttributesImplBaseParcelizer);
    }

    private boolean ColorUtils(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils <= 0) {
                return false;
            }
            if (!this.ColorUtilsCompanion) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i + 1;
                this.ColorUtilsCompanion = (bArr[i] & 255) == 11;
            } else {
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i2 + 1;
                int i3 = bArr2[i2] & 255;
                if (i3 == 119) {
                    this.ColorUtilsCompanion = false;
                    return true;
                }
                this.ColorUtilsCompanion = i3 == 11;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.FlutterError = 0;
        this.IsEnabledMessageCompanion = 0;
        this.ColorUtilsCompanion = false;
        this.ToggleMessageCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ToggleMessageCompanion = j;
    }
}
