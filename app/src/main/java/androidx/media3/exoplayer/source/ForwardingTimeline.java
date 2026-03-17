package androidx.media3.exoplayer.source;

import androidx.media3.common.Timeline;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ForwardingTimeline extends Timeline {
    protected final Timeline ColorUtils;

    public ForwardingTimeline(Timeline timeline) {
        this.ColorUtils = timeline;
    }

    @Override // androidx.media3.common.Timeline
    public final int IsEnabledMessage() {
        return this.ColorUtils.IsEnabledMessage();
    }

    @Override // androidx.media3.common.Timeline
    public int FlutterError(int i, int i2, boolean z) {
        return this.ColorUtils.FlutterError(i, i2, z);
    }

    @Override // androidx.media3.common.Timeline
    public int IsEnabledMessageCompanion(int i, int i2, boolean z) {
        return this.ColorUtils.IsEnabledMessageCompanion(i, i2, z);
    }

    @Override // androidx.media3.common.Timeline
    public final int IsEnabledMessage(boolean z) {
        return this.ColorUtils.IsEnabledMessage(z);
    }

    @Override // androidx.media3.common.Timeline
    public final int ColorUtils(boolean z) {
        return this.ColorUtils.ColorUtils(z);
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Window IsEnabledMessageCompanion(int i, Timeline.Window window, long j) {
        return this.ColorUtils.IsEnabledMessageCompanion(i, window, j);
    }

    @Override // androidx.media3.common.Timeline
    public final int FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Period IsEnabledMessage(int i, Timeline.Period period, boolean z) {
        return this.ColorUtils.IsEnabledMessage(i, period, z);
    }

    @Override // androidx.media3.common.Timeline
    public int ColorUtils(Object obj) {
        return this.ColorUtils.ColorUtils(obj);
    }

    @Override // androidx.media3.common.Timeline
    public Object ColorUtils(int i) {
        return this.ColorUtils.ColorUtils(i);
    }
}
