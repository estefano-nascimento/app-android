package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;

/* JADX INFO: loaded from: classes6.dex */
public final class TimelineWithUpdatedMediaItem extends ForwardingTimeline {
    private final MediaItem IsEnabledMessageCompanion;

    public TimelineWithUpdatedMediaItem(Timeline timeline, MediaItem mediaItem) {
        super(timeline);
        this.IsEnabledMessageCompanion = mediaItem;
    }

    @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
    public final Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
        super.IsEnabledMessageCompanion(i, window, j);
        window.ArtificialStackFrames = this.IsEnabledMessageCompanion;
        window.WakelockPlusApiCodec = this.IsEnabledMessageCompanion.IsEnabledMessage != null ? this.IsEnabledMessageCompanion.IsEnabledMessage.WakelockPlusApi : null;
        return window;
    }
}
