package androidx.media3.exoplayer.dash.manifest;

import androidx.media3.exoplayer.dash.DashSegmentIndex;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
final class SingleSegmentIndex implements DashSegmentIndex {
    private final RangedUri IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long ColorUtils(long j, long j2) {
        return C.TIME_UNSET;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long ColorUtilsCompanion(long j, long j2) {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long FlutterError(long j) {
        return 1L;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long FlutterError(long j, long j2) {
        return 1L;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final boolean FlutterError() {
        return true;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long IsEnabledMessage() {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long IsEnabledMessage(long j) {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long IsEnabledMessage(long j, long j2) {
        return 0L;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long IsEnabledMessageCompanion(long j, long j2) {
        return j2;
    }

    public SingleSegmentIndex(RangedUri rangedUri) {
        this.IsEnabledMessageCompanion = rangedUri;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final RangedUri ColorUtilsCompanion(long j) {
        return this.IsEnabledMessageCompanion;
    }
}
