package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class MpegAudioReader implements ElementaryStreamReader {
    private long ArtificialStackFrames;
    private int ColorUtils;
    private boolean ColorUtilsCompanion;
    private long FlutterError;
    private int IsEnabledMessage;
    private String IsEnabledMessageCompanion;
    private final ParsableByteArray Messages_gKt;
    private boolean ToggleMessage;
    private TrackOutput ToggleMessageCompanion;
    private final MpegAudioUtil.Header WakelockPlusApi;
    private final int WakelockPlusApiCodec;
    private final String WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    public MpegAudioReader() {
        this(null, 0);
    }

    public MpegAudioReader(String str, int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        this.Messages_gKt = parsableByteArray;
        parsableByteArray.IsEnabledMessage[0] = -1;
        this.WakelockPlusApi = new MpegAudioUtil.Header();
        this.ArtificialStackFrames = C.TIME_UNSET;
        this.WakelockPlusApiCompanion = str;
        this.WakelockPlusApiCodec = i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.IsEnabledMessageCompanion = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.ToggleMessageCompanion = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) {
        Assertions.IsEnabledMessageCompanion(this.ToggleMessageCompanion);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            int i = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            boolean z = false;
            if (i == 0) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                int i3 = parsableByteArray.ColorUtilsCompanion;
                while (true) {
                    if (i2 < i3) {
                        byte b = bArr[i2];
                        boolean z2 = (b & 255) == 255;
                        boolean z3 = this.ToggleMessage && (b & 224) == 224;
                        this.ToggleMessage = z2;
                        if (z3) {
                            int i4 = i2 + 1;
                            Assertions.ColorUtilsCompanion(i4 >= 0 && i4 <= parsableByteArray.ColorUtilsCompanion);
                            parsableByteArray.ColorUtils = i4;
                            this.ToggleMessage = false;
                            this.Messages_gKt.IsEnabledMessage[1] = bArr[i2];
                            this.ColorUtils = 2;
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
                        } else {
                            i2++;
                        }
                    } else {
                        if (i3 >= 0 && i3 <= parsableByteArray.ColorUtilsCompanion) {
                            z = true;
                        }
                        Assertions.ColorUtilsCompanion(z);
                        parsableByteArray.ColorUtils = i3;
                    }
                }
            } else if (i == 1) {
                int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, 4 - this.ColorUtils);
                parsableByteArray.IsEnabledMessageCompanion(this.Messages_gKt.IsEnabledMessage, this.ColorUtils, iMin);
                int i5 = this.ColorUtils + iMin;
                this.ColorUtils = i5;
                if (i5 >= 4) {
                    ParsableByteArray parsableByteArray2 = this.Messages_gKt;
                    Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                    parsableByteArray2.ColorUtils = 0;
                    if (this.WakelockPlusApi.ColorUtils(this.Messages_gKt.FlutterError())) {
                        this.IsEnabledMessage = this.WakelockPlusApi.ColorUtils;
                        if (!this.ColorUtilsCompanion) {
                            this.FlutterError = (((long) this.WakelockPlusApi.WakelockPlusApiCompanion) * 1000000) / ((long) this.WakelockPlusApi.ColorUtilsCompanion);
                            Format.Builder builder = new Format.Builder();
                            builder.WakelockPlusApiCompanioncodec2 = this.IsEnabledMessageCompanion;
                            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(this.WakelockPlusApi.IsEnabledMessage);
                            builder.ICustomTabsCallback = 4096;
                            builder.FlutterError = this.WakelockPlusApi.FlutterError;
                            builder.ICustomTabsServiceStubProxy = this.WakelockPlusApi.ColorUtilsCompanion;
                            builder._BOUNDARY = this.WakelockPlusApiCompanion;
                            builder.ICustomTabsService_Parcel = this.WakelockPlusApiCodec;
                            this.ToggleMessageCompanion.ColorUtilsCompanion(new Format(builder, (byte) 0));
                            this.ColorUtilsCompanion = true;
                        }
                        ParsableByteArray parsableByteArray3 = this.Messages_gKt;
                        Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
                        parsableByteArray3.ColorUtils = 0;
                        this.ToggleMessageCompanion.FlutterError(this.Messages_gKt, 4);
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2;
                    } else {
                        this.ColorUtils = 0;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                int iMin2 = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.IsEnabledMessage - this.ColorUtils);
                this.ToggleMessageCompanion.FlutterError(parsableByteArray, iMin2);
                int i6 = this.ColorUtils + iMin2;
                this.ColorUtils = i6;
                if (i6 >= this.IsEnabledMessage) {
                    Assertions.FlutterError(this.ArtificialStackFrames != C.TIME_UNSET);
                    this.ToggleMessageCompanion.ColorUtilsCompanion(this.ArtificialStackFrames, 1, this.IsEnabledMessage, 0, null);
                    this.ArtificialStackFrames += this.FlutterError;
                    this.ColorUtils = 0;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        this.ColorUtils = 0;
        this.ToggleMessage = false;
        this.ArtificialStackFrames = C.TIME_UNSET;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.ArtificialStackFrames = j;
    }
}
