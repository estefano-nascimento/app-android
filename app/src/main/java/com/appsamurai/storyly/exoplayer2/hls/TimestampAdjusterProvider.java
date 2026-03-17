package com.appsamurai.storyly.exoplayer2.hls;

import android.util.SparseArray;
import com.appsamurai.storyly.exoplayer2.common.util.TimestampAdjuster;

/* JADX INFO: loaded from: classes4.dex */
public final class TimestampAdjusterProvider {
    private final SparseArray<TimestampAdjuster> timestampAdjusters = new SparseArray<>();

    public final TimestampAdjuster getAdjuster(int i) {
        TimestampAdjuster timestampAdjuster = this.timestampAdjusters.get(i);
        if (timestampAdjuster != null) {
            return timestampAdjuster;
        }
        TimestampAdjuster timestampAdjuster2 = new TimestampAdjuster(TimestampAdjuster.MODE_SHARED);
        this.timestampAdjusters.put(i, timestampAdjuster2);
        return timestampAdjuster2;
    }

    public final void reset() {
        this.timestampAdjusters.clear();
    }
}
