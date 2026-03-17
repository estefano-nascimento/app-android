package androidx.media3.exoplayer.dash;

import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.dash.manifest.RangedUri;
import androidx.media3.extractor.ChunkIndex;
import com.appsamurai.storyly.exoplayer2.common.C;

/* JADX INFO: loaded from: classes6.dex */
public final class DashWrappingSegmentIndex implements DashSegmentIndex {
    private final long IsEnabledMessage;
    private final ChunkIndex IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long ColorUtils(long j, long j2) {
        return C.TIME_UNSET;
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
    public final long IsEnabledMessage(long j, long j2) {
        return 0L;
    }

    public DashWrappingSegmentIndex(ChunkIndex chunkIndex, long j) {
        this.IsEnabledMessageCompanion = chunkIndex;
        this.IsEnabledMessage = j;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long FlutterError(long j) {
        return this.IsEnabledMessageCompanion.ColorUtils;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long FlutterError(long j, long j2) {
        return this.IsEnabledMessageCompanion.ColorUtils;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long IsEnabledMessage(long j) {
        return this.IsEnabledMessageCompanion.IsEnabledMessageCompanion[(int) j] - this.IsEnabledMessage;
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long IsEnabledMessageCompanion(long j, long j2) {
        return this.IsEnabledMessageCompanion.FlutterError[(int) j];
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final RangedUri ColorUtilsCompanion(long j) {
        return new RangedUri(null, this.IsEnabledMessageCompanion.IsEnabledMessage[(int) j], this.IsEnabledMessageCompanion.ColorUtilsCompanion[r8]);
    }

    @Override // androidx.media3.exoplayer.dash.DashSegmentIndex
    public final long ColorUtilsCompanion(long j, long j2) {
        ChunkIndex chunkIndex = this.IsEnabledMessageCompanion;
        return Util.ColorUtilsCompanion(chunkIndex.IsEnabledMessageCompanion, j + this.IsEnabledMessage, true);
    }
}
