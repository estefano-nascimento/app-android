package androidx.media3.exoplayer.audio;

import androidx.media3.exoplayer.audio.DefaultAudioSink;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import com.appsamurai.storyly.exoplayer2.extractor.audio.Ac3Util;
import com.appsamurai.storyly.exoplayer2.extractor.audio.Ac4Util;
import com.appsamurai.storyly.exoplayer2.extractor.audio.DtsUtil;
import com.appsamurai.storyly.exoplayer2.extractor.audio.MpegAudioUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultAudioTrackBufferSizeProvider implements DefaultAudioSink.AudioTrackBufferSizeProvider {
    protected final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final int IsEnabledMessage;
    protected final int IsEnabledMessageCompanion;
    protected final int Messages_gKt;
    protected final int ToggleMessageCompanion;
    protected final int WakelockPlusApiCompanion;

    public static class Builder {
        private int FlutterError = 250000;
        private int ColorUtilsCompanion = 750000;
        private int ToggleMessage = 4;
        private int ToggleMessageCompanion = 250000;
        private int IsEnabledMessage = 50000000;
        private int ColorUtils = 2;
        private int IsEnabledMessageCompanion = 4;

        public final DefaultAudioTrackBufferSizeProvider ColorUtils() {
            return new DefaultAudioTrackBufferSizeProvider(this);
        }
    }

    protected DefaultAudioTrackBufferSizeProvider(Builder builder) {
        this.IsEnabledMessageCompanion = builder.FlutterError;
        this.ColorUtils = builder.ColorUtilsCompanion;
        this.WakelockPlusApiCompanion = builder.ToggleMessage;
        this.Messages_gKt = builder.ToggleMessageCompanion;
        this.ToggleMessageCompanion = builder.IsEnabledMessage;
        this.IsEnabledMessage = builder.ColorUtils;
        this.ColorUtilsCompanion = builder.IsEnabledMessageCompanion;
    }

    private static int IsEnabledMessage(int i) {
        if (i == 20) {
            return 63750;
        }
        if (i == 30) {
            return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
        }
        switch (i) {
            case 5:
                return Ac3Util.AC3_MAX_RATE_BYTES_PER_SECOND;
            case 6:
                return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
            case 7:
                return DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND;
            case 8:
                return DtsUtil.DTS_HD_MAX_RATE_BYTES_PER_SECOND;
            case 9:
                return MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND;
            case 10:
                return AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND;
            case 11:
                return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            case 12:
                return AacUtil.AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND;
            default:
                switch (i) {
                    case 14:
                        return Ac3Util.TRUEHD_MAX_RATE_BYTES_PER_SECOND;
                    case 15:
                        return 8000;
                    case 16:
                        return AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND;
                    case 17:
                        return Ac4Util.MAX_RATE_BYTES_PER_SECOND;
                    case 18:
                        return Ac3Util.E_AC3_MAX_RATE_BYTES_PER_SECOND;
                    default:
                        throw new IllegalArgumentException();
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0024  */
    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.AudioTrackBufferSizeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int IsEnabledMessage(int r8, int r9, int r10, int r11, int r12, int r13, double r14) {
        /*
            r7 = this;
            r0 = 1
            r1 = 1000000(0xf4240, double:4.940656E-318)
            if (r10 == 0) goto L46
            if (r10 == r0) goto L37
            r12 = 2
            if (r10 != r12) goto L31
            int r10 = r7.Messages_gKt
            r12 = 5
            r3 = 8
            if (r9 != r12) goto L15
            int r12 = r7.IsEnabledMessage
            goto L19
        L15:
            if (r9 != r3) goto L1a
            int r12 = r7.ColorUtilsCompanion
        L19:
            int r10 = r10 * r12
        L1a:
            r12 = -1
            if (r13 == r12) goto L24
            java.math.RoundingMode r9 = java.math.RoundingMode.CEILING
            int r9 = com.google.common.math.IntMath.divide(r13, r3, r9)
            goto L28
        L24:
            int r9 = IsEnabledMessage(r9)
        L28:
            long r12 = (long) r10
            long r9 = (long) r9
            long r12 = r12 * r9
            long r12 = r12 / r1
            int r9 = com.google.common.primitives.Ints.checkedCast(r12)
            goto L63
        L31:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>()
            throw r8
        L37:
            int r9 = IsEnabledMessage(r9)
            int r10 = r7.ToggleMessageCompanion
            long r12 = (long) r10
            long r9 = (long) r9
            long r12 = r12 * r9
            long r12 = r12 / r1
            int r9 = com.google.common.primitives.Ints.checkedCast(r12)
            goto L63
        L46:
            int r9 = r7.WakelockPlusApiCompanion
            int r10 = r7.IsEnabledMessageCompanion
            long r3 = (long) r10
            long r12 = (long) r12
            long r5 = (long) r11
            long r3 = r3 * r12
            long r3 = r3 * r5
            long r3 = r3 / r1
            int r10 = com.google.common.primitives.Ints.checkedCast(r3)
            int r3 = r7.ColorUtils
            long r3 = (long) r3
            long r3 = r3 * r12
            long r3 = r3 * r5
            long r3 = r3 / r1
            int r12 = com.google.common.primitives.Ints.checkedCast(r3)
            int r9 = r9 * r8
            int r9 = androidx.media3.common.util.Util.IsEnabledMessage(r9, r10, r12)
        L63:
            double r9 = (double) r9
            double r9 = r9 * r14
            int r9 = (int) r9
            int r8 = java.lang.Math.max(r8, r9)
            int r8 = r8 + r11
            int r8 = r8 - r0
            int r8 = r8 / r11
            int r8 = r8 * r11
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.DefaultAudioTrackBufferSizeProvider.IsEnabledMessage(int, int, int, int, int, int, double):int");
    }
}
