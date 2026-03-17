package androidx.media3.exoplayer.source;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.datasource.TransferListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.upstream.Allocator;

/* JADX INFO: loaded from: classes6.dex */
public abstract class WrappingMediaSource extends CompositeMediaSource<Void> {
    private static final Void ColorUtils = null;
    protected final MediaSource IsEnabledMessage;

    protected MediaSource.MediaPeriodId IsEnabledMessage(MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* bridge */ /* synthetic */ long ColorUtils(Void r1, long j, MediaSource.MediaPeriodId mediaPeriodId) {
        return j;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* synthetic */ MediaSource.MediaPeriodId ColorUtils(Void r1, MediaSource.MediaPeriodId mediaPeriodId) {
        return IsEnabledMessage(mediaPeriodId);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    /* JADX INFO: renamed from: ColorUtils */
    public final /* synthetic */ void IsEnabledMessage(Void r1, MediaSource mediaSource, Timeline timeline) {
        IsEnabledMessageCompanion(timeline);
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource
    protected final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion(Void r1, int i) {
        return i;
    }

    public WrappingMediaSource(MediaSource mediaSource) {
        this.IsEnabledMessage = mediaSource;
    }

    @Override // androidx.media3.exoplayer.source.CompositeMediaSource, androidx.media3.exoplayer.source.BaseMediaSource
    public final void ColorUtilsCompanion(TransferListener transferListener) {
        super.ColorUtilsCompanion(transferListener);
        IsEnabledMessage();
    }

    protected void IsEnabledMessage() {
        FlutterError(ColorUtils, this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public Timeline WakelockPlusApiCompanion() {
        return this.IsEnabledMessage.WakelockPlusApiCompanion();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public final MediaItem IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    @Override // androidx.media3.exoplayer.source.BaseMediaSource, androidx.media3.exoplayer.source.MediaSource
    public void ColorUtils(MediaItem mediaItem) {
        this.IsEnabledMessage.ColorUtils(mediaItem);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public MediaPeriod ColorUtilsCompanion(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        return this.IsEnabledMessage.ColorUtilsCompanion(mediaPeriodId, allocator, j);
    }

    @Override // androidx.media3.exoplayer.source.MediaSource
    public void IsEnabledMessageCompanion(MediaPeriod mediaPeriod) {
        this.IsEnabledMessage.IsEnabledMessageCompanion(mediaPeriod);
    }

    protected void IsEnabledMessageCompanion(Timeline timeline) {
        ColorUtilsCompanion(timeline);
    }

    protected final void ColorUtilsCompanion() {
        FlutterError(ColorUtils, this.IsEnabledMessage);
    }
}
