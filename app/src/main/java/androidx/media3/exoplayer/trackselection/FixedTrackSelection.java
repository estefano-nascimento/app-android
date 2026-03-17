package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.TrackGroup;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class FixedTrackSelection extends BaseTrackSelection {
    private final int ColorUtils;
    private final Object IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int FlutterError() {
        return 0;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final void IsEnabledMessageCompanion(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i, int i2) {
        this(trackGroup, i, i2, (byte) 0);
    }

    private FixedTrackSelection(TrackGroup trackGroup, int i, int i2, byte b) {
        super(trackGroup, new int[]{i}, i2);
        this.ColorUtils = 0;
        this.IsEnabledMessageCompanion = null;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final Object ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
