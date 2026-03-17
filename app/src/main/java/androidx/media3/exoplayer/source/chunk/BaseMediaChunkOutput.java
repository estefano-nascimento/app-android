package androidx.media3.exoplayer.source.chunk;

import androidx.media3.common.util.Log;
import androidx.media3.exoplayer.source.SampleQueue;
import androidx.media3.exoplayer.source.chunk.ChunkExtractor;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes6.dex */
public final class BaseMediaChunkOutput implements ChunkExtractor.TrackOutputProvider {
    final SampleQueue[] ColorUtils;
    private final int[] IsEnabledMessageCompanion;

    public BaseMediaChunkOutput(int[] iArr, SampleQueue[] sampleQueueArr) {
        this.IsEnabledMessageCompanion = iArr;
        this.ColorUtils = sampleQueueArr;
    }

    @Override // androidx.media3.exoplayer.source.chunk.ChunkExtractor.TrackOutputProvider
    public final TrackOutput IsEnabledMessage(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = this.IsEnabledMessageCompanion;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return this.ColorUtils[i2];
                }
                i2++;
            } else {
                StringBuilder sb = new StringBuilder("Unmatched track of type: ");
                sb.append(i);
                Log.FlutterError("BaseMediaChunkOutput", sb.toString());
                return new DiscardingTrackOutput();
            }
        }
    }

    public final void IsEnabledMessageCompanion(long j) {
        for (SampleQueue sampleQueue : this.ColorUtils) {
            sampleQueue.FlutterError(j);
        }
    }
}
