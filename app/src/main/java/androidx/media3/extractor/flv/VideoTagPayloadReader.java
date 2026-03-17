package androidx.media3.extractor.flv;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.flv.TagPayloadReader;
import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes6.dex */
final class VideoTagPayloadReader extends TagPayloadReader {
    private boolean ColorUtils;
    private final ParsableByteArray ColorUtilsCompanion;
    private boolean IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private final ParsableByteArray Messages_gKt;
    private int ToggleMessage;

    public VideoTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
        this.Messages_gKt = new ParsableByteArray(NalUnitUtil.ColorUtils);
        this.ColorUtilsCompanion = new ParsableByteArray(4);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected final boolean FlutterError(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        byte b = bArr[i];
        int i2 = ((b & 255) >> 4) & 15;
        int i3 = b & Ascii.SI;
        if (i3 == 7) {
            this.IsEnabledMessageCompanion = i2;
            return i2 != 5;
        }
        StringBuilder sb = new StringBuilder("Video format not supported: ");
        sb.append(i3);
        throw new TagPayloadReader.UnsupportedFormatException(sb.toString());
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected final boolean IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, long j) throws ParserException {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr[i] & 255;
        byte[] bArr2 = parsableByteArray.IsEnabledMessage;
        int i3 = parsableByteArray.ColorUtils;
        byte b = bArr2[i3];
        byte b2 = bArr2[i3 + 1];
        parsableByteArray.ColorUtils = i3 + 3;
        long j2 = (bArr2[i3 + 2] & 255) | ((b2 & 255) << 8) | (((b & 255) << 24) >> 8);
        if (i2 == 0 && !this.IsEnabledMessage) {
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(new byte[parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils]);
            parsableByteArray.IsEnabledMessageCompanion(parsableByteArray2.IsEnabledMessage, 0, parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils);
            AvcConfig avcConfigColorUtilsCompanion = AvcConfig.ColorUtilsCompanion(parsableByteArray2);
            this.ToggleMessage = avcConfigColorUtilsCompanion.Messages_gKt;
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames("video/avc");
            builder.ColorUtilsCompanion = avcConfigColorUtilsCompanion.IsEnabledMessageCompanion;
            builder.IPostMessageServiceStub = avcConfigColorUtilsCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0;
            builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = avcConfigColorUtilsCompanion.WakelockPlusApi;
            builder.ICustomTabsService = avcConfigColorUtilsCompanion.WakelockPlusApiCompanioncodec2;
            builder._CREATION = avcConfigColorUtilsCompanion.WakelockPlusApiCompanion;
            this.FlutterError.ColorUtilsCompanion(new Format(builder, (byte) 0));
            this.IsEnabledMessage = true;
            return false;
        }
        if (i2 != 1 || !this.IsEnabledMessage) {
            return false;
        }
        int i4 = this.IsEnabledMessageCompanion == 1 ? 1 : 0;
        if (!this.ColorUtils && i4 == 0) {
            return false;
        }
        byte[] bArr3 = this.ColorUtilsCompanion.IsEnabledMessage;
        bArr3[0] = 0;
        bArr3[1] = 0;
        bArr3[2] = 0;
        int i5 = this.ToggleMessage;
        int i6 = 0;
        while (parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils > 0) {
            parsableByteArray.IsEnabledMessageCompanion(this.ColorUtilsCompanion.IsEnabledMessage, 4 - i5, this.ToggleMessage);
            ParsableByteArray parsableByteArray3 = this.ColorUtilsCompanion;
            Assertions.ColorUtilsCompanion(parsableByteArray3.ColorUtilsCompanion >= 0);
            parsableByteArray3.ColorUtils = 0;
            int i_BOUNDARY = this.ColorUtilsCompanion._BOUNDARY();
            ParsableByteArray parsableByteArray4 = this.Messages_gKt;
            Assertions.ColorUtilsCompanion(parsableByteArray4.ColorUtilsCompanion >= 0);
            parsableByteArray4.ColorUtils = 0;
            this.FlutterError.FlutterError(this.Messages_gKt, 4);
            this.FlutterError.FlutterError(parsableByteArray, i_BOUNDARY);
            i6 = i6 + 4 + i_BOUNDARY;
        }
        this.FlutterError.ColorUtilsCompanion(j + (j2 * 1000), i4, i6, 0, null);
        this.ColorUtils = true;
        return true;
    }
}
