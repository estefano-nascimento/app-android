package androidx.media3.exoplayer.source;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.LoadingInfo;
import androidx.media3.exoplayer.SeekParameters;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.MediaPeriod;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class ClippingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
    ClippingMediaSource.IllegalClippingException ColorUtils;
    long ColorUtilsCompanion;
    public long FlutterError;
    public long IsEnabledMessage;
    public final MediaPeriod IsEnabledMessageCompanion;
    private ClippingSampleStream[] ToggleMessage = new ClippingSampleStream[0];
    private MediaPeriod.Callback WakelockPlusApi;

    @Override // androidx.media3.exoplayer.source.SequenceableLoader.Callback
    public final /* synthetic */ void ColorUtilsCompanion(SequenceableLoader sequenceableLoader) {
        ((MediaPeriod.Callback) Assertions.FlutterError(this.WakelockPlusApi)).ColorUtilsCompanion(this);
    }

    public ClippingMediaPeriod(MediaPeriod mediaPeriod, boolean z, long j, long j2) {
        this.IsEnabledMessageCompanion = mediaPeriod;
        this.ColorUtilsCompanion = z ? j : C.TIME_UNSET;
        this.IsEnabledMessage = j;
        this.FlutterError = j2;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessage(MediaPeriod.Callback callback, long j) {
        this.WakelockPlusApi = callback;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this, j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void IsEnabledMessageCompanion() throws IOException {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.ColorUtils;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final TrackGroupArray FlutterError() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x007f  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.ExoTrackSelection[] r16, boolean[] r17, androidx.media3.exoplayer.source.SampleStream[] r18, boolean[] r19, long r20) {
        /*
            r15 = this;
            r0 = r15
            r8 = r16
            r9 = r18
            int r1 = r9.length
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r1 = new androidx.media3.exoplayer.source.ClippingMediaPeriod.ClippingSampleStream[r1]
            r0.ToggleMessage = r1
            int r1 = r9.length
            androidx.media3.exoplayer.source.SampleStream[] r10 = new androidx.media3.exoplayer.source.SampleStream[r1]
            r11 = 0
            r1 = r11
        Lf:
            int r2 = r9.length
            r12 = 0
            if (r1 >= r2) goto L24
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r2 = r0.ToggleMessage
            r3 = r9[r1]
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream r3 = (androidx.media3.exoplayer.source.ClippingMediaPeriod.ClippingSampleStream) r3
            r2[r1] = r3
            if (r3 == 0) goto L1f
            androidx.media3.exoplayer.source.SampleStream r12 = r3.IsEnabledMessage
        L1f:
            r10[r1] = r12
            int r1 = r1 + 1
            goto Lf
        L24:
            androidx.media3.exoplayer.source.MediaPeriod r1 = r0.IsEnabledMessageCompanion
            r2 = r16
            r3 = r17
            r4 = r10
            r5 = r19
            r6 = r20
            long r1 = r1.IsEnabledMessageCompanion(r2, r3, r4, r5, r6)
            long r3 = r0.ColorUtilsCompanion
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto L65
            long r3 = r0.IsEnabledMessage
            int r7 = (r20 > r3 ? 1 : (r20 == r3 ? 0 : -1))
            if (r7 != 0) goto L65
            r13 = 0
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 == 0) goto L65
            int r3 = r8.length
            r4 = r11
        L4c:
            if (r4 >= r3) goto L65
            r7 = r8[r4]
            if (r7 == 0) goto L62
            androidx.media3.common.Format r7 = r7.WakelockPlusApiCompanion()
            java.lang.String r13 = r7.MediaBrowserCompatApi21Impl
            java.lang.String r7 = r7.IPostMessageServiceStub
            boolean r7 = androidx.media3.common.MimeTypes.IsEnabledMessageCompanion(r13, r7)
            if (r7 != 0) goto L62
            r5 = r1
            goto L65
        L62:
            int r4 = r4 + 1
            goto L4c
        L65:
            r0.ColorUtilsCompanion = r5
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 == 0) goto L7f
            long r3 = r0.IsEnabledMessage
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L7d
            long r3 = r0.FlutterError
            r5 = -9223372036854775808
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L7f
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L7f
        L7d:
            r3 = r11
            goto L80
        L7f:
            r3 = 1
        L80:
            androidx.media3.common.util.Assertions.FlutterError(r3)
        L83:
            int r3 = r9.length
            if (r11 >= r3) goto Laf
            r3 = r10[r11]
            if (r3 != 0) goto L8f
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r3 = r0.ToggleMessage
            r3[r11] = r12
            goto La6
        L8f:
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r3 = r0.ToggleMessage
            r3 = r3[r11]
            if (r3 == 0) goto L9b
            androidx.media3.exoplayer.source.SampleStream r3 = r3.IsEnabledMessage
            r4 = r10[r11]
            if (r3 == r4) goto La6
        L9b:
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r3 = r0.ToggleMessage
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream r4 = new androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream
            r5 = r10[r11]
            r4.<init>(r5)
            r3[r11] = r4
        La6:
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r3 = r0.ToggleMessage
            r3 = r3[r11]
            r9[r11] = r3
            int r11 = r11 + 1
            goto L83
        Laf:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.ClippingMediaPeriod.IsEnabledMessageCompanion(androidx.media3.exoplayer.trackselection.ExoTrackSelection[], boolean[], androidx.media3.exoplayer.source.SampleStream[], boolean[], long):long");
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final void ColorUtilsCompanion(long j, boolean z) {
        this.IsEnabledMessageCompanion.ColorUtilsCompanion(j, z);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final void IsEnabledMessageCompanion(long j) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(j);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long ColorUtils() {
        long jColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        if (jColorUtils != Long.MIN_VALUE) {
            long j = this.FlutterError;
            if (j == Long.MIN_VALUE || jColorUtils < j) {
                return jColorUtils;
            }
        }
        return Long.MIN_VALUE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0033  */
    @Override // androidx.media3.exoplayer.source.MediaPeriod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long IsEnabledMessage(long r6) {
        /*
            r5 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.ColorUtilsCompanion = r0
            androidx.media3.exoplayer.source.ClippingMediaPeriod$ClippingSampleStream[] r0 = r5.ToggleMessage
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            if (r3 >= r1) goto L17
            r4 = r0[r3]
            if (r4 == 0) goto L14
            r4.ColorUtils = r2
        L14:
            int r3 = r3 + 1
            goto Lc
        L17:
            androidx.media3.exoplayer.source.MediaPeriod r0 = r5.IsEnabledMessageCompanion
            long r0 = r0.IsEnabledMessage(r6)
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 == 0) goto L33
            long r6 = r5.IsEnabledMessage
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 < 0) goto L34
            long r6 = r5.FlutterError
            r3 = -9223372036854775808
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 == 0) goto L33
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto L34
        L33:
            r2 = 1
        L34:
            androidx.media3.common.util.Assertions.FlutterError(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.ClippingMediaPeriod.IsEnabledMessage(long):long");
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final long IsEnabledMessage() {
        long jIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        if (jIsEnabledMessage != Long.MIN_VALUE) {
            long j = this.FlutterError;
            if (j == Long.MIN_VALUE || jIsEnabledMessage < j) {
                return jIsEnabledMessage;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean FlutterError(LoadingInfo loadingInfo) {
        return this.IsEnabledMessageCompanion.FlutterError(loadingInfo);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod, androidx.media3.exoplayer.source.SequenceableLoader
    public final boolean A_() {
        return this.IsEnabledMessageCompanion.A_();
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod.Callback
    public final void ColorUtilsCompanion(MediaPeriod mediaPeriod) {
        if (this.ColorUtils != null) {
            return;
        }
        ((MediaPeriod.Callback) Assertions.FlutterError(this.WakelockPlusApi)).ColorUtilsCompanion((MediaPeriod) this);
    }

    final class ClippingSampleStream implements SampleStream {
        boolean ColorUtils;
        public final SampleStream IsEnabledMessage;

        public ClippingSampleStream(SampleStream sampleStream) {
            this.IsEnabledMessage = sampleStream;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final void D_() throws IOException {
            this.IsEnabledMessage.D_();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final boolean C_() {
            return ClippingMediaPeriod.this.ColorUtilsCompanion == C.TIME_UNSET && this.IsEnabledMessage.C_();
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int ColorUtilsCompanion(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i) {
            if (ClippingMediaPeriod.this.ColorUtilsCompanion != C.TIME_UNSET) {
                return -3;
            }
            if (!this.ColorUtils) {
                long jColorUtils = ClippingMediaPeriod.this.ColorUtils();
                int iColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(formatHolder, decoderInputBuffer, i);
                if (iColorUtilsCompanion == -5) {
                    Format format = (Format) Assertions.FlutterError(formatHolder.IsEnabledMessageCompanion);
                    if (format.ITrustedWebActivityCallbackStubProxy != 0 || format.ITrustedWebActivityCallbackStub != 0) {
                        int i2 = ClippingMediaPeriod.this.IsEnabledMessage != 0 ? 0 : format.ITrustedWebActivityCallbackStubProxy;
                        int i3 = ClippingMediaPeriod.this.FlutterError == Long.MIN_VALUE ? format.ITrustedWebActivityCallbackStub : 0;
                        Format.Builder builder = new Format.Builder(format, (byte) 0);
                        builder.ArtificialStackFrames = i2;
                        builder.WakelockPlusApiCodec = i3;
                        formatHolder.IsEnabledMessageCompanion = new Format(builder, (byte) 0);
                    }
                    return -5;
                }
                if (ClippingMediaPeriod.this.FlutterError == Long.MIN_VALUE || ((iColorUtilsCompanion != -4 || decoderInputBuffer.ToggleMessage < ClippingMediaPeriod.this.FlutterError) && !(iColorUtilsCompanion == -3 && jColorUtils == Long.MIN_VALUE && !decoderInputBuffer.ToggleMessageCompanion))) {
                    return iColorUtilsCompanion;
                }
                decoderInputBuffer.FlutterError();
                decoderInputBuffer.IsEnabledMessage = 4;
                this.ColorUtils = true;
                return -4;
            }
            decoderInputBuffer.IsEnabledMessage = 4;
            return -4;
        }

        @Override // androidx.media3.exoplayer.source.SampleStream
        public final int FlutterError(long j) {
            if (ClippingMediaPeriod.this.ColorUtilsCompanion != C.TIME_UNSET) {
                return -3;
            }
            return this.IsEnabledMessage.FlutterError(j);
        }
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long FlutterError(long j, SeekParameters seekParameters) {
        long j2 = this.IsEnabledMessage;
        if (j == j2) {
            return j2;
        }
        long jIsEnabledMessage = Util.IsEnabledMessage(seekParameters.ToggleMessage, 0L, j - this.IsEnabledMessage);
        long j3 = seekParameters.Messages_gKt;
        long j4 = this.FlutterError;
        long jIsEnabledMessage2 = Util.IsEnabledMessage(j3, 0L, j4 == Long.MIN_VALUE ? Long.MAX_VALUE : j4 - j);
        if (jIsEnabledMessage != seekParameters.ToggleMessage || jIsEnabledMessage2 != seekParameters.Messages_gKt) {
            seekParameters = new SeekParameters(jIsEnabledMessage, jIsEnabledMessage2);
        }
        return this.IsEnabledMessageCompanion.FlutterError(j, seekParameters);
    }

    @Override // androidx.media3.exoplayer.source.MediaPeriod
    public final long ToggleMessageCompanion() {
        long j = this.ColorUtilsCompanion;
        if (j != C.TIME_UNSET) {
            this.ColorUtilsCompanion = C.TIME_UNSET;
            long jToggleMessageCompanion = ToggleMessageCompanion();
            return jToggleMessageCompanion != C.TIME_UNSET ? jToggleMessageCompanion : j;
        }
        long jToggleMessageCompanion2 = this.IsEnabledMessageCompanion.ToggleMessageCompanion();
        if (jToggleMessageCompanion2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        Assertions.FlutterError(jToggleMessageCompanion2 >= this.IsEnabledMessage);
        long j2 = this.FlutterError;
        Assertions.FlutterError(j2 == Long.MIN_VALUE || jToggleMessageCompanion2 <= j2);
        return jToggleMessageCompanion2;
    }
}
