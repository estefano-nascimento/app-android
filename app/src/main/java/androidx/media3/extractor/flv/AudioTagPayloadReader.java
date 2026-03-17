package androidx.media3.extractor.flv;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.flv.TagPayloadReader;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
final class AudioTagPayloadReader extends TagPayloadReader {
    private static final int[] IsEnabledMessage = {5512, 11025, 22050, 44100};
    private int ColorUtils;
    private boolean ColorUtilsCompanion;
    private boolean IsEnabledMessageCompanion;

    public AudioTagPayloadReader(TrackOutput trackOutput) {
        super(trackOutput);
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected final boolean FlutterError(ParsableByteArray parsableByteArray) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.ColorUtilsCompanion) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i + 1;
            int i2 = bArr[i] & 255;
            int i3 = (i2 >> 4) & 15;
            this.ColorUtils = i3;
            if (i3 == 2) {
                int i4 = IsEnabledMessage[(i2 >> 2) & 3];
                Format.Builder builder = new Format.Builder();
                builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MPEG);
                builder.FlutterError = 1;
                builder.ICustomTabsServiceStubProxy = i4;
                this.FlutterError.ColorUtilsCompanion(new Format(builder, (byte) 0));
                this.IsEnabledMessageCompanion = true;
            } else if (i3 == 7 || i3 == 8) {
                String str = i3 == 7 ? com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_ALAW : com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_MLAW;
                Format.Builder builder2 = new Format.Builder();
                builder2.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(str);
                builder2.FlutterError = 1;
                builder2.ICustomTabsServiceStubProxy = 8000;
                this.FlutterError.ColorUtilsCompanion(new Format(builder2, (byte) 0));
                this.IsEnabledMessageCompanion = true;
            } else if (i3 != 10) {
                StringBuilder sb = new StringBuilder("Audio format not supported: ");
                sb.append(this.ColorUtils);
                throw new TagPayloadReader.UnsupportedFormatException(sb.toString());
            }
            this.ColorUtilsCompanion = true;
        } else {
            parsableByteArray.IsEnabledMessageCompanion(1);
        }
        return true;
    }

    @Override // androidx.media3.extractor.flv.TagPayloadReader
    protected final boolean IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, long j) throws ParserException {
        if (this.ColorUtils != 2) {
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i + 1;
            int i2 = bArr[i] & 255;
            if (i2 != 0 || this.IsEnabledMessageCompanion) {
                if (this.ColorUtils == 10 && i2 != 1) {
                    return false;
                }
                int i3 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
                this.FlutterError.FlutterError(parsableByteArray, i3);
                this.FlutterError.ColorUtilsCompanion(j, 1, i3, 0, null);
                return true;
            }
            int i4 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
            byte[] bArr2 = new byte[i4];
            parsableByteArray.IsEnabledMessageCompanion(bArr2, 0, i4);
            AacUtil.Config configIsEnabledMessageCompanion = AacUtil.IsEnabledMessageCompanion(bArr2);
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = MimeTypes.ArtificialStackFrames(com.appsamurai.storyly.exoplayer2.common.util.MimeTypes.AUDIO_AAC);
            builder.ColorUtilsCompanion = configIsEnabledMessageCompanion.ColorUtils;
            builder.FlutterError = configIsEnabledMessageCompanion.IsEnabledMessageCompanion;
            builder.ICustomTabsServiceStubProxy = configIsEnabledMessageCompanion.FlutterError;
            builder._CREATION = Collections.singletonList(bArr2);
            this.FlutterError.ColorUtilsCompanion(new Format(builder, (byte) 0));
            this.IsEnabledMessageCompanion = true;
            return false;
        }
        int i5 = parsableByteArray.ColorUtilsCompanion - parsableByteArray.ColorUtils;
        this.FlutterError.FlutterError(parsableByteArray, i5);
        this.FlutterError.ColorUtilsCompanion(j, 1, i5, 0, null);
        return true;
    }
}
