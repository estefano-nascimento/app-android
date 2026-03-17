package androidx.media3.exoplayer.trackselection;

import android.os.SystemClock;
import androidx.media3.common.TrackGroup;
import androidx.media3.exoplayer.source.chunk.MediaChunk;
import androidx.media3.exoplayer.source.chunk.MediaChunkIterator;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public final class RandomTrackSelection extends BaseTrackSelection {
    private int ColorUtils;
    private final Random IsEnabledMessageCompanion;

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final Object ColorUtils() {
        return null;
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int ColorUtilsCompanion() {
        return 3;
    }

    public static final class Factory implements ExoTrackSelection.Factory {
        final Random IsEnabledMessage = new Random();

        @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection.Factory
        public final ExoTrackSelection[] IsEnabledMessageCompanion(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter) {
            return TrackSelectionUtil.IsEnabledMessage(definitionArr, new TrackSelectionUtil.AdaptiveTrackSelectionFactory() { // from class: androidx.media3.exoplayer.trackselection.RandomTrackSelection$Factory$$ExternalSyntheticLambda0
                @Override // androidx.media3.exoplayer.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
                public final ExoTrackSelection IsEnabledMessage(ExoTrackSelection.Definition definition) {
                    return new RandomTrackSelection(definition.FlutterError, definition.ColorUtilsCompanion, definition.ColorUtils, this.IsEnabledMessage.IsEnabledMessage);
                }
            });
        }
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, int i, Random random) {
        super(trackGroup, iArr, i);
        this.IsEnabledMessageCompanion = random;
        this.ColorUtils = random.nextInt(this.IsEnabledMessage);
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final void IsEnabledMessageCompanion(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.IsEnabledMessage; i2++) {
            if (!IsEnabledMessage(i2, jElapsedRealtime)) {
                i++;
            }
        }
        this.ColorUtils = this.IsEnabledMessageCompanion.nextInt(i);
        if (i != this.IsEnabledMessage) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.IsEnabledMessage; i4++) {
                if (!IsEnabledMessage(i4, jElapsedRealtime)) {
                    if (this.ColorUtils == i3) {
                        this.ColorUtils = i4;
                        return;
                    }
                    i3++;
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.trackselection.ExoTrackSelection
    public final int FlutterError() {
        return this.ColorUtils;
    }
}
