package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.ts.TsPayloadReader;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.Ints;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class DtsReader implements ElementaryStreamReader {
    private int ArtificialStackFrames;
    private Format ColorUtils;
    private int ColorUtilsCompanion;
    private int FlutterError;
    private String IsEnabledMessage;
    private long Messages_gKt;
    private TrackOutput ToggleMessage;
    private final ParsableByteArray ToggleMessageCompanion;
    private final int WakelockPlusApi;
    private final String WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private int WakelockPlusApiCodec = 0;
    private long WakelockPlusApiCompanionExternalSyntheticLambda0 = C.TIME_UNSET;
    private final AtomicInteger WakelockPlusApiCompanioncodec2 = new AtomicInteger();
    private int IsEnabledMessageCompanion = -1;
    private int CoroutineDebuggingKt = -1;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void ColorUtilsCompanion(boolean z) {
    }

    public DtsReader(String str, int i, int i2) {
        this.ToggleMessageCompanion = new ParsableByteArray(new byte[i2]);
        this.WakelockPlusApiCompanion = str;
        this.WakelockPlusApi = i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage() {
        this.WakelockPlusApiCodec = 0;
        this.FlutterError = 0;
        this.ArtificialStackFrames = 0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = C.TIME_UNSET;
        this.WakelockPlusApiCompanioncodec2.set(0);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.FlutterError();
        if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
            this.IsEnabledMessage = trackIdGenerator.IsEnabledMessage;
            if (trackIdGenerator.ColorUtils != Integer.MIN_VALUE) {
                this.ToggleMessage = extractorOutput.IsEnabledMessage(trackIdGenerator.ColorUtils, 1);
                return;
            }
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
        throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void IsEnabledMessage(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.IsEnabledMessageCompanion(this.ToggleMessage);
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            switch (this.WakelockPlusApiCodec) {
                case 0:
                    while (true) {
                        if (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
                            int i = this.ArtificialStackFrames << 8;
                            this.ArtificialStackFrames = i;
                            byte[] bArr = parsableByteArray.IsEnabledMessage;
                            int i2 = parsableByteArray.ColorUtils;
                            parsableByteArray.ColorUtils = i2 + 1;
                            int i3 = i | (bArr[i2] & 255);
                            this.ArtificialStackFrames = i3;
                            int iFlutterError = DtsUtil.FlutterError(i3);
                            this.ColorUtilsCompanion = iFlutterError;
                            if (iFlutterError != 0) {
                                byte[] bArr2 = this.ToggleMessageCompanion.IsEnabledMessage;
                                int i4 = this.ArtificialStackFrames;
                                bArr2[0] = (byte) ((i4 >> 24) & 255);
                                bArr2[1] = (byte) ((i4 >> 16) & 255);
                                bArr2[2] = (byte) ((i4 >> 8) & 255);
                                bArr2[3] = (byte) (i4 & 255);
                                this.FlutterError = 4;
                                this.ArtificialStackFrames = 0;
                                int i5 = this.ColorUtilsCompanion;
                                if (i5 == 3 || i5 == 4) {
                                    this.WakelockPlusApiCodec = 4;
                                } else if (i5 != 1) {
                                    this.WakelockPlusApiCodec = 2;
                                } else {
                                    this.WakelockPlusApiCodec = 1;
                                }
                                break;
                            }
                        }
                    }
                    break;
                case 1:
                    if (IsEnabledMessage(parsableByteArray, this.ToggleMessageCompanion.IsEnabledMessage, 18)) {
                        byte[] bArr3 = this.ToggleMessageCompanion.IsEnabledMessage;
                        if (this.ColorUtils == null) {
                            Format formatIsEnabledMessageCompanion = DtsUtil.IsEnabledMessageCompanion(bArr3, this.IsEnabledMessage, this.WakelockPlusApiCompanion, this.WakelockPlusApi);
                            this.ColorUtils = formatIsEnabledMessageCompanion;
                            this.ToggleMessage.ColorUtilsCompanion(formatIsEnabledMessageCompanion);
                        }
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = DtsUtil.IsEnabledMessage(bArr3);
                        this.Messages_gKt = Ints.checkedCast(Util.ColorUtils(DtsUtil.ColorUtilsCompanion(bArr3), this.ColorUtils.AudioAttributesImplBaseParcelizer));
                        ParsableByteArray parsableByteArray2 = this.ToggleMessageCompanion;
                        Assertions.ColorUtilsCompanion(parsableByteArray2.ColorUtilsCompanion >= 0);
                        parsableByteArray2.ColorUtils = 0;
                        this.ToggleMessage.FlutterError(this.ToggleMessageCompanion, 18);
                        this.WakelockPlusApiCodec = 6;
                    }
                    break;
                case 2:
                    if (IsEnabledMessage(parsableByteArray, this.ToggleMessageCompanion.IsEnabledMessage, 7)) {
                        this.IsEnabledMessageCompanion = DtsUtil.FlutterError(this.ToggleMessageCompanion.IsEnabledMessage);
                        this.WakelockPlusApiCodec = 3;
                    }
                    break;
                case 3:
                    if (IsEnabledMessage(parsableByteArray, this.ToggleMessageCompanion.IsEnabledMessage, this.IsEnabledMessageCompanion)) {
                        DtsUtil.DtsHeader dtsHeaderColorUtils = DtsUtil.ColorUtils(this.ToggleMessageCompanion.IsEnabledMessage);
                        ColorUtilsCompanion(dtsHeaderColorUtils);
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = dtsHeaderColorUtils.IsEnabledMessageCompanion;
                        this.Messages_gKt = dtsHeaderColorUtils.ColorUtilsCompanion != C.TIME_UNSET ? dtsHeaderColorUtils.ColorUtilsCompanion : 0L;
                        ParsableByteArray parsableByteArray3 = this.ToggleMessageCompanion;
                        Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
                        parsableByteArray3.ColorUtils = 0;
                        this.ToggleMessage.FlutterError(this.ToggleMessageCompanion, this.IsEnabledMessageCompanion);
                        this.WakelockPlusApiCodec = 6;
                    }
                    break;
                case 4:
                    if (IsEnabledMessage(parsableByteArray, this.ToggleMessageCompanion.IsEnabledMessage, 6)) {
                        int iIsEnabledMessageCompanion = DtsUtil.IsEnabledMessageCompanion(this.ToggleMessageCompanion.IsEnabledMessage);
                        this.CoroutineDebuggingKt = iIsEnabledMessageCompanion;
                        int i6 = this.FlutterError;
                        if (i6 > iIsEnabledMessageCompanion) {
                            int i7 = i6 - iIsEnabledMessageCompanion;
                            this.FlutterError = i6 - i7;
                            int i8 = parsableByteArray.ColorUtils - i7;
                            Assertions.ColorUtilsCompanion(i8 >= 0 && i8 <= parsableByteArray.ColorUtilsCompanion);
                            parsableByteArray.ColorUtils = i8;
                        }
                        this.WakelockPlusApiCodec = 5;
                    }
                    break;
                case 5:
                    if (IsEnabledMessage(parsableByteArray, this.ToggleMessageCompanion.IsEnabledMessage, this.CoroutineDebuggingKt)) {
                        DtsUtil.DtsHeader dtsHeaderIsEnabledMessage = DtsUtil.IsEnabledMessage(this.ToggleMessageCompanion.IsEnabledMessage, this.WakelockPlusApiCompanioncodec2);
                        if (this.ColorUtilsCompanion == 3) {
                            ColorUtilsCompanion(dtsHeaderIsEnabledMessage);
                        }
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = dtsHeaderIsEnabledMessage.IsEnabledMessageCompanion;
                        this.Messages_gKt = dtsHeaderIsEnabledMessage.ColorUtilsCompanion != C.TIME_UNSET ? dtsHeaderIsEnabledMessage.ColorUtilsCompanion : 0L;
                        ParsableByteArray parsableByteArray4 = this.ToggleMessageCompanion;
                        Assertions.ColorUtilsCompanion(parsableByteArray4.ColorUtilsCompanion >= 0);
                        parsableByteArray4.ColorUtils = 0;
                        this.ToggleMessage.FlutterError(this.ToggleMessageCompanion, this.CoroutineDebuggingKt);
                        this.WakelockPlusApiCodec = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1 - this.FlutterError);
                    this.ToggleMessage.FlutterError(parsableByteArray, iMin);
                    int i9 = this.FlutterError + iMin;
                    this.FlutterError = i9;
                    if (i9 == this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                        Assertions.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0 != C.TIME_UNSET);
                        this.ToggleMessage.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ColorUtilsCompanion == 4 ? 0 : 1, this.WakelockPlusApiCompanionExternalSyntheticLambda1, 0, null);
                        this.WakelockPlusApiCompanionExternalSyntheticLambda0 += this.Messages_gKt;
                        this.WakelockPlusApiCodec = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @RequiresNonNull
    private void ColorUtilsCompanion(DtsUtil.DtsHeader dtsHeader) {
        Format.Builder builder;
        if (dtsHeader.ToggleMessageCompanion == -2147483647 || dtsHeader.FlutterError == -1) {
            return;
        }
        if (this.ColorUtils != null && dtsHeader.FlutterError == this.ColorUtils.IPostMessageService && dtsHeader.ToggleMessageCompanion == this.ColorUtils.AudioAttributesImplBaseParcelizer && Util.IsEnabledMessageCompanion(dtsHeader.ColorUtils, this.ColorUtils.MediaBrowserCompatApi21Impl)) {
            return;
        }
        Format format = this.ColorUtils;
        if (format == null) {
            builder = new Format.Builder();
        } else {
            builder = new Format.Builder(format, (byte) 0);
        }
        builder.WakelockPlusApiCompanioncodec2 = this.IsEnabledMessage;
        builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(dtsHeader.ColorUtils);
        builder.FlutterError = dtsHeader.FlutterError;
        builder.ICustomTabsServiceStubProxy = dtsHeader.ToggleMessageCompanion;
        builder._BOUNDARY = this.WakelockPlusApiCompanion;
        builder.ICustomTabsService_Parcel = this.WakelockPlusApi;
        Format format2 = new Format(builder, (byte) 0);
        this.ColorUtils = format2;
        this.ToggleMessage.ColorUtilsCompanion(format2);
    }

    private boolean IsEnabledMessage(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils, i - this.FlutterError);
        parsableByteArray.IsEnabledMessageCompanion(bArr, this.FlutterError, iMin);
        int i2 = this.FlutterError + iMin;
        this.FlutterError = i2;
        return i2 == i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    public final void FlutterError(long j, int i) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j;
    }
}
