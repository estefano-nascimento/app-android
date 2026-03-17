package androidx.media3.exoplayer.source;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class ClippingMediaSource extends WrappingMediaSource {
    private final long ArtificialStackFrames;
    private ClippingTimeline ColorUtils;
    private final boolean ColorUtilsCompanion;
    private final boolean FlutterError;
    private IllegalClippingException IsEnabledMessageCompanion;
    private long ToggleMessage;
    private final long ToggleMessageCompanion;
    private final ArrayList<ClippingMediaPeriod> WakelockPlusApiCompanion;
    private final Timeline.Window WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    private long WakelockPlusApiCompanioncodec2;

    public static final class IllegalClippingException extends IOException {
        public final int ColorUtils;

        /* JADX INFO: loaded from: classes2.dex */
        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Reason {
        }

        public IllegalClippingException(int i) {
            String str;
            StringBuilder sb = new StringBuilder("Illegal clipping: ");
            if (i == 0) {
                str = "invalid period count";
            } else if (i != 1) {
                str = i != 2 ? Global.UNKNOWN : "start exceeds end";
            } else {
                str = "not seekable to start";
            }
            sb.append(str);
            super(sb.toString());
            this.ColorUtils = i;
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j, long j2) {
        this(mediaSource, j, j2, true, false, false);
    }

    public ClippingMediaSource(MediaSource mediaSource, long j, long j2, boolean z, boolean z2, boolean z3) {
        super((MediaSource) Assertions.FlutterError(mediaSource));
        Assertions.ColorUtilsCompanion(j >= 0);
        this.ArtificialStackFrames = j;
        this.ToggleMessageCompanion = j2;
        this.FlutterError = z;
        this.ColorUtilsCompanion = z2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z3;
        this.WakelockPlusApiCompanion = new ArrayList<>();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Timeline.Window();
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() throws IOException {
        IllegalClippingException illegalClippingException = this.IsEnabledMessageCompanion;
        if (illegalClippingException != null) {
            throw illegalClippingException;
        }
        super.FlutterError();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.IsEnabledMessage.ColorUtilsCompanion(mediaPeriodId, allocator, j), this.FlutterError, this.WakelockPlusApiCompanioncodec2, this.ToggleMessage);
        this.WakelockPlusApiCompanion.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        Assertions.FlutterError(this.WakelockPlusApiCompanion.remove(mediaPeriod));
        this.IsEnabledMessage.IsEnabledMessageCompanion(((ClippingMediaPeriod) mediaPeriod).IsEnabledMessageCompanion);
        if (!this.WakelockPlusApiCompanion.isEmpty() || this.ColorUtilsCompanion) {
            return;
        }
        ColorUtils(((ClippingTimeline) Assertions.FlutterError(this.ColorUtils)).ColorUtils);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        super.ColorUtils();
        this.IsEnabledMessageCompanion = null;
        this.ColorUtils = null;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    protected final void IsEnabledMessageCompanion(Timeline timeline) {
        if (this.IsEnabledMessageCompanion != null) {
            return;
        }
        ColorUtils(timeline);
    }

    static final class ClippingTimeline extends ForwardingTimeline {
        private final long FlutterError;
        private final boolean IsEnabledMessage;
        private final long IsEnabledMessageCompanion;
        private final long WakelockPlusApiCompanion;

        public ClippingTimeline(Timeline timeline, long j, long j2) throws IllegalClippingException {
            super(timeline);
            boolean z = false;
            if (timeline.FlutterError() != 1) {
                throw new IllegalClippingException(0);
            }
            Timeline.Window windowIsEnabledMessageCompanion = timeline.IsEnabledMessageCompanion(0, new Timeline.Window(), 0L);
            long jMax = Math.max(0L, j);
            if (!windowIsEnabledMessageCompanion.Messages_gKt && jMax != 0 && !windowIsEnabledMessageCompanion.WakelockPlusApiCompanion) {
                throw new IllegalClippingException(1);
            }
            long jMax2 = j2 == Long.MIN_VALUE ? windowIsEnabledMessageCompanion.ColorUtils : Math.max(0L, j2);
            if (windowIsEnabledMessageCompanion.ColorUtils != C.TIME_UNSET) {
                jMax2 = jMax2 > windowIsEnabledMessageCompanion.ColorUtils ? windowIsEnabledMessageCompanion.ColorUtils : jMax2;
                if (jMax > jMax2) {
                    throw new IllegalClippingException(2);
                }
            }
            this.WakelockPlusApiCompanion = jMax;
            this.IsEnabledMessageCompanion = jMax2;
            this.FlutterError = jMax2 == C.TIME_UNSET ? -9223372036854775807L : jMax2 - jMax;
            if (windowIsEnabledMessageCompanion.WakelockPlusApi && (jMax2 == C.TIME_UNSET || (windowIsEnabledMessageCompanion.ColorUtils != C.TIME_UNSET && jMax2 == windowIsEnabledMessageCompanion.ColorUtils))) {
                z = true;
            }
            this.IsEnabledMessage = z;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            this.ColorUtils.IsEnabledMessageCompanion(0, window, 0L);
            window.WakelockPlusApiCompanionExternalSyntheticLambda0 += this.WakelockPlusApiCompanion;
            window.ColorUtils = this.FlutterError;
            window.WakelockPlusApi = this.IsEnabledMessage;
            if (window.IsEnabledMessageCompanion != C.TIME_UNSET) {
                window.IsEnabledMessageCompanion = Math.max(window.IsEnabledMessageCompanion, this.WakelockPlusApiCompanion);
                long j2 = this.IsEnabledMessageCompanion;
                long jMin = window.IsEnabledMessageCompanion;
                if (j2 != C.TIME_UNSET) {
                    jMin = Math.min(jMin, this.IsEnabledMessageCompanion);
                }
                window.IsEnabledMessageCompanion = jMin;
                window.IsEnabledMessageCompanion -= this.WakelockPlusApiCompanion;
            }
            long jColorUtils = Util.ColorUtils(this.WakelockPlusApiCompanion);
            if (window.WakelockPlusApiCompanioncodec2 != C.TIME_UNSET) {
                window.WakelockPlusApiCompanioncodec2 += jColorUtils;
            }
            if (window.ICustomTabsCallbackDefault != C.TIME_UNSET) {
                window.ICustomTabsCallbackDefault += jColorUtils;
            }
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            this.ColorUtils.IsEnabledMessage(0, period, z);
            long j = period.IsEnabledMessage - this.WakelockPlusApiCompanion;
            long j2 = this.FlutterError;
            return period.IsEnabledMessageCompanion(period.ColorUtils, period.WakelockPlusApi, 0, j2 == C.TIME_UNSET ? -9223372036854775807L : j2 - j, j, AdPlaybackState.IsEnabledMessage, false);
        }
    }

    private void ColorUtils(Timeline timeline) {
        long j;
        long j2;
        timeline.IsEnabledMessageCompanion(0, this.WakelockPlusApiCompanionExternalSyntheticLambda0, 0L);
        long j3 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (this.ColorUtils == null || this.WakelockPlusApiCompanion.isEmpty() || this.ColorUtilsCompanion) {
            long j4 = this.ArtificialStackFrames;
            long j5 = this.ToggleMessageCompanion;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                long j6 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion;
                j4 += j6;
                j5 += j6;
            }
            this.WakelockPlusApiCompanioncodec2 = j3 + j4;
            this.ToggleMessage = this.ToggleMessageCompanion != Long.MIN_VALUE ? j3 + j5 : Long.MIN_VALUE;
            int size = this.WakelockPlusApiCompanion.size();
            for (int i = 0; i < size; i++) {
                ClippingMediaPeriod clippingMediaPeriod = this.WakelockPlusApiCompanion.get(i);
                long j7 = this.WakelockPlusApiCompanioncodec2;
                long j8 = this.ToggleMessage;
                clippingMediaPeriod.IsEnabledMessage = j7;
                clippingMediaPeriod.FlutterError = j8;
            }
            j = j4;
            j2 = j5;
        } else {
            j = this.WakelockPlusApiCompanioncodec2 - j3;
            j2 = this.ToggleMessageCompanion != Long.MIN_VALUE ? this.ToggleMessage - j3 : Long.MIN_VALUE;
        }
        try {
            ClippingTimeline clippingTimeline = new ClippingTimeline(timeline, j, j2);
            this.ColorUtils = clippingTimeline;
            ColorUtilsCompanion((Timeline) clippingTimeline);
        } catch (IllegalClippingException e) {
            this.IsEnabledMessageCompanion = e;
            for (int i2 = 0; i2 < this.WakelockPlusApiCompanion.size(); i2++) {
                this.WakelockPlusApiCompanion.get(i2).ColorUtils = this.IsEnabledMessageCompanion;
            }
        }
    }
}
