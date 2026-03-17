package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class Ac4Reader implements ElementaryStreamReader {
    private long ArtificialStackFrames;
    int ColorUtils;
    TrackOutput ColorUtilsCompanion;
    boolean FlutterError;
    String IsEnabledMessage;
    boolean IsEnabledMessageCompanion;
    private Format Messages_gKt;
    int ToggleMessage;
    long ToggleMessageCompanion;
    private final ParsableByteArray WakelockPlusApi;
    private final String WakelockPlusApiCodec;
    private final ParsableBitArray WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int WakelockPlusApiCompanioncodec2;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    public Ac4Reader() {
        this(null, 0);
    }

    public Ac4Reader(String str, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[16]);
        this.WakelockPlusApiCompanion = parsableBitArray;
        this.WakelockPlusApi = new ParsableByteArray(parsableBitArray.ColorUtils);
        this.ToggleMessage = 0;
        this.ColorUtils = 0;
        this.FlutterError = false;
        this.IsEnabledMessageCompanion = false;
        this.ToggleMessageCompanion = C.TIME_UNSET;
        this.WakelockPlusApiCodec = str;
        this.WakelockPlusApiCompanioncodec2 = i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.IsEnabledMessage = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.ColorUtilsCompanion = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) {
        Assertions.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i = this.ToggleMessage;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda0 - this.ColorUtils);
                        this.ColorUtilsCompanion.FlutterError(parsableByteArray, iMin);
                        int i2 = this.ColorUtils + iMin;
                        this.ColorUtils = i2;
                        if (i2 == this.WakelockPlusApiCompanionExternalSyntheticLambda0) {
                            Assertions.FlutterError(this.ToggleMessageCompanion != C.TIME_UNSET);
                            this.ColorUtilsCompanion.ColorUtilsCompanion(this.ToggleMessageCompanion, 1, this.WakelockPlusApiCompanionExternalSyntheticLambda0, 0, null);
                            this.ToggleMessageCompanion += this.ArtificialStackFrames;
                            this.ToggleMessage = 0;
                        }
                    }
                } else if (FlutterError(parsableByteArray, this.WakelockPlusApi.IsEnabledMessage)) {
                    ColorUtilsCompanion();
                    ParsableByteArray parsableByteArray2 = this.WakelockPlusApi;
                    Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                    parsableByteArray2.ColorUtils = 0;
                    this.ColorUtilsCompanion.FlutterError(this.WakelockPlusApi, 16);
                    this.ToggleMessage = 2;
                }
            } else if (ColorUtils(parsableByteArray)) {
                this.ToggleMessage = 1;
                this.WakelockPlusApi.IsEnabledMessage[0] = -84;
                this.WakelockPlusApi.IsEnabledMessage[1] = (byte) (this.IsEnabledMessageCompanion ? 65 : 64);
                this.ColorUtils = 2;
            }
        }
    }

    private boolean FlutterError(ParsableByteArray parsableByteArray, byte[] bArr) {
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, 16 - this.ColorUtils);
        parsableByteArray.IsEnabledMessageCompanion(bArr, this.ColorUtils, iMin);
        int i = this.ColorUtils + iMin;
        this.ColorUtils = i;
        return i == 16;
    }

    @RequiresNonNull
    private void ColorUtilsCompanion() {
        ParsableBitArray parsableBitArray = this.WakelockPlusApiCompanion;
        int i = 0 / 8;
        parsableBitArray.FlutterError = 0;
        parsableBitArray.IsEnabledMessage = 0;
        parsableBitArray.FlutterError();
        Ac4Util.SyncFrameInfo syncFrameInfoFlutterError = Ac4Util.FlutterError(this.WakelockPlusApiCompanion);
        if (this.Messages_gKt == null || syncFrameInfoFlutterError.FlutterError != this.Messages_gKt.IPostMessageService || syncFrameInfoFlutterError.ColorUtilsCompanion != this.Messages_gKt.AudioAttributesImplBaseParcelizer || !MimeTypes.AUDIO_AC4.equals(this.Messages_gKt.MediaBrowserCompatApi21Impl)) {
            Format.Builder builder = new Format.Builder();
            builder.WakelockPlusApiCompanioncodec2 = this.IsEnabledMessage;
            builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(MimeTypes.AUDIO_AC4);
            builder.FlutterError = syncFrameInfoFlutterError.FlutterError;
            builder.ICustomTabsServiceStubProxy = syncFrameInfoFlutterError.ColorUtilsCompanion;
            builder._BOUNDARY = this.WakelockPlusApiCodec;
            builder.ICustomTabsService_Parcel = this.WakelockPlusApiCompanioncodec2;
            Format format = new Format(builder, (byte) 0);
            this.Messages_gKt = format;
            this.ColorUtilsCompanion.ColorUtilsCompanion(format);
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = syncFrameInfoFlutterError.IsEnabledMessage;
        this.ArtificialStackFrames = (((long) syncFrameInfoFlutterError.ColorUtils) * 1000000) / ((long) this.Messages_gKt.AudioAttributesImplBaseParcelizer);
    }

    private boolean ColorUtils(ParsableByteArray parsableByteArray) {
        int i;
        while (true) {
            if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils <= 0) {
                return false;
            }
            if (!this.FlutterError) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i2 + 1;
                this.FlutterError = (bArr[i2] & 255) == 172;
            } else {
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i3 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i3 + 1;
                i = bArr2[i3] & 255;
                this.FlutterError = i == 172;
                if (i == 64 || i == 65) {
                    break;
                }
            }
        }
        this.IsEnabledMessageCompanion = i == 65;
        return true;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.ToggleMessage = 0;
        this.ColorUtils = 0;
        this.FlutterError = false;
        this.IsEnabledMessageCompanion = false;
        this.ToggleMessageCompanion = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ToggleMessageCompanion = j;
    }
}
