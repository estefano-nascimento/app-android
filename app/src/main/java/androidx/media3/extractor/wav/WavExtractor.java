package androidx.media3.extractor.wav;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.WavUtil;
import androidx.media3.extractor.text.SubtitleParser;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes6.dex */
public final class WavExtractor implements Extractor {
    public static final ExtractorsFactory IsEnabledMessageCompanion = new ExtractorsFactory() { // from class: androidx.media3.extractor.wav.WavExtractor$$ExternalSyntheticLambda0
        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory ColorUtils(SubtitleParser.Factory factory) {
            return ExtractorsFactory.CC.ColorUtilsCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ ExtractorsFactory FlutterError(boolean z) {
            return ExtractorsFactory.CC.ColorUtils(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final /* synthetic */ Extractor[] FlutterError(Uri uri, Map map) {
            return ExtractorsFactory.CC.IsEnabledMessageCompanion(this);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        public final Extractor[] ColorUtils() {
            return WavExtractor.IsEnabledMessageCompanion();
        }
    };
    private ExtractorOutput ColorUtilsCompanion;
    private OutputWriter IsEnabledMessage;
    private TrackOutput Messages_gKt;
    private int WakelockPlusApiCompanion = 0;
    private long WakelockPlusApi = -1;
    private int ColorUtils = -1;
    private long FlutterError = -1;

    interface OutputWriter {
        void FlutterError(long j);

        void IsEnabledMessage(int i, long j) throws ParserException;

        boolean IsEnabledMessageCompanion(ExtractorInput extractorInput, long j) throws IOException;
    }

    @Override // androidx.media3.extractor.Extractor
    public final void E_() {
    }

    static /* synthetic */ Extractor[] IsEnabledMessageCompanion() {
        return new Extractor[]{new WavExtractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    public final boolean ColorUtilsCompanion(ExtractorInput extractorInput) throws IOException {
        return WavHeaderReader.IsEnabledMessage(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    public final void IsEnabledMessageCompanion(ExtractorOutput extractorOutput) {
        this.ColorUtilsCompanion = extractorOutput;
        this.Messages_gKt = extractorOutput.IsEnabledMessage(0, 1);
        extractorOutput.ColorUtilsCompanion();
    }

    @Override // androidx.media3.extractor.Extractor
    public final void ColorUtils(long j, long j2) {
        this.WakelockPlusApiCompanion = j == 0 ? 0 : 4;
        OutputWriter outputWriter = this.IsEnabledMessage;
        if (outputWriter != null) {
            outputWriter.FlutterError(j2);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final int IsEnabledMessage(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        Assertions.IsEnabledMessageCompanion(this.Messages_gKt);
        Util.ColorUtilsCompanion(this.ColorUtilsCompanion);
        int i = this.WakelockPlusApiCompanion;
        if (i == 0) {
            Assertions.FlutterError(extractorInput.ColorUtilsCompanion() == 0);
            int i2 = this.ColorUtils;
            if (i2 != -1) {
                extractorInput.IsEnabledMessageCompanion(i2);
                this.WakelockPlusApiCompanion = 4;
            } else {
                if (!WavHeaderReader.IsEnabledMessage(extractorInput)) {
                    throw ParserException.ColorUtils("Unsupported or unrecognized wav file type.", null);
                }
                extractorInput.IsEnabledMessageCompanion((int) (extractorInput.FlutterError() - extractorInput.ColorUtilsCompanion()));
                this.WakelockPlusApiCompanion = 1;
            }
            return 0;
        }
        if (i == 1) {
            this.WakelockPlusApi = WavHeaderReader.ColorUtilsCompanion(extractorInput);
            this.WakelockPlusApiCompanion = 2;
            return 0;
        }
        if (i == 2) {
            WavFormat wavFormatIsEnabledMessageCompanion = WavHeaderReader.IsEnabledMessageCompanion(extractorInput);
            if (wavFormatIsEnabledMessageCompanion.IsEnabledMessage == 17) {
                this.IsEnabledMessage = new ImaAdPcmOutputWriter(this.ColorUtilsCompanion, this.Messages_gKt, wavFormatIsEnabledMessageCompanion);
            } else if (wavFormatIsEnabledMessageCompanion.IsEnabledMessage == 6) {
                this.IsEnabledMessage = new PassthroughOutputWriter(this.ColorUtilsCompanion, this.Messages_gKt, wavFormatIsEnabledMessageCompanion, MimeTypes.AUDIO_ALAW, -1);
            } else if (wavFormatIsEnabledMessageCompanion.IsEnabledMessage == 7) {
                this.IsEnabledMessage = new PassthroughOutputWriter(this.ColorUtilsCompanion, this.Messages_gKt, wavFormatIsEnabledMessageCompanion, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int iIsEnabledMessageCompanion = WavUtil.IsEnabledMessageCompanion(wavFormatIsEnabledMessageCompanion.IsEnabledMessage, wavFormatIsEnabledMessageCompanion.FlutterError);
                if (iIsEnabledMessageCompanion == 0) {
                    StringBuilder sb = new StringBuilder("Unsupported WAV format type: ");
                    sb.append(wavFormatIsEnabledMessageCompanion.IsEnabledMessage);
                    throw ParserException.IsEnabledMessageCompanion(sb.toString());
                }
                this.IsEnabledMessage = new PassthroughOutputWriter(this.ColorUtilsCompanion, this.Messages_gKt, wavFormatIsEnabledMessageCompanion, MimeTypes.AUDIO_RAW, iIsEnabledMessageCompanion);
            }
            this.WakelockPlusApiCompanion = 3;
            return 0;
        }
        if (i != 3) {
            if (i != 4) {
                throw new IllegalStateException();
            }
            Assertions.FlutterError(this.FlutterError != -1);
            return ((OutputWriter) Assertions.FlutterError(this.IsEnabledMessage)).IsEnabledMessageCompanion(extractorInput, this.FlutterError - extractorInput.ColorUtilsCompanion()) ? -1 : 0;
        }
        Pair<Long, Long> pairColorUtils = WavHeaderReader.ColorUtils(extractorInput);
        this.ColorUtils = ((Long) pairColorUtils.first).intValue();
        long jLongValue = ((Long) pairColorUtils.second).longValue();
        long j = this.WakelockPlusApi;
        if (j != -1 && jLongValue == KeyboardMap.kValueMask) {
            jLongValue = j;
        }
        this.FlutterError = ((long) this.ColorUtils) + jLongValue;
        long jColorUtils = extractorInput.ColorUtils();
        if (jColorUtils != -1 && this.FlutterError > jColorUtils) {
            StringBuilder sb2 = new StringBuilder("Data exceeds input length: ");
            sb2.append(this.FlutterError);
            sb2.append(", ");
            sb2.append(jColorUtils);
            Log.ColorUtils("WavExtractor", sb2.toString());
            this.FlutterError = jColorUtils;
        }
        ((OutputWriter) Assertions.FlutterError(this.IsEnabledMessage)).IsEnabledMessage(this.ColorUtils, this.FlutterError);
        this.WakelockPlusApiCompanion = 4;
        return 0;
    }

    static final class PassthroughOutputWriter implements OutputWriter {
        private long ColorUtils;
        private final Format ColorUtilsCompanion;
        private long FlutterError;
        private final ExtractorOutput IsEnabledMessage;
        private int IsEnabledMessageCompanion;
        private final int Messages_gKt;
        private final WavFormat ToggleMessage;
        private final TrackOutput WakelockPlusApi;

        public PassthroughOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat, String str, int i) throws ParserException {
            this.IsEnabledMessage = extractorOutput;
            this.WakelockPlusApi = trackOutput;
            this.ToggleMessage = wavFormat;
            int i2 = (wavFormat.Messages_gKt * wavFormat.FlutterError) / 8;
            if (wavFormat.ColorUtils != i2) {
                StringBuilder sb = new StringBuilder("Expected block size: ");
                sb.append(i2);
                sb.append("; got: ");
                sb.append(wavFormat.ColorUtils);
                throw ParserException.ColorUtils(sb.toString(), null);
            }
            int i3 = wavFormat.WakelockPlusApi * i2 * 8;
            int iMax = Math.max(i2, (wavFormat.WakelockPlusApi * i2) / 10);
            this.Messages_gKt = iMax;
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(str);
            builder.IsEnabledMessageCompanion = i3;
            builder.ICustomTabsServiceDefault = i3;
            builder.ICustomTabsCallback = iMax;
            builder.FlutterError = wavFormat.Messages_gKt;
            builder.ICustomTabsServiceStubProxy = wavFormat.WakelockPlusApi;
            builder.ICustomTabsCallback_Parcel = i;
            this.ColorUtilsCompanion = new Format(builder, (byte) 0);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public final void IsEnabledMessage(int i, long j) {
            this.IsEnabledMessage.IsEnabledMessageCompanion(new WavSeekMap(this.ToggleMessage, 1, i, j));
            this.WakelockPlusApi.ColorUtilsCompanion(this.ColorUtilsCompanion);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public final boolean IsEnabledMessageCompanion(ExtractorInput extractorInput, long j) throws IOException {
            int i;
            int i2;
            long j2 = j;
            while (j2 > 0 && (i = this.IsEnabledMessageCompanion) < (i2 = this.Messages_gKt)) {
                int iColorUtils = this.WakelockPlusApi.ColorUtils(extractorInput, (int) Math.min(i2 - i, j2), true);
                if (iColorUtils == -1) {
                    j2 = 0;
                } else {
                    this.IsEnabledMessageCompanion += iColorUtils;
                    j2 -= (long) iColorUtils;
                }
            }
            int i3 = this.ToggleMessage.ColorUtils;
            int i4 = this.IsEnabledMessageCompanion / i3;
            if (i4 > 0) {
                long j3 = this.ColorUtils;
                long jColorUtils = Util.ColorUtils(this.FlutterError, 1000000L, this.ToggleMessage.WakelockPlusApi);
                int i5 = i4 * i3;
                int i6 = this.IsEnabledMessageCompanion - i5;
                this.WakelockPlusApi.ColorUtilsCompanion(j3 + jColorUtils, 1, i5, i6, null);
                this.FlutterError += (long) i4;
                this.IsEnabledMessageCompanion = i6;
            }
            return j2 <= 0;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public final void FlutterError(long j) {
            this.ColorUtils = j;
            this.IsEnabledMessageCompanion = 0;
            this.FlutterError = 0L;
        }
    }

    static final class ImaAdPcmOutputWriter implements OutputWriter {
        private static final int[] ColorUtils = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
        private static final int[] IsEnabledMessage = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
        private final TrackOutput ArtificialStackFrames;
        private final ExtractorOutput ColorUtilsCompanion;
        private final Format FlutterError;
        private final ParsableByteArray IsEnabledMessageCompanion;
        private int Messages_gKt;
        private int ToggleMessage;
        private final byte[] ToggleMessageCompanion;
        private long WakelockPlusApi;
        private long WakelockPlusApiCodec;
        private final int WakelockPlusApiCompanion;
        private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final WavFormat WakelockPlusApiCompanioncodec2;

        public ImaAdPcmOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavFormat wavFormat) throws ParserException {
            this.ColorUtilsCompanion = extractorOutput;
            this.ArtificialStackFrames = trackOutput;
            this.WakelockPlusApiCompanioncodec2 = wavFormat;
            int iMax = Math.max(1, wavFormat.WakelockPlusApi / 10);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iMax;
            ParsableByteArray parsableByteArray = new ParsableByteArray(wavFormat.ColorUtilsCompanion);
            parsableByteArray.ToggleMessageCompanion();
            int iToggleMessageCompanion = parsableByteArray.ToggleMessageCompanion();
            this.WakelockPlusApiCompanion = iToggleMessageCompanion;
            int i = wavFormat.Messages_gKt;
            int i2 = (((wavFormat.ColorUtils - (i * 4)) * 8) / (wavFormat.FlutterError * i)) + 1;
            if (iToggleMessageCompanion != i2) {
                StringBuilder sb = new StringBuilder("Expected frames per block: ");
                sb.append(i2);
                sb.append("; got: ");
                sb.append(iToggleMessageCompanion);
                throw ParserException.ColorUtils(sb.toString(), null);
            }
            int iFlutterError = Util.FlutterError(iMax, iToggleMessageCompanion);
            this.ToggleMessageCompanion = new byte[wavFormat.ColorUtils * iFlutterError];
            this.IsEnabledMessageCompanion = new ParsableByteArray(iFlutterError * iToggleMessageCompanion * 2 * i);
            int i3 = ((wavFormat.WakelockPlusApi * wavFormat.ColorUtils) * 8) / iToggleMessageCompanion;
            Format.Builder builder = new Format.Builder();
            builder.IEngagementSignalsCallback = androidx.media3.common.MimeTypes.ArtificialStackFrames(MimeTypes.AUDIO_RAW);
            builder.IsEnabledMessageCompanion = i3;
            builder.ICustomTabsServiceDefault = i3;
            builder.ICustomTabsCallback = iMax * 2 * i;
            builder.FlutterError = wavFormat.Messages_gKt;
            builder.ICustomTabsServiceStubProxy = wavFormat.WakelockPlusApi;
            builder.ICustomTabsCallback_Parcel = 2;
            this.FlutterError = new Format(builder, (byte) 0);
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public final void IsEnabledMessage(int i, long j) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion(new WavSeekMap(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCompanion, i, j));
            this.ArtificialStackFrames.ColorUtilsCompanion(this.FlutterError);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003e -> B:12:0x0046). Please report as a decompilation issue!!! */
        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean IsEnabledMessageCompanion(androidx.media3.extractor.ExtractorInput r20, long r21) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 381
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.IsEnabledMessageCompanion(androidx.media3.extractor.ExtractorInput, long):boolean");
        }

        private void IsEnabledMessage(int i) {
            long j = this.WakelockPlusApiCodec;
            long jColorUtils = Util.ColorUtils(this.WakelockPlusApi, 1000000L, this.WakelockPlusApiCompanioncodec2.WakelockPlusApi);
            int i2 = i * 2 * this.WakelockPlusApiCompanioncodec2.Messages_gKt;
            this.ArtificialStackFrames.ColorUtilsCompanion(j + jColorUtils, 1, i2, this.ToggleMessage - i2, null);
            this.WakelockPlusApi += (long) i;
            this.ToggleMessage -= i2;
        }

        @Override // androidx.media3.extractor.wav.WavExtractor.OutputWriter
        public final void FlutterError(long j) {
            this.Messages_gKt = 0;
            this.WakelockPlusApiCodec = j;
            this.ToggleMessage = 0;
            this.WakelockPlusApi = 0L;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor ColorUtils() {
        return Extractor.CC.ColorUtilsCompanion(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List IsEnabledMessage() {
        return Extractor.CC.FlutterError();
    }
}
