package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.AbstractConcatenatedTimeline;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.upstream.Allocator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class LoopingMediaSource extends WrappingMediaSource {
    private final int ColorUtils;
    private final Map<MediaPeriod, MediaSource.MediaPeriodId> ColorUtilsCompanion;
    private final Map<MediaSource.MediaPeriodId, MediaSource.MediaPeriodId> FlutterError;

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return false;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final Timeline WakelockPlusApiCompanion() {
        MaskingMediaSource maskingMediaSource = (MaskingMediaSource) this.IsEnabledMessage;
        if (this.ColorUtils != Integer.MAX_VALUE) {
            return new LoopingTimeline(maskingMediaSource.IsEnabledMessageCompanion, this.ColorUtils);
        }
        return new InfinitelyLoopingTimeline(maskingMediaSource.IsEnabledMessageCompanion);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        if (this.ColorUtils == Integer.MAX_VALUE) {
            return this.IsEnabledMessage.ColorUtilsCompanion(mediaPeriodId, allocator, j);
        }
        MediaSource.MediaPeriodId mediaPeriodIdIsEnabledMessageCompanion = mediaPeriodId.IsEnabledMessageCompanion(LoopingTimeline.IsEnabledMessage(mediaPeriodId.IsEnabledMessage));
        this.FlutterError.put(mediaPeriodIdIsEnabledMessageCompanion, mediaPeriodId);
        MediaPeriod mediaPeriodColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(mediaPeriodIdIsEnabledMessageCompanion, allocator, j);
        this.ColorUtilsCompanion.put(mediaPeriodColorUtilsCompanion, mediaPeriodIdIsEnabledMessageCompanion);
        return mediaPeriodColorUtilsCompanion;
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource, androidx.media3.exoplayer.source.MediaSource
    public final void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(mediaPeriod);
        MediaSource.MediaPeriodId mediaPeriodIdRemove = this.ColorUtilsCompanion.remove(mediaPeriod);
        if (mediaPeriodIdRemove != null) {
            this.FlutterError.remove(mediaPeriodIdRemove);
        }
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    protected final void IsEnabledMessageCompanion(Timeline timeline) {
        Timeline infinitelyLoopingTimeline;
        if (this.ColorUtils != Integer.MAX_VALUE) {
            infinitelyLoopingTimeline = new LoopingTimeline(timeline, this.ColorUtils);
        } else {
            infinitelyLoopingTimeline = new InfinitelyLoopingTimeline(timeline);
        }
        ColorUtilsCompanion(infinitelyLoopingTimeline);
    }

    @Override // androidx.media3.exoplayer.source.WrappingMediaSource
    protected final MediaSource.MediaPeriodId IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId) {
        return this.ColorUtils != Integer.MAX_VALUE ? this.FlutterError.get(mediaPeriodId) : mediaPeriodId;
    }

    static final class LoopingTimeline extends AbstractConcatenatedTimeline {
        private final int ColorUtils;
        private final int FlutterError;
        private final int IsEnabledMessage;
        private final Timeline IsEnabledMessageCompanion;

        public LoopingTimeline(Timeline timeline, int i) {
            super(false, new ShuffleOrder.UnshuffledShuffleOrder(i));
            this.IsEnabledMessageCompanion = timeline;
            int iFlutterError = timeline.FlutterError();
            this.ColorUtils = iFlutterError;
            this.FlutterError = timeline.IsEnabledMessage();
            this.IsEnabledMessage = i;
            if (iFlutterError > 0) {
                Assertions.ColorUtilsCompanion(i <= Integer.MAX_VALUE / iFlutterError, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int IsEnabledMessageCompanion(int i) {
            return i / this.ColorUtils;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int ColorUtilsCompanion(int i) {
            return i / this.FlutterError;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int FlutterError(Object obj) {
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            return -1;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final Object FlutterError(int i) {
            return Integer.valueOf(i);
        }

        @Override // androidx.media3.common.Timeline
        public final int IsEnabledMessage() {
            return this.FlutterError * this.IsEnabledMessage;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final Timeline Messages_gKt(int i) {
            return this.IsEnabledMessageCompanion;
        }

        @Override // androidx.media3.common.Timeline
        public final int FlutterError() {
            return this.ColorUtils * this.IsEnabledMessage;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int ToggleMessage(int i) {
            return i * this.FlutterError;
        }

        @Override // androidx.media3.exoplayer.AbstractConcatenatedTimeline
        public final int IsEnabledMessage(int i) {
            return i * this.ColorUtils;
        }
    }

    static final class InfinitelyLoopingTimeline extends ForwardingTimeline {
        public InfinitelyLoopingTimeline(Timeline timeline) {
            super(timeline);
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final int FlutterError(int i, int i2, boolean z) {
            int iFlutterError = this.ColorUtils.FlutterError(i, i2, z);
            return iFlutterError == -1 ? ColorUtils(z) : iFlutterError;
        }

        @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
        public final int IsEnabledMessageCompanion(int i, int i2, boolean z) {
            int iIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(i, i2, z);
            return iIsEnabledMessageCompanion == -1 ? IsEnabledMessage(z) : iIsEnabledMessageCompanion;
        }
    }
}
