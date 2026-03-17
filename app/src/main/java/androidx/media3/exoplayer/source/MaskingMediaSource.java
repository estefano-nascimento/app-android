package androidx.media3.exoplayer.source;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;
import com.appsamurai.storyly.exoplayer2.common.C;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class MaskingMediaSource extends WrappingMediaSource {
    private boolean ColorUtils;
    private boolean ColorUtilsCompanion;
    private boolean FlutterError;
    public MaskingTimeline IsEnabledMessageCompanion;
    private MaskingMediaPeriod ToggleMessage;
    private final Timeline.Period ToggleMessageCompanion;
    private final boolean WakelockPlusApiCompanion;
    private final Timeline.Window WakelockPlusApiCompanionExternalSyntheticLambda1;

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void FlutterError() {
    }

    public MaskingMediaSource(MediaSource mediaSource, boolean z) {
        super(mediaSource);
        this.WakelockPlusApiCompanion = z && mediaSource.WakelockPlusApiCompanionExternalSyntheticLambda1();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new Timeline.Window();
        this.ToggleMessageCompanion = new Timeline.Period();
        Timeline timelineWakelockPlusApiCompanion = mediaSource.WakelockPlusApiCompanion();
        if (timelineWakelockPlusApiCompanion != null) {
            this.IsEnabledMessageCompanion = MaskingTimeline.FlutterError(timelineWakelockPlusApiCompanion, (Object) null, (Object) null);
            this.ColorUtilsCompanion = true;
        } else {
            this.IsEnabledMessageCompanion = MaskingTimeline.ColorUtils(mediaSource.IsEnabledMessageCompanion());
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void ColorUtils(MediaItem mediaItem) {
        if (this.ColorUtilsCompanion) {
            MaskingTimeline maskingTimeline = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = new MaskingTimeline(new TimelineWithUpdatedMediaItem(this.IsEnabledMessageCompanion.ColorUtils, mediaItem), maskingTimeline.IsEnabledMessage, maskingTimeline.IsEnabledMessageCompanion);
        } else {
            this.IsEnabledMessageCompanion = MaskingTimeline.ColorUtils(mediaItem);
        }
        this.IsEnabledMessage.ColorUtils(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    public final void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanion) {
            return;
        }
        this.ColorUtils = true;
        ColorUtilsCompanion();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    /* JADX INFO: renamed from: ColorUtils */
    public final MaskingMediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
        MediaSource mediaSource = this.IsEnabledMessage;
        Assertions.FlutterError(maskingMediaPeriod.IsEnabledMessage == null);
        maskingMediaPeriod.IsEnabledMessage = mediaSource;
        if (this.FlutterError) {
            maskingMediaPeriod.IsEnabledMessage(mediaPeriodId.IsEnabledMessageCompanion(IsEnabledMessage(mediaPeriodId.IsEnabledMessage)));
        } else {
            this.ToggleMessage = maskingMediaPeriod;
            if (!this.ColorUtils) {
                this.ColorUtils = true;
                ColorUtilsCompanion();
            }
        }
        return maskingMediaPeriod;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        MaskingMediaPeriod maskingMediaPeriod = (MaskingMediaPeriod) mediaPeriod;
        if (maskingMediaPeriod.IsEnabledMessageCompanion != null) {
            ((MediaSource) Assertions.FlutterError(maskingMediaPeriod.IsEnabledMessage)).IsEnabledMessageCompanion(maskingMediaPeriod.IsEnabledMessageCompanion);
        }
        if (mediaPeriod == this.ToggleMessage) {
            this.ToggleMessage = null;
        }
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtils() {
        this.FlutterError = false;
        this.ColorUtils = false;
        super.ColorUtils();
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    protected final MediaSource.MediaPeriodId IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId) {
        Object obj = mediaPeriodId.IsEnabledMessage;
        if (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion != null && this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.equals(obj)) {
            obj = MaskingTimeline.FlutterError;
        }
        return mediaPeriodId.IsEnabledMessageCompanion(obj);
    }

    private Object IsEnabledMessage(Object obj) {
        return (this.IsEnabledMessageCompanion.IsEnabledMessageCompanion == null || !obj.equals(MaskingTimeline.FlutterError)) ? obj : this.IsEnabledMessageCompanion.IsEnabledMessageCompanion;
    }

    @RequiresNonNull
    private boolean ColorUtils(long j) {
        MaskingMediaPeriod maskingMediaPeriod = this.ToggleMessage;
        int iColorUtils = this.IsEnabledMessageCompanion.ColorUtils(maskingMediaPeriod.FlutterError.IsEnabledMessage);
        if (iColorUtils == -1) {
            return false;
        }
        long j2 = this.IsEnabledMessageCompanion.IsEnabledMessage(iColorUtils, this.ToggleMessageCompanion, false).FlutterError;
        if (j2 != C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        maskingMediaPeriod.ColorUtils = j;
        return true;
    }

    public static final class MaskingTimeline extends ForwardingTimeline {
        public static final Object FlutterError = new Object();
        final Object IsEnabledMessage;
        final Object IsEnabledMessageCompanion;

        public static MaskingTimeline ColorUtils(MediaItem mediaItem) {
            return new MaskingTimeline(new PlaceholderTimeline(mediaItem), Timeline.Window.IsEnabledMessage, FlutterError);
        }

        public static MaskingTimeline FlutterError(Timeline timeline, Object obj, Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        MaskingTimeline(Timeline timeline, Object obj, Object obj2) {
            super(timeline);
            this.IsEnabledMessage = obj;
            this.IsEnabledMessageCompanion = obj2;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            this.ColorUtils.IsEnabledMessageCompanion(i, window, j);
            if (Util.IsEnabledMessageCompanion(window.CoroutineDebuggingKt, this.IsEnabledMessage)) {
                window.CoroutineDebuggingKt = Timeline.Window.IsEnabledMessage;
            }
            return window;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            this.ColorUtils.IsEnabledMessage(i, period, z);
            if (Util.IsEnabledMessageCompanion(period.WakelockPlusApi, this.IsEnabledMessageCompanion) && z) {
                period.WakelockPlusApi = FlutterError;
            }
            return period;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            Object obj2;
            Timeline timeline = this.ColorUtils;
            if (FlutterError.equals(obj) && (obj2 = this.IsEnabledMessageCompanion) != null) {
                obj = obj2;
            }
            return timeline.ColorUtils(obj);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            Object objColorUtils = this.ColorUtils.ColorUtils(i);
            return Util.IsEnabledMessageCompanion(objColorUtils, this.IsEnabledMessageCompanion) ? FlutterError : objColorUtils;
        }
    }

    public static final class PlaceholderTimeline extends Timeline {
        private final MediaItem ColorUtils;

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return 1;
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return 1;
        }

        public PlaceholderTimeline(MediaItem mediaItem) {
            this.ColorUtils = mediaItem;
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
            window.ColorUtils(Timeline.Window.IsEnabledMessage, this.ColorUtils, null, C.TIME_UNSET, C.TIME_UNSET, C.TIME_UNSET, false, true, null, 0L, C.TIME_UNSET, 0, 0, 0L);
            window.Messages_gKt = true;
            return window;
        }

        @Override // androidx.media3.common.Timeline
        public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
            period.IsEnabledMessageCompanion(z ? 0 : null, z ? MaskingTimeline.FlutterError : null, 0, C.TIME_UNSET, 0L, AdPlaybackState.IsEnabledMessage, true);
            return period;
        }

        @Override // androidx.media3.common.Timeline
        public final int ColorUtils(Object obj) {
            return obj == MaskingTimeline.FlutterError ? 0 : -1;
        }

        @Override // androidx.media3.common.Timeline
        public final Object ColorUtils(int i) {
            return MaskingTimeline.FlutterError;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void IsEnabledMessageCompanion(androidx.media3.common.Timeline r12) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.source.MaskingMediaSource.IsEnabledMessageCompanion(androidx.media3.common.Timeline):void");
    }
}
