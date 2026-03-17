package androidx.media3.extractor;

import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.agent.crash.StacktraceProcessorFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class MpegAudioUtil {
    private static final String[] ToggleMessage = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};
    private static final int[] WakelockPlusApiCompanion = {44100, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 32000};
    private static final int[] ColorUtils = {32000, 64000, 96000, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 160000, com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 288000, 320000, 352000, 384000, 416000, 448000};
    private static final int[] ColorUtilsCompanion = {32000, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 56000, 64000, com.appsamurai.storyly.exoplayer2.extractor.audio.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 144000, 160000, 176000, com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND};
    private static final int[] IsEnabledMessageCompanion = {32000, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 56000, 64000, com.appsamurai.storyly.exoplayer2.extractor.audio.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 160000, com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000, 384000};
    private static final int[] IsEnabledMessage = {32000, com.appsamurai.storyly.exoplayer2.extractor.audio.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 56000, 64000, com.appsamurai.storyly.exoplayer2.extractor.audio.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 160000, com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND, 224000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND, 320000};
    private static final int[] FlutterError = {8000, com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 24000, 32000, com.appsamurai.storyly.exoplayer2.extractor.audio.MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND, com.appsamurai.storyly.exoplayer2.extractor.audio.OpusUtil.SAMPLE_RATE, 56000, 64000, com.appsamurai.storyly.exoplayer2.extractor.audio.Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND, 96000, 112000, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH, 144000, 160000};

    static /* synthetic */ boolean IsEnabledMessage(int i) {
        return (i & (-2097152)) == -2097152;
    }

    public static final class Header {
        public int ColorUtils;
        public int ColorUtilsCompanion;
        public int FlutterError;
        public String IsEnabledMessage;
        public int IsEnabledMessageCompanion;
        public int Messages_gKt;
        public int WakelockPlusApiCompanion;

        public Header() {
        }

        public Header(Header header) {
            this.Messages_gKt = header.Messages_gKt;
            this.IsEnabledMessage = header.IsEnabledMessage;
            this.ColorUtils = header.ColorUtils;
            this.ColorUtilsCompanion = header.ColorUtilsCompanion;
            this.FlutterError = header.FlutterError;
            this.IsEnabledMessageCompanion = header.IsEnabledMessageCompanion;
            this.WakelockPlusApiCompanion = header.WakelockPlusApiCompanion;
        }

        public final boolean ColorUtils(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            if (!MpegAudioUtil.IsEnabledMessage(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.Messages_gKt = i2;
            this.IsEnabledMessage = MpegAudioUtil.ToggleMessage[3 - i3];
            int i8 = MpegAudioUtil.WakelockPlusApiCompanion[i5];
            this.ColorUtilsCompanion = i8;
            if (i2 == 2) {
                this.ColorUtilsCompanion = i8 / 2;
            } else if (i2 == 0) {
                this.ColorUtilsCompanion = i8 / 4;
            }
            int i9 = (i >>> 9) & 1;
            this.WakelockPlusApiCompanion = MpegAudioUtil.ColorUtils(i2, i3);
            if (i3 == 3) {
                if (i2 != 3) {
                    i7 = MpegAudioUtil.ColorUtilsCompanion[i4 - 1];
                } else {
                    i7 = MpegAudioUtil.ColorUtils[i4 - 1];
                }
                this.IsEnabledMessageCompanion = i7;
                this.ColorUtils = (((i7 * 12) / this.ColorUtilsCompanion) + i9) * 4;
            } else {
                if (i2 == 3) {
                    if (i3 != 2) {
                        i6 = MpegAudioUtil.IsEnabledMessage[i4 - 1];
                    } else {
                        i6 = MpegAudioUtil.IsEnabledMessageCompanion[i4 - 1];
                    }
                    this.IsEnabledMessageCompanion = i6;
                    this.ColorUtils = ((i6 * 144) / this.ColorUtilsCompanion) + i9;
                } else {
                    int i10 = MpegAudioUtil.FlutterError[i4 - 1];
                    this.IsEnabledMessageCompanion = i10;
                    this.ColorUtils = (((i3 == 1 ? 72 : 144) * i10) / this.ColorUtilsCompanion) + i9;
                }
            }
            this.FlutterError = ((i >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    public static int ColorUtilsCompanion(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = WakelockPlusApiCompanion[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? ColorUtils[i4 - 1] : ColorUtilsCompanion[i4 - 1]) * 12) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? IsEnabledMessageCompanion[i4 - 1] : IsEnabledMessage[i4 - 1];
        } else {
            i6 = FlutterError[i4 - 1];
        }
        if (i2 == 3) {
            return ((i6 * 144) / i7) + i8;
        }
        return (((i3 == 1 ? 72 : 144) * i6) / i7) + i8;
    }

    public static int ColorUtils(int i) {
        int i2;
        int i3;
        int i4;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || ((i >>> 10) & 3) == 3) {
            return -1;
        }
        return ColorUtils(i2, i3);
    }

    private MpegAudioUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ColorUtils(int i, int i2) {
        if (i2 == 1) {
            return i == 3 ? 1152 : 576;
        }
        if (i2 == 2) {
            return 1152;
        }
        if (i2 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }
}
