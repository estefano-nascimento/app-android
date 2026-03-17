package androidx.media3.exoplayer.video;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
final class FixedFrameRateEstimator {
    private boolean FlutterError;
    int IsEnabledMessage;
    private boolean ToggleMessageCompanion;
    Matcher ColorUtils = new Matcher();
    private Matcher IsEnabledMessageCompanion = new Matcher();
    private long ColorUtilsCompanion = C.TIME_UNSET;

    public final void ColorUtilsCompanion() {
        Matcher matcher = this.ColorUtils;
        matcher.ColorUtilsCompanion = 0L;
        matcher.IsEnabledMessageCompanion = 0L;
        matcher.FlutterError = 0L;
        matcher.IsEnabledMessage = 0;
        Arrays.fill(matcher.ColorUtils, false);
        Matcher matcher2 = this.IsEnabledMessageCompanion;
        matcher2.ColorUtilsCompanion = 0L;
        matcher2.IsEnabledMessageCompanion = 0L;
        matcher2.FlutterError = 0L;
        matcher2.IsEnabledMessage = 0;
        Arrays.fill(matcher2.ColorUtils, false);
        this.FlutterError = false;
        this.ColorUtilsCompanion = C.TIME_UNSET;
        this.IsEnabledMessage = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(long r13) {
        /*
            r12 = this;
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.ColorUtils
            r0.ColorUtils(r13)
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.ColorUtils
            long r1 = r0.ColorUtilsCompanion
            r3 = 15
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            r5 = 0
            if (r1 <= 0) goto L17
            int r0 = r0.IsEnabledMessage
            if (r0 != 0) goto L17
            r0 = r2
            goto L18
        L17:
            r0 = r5
        L18:
            if (r0 == 0) goto L21
            boolean r0 = r12.ToggleMessageCompanion
            if (r0 != 0) goto L21
            r12.FlutterError = r5
            goto L65
        L21:
            long r0 = r12.ColorUtilsCompanion
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 == 0) goto L65
            boolean r0 = r12.FlutterError
            r6 = 0
            if (r0 == 0) goto L48
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.IsEnabledMessageCompanion
            long r8 = r0.ColorUtilsCompanion
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 != 0) goto L3b
            goto L5e
        L3b:
            boolean[] r0 = r0.ColorUtils
            r10 = 1
            long r8 = r8 - r10
            int r1 = androidx.media3.exoplayer.video.FixedFrameRateEstimator.Matcher.FlutterError(r8)
            boolean r0 = r0[r1]
            if (r0 == 0) goto L5e
        L48:
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.IsEnabledMessageCompanion
            r0.ColorUtilsCompanion = r6
            r0.IsEnabledMessageCompanion = r6
            r0.FlutterError = r6
            r0.IsEnabledMessage = r5
            boolean[] r0 = r0.ColorUtils
            java.util.Arrays.fill(r0, r5)
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.IsEnabledMessageCompanion
            long r6 = r12.ColorUtilsCompanion
            r0.ColorUtils(r6)
        L5e:
            r12.FlutterError = r2
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.IsEnabledMessageCompanion
            r0.ColorUtils(r13)
        L65:
            boolean r0 = r12.FlutterError
            if (r0 == 0) goto L81
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.IsEnabledMessageCompanion
            long r6 = r0.ColorUtilsCompanion
            int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r1 <= 0) goto L81
            int r0 = r0.IsEnabledMessage
            if (r0 != 0) goto L81
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r0 = r12.ColorUtils
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r1 = r12.IsEnabledMessageCompanion
            r12.ColorUtils = r1
            r12.IsEnabledMessageCompanion = r0
            r12.FlutterError = r5
            r12.ToggleMessageCompanion = r5
        L81:
            r12.ColorUtilsCompanion = r13
            androidx.media3.exoplayer.video.FixedFrameRateEstimator$Matcher r13 = r12.ColorUtils
            long r0 = r13.ColorUtilsCompanion
            int r14 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r14 <= 0) goto L90
            int r13 = r13.IsEnabledMessage
            if (r13 != 0) goto L90
            goto L94
        L90:
            int r13 = r12.IsEnabledMessage
            int r5 = r13 + 1
        L94:
            r12.IsEnabledMessage = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.FixedFrameRateEstimator.ColorUtilsCompanion(long):void");
    }

    public final long FlutterError() {
        Matcher matcher = this.ColorUtils;
        if (matcher.ColorUtilsCompanion <= 15 || matcher.IsEnabledMessage != 0) {
            return C.TIME_UNSET;
        }
        Matcher matcher2 = this.ColorUtils;
        long j = matcher2.IsEnabledMessageCompanion;
        if (j != 0) {
            return matcher2.FlutterError / j;
        }
        return 0L;
    }

    static final class Matcher {
        final boolean[] ColorUtils = new boolean[15];
        long ColorUtilsCompanion;
        long FlutterError;
        int IsEnabledMessage;
        long IsEnabledMessageCompanion;
        private long Messages_gKt;
        private long ToggleMessage;
        private long ToggleMessageCompanion;

        static int FlutterError(long j) {
            return (int) (j % 15);
        }

        public final void ColorUtils(long j) {
            long j2 = this.ColorUtilsCompanion;
            if (j2 == 0) {
                this.ToggleMessageCompanion = j;
            } else if (j2 == 1) {
                long j3 = j - this.ToggleMessageCompanion;
                this.Messages_gKt = j3;
                this.FlutterError = j3;
                this.IsEnabledMessageCompanion = 1L;
            } else {
                long j4 = j - this.ToggleMessage;
                int i = (int) (j2 % 15);
                if (Math.abs(j4 - this.Messages_gKt) <= 1000000) {
                    this.IsEnabledMessageCompanion++;
                    this.FlutterError += j4;
                    boolean[] zArr = this.ColorUtils;
                    if (zArr[i]) {
                        zArr[i] = false;
                        this.IsEnabledMessage--;
                    }
                } else {
                    boolean[] zArr2 = this.ColorUtils;
                    if (!zArr2[i]) {
                        zArr2[i] = true;
                        this.IsEnabledMessage++;
                    }
                }
            }
            this.ColorUtilsCompanion++;
            this.ToggleMessage = j;
        }
    }
}
