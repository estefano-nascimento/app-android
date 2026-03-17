package androidx.media3.exoplayer.source.ads;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.ForwardingTimeline;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class SinglePeriodAdTimeline extends ForwardingTimeline {
    private final AdPlaybackState IsEnabledMessageCompanion;

    public SinglePeriodAdTimeline(Timeline timeline, AdPlaybackState adPlaybackState) {
        super(timeline);
        Assertions.FlutterError(timeline.FlutterError() == 1);
        Assertions.FlutterError(timeline.IsEnabledMessage() == 1);
        this.IsEnabledMessageCompanion = adPlaybackState;
    }

    @Override // androidx.media3.exoplayer.source.ForwardingTimeline, androidx.media3.common.Timeline
    public final Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
        this.ColorUtils.IsEnabledMessage(i, period, z);
        period.IsEnabledMessageCompanion(period.ColorUtils, period.WakelockPlusApi, period.Messages_gKt, period.FlutterError == C.TIME_UNSET ? this.IsEnabledMessageCompanion.ToggleMessageCompanion : period.FlutterError, period.IsEnabledMessage, this.IsEnabledMessageCompanion, period.ColorUtilsCompanion);
        return period;
    }
}
